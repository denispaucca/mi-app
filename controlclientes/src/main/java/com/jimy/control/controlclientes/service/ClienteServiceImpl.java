package com.jimy.control.controlclientes.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jimy.control.controlclientes.dao.ClienteDao;
import com.jimy.control.controlclientes.domain.Cliente;

@Service
public class ClienteServiceImpl implements ClienteService{
    @Autowired // inyectar clientedao para luego consumirlo
    private ClienteDao clienteDao;

    @Override
    public List<Cliente> listarCliente() {
       return (List<Cliente>) clienteDao.findAll();
    }

    @Override
    public void guardarCliente(Cliente cliente) {
       clienteDao.save(cliente);
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        clienteDao.delete(cliente);
    }

    @Override
    public Cliente encontrarCliente(Cliente cliente) {
        return clienteDao.findById(cliente.getIdPersona()).orElse(null);
    }

}
