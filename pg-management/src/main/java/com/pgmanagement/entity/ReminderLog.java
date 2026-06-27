package com.pgmanagement.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "reminder_log")
public class ReminderLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @ManyToOne
    @JoinColumn(name = "rent_payment_id")
    private RentPayment rentPayment;

    private String phoneNumber;

    // SMS / WHATSAPP
    private String channel;

    @Column(length = 1000)
    private String message;

    // SENT / FAILED
    private String status;

    private LocalDateTime sentTime;

    // Provider response id
    private String providerMessageId;

    public ReminderLog() {
    }

    // Generate getters and setters
}