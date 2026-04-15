package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.AddressDto;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")

    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {

        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}
