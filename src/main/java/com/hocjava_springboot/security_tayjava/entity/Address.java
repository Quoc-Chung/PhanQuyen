package com.hocjava_springboot.security_tayjava.entity;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_address")
public class Address extends AbstractEntity<Long> {

  private String apartmentNumber;
  private String floor;
  private String building;
  private String streetNumber;
  private String street;
  private String city;
  private String country;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  private User user;

  private Integer addressType;
}
