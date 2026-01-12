// package com.ecommerce.pvp.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.stereotype.Service;

// import com.ecommerce.pvp.dtos.StoreStaffCreateRequest;
// import com.ecommerce.pvp.dtos.StoreStaffResponse;
// import com.ecommerce.pvp.entity.Admin;
// import com.ecommerce.pvp.entity.Store;
// import com.ecommerce.pvp.entity.StoreStaff;
// import com.ecommerce.pvp.entity.User;
// import com.ecommerce.pvp.enums.AdminType;
// import com.ecommerce.pvp.repository.AdminRepository;
// import com.ecommerce.pvp.repository.StoreRepository;
// import com.ecommerce.pvp.repository.StoreStaffRepository;
// import com.ecommerce.pvp.repository.UserRepository;
// import com.ecommerce.pvp.responseandexception.PVPException;
// import com.ecommerce.pvp.responseandexception.PvpError;
// import com.ecommerce.pvp.util.UsernameGenerator;

// import jakarta.transaction.Transactional;

// @Service
// public class StoreStaffService {

//     @Autowired private UserRepository userRepository;
//     @Autowired private AdminRepository adminRepository;
//     @Autowired private StoreRepository storeRepository;
//     @Autowired private StoreStaffRepository storeStaffRepository;
//     @Autowired private PasswordEncoder passwordEncoder;
//     @Autowired private UsernameGenerator usernameGenerator;

//     @Transactional
//     public StoreStaffResponse createStoreStaff(String creatorStableUsername, StoreStaffCreateRequest req) {
//         User creator = userRepository.findByUsername(creatorStableUsername)
//                 .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

//         Admin admin = adminRepository.findByUserId(creator.getId())
//                 .orElseThrow(() -> new PVPException(PvpError.USER_NOT_ADMIN, HttpStatus.FORBIDDEN));

//         if (admin.getType() != AdminType.ADMIN && admin.getType() != AdminType.SUPER_ADMIN) {
//             throw new PVPException(PvpError.UNAUTHORIZED, HttpStatus.FORBIDDEN);
//         }

//         Store store = storeRepository.findById(req.getStoreId())
//                 .orElseThrow(() -> new PVPException(PvpError.STORE_NOT_FOUND, HttpStatus.NOT_FOUND));

//         // ensure admin owns the store (unless SUPER_ADMIN)
//         if (!store.getAdmin().getId().equals(admin.getId()) && admin.getType() != AdminType.SUPER_ADMIN) {
//             throw new PVPException(PvpError.UNAUTHORIZED, HttpStatus.FORBIDDEN);
//         }

//         User user = new User();
//         user.setName(req.getName());
//         user.setEmail(req.getEmail());
//         user.setMobile(req.getMobile());
//         user.setPassword(passwordEncoder.encode(req.getPassword()));
//         user = userRepository.save(user);

//         // set stable username
//         user.setUsername(usernameGenerator.generateForUserId(user.getId()));
//         user = userRepository.save(user);
      

//         StoreStaff staff = new StoreStaff();
//         staff.setUser(user);
//         staff.setAdmin(admin);
//         staff.setStore(store);
//         staff = storeStaffRepository.save(staff);

//         return new StoreStaffResponse(staff.getId(), user.getUsername(), user.getName(), user.getEmail(), user.getMobile(), store.getId());
//     }
// }

