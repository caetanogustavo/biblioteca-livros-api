INSERT INTO Autor (Nome) VALUES ('Robert C. Martin');
INSERT INTO Autor (Nome) VALUES ('Martin Fowler');
INSERT INTO Autor (Nome) VALUES ('Eric Evans');

INSERT INTO Assunto (Descricao) VALUES ('Arquitetura');
INSERT INTO Assunto (Descricao) VALUES ('Codigo Limpo');
INSERT INTO Assunto (Descricao) VALUES ('Modelagem');

INSERT INTO Livro (Titulo, Editora, Edicao, AnoPublicacao, Valor)
VALUES ('Clean Code', 'Prentice Hall', 1, '2008', 189.90);
INSERT INTO Livro (Titulo, Editora, Edicao, AnoPublicacao, Valor)
VALUES ('Refactoring', 'Addison-Wesley', 2, '2018', 229.50);
INSERT INTO Livro (Titulo, Editora, Edicao, AnoPublicacao, Valor)
VALUES ('Domain-Driven Design', 'Addison-Wesley', 1, '2003', 210.00);

INSERT INTO Livro_Autor (Livro_Codl, Autor_CodAu) VALUES (1, 1);
INSERT INTO Livro_Autor (Livro_Codl, Autor_CodAu) VALUES (2, 2);
INSERT INTO Livro_Autor (Livro_Codl, Autor_CodAu) VALUES (3, 3);

INSERT INTO Livro_Assunto (Livro_Codl, Assunto_codAs) VALUES (1, 2);
INSERT INTO Livro_Assunto (Livro_Codl, Assunto_codAs) VALUES (1, 1);
INSERT INTO Livro_Assunto (Livro_Codl, Assunto_codAs) VALUES (2, 2);
INSERT INTO Livro_Assunto (Livro_Codl, Assunto_codAs) VALUES (3, 3);
