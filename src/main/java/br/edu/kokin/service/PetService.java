package br.edu.kokin.service;

import br.edu.kokin.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    public  boolean existsPetFromCustomer(Long id, Set<String> petsName) {
        return petRepository.existsPetFromCustomer(id, petsName);
    }
}
