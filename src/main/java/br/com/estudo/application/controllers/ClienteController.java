package br.com.estudo.application.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.estudo.domain.dtos.AtualizarClienteRequestDto;
import br.com.estudo.domain.dtos.CadastrarClienteRequestDto;
import br.com.estudo.domain.dtos.ConsultarClientesRequestDto;
import br.com.estudo.domain.dtos.ExcluirClienteRequestDto;
import br.com.estudo.domain.services.ClienteService;

@RestController
@RequestMapping("/api/v1/cliente")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	@PostMapping("cadastrar")
	public ResponseEntity<?> post(@RequestBody CadastrarClienteRequestDto request) {
		var response = clienteService.cadastrarCliente(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("consultar")
	public ResponseEntity<?> post(@RequestBody ConsultarClientesRequestDto request) {
		var response = clienteService.consultar(request.getNome());

		return ResponseEntity.ok(response);
	}

	@PostMapping("atualizar")
	public ResponseEntity<?> post(@RequestBody AtualizarClienteRequestDto request) {
		var response = clienteService.atualizarCliente(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("excluir")
	public ResponseEntity<?> post(@RequestBody ExcluirClienteRequestDto request) {
		var response = clienteService.exluirCliente(request);
		return ResponseEntity.ok(response);
	}
}
