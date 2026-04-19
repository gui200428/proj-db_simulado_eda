package org.example;

import java.util.HashMap;
import java.util.Map;

public class ProdutosDb {
    private Map<Integer, Produto> tabela;

    private  NoIndice raiz;
    public ProdutosDb(){
        tabela = new HashMap<>();
        carregarTabela();
        montarIndice();
    }

    private void carregarTabela(){
        tabela.put(100, new Produto(100, "Produto 00", 325.39));
        tabela.put(101, new Produto(101, "Produto 01", 233.78));
        tabela.put(102, new Produto(102, "Produto 02", 436.27));
        tabela.put(103, new Produto(103, "Produto 03", 531.41));
        tabela.put(104, new Produto(104, "Produto 04", 636.87));
        tabela.put(105, new Produto(105, "Produto 05", 739.15));
    }

    private void montarIndice(){
        raiz = new NoIndice(false);
        raiz.chaves.add(102);
        raiz.chaves.add(104);

        NoIndice folha1 = new NoIndice(true);
        folha1.chaves.add(100);
        folha1.chaves.add(101);

        NoIndice folha2 = new NoIndice(true);
        folha2.chaves.add(102);
        folha2.chaves.add(103);

        NoIndice folha3 = new NoIndice(true);
        folha3.chaves.add(104);
        folha3.chaves.add(105);

        raiz.filhos.add(folha1);
        raiz.filhos.add(folha2);
        raiz.filhos.add(folha3);
    }

    public void listarProdutos(){
        System.out.println("Produtos registrados:");
        for (Map.Entry<Integer, Produto> entry : tabela.entrySet()){
            System.out.println(entry.getValue());
        }
    }

    public Produto buscaProdutoPorCodigo(int codigo){
        System.out.println("Procurando pelo produto com código:" + codigo);
        boolean encontrado = buscarNoIndice(raiz, codigo);

        if (encontrado){
            return tabela.get(codigo);
        }else{
            return null;
        }
    }

    private boolean buscarNoIndice(NoIndice no, int valor) {
        System.out.println("Visitando nó indice: " + no.chaves);
        int i = 0;
        while (i < no.chaves.size() && valor >= no.chaves.get(i)){
            i++;
        }
        if(no.folha){
            if(no.chaves.contains(valor)){
                System.out.println("ID: " + valor + " encontrado na folha " + no.chaves);
                return true;
            }else{
                System.out.println("Cheguei na folha " + no.chaves + " e não encontrei o ID");
                return false;
            }
        }
        System.out.println("Descendo para o filho " + i + "...");
        return buscarNoIndice(no.filhos.get(i), valor);
    }
}
