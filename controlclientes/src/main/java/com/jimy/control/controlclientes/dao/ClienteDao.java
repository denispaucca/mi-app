package com.jimy.control.controlclientes.dao;

import org.springframework.data.repository.CrudRepository;

import com.jimy.control.controlclientes.domain.Cliente;

public interface ClienteDao extends CrudRepository<Cliente, Long>{

}
