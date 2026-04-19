package org.example.it210_session09.bai4.controller;

import org.example.it210_session09.bai4.model.SellerRegistration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register-seller")
// 1. Khai báo: Báo cho Spring biết "sellerForm" là một biến cần được nuôi sống trong Session
@SessionAttributes("sellerForm")
public class SellerRegistrationController {

    @ModelAttribute("sellerForm")
    public SellerRegistration setUpForm() {
        return new SellerRegistration();
    }

    @GetMapping("/step1")
    public String showStep1() {
        return "wizard/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("sellerForm") SellerRegistration form) {
        return "redirect:/register-seller/step2";
    }

    @GetMapping("/step2")
    public String showStep2() {
        return "wizard/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("sellerForm") SellerRegistration form) {
        return "redirect:/register-seller/step3";
    }

    @GetMapping("/step3")
    public String showStep3() {
        return "wizard/step3";
    }

    @PostMapping("/step3")
    public String processStep3(@ModelAttribute("sellerForm") SellerRegistration form,
                               SessionStatus sessionStatus) { // Inject SessionStatus

        sessionStatus.setComplete();

        return "redirect:/register-seller/success";
    }
}