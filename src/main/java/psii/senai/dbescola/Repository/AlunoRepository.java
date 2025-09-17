package psii.senai.dbescola.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import psii.senai.dbescola.Model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}