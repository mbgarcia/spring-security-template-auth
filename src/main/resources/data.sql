INSERT INTO TBL_USUARIO (
    id,
    email,
    nome,
    cpf_cnpj,
    senha)
VALUES (1, 'admin@mail.com', 'Admin', '12345678901', '$2a$10$6lFQ8FateeI.WfR99YDEp.6cbzx1Dli8FprHXGl71ySwqsRUcmv4O');

INSERT INTO TBL_USUARIO (
    id,
    email,
    nome,
    cpf_cnpj,
    senha)
VALUES (2, 'manager@mail.com', 'Manager', '12345678901', '$2a$10$6lFQ8FateeI.WfR99YDEp.6cbzx1Dli8FprHXGl71ySwqsRUcmv4O');

INSERT INTO TBL_PERFIL(id, nome, admin) VALUES (1, 'Administrator', true);
INSERT INTO TBL_PERFIL(id, nome, admin) VALUES (2, 'Manager', true);

INSERT INTO TBL_RECURSO(id, descricao, ativo, url) VALUES (1, 'Criacao de usuarios', true, '/v1/usuarios/novo/');
INSERT INTO TBL_RECURSO(id, descricao, ativo, url) VALUES (2, 'Inativacao de usuarios', true, '/v1/usuarios/inativar/');

INSERT INTO TBL_USUARIO_PERFIL (idusuario, idperfil, ativo) VALUES (1,1,true);
INSERT INTO TBL_USUARIO_PERFIL (idusuario, idperfil, ativo) VALUES (2,2,true);

INSERT INTO TBL_PERMISSAO VALUES (1,1, true);
INSERT INTO TBL_PERMISSAO VALUES (1,2, true);