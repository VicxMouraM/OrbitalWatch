package br.com.fiap3esa.orbitalwatch.domain.satelite;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Satelite")
@Table(name = "satelites")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Satelite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String noradId;
    private Double altitudeOrbitalKm;
    private Double inclinacaoGraus;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", columnDefinition = "VARCHAR(30)")
    private TipoSatelite tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "VARCHAR(20)")
    private StatusSatelite status;

    private LocalDateTime dataLancamento;
    private boolean ativo;

    public Satelite(DadosCadastroSatelite dados) {
        this.nome = dados.nome();
        this.noradId = dados.noradId();
        this.altitudeOrbitalKm = dados.altitudeOrbitalKm();
        this.inclinacaoGraus = dados.inclinacaoGraus();
        this.tipo = dados.tipo();
        this.status = StatusSatelite.ATIVO;
        this.dataLancamento = dados.dataLancamento();
        this.ativo = true;
    }

    public void atualizarInformacoes(DadosAtualizacaoSatelite dados) {
        if (dados.nome() != null && !dados.nome().isBlank()) {
            this.nome = dados.nome();
        }
        if (dados.altitudeOrbitalKm() != null) {
            this.altitudeOrbitalKm = dados.altitudeOrbitalKm();
        }
        if (dados.inclinacaoGraus() != null) {
            this.inclinacaoGraus = dados.inclinacaoGraus();
        }
        if (dados.tipo() != null) {
            this.tipo = dados.tipo();
        }
        if (dados.status() != null) {
            this.status = dados.status();
        }
    }

    public void desativar() {
        this.ativo = false;
        this.status = StatusSatelite.DESATIVADO;
    }
}
