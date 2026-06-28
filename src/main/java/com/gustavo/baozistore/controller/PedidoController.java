package com.gustavo.baozistore.controller;


import com.gustavo.baozistore.entity.Pedido;
import com.gustavo.baozistore.entity.Product;
import com.gustavo.baozistore.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping("/pedidos")
    public List<Pedido> getAllPedidos(){
        return pedidoRepository.findAll();
    }

    @GetMapping("/pedidos/{id}")
    public Optional<Pedido> getProductId(@PathVariable Long id){
        return pedidoRepository.findById(id);
    }

    @PostMapping("/pedidos")
    public Pedido savePedido(@RequestBody Pedido pedido){
        return pedidoRepository.save(pedido);
    }

    @DeleteMapping("/pedidos/{id}")
    public void deletePedido(@PathVariable Long id){
        pedidoRepository.deleteById(id);
    }

    @PutMapping("/pedidos/{id}")
    public Pedido updatePedido(@PathVariable Long id, @RequestBody Pedido updatePedido){
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setClient(updatePedido.getClient());
        pedido.setQuantity(updatePedido.getQuantity());
        pedido.setProduct(updatePedido.getProduct());
        return pedidoRepository.save(pedido);
    }
}
