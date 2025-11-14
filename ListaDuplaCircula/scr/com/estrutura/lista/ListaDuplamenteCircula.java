package com.estrutura.lista;

/**
 * Lista Duplamente Encadeada Circular com Nó Cabeça
 * Implementa todos os exercícios solicitados
 */
public class ListaDuplamenteCircula {
    private No cabeca;
    private int tamanho;
    
    public ListaDuplamenteCircula() {
        cabeca = new No(null); // Nó cabeça (dado null)
        cabeca.anterior = cabeca;
        cabeca.proximo = cabeca;
        tamanho = 0;
    }
    

    
    public boolean estaVazia() {
        return cabeca.proximo == cabeca;
    }
    
    public int tamanho() {
        return tamanho;
    }
    
   
    public void inserirInicio(String dado) {
        No novo = new No(dado);
        novo.proximo = cabeca.proximo;
        novo.anterior = cabeca;
        cabeca.proximo.anterior = novo;
        cabeca.proximo = novo;
        tamanho++;
        System.out.println("✅ Inserido no início: " + dado);
    }
    
   
    public void inserirFim(String dado) {
        No novo = new No(dado);
        novo.anterior = cabeca.anterior;
        novo.proximo = cabeca;
        cabeca.anterior.proximo = novo;
        cabeca.anterior = novo;
        tamanho++;
        System.out.println("✅ Inserido no fim: " + dado);
    }
    
    
    public boolean buscar(String dado) {
        No atual = cabeca.proximo;
        int posicao = 0;
        while (atual != cabeca) {
            if (atual.dado.equals(dado)) {
                System.out.println("✅ '" + dado + "' encontrado na posição " + posicao);
                return true;
            }
            atual = atual.proximo;
            posicao++;
        }
        System.out.println("x '" + dado + "' não encontrado");
        return false;
    }
    
   
    public boolean remover(String dado) {
        No atual = cabeca.proximo;
        while (atual != cabeca) {
            if (atual.dado.equals(dado)) {
                atual.anterior.proximo = atual.proximo;
                atual.proximo.anterior = atual.anterior;
                tamanho--;
                System.out.println("✅ Removido: " + dado);
                return true;
            }
            atual = atual.proximo;
        }
        System.out.println("x '" + dado + "' não encontrado para remover");
        return false;
    }
    
  
    public void concatenar(ListaDuplamenteCircula outra) {
        if (outra.estaVazia()) {
            System.out.println("ℹ️  Lista a concatenar está vazia");
            return;
        }
        
        if (this.estaVazia()) {
           
            this.cabeca.proximo = outra.cabeca.proximo;
            this.cabeca.anterior = outra.cabeca.anterior;
        } else {
            
            No ultimoEsta = this.cabeca.anterior;
            No primeiroOutra = outra.cabeca.proximo;
            No ultimoOutra = outra.cabeca.anterior;
            
            ultimoEsta.proximo = primeiroOutra;
            primeiroOutra.anterior = ultimoEsta;
            
            ultimoOutra.proximo = this.cabeca;
            this.cabeca.anterior = ultimoOutra;
        }
        
        this.tamanho += outra.tamanho;
        
        outra.cabeca.proximo = outra.cabeca;
        outra.cabeca.anterior = outra.cabeca;
        outra.tamanho = 0;
        
        System.out.println("✅ Listas concatenadas com sucesso");
    }
    
    public ListaDuplamenteCircula[] separar(int posicao) {
        ListaDuplamenteCircula[] resultado = new ListaDuplamenteCircula[2];
        resultado[0] = new ListaDuplamenteCircula();
        resultado[1] = new ListaDuplamenteCircula();
        
        if (posicao <= 0 || posicao >= tamanho) {
            System.out.println("x Posição inválida para separação. Use posição entre 1 e " + (tamanho-1));
            return resultado;
        }
        
        No atual = cabeca.proximo;
        for (int i = 0; i < posicao; i++) {
            resultado[0].inserirFim(atual.dado);
            atual = atual.proximo;
        }
        
        while (atual != cabeca) {
            resultado[1].inserirFim(atual.dado);
            atual = atual.proximo;
        }
        
        System.out.println("✅ Lista separada na posição " + posicao);
        return resultado;
    }
    

    public static ListaDuplamenteCircula intercalarOrdenado(
            ListaDuplamenteCircula lista1, ListaDuplamenteCircula lista2) {
        ListaDuplamenteCircula resultado = new ListaDuplamenteCircula();
        
        No no1 = lista1.cabeca.proximo;
        No no2 = lista2.cabeca.proximo;
        
        while (no1 != lista1.cabeca && no2 != lista2.cabeca) {
            if (no1.dado.compareTo(no2.dado) <= 0) {
                resultado.inserirFim(no1.dado);
                no1 = no1.proximo;
            } else {
                resultado.inserirFim(no2.dado);
                no2 = no2.proximo;
            }
        }
        
        while (no1 != lista1.cabeca) {
            resultado.inserirFim(no1.dado);
            no1 = no1.proximo;
        }
        
        while (no2 != lista2.cabeca) {
            resultado.inserirFim(no2.dado);
            no2 = no2.proximo;
        }
        
        System.out.println("✅ Listas intercaladas ordenadamente");
        return resultado;
    }
    
   
    public ListaDuplamenteCircula copiar() {
        ListaDuplamenteCircula copia = new ListaDuplamenteCircula();
        No atual = cabeca.proximo;
        while (atual != cabeca) {
            copia.inserirFim(atual.dado);
            atual = atual.proximo;
        }
        System.out.println("✅ Cópia da lista criada");
        return copia;
    }
    
    
    public void imprimir() {
        if (estaVazia()) {
            System.out.println("📋 Lista vazia");
            return;
        }
        
        No atual = cabeca.proximo;
        System.out.print("📋 Lista: ");
        while (atual != cabeca) {
            System.out.print(atual.dado);
            if (atual.proximo != cabeca) System.out.print(" ⇄ ");
            atual = atual.proximo;
        }
        System.out.println(" [Tamanho: " + tamanho + "]");
    }
    
    public void imprimirReverso() {
        if (estaVazia()) {
            System.out.println("📋 Lista vazia");
            return;
        }
        
        No atual = cabeca.anterior;
        System.out.print("📋 Reverso: ");
        while (atual != cabeca) {
            System.out.print(atual.dado);
            if (atual.anterior != cabeca) System.out.print(" ⇄ ");
            atual = atual.anterior;
        }
        System.out.println(" [Tamanho: " + tamanho + "]");
    }
    
    public void limpar() {
        cabeca.proximo = cabeca;
        cabeca.anterior = cabeca;
        tamanho = 0;
        System.out.println("🧹 Lista limpa");
    }
}