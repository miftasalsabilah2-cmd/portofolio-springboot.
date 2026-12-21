
package com.portofolio.portofolio.service;

import com.portofolio.portofolio.model.ContactMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    private final List<ContactMessage> messages = new ArrayList<>();

    public ContactMessage saveMessage(ContactMessage message) {
    messages.add(message);

    System.out.println("===== PESAN BARU MASUK =====");
    System.out.println("Nama  : " + message.getNama());
    System.out.println("Email : " + message.getEmail());
    System.out.println("Pesan : " + message.getPesan());
    System.out.println("Total pesan masuk: " + messages.size());
    System.out.println("============================");

    return message;
}
}
