package com.banco.controller;

import com.banco.model.Cliente;
import com.banco.service.ClienteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@Slf4j

public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> getClientes() {
        return ResponseEntity.ok(clienteService.getClientes());
        //return clienteService.getClientes(); esto es si lo hubiera puesto con ? en vez del responseEntity
    }

    @PostMapping
    public ResponseEntity<Cliente> guardarCliente(@RequestBody Cliente cliente){
        log.info("Guardamos cliente con nombre: " + cliente.getNombre()); //Es post
        return new ResponseEntity<>(clienteService.guardarCliente(cliente), HttpStatus.CREATED); //Endpoint
    }

}
