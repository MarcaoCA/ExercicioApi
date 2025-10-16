package com.atividade.aula6.domain;

import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Cliente")
@Schema(description = "Representa um cliente no sistema.")
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cliente")
	@Schema(description = "Identificador único do cliente.", example = "1")
	private Long id;

	@NotBlank(message = "O nome do cliente é obrigatório.")
	@Size(max = 60, message = "O nome do cliente não pode exceder 60 caracteres.")
	@Column(name = "nome_cliente", nullable = false)
	@Schema(description = "Nome completo do cliente.", example = "João da Silva", required = true)
	private String nome;

	@NotBlank(message = "O CPF é obrigatório.")
	@Column(name = "cpf_cliente", nullable = false, unique = true)
	@Schema(description = "CPF do cliente (sem pontuação).", example = "12345678901", required = true)
	private String cpf;

	@NotBlank(message = "O e-mail é obrigatório.")
	@Column(name = "email_cliente", nullable = false, unique = true)
	@Schema(description = "Endereço de e-mail do cliente.", example = "joao.silva@example.com", required = true)
	private String email;

	@Valid
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "id_endereço", referencedColumnName = "id")
	@Schema(description = "Endereço associado ao cliente.")
	private Endereco endereco;

	@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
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

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
