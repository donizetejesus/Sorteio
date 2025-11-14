package com.estrutura.lista;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDuplamenteCircula lista = new ListaDuplamenteCircula();
        
        System.out.println("🎯 LISTA DUPLAMENTE ENCADEADA CIRCULAR - DEMONSTRAÇÃO");
        System.out.println("=====================================================\n");
        
      
        demonstrarFuncionalidades();
        
    
        menuInterativo(lista, scanner);
        
        scanner.close();
    }
    
    public static void demonstrarFuncionalidades() {
        System.out.println("🔍 DEMONSTRAÇÃO AUTOMÁTICA DAS FUNCIONALIDADES\n");
        
       
        System.out.println("1. 📝 OPERAÇÕES BÁSICAS");
        ListaDuplamenteCircula lista1 = new ListaDuplamenteCircula();
        lista1.inserirInicio("B");
        lista1.inserirInicio("A");
        lista1.inserirFim("C");
        lista1.inserirFim("D");
        lista1.imprimir();
        lista1.imprimirReverso();
        
        lista1.buscar("B");
        lista1.buscar("X");
        lista1.remover("B");
        lista1.imprimir();
        
      
        System.out.println("\n2. 🔗 CONCATENAÇÃO DE LISTAS");
        ListaDuplamenteCircula lista2 = new ListaDuplamenteCircula();
        lista2.inserirFim("X");
        lista2.inserirFim("Y");
        lista2.inserirFim("Z");
        
        System.out.print("Lista 1: ");
        lista1.imprimir();
        System.out.print("Lista 2: ");
        lista2.imprimir();
        
        lista1.concatenar(lista2);
        System.out.print("Resultado: ");
        lista1.imprimir();
        
        System.out.println("\n3. ✂️  SEPARAÇÃO DE LISTA");
        ListaDuplamenteCircula[] separadas = lista1.separar(2);
        System.out.print("Parte 1: ");
        separadas[0].imprimir();
        System.out.print("Parte 2: ");
        separadas[1].imprimir();
        
        
        System.out.println("\n4. 🔄 INTERCALAÇÃO ORDENADA");
        ListaDuplamenteCircula listaOrd1 = new ListaDuplamenteCircula();
        ListaDuplamenteCircula listaOrd2 = new ListaDuplamenteCircula();
        
        listaOrd1.inserirFim("A");
        listaOrd1.inserirFim("C");
        listaOrd1.inserirFim("E");
        
        listaOrd2.inserirFim("B");
        listaOrd2.inserirFim("D");
        listaOrd2.inserirFim("F");
        
        System.out.print("Lista Ordenada 1: ");
        listaOrd1.imprimir();
        System.out.print("Lista Ordenada 2: ");
        listaOrd2.imprimir();
        
        ListaDuplamenteCircular intercalada = ListaDuplamenteCircular.intercalarOrdenado(listaOrd1, listaOrd2);
        System.out.print("Lista Intercalada: ");
        intercalada.imprimir();
        
        System.out.println("\n5. 📋 CÓPIA DE LISTA");
        ListaDuplamenteCircula original = new ListaDuplamenteCircula();
        original.inserirFim("Maçã");
        original.inserirFim("Banana");
        original.inserirFim("Laranja");
        
        System.out.print("Original: ");
        original.imprimir();
        
        ListaDuplamenteCircular copia = original.copiar();
        System.out.print("Cópia: ");
        copia.imprimir();
        
     
        copia.remover("Banana");
        System.out.print("Original (inalterado): ");
        original.imprimir();
        System.out.print("Cópia (modificada): ");
        copia.imprimir();
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("✅ DEMONSTRAÇÃO CONCLUÍDA!\n");
    }
    
    public static void menuInterativo(ListaDuplamenteCircular lista, Scanner scanner) {
        int opcao;
        
        do {
            System.out.println("\n📋 MENU PRINCIPAL");
            System.out.println("1. Inserir no início");
            System.out.println("2. Inserir no fim");
            System.out.println("3. Buscar elemento");
            System.out.println("4. Remover elemento");
            System.out.println("5. Imprimir lista");
            System.out.println("6. Imprimir reverso");
            System.out.println("7. Concatenar com outra lista");
            System.out.println("8. Separar lista");
            System.out.println("9. Fazer cópia");
            System.out.println("10. Limpar lista");
            System.out.println("11. Executar demonstração");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            switch (opcao) {
                case 1:
                    System.out.print("Digite o elemento: ");
                    String elemInicio = scanner.nextLine();
                    lista.inserirInicio(elemInicio);
                    break;
                    
                case 2:
                    System.out.print("Digite o elemento: ");
                    String elemFim = scanner.nextLine();
                    lista.inserirFim(elemFim);
                    break;
                    
                case 3:
                    System.out.print("Digite o elemento a buscar: ");
                    String elemBuscar = scanner.nextLine();
                    lista.buscar(elemBuscar);
                    break;
                    
                case 4:
                    System.out.print("Digite o elemento a remover: ");
                    String elemRemover = scanner.nextLine();
                    lista.remover(elemRemover);
                    break;
                    
                case 5:
                    lista.imprimir();
                    break;
                    
                case 6:
                    lista.imprimirReverso();
                    break;
                    
                case 7:
                    ListaDuplamenteCircular outra = new ListaDuplamenteCircular();
                    System.out.println("Criando nova lista para concatenar...");
                    outra.inserirFim("Elemento1");
                    outra.inserirFim("Elemento2");
                    System.out.print("Nova lista: ");
                    outra.imprimir();
                    lista.concatenar(outra);
                    break;
                    
                case 8:
                    System.out.print("Digite a posição para separar: ");
                    int pos = scanner.nextInt();
                    ListaDuplamenteCircular[] separadas = lista.separar(pos);
                    System.out.print("Parte 1: ");
                    separadas[0].imprimir();
                    System.out.print("Parte 2: ");
                    separadas[1].imprimir();
                    break;
                    
                case 9:
                    ListaDuplamenteCircular copia = lista.copiar();
                    System.out.print("Cópia criada: ");
                    copia.imprimir();
                    break;
                    
                case 10:
                    lista.limpar();
                    break;
                    
                case 11:
                    demonstrarFuncionalidades();
                    break;
                    
                case 0:
                    System.out.println("👋 Saindo...");
                    break;
                    
                default:
                    System.out.println("❌ Opção inválida!");
            }
            
        } while (opcao != 0);
    }
}