package spring.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import spring.model.Cities;

@Repository
public interface CitiesRepository extends JpaRepository<Cities, Integer> {


    Optional<Cities> findByIbgeCode(Integer ibgeCode);
}
