package com.meditrack.notifications.model;
import lombok.*; import java.time.LocalDateTime;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder public class NotificationResponse { private String status; private String recipient; private String subject; private LocalDateTime sentAt; }
