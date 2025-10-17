package br.com.estudo.domain.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AtualizarClienteRequestDto {
	
	private Long id;
	private String nome;
	private String telefone;

}
