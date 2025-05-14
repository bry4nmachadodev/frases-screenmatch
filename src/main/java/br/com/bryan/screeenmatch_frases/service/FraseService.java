package br.com.bryan.screeenmatch_frases.service;

import br.com.bryan.screeenmatch_frases.dto.FraseDTO;
import br.com.bryan.screeenmatch_frases.model.Frase;
import br.com.bryan.screeenmatch_frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FraseService {

    @Autowired
    private FraseRepository repositorio;

    public FraseDTO obterFraseAleatoria() {
        Frase frase = repositorio.buscaFraseAleatoria();
        return new FraseDTO(frase.getTitulo(), frase.getFrase(), frase.getPersonagem(), frase.getPoster());
    }
}
