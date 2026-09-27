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
    private double cilindrada, consumoCidade, consumoEstrada, co2;
    private boolean turbo;
    private Data dataRegistro;
    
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
        this.consumoCidade = cidade;
        this.consumoEstrada = estrada;
        this.co2 = co2;
        this.turbo = turbo;
        this.dataRegistro = data;
    }
    
    int getId() {
        return id;
    }
    
    String texto(String s) {
        if (s == null) {
            return "";
        }
        return s;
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
    
    static Veiculo parse(String linha) {
        String[] c = linha.split(",", -1);
        
        if (c.length < 15) {
            return null;
        }
        
        String combustiveis = t(c[5]);
        
        return new Veiculo(
            i(c[0]), 
            t(c[1]), 
            t(c[2]), 
            i(c[3]), 
            t(c[4]), 
            combustiveis.isEmpty() ? new String[0] : combustiveis.split(";"), 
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
        return "[" + id + " ## " + marca + " ## " + modelo + " ## " + ano + " ## " + categoria + " ## " + Arrays.toString(combustivel).replace(", ", ",") + " ## " + cilindros + " ## " + String.format(Locale.US, "%.1f", cilindrada) + " ## " + transmissao + " ## " + tracao + " ## " + String.format(Locale.US, "%.2f", consumoCidade) + " ## " + String.format(Locale.US, "%.2f", consumoEstrada) + " ## " + co2 + " ## " + turbo + " ## " + dataRegistro.format() + "]";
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
    No proximo;
    
    No(Veiculo v, No p) {
        veiculo = v;
        proximo = p;
    }
}

class Pilha {
    No topo;
    
    void inserir(Veiculo v) {
        topo = new No(v, topo);
    }
    
    Veiculo remover() {
        if (topo == null) {
            return null;
        }
        
        Veiculo v = topo.veiculo;
        topo = topo.proximo;
        return v;
    }
    
    void imprimir() {
        for (No n = topo; n != null; n = n.proximo) {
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
        Pilha pilha = new Pilha();
        Scanner s = new Scanner(System.in);
        
        while (s.hasNextInt()) {
            int id = s.nextInt();
            
            if (id == -1) {
                break;
            }
            
            Veiculo v = buscar(dados, id);
            
            if (v != null) {
                pilha.inserir(v);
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
            
            if (p[0].equals("I")) {
                Veiculo v = buscar(dados, Integer.parseInt(p[1]));
                if (v != null) {
                    pilha.inserir(v);
                }
            } else if (p[0].equals("R")) {
                removido(pilha.remover());
            }
        }
        
        pilha.imprimir();
        s.close();
    }
}