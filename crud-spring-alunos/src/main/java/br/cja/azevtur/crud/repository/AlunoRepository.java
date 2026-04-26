package br.cja.azevtur.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.cja.azevtur.crud.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{

}
