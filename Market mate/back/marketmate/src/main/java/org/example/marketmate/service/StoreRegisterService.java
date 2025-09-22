package org.example.marketmate.service;

import lombok.RequiredArgsConstructor;
import org.example.marketmate.dto.StoreRegisterDto;
import org.example.marketmate.entity.Stores;
import org.example.marketmate.repository.StoreRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StoreRegisterService {
    private final StoreRepository storeRepository;

    // userId 추가
    public void saveUser(StoreRegisterDto storeRegisterDto, String userId) {
        Stores store = Stores.builder()
                .businessNumber(storeRegisterDto.getBusinessNumber())
                .storeName(storeRegisterDto.getStoreName())
                .zipcode(storeRegisterDto.getZipcode())
                .address(storeRegisterDto.getAddress())
                .bname(storeRegisterDto.getBname())
                .field(storeRegisterDto.getField())
                .userId(userId) // JWT에서 추출한 userId
                .build();

        // DB에 저장
        storeRepository.save(store);
    }
}
