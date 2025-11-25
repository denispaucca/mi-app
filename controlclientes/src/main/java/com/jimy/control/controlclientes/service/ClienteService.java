package com.jimy.control.controlclientes.service;

import java.util.List;

import com.jimy.control.controlclientes.domain.Cliente;

public interface ClienteService {
    public List<Cliente> listarCliente();

    public void guardarCliente(Cliente cliente);

    public void eliminarCliente(Cliente cliente);

    public Cliente encontrarCliente(Cliente cliente);

}
