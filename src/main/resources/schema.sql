
DROP TABLE IF EXISTS pessoa_salario_consolidado;
DROP TABLE IF EXISTS cargo_vencimentos;
DROP TABLE IF EXISTS vencimentos;
DROP TABLE IF EXISTS pessoa;
DROP TABLE IF EXISTS cargo;

CREATE TABLE IF NOT EXISTS cargo (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pessoa (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  cidade VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL,
  cep VARCHAR(255) NOT NULL,
  endereco VARCHAR(255) NOT NULL,
  pais VARCHAR(255) NOT NULL,
  usuario VARCHAR(255) NOT NULL,
  telefone VARCHAR(255) NOT NULL,
  data_nascimento DATE NOT NULL,
  cargo_id INT,
  CONSTRAINT fk_pessoa_cargo FOREIGN KEY (cargo_id) REFERENCES cargo(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vencimentos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  descricao VARCHAR(255) NOT NULL,
  valor INT NOT NULL,
  tipo ENUM('CREDITO','DEBITO') NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS cargo_vencimentos (
  id INT AUTO_INCREMENT PRIMARY KEY,
  cargo_id INT,
  vencimento_id INT,
  CONSTRAINT fk_cv_cargo FOREIGN KEY (cargo_id) REFERENCES cargo(id),
  CONSTRAINT fk_cv_venc FOREIGN KEY (vencimento_id) REFERENCES vencimentos(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pessoa_salario_consolidado (
  pessoa_id INT PRIMARY KEY,
  nome_pessoa VARCHAR(255) NOT NULL,
  nome_cargo VARCHAR(255) NOT NULL,
  salario INT,
  CONSTRAINT fk_spc_pessoa FOREIGN KEY (pessoa_id) REFERENCES pessoa(id)
) ENGINE=InnoDB;
