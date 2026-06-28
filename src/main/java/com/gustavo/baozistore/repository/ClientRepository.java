package com.gustavo.baozistore.repository;

import com.gustavo.baozistore.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
