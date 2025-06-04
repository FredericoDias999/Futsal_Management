-- -----------------------
-- Utilizadores
-- -----------------------
INSERT INTO utilizador (nome, nif, DTYPE, certificado, deleted) VALUES ('João Arbitro','111111111', 'ARBITRO', TRUE, FALSE);

INSERT INTO utilizador (nome, nif, DTYPE, is_gk, deleted) VALUES
                                                ('Pedro GK', '222222222', 'JOGADOR', TRUE, FALSE),
                                                ('Carlos Jogador1', '333333333', 'JOGADOR', FALSE, FALSE),
                                                ('Rui Jogador2', '444444444','JOGADOR', FALSE, FALSE);

-- -----------------------
-- Equipas
-- -----------------------
INSERT INTO equipa (nome) VALUES
                              ('Benfica'),
                              ('Sporting'),
                              ('Porto'),
                              ('Braga'),
                              ('Boavista'),
                              ('Marítimo'),
                              ('Estoril'),
                              ('Vitória SC');


-- -----------------------
-- Equipa_Jogador mapping
-- -----------------------
INSERT INTO equipa_jogador (equipa_id, jogador_id) VALUES
                                                       ((SELECT id FROM equipa WHERE nome = 'Benfica'), (SELECT id FROM utilizador WHERE nome = 'Pedro GK')),
                                                       ((SELECT id FROM equipa WHERE nome = 'Benfica'), (SELECT id FROM utilizador WHERE nome = 'Carlos Jogador1')),
                                                       ((SELECT id FROM equipa WHERE nome = 'Sporting'), (SELECT id FROM utilizador WHERE nome = 'Pedro GK')),
                                                       ((SELECT id FROM equipa WHERE nome = 'Sporting'), (SELECT id FROM utilizador WHERE nome = 'Rui Jogador2'));

-- -----------------------
-- Titulares
-- -----------------------
INSERT INTO titular (id_equipa, nome, gk_id) VALUES
                                           ((SELECT id FROM equipa WHERE nome = 'Benfica'), 'Benfica titular' ,(SELECT id FROM utilizador WHERE nome = 'Pedro GK')),
                                           ((SELECT id FROM equipa WHERE nome = 'Sporting'), 'Sporting titular',(SELECT id FROM utilizador WHERE nome = 'Pedro GK'));

-- -----------------------
-- Titular_Jogadores mapping
-- -----------------------
INSERT INTO jogo (date, is_amigavel, turno, campo , concluido, titular_casa_id, titular_fora_id, arbitro_principal_id) VALUES
    (
                CURRENT_DATE,
                FALSE,
                'DIA',
                'CAMPO_A',
                TRUE,
                (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Benfica'),
                (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Sporting'),
                (SELECT id FROM utilizador WHERE nome = 'João Arbitro')
    );

-- -----------------------
-- Jogo Falta adicionar campo/turno/arbitros
-- -----------------------
INSERT INTO titular_jogadores (titular_id, jogador_id) VALUES
                                                           (
                                                               (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Benfica'),
                                                               (SELECT id FROM utilizador WHERE nome = 'Carlos Jogador1')
                                                           ),
                                                           (
                                                               (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Benfica'),
                                                               (SELECT id FROM utilizador WHERE nome = 'Pedro GK')
                                                           ),
                                                           (
                                                               (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Sporting'),
                                                               (SELECT id FROM utilizador WHERE nome = 'Rui Jogador2')
                                                           ),
                                                           (
                                                               (SELECT t.id FROM titular t JOIN equipa e ON t.id_equipa = e.id WHERE e.nome = 'Sporting'),
                                                               (SELECT id FROM utilizador WHERE nome = 'Pedro GK')
                                                           );

-- -----------------------
-- Jogo_Arbitros mapping
-- -----------------------
INSERT INTO jogo_arbitros (jogo_id, arbitro_id) VALUES
    (
        (SELECT j.id FROM jogo j WHERE j.date = CURRENT_DATE),
        (SELECT id FROM utilizador WHERE nome = 'João Arbitro')
    );

-- -----------------------
-- Estatisticas
-- -----------------------
INSERT INTO estatisticas (jogo_id, resultado, golos_casa, golos_fora) VALUES
    (
        (SELECT j.id FROM jogo j WHERE j.date = CURRENT_DATE),
        'VITORIA_CASA',
        2,
        1
    );

-- -----------------------
-- Golos
-- -----------------------
INSERT INTO golo (minute_scored, jogador_id, estatisticas_id) VALUES
                                                                  (15, (SELECT id FROM utilizador WHERE nome = 'Carlos Jogador1'), (SELECT id FROM estatisticas)),
                                                                  (43, (SELECT id FROM utilizador WHERE nome = 'Rui Jogador2'), (SELECT id FROM estatisticas)),
                                                                  (75, (SELECT id FROM utilizador WHERE nome = 'Carlos Jogador1'), (SELECT id FROM estatisticas));

-- -----------------------
-- Cartoes
-- -----------------------
INSERT INTO cartao (cartao_tipo, arbitro_id, jogador_id, estatisticas_id) VALUES
                                                                  ('AMARELO', (SELECT id FROM utilizador WHERE nome = 'João Arbitro'), (SELECT id FROM utilizador WHERE nome = 'Carlos Jogador1'), (SELECT id FROM estatisticas)),
                                                                  ('VERMELHO', (SELECT id FROM utilizador WHERE nome = 'João Arbitro'),(SELECT id FROM utilizador WHERE nome = 'Rui Jogador2'), (SELECT id FROM estatisticas));

-- -----------------------
-- CampeonatoPontos (inherits from Campeonato)
-- -----------------------

-- Insert the base CampeonatoPontos entity
INSERT INTO campeonato (id, nome, dtype) VALUES (999, 'Liga', 'CampeonatoPontos');

-- Link teams to the CampeonatoPontos
INSERT INTO campeonato_equipa (campeonato_id, equipa_id)
VALUES
    (999, (SELECT id FROM equipa WHERE nome = 'Benfica')),
    (999, (SELECT id FROM equipa WHERE nome = 'Sporting'));

-- Insert Pontuacoes for each team
INSERT INTO pontuacoes (campeonato_id, equipa_id, pontos)
VALUES
    (999, (SELECT id FROM equipa WHERE nome = 'Benfica'), 33),
    (999, (SELECT id FROM equipa WHERE nome = 'Sporting'), 27);

INSERT INTO campeonato_jogo (campeonato_id, jogo_id)
VALUES (
           (SELECT id FROM campeonato WHERE nome = 'Liga'),
           (SELECT id FROM jogo WHERE date = CURRENT_DATE)
    );

-- Conquistas
INSERT INTO conquista (posicao, campeonato_id, equipa_id)
VALUES
    ('PRIMEIRO', 999, (SELECT id FROM equipa WHERE nome = 'Benfica'));
