package com.gabrielbirck.nubankdesafio.Service;

import com.gabrielbirck.nubankdesafio.Class.Client;
import com.gabrielbirck.nubankdesafio.Class.Contact;
import com.gabrielbirck.nubankdesafio.Class.DTO.ClientDTO;
import com.gabrielbirck.nubankdesafio.Class.DTO.ClientResponseDTO;
import com.gabrielbirck.nubankdesafio.Class.DTO.ContactResponseDTO;
import com.gabrielbirck.nubankdesafio.Repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client saveClient(ClientDTO dto) {
        Client client = new Client();
        client.setName(dto.getName());

        if (dto.getContacts() != null && !dto.getContacts().isEmpty()) {
            List<Contact> contacts = dto.getContacts().stream().map(c -> {
                Contact contact = new Contact();
                contact.setPhoneNumber(c.getPhoneNumber());
                contact.setEmail(c.getEmail());
                contact.setClients(client);
                return contact;
            }).toList();
            client.setContacts(contacts);
        }

        return clientRepository.save(client);
    }

    public List<ClientResponseDTO> listClients() {
        return clientRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ContactResponseDTO> listContactByClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return client.getContacts().stream().map(c -> {
            ContactResponseDTO contact = new ContactResponseDTO();
            contact.setId(c.getId());
            contact.setPhoneNumber(c.getPhoneNumber());
            contact.setEmail(c.getEmail());
            contact.setClientId(id);
            return contact;
        }).collect(Collectors.toList());
    }

    public ClientResponseDTO toDTO(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());

        List<ContactResponseDTO> contacts = client.getContacts().stream().map(c -> {
            ContactResponseDTO contact = new ContactResponseDTO();
            contact.setId(c.getId());
            contact.setPhoneNumber(c.getPhoneNumber());
            contact.setEmail(c.getEmail());
            contact.setClientId(client.getId());
            return contact;
        }).toList();
        dto.setContacts(contacts);

        return dto;
    }
}
