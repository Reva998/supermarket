package com.flm.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.flm.Exception.ProductNotFoundException;
import com.flm.dop.ProductModel;
import com.flm.entity.ProductEnt;
import com.flm.service.ProductService;

@RestController
public class ProController {
@Autowired
private ProductService ps;
@PostMapping("/save")
public ProductEnt psave(@RequestBody ProductModel pr)
{
	ProductEnt pe=new ProductEnt(pr.getProduct_id(),pr.getProduct_name(),pr.getProduct_qunatity(),pr.getProduct_location());
	return ps.proSave(pe);
	
}
@PutMapping("/update")
public ProductEnt pupdate(@RequestBody ProductModel pr)
{
	ProductEnt pe=new ProductEnt(pr.getProduct_id(),pr.getProduct_name(),pr.getProduct_qunatity(),pr.getProduct_location());
	return ps.proUpdate(pe);
	
}

@GetMapping("/delete/{id}")
public  void pdelete(@PathVariable int id) {
	ps.prodelete(id);

}
@GetMapping("/getone/{id}")
public  ProductEnt pgetone(@PathVariable int id) throws ProductNotFoundException {
	return ps.proGetone(id);

}
@GetMapping("/getall")
public  List<ProductEnt> pgetall() {
	return ps.proGetAll();

}
}
