package br.com.fiap3esa.orbitalwatch.domain.satelite;

public record DadosListagemSatelite(
        Long id,
        String nome,
        String noradId,
        TipoSatelite tipo,
        StatusSatelite status) {

    public DadosListagemSatelite(Satelite satelite) {
        this(
                satelite.getId(),
                satelite.getNome(),
                satelite.getNoradId(),
                satelite.getTipo(),
                satelite.getStatus()
        );
    }
}
