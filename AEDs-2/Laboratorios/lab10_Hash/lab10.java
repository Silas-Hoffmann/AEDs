import java.util.*;

class TabelaHashComReserva {
    private String[] tabela;
    private int tamanhoPrincipal;
    private int capacidadeReserva;
    private int quantidadeReserva;

    public TabelaHashComReserva(int tamanhoPrincipal, int capacidadeReserva) {
        this.tamanhoPrincipal = tamanhoPrincipal;
        this.capacidadeReserva = capacidadeReserva;
        this.quantidadeReserva = 0;
        this.tabela = new String[tamanhoPrincipal + capacidadeReserva];
    }

    private int hash(String chave) {
        int soma = 0;
        for (int i = 0; i < chave.length(); i++) {
            soma += (int) chave.charAt(i);
        }
        return soma % tamanhoPrincipal;
    }

    private boolean isPosicaoLivre(int pos) {
        return tabela[pos] == null;
    }

    public void inserir(String chave) throws Exception {
        if (pesquisar(chave) != null) {
            throw new Exception("Erro: elemento repetido");
        }

        int pos = hash(chave);
        if (isPosicaoLivre(pos)) {
            tabela[pos] = chave;
        } else if (quantidadeReserva < capacidadeReserva) {
            tabela[tamanhoPrincipal + quantidadeReserva] = chave;
            quantidadeReserva++;
        } else {
            throw new Exception("Erro: overflow na reserva");
        }
    }

    public String pesquisar(String chave) {
        int pos = hash(chave);
        if (tabela[pos] != null && tabela[pos].equals(chave)) {
            return tabela[pos];
        }
        for (int i = 0; i < quantidadeReserva; i++) {
            int posReserva = tamanhoPrincipal + i;
            if (tabela[posReserva] != null && tabela[posReserva].equals(chave)) {
                return tabela[posReserva];
            }
        }
        return null;
    }

    public String remover(String chave) {
        int pos = hash(chave);
        if (tabela[pos] != null && tabela[pos].equals(chave)) {
            String removido = tabela[pos];
            tabela[pos] = null;
            return removido;
        }
        for (int i = 0; i < quantidadeReserva; i++) {
            int posReserva = tamanhoPrincipal + i;
            if (tabela[posReserva] != null && tabela[posReserva].equals(chave)) {
                String removido = tabela[posReserva];
                for (int j = i; j < quantidadeReserva - 1; j++) {
                    tabela[tamanhoPrincipal + j] = tabela[tamanhoPrincipal + j + 1];
                }
                tabela[tamanhoPrincipal + quantidadeReserva - 1] = null;
                quantidadeReserva--;
                return removido;
            }
        }
        return null;
    }

    public void mostrar() {
        for (int i = 0; i < tamanhoPrincipal; i++) {
            String conteudo = (tabela[i] == null) ? "-" : tabela[i];
            System.out.println(i + " Principal " + conteudo);
        }
        for (int i = 0; i < capacidadeReserva; i++) {
            int posReserva = tamanhoPrincipal + i;
            String conteudo = (tabela[posReserva] == null) ? "-" : tabela[posReserva];
            System.out.println(posReserva + " Reserva " + conteudo);
        }
    }
}

public class lab10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TabelaHashComReserva th = new TabelaHashComReserva(11, 3);

        while (sc.hasNext()) {
            String op = sc.next();
            if (op.equals("I")) {
                String pais = sc.next();
                try {
                    th.inserir(pais);
                } catch (Exception e) {
                }
            } else if (op.equals("R")) {
                String pais = sc.next();
                th.remover(pais);
            } else if (op.equals("P")) {
                String pais = sc.next();
                th.pesquisar(pais);
            } else if (op.equals("M")) {
                th.mostrar();
            }
        }

        sc.close();
    }
}
