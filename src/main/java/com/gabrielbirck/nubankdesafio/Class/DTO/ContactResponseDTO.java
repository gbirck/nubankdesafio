package com.gabrielbirck.nubankdesafio.Class.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ContactResponseDTO {

    private Long id;
    private String phoneNumber;
    private String email;
    private Long clientId;
}
