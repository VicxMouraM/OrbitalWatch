CREATE TABLE sensores (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(30) NOT NULL,
    limite_minimo DOUBLE NOT NULL,
    limite_maximo DOUBLE NOT NULL,
    unidade VARCHAR(20) NOT NULL,
    satelite_id BIGINT,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,

    PRIMARY KEY (id),
    CONSTRAINT fk_sensor_satelite FOREIGN KEY (satelite_id) REFERENCES satelites(id)
);
