package io.github.kalyan_matha.paymentsapi.payment;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import io.github.kalyan_matha.paymentsapi.payment.dto.CreatePaymentRequest;
import io.github.kalyan_matha.paymentsapi.payment.dto.PaymentResponse;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {
    
    @Mock 
    PaymentRepository repository;

    @InjectMocks
    PaymentService service;

    @Test 
    void create_setsPendingStatusAndReturnsResponse() {
        // Arrange: make save() return what is was given, plus an id
        when(repository.save(any(Payment.class))).thenAnswer(invocation -> {
            Payment p = invocation.getArgument(0);
            p.setId(UUID.randomUUID());
            return p;
        });
        var request = new CreatePaymentRequest("Test User", new BigDecimal("125.50"), "USD");

        // Act
        PaymentResponse response = service.create(request);

        // Assert
        assertThat(response.id()).isNotNull();
        assertThat(response.status()).isEqualTo(PaymentStatus.PENDING);
        assertThat(response.amount()).isEqualByComparingTo(new BigDecimal("125.50"));
        verify(repository).save(any(Payment.class));
    }

    @Test
    void get_ThrowsWhenPaymentMissing() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(java.util.Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> service.get(id))
            .isInstanceOf(PaymentNotFoundException.class);
    }

    @Test
    void get_ReturnsPaymentWhenFound() {
        // Arrange
        UUID id = UUID.randomUUID();
        Payment payment = new Payment();
        payment.setId(id);
        when(repository.findById(id)).thenReturn(java.util.Optional.of(payment));

        // Act
        PaymentResponse response = service.get(id);

        // Assert
        assertThat(response.id()).isEqualTo(id);
    }

    @Test
    void list_MapsAllPayments() {
        // Arrange
        Payment payment1 = new Payment();
        payment1.setId(UUID.randomUUID());
        Payment payment2 = new Payment();
        payment2.setId(UUID.randomUUID());
        when(repository.findAll()).thenReturn(java.util.List.of(payment1, payment2));

        // Act
        var responses = service.list();

        // Assert
        assertThat(responses).hasSize(2);
        assertThat(responses).extracting(PaymentResponse::id)
            .containsExactlyInAnyOrder(payment1.getId(), payment2.getId());
    }
}
