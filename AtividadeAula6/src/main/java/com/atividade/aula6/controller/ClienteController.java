package com.atividade.aula6.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atividade.aula6.domain.Cliente;
import com.atividade.aula6.repository.ClienteRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Endpoints para gerenciamento de clientes")
public class ClienteController {

	@Autowired
	private ClienteRepository clienteRepository;

	@GetMapping
	@Operation(summary = "Lista todos os clientes", description = "Retorna uma lista com todos os clientes cadastrados.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Operação bem-sucedida") })
	public ResponseEntity<List<Cliente>> listarTodos() {
		return ResponseEntity.ok(clienteRepository.findAll());
	}

	@PostMapping
	@Operation(summary = "Cadastra um novo cliente", description = "Cria um novo cliente no sistema, incluindo seu endereço.")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
			@ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos") })
	public ResponseEntity<Cliente> cadastrar(@Valid @RequestBody Cliente cliente) {
		Cliente novoCliente = clienteRepository.save(cliente);
		return ResponseEntity.status(201).body(novoCliente);
	}
}