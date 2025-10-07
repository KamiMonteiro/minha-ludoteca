/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minhaludoteca;

import java.util.Arrays;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

/**
 *
 * @author Isabel Camila
 */
public class MinhaLudoteca {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MinhaLudotecaPU");
        EntityManager em = emf.createEntityManager();

        try {
            EntityTransaction tx = em.getTransaction();
            tx.begin();

            // =====  inserir em lote a partir de uma lista =====
            List<JogoDeTabuleiro> maisJogos = Arrays.asList(
                    novoJogo("Tronos de Ferro", "KingWorks", 2010, "3-6", 120, "Conflito"),
                    novoJogo("Expedição Lunar", "MoonQuest", 2022, "1-4", 75, "Exploração"),
                    novoJogo("Mercadores do Mar", "Harbor Games", 2013, "2-5", 60, "Comércio"),
                    novoJogo("Ilha Perdida", "Jungle Corp", 2018, "2-6", 50, "Aventura"),
                    novoJogo("Fuga da Prisão", "Escape Studio", 2016, "2-8", 45, "Cooperativo"),
                    novoJogo("Códigos Secretos", "MindPlay", 2015, "2-8", 20, "Party Game")
            );

            for (JogoDeTabuleiro j : maisJogos) {
                em.persist(j);
            }

            tx.commit();

        } finally {
            em.close();
            emf.close();
        }
    }

    // Método auxiliar fica no arquivo Main 
    private static JogoDeTabuleiro novoJogo(String nome, String fabricante, Integer ano,
            String jogadores, Integer tempo, String genero) {
        JogoDeTabuleiro j = new JogoDeTabuleiro();
        j.setNome(nome);
        j.setFabricante(fabricante);
        j.setAnoLancamento(ano);
        j.setNumeroJogadores(jogadores);
        j.setTempoMedio(tempo);
        j.setGenero(genero);
        return j;
    }

}
