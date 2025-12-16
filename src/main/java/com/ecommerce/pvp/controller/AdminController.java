// package com.ecommerce.pvp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.ecommerce.pvp.dtos.AdminCreateRequest;
// import com.ecommerce.pvp.dtos.AdminResponse;
// import com.ecommerce.pvp.responseandexception.PvpResponse;
// import com.ecommerce.pvp.service.AdminService;

// @RestController
// @RequestMapping("/api/admins")
// public class AdminController {

//     @Autowired private AdminService adminService;

//     // bootstrap - public (first run)
//     @PostMapping("/super-admin/bootstrap")
//     public ResponseEntity<PvpResponse> bootstrapSuperAdmin(@RequestBody AdminCreateRequest req) {
//         AdminResponse created = adminService.createSuperAdmin(req);
//         return ResponseEntity.ok(PvpResponse.success(created, null));
//     }

//     // create admin - only SUPER_ADMIN (authenticated)
//     @PostMapping
//     // optionally: @PreAuthorize("hasRole('SUPER_ADMIN')") // if your token supplies roles
//     public ResponseEntity<PvpResponse> createAdmin(@RequestBody AdminCreateRequest req) {
//         String principal = SecurityContextHolder.getContext().getAuthentication().getName(); // stable username
//         AdminResponse created = adminService.createAdmin(principal, req);
//         return ResponseEntity.ok(PvpResponse.success(created, null));
//     }

// }
