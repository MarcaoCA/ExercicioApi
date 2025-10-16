package com.atividade.aula6.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Endereco")
@Schema(description = "Representa o endereço de um cliente.")
public class Endereco {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "Identificador único do endereço.", example = "1")
	private Long id;

	@NotBlank(message = "O endereço é obrigatorio")
	@Column(name = "logradouro", nullable = false)
	@Schema(description = "Nome da rua, avenida, etc.", example = "Avenida Brasil, 1500", required = true)
	private String logradouro;

	@NotBlank(message = "O bairro é obrigatorio")
	@Column(name = "bairro", nullable = false)
	@Schema(description = "Bairro onde o endereço está localizado.", example = "Centro", required = true)
	private String bairro;

	@NotBlank(message = "O complemento é obrigatorio")
	@Column(name = "complemento", nullable = false)
	@Schema(description = "Complemento do endereço (apartamento, bloco, etc.).", example = "Apto 101", required = true)
	private String complemento;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

}
