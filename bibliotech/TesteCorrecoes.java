import java.util.List;

public class TesteCorrecoes {

    private static int passaram = 0;
    private static int falharam = 0;

    private static void verificar(String descricao, boolean condicao) {
        if (condicao) {
            System.out.println("OK      " + descricao);
            passaram++;
        } else {
            System.out.println("FALHOU  " + descricao);
            falharam++;
        }
    }

    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        // P1: livro vindo do banco nasce disponivel
        List<Livro> lista = dao.listarLivros();
        if (!lista.isEmpty()) {
            Livro primeiro = lista.get(0);
            verificar("P1 livro da listagem nasce disponivel", primeiro.estaDisponivel());

            Livro porId = dao.buscarLivroPorId(primeiro.getId());
            verificar("P1 livro da busca por id nasce disponivel", porId != null && porId.estaDisponivel());
        } else {
            System.out.println("AVISO: Cadastre pelo menos 1 livro no banco para testar o P1.");
        }

        // P3: cadastro valido, busca por titulo e limpeza
        String tituloTeste = "Livro de teste da Aula 47";
        boolean salvou = dao.adicionarLivro(tituloTeste, "Autor Teste", 2026);
        verificar("P3 cadastro valido e salvo", salvou);

        List<Livro> encontrados = dao.buscarLivrosPorTitulo(tituloTeste);
        boolean achou = !encontrados.isEmpty();
        verificar("P3 livro cadastrado aparece na busca por titulo", achou);

        boolean limpou = false;
        if (achou) {
            limpou = dao.excluirLivro(encontrados.get(0).getId());
        }
        verificar("P3 o teste limpou o que criou", limpou);

        // P5 (Nivel A): escrita em ID inexistente retorna false (sem confundir com erro de banco)
        boolean atualizouInexistente = dao.atualizarLivro(999999, "Inexistente", "Autor", 2026);
        verificar("P5 atualizar ID inexistente retorna false", !atualizouInexistente);

        System.out.println("\n" + passaram + " passaram, " + falharam + " falharam.");
    }
}