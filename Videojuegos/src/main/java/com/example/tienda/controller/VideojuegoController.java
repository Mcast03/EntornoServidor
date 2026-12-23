package com.example.tienda.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.tienda.model.Genero;
import com.example.tienda.model.Videojuego;
import com.example.tienda.service.IVideojuegoService;

import jakarta.validation.Valid;

@RequestMapping("/videojuegos")
@Controller
public class VideojuegoController {
	@Autowired
	@Qualifier("videojuegoServiceImpl")
	IVideojuegoService videojuegoService;
	
	@GetMapping("")
	public String lista(Model model, @RequestParam (required=false) Genero genero, @RequestParam (defaultValue="false") boolean enOferta) {
		model.addAttribute("juegos", videojuegoService.filtrarPorGeneroYEnOferta(genero, enOferta));
		model.addAttribute("generos", genero.values());
		model.addAttribute("enOferta", enOferta);
		model.addAttribute("gElegido", genero);
		return "/videojuego/lista";
	}
	
	@GetMapping("/{id}")
	public String ficha(Model model, @PathVariable int id) {
		model.addAttribute("juego", videojuegoService.damePorId(id));
		return "/videojuego/ficha";
	}
	
	@PostMapping("/borrar/{id}")
	public String borrar(@PathVariable int id) {
		videojuegoService.borrarPorId(id);
		return "redirect: /videojuegos";
	}
	
	@GetMapping("/nueva")
	public String crear(Model model, Genero genero, Videojuego videojuego) {
		model.addAttribute("juego", videojuego);
		model.addAttribute("generos", genero.values());
		return"/videojuego/formulario";
	}
	
	@GetMapping("/editar/{id}")
	public String editar(@PathVariable int id, Genero genero, Model model) {
		model.addAttribute("juego", videojuegoService.damePorId(id));
		model.addAttribute("generos", genero.values());
		return "/videojuego/formulario";
	}
	

	@PostMapping("/guardar")
	public String borrar(@Valid Videojuego videojuego, BindingResult resultado, Genero genero, Model model) {
		
		if(resultado.hasErrors()) {
			model.addAttribute("juego", videojuego);
			model.addAttribute("generos", genero.values());
			return "videojuego/formulario";
		}
		
		videojuegoService.guardar(videojuego);
		return "redirect: /videojuegos";
	}
}
