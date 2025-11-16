/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemabiblioteca;

/**
 *projeto inicial
 * @author Guyvânia Rosa
 */
import java.util.*;

public class SistemaBiblioteca {
    
    static class Livro implements Comparable<Livro> {
        int codigo;
        String titulo;
        String autor;
        boolean emprestado;
        
        Livro(int codigo, String titulo, String autor) {
            this.codigo = codigo;
            this.titulo = titulo;
            this.autor = autor;
            this.emprestado = false;
        }
        
        // Para comparar livros por título (usado na AVL)
        public int compareTo(Livro outro) {
            return this.titulo.compareTo(outro.titulo);
        }
        
        public String toString() {
            return codigo + " - '" + titulo + "' por " + autor + 
                   (emprestado ? " [EMPRESTADO]" : " [DISPONÍVEL]");
        }
    }
    
    static class FilaEspera {
        class No {
            String pessoa;
            No proximo;
            No(String p) { pessoa = p; }
        }
        
        private No inicio;
        
        public void adicionar(String pessoa) {
            No novo = new No(pessoa);
            if (inicio == null) {
                inicio = novo;
            } else {
                No atual = inicio;
                while (atual.proximo != null) {
                    atual = atual.proximo;
                }
                atual.proximo = novo;
            }
            System.out.println(pessoa + " entrou na fila de espera");
        }
        
        public void mostrarFila() {
            if (inicio == null) {
                System.out.println("Fila de espera vazia");
                return;
            }
            
            System.out.print("Fila: ");
            No atual = inicio;
            while (atual != null) {
                System.out.print(atual.pessoa + " → ");
                atual = atual.proximo;
            }
            System.out.println("FIM");
        }
    }
    
    static class ArvoreTitulos {
        class No {
            Livro livro;
            int altura;
            No esquerdo, direito;
            
            No(Livro livro) {
                this.livro = livro;
                this.altura = 1;
            }
        }
        
        private No raiz;
        
        private int altura(No no) {
            return no == null ? 0 : no.altura;
        }
        
        public void inserir(Livro livro) {
            raiz = inserirRecursivo(raiz, livro);
        }
        
        private No inserirRecursivo(No no, Livro livro) {
            // RECURSIVIDADE: Caso base
            if (no == null) return new No(livro);
            
            // RECURSIVIDADE: Chamada recursiva
            if (livro.titulo.compareTo(no.livro.titulo) < 0) {
                no.esquerdo = inserirRecursivo(no.esquerdo, livro);
            } else {
                no.direito = inserirRecursivo(no.direito, livro);
            }
            
            return no; // Balanceamento seria aqui na AVL completa
        }
        
        // RECURSIVIDADE: Mostrar livros em ordem alfabética
        public void mostrarPorTitulo() {
            System.out.println("=== LIVROS POR TÍTULO (ORDEM ALFABÉTICA) ===");
            mostrarRecursivo(raiz);
        }
        
        private void mostrarRecursivo(No no) {
            if (no != null) {
                mostrarRecursivo(no.esquerdo);     // Esquerda primeiro
                System.out.println("  " + no.livro); // Mostra este
                mostrarRecursivo(no.direito);      // Direita depois
            }
        }
        
        // RECURSIVIDADE: Buscar livro por título
        public Livro buscarPorTitulo(String titulo) {
            return buscarRecursivo(raiz, titulo);
        }
        
        private Livro buscarRecursivo(No no, String titulo) {
            // RECURSIVIDADE: Caso base - não encontrou
            if (no == null) return null;
            
            // RECURSIVIDADE: Caso base - encontrou!
            if (titulo.equals(no.livro.titulo)) return no.livro;
            
            // RECURSIVIDADE: Chamada recursiva
            if (titulo.compareTo(no.livro.titulo) < 0) {
                return buscarRecursivo(no.esquerdo, titulo);
            } else {
                return buscarRecursivo(no.direito, titulo);
            }
        }
    }
    
    static class ArvoreCodigos {
        class No {
            Livro livro;
            No esquerdo, direito;
            No(Livro livro) { this.livro = livro; }
        }
        
        private No raiz;
        
        public void inserir(Livro livro) {
            raiz = inserirRecursivo(raiz, livro);
        }
        
        private No inserirRecursivo(No no, Livro livro) {
            // RECURSIVIDADE
            if (no == null) return new No(livro);
            
            if (livro.codigo < no.livro.codigo) {
                no.esquerdo = inserirRecursivo(no.esquerdo, livro);
            } else {
                no.direito = inserirRecursivo(no.direito, livro);
            }
            
            return no;
        }
        
        // Busca RÁPIDA por código
        public Livro buscarPorCodigo(int codigo) {
            return buscarRecursivo(raiz, codigo);
        }
        
        private Livro buscarRecursivo(No no, int codigo) {
            // RECURSIVIDADE
            if (no == null) return null;
            if (codigo == no.livro.codigo) return no.livro;
            
            if (codigo < no.livro.codigo) {
                return buscarRecursivo(no.esquerdo, codigo);
            } else {
                return buscarRecursivo(no.direito, codigo);
            }
        }
    }
    
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Criando as estruturas de dados
        ArvoreCodigos arvoreCodigos = new ArvoreCodigos();
        ArvoreTitulos arvoreTitulos = new ArvoreTitulos();
        FilaEspera fila = new FilaEspera();
        
        // Adicionando alguns livros
        Livro l1 = new Livro(101, "Dom Casmurro", "Machado de Assis");
        Livro l2 = new Livro(205, "O Cortiço", "Aluísio Azevedo");
        Livro l3 = new Livro(87, "Iracema", "José de Alencar");
        Livro l4 = new Livro(312, "O Alienista", "Machado de Assis");
        
        arvoreCodigos.inserir(l1);
        arvoreCodigos.inserir(l2);
        arvoreCodigos.inserir(l3);
        arvoreCodigos.inserir(l4);
        
        arvoreTitulos.inserir(l1);
        arvoreTitulos.inserir(l2);
        arvoreTitulos.inserir(l3);
        arvoreTitulos.inserir(l4);
        
        System.out.println("=== SISTEMA DE BIBLIOTECA ===");
        
        // Mostrando livros por título (usando recursividade)
        arvoreTitulos.mostrarPorTitulo();
        
        // Buscas (usando recursividade nas árvores)
        System.out.println("\n=== BUSCAS ===");
        Livro encontrado = arvoreTitulos.buscarPorTitulo("Iracema");
        System.out.println("Busca por 'Iracema': " + encontrado);
        
        encontrado = arvoreCodigos.buscarPorCodigo(205);
        System.out.println("Busca por código 205: " + encontrado);
        
        // Fila de espera (lista ligada)
        System.out.println("\n=== FILA DE ESPERA ===");
        fila.adicionar("João");
        fila.adicionar("Maria");
        fila.adicionar("Pedro");
        fila.mostrarFila();
        
        scanner.close();
    }
}
