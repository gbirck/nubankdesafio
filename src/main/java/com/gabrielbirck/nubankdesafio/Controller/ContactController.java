package com.gabrielbirck.nubankdesafio.Controller;

import com.gabrielbirck.nubankdesafio.Class.Client;
import com.gabrielbirck.nubankdesafio.Class.Contact;
import com.gabrielbirck.nubankdesafio.Class.DTO.ContactDTO;
import com.gabrielbirck.nubankdesafio.Repository.ClientRepository;
import com.gabrielbirck.nubankdesafio.Service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/contatos")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @Autowired
    private ClientRepository clientRepository;

    @PostMapping
    public ResponseEntity<?> saveContact(@RequestBody ContactDTO dto) {
        Optional<Client> clientOpt = clientRepository.findById(dto.getClientId());
        if (clientOpt.isPresent()) {
            Contact contact = new Contact();
            contact.setPhoneNumber(dto.getPhoneNumber());
            contact.setEmail(dto.getEmail());
            contact.setClients(clientOpt.get());

            contactService.saveContact(contact);

            return ResponseEntity.status(HttpStatus.CREATED).body(contact);

        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cliente não encontrado");
        }
    }
}

