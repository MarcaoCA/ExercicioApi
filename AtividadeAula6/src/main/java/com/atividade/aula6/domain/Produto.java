package com.atividade.aula6.domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "produto")
@Schema(description = "Representa um produto disponível no catálogo.")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_produto", nullable = false)
	@Schema(description = "Identificador único do produto.", example = "42")
	private Long id;

	@NotBlank(message = "A descrição é obrigatória")
	@Column(name = "descricao", nullable = false)
	@Schema(description = "Descrição detalhada do produto.", example = "Smartphone 5G Tela 6.5 polegadas", required = true)
	private String descricao;

	@NotNull(message = "O valor declarado é obrigatório")
	@Column(name = "Valor", nullable = false)
	@Schema(description = "Preço do produto.", example = "1999.90", required = true)
	private Double Valor;
	@ManyToMany(mappedBy = "produtos")
	@JsonIgnore
	private List<Pedido> pedido = new ArrayList<>();

	public List<Pedido> getPedido() {
		return pedido;
	}

	public void setPedido(List<Pedido> pedido) {
		this.pedido = pedido;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Double getValor() {
		return Valor;
	}

	public void setValor(Double valor) {
		Valor = valor;
	}

}
