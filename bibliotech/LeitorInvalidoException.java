/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : LeitorInvalidoException.java
 * Descricao : excecao lancada quando os dados de um leitor sao invalidos (Aula 48).
 */
public class LeitorInvalidoException extends Exception {

    public LeitorInvalidoException(String mensagem) {
        super(mensagem);
    }
}