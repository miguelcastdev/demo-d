package com.example.demo.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Productos;
import com.example.demo.service.ProductosService;

@RestController
@RequestMapping("productos")
@CrossOrigin(origins = "*", methods= {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
public class ProductosController {

    @Autowired
    private ProductosService service;

    @GetMapping
    public List<Productos> getAll() {
        return service.getAll();
    }

    @GetMapping("{id}")
    public ResponseEntity<Productos> getById(@PathVariable int id) {
        Productos producto = service.getById(id);
        return new ResponseEntity<>(producto, HttpStatus.OK);
    }

    @PostMapping
    public void registrar(@RequestBody Productos producto) {
        service.save(producto);
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@RequestBody Productos producto, @PathVariable int id) {
        try {
            Productos auxProducto = service.getById(id);
            producto.setId(auxProducto.getId());
            service.save(producto);
            return new ResponseEntity<>("Updated record", HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>("The record with the id provided is not found in the database", HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
