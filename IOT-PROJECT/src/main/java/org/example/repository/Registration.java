package org.example.repository;

import java.util.Optional;

import org.example.entity.Register;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface Registration extends JpaRepository<Register,Integer>{
	
	Optional<Register> findByEmailId(String EmailId);
	
}
