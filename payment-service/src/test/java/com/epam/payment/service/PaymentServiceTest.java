package com.epam.payment.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.epam.payment.entity.Payment;
import com.epam.payment.model.PaymentDto;
import com.epam.payment.repository.PaymentRepository;

@ExtendWith(SpringExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private Payment payment;
    private PaymentDto paymentDto;

    @BeforeEach
    void beforeEach() {
        MockitoAnnotations.openMocks(this);

        paymentDto = new PaymentDto();
        paymentDto.setId(111111);
        paymentDto.setModeOfPayment("Credit Card");
        paymentDto.setStatus("Success");

        payment = new Payment();
        payment.setId(111111);
        payment.setModeOfPayment("Credit Card");
        payment.setStatus("Success");
    }

    @Test
    void addPaymentTest() {

        // ✅ VERY IMPORTANT FIX
        Mockito.when(paymentRepository.save(ArgumentMatchers.any(Payment.class)))
                .thenReturn(payment);

        Payment paymentEntity = paymentService.addPayment(paymentDto);

        Assertions.assertAll(
                () -> assertNotNull(paymentEntity),
                () -> assertEquals("Success", paymentEntity.getStatus())
        );
    }
}
