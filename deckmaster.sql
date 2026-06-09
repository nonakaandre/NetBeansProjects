-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Tempo de geração: 09/06/2026 às 04:06
-- Versão do servidor: 10.4.32-MariaDB
-- Versão do PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `deckmaster`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `cliente`
--

CREATE TABLE `cliente` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `nascimento` date NOT NULL,
  `endereco` varchar(200) NOT NULL,
  `telefone` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `cliente`
--

INSERT INTO `cliente` (`id`, `nome`, `nascimento`, `endereco`, `telefone`) VALUES
(1, 'Rodrigo Silva', '1989-08-26', 'Rua das Flores, 123 - Marília/SP', '(14) 99999-0001'),
(2, 'Ana Paula Lima', '1995-03-14', 'Av. Brasil, 456 - Marília/SP', '(14) 99999-0002'),
(3, 'Carlos Mendes', '2001-11-30', 'Rua XV de Novembro, 78 - Marília/SP', '(14) 99999-0003'),
(4, 'Rodrigo Silva', '1989-08-26', 'Rua das Flores, 123 - Marília/SP', '(14) 99999-0001'),
(5, 'Ana Paula Lima', '1995-03-14', 'Av. Brasil, 456 - Marília/SP', '(14) 99999-0002'),
(6, 'Carlos Mendes', '2001-11-30', 'Rua XV de Novembro, 78 - Marília/SP', '(14) 99999-0003'),
(7, 'Fernanda Costa', '1998-07-22', 'Rua Tiradentes, 321 - Marília/SP', '(14) 99999-0004'),
(8, 'Lucas Oliveira', '2003-01-15', 'Av. Sampaio Vidal, 89 - Marília/SP', '(14) 99999-0005');

-- --------------------------------------------------------

--
-- Estrutura para tabela `itens_venda`
--

CREATE TABLE `itens_venda` (
  `id` int(11) NOT NULL,
  `id_venda` int(11) NOT NULL,
  `id_produto` int(11) NOT NULL,
  `quantidade` int(11) NOT NULL,
  `preco_unitario` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Estrutura para tabela `produtos`
--

CREATE TABLE `produtos` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `colecao` varchar(100) NOT NULL DEFAULT '',
  `categoria` varchar(50) NOT NULL DEFAULT '',
  `preco` decimal(10,2) NOT NULL,
  `qtd_estoque` int(11) NOT NULL DEFAULT 0,
  `ativo` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Despejando dados para a tabela `produtos`
--

INSERT INTO `produtos` (`id`, `nome`, `colecao`, `categoria`, `preco`, `qtd_estoque`, `ativo`) VALUES
(1, 'Lightning Bolt', 'Magic: The Gathering', 'Carta Avulsa', 15.00, 20, 1),
(2, 'Booster Duskmourn', 'Magic: Duskmourn', 'Booster', 60.00, 15, 1),
(3, 'Charizard ex', 'Pokémon: Obsidian Flames', 'Carta Avulsa', 120.00, 5, 1),
(4, 'Deck Starter Pikachu', 'Pokémon: Scarlet & Violet', 'Deck', 89.90, 10, 1),
(5, 'Sleeves Dragon Shield', 'Acessórios', 'Acessório', 45.00, 50, 1),
(6, 'Blue-Eyes White Dragon', 'Yu-Gi-Oh! Legend of Blue Eyes', 'Carta Avulsa', 35.00, 8, 1),
(7, 'Lightning Bolt', '', 'Carta Avulsa', 15.00, 20, 1),
(8, 'Charizard ex', '', 'Carta Avulsa', 120.00, 5, 1),
(9, 'Blue-Eyes White Dragon', '', 'Carta Avulsa', 35.00, 8, 1),
(10, 'Booster Duskmourn', '', 'Booster', 60.00, 15, 1),
(11, 'Booster Obsidian Flames', '', 'Booster', 55.00, 10, 1),
(12, 'Deck Starter Pikachu', '', 'Deck', 89.90, 10, 1),
(13, 'Deck Commander Magic', '', 'Deck', 149.90, 6, 1),
(14, 'Sleeves Dragon Shield', '', 'Acessório', 45.00, 50, 1),
(15, 'Playmat Magic', '', 'Acessório', 89.00, 12, 1),
(16, 'Dado de Vida MTG', '', 'Acessório', 25.00, 30, 1);

-- --------------------------------------------------------

--
-- Estrutura para tabela `vendas`
--

CREATE TABLE `vendas` (
  `id` int(11) NOT NULL,
  `id_cliente` int(11) NOT NULL,
  `data_hora` datetime NOT NULL DEFAULT current_timestamp(),
  `valor_total` decimal(10,2) NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'FINALIZADA'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`id`);

--
-- Índices de tabela `itens_venda`
--
ALTER TABLE `itens_venda`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_item_venda` (`id_venda`),
  ADD KEY `fk_item_produto` (`id_produto`);

--
-- Índices de tabela `produtos`
--
ALTER TABLE `produtos`
  ADD PRIMARY KEY (`id`);

--
-- Índices de tabela `vendas`
--
ALTER TABLE `vendas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_venda_cliente` (`id_cliente`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `cliente`
--
ALTER TABLE `cliente`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de tabela `itens_venda`
--
ALTER TABLE `itens_venda`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de tabela `produtos`
--
ALTER TABLE `produtos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT de tabela `vendas`
--
ALTER TABLE `vendas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
