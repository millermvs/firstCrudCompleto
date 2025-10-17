package br.com.estudo.domain.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.estudo.domain.dtos.AtualizarClienteRequestDto;
import br.com.estudo.domain.dtos.AtualizarClienteResponseDto;
import br.com.estudo.domain.dtos.CadastrarClienteRequestDto;
import br.com.estudo.domain.dtos.CadastrarClienteResponseDto;
import br.com.estudo.domain.dtos.ConsultarClientesResponseDto;
import br.com.estudo.domain.dtos.ExcluirClienteRequestDto;
import br.com.estudo.domain.dtos.ExcluirClienteResponseDto;
import br.com.estudo.domain.entities.Cliente;
import br.com.estudo.infrastructure.repositories.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	public CadastrarClienteResponseDto cadastrarCliente(CadastrarClienteRequestDto request) {

		var cliente = new Cliente();

		cliente.setNome(request.getNome());
		cliente.setTelefone(request.getTelefone());

		clienteRepository.save(cliente);

		var response = new CadastrarClienteResponseDto();
		response.setId(cliente.getId());
		response.setNome(cliente.getNome());
		response.setTelefone(cliente.getTelefone());

		return response;
	}

	public List<ConsultarClientesResponseDto> consultar(String nome) {

		var clientesFound = clienteRepository.findNome("%" + nome + "%");

		if (clientesFound.isEmpty()) {
			return null;
		} else {

			List<ConsultarClientesResponseDto> listResponse = new ArrayList<ConsultarClientesResponseDto>();

			for (var i = 0; i < clientesFound.size(); i++) {
				var dtoItem = new ConsultarClientesResponseDto();
				dtoItem.setId(clientesFound.get(i).getId());
				dtoItem.setNome(clientesFound.get(i).getNome());
				dtoItem.setTelefone(clientesFound.get(i).getTelefone());

				listResponse.add(dtoItem);
			}
			return listResponse;
		}

	}

	public AtualizarClienteResponseDto atualizarCliente(AtualizarClienteRequestDto request) {

		var clienteFound = clienteRepository.findById(request.getId());

		if (clienteFound.isEmpty()) {
			return null;
		} else {

			var cliente = clienteFound.get();
				
			cliente.setNome(request.getNome());
			cliente.setTelefone(request.getTelefone());

			var clienteAtualizado = clienteRepository.save(cliente);

			var response = new AtualizarClienteResponseDto();

			response.setId(clienteAtualizado.getId());
			response.setNome(clienteAtualizado.getNome());
			response.setTelefone(clienteAtualizado.getTelefone());

			return response;
		}

	}
	
	public ExcluirClienteResponseDto exluirCliente(ExcluirClienteRequestDto request) {
		
		var clienteFound = clienteRepository.findById(request.getId());
		
		if (clienteFound.isEmpty()) {
			return null;
		} else {
			
			clienteRepository.deleteById(request.getId());
			
			var response = new ExcluirClienteResponseDto();
			response.setResposta("cliente excluído do sistema");
			return response;
		}
		
		
	}

}
