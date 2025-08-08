package dio.projeto_spring.controller;
import dio.projeto_spring.model.Client;
import dio.projeto_spring.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClientController {
    @Autowired
    private ClientService clientservice;
    @PostMapping // POST do banco de dados
    public ResponseEntity<Client> cadastrar(@RequestBody Client cliente) { // ResponseEntity é a formataçao de respostas para HTTP
        Client salvo = clientservice.cadastrarCliente(cliente);
        return ResponseEntity.status(201).body(salvo); // status 201 significa que funcionou
    }
    @GetMapping // GET do banco de dados
    public ResponseEntity<List<Client>> listar() {
        return ResponseEntity.ok(clientservice.listarClientes());
    }
    @PutMapping("/{id}") // PUT do banco de dados com entrada no localhost /id específico
    public ResponseEntity<Client> atualizar(@PathVariable Long id, @RequestBody Client cliente) {
        Client atualizado = clientservice.atualizarCliente(id, cliente);
        return ResponseEntity.ok(atualizado);
    }
    @DeleteMapping("/{id}") // DELETE do banco de dados com entrada no localhost /id específico
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clientservice.deletarCliente(id);
        return ResponseEntity.
                noContent().
                build(); // nao precisa retornar nada pq eh so para deletar
    }

}

