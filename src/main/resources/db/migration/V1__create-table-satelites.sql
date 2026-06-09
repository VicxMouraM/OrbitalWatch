CREATE TABLE satelites (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    norad_id VARCHAR(20) NOT NULL UNIQUE,
    altitude_orbital_km DOUBLE NOT NULL,
    inclinacao_graus DOUBLE NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL,
    data_lancamento DATETIME NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,

    PRIMARY KEY (id)
);
