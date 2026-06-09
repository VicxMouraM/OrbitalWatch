CREATE TABLE alertas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    sensor_id BIGINT NOT NULL,
    leitura_id BIGINT NOT NULL,
    mensagem VARCHAR(500) NOT NULL,
    nivel VARCHAR(20) NOT NULL,
    gerado_em DATETIME NOT NULL,
    resolvido BOOLEAN NOT NULL DEFAULT FALSE,
    resolvido_em DATETIME,

    PRIMARY KEY (id),
    CONSTRAINT fk_alerta_sensor FOREIGN KEY (sensor_id) REFERENCES sensores(id),
    CONSTRAINT fk_alerta_leitura FOREIGN KEY (leitura_id) REFERENCES leituras(id)
);
