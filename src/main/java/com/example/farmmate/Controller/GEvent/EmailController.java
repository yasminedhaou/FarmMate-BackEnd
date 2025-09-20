package com.example.farmmate.Controller.GEvent;
import com.example.farmmate.Services.GEvent.EmailServiceEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.web.bind.annotation.*;
import jakarta.mail.MessagingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/email")
@CrossOrigin("*")

public class EmailController {

    @Autowired
    private EmailServiceEvent emailService;
    @Autowired
    private JavaMailSenderImpl mailSender;

    @PostMapping("/send-ticket")
    public String sendTicketEmail(@RequestParam String toEmail, @RequestParam("pdfData") MultipartFile file) {
        try {
            // Convertir le fichier MultipartFile en tableau de bytes
            byte[] pdfData = file.getBytes();

            emailService.sendEmailWithPdf(
                    toEmail,
                    "Votre ticket d'événement 🎟️",
                    "<h2>Merci pour votre participation !</h2><p>Voici votre ticket ci-joint.</p>",
                    pdfData,
                    "ticket.pdf"
            );
            return "Email envoyé avec succès.";
        } catch (MessagingException | IOException e) {
            e.printStackTrace();
            return "Erreur lors de l'envoi du mail.";
        }
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendSimpleEmail(@RequestParam String to,
                                                  @RequestParam String subject,
                                                  @RequestParam String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("tonemail@gmail.com"); // Doit être le même que celui du fichier de config
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);
            return ResponseEntity.ok("Email envoyé avec succès !");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'envoi : " + e.getMessage());
        }
    }
}
