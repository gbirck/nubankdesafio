package com.gabrielbirck.nubankdesafio.Repository;

import com.gabrielbirck.nubankdesafio.Class.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
