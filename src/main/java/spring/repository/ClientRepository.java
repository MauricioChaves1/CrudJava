package spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import spring.model.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client,Integer> {
    
    List<Client> findByDeletedAtIsNull();

    Optional<Client> findByIdAndDeletedAtIsNull(Integer id);

    Boolean existsByDocument(String document);

    boolean existsByEmailAndIdNot(String email, Integer id);
}
