-- =============================================================
-- SCRIPT SQL - TRABALHO M2 - WHATSAPP CRUD
-- Disciplina: Algoritmos e Programação I / POO
-- Alunos: Luiz Eduardo Costa, Erik Andriani Vargas e Deusdith de Souza Neto
-- =============================================================

CREATE TABLE IF NOT EXISTS usuario (
    id        SERIAL PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    biografia VARCHAR(255),
    telefone  VARCHAR(20)  NOT NULL,
    senha     VARCHAR(100) NOT NULL
);

INSERT INTO usuario (nome, biografia, telefone, senha) VALUES
    ('Luiz Eduardo', 'Professor da Univali', '49999999999', '123'),
    ('Erik Vargas',  'Estudante de CC na UNIVALI BC', '48988888888', '456'),
    ('Deusdith Neto',  'Estudante de CC na UNIVALI ITAJAI',    '47977777777', '789');
