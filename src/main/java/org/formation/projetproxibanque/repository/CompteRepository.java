package org.formation.projetproxibanque.repository;

import jakarta.persistence.LockModeType;
import org.formation.projetproxibanque.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface CompteRepository
        extends JpaRepository<Compte, String> {

    List<Compte> findByClientId(Long clientId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)//permet de verrouiller le compte pendant le virement, afin d'éviter que deux opérations simultanées modifient incorrectement son solde.
    Optional<Compte> findByNumero(String numero);
}