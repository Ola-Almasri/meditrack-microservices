package com.meditrack.notifications.dto;
import jakarta.validation.constraints.NotBlank; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor public class NotificationRequest { @NotBlank private String recipient; @NotBlank private String subject; @NotBlank private String message; }
