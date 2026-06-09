INSERT INTO satelites (nome, norad_id, altitude_orbital_km, inclinacao_graus, tipo, status, data_lancamento, ativo)
VALUES
    ('CBERS-4A', '44883', 628.0, 97.8, 'OBSERVACAO_TERRESTRE', 'ATIVO', '2019-12-20 03:22:00', TRUE),
    ('Amazonia-1', '47699', 752.0, 98.4, 'OBSERVACAO_TERRESTRE', 'ATIVO', '2021-02-28 18:54:00', TRUE),
    ('SGDC-1', '42982', 35786.0, 0.0, 'COMUNICACAO', 'ATIVO', '2017-05-04 21:50:00', TRUE);

INSERT INTO sensores (nome, tipo, limite_minimo, limite_maximo, unidade, satelite_id, ativo)
VALUES
    ('Sensor Temperatura CBERS-4A', 'TEMPERATURA', -40.0, 80.0, '°C', 1, TRUE),
    ('Sensor Radiação CBERS-4A', 'RADIACAO', 0.0, 500.0, 'mGy/h', 1, TRUE),
    ('Sensor Detecção Fogo Amazonia-1', 'DETECCAO_FOGO', 0.0, 1.0, 'índice', 2, TRUE),
    ('Sensor CO2 Amazonia-1', 'CO2', 300.0, 500.0, 'ppm', 2, TRUE),
    ('Sensor Temperatura Solo (terrestre)', 'TEMPERATURA', -10.0, 60.0, '°C', NULL, TRUE);
