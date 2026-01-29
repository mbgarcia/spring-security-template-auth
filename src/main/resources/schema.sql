CREATE SEQUENCE SEQ_USUARIO START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE SEQ_PERFIL START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE SEQ_RECURSO START WITH 1 INCREMENT BY 1;

CREATE TABLE TBL_USUARIO (
    id BIGINT NOT NULL,
    data_cadastro TIMESTAMP,
    data_alteracao TIMESTAMP,
    email VARCHAR(80),
    nome VARCHAR(80),
    cpf_cnpj VARCHAR(14),
    senha VARCHAR(255),
    token_recuperacao_senha VARCHAR(255),
    token_recuperacao_senha_verificado BOOLEAN,
    bool_ativo BOOLEAN,
    PRIMARY KEY (id)
);

CREATE TABLE TBL_PERFIL (
    id BIGINT NOT NULL,
    data_cadastro TIMESTAMP,
    data_alteracao TIMESTAMP,
    nome VARCHAR(50),
    admin BOOLEAN,
    PRIMARY KEY (id)
);

CREATE TABLE TBL_RECURSO (
    id BIGINT NOT NULL,
    descricao VARCHAR(80),
    ativo BOOLEAN NOT NULL,
    url VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE TBL_USUARIO_PERFIL (
    idusuario BIGINT NOT NULL,
    idperfil BIGINT NOT NULL,
    data_cadastro TIMESTAMP,
    data_alteracao TIMESTAMP,
    ativo BOOLEAN,
    PRIMARY KEY (idusuario, idperfil),
    CONSTRAINT fk_usuario_perfil_usuario FOREIGN KEY (idusuario) REFERENCES TBL_USUARIO (id),
    CONSTRAINT fk_usuario_perfil_perfil FOREIGN KEY (idperfil) REFERENCES TBL_PERFIL (id)
);

CREATE TABLE TBL_PERMISSAO (
    idperfil BIGINT NOT NULL,
    idrecurso BIGINT NOT NULL,
    ativo BOOLEAN,
    PRIMARY KEY (idperfil, idrecurso),
    CONSTRAINT fk_permissao_perfil FOREIGN KEY (idperfil) REFERENCES TBL_PERFIL (id),
    CONSTRAINT fk_permissao_recurso FOREIGN KEY (idrecurso) REFERENCES TBL_RECURSO (id)
);
