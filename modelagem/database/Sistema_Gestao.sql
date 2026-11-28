USE gestao_escolar;

SELECT * FROM alunos;

SELECT * FROM disciplinas;

SELECT * FROM professores;

SELECT * FROM turma_disciplinas;

SELECT * FROM turmas;

USE gestao_escolar;

SHOW CREATE TABLE alunos;

SHOW CREATE TABLE professores;

SHOW CREATE TABLE disciplinas;

SHOW CREATE TABLE turmas;

SHOW CREATE TABLE turma_disciplinas;

USE gestao_escolar;

SELECT
    matricula,
    nome,
    idade,
    nota1,
    nota2,
    nota3
FROM alunos;

SELECT
    nome,
    email,
    formacao,
    ativo
FROM professores
WHERE ativo = 1;

SELECT
    matricula,
    nome,
    idade
FROM alunos
ORDER BY nome ASC;

SELECT
    COUNT(*) AS total_alunos,
    ROUND(AVG((nota1 + nota2 + nota3) / 3), 2) AS media_geral
FROM alunos;

SELECT
    COUNT(*) AS total_disciplinas,
    SUM(carga_horaria) AS carga_horaria_total
FROM disciplinas;

SELECT
    turno,
    COUNT(*) AS total_turmas
FROM turmas
GROUP BY turno
ORDER BY total_turmas DESC;

SELECT
    t.nome AS turma,
    t.turno,
    d.nome AS disciplina,
    d.carga_horaria,
    p.nome AS professor,
    p.ativo
FROM turma_disciplinas td
INNER JOIN turmas t
    ON td.turma_id = t.id
INNER JOIN disciplinas d
    ON td.disciplina_id = d.id
INNER JOIN professores p
    ON td.professor_id = p.id
ORDER BY t.nome ASC;SELECT
    t.nome AS turma,
    t.turno,
    d.nome AS disciplina,
    d.carga_horaria,
    p.nome AS professor,
    p.ativo
FROM turma_disciplinas td
INNER JOIN turmas t
    ON td.turma_id = t.id
INNER JOIN disciplinas d
    ON td.disciplina_id = d.id
INNER JOIN professores p
    ON td.professor_id = p.id
ORDER BY t.nome ASC;

SELECT
    matricula,
    nome,
    nota1,
    nota2,
    nota3,
    ROUND((nota1 + nota2 + nota3) / 3, 2) AS media,
    CASE
        WHEN (nota1 + nota2 + nota3) / 3 >= 7
            THEN 'Aprovado'
        WHEN (nota1 + nota2 + nota3) / 3 >= 5
            THEN 'Recuperação'
        ELSE 'Reprovado'
    END AS situacao
FROM alunos
ORDER BY nome ASC;

USE gestao_escolar;

SELECT
    (SELECT COUNT(*) FROM alunos) AS total_alunos,
    (SELECT COUNT(*) FROM professores) AS total_professores,
    (SELECT COUNT(*) FROM disciplinas) AS total_disciplinas,
    (SELECT COUNT(*) FROM turmas) AS total_turmas;