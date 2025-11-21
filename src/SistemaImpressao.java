import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

class Documento {
    private int id;
    private String tipo;
    private int paginas;

    public Documento(int id, String tipo, int paginas) {
        this.id = id;
        this.tipo = tipo;
        this.paginas = paginas;
    }

    public int getId() {
        return id;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return String.format("[ID: %04d | Tipo: %-4s | Pgs: %3d]", id, tipo, paginas);
    }
}

public class SistemaImpressao {
    private Deque<Documento> filaImpressao;
    private Set<Integer> idsGerados;
    private Random random;
    private static final String[] TIPOS = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

    public SistemaImpressao() {
        this.filaImpressao = new ArrayDeque<>();
        this.idsGerados = new HashSet<>();
        this.random = new Random();
    }

    public Documento gerarDocumentoAleatorio() {
        int id;
        do {
            id = random.nextInt(1000) + 1;
        } while (idsGerados.contains(id));
        
        idsGerados.add(id);
        String tipo = TIPOS[random.nextInt(TIPOS.length)];
        int paginas = random.nextInt(100) + 1;
        
        return new Documento(id, tipo, paginas);
    }

    public void adicionar_documento_normal(Documento doc) {
        filaImpressao.addLast(doc);
        System.out.println("Documento adicionado ao FINAL da fila: " + doc);
    }

    public void adicionar_documento_urgente(Documento doc) {
        filaImpressao.addFirst(doc);
        System.out.println("Documento URGENTE adicionado ao INICIO da fila: " + doc);
    }

    public Documento processar_proximo() {
        if (fila_vazia()) return null;
        Documento doc = filaImpressao.pollFirst();
        idsGerados.remove(doc.getId());
        return doc;
    }

    public Documento processar_ultimo() {
        if (fila_vazia()) return null;
        Documento doc = filaImpressao.pollLast();
        idsGerados.remove(doc.getId());
        return doc;
    }

    public void visualizar_fila() {
        if (fila_vazia()) {
            System.out.println("A fila de impressao esta vazia.");
            return;
        }
        System.out.println("\n--- Fila de Impressao Atual ---");
        System.out.println("(INICIO / URGENTE)");
        for (Documento doc : filaImpressao) {
            System.out.println("  " + doc);
        }
        System.out.println("(FIM / NORMAL)\n");
    }

    public boolean fila_vazia() {
        return filaImpressao.isEmpty();
    }

    public int total_documentos() {
        return filaImpressao.size();
    }

    public int total_paginas() {
        int total = 0;
        for (Documento doc : filaImpressao) {
            total += doc.getPaginas();
        }
        return total;
    }

    public static void main(String[] args) {
        SistemaImpressao sistema = new SistemaImpressao();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 9) {
            System.out.println("\n=== SISTEMA DE CONTROLE DE IMPRESSAO (DEQUE) ===");
            System.out.println("1. Adicionar Documento Normal (Final)");
            System.out.println("2. Adicionar Documento Urgente (Inicio)");
            System.out.println("3. Processar Proximo (Inicio)");
            System.out.println("4. Processar Ultimo (Final - Paralelo)");
            System.out.println("5. Visualizar Fila");
            System.out.println("6. Verificar se Fila esta Vazia");
            System.out.println("7. Ver Total de Documentos");
            System.out.println("8. Ver Total de Paginas");
            System.out.println("9. Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    sistema.adicionar_documento_normal(sistema.gerarDocumentoAleatorio());
                    break;
                case 2:
                    sistema.adicionar_documento_urgente(sistema.gerarDocumentoAleatorio());
                    break;
                case 3:
                    Documento processadoInicio = sistema.processar_proximo();
                    if (processadoInicio != null) {
                        System.out.println("Processado (Inicio): " + processadoInicio);
                    } else {
                        System.out.println("Erro: Fila vazia.");
                    }
                    break;
                case 4:
                    Documento processadoFim = sistema.processar_ultimo();
                    if (processadoFim != null) {
                        System.out.println("Processado (Final): " + processadoFim);
                    } else {
                        System.out.println("Erro: Fila vazia.");
                    }
                    break;
                case 5:
                    sistema.visualizar_fila();
                    break;
                case 6:
                    System.out.println("Fila vazia? " + (sistema.fila_vazia() ? "SIM" : "NAO"));
                    break;
                case 7:
                    System.out.println("Total de documentos na fila: " + sistema.total_documentos());
                    break;
                case 8:
                    System.out.println("Total de paginas a imprimir: " + sistema.total_paginas());
                    break;
                case 9:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }
        scanner.close();
    }
}