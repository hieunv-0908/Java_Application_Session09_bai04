package re.java_application_session09_bai04.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import re.java_application_session09_bai04.model.SellerRegisterDTO;

@Controller
@SessionAttributes("seller")
public class SellerController {

    // Tạo object ban đầu
    @ModelAttribute("seller")
    public SellerRegisterDTO init() {
        return new SellerRegisterDTO();
    }

    // ===== BƯỚC 1 =====
    @GetMapping("/register/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/register/step1")
    public String step1Post(@ModelAttribute("seller") SellerRegisterDTO dto) {
        // đã bind fullName, email
        return "redirect:/register/step2";
    }

    // ===== BƯỚC 2 =====
    @GetMapping("/register/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/register/step2")
    public String step2Post(@ModelAttribute("seller") SellerRegisterDTO dto) {
        // đã bind shopName, address
        return "redirect:/register/step3";
    }

    // ===== BƯỚC 3 =====
    @GetMapping("/register/step3")
    public String step3(Model model) {
        return "step3"; // hiển thị confirm
    }

    @PostMapping("/register/complete")
    public String complete(
            @ModelAttribute("seller") SellerRegisterDTO dto,
            SessionStatus status
    ) {

        // ===== LƯU DATABASE =====
        System.out.println(dto.getFullName());
        System.out.println(dto.getShopName());

        // ===== DỌN SESSION (QUAN TRỌNG) =====
        status.setComplete(); // xoá dữ liệu khỏi session

        return "redirect:/success";
    }
}