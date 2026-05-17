package com.meditrack.doctors.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Doctor { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @NotBlank private String fullName; @NotBlank private String specialization; private String phone; @Email private String email; private String availableDays; private String availableTime; }
