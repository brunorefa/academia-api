CREATE TABLE planos (
  id serial PRIMARY KEY,
  nome varchar(255),
  valor numeric,
  duracao_dias integer
);

CREATE TABLE instrutores (
  id serial PRIMARY KEY,
  nome varchar(255),
  especialidade varchar(255)
);

CREATE TABLE aulas (
  id serial PRIMARY KEY,
  titulo varchar(255),
  horario timestamp,
  instrutor_id integer references instrutores(id)
);

CREATE TABLE alunos (
  id serial PRIMARY KEY,
  nome varchar(255) not null,
  email varchar(255),
  telefone varchar(50),
  data_nascimento date,
  plano_id integer references planos(id)
);
