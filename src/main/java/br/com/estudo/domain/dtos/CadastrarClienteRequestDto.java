package br.com.estudo.domain.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarClienteRequestDto {
	
	private String nome;
	private String telefone;

}
