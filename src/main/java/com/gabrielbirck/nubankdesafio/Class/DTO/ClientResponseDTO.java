package com.gabrielbirck.nubankdesafio.Class.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClientResponseDTO {

    private Long id;
    private String name;
    private List<ContactResponseDTO> contacts;
}
