// package com.ecommerce.pvp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.ecommerce.pvp.dtos.StockMovementRequest;
// import com.ecommerce.pvp.responseandexception.PvpResponse;
// import com.ecommerce.pvp.service.StockService;

// @RestController
// @RequestMapping("/api/stock")
// public class StockController {
//     @Autowired private StockService stockService;

//     @PostMapping("/in")
//     @PreAuthorize("hasRole('STORE_STAFF')")
//     public ResponseEntity<PvpResponse> stockIn(@RequestBody StockMovementRequest req) {
//         String principal = SecurityContextHolder.getContext().getAuthentication().getName();
//         stockService.stockIn(principal, req);
//         return ResponseEntity.ok(PvpResponse.success("Stock added", null));
//     }

//     @PostMapping("/out")
//     @PreAuthorize("hasRole('STORE_STAFF')")
//     public ResponseEntity<PvpResponse> stockOut(@RequestBody StockMovementRequest req) {
//         String principal = SecurityContextHolder.getContext().getAuthentication().getName();
//         stockService.stockOut(principal, req);
//         return ResponseEntity.ok(PvpResponse.success("Stock removed", null));
//     }

// }
