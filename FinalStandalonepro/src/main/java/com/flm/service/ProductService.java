package com.flm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.Exception.ProductNotFoundException;
import com.flm.entity.ProductEnt;
import com.flm.repositary.ProductRepos;

import jakarta.transaction.Transactional;
@Component
public class ProductService {
 @Autowired
 private ProductRepos prd;
 @Transactional
 public ProductEnt proSave(ProductEnt pr)
 {
	return prd.save(pr);
 }
 @Transactional
 public ProductEnt proUpdate(ProductEnt pr)
 {
	return prd.save(pr);
 }
 @Transactional
 public void prodelete(int id)
 {
	 prd.deleteById(id);
 }
 public List<ProductEnt> proGetAll(){
	 return prd.findAll();
 }
 public ProductEnt proGetone(int id) throws ProductNotFoundException
 {
	 Optional<ProductEnt> ent=prd.findById(id);
	if(ent.isPresent())
		 return ent.get();
	throw new ProductNotFoundException("product not FOund");
	 
 }
}
