package com.ecommerce.pvp.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.stereotype.Service;

// import com.ecommerce.pvp.dtos.StockMovementRequest;
// import com.ecommerce.pvp.entity.Product;
// import com.ecommerce.pvp.entity.StockTransaction;
// import com.ecommerce.pvp.entity.Store;
// import com.ecommerce.pvp.entity.StoreProduct;
// import com.ecommerce.pvp.entity.StoreStaff;
// import com.ecommerce.pvp.entity.User;
// import com.ecommerce.pvp.enums.StockTransactionType;
// import com.ecommerce.pvp.repository.ProductRepository;
// import com.ecommerce.pvp.repository.StockTransactionRepository;
// import com.ecommerce.pvp.repository.StoreProductRepository;
// import com.ecommerce.pvp.repository.StoreStaffRepository;
// import com.ecommerce.pvp.repository.UserRepository;
// import com.ecommerce.pvp.responseandexception.PVPException;
// import com.ecommerce.pvp.responseandexception.PvpError;

// import jakarta.transaction.Transactional;

// @Service
// public class StockService {
    
//    @Autowired private StoreStaffRepository storeStaffRepository;
//     @Autowired private StoreProductRepository storeProductRepository;
//     @Autowired private ProductRepository productRepository;
//     @Autowired private StockTransactionRepository stockTransactionRepository;
//     @Autowired private UserRepository userRepository;

//     @Transactional
//     public void stockIn(String stableUsername, StockMovementRequest req) {
//         moveStock(stableUsername, req, StockTransactionType.IN);
//     }

//     @Transactional
//     public void stockOut(String stableUsername, StockMovementRequest req) {
//         moveStock(stableUsername, req, StockTransactionType.OUT);
//     }

    // private void moveStock(String stableUsername, StockMovementRequest req, StockTransactionType type) {
    //     // find staff by stable username -> user -> storeStaff
    //     User user = userRepository.findByUsername(stableUsername)
    //             .orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

    //     StoreStaff staff = storeStaffRepository.findByUserId(user.getId())
    //             .orElseThrow(() -> new PVPException(PvpError.USER_NOT_STORE_STAFF, HttpStatus.FORBIDDEN));

    //     Store store = staff.getStore();

    //     Product product = productRepository.findById(req.getProductId())
    //             .orElseThrow(() -> new PVPException(PvpError.PRODUCT_NOT_FOUND, HttpStatus.NOT_FOUND));

    //     StoreProduct sp = storeProductRepository.findByStoreIdAndProductId(store.getId(), product.getId())
    //             .orElseGet(() -> {
    //                 StoreProduct newSp = new StoreProduct();
    //                 newSp.setStore(store);
    //                 newSp.setProduct(product);
    //                 newSp.setCurrentStock(0);
    //                 return newSp;
    //             });

    //     int qty = req.getQuantity() != null ? req.getQuantity() : 0;
    //     if (type == StockTransactionType.OUT && sp.getCurrentStock() < qty) {
    //         throw new PVPException(PvpError.INSUFFICIENT_STOCK, HttpStatus.BAD_REQUEST);
    //     }

    //     int newStock = type == StockTransactionType.IN ? sp.getCurrentStock() + qty : sp.getCurrentStock() - qty;
    //     sp.setCurrentStock(newStock);
    //     storeProductRepository.save(sp);

//         StockTransaction tx = new StockTransaction();
//         tx.setStore(store);
//         tx.setProduct(product);
//         tx.setQuantity(qty);
//         tx.setType(type);
//         tx.setStaff(staff);
//         stockTransactionRepository.save(tx);
//     }
// }
