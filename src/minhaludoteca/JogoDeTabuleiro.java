/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minhaludoteca;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Isabel Camila
 */
@Entity
@Table(name = "jogo_tabuleiro")
public class JogoDeTabuleiro implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = true, length = 120)
    private String fabricante;

    @Column(name = "ano_lancamento", nullable = true)
    private Integer anoLancamento;

    // Pode ser "2-4", "1-8" etc
    @Column(name = "numero_jogadores", length = 20)
    private String numeroJogadores;

    // Tempo médio de partida em minutos
    @Column(name = "tempo_medio")
    private Integer tempoMedio;

    @Column(length = 80)
    private String genero;

    // Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public Integer getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(Integer anoLancamento) { this.anoLancamento = anoLancamento; }

    public String getNumeroJogadores() { return numeroJogadores; }
    public void setNumeroJogadores(String numeroJogadores) { this.numeroJogadores = numeroJogadores; }

    public Integer getTempoMedio() { return tempoMedio; }
    public void setTempoMedio(Integer tempoMedio) { this.tempoMedio = tempoMedio; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof JogoDeTabuleiro)) return false;
        JogoDeTabuleiro that = (JogoDeTabuleiro) o;
        return Objects.equals(id, that.id);
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
}