package com.gustavo.baozistore.repository;

import com.gustavo.baozistore.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
