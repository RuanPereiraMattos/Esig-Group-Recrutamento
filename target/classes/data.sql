
INSERT INTO cargo (nome) VALUES ('Desenvolvedor Jr'), ('Desenvolvedor Pleno'), ('QA'), ('Analista');

INSERT INTO pessoa (nome, cidade, email, cep, endereco, pais, usuario, telefone, data_nascimento, cargo_id) VALUES
('Ana Silva', 'Natal', 'ana@exemplo.com', '59000-000', 'Rua A, 123', 'Brasil', 'ana', '8499999-0001', '1995-03-10', 1),
('Bruno Lima', 'Mossoró', 'bruno@exemplo.com', '59600-000', 'Rua B, 456', 'Brasil', 'bruno', '8499999-0002', '1990-11-05', 2),
('Carla Souza', 'Caicó', 'carla@exemplo.com', '59300-000', 'Rua C, 789', 'Brasil', 'carla', '8499999-0003', '1988-07-22', 3);

INSERT INTO vencimentos (descricao, valor, tipo) VALUES
('Salário Base Jr', 2500, 'CREDITO'),
('Salário Base Pleno', 5000, 'CREDITO'),
('Salário Base QA', 4000, 'CREDITO'),
('Vale Transporte', 300, 'DEBITO'),
('Plano de Saúde', 400, 'DEBITO'),
('Bônus Produtividade', 600, 'CREDITO');

INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES (1,1),(1,4),(1,5),(1,6);
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES (2,2),(2,4),(2,5);
INSERT INTO cargo_vencimentos (cargo_id, vencimento_id) VALUES (3,3),(3,4),(3,5);
