package edu.kh.istad.b02m2restapi.repository;

import edu.kh.istad.b02m2restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}


