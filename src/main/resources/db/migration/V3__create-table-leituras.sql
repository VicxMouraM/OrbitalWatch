CREATE TABLE leituras (
    id BIGINT NOT NULL AUTO_INCREMENT,
    sensor_id BIGINT NOT NULL,
    valor DOUBLE NOT NULL,
    unidade VARCHAR(20) NOT NULL,
    registrada_em DATETIME NOT NULL,
    anomalia BOOLEAN NOT NULL DEFAULT FALSE,
    observacao VARCHAR(255),

    PRIMARY KEY (id),
    CONSTRAINT fk_leitura_sensor FOREIGN KEY (sensor_id) REFERENCES sensores(id)
);
