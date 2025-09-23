package org.example.marketmate.service;

import lombok.RequiredArgsConstructor;
import org.example.marketmate.dto.MenuUpdateDTO;
import org.example.marketmate.entity.Menus;
import org.example.marketmate.repository.MenuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuUpdateService {

    private final MenuRepository menuRepository;

    @Transactional
    public List<Menus> updateMenus(List<MenuUpdateDTO> menuUpdateDTOs) {
        // 업데이트 후 최신 엔티티 리스트 반환
        return menuUpdateDTOs.stream().map(dto -> {
            Menus menu = menuRepository.findById(dto.getMenuId())
                    .orElseThrow(() -> new RuntimeException("메뉴를 찾을 수 없습니다: " + dto.getMenuId()));

            // DTO 값으로 엔티티 업데이트
            if (dto.getMenuName() != null) menu.setMenuName(dto.getMenuName());
            if (dto.getPrice() != null) menu.setPrice(dto.getPrice());
            if (dto.getMenuDescription() != null) menu.setMenuDescription(dto.getMenuDescription());
            if (dto.getMenuImage() != null) menu.setMenuImage(dto.getMenuImage());

            return menu;
        }).toList(); // 트랜잭션 안에서 변경된 엔티티는 자동으로 DB에 반영됨
    }
}
