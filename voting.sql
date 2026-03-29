-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 23, 2024 at 07:10 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `voting`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `get_total_votes` (IN `party_name` VARCHAR(10), OUT `total_votes` INT)   BEGIN
SELECT SUM(votes) INTO total_votes FROM candidate_details INNER
JOIN vote_details ON candidate_details.candidateId=vote_details.candidateId WHERE party = party_name;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `get_votes` (IN `id` INT, OUT `total_votes` INT)   BEGIN
SELECT votes INTO total_votes FROM vote_details WHERE candidateId = id;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `get_winner` (OUT `party_name` VARCHAR(10), OUT `total_votes` INT)   BEGIN
SELECT party,SUM(votes) INTO party_name,total_votes FROM candidate_details INNER
JOIN vote_details ON candidate_details.candidateId=vote_details.candidateId GROUP BY party ORDER BY SUM(votes) DESC LIMIT 1;
END$$

--
-- Functions
--
CREATE DEFINER=`root`@`localhost` FUNCTION `check_date` (`date` DATE) RETURNS TINYINT(1)  BEGIN
IF date<CURRENT_DATE THEN
RETURN true;
ELSE
RETURN false;
END if;
END$$

CREATE DEFINER=`root`@`localhost` FUNCTION `check_duplicate_mno` (`new_mno` BIGINT) RETURNS TINYINT(1)  BEGIN
IF (SELECT COUNT(*) FROM voter_Details WHERE mno = new_mno) = 1 THEN
RETURN true;
ELSE
RETURN false;
END IF;
END$$

CREATE DEFINER=`root`@`localhost` FUNCTION `check_mno` (`mno` BIGINT) RETURNS TINYINT(1)  BEGIN
IF mno>=1000000000 AND mno<=9999999999 THEN
RETURN true;
ELSE
RETURN false;
END if;
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `admin_details`
--

CREATE TABLE `admin_details` (
  `username` varchar(10) NOT NULL,
  `password` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin_details`
--

INSERT INTO `admin_details` (`username`, `password`) VALUES
('a', '1'),
('w', '2');

-- --------------------------------------------------------

--
-- Table structure for table `candidate_details`
--

CREATE TABLE `candidate_details` (
  `candidateId` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `gender` varchar(10) NOT NULL,
  `dob` date NOT NULL,
  `party` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `candidate_details`
--

INSERT INTO `candidate_details` (`candidateId`, `name`, `gender`, `dob`, `party`) VALUES
(1, 'Rajesh Shah', 'Male', '1978-11-05', 'BJP'),
(2, 'Ramesh Patel', 'Male', '1982-11-05', 'AAP'),
(3, 'Pooja Sharma', 'Female', '1988-09-22', 'OTHER'),
(4, 'Suresh Verma', 'Male', '1985-01-30', 'CON'),
(5, 'Priya Patel', 'Female', '1990-03-12', 'BJP'),
(6, 'Kavya Singh', 'Female', '1983-11-05', 'CON'),
(7, 'Advait Khanna', 'Male', '1973-08-09', 'OTHER'),
(8, 'Vivaan Mehta', 'Male', '1997-04-08', 'BJP'),
(9, 'Myra Choudhary', 'Female', '1990-02-18', 'BJP'),
(10, 'Ishaan Sharma', 'Male', '1991-09-10', 'AAP');

--
-- Triggers `candidate_details`
--
DELIMITER $$
CREATE TRIGGER `add_to_vote_details` AFTER INSERT ON `candidate_details` FOR EACH ROW BEGIN
INSERT INTO vote_details (candidateId) VALUES (new.candidateId);
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `remove_from_vote_details` AFTER DELETE ON `candidate_details` FOR EACH ROW DELETE FROM vote_details WHERE candidateId = old.candidateId
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `result`
--

CREATE TABLE `result` (
  `party` varchar(10) NOT NULL,
  `votes` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `voter_details`
--

CREATE TABLE `voter_details` (
  `voterId` int(11) NOT NULL,
  `password` varchar(10) NOT NULL,
  `name` varchar(50) NOT NULL,
  `address` varchar(50) NOT NULL,
  `mno` bigint(20) NOT NULL,
  `voted` varchar(10) NOT NULL DEFAULT 'false'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `voter_details`
--

INSERT INTO `voter_details` (`voterId`, `password`, `name`, `address`, `mno`, `voted`) VALUES
(123456, 'abc@123', 'Suresh Patel', '012 Forest Rd, Ahmedabad', 9876543210, 'false'),
(234567, 'edr@666', 'Ramesh Jha', '123 Hillside, Lucknow', 7847483647, 'true'),
(345678, 'wer@678', 'Sara Verma', '56 Skydeck, Mumbai', 7699532389, 'false'),
(456789, 'xyz@789', 'Ram Patel', '27 Enclave, Delhi', 8867546998, 'false'),
(567890, 'tuv@890', 'Neha Gupta', '12 Riverside, Chennai', 9898686855, 'false');

-- --------------------------------------------------------

--
-- Table structure for table `vote_details`
--

CREATE TABLE `vote_details` (
  `candidateId` int(11) NOT NULL,
  `votes` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `vote_details`
--

INSERT INTO `vote_details` (`candidateId`, `votes`) VALUES
(1, 582),
(2, 800),
(3, 78),
(4, 129),
(5, 53),
(6, 154),
(7, 722),
(8, 68),
(9, 99),
(10, 100);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin_details`
--
ALTER TABLE `admin_details`
  ADD PRIMARY KEY (`username`);

--
-- Indexes for table `candidate_details`
--
ALTER TABLE `candidate_details`
  ADD PRIMARY KEY (`candidateId`);

--
-- Indexes for table `result`
--
ALTER TABLE `result`
  ADD PRIMARY KEY (`party`);

--
-- Indexes for table `voter_details`
--
ALTER TABLE `voter_details`
  ADD PRIMARY KEY (`voterId`),
  ADD UNIQUE KEY `mno` (`mno`);

--
-- Indexes for table `vote_details`
--
ALTER TABLE `vote_details`
  ADD PRIMARY KEY (`candidateId`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
