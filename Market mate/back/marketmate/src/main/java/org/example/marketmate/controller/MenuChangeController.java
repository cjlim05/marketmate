package org.example.marketmate.controller;

import lombok.RequiredArgsConstructor;
import org.example.marketmate.dto.MenuUpdateDTO;
import org.example.marketmate.entity.Menus;
import org.example.marketmate.service.MenuUpdateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class MenuChangeController {

    private final MenuUpdateService menuUpdateService;

    @PutMapping("/updatemenus")
    public ResponseEntity<List<Menus>> updateMenus(@RequestBody List<MenuUpdateDTO> menuUpdateDTOList) {
        List<Menus> updatedMenus = menuUpdateService.updateMenus(menuUpdateDTOList);
        return ResponseEntity.ok(updatedMenus);
    }

    @PutMapping("/deletemenus")
    public ResponseEntity deleteMenus(@RequestBody Map<String,Long> request){

    }


}
