package br.edu.kokin.repository;

import br.edu.kokin.domain.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;

public interface PetRepository extends JpaRepository<Pet, Long> {

    @Query("""
            select case when count(c) > 0 then true else false end
            from Pet p join p.customers c
            where c.id = :customerId and p.name in :petsName
            """)
    boolean existsPetFromCustomer(@Param("id") Long id, @Param("pestName") Set<String> petsName);


}
