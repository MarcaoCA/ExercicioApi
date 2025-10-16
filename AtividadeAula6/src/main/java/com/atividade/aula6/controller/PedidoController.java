package com.atividade.aula6.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atividade.aula6.domain.Pedido;
import com.atividade.aula6.repository.PedidoRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
@Tag(name = "Pedidos", description = "Endpoints para gerenciamento de pedidos")
public class PedidoController {

	@Autowired
	private PedidoRepository pedidoRepository;

	@GetMapping
	@Operation(summary = "Lista todos os pedidos", description = "Retorna uma lista com todos os pedidos realizados.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Operação bem-sucedida") })
	public ResponseEntity<List<Pedido>> listarTodos() {
		return ResponseEntity.ok(pedidoRepository.findAll());
	}

	@PostMapping
	@Operation(summary = "Cria um novo pedido", description = "Registra um novo pedido associado a um cliente e contendo uma lista de produtos.")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Pedido criado com sucesso"),
			@ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos") })
	public ResponseEntity<Pedido> criarPedido(@Valid @RequestBody Pedido pedido) {
		Pedido novoPedido = pedidoRepository.save(pedido);
		return ResponseEntity.status(201).body(novoPedido);
	}

}
