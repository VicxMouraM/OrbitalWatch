package br.com.fiap3esa.orbitalwatch.domain.alerta;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Alerta")
@Table(name = "alertas")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sensorId;
    private Long leituraId;
    private String mensagem;

    @Enumerated(EnumType.STRING)
    @Column(name = "nivel", columnDefinition = "VARCHAR(20)")
    private NivelAlerta nivel;

    private LocalDateTime geradoEm;
    private boolean resolvido;
    private LocalDateTime resolvidoEm;

    public Alerta(Long sensorId, Long leituraId, String mensagem, NivelAlerta nivel) {
        this.sensorId = sensorId;
        this.leituraId = leituraId;
        this.mensagem = mensagem;
        this.nivel = nivel;
        this.geradoEm = LocalDateTime.now();
        this.resolvido = false;
    }

    public void resolver() {
        this.resolvido = true;
        this.resolvidoEm = LocalDateTime.now();
    }
}
