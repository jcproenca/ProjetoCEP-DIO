package dio.projeto_spring.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import dio.projeto_spring.model.Client;
public interface ClientRepository extends JpaRepository<Client, Long> {
    // o jpa repositry vai fornencer tudo aquilo que a gente precisa para manipular o banco de dados através do java
}

