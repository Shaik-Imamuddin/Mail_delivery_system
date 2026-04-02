package com.example.demo.controller;

import com.example.demo.model.Model;
import com.example.demo.service.MailService;

import java.security.Provider.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mail")
@CrossOrigin(origins = "*")
public class EmailController {

    @Autowired
    private MailService emailService;

    @PostMapping("/send")
    public String sendMail(@RequestBody Model request) {
        emailService.sendBulkMail(request);
        return "Mail sent successfully!";
    }
}