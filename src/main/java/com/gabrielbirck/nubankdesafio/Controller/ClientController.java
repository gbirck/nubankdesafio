package com.gabrielbirck.nubankdesafio.Controller;

import com.gabrielbirck.nubankdesafio.Class.Client;
import com.gabrielbirck.nubankdesafio.Class.DTO.ClientDTO;
import com.gabrielbirck.nubankdesafio.Class.DTO.ClientResponseDTO;
import com.gabrielbirck.nubankdesafio.Class.DTO.ContactResponseDTO;
import com.gabrielbirck.nubankdesafio.Service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<Client> saveClient(@RequestBody ClientDTO dto) {
        Client newClient = clientService.saveClient(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newClient);
    }

    @GetMapping
    public ResponseEntity<List<ClientResponseDTO>> getAllClients() {
        return ResponseEntity.ok().body(clientService.listClients());
    }

    @GetMapping("/{id}/contatos")
    public ResponseEntity<List<ContactResponseDTO>> getAllContactsByClient(@PathVariable Long id) {
        return ResponseEntity.ok().body(clientService.listContactByClient(id));
    }
}
