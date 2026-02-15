package com.Ayan_Sports.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.Ayan_Sports.entites.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
