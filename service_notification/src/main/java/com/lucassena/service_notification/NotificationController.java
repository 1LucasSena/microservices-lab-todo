package com.lucassena.service_notification;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class NotificationController {

  @PostMapping
  public ResponseEntity<Void> sendNotification(@RequestBody NotificationRequest request) {
    System.out.println("--------------------------------------------------");
    System.out.println("📩 Notificação recebida para: " + request.email());
    System.out.println("📝 Conteúdo: " + request.message());
    System.out.println("--------------------------------------------------");

    return ResponseEntity.ok().build();
  }
}