package com.gabrielbirck.nubankdesafio.Repository;

import com.gabrielbirck.nubankdesafio.Class.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
