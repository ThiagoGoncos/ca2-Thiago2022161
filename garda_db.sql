-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: May 25, 2025 at 11:50 AM
-- Server version: 5.7.24
-- PHP Version: 8.3.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `garda_db`
--
CREATE DATABASE IF NOT EXISTS `garda_db` DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE `garda_db`;

-- --------------------------------------------------------

--
-- Table structure for table `garda_stations`
--

CREATE TABLE `garda_stations` (
  `id` bigint(20) NOT NULL,
  `address` varchar(255) DEFAULT NULL,
  `county` varchar(255) DEFAULT NULL,
  `district` varchar(255) DEFAULT NULL,
  `latitude` double DEFAULT NULL,
  `longitude` double DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `station_name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `garda_stations`
--

INSERT INTO `garda_stations` (`id`, `address`, `county`, `district`, `latitude`, `longitude`, `phone`, `station_name`) VALUES
(1, 'Drogheda Road', 'Co. Dublin', 'Balbriggan', 53.61433, -6.191172, '(01)6664500', 'Balbriggan'),
(2, 'Rossmore Avenue', 'Co. Dublin', '\"Ballyfermot, Dublin 20\"', 53.34476, -6.357991, '(01)6667200', 'Ballyfermot'),
(3, 'Main Street', 'Co. Dublin', '\"Ballymun, Dublin 9\"', 53.394531, -6.26371, '(01)6664400', 'Ballymun'),
(4, '15 Sweetman\'s Avenue', 'Co. Dublin', 'Blackrock', 53.299805, -6.177504, '(01)6665200', 'Blackrock'),
(5, 'Main Street', 'Co. Dublin', '\"Blanchardtown, Dublin 15\"', 53.38992, -6.380975, '(01)6667000', 'Blanchardstown'),
(6, '28/30 Chancery Street', 'Co. Dublin', '\"Smithfield, Dublin 7\"', 53.34708, -6.27413, '(01)6668200', 'Bridewell'),
(7, 'Bray Road', 'Co. Dublin', '\"Cabinteely, Dublin 18\"', 53.260789, -6.150651, '(01)6665400', 'Cabinteely'),
(8, 'Navan Road', 'Co. Dublin', 'Dublin 7', 53.364985, -6.30764, '(01)6667400', 'Cabra'),
(9, 'Orchard Lane', 'Co. Dublin', '\"Clondalkin, Dublin 22\"', 53.323146, -6.394958, '(01)6667600', 'Clondalkin'),
(10, 'Strandville Avenue East', 'Co. Dublin', '\"Clontarf, Dublin 3\"', 53.363544, -6.220152, '(01) 6664800', 'Clontarf'),
(11, 'Oscar Traynor Road', 'Co. Dublin', '\"Coolock, Dublin 5\"', 53.390335, -6.201099, '(01) 6664200', 'Coolock'),
(12, '23 Saint Agnes Road', 'Co. Dublin', '\"Crumlin, Dublin 12\"', 53.319567, -6.315017, '(01) 6666200', 'Crumlin'),
(13, '43 Donnybrook Road', 'Co. Dublin', 'Dublin 4', 53.321731, -6.235914, '(01) 6669200', 'Donnybrook'),
(14, 'Terminal Complex', 'Co. Dublin', '\"Dublin Airport, Swords\"', 53.429782, -6.24501, '(01) 6664950', 'Dublin Airport'),
(15, 'Corrig Avenue', 'Co. Dublin', 'Dun Laoghaire', 53.289915, -6.133347, '(01) 6665000', 'Dun Laoghaire'),
(16, 'Dundrum', 'Co. Dublin', 'Dublin 14', 53.289544, -6.242572, '(01) 6665600', 'Dundrum'),
(17, 'Mellowes Road', 'Co. Dublin', '\"Finglas West, Dublin 11\"', 53.389651, -6.306919, '(01) 6667500', 'Finglas'),
(18, '23-28 Fitzgibbon Street', 'Co. Dublin', 'Dublin 14', 53.357735, -6.255359, '(01) 6668400', 'Fitzgibbon Street'),
(19, 'Main Street', 'Co. Dublin', 'Garristown', 53.567052, -6.383903, '(01) 8354112', 'Garristown'),
(20, '8 Dunbo Hill', 'Co. Dublin', 'Howth', 53.387287, -6.069001, '(01) 6664900', 'Howth'),
(21, 'Irishtown Road', 'Co. Dublin', '\"Irishtown Road, Dublin 4\"', 53.338063, -6.22304, '(01) 6669600', 'Irishown'),
(22, 'Kevin Street upper', 'Co. Dublin', 'Dublin 8', 53.338982, -6.270248, '(01) 6669400', 'Kevin Street'),
(23, 'Kilmainham Lane', 'Co. Dublin', 'Dublin 8', 53.341869, -6.304273, '(01) 6669700', 'Kilmainham'),
(24, 'Leixlip Road', 'Co. Dublin', 'Lucan', 53.356052, -6.45068, '(01)6667300', 'Lucan'),
(25, 'Dublin Road', 'Co. Dublin', 'Lusk', 53.523431, -6.167335, '(01) 8437222', 'Lusk'),
(26, '1/2 James\'s Terrace', 'Co. Dublin', 'Malahide', 53.451162, -6.151959, '(01) 6664600', 'Malahide'),
(27, '399 North Circular Road', 'Co. Dublin', 'Dublin 7', 53.360484, -6.266825, '(01) 6668600', 'Mountjoy'),
(28, '13A O\'Connell Street', 'Co. Dublin', 'Dublin 1', 53.3507, -6.2602, '(01) 6668000', 'O\'Connell Street'),
(29, '1-6 Pearse Street', 'Co. Dublin', 'Dublin 2', 53.345702, -6.256269, '(01) 6669000', 'Pearse Street'),
(30, 'All Saints Road', 'Co. Dublin', '\"Raheny, Dublin 5\"', 53.378983, -6.177986, '(01) 6664300', 'Raheny'),
(31, 'Main Street', 'Co. Dublin', 'Rathcoole', 53.281792, -6.464709, '(01) 6667900', 'Rathcoole'),
(32, 'Butterfield Avenue', 'Co. Dublin', '\"Rathfarnham, Dublin 14\"', 53.297388, -6.28815, '(01) 6666500', 'Rathfarnham'),
(33, 'Rathgar Road', 'Co. Dublin', '\"Rathgar Road, Dublin 6\"', 53.321317, -6.267004, '(01) 6666700', 'Rathmines'),
(34, 'Saint Ronan\'s Avenue', 'Co. Dublin', '\"Clondalkin, Dublin 22\"', 53.337899, -6.406023, '(01) 6667700', 'Ronanstown'),
(35, 'Shanowen Road', 'Co. Dublin', '\"Santry , Dublin 9\"', 53.389728, -6.251635, '(01) 6664000', 'Santry'),
(36, 'Dorney Court', 'Co. Dublin', '\"Shankill, Dublin 18\"', 53.233524, -6.121017, '(01) 6665900', 'Shankill'),
(37, '90 Strand Street', 'Co. Dublin', 'Skerries', 53.579593, -6.106963, '(01) 8491211', 'Skerries'),
(38, 'Stepaside', 'Co. Dublin', 'Dulbin 18', 53.253332, -6.21452, '(01) 6665700', 'Stepaside'),
(39, '4-6 Store Street', 'Co. Dublin', 'Dublin 1', 53.350455, -6.252246, '(01) 6668000', 'Store Street'),
(40, 'Crumlin Road', 'Co. Dublin', '\"Crumlin, Dublin 12\"', 53.330191, -6.298731, '(01) 6666600', 'Sundrive Road'),
(41, 'Main Street', 'Co. Dublin', 'Swards', 53.456023, -6.221116, '(01) 6664700', 'Swords'),
(42, 'Belgard Road East', 'Co. Dublin', '\"Tallaght, Dublin 24\"', 53.286801, -6.367838, '(01) 6666000', 'Tallaght'),
(43, '30/32 Terenure Road West', 'Co. Dublin', '\"Terenure, Dublin 6W\"', 53.309815, -6.288029, '(01) 6666400', 'Terenure');

-- --------------------------------------------------------

--
-- Table structure for table `role`
--

CREATE TABLE `role` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `role`
--

INSERT INTO `role` (`id`, `name`) VALUES
(1, 'ROLE_ADMIN');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`id`, `name`, `password`) VALUES
(1, 'CCT1234', '$2a$10$NamleaEpC3XrYc4usZSKlenkuX/c1OVlXseuC4WUs9OKf.4wDiYWi');

-- --------------------------------------------------------

--
-- Table structure for table `user_roles`
--

CREATE TABLE `user_roles` (
  `user_id` bigint(20) NOT NULL,
  `role_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `user_roles`
--

INSERT INTO `user_roles` (`user_id`, `role_id`) VALUES
(1, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `garda_stations`
--
ALTER TABLE `garda_stations`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `role`
--
ALTER TABLE `role`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK8sewwnpamngi6b1dwaa88askk` (`name`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `user_roles`
--
ALTER TABLE `user_roles`
  ADD PRIMARY KEY (`user_id`,`role_id`),
  ADD KEY `FKrhfovtciq1l558cw6udg0h0d3` (`role_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `garda_stations`
--
ALTER TABLE `garda_stations`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=44;

--
-- AUTO_INCREMENT for table `role`
--
ALTER TABLE `role`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `user_roles`
--
ALTER TABLE `user_roles`
  ADD CONSTRAINT `FK55itppkw3i07do3h7qoclqd4k` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  ADD CONSTRAINT `FKrhfovtciq1l558cw6udg0h0d3` FOREIGN KEY (`role_id`) REFERENCES `role` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
