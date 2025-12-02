package school.sptech;

public class Main {
    public static void main(String[] args) {
        ListaVetor lista = new ListaVetor();

        // Teste inicial
        testar("Lista deve estar vazia", lista.isEmpty(), true);
        testar("Tamanho inicial deve ser 0", lista.size(), 0);

        // Teste add simples
        lista.add("A");
        lista.add("B");
        lista.add("C");
        testar("Tamanho após 3 inserções", lista.size(), 3);
        testar("Elemento na posição 0", lista.get(0), "A");
        testar("Elemento na posição 2", lista.get(2), "C");

        // Teste add com índice
        lista.add(1, "X");
        testar("Inserção no meio preserva ordem", lista.toString(), "[A, X, B, C]");

        // Teste addAll
        String[] novos = {"D", "E", "F"};
        lista.addAll(novos);
        testar("AddAll preserva ordem", lista.toString(), "[A, X, B, C, D, E, F]");

        // Teste set
        String antigo = (String) lista.set(2, "Y");
        testar("Set retorna valor antigo", antigo, "B");
        testar("Set substitui corretamente", lista.get(2), "Y");

        // Teste remove por índice
        String removido = (String) lista.remove(1);
        testar("Remove retorna valor removido", removido, "X");
        testar("Remove desloca elementos", lista.toString(), "[A, Y, C, D, E, F]");

        // Teste remove por elemento
        boolean removidoBool = lista.remove("C");
        testar("Remove por elemento funciona", removidoBool, true);
        testar("Remove por elemento desloca corretamente", lista.toString(), "[A, Y, D, E, F]");

        // Teste contains, indexOf, lastIndexOf
        testar("Contains deve achar Y", lista.contains("Y"), true);
        testar("IndexOf deve retornar 1 para Y", lista.indexOf("Y"), 1);
        lista.add("Y");
        testar("LastIndexOf deve retornar última ocorrência", lista.lastIndexOf("Y"), lista.size() - 1);

        // Teste clear
        lista.clear();
        testar("Clear deve zerar tamanho", lista.size(), 0);
        testar("Clear deve deixar lista vazia", lista.isEmpty(), true);

        System.out.println("\n✅ Testes concluídos!");
    }

    // Função auxiliar para validar testes
    private static void testar(String descricao, Object resultado, Object esperado) {
        if ((resultado == null && esperado == null) || (resultado != null && resultado.equals(esperado))) {
            System.out.println("✅ " + descricao + " (resultado: " + resultado + ")");
        } else {
            System.out.println("❌ " + descricao + " (resultado: " + resultado + ", esperado: " + esperado + ")");
        }
    }
}

