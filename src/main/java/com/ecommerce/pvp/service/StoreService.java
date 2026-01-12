// package com.ecommerce.pvp.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.stereotype.Service;

// import com.ecommerce.pvp.dtos.StoreCreateRequest;
// import com.ecommerce.pvp.dtos.StoreResponse;
// import com.ecommerce.pvp.entity.Admin;
// import com.ecommerce.pvp.entity.Store;
// import com.ecommerce.pvp.entity.User;
// import com.ecommerce.pvp.enums.AdminType;
// import com.ecommerce.pvp.repository.AdminRepository;
// import com.ecommerce.pvp.repository.StoreRepository;
// import com.ecommerce.pvp.repository.UserRepository;
// import com.ecommerce.pvp.responseandexception.PVPException;
// import com.ecommerce.pvp.responseandexception.PvpError;

// import jakarta.transaction.Transactional;

// @Service
// public class StoreService {

//     @Autowired private StoreRepository storeRepository;
//     @Autowired private AdminRepository adminRepository;
//     @Autowired private UserRepository userRepository;

//     @Transactional
//     public StoreResponse createStore(String creatorStableUsername, StoreCreateRequest req) {
//         User creatorUser = userRepository.findByUsername(creatorStableUsername)
//                 .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

//         Admin admin = adminRepository.findByUserId(creatorUser.getId())
//                 .orElseThrow(() -> new PVPException(PvpError.USER_NOT_ADMIN, HttpStatus.FORBIDDEN));

//         if (admin.getType() != AdminType.ADMIN && admin.getType() != AdminType.SUPER_ADMIN) {
//             throw new PVPException(PvpError.UNAUTHORIZED, HttpStatus.FORBIDDEN);
//         }

//         Store store = new Store();
//         store.setName(req.getName());
//         store.setCode(req.getCode());
//         store.setAddress(req.getAddress());
//         store.setCity(req.getCity());
//         store.setPincode(req.getPincode());
//         store.setAdmin(admin);

//         store = storeRepository.save(store);

//         return new StoreResponse(store.getId(), store.getName(), store.getCode(), store.getAddress(), store.getCity(), store.getPincode(), admin.getId());
//     }
// }


