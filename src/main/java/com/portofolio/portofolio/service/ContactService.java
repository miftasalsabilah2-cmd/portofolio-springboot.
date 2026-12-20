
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
        return message;
    }

    public List<ContactMessage> getAllMessages() {
        return messages;
    }
}
