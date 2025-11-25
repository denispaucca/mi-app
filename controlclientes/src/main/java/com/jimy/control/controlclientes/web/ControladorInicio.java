package com.jimy.control.controlclientes.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import com.jimy.control.controlclientes.service.ClienteService;

@Controller
public class ControladorInicio {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/")
    public String inicio(Model model){
        var clientes =clienteService.listarCliente();
        model.addAttribute("clientes", clientes);
        return "index";

    }

}
