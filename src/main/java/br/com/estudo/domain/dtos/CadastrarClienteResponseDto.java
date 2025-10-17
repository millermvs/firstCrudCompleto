package br.com.estudo.domain.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CadastrarClienteResponseDto {
	
	private Long id;
	private String nome;
	private String telefone;

}
