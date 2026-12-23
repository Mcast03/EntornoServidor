package com.example.tienda.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tienda.model.Genero;
import com.example.tienda.model.Videojuego;
import com.example.tienda.repository.VideojuegoRepository;

@Service
public class VideojuegoServiceOfertaImpl implements IVideojuegoService {

	@Autowired
	VideojuegoRepository videojuegoRepository;

	@Override
	public List<Videojuego> dameTodas() {
		List<Videojuego> videojuegoOferta = new ArrayList<>();

		for (Videojuego videojuego : videojuegoRepository.findAll()) {
			if (videojuego.isEnOferta()) {
				videojuegoOferta.add(videojuego);
			}
		}

		return videojuegoOferta;
	}

	@Override
	public Videojuego damePorId(int id) {
		return videojuegoRepository.findById(id).orElse(null);
	}

	@Override
	public void guardar(Videojuego videojuego) {
		videojuegoRepository.save(videojuego);
	}

	@Override
	public void borrarPorId(int id) {
		videojuegoRepository.deleteById(id);
	}

	@Override
	public List<Videojuego> filtrarPorGeneroYEnOferta(Genero genero, boolean oferta) {
		if (genero == null && !oferta) {
			return videojuegoRepository.findAll();
		}

		if (genero == null) {
			return videojuegoRepository.enOfertaTrue();
		}

		if (!oferta) {
			return videojuegoRepository.getByGenero(genero);
		}

		return videojuegoRepository.getByGeneroAndEnOfertaTrue(genero);
	}
}
