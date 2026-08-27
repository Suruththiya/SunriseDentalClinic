-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 22, 2026 at 06:15 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dental_clinic`
--

-- --------------------------------------------------------

--
-- Table structure for table `appointments`
--

CREATE TABLE `appointments` (
  `appointment_id` int(11) NOT NULL,
  `appointment_number` varchar(20) NOT NULL,
  `patient_id` int(11) NOT NULL,
  `dentist_id` int(11) NOT NULL,
  `treatment_id` int(11) NOT NULL,
  `appointment_date` date NOT NULL,
  `appointment_time` time NOT NULL,
  `status` enum('scheduled','approved','completed','cancelled','no-show','delayed') DEFAULT 'scheduled',
  `notes` text DEFAULT NULL,
  `delay_reason` text DEFAULT NULL,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointments`
--

INSERT INTO `appointments` (`appointment_id`, `appointment_number`, `patient_id`, `dentist_id`, `treatment_id`, `appointment_date`, `appointment_time`, `status`, `notes`, `delay_reason`, `created_by`, `created_at`, `updated_at`) VALUES
(1, 'APT-20260821-001', 2, 1, 2, '2026-08-22', '11:30:00', 'approved', '', NULL, 1, '2026-08-21 05:37:04', '2026-08-21 11:40:26'),
(15, 'TEST-1787310862836', 1, 1, 1, '2026-08-25', '10:00:00', 'scheduled', 'Test appointment', NULL, 1, '2026-08-21 11:14:22', '2026-08-21 11:14:22'),
(17, 'APT-20260821-002', 3, 4, 6, '2026-08-21', '09:00:00', 'approved', '', NULL, 1, '2026-08-21 11:22:50', '2026-08-21 11:40:18'),
(18, 'APT-20260821-003', 1, 4, 6, '2026-08-30', '10:00:00', 'delayed', ' | Delayed: ', NULL, 1, '2026-08-21 11:33:46', '2026-08-21 11:40:55'),
(19, 'APT-20260821-004', 1, 2, 2, '2026-08-25', '10:10:00', 'scheduled', '', NULL, 1, '2026-08-21 11:38:58', '2026-08-21 11:38:58');

-- --------------------------------------------------------

--
-- Table structure for table `bills`
--

CREATE TABLE `bills` (
  `bill_id` int(11) NOT NULL,
  `bill_number` varchar(20) NOT NULL,
  `appointment_id` int(11) NOT NULL,
  `consultation_fee` decimal(10,2) DEFAULT 500.00,
  `treatment_cost` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  `tax` decimal(10,2) DEFAULT 0.08,
  `total_amount` decimal(10,2) NOT NULL,
  `payment_status` enum('pending','paid','partially_paid') DEFAULT 'pending',
  `payment_method` varchar(50) DEFAULT NULL,
  `payment_date` datetime DEFAULT NULL,
  `generated_by` int(11) DEFAULT NULL,
  `generated_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bills`
--

INSERT INTO `bills` (`bill_id`, `bill_number`, `appointment_id`, `consultation_fee`, `treatment_cost`, `subtotal`, `tax`, `total_amount`, `payment_status`, `payment_method`, `payment_date`, `generated_by`, `generated_at`) VALUES
(1, 'BILL-1787290668661', 1, 500.00, 5000.00, 5500.00, 440.00, 5940.00, 'pending', NULL, NULL, 1, '2026-08-21 05:37:48'),
(2, 'BILL-1787312143098', 18, 500.00, 25000.00, 25500.00, 2040.00, 27540.00, 'pending', NULL, NULL, 1, '2026-08-21 11:35:43');

-- --------------------------------------------------------

--
-- Table structure for table `dentists`
--

CREATE TABLE `dentists` (
  `dentist_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `specialization` varchar(100) DEFAULT NULL,
  `phone` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `is_available` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dentists`
--

INSERT INTO `dentists` (`dentist_id`, `user_id`, `specialization`, `phone`, `email`, `is_available`) VALUES
(1, 3, 'General Dentistry, Orthodontics', '+94759964970', 'dr.shuththiya@sunrisedental.lk', 1),
(2, 4, 'General Dentistry, Orthodontics', '+94771234567', 'dr.ram@sunrisedental.lk', 1),
(3, 5, 'Periodontics, Implantology', '+94771234568', 'dr.nayaka@sunrisedental.lk', 1),
(4, 6, 'Endodontics, Cosmetic Dentistry', '+94771234569', 'dr.abbas@sunrisedental.lk', 1);

-- --------------------------------------------------------

--
-- Table structure for table `patients`
--

CREATE TABLE `patients` (
  `patient_id` int(11) NOT NULL,
  `first_name` varchar(50) NOT NULL,
  `last_name` varchar(50) NOT NULL,
  `address` text DEFAULT NULL,
  `contact_number` varchar(15) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `date_of_birth` date DEFAULT NULL,
  `gender` enum('M','F','Other') DEFAULT NULL,
  `registration_date` timestamp NOT NULL DEFAULT current_timestamp(),
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patients`
--

INSERT INTO `patients` (`patient_id`, `first_name`, `last_name`, `address`, `contact_number`, `email`, `date_of_birth`, `gender`, `registration_date`, `is_active`) VALUES
(1, 'Priya', 'Devi', '123 Colombo Road, Colombo', '+94771112222', 'priya@gmail.com', NULL, NULL, '2026-08-21 03:52:45', 1),
(2, 'yoga', 'Thas', '456 Kandy Road, Colombo', '+94772223333', 'yoga@gmail.com', NULL, NULL, '2026-08-21 03:52:45', 1),
(3, 'mk', 'mu', 'vc', '1234567890', 'mm@c.com', '1996-01-10', 'M', '2026-08-21 09:58:17', 1);

-- --------------------------------------------------------

--
-- Table structure for table `treatments`
--

CREATE TABLE `treatments` (
  `treatment_id` int(11) NOT NULL,
  `treatment_name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `base_cost` decimal(10,2) NOT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `treatments`
--

INSERT INTO `treatments` (`treatment_id`, `treatment_name`, `description`, `base_cost`, `is_active`) VALUES
(1, 'General Checkup', 'Routine dental examination and cleaning', 0.00, 1),
(2, 'Root Canal', 'Endodontic treatment to save damaged tooth', 5000.00, 1),
(3, 'Tooth Extraction', 'Surgical removal of tooth', 2000.00, 1),
(4, 'Teeth Whitening', 'Professional teeth bleaching treatment', 8000.00, 1),
(5, 'Dental Crown', 'Porcelain or ceramic crown placement', 10000.00, 1),
(6, 'Braces', 'Orthodontic braces for teeth alignment', 25000.00, 1),
(7, 'Dental Implant', 'Surgical placement of dental implant', 35000.00, 1);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `role` enum('admin','receptionist','dentist') NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `last_login` datetime DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `username`, `password`, `full_name`, `role`, `created_at`, `last_login`, `is_active`) VALUES
(1, 'admin', 'admin123', 'System Administrator', 'admin', '2026-08-21 03:52:45', '2026-08-21 17:22:15', 1),
(2, 'rec', 'rec123', 'Roja Theleep', 'receptionist', '2026-08-21 03:52:45', '2026-08-21 17:03:06', 1),
(3, 'dr', 'dr123', 'Dr. Shuththiya', 'dentist', '2026-08-21 03:52:45', '2026-08-21 17:09:42', 1),
(4, 'dr_ram', 'dr123', 'Dr. Jo Ram', 'dentist', '2026-08-21 10:22:39', NULL, 1),
(5, 'dr_Nayaka', 'dr123', 'Dr. Sena Nayaka', 'dentist', '2026-08-21 10:22:39', NULL, 1),
(6, 'dr_Abbas', 'dr123', 'Dr. Aravith Abbas', 'dentist', '2026-08-21 10:22:39', NULL, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `appointments`
--
ALTER TABLE `appointments`
  ADD PRIMARY KEY (`appointment_id`),
  ADD UNIQUE KEY `appointment_number` (`appointment_number`),
  ADD KEY `patient_id` (`patient_id`),
  ADD KEY `dentist_id` (`dentist_id`),
  ADD KEY `treatment_id` (`treatment_id`),
  ADD KEY `created_by` (`created_by`);

--
-- Indexes for table `bills`
--
ALTER TABLE `bills`
  ADD PRIMARY KEY (`bill_id`),
  ADD UNIQUE KEY `bill_number` (`bill_number`),
  ADD KEY `appointment_id` (`appointment_id`),
  ADD KEY `generated_by` (`generated_by`);

--
-- Indexes for table `dentists`
--
ALTER TABLE `dentists`
  ADD PRIMARY KEY (`dentist_id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `patients`
--
ALTER TABLE `patients`
  ADD PRIMARY KEY (`patient_id`);

--
-- Indexes for table `treatments`
--
ALTER TABLE `treatments`
  ADD PRIMARY KEY (`treatment_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `appointments`
--
ALTER TABLE `appointments`
  MODIFY `appointment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- AUTO_INCREMENT for table `bills`
--
ALTER TABLE `bills`
  MODIFY `bill_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `dentists`
--
ALTER TABLE `dentists`
  MODIFY `dentist_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `patients`
--
ALTER TABLE `patients`
  MODIFY `patient_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `treatments`
--
ALTER TABLE `treatments`
  MODIFY `treatment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `appointments`
--
ALTER TABLE `appointments`
  ADD CONSTRAINT `appointments_ibfk_1` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`),
  ADD CONSTRAINT `appointments_ibfk_2` FOREIGN KEY (`dentist_id`) REFERENCES `dentists` (`dentist_id`),
  ADD CONSTRAINT `appointments_ibfk_3` FOREIGN KEY (`treatment_id`) REFERENCES `treatments` (`treatment_id`),
  ADD CONSTRAINT `appointments_ibfk_4` FOREIGN KEY (`created_by`) REFERENCES `users` (`user_id`);

--
-- Constraints for table `bills`
--
ALTER TABLE `bills`
  ADD CONSTRAINT `bills_ibfk_1` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`),
  ADD CONSTRAINT `bills_ibfk_2` FOREIGN KEY (`generated_by`) REFERENCES `users` (`user_id`);

--
-- Constraints for table `dentists`
--
ALTER TABLE `dentists`
  ADD CONSTRAINT `dentists_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
