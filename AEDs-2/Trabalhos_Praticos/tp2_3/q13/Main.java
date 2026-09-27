import java.io.*;
import java.util.*;

class Data {
    int ano, mes, dia;
    
    Data(int a, int m, int d) {
        ano = a;
        mes = m;
        dia = d;
    }
    
    static Data parse(String s) {
        String[] p = s.replace("\r", "").replace("\n", "").split("-");
        
        if (p.length != 3) {
            return new Data(0, 0, 0);
        }
        
        try {
            return new Data(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]));
        } catch (NumberFormatException e) {
            return new Data(0, 0, 0);
        }
    }
    
    String format() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}

class Veiculo {
    private int id, ano, cilindros;
    private String marca, modelo, categoria, transmissao, tracao;
    private String[] combustivel;
    private double cilindrada, cidade, estrada, co2;
    private boolean turbo;
    private Data data;
    
    Veiculo(int id, String marca, String modelo, int ano, String categoria, String[] combustivel, int cilindros, double cilindrada, String transmissao, String tracao, double cidade, double estrada, double co2, boolean turbo, Data data) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.categoria = categoria;
        this.combustivel = combustivel;
        this.cilindros = cilindros;
        this.cilindrada = cilindrada;
        this.transmissao = transmissao;
        this.tracao = tracao;
        this.cidade = cidade;
        this.estrada = estrada;
        this.co2 = co2;
        this.turbo = turbo;
        this.data = data;
    }
    
    int getId() {
        return id;
    }
    
    static String t(String s) {
        if (s == null) {
            return "";
        }
        
        int a = 0;
        int b = s.length();
        
        while (a < b && Character.isWhitespace(s.charAt(a))) {
            a++;
        }
        
        while (b > a && Character.isWhitespace(s.charAt(b - 1))) {
            b--;
        }
        
        return s.substring(a, b);
    }
    
    static int i(String s) {
        try {
            return Integer.parseInt(t(s));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    static double d(String s) {
        try {
            return Double.parseDouble(t(s));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    static Veiculo parse(String l) {
        String[] c = l.split(",", -1);
        
        if (c.length < 15) {
            return null;
        }
        
        String fuel = t(c[5]);
        
        return new Veiculo(
            i(c[0]), 
            t(c[1]), 
            t(c[2]), 
            i(c[3]), 
            t(c[4]), 
            fuel.isEmpty() ? new String[0] : fuel.split(";"), 
            i(c[6]), 
            d(c[7]), 
            t(c[8]), 
            t(c[9]), 
            d(c[10]), 
            d(c[11]), 
            d(c[12]), 
            Boolean.parseBoolean(t(c[13])), 
            Data.parse(c[14])
        );
    }
    
    String resumo() {
        return marca + " " + modelo;
    }
    
    String format() {
        return "[" + id + " ## " + marca + " ## " + modelo + " ## " + ano + " ## " + categoria + " ## " + Arrays.toString(combustivel).replace(", ", ",") + " ## " + cilindros + " ## " + String.format(Locale.US, "%.1f", cilindrada) + " ## " + transmissao + " ## " + tracao + " ## " + String.format(Locale.US, "%.2f", cidade) + " ## " + String.format(Locale.US, "%.2f", estrada) + " ## " + co2 + " ## " + turbo + " ## " + data.format() + "]";
    }
}

class Leitor {
    static Veiculo[] ler(String caminho) throws IOException {
        Veiculo[] a = new Veiculo[128];
        int n = 0;
        
        try (Scanner s = new Scanner(new File(caminho))) {
            if (s.hasNextLine()) {
                s.nextLine();
            }
            
            while (s.hasNextLine()) {
                String l = s.nextLine();
                
                if (l.length() == 0) {
                    continue;
                }
                
                if (n == a.length) {
                    Veiculo[] b = new Veiculo[a.length * 2];
                    System.arraycopy(a, 0, b, 0, a.length);
                    a = b;
                }
                
                a[n++] = Veiculo.parse(l);
            }
        }
        
        Veiculo[] r = new Veiculo[n];
        System.arraycopy(a, 0, r, 0, n);
        return r;
    }
}

class No {
    Veiculo veiculo;
    No anterior, proximo;
    
    No(Veiculo v) {
        veiculo = v;
    }
}

class ListaDupla {
    No primeiro, ultimo;
    int quantidade;
    
    void inserirInicio(Veiculo v) {
        No n = new No(v);
        n.proximo = primeiro;
        
        if (primeiro != null) {
            primeiro.anterior = n;
        } else {
            ultimo = n;
        }
        
        primeiro = n;
        quantidade++;
    }
    
    void inserirFim(Veiculo v) {
        No n = new No(v);
        n.anterior = ultimo;
        
        if (ultimo != null) {
            ultimo.proximo = n;
        } else {
            primeiro = n;
        }
        
        ultimo = n;
        quantidade++;
    }
    
    void inserir(Veiculo v, int p) {
        if (p <= 0) {
            inserirInicio(v);
            return;
        }
        
        if (p >= quantidade) {
            inserirFim(v);
            return;
        }
        
        No atual = primeiro;
        
        for (int i = 0; i < p; i++) {
            atual = atual.proximo;
        }
        
        No n = new No(v);
        n.anterior = atual.anterior;
        n.proximo = atual;
        atual.anterior.proximo = n;
        atual.anterior = n;
        quantidade++;
    }
    
    Veiculo removerInicio() {
        if (primeiro == null) {
            return null;
        }
        
        Veiculo v = primeiro.veiculo;
        primeiro = primeiro.proximo;
        
        if (primeiro == null) {
            ultimo = null;
        } else {
            primeiro.anterior = null;
        }
        
        quantidade--;
        return v;
    }
    
    Veiculo removerFim() {
        if (ultimo == null) {
            return null;
        }
        
        Veiculo v = ultimo.veiculo;
        ultimo = ultimo.anterior;
        
        if (ultimo == null) {
            primeiro = null;
        } else {
            ultimo.proximo = null;
        }
        
        quantidade--;
        return v;
    }
    
    Veiculo remover(int p) {
        if (p <= 0) {
            return removerInicio();
        }
        
        if (p >= quantidade - 1) {
            return removerFim();
        }
        
        No n = primeiro;
        
        for (int i = 0; i < p; i++) {
            n = n.proximo;
        }
        
        n.anterior.proximo = n.proximo;
        n.proximo.anterior = n.anterior;
        quantidade--;
        return n.veiculo;
    }
    
    void imprimir() {
        for (No n = primeiro; n != null; n = n.proximo) {
            System.out.println(n.veiculo.format());
        }
    }
}

public class Main {
    static final String CSV = "/tmp/veiculos.csv";
    
    static Veiculo buscar(Veiculo[] a, int id) {
        for (Veiculo v : a) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }
    
    static void removido(Veiculo v) {
        if (v != null) {
            System.out.println("(R)" + v.resumo());
        }
    }
    
    public static void main(String[] args) throws Exception {
        Veiculo[] dados = Leitor.ler(CSV);
        ListaDupla lista = new ListaDupla();
        Scanner s = new Scanner(System.in);
        
        while (s.hasNextInt()) {
            int id = s.nextInt();
            
            if (id == -1) {
                break;
            }
            
            Veiculo v = buscar(dados, id);
            
            if (v != null) {
                lista.inserirFim(v);
            }
        }
        
        int n = 0;
        if (s.hasNextInt()) {
            n = s.nextInt();
        }
        
        if (s.hasNextLine()) {
            s.nextLine();
        }
        
        for (int k = 0; k < n && s.hasNextLine(); k++) {
            String[] p = s.nextLine().split(" ");
            String c = p[0];
            int id, pos;
            Veiculo v;
            
            if (c.equals("II")) {
                id = Integer.parseInt(p[1]);
                v = buscar(dados, id);
                if (v != null) {
                    lista.inserirInicio(v);
                }
            } else if (c.equals("IF")) {
                id = Integer.parseInt(p[1]);
                v = buscar(dados, id);
                if (v != null) {
                    lista.inserirFim(v);
                }
            } else if (c.equals("I*")) {
                pos = Integer.parseInt(p[1]);
                id = Integer.parseInt(p[2]);
                v = buscar(dados, id);
                if (v != null) {
                    lista.inserir(v, pos);
                }
            } else if (c.equals("RI")) {
                removido(lista.removerInicio());
            } else if (c.equals("RF")) {
                removido(lista.removerFim());
            } else if (c.equals("R*")) {
                removido(lista.remover(Integer.parseInt(p[1])));
            }
        }
        
        lista.imprimir();
        s.close();
    }
}