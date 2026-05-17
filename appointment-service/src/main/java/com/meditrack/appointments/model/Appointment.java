package com.meditrack.appointments.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder public class Appointment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @NotNull private Long patientId; @NotNull private Long doctorId; @NotNull private LocalDateTime appointmentDateTime; private String reason; @Enumerated(EnumType.STRING) private AppointmentStatus status; }
