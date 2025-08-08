package dio.projeto_spring.model;



import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // GeneratedValue faz o ID ser automático e IDENTITY é para que o id autoincremente.
    private long id;
    private String nome;
    private String email;
    private String telefone;
    @Embedded
    private Endereco endereco;
    public Endereco getEndereco() {
        return endereco;
    }
    public long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    public void setId(long id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
