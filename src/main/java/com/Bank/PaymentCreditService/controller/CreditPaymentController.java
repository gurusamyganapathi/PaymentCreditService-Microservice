package com.Bank.PaymentCreditService.controller;

import com.Bank.PaymentCreditService.dto.PaymentRequest;
import com.Bank.PaymentCreditService.dto.PaymentResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/payment")
public class CreditPaymentController {

    @PostMapping("/process")
    public String processPayment(@RequestBody PaymentRequest request) {

        if ("CREDIT".equalsIgnoreCase(request.getMode())) {
            return "Credit Payment Successful for amount " + request.getAmount();
        }

        return "Invalid Payment Mode";
    }
}
