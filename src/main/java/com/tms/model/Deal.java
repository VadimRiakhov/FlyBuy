package com.tms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "deals")
public class Deal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "trip_id")
    private Long tripId;
    @Column(name = "order_id")
    private Long orderId;
    @Column(name = "buyer_id")
    private Long buyerId;
    @Column(name = "traveler_id")
    private Long travelerId;
    @Column(name = "deal_status")
    private String dealStatus;
}
