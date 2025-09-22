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
    public void updateMenus(List<MenuUpdateDTO> menuUpdateDTOList) {
        for (MenuUpdateDTO req : menuUpdateDTOList) {
            Menus menu = menuRepository.findById(req.getMenuId())
                    .orElseThrow(() -> new RuntimeException("메뉴를 찾을 수 없습니다: " + req.getMenuId()));

            menu.setMenuName(req.getMenuName());
            menu.setPrice(req.getPrice());
            menu.setMenuDescription(req.getMenuDescription());
            menu.setMenuImage(req.getMenuImage());
            
        }
    }
}
