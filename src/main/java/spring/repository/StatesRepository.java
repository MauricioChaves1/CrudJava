package spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import spring.model.States;

@Repository
public interface StatesRepository extends JpaRepository<States,Integer> {
    
}
