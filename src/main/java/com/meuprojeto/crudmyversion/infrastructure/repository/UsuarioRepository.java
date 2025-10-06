package com.meuprojeto.crudmyversion.infrastructure.repository;

import com.meuprojeto.crudmyversion.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {

    Optional <Usuario> findByEmail(String email);
    //findBy é regra, agora o nome tem que corresponder com o da entidade
    // e com a primeira letra maiuscula

    @Transactional //Caso de qualquer erro ele não deixa deletar
    void deleteByEmail(String email);



}
