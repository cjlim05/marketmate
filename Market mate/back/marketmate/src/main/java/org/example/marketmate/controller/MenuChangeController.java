package org.example.marketmate.controller;

import lombok.RequiredArgsConstructor;
import org.example.marketmate.dto.MenuUpdateDTO;
import org.example.marketmate.service.MenuUpdateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class MenuChangeController {

    private final MenuUpdateService menuUpdateService;

    @PutMapping("/{menuId}")
    public ResponseEntity<?> updateMenu(@PathVariable String menuId,@RequestBody MenuUpdateDTO menuUpdateDTO)
    {
        System.out.println("menuId:"+menuId);
        // PathVariable menuId를 DTO에 설정
        menuUpdateDTO.setMenuId(menuId);

        // 서비스 호출
        menuUpdateService.updateMenus(List.of(menuUpdateDTO));

        return ResponseEntity.ok("메뉴 수정 완료");
    }
}
