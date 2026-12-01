/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : ValidadorLeitor.java
 * Descricao : valida os campos do cadastro de leitor antes de gravar no banco (Aula 48).
 */
public class ValidadorLeitor {

    public static void validar(String nome, String matricula, int limite)
            throws LeitorInvalidoException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new LeitorInvalidoException("O nome é obrigatório.");
        }

        if (matricula == null || matricula.trim().isEmpty()) {
            throw new LeitorInvalidoException("A matrícula é obrigatória.");
        }

        if (limite < 1 || limite > 5) {
            throw new LeitorInvalidoException("O limite deve ficar entre 1 e 5 livros.");
        }
    }
}