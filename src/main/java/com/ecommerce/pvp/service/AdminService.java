package com.ecommerce.pvp.service;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.pvp.dtos.AdminCreateRequest;
import com.ecommerce.pvp.dtos.AdminResponse;
import com.ecommerce.pvp.entity.Admin;
import com.ecommerce.pvp.entity.User;
import com.ecommerce.pvp.enums.AdminType;
import com.ecommerce.pvp.repository.AdminRepository;
import com.ecommerce.pvp.repository.UserRepository;
import com.ecommerce.pvp.responseandexception.PVPException;
import com.ecommerce.pvp.responseandexception.PvpError;
import com.ecommerce.pvp.util.UsernameGenerator;

import jakarta.transaction.Transactional;

@Service
public class AdminService {

   
    private static final String ALPHANUM = "abcdefghijklmnopqrstuvwxyz0123456789";
    private final SecureRandom rnd = new SecureRandom();

    @Autowired private UserRepository userRepository;
    @Autowired private AdminRepository adminRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private UsernameGenerator usernameGenerator;

   

    @Transactional
    public AdminResponse createSuperAdmin(AdminCreateRequest req) {
        long count = adminRepository.countByType(AdminType.SUPER_ADMIN);
        if (count > 0) {
            throw new PVPException(PvpError.SUPER_ADMIN_ALREADY_EXISTS, HttpStatus.CONFLICT);
        }

        // save user to get ID
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setMobile(req.getMobile());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user = userRepository.save(user);

        // set stable username
        user.setUsername(usernameGenerator.generateForUserId(user.getId()));
        user = userRepository.save(user);

        // create admin record
        Admin admin = new Admin();
        admin.setUser(user);
        admin.setType(AdminType.SUPER_ADMIN);
        admin = adminRepository.save(admin);

        return new AdminResponse(admin.getId(), user.getUsername(), user.getName(), user.getEmail(), user.getMobile(), admin.getType().name());
    }

    @Transactional
    public AdminResponse createAdmin(String creatorStableUsername, AdminCreateRequest req) {
        // find creator user by stable username
        User creatorUser = userRepository.findByUsername(creatorStableUsername)
                .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

        Admin creatorAdmin = adminRepository.findByUserId(creatorUser.getId())
                .orElseThrow(() -> new PVPException(PvpError.USER_NOT_ADMIN, HttpStatus.FORBIDDEN));

        if (creatorAdmin.getType() != AdminType.SUPER_ADMIN) {
            throw new PVPException(PvpError.UNAUTHORIZED, HttpStatus.FORBIDDEN);
        }

        // create the admin user
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setMobile(req.getMobile());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user = userRepository.save(user);

        user.setUsername(usernameGenerator.generateForUserId(user.getId()));
        user = userRepository.save(user);

        Admin admin = new Admin();
        admin.setUser(user);
        admin.setType(AdminType.ADMIN);
        admin.setCreatedBy(creatorAdmin);
        admin = adminRepository.save(admin);

        return new AdminResponse(admin.getId(), user.getUsername(), user.getName(), user.getEmail(), user.getMobile(), admin.getType().name());
    }}