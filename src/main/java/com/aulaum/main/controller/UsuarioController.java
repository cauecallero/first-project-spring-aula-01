/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aulaum.main.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Aluno
 */
public class UsuarioController {
    @GetMapping("/perfil")
    public String perfil(Model model) {
        model.addAttribute("nome", "Caue Callero");
        model.addAttribute("curso", "Tecnico em Desenvolvimento de Sistemas");
        model.addAttribute("linguagemFavorita", "python");
        return "perfil";
    }
} 
