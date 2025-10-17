package br.com.estudo.domain.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConsultarClientesResponseDto {
	
	private Long id;
	private String nome;
	private String telefone;

}
