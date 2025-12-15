package com.gabrielbirck.nubankdesafio.Class.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ContactDTO {

    private String phoneNumber;
    private String email;
    private Long clientId;
}
