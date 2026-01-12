package com.ecommerce.pvp.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.ecommerce.pvp.auth.dtos.AdminRequest;
import com.ecommerce.pvp.auth.model.Role;
import com.ecommerce.pvp.entity.Admin;
import com.ecommerce.pvp.entity.User;
import com.ecommerce.pvp.repository.AdminRepository;
import com.ecommerce.pvp.repository.UserRepository;
import com.ecommerce.pvp.responseandexception.PVPException;
import com.ecommerce.pvp.responseandexception.PvpError;
import com.ecommerce.pvp.util.UsernameGenerator;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UsernameGenerator usernameGenerator;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AdminRepository adminRepository;

    public User createSuperAdmin(AdminRequest req) {
        // allow only if no SUPER_ADMIN exists
      if (userRepository.existsByRoles(1)){
    throw new PVPException(
            PvpError.SUPER_ADMIN_ALREADY_EXISTS,
            HttpStatus.BAD_REQUEST
           
    );
}
    
         if ((req.getEmail() == null || req.getEmail().isBlank()) &&
        (req.getMobile() == null || req.getMobile().isBlank())) {
        throw new PVPException(
                PvpError.VALIDATION_FAILED,
                HttpStatus.BAD_REQUEST
        );
    }

        User user = new User();
        user.setName(req.getName());
        if (req.getEmail() != null && !req.getEmail().isBlank()) {
        user.setEmail(req.getEmail());
        }

    if (req.getMobile() != null && !req.getMobile().isBlank()) {
        user.setMobile(req.getMobile());
        }
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        
        user.setRoles(1);
        user.setIsActive(true);
        User savedUser = userRepository.save(user);
        
      String generatedUsername = usernameGenerator.generateForUserId(savedUser.getId());

       savedUser.setUsername(generatedUsername);


          return userRepository.save(savedUser);

    }

    // Create admin by super admin
    //@Transactional
    public User createAdmin(AdminRequest req) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User userCred = userRepository.findByUsername(userName)
                .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

        User creator = userRepository.findById(userCred.getId())
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        // if (creator.getRole() != Role.SUPER_ADMIN) {
        //     throw new RuntimeException("Only super admin can create admins");
        // }

        User admin = new User();
        admin.setName(req.getName());
        admin.setEmail(req.getEmail());
        admin.setMobile(req.getMobile());
        admin.setPassword(passwordEncoder.encode(req.getPassword()));
        admin.setRoles(2);
        admin.setIsActive(true);
        User savedUser = userRepository.save(admin);
        
      String generatedUsername = usernameGenerator.generateForUserId(savedUser.getId());

       savedUser.setUsername(generatedUsername);
        Admin adminEntity = new Admin();
        adminEntity.setUser(savedUser);
        adminRepository.save(adminEntity);

        return userRepository.save(admin);
    }

    //create store staff by admin
     public User createStoreStaff(AdminRequest req) {
         String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User userCred = userRepository.findByUsername(userName)
                .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

        User creator = userRepository.findById(userCred.getId())
                .orElseThrow(() -> new RuntimeException("Creator not found"));

        // if (creator.getRole() != Role.ADMIN && creator.getRole() != Role.SUPER_ADMIN) {
        //     // optional: allow SUPER_ADMIN also
        //     throw new RuntimeException("Only admin can create store staff");
        // }

        User staff = new User();
        staff.setName(req.getName());
        staff.setEmail(req.getEmail());
        staff.setMobile(req.getMobile());
        staff.setPassword(passwordEncoder.encode(req.getPassword()));
        staff.setRoles(4);
        staff.setIsActive(true);
         User savedUser = userRepository.save(staff);
        
      String generatedUsername = usernameGenerator.generateForUserId(savedUser.getId());

       savedUser.setUsername(generatedUsername);


        return userRepository.save(staff);
    }

}
