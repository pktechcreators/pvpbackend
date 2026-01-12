// package com.ecommerce.pvp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.ecommerce.pvp.dtos.StoreCreateRequest;
// import com.ecommerce.pvp.dtos.StoreResponse;
// import com.ecommerce.pvp.responseandexception.PvpResponse;
// import com.ecommerce.pvp.responseandexception.PvpSuccess;
// import com.ecommerce.pvp.service.StoreService;

// @RestController
// @RequestMapping("/api/stores")
// public class StoreController {
    
//      @Autowired 
//      private StoreService storeService;

//     @PostMapping
//     //@PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')") // optional if roles are available
//     public ResponseEntity<PvpResponse> createStore(@RequestBody StoreCreateRequest req) {
//         String principal  = SecurityContextHolder.getContext().getAuthentication().getName();// stable username
//         StoreResponse created = storeService.createStore(principal, req);
//         PvpResponse body = PvpResponse.success(
//             PvpSuccess.STOCK_ADDED,
//             created,
//             null
//         );
//         return ResponseEntity.ok(body);
//     }
// }
