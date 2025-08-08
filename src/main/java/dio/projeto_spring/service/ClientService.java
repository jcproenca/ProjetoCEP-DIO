package dio.projeto_spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dio.projeto_spring.client.ViaCepClient;
import dio.projeto_spring.model.Client;
import dio.projeto_spring.model.Endereco;
import dio.projeto_spring.repository.ClientRepository;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clienteRepository;
    @Autowired
    private ViaCepClient viaCepClient;
    public Client cadastrarCliente(Client cliente) {
        Endereco enderecoViaCep = viaCepClient.buscarEnderecoPorCep(cliente.getEndereco().getCep()); // função criada no viacepclient
        enderecoViaCep.setComplemento(cliente.getEndereco().getComplemento()); // é por causa dessa linha acima que a ideia do projeto funciona, fazendo com que, apenas com o cep, seja possível saber todas as outras informações
        cliente.setEndereco(enderecoViaCep);
        return clienteRepository.save(cliente); // salva no banco de dados (proveniente do JPA)
    }
    public List<Client> listarClientes() {
        return clienteRepository.findAll(); // função do propria jpa tb, que retorna todos os clients
    }
    public Client atualizarCliente(Long id, Client clienteAtualizado) {
        Client clienteExistente = clienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        clienteExistente.setNome(clienteAtualizado.getNome());
        clienteExistente.setEmail(clienteAtualizado.getEmail());
        clienteExistente.setTelefone(clienteAtualizado.getTelefone());
        Endereco novoEndereco = clienteAtualizado.getEndereco();
        if (novoEndereco != null && novoEndereco.getCep() != null) {
            Endereco enderecoViaCep = viaCepClient.buscarEnderecoPorCep(novoEndereco.getCep());
            enderecoViaCep.setComplemento(novoEndereco.getComplemento());
            enderecoViaCep.setUnidade(novoEndereco.getUnidade());
            clienteExistente.setEndereco(enderecoViaCep);
        }
        return clienteRepository.save(clienteExistente); // sempre termina com o save no baco de dados
    }
    public void deletarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
    clienteRepository.deleteById(id);
    }
}

