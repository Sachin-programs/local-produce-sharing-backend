package com.localproducesharing.app.service;

import com.localproducesharing.app.entity.*;
import com.localproducesharing.app.exception.InsufficientCreditException;
import com.localproducesharing.app.exception.UserNotFoundByEmailException;
import com.localproducesharing.app.model.PurchaseRequest;
import com.localproducesharing.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseService {

    private final ProduceRepository produceRepository;
    private final UserRepository userRepository;
    private final PurchaseRepository purchaseRepository;
    private final CreditService creditService;

    public PurchaseService(ProduceRepository produceRepository,
                           UserRepository userRepository,
                           PurchaseRepository purchaseRepository,
                           CreditService creditService) {
        this.produceRepository = produceRepository;
        this.userRepository = userRepository;
        this.purchaseRepository = purchaseRepository;
        this.creditService = creditService;
    }

    @Transactional
    public void purchase(Long produceId,
                         String buyerEmail,
                         PurchaseRequest request) {

        // 1️⃣ Load buyer
        UserEntity buyer = userRepository.findByEmail(buyerEmail)
                .orElseThrow(() -> new UserNotFoundByEmailException("Buyer not found"));

        // 2️⃣ Load produce
        ProduceEntity produce = produceRepository.findById(produceId)
                .orElseThrow(() -> new UserNotFoundByEmailException("Produce not found"));

        // 3️⃣ Check quantity
        if (produce.getQuantity() < request.getQuantity()) {
            throw new InsufficientCreditException("Insufficient Quantity");
        }

        // 4️⃣ Calculate total price
        int totalPrice =
                (int) (produce.getPricePerUnit() * request.getQuantity());

        // 5️⃣ Deduct buyer coins (may throw)
        creditService.deductCoins(buyer, totalPrice);

        // 6️⃣ Add coins to seller
        creditService.addCoins(produce.getSeller(), totalPrice);

        // 7️⃣ Reduce inventory
        produce.setQuantity(produce.getQuantity() - request.getQuantity());


        produceRepository.save(produce);

        // 8️⃣ Record purchase
        PurchaseEntity purchase = new PurchaseEntity();
        purchase.setBuyer(buyer);
        purchase.setSeller(produce.getSeller());
        purchase.setProduce(produce);
        purchase.setQuantity(request.getQuantity());
        purchase.setTotalPrice(totalPrice);

        purchaseRepository.save(purchase);
    }
}
