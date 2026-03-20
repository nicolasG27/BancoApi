package com.banco.service;

import com.banco.exception.CaracterFaltante;
import com.banco.model.Cliente;
import com.banco.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ClienteService {
    //Se le inyecta una dependencia. Repositorio.
    private final ClienteRepository clienteRepository;

    public ClienteService (ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> getClientes(){
        return clienteRepository.getClientes();
    }

    public Cliente guardarCliente(Cliente cliente) {

        boolean validEmail = cliente. getEmail().contains("@");
        if (!validEmail){
            throw new CaracterFaltante("El email debe contener @");
        }

        return clienteRepository.guardarCliente(cliente);
    }
}
//log.info es ir explicando que pasó al cliente
//log.warn es para excepciones
