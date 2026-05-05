package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Productos;
import com.example.demo.repository.ProductosRepository; 
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProductosService{   

    @Autowired
	private ProductosRepository repo;

	public List<Productos> getAll() {
		return repo.findAll();
	}

	public void save(Productos productos) {
		repo.save(productos);
	}

	public Productos getById(Integer id) {
		return repo.findById(id).get();
	}

	public void delete(Integer id) {
		repo.deleteById(id);
	}
}