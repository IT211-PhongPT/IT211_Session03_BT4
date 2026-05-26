package com.example.it211_bt4.controller;

import com.example.it211_bt4.entity.SinhVien;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {"application/json", "application/xml"}
    )
    public List<SinhVien> getDanhSach() {
        return Arrays.asList(
                new SinhVien("SV001", "Nguyen Van A", 8.5),
                new SinhVien("SV002", "Tran Thi B", 7.2),
                new SinhVien("SV003", "Le Van C", 9.0)
        );
    }
}