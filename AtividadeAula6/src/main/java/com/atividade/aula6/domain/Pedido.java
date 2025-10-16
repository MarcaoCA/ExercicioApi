package com.atividade.aula6.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Pedido")
@Schema(description = "Representa um pedido realizado por um cliente.")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "Identificador único do pedido.", example = "101")
	private Long id;

	@NotNull(message = "A data do pedido é obrigatória")
	@Column(name = "data_pedido", nullable = false)
	@Schema(description = "Data em que o pedido foi realizado.", example = "2025-10-26", required = true)
	private LocalDate dataPedido;
	
	@Column(name = "data_entrega", nullable = false)
	@Schema(description = "Data prevista para a entrega do pedido.", example = "2025-10-30")
	private LocalDate dataEntrega;

	@ManyToOne
	@JoinColumn(name = "id_cliente")
	@Schema(description = "Cliente que realizou o pedido.")
	private Cliente cliente;

	@ManyToMany
	@JoinTable(name = "pedido_produto", joinColumns = @JoinColumn(name = "id_pedido"), inverseJoinColumns = @JoinColumn(name = "id_produto"))

	private List<Produto> produtos = new ArrayList<>();

	public List<Produto> getProduto() {
		return produtos;
	}

	public void setProduto(List<Produto> produto) {
		this.produtos = produto;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(LocalDate dataPedido) {
		this.dataPedido = dataPedido;
	}

	public LocalDate getDataEntrega() {
		return dataEntrega;
	}

	public void setDataEntrega(LocalDate dataEntrega) {
		this.dataEntrega = dataEntrega;
	}

}
