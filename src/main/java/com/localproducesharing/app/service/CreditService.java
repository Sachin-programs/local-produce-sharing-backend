package com.localproducesharing.app.service;

import com.localproducesharing.app.entity.CreditTransactionEntity;
import com.localproducesharing.app.entity.UserEntity;
import com.localproducesharing.app.exception.InsufficientCreditException;
import com.localproducesharing.app.repository.CreditTransactionRepository;
import com.localproducesharing.app.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreditService {

    private final UserRepository userRepository;
    private final CreditTransactionRepository creditRepository;

    public CreditService(UserRepository userRepository,
                         CreditTransactionRepository creditRepository) {
        this.userRepository = userRepository;
        this.creditRepository = creditRepository;
    }

    // EARN coins (seller)
    @Transactional
    public void addCoins(UserEntity user, int amount) {

        user.setCreditBalance(user.getCreditBalance() + amount);

        user.setCreditCoins(user.getCreditBalance() + amount);

        CreditTransactionEntity tx = new CreditTransactionEntity();
        tx.setUser(user);
        tx.setAmount(amount);
        tx.setType("SELL");

        creditRepository.save(tx);
        userRepository.save(user);
    }

    // SPEND coins (buyer)
    @Transactional
    public void deductCoins(UserEntity user, int amount) {

        if (user.getCreditBalance() < amount) {
            throw new InsufficientCreditException("Insufficient credit balance");
        }

        user.setCreditBalance(user.getCreditBalance() - amount);

        CreditTransactionEntity tx = new CreditTransactionEntity();
        tx.setUser(user);
        tx.setAmount(-amount);
        tx.setType("BUY");

        creditRepository.save(tx);
        userRepository.save(user);
    }
}
