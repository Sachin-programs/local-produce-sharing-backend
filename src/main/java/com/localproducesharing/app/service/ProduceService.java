package com.localproducesharing.app.service;

import com.localproducesharing.app.entity.ProduceEntity;
import com.localproducesharing.app.entity.UserEntity;
import com.localproducesharing.app.model.ProduceRequest;
import com.localproducesharing.app.model.ProduceResponse;
import com.localproducesharing.app.repository.ProduceRepository;
import com.localproducesharing.app.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduceService {

    private final ProduceRepository produceRepository;
    private final UserRepository userRepository;

    public ProduceService(ProduceRepository produceRepository,
                          UserRepository userRepository) {
        this.produceRepository = produceRepository;
        this.userRepository = userRepository;
    }

    @CacheEvict(value = "produce", allEntries = true)
    public ProduceResponse addProduce(String sellerEmail,
                                      ProduceRequest request) {

        UserEntity seller = userRepository.findByEmail(sellerEmail)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        ProduceEntity produce = new ProduceEntity();
        produce.setProduceType(request.getProduceType());
        produce.setQuantity(request.getQuantity());
        produce.setPricePerUnit(request.getPricePerUnit());
        produce.setDescription(request.getDescription());
        produce.setSeller(seller);

        ProduceEntity saved = produceRepository.save(produce);

        return new ProduceResponse(
                saved.getId(),
                saved.getProduceType(),
                saved.getQuantity(),
                saved.getPricePerUnit(),
                seller.getName()
        );
    }
    @Cacheable(value = "produce", key = "#pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort")
    public Page<ProduceResponse> browseAll(Pageable pageable) {

        return produceRepository.findAll(pageable)
                .map(produce -> new ProduceResponse(
                        produce.getId(),
                        produce.getProduceType(),
                        produce.getQuantity(),
                        produce.getPricePerUnit(),
                        produce.getSeller().getName()
                ));
    }
}
