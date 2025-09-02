package com.example.ativ_4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConclusaoTest {

    @Test
    void deveAdicionarTresCursosQuandoConclusaoValida() {
        Aluno aluno = new Aluno("Leonardo", 1);
        aluno.setCursoConcluido(true);
        aluno.setMediaFinal(8);

        ValidadorConclusao service = new ValidadorConclusao();
        service.validarConclusao(aluno);

        assertEquals(4, aluno.getCursosDisponiveis(), 
            "O aluno deveria receber +3 cursos ao concluir com média > 7");
    }

    @Test
    void naoDeveAdicionarCursosSeMediaForMenorOuIgualASete() {
        Aluno aluno = new Aluno("Bruno", 1);
        aluno.setCursoConcluido(true);
        aluno.setMediaFinal(7);

        ValidadorConclusao service = new ValidadorConclusao();
        service.validarConclusao(aluno);

        assertEquals(1, aluno.getCursosDisponiveis(), 
            "O aluno não deveria ganhar cursos adicionais com média <= 7");
    }

    @Test
    void naoDeveAdicionarCursosSeNaoConcluir() {
        Aluno aluno = new Aluno("André", 1);
        aluno.setCursoConcluido(false);
        aluno.setMediaFinal(9);

        ValidadorConclusao service = new ValidadorConclusao();
        service.validarConclusao(aluno);

        assertEquals(1, aluno.getCursosDisponiveis(), 
            "O aluno não deveria ganhar cursos se não concluir o curso");
    }
}
