package com.baozi.store.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozi.store.entity.Cliente;
import com.baozi.store.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	//Criar cliente
	@PostMapping
	public Cliente criarCliente(@RequestBody Cliente cliente) {
		return clienteRepository.save(cliente);
	}
	
	//Listar todos os clientes
	@GetMapping
	public List<Cliente> listarClientes() {
		return clienteRepository.findAll();
	}
	
	//Consultar cliente por ID
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Long id) {
		Optional<Cliente> cliente = clienteRepository.findById(id);
		if (cliente.isPresent()) {
			return ResponseEntity.ok(cliente.get());
		}
		return ResponseEntity.notFound().build();
	}
	
	//Atualizar cliente
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteAtualizado) {
		Optional<Cliente> clienteExistente = clienteRepository.findById(id);
		if (clienteExistente.isPresent()) {
			Cliente cliente = clienteExistente.get();
			cliente.setNome(clienteAtualizado.getNome());
			cliente.setClienteDesde(clienteAtualizado.getClienteDesde());
			Cliente clienteSalvo = clienteRepository.save(cliente);
			return ResponseEntity.ok(clienteSalvo);
		}
		return ResponseEntity.notFound().build();
	}
	
	//Apagar cliente
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
		if (clienteRepository.existsById(id)) {
			clienteRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
