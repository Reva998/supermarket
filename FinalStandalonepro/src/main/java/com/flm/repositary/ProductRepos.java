package com.flm.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flm.entity.ProductEnt;

public interface ProductRepos extends JpaRepository<ProductEnt, Integer> {

}
