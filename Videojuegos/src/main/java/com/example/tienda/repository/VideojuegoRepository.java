package com.example.tienda.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tienda.model.Genero;
import com.example.tienda.model.Videojuego;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Integer>{
	List<Videojuego> getByGenero(Genero genero);
	List<Videojuego> enOfertaTrue();
	List<Videojuego> getByGeneroAndEnOfertaTrue(Genero genero);
}
