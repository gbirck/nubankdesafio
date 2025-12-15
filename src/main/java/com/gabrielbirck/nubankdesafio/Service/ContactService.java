package com.gabrielbirck.nubankdesafio.Service;

import com.gabrielbirck.nubankdesafio.Class.Contact;
import com.gabrielbirck.nubankdesafio.Repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

}
