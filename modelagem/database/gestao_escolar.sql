-- MySQL dump 10.13  Distrib 26.10.0, for Win64 (x86_64)
--
-- Host: localhost    Database: gestao_escolar
-- ------------------------------------------------------
-- Server version	26.10.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `gestao_escolar`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `gestao_escolar` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `gestao_escolar`;

--
-- Table structure for table `alunos`
--

DROP TABLE IF EXISTS `alunos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `alunos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `matricula` varchar(20) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `idade` int NOT NULL,
  `nota1` decimal(4,2) NOT NULL,
  `nota2` decimal(4,2) NOT NULL,
  `nota3` decimal(4,2) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `matricula` (`matricula`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `alunos`
--

LOCK TABLES `alunos` WRITE;
/*!40000 ALTER TABLE `alunos` DISABLE KEYS */;
INSERT INTO `alunos` VALUES (1,'001','Acassio da silva',27,9.50,8.50,7.00),(2,'002','Vinicius Cibuin',26,10.00,8.50,6.50),(3,'003','Clodovil valerio',22,5.50,6.50,10.00),(4,'004','Felipe volpato',27,8.80,9.90,7.00),(5,'005','Cesar augusto',25,5.50,8.30,9.00),(6,'006','Lara Fabian',25,5.00,8.00,7.00),(7,'007','Giovana lopes',19,10.00,9.00,5.00),(8,'008','Albertina de jesus',18,8.00,5.00,6.00),(9,'009','Filomena augusta',22,7.00,5.00,4.00),(10,'010','Jose augusto',27,10.00,6.50,7.60),(11,'011','Valmir antonio ',23,5.50,3.30,3.30),(12,'012','Roberto Scanavachia',18,5.40,5.50,8.50),(13,'013','Renato augusto soares',28,3.30,5.40,6.50),(14,'014','Beatriz soares de oliveira',21,1.00,0.00,5.50),(15,'015','Vitoria leite costa',22,5.40,6.50,2.50);
/*!40000 ALTER TABLE `alunos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `disciplinas`
--

DROP TABLE IF EXISTS `disciplinas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `disciplinas` (
  `id` int NOT NULL AUTO_INCREMENT,
  `codigo` varchar(20) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `descricao` varchar(255) DEFAULT NULL,
  `carga_horaria` int NOT NULL,
  `ativa` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `codigo` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `disciplinas`
--

LOCK TABLES `disciplinas` WRITE;
/*!40000 ALTER TABLE `disciplinas` DISABLE KEYS */;
INSERT INTO `disciplinas` VALUES (1,'JAVA001','Programação Java','Fundamentos da linguagem java',80,1),(2,'JAVA002','Programação Orientada a Objetos','Estudo de classes, objetos, herança e polimorfismo.',80,1),(3,'JAVA003','Modelagem de Dados','MySQL e Estrutura de Dados',80,1),(4,'JAVA004','Business Intelligence','PowerBI',88,1),(5,'INGL005','Ingles básico','Verb To Be ',60,1),(6,'ALG006','Algoritmos de Programação','Algoritmos e Visualg',80,1),(7,'DESW007','Desenvolvimento Web','Desenvolvimento Mobile e criação de sites',80,1),(8,'DEVO008','DEVOps','Kubernets e Microservices',80,0),(9,'DAD009','Dados Em Nuvem','Redes Em Nuvem',80,0);
/*!40000 ALTER TABLE `disciplinas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `professores`
--

DROP TABLE IF EXISTS `professores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `professores` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `telefone` varchar(30) DEFAULT NULL,
  `formacao` varchar(100) NOT NULL,
  `ativo` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `professores`
--

LOCK TABLES `professores` WRITE;
/*!40000 ALTER TABLE `professores` DISABLE KEYS */;
INSERT INTO `professores` VALUES (1,'Carlos Henrique','carlos.henrique.@example.com','(19) 99999-0007','Modelagem de dados ',1),(2,'Mateus Nascimento Silva','mateus.nascimento@example.com','(19) 99999-0006','Análise e Desenvolvimento de Sistemas',1),(3,'Beto da silva','beto.silva@example.com','(19) 99999-0005','Programação orientada a objetos',1),(4,'José Peres','jose.peres@example.com','(19) 99999-0004','Business inteligence ',1),(5,'Armando teodoro','armando.teodoro@example.com','(19) 99999-0003','Ingles Basico',1),(6,'Theodoro Eduardo','theodoro.eduardo@example.com','(19) 99999-0002','Desenvolvimento Web',1),(7,'Sonia Modena','sonia.modena@example.com','(19) 99999-0001','Algoritmos de programação',1),(8,'Roberto Alves','roberto.alves@example.com','(19) 99999-0000','DevOPS',0),(9,'Alexandre Pato','alexandre.pato@example.com','(19) 99999-0010','Dados em Nuvem',0);
/*!40000 ALTER TABLE `professores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `turma_disciplinas`
--

DROP TABLE IF EXISTS `turma_disciplinas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `turma_disciplinas` (
  `id` int NOT NULL AUTO_INCREMENT,
  `turma_id` int NOT NULL,
  `disciplina_id` int NOT NULL,
  `professor_id` int NOT NULL,
  `ativa` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_turma_disciplina` (`turma_id`,`disciplina_id`),
  KEY `fk_td_disciplina` (`disciplina_id`),
  KEY `fk_td_professor` (`professor_id`),
  CONSTRAINT `fk_td_disciplina` FOREIGN KEY (`disciplina_id`) REFERENCES `disciplinas` (`id`),
  CONSTRAINT `fk_td_professor` FOREIGN KEY (`professor_id`) REFERENCES `professores` (`id`),
  CONSTRAINT `fk_td_turma` FOREIGN KEY (`turma_id`) REFERENCES `turmas` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `turma_disciplinas`
--

LOCK TABLES `turma_disciplinas` WRITE;
/*!40000 ALTER TABLE `turma_disciplinas` DISABLE KEYS */;
INSERT INTO `turma_disciplinas` VALUES (1,1,1,2,1),(2,2,2,3,1),(3,3,3,1,1),(4,4,4,4,1),(5,5,5,5,1),(6,6,6,6,1),(7,7,7,7,1),(8,8,8,8,0),(9,9,9,9,0);
/*!40000 ALTER TABLE `turma_disciplinas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `turmas`
--

DROP TABLE IF EXISTS `turmas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `turmas` (
  `id` int NOT NULL AUTO_INCREMENT,
  `codigo` varchar(20) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `ano_letivo` int NOT NULL,
  `semestre` tinyint NOT NULL,
  `turno` varchar(20) NOT NULL,
  `ativa` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `codigo` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `turmas`
--

LOCK TABLES `turmas` WRITE;
/*!40000 ALTER TABLE `turmas` DISABLE KEYS */;
INSERT INTO `turmas` VALUES (1,'ADS2027-N','Analise e Desenvolvimento de Sistemas',2027,1,'tarde',1),(2,'POO2027-M','Programação Orientada a Objetos',2027,2,'manhã',1),(3,'MOD2027-T','Modelagem de dados ',2027,2,'tarde',1),(4,'BUSI2027-N','Business intelligence',2027,1,'noite',1),(5,'INGL2027 -M','Ingles A1',2027,1,'manhã',1),(6,'ALG2027-M','Algoritmos Basico',2027,2,'manhã',1),(7,'DESW2027-N','Desenvolvimento Mobile',2027,1,'noite',1),(8,'DEVO2027-M','DEVOps',2027,1,'manhã',0),(9,'DADS2027-N','Dados Em Nuvem',2027,1,'noite',0);
/*!40000 ALTER TABLE `turmas` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-27 22:57:46
