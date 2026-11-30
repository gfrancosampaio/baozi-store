package com.baozi.store.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozi.store.entity.Pedido;
import com.baozi.store.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	@Autowired
	private PedidoRepository pedidoRepository;
	
	//Criar pedido
	@PostMapping
	public Pedido criarPedido(@RequestBody Pedido pedido) {
		return pedidoRepository.save(pedido);
	}
	
	//Listar todos os pedidos
	@GetMapping
	public List<Pedido> listarPedidos() {
		return pedidoRepository.findAll();
	}
	
	//Consultar pedido por ID
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id) {
		Optional<Pedido> pedido = pedidoRepository.findById(id);
		if (pedido.isPresent()) {
			return ResponseEntity.ok(pedido.get());
		}
		return ResponseEntity.notFound().build();
	}
	
	// Atualizar pedido (PUT)
	@PutMapping("/{id}")
	public ResponseEntity<Pedido> atualizarPedido(@PathVariable Long id, @RequestBody Pedido pedidoAtualizado) {
		Optional<Pedido> pedidoExistente = pedidoRepository.findById(id);
		if (pedidoExistente.isPresent()) {
			Pedido pedido = pedidoExistente.get();
			pedido.setClienteId(pedidoAtualizado.getClienteId());
			pedido.setProdutoId(pedidoAtualizado.getProdutoId());
			pedido.setQuantidade(pedidoAtualizado.getQuantidade());
			Pedido pedidoSalvo = pedidoRepository.save(pedido);
			return ResponseEntity.ok(pedidoSalvo);
		}
		return ResponseEntity.notFound().build();
	}
		
	//Apagar pedido
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarPedido(@PathVariable Long id) {
		if (pedidoRepository.existsById(id)) {
			pedidoRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
