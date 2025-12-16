// package com.ecommerce.pvp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.ecommerce.pvp.dtos.StoreStaffCreateRequest;
// import com.ecommerce.pvp.dtos.StoreStaffResponse;
// import com.ecommerce.pvp.responseandexception.PvpResponse;
// import com.ecommerce.pvp.service.StoreStaffService;

// @RestController
// @RequestMapping("/api/store-staff")
// public class StoreStaffController {
//     @Autowired private StoreStaffService storeStaffService;

//     @PostMapping
//     public ResponseEntity<PvpResponse> createStaff(
//             @RequestBody StoreStaffCreateRequest req
//     ) {
//         String principal = SecurityContextHolder.getContext().getAuthentication().getName();
//         StoreStaffResponse created = storeStaffService.createStoreStaff(principal, req);
//         return ResponseEntity.ok(PvpResponse.success(created, null));
//     }

// }
