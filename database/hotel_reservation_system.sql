-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 24, 2026 at 02:46 PM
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
-- Database: `hotel_reservation_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `bills`
--

CREATE TABLE `bills` (
  `bill_id` int(11) NOT NULL,
  `reservation_id` int(11) DEFAULT NULL,
  `room_charges` decimal(10,2) DEFAULT NULL,
  `tax_amount` decimal(10,2) DEFAULT NULL,
  `total_amount` decimal(10,2) DEFAULT NULL,
  `payment_status` varchar(30) DEFAULT 'PENDING',
  `generated_date` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bills`
--

INSERT INTO `bills` (`bill_id`, `reservation_id`, `room_charges`, `tax_amount`, `total_amount`, `payment_status`, `generated_date`) VALUES
(1, 1, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-20 15:02:48'),
(2, 2, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-20 18:13:49'),
(3, 2, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-21 07:16:55'),
(4, 3, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-21 07:17:04'),
(5, 4, 75600.00, 7560.00, 83160.00, 'PENDING', '2026-01-21 09:37:22'),
(6, 2, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-21 09:37:29'),
(7, 1, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-21 09:37:32'),
(8, 3, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-21 09:37:35'),
(9, 4, 75600.00, 7560.00, 83160.00, 'PENDING', '2026-01-21 09:37:37'),
(10, 5, 24000.00, 2400.00, 26400.00, 'PENDING', '2026-01-21 14:46:41'),
(11, 8, 50400.00, 5040.00, 55440.00, 'PENDING', '2026-01-23 18:33:57'),
(12, 9, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-24 04:33:50'),
(13, 3, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-24 04:57:11'),
(14, 12, 16000.00, 1600.00, 17600.00, 'PENDING', '2026-01-24 06:28:41'),
(15, 1, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-24 13:02:31'),
(16, 1, 10000.00, 1000.00, 11000.00, 'PENDING', '2026-01-24 13:16:12');

-- --------------------------------------------------------

--
-- Table structure for table `reservations`
--

CREATE TABLE `reservations` (
  `reservation_id` int(11) NOT NULL,
  `reservation_code` varchar(50) DEFAULT NULL,
  `guest_name` varchar(100) DEFAULT NULL,
  `guest_address` varchar(200) DEFAULT NULL,
  `contact_number` varchar(20) DEFAULT NULL,
  `room_id` int(11) DEFAULT NULL,
  `check_in_date` date DEFAULT NULL,
  `check_out_date` date DEFAULT NULL,
  `total_nights` int(11) DEFAULT NULL,
  `reservation_status` varchar(30) DEFAULT 'CONFIRMED',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `reservations`
--

INSERT INTO `reservations` (`reservation_id`, `reservation_code`, `guest_name`, `guest_address`, `contact_number`, `room_id`, `check_in_date`, `check_out_date`, `total_nights`, `reservation_status`, `created_at`) VALUES
(1, '01c090bb-bbc7-4f45-83ba-25f1b59cf8aa', 'Test Guest', 'Colombo', '0771234567', 1, '2026-01-20', '2026-01-22', 2, 'CONFIRMED', '2026-01-20 15:02:48'),
(2, '123c4902-c79a-4e96-98dd-ef4f7359d419', 'Ratheesh', 'Galle', '0771234567', 1, '2026-01-20', '2026-01-22', 2, 'CONFIRMED', '2026-01-20 18:10:07'),
(3, '925a47c1-b233-4953-ba8b-51f7f95900de', 'Mike', 'Kandy', '0775656156', 2, '2026-01-22', '2026-01-24', 2, 'CONFIRMED', '2026-01-21 07:09:43'),
(4, 'd5c71a07-d4da-4fb5-8cd2-f7ad5b5625c3', 'lucas', 'kandy', '0815635322', 5, '2026-01-22', '2026-01-28', 6, 'CONFIRMED', '2026-01-21 09:36:58'),
(5, 'dbbeb617-92bf-4083-9932-0fcdbf7f6d89', 'vecna', 'galle', '08223782345', 3, '2026-01-22', '2026-01-25', 3, 'CONFIRMED', '2026-01-21 14:46:10'),
(6, '51bc5556-b2a7-459b-aeb8-82154477162b', 'Ratheesh Rajendran', 'Galle', '0771234567', 1, '2026-02-01', '2026-02-04', 3, 'CONFIRMED', '2026-01-23 15:13:23'),
(7, '27692abd-f2cb-4e5e-bc63-408867639ba6', 'Vecna', 'Galle', '0771234567', 1, '2026-02-10', '2026-02-12', 2, 'CONFIRMED', '2026-01-23 18:13:37'),
(8, '98734335-33f9-4bdc-9de4-8890cc398a35', 'Tony Stark', 'Kandy', '0771234567', 5, '2026-02-01', '2026-02-05', 4, 'CONFIRMED', '2026-01-23 18:32:37'),
(9, '158fc956-27c9-4469-82e3-11620fa049bf', 'Vecna', 'Galle', '0771234567', 1, '2026-02-10', '2026-02-12', 2, 'CONFIRMED', '2026-01-24 04:31:01'),
(10, '171c05dd-63c0-4164-be29-750643fd7fd2', 'Vecna', 'Galle', '0771234567', 1, '2026-02-10', '2026-02-12', 2, 'CONFIRMED', '2026-01-24 06:06:12'),
(11, 'a35f0bab-ef51-46ed-87ba-f668eca8d061', 'Kamal', 'Kandy', '0771234567', 3, '2026-01-10', '2026-01-12', 2, 'CONFIRMED', '2026-01-24 06:14:36'),
(12, '29ab9585-4ce7-4cab-98f1-bdf6e05088ca', 'Kamal', 'Kandy', '0771234567', 3, '2026-01-10', '2026-01-12', 2, 'CONFIRMED', '2026-01-24 06:14:56'),
(13, 'ad88d987-281f-4729-813c-d960f0d9f87d', 'Test Guest', 'Colombo', '0771234567', 1, '2026-01-24', '2026-01-26', 2, 'CONFIRMED', '2026-01-24 13:02:30');

-- --------------------------------------------------------

--
-- Table structure for table `roles`
--

CREATE TABLE `roles` (
  `role_id` int(11) NOT NULL,
  `role_name` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `roles`
--

INSERT INTO `roles` (`role_id`, `role_name`) VALUES
(1, 'ADMIN'),
(2, 'RECEPTIONIST');

-- --------------------------------------------------------

--
-- Table structure for table `rooms`
--

CREATE TABLE `rooms` (
  `room_id` int(11) NOT NULL,
  `room_number` varchar(20) DEFAULT NULL,
  `room_type` varchar(50) DEFAULT NULL,
  `price_per_night` decimal(10,2) DEFAULT NULL,
  `availability_status` varchar(20) DEFAULT 'AVAILABLE'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `rooms`
--

INSERT INTO `rooms` (`room_id`, `room_number`, `room_type`, `price_per_night`, `availability_status`) VALUES
(1, 'R101', 'STANDARD', 5000.00, 'AVAILABLE'),
(2, 'R102', 'STANDARD', 5000.00, 'AVAILABLE'),
(3, 'R201', 'DELUXE', 8000.00, 'AVAILABLE'),
(4, 'R202', 'DELUXE', 8000.00, 'AVAILABLE'),
(5, 'R301', 'SUITE', 12000.00, 'AVAILABLE');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `full_name` varchar(100) DEFAULT NULL,
  `role_id` int(11) DEFAULT NULL,
  `status` varchar(20) DEFAULT 'ACTIVE',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `username`, `password`, `full_name`, `role_id`, `status`, `created_at`) VALUES
(1, 'system_admin', 'admin@123', 'System Administrator', 1, 'ACTIVE', '2026-01-17 06:44:22'),
(2, 'frontdesk', 'desk@123', 'Front Desk Officer', 2, 'ACTIVE', '2026-01-17 06:44:22');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bills`
--
ALTER TABLE `bills`
  ADD PRIMARY KEY (`bill_id`),
  ADD KEY `reservation_id` (`reservation_id`);

--
-- Indexes for table `reservations`
--
ALTER TABLE `reservations`
  ADD PRIMARY KEY (`reservation_id`),
  ADD UNIQUE KEY `reservation_code` (`reservation_code`),
  ADD KEY `room_id` (`room_id`);

--
-- Indexes for table `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`role_id`),
  ADD UNIQUE KEY `role_name` (`role_name`);

--
-- Indexes for table `rooms`
--
ALTER TABLE `rooms`
  ADD PRIMARY KEY (`room_id`),
  ADD UNIQUE KEY `room_number` (`room_number`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD KEY `role_id` (`role_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bills`
--
ALTER TABLE `bills`
  MODIFY `bill_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT for table `reservations`
--
ALTER TABLE `reservations`
  MODIFY `reservation_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT for table `roles`
--
ALTER TABLE `roles`
  MODIFY `role_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `rooms`
--
ALTER TABLE `rooms`
  MODIFY `room_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bills`
--
ALTER TABLE `bills`
  ADD CONSTRAINT `bills_ibfk_1` FOREIGN KEY (`reservation_id`) REFERENCES `reservations` (`reservation_id`);

--
-- Constraints for table `reservations`
--
ALTER TABLE `reservations`
  ADD CONSTRAINT `reservations_ibfk_1` FOREIGN KEY (`room_id`) REFERENCES `rooms` (`room_id`);

--
-- Constraints for table `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `users_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `roles` (`role_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
