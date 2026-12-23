package com.example.tienda.service;

import java.util.List;

import com.example.tienda.model.Genero;
import com.example.tienda.model.Videojuego;

public interface IVideojuegoService {
	List<Videojuego> dameTodas();
	Videojuego damePorId(int id);
	void guardar(Videojuego videojuego);
	void borrarPorId(int id);
	List <Videojuego> filtrarPorGeneroYEnOferta(Genero genero, boolean oferta);
}
