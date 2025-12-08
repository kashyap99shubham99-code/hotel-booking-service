package com.epam.payment.utility;

import org.springframework.stereotype.Component;

import com.epam.payment.entity.Payment;
import com.epam.payment.model.PaymentDto;

@Component
public class PaymentUtility implements Converter {

    @Override
    public Payment convert(PaymentDto paymentDto) {
        if (paymentDto == null) {
            return null;
        }

        Payment payment = new Payment();
        payment.setModeOfPayment(paymentDto.getModeOfPayment());
        payment.setStatus(paymentDto.getStatus());

        return payment;
    }
}
