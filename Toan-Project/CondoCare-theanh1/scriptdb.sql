DROP DATABASE IF EXISTS SWP391;
CREATE DATABASE SWP391 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE SWP391;

SET FOREIGN_KEY_CHECKS = 0;

-- 1. Bảng Role
CREATE TABLE IF NOT EXISTS `Role` (
                                      `ID` char(10) NOT NULL,
    `name` varchar(100) NOT NULL,
    `description` varchar(255) DEFAULT NULL,
    PRIMARY KEY (`ID`)
    ) ENGINE=InnoDB;

-- 2. Bảng Staff
CREATE TABLE IF NOT EXISTS `Staff` (
                                       `ID` char(10) NOT NULL,
    `username` varchar(255) NOT NULL UNIQUE,
    `password` varchar(255) NOT NULL,
    `full_name` varchar(255) NOT NULL,
    `email` varchar(255) DEFAULT NULL,
    `phone` varchar(20) NOT NULL,
    `position` varchar(255) NOT NULL,
    `department` varchar(255) NOT NULL,
    `dob` date DEFAULT NULL,
    `gender` ENUM('M', 'F') NOT NULL,
    `status` ENUM('ACTIVE', 'RESIGNED', 'ON_LEAVE') NOT NULL DEFAULT 'ACTIVE',
    `role_id` char(10) NOT NULL,
    `hired_at` timestamp NULL DEFAULT NULL,
    `last_login` timestamp NULL DEFAULT NULL,
    `create_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Staff_Role` FOREIGN KEY (`role_id`) REFERENCES `Role` (`ID`)
    ) ENGINE=InnoDB;

-- 3. Bảng Building
CREATE TABLE IF NOT EXISTS `Building` (
                                          `ID` char(10) NOT NULL,
    `name` varchar(255) NOT NULL,
    `address` varchar(255) NOT NULL,
    `total_floors` int(10) NOT NULL,
    `total_apartments` int(10) NOT NULL,
    `manager_id` char(10) NOT NULL,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Building_Manager` FOREIGN KEY (`manager_id`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 4. Bảng Apartment (ID là varchar(20) để lưu Smart ID, thêm giá bán/thuê)
CREATE TABLE IF NOT EXISTS `Apartment` (
                                           `ID` varchar(20) NOT NULL,
    `number` char(4) NOT NULL,
    `floor` int(10) NOT NULL,
    `area` float NOT NULL,
    `sale_price` float DEFAULT NULL,
    `rent_price` float DEFAULT NULL,
    `building_id` char(10) NOT NULL,
    `status` ENUM('EMPTY', 'OCCUPIED', 'MAINTENANCE') DEFAULT 'EMPTY',
    `rental_status` ENUM('AVAILABLE', 'RENTED', 'OWNER') DEFAULT 'AVAILABLE',
    `images` varchar(255) DEFAULT NULL,
    `description` varchar(255) DEFAULT NULL,
    `total_resident` int(10) DEFAULT 0,
    `total_vehicle` int(10) DEFAULT 0,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Apartment_Building` FOREIGN KEY (`building_id`) REFERENCES `Building` (`ID`)
    ) ENGINE=InnoDB;

-- 5. Bảng Residents (apartment_id nâng lên varchar(20))
CREATE TABLE IF NOT EXISTS `Residents` (
                                           `ID` char(10) NOT NULL,
    `username` varchar(255) NOT NULL UNIQUE,
    `password` varchar(255) NOT NULL,
    `full_name` varchar(255) NOT NULL,
    `type` ENUM('OWNER', 'TENANT', 'GUEST') NOT NULL,
    `dob` date DEFAULT NULL,
    `gender` ENUM('M', 'F') NOT NULL,
    `id_number` char(12) NOT NULL,
    `phone` varchar(20) NOT NULL,
    `email` varchar(255) DEFAULT NULL,
    `status` ENUM('ACTIVE', 'INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    `apartment_id` varchar(20) NOT NULL,
    `temp_residence` varchar(255) DEFAULT NULL,
    `temp_absence` varchar(255) DEFAULT NULL,
    `last_login` timestamp NULL DEFAULT NULL,
    `create_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Residents_Apartment` FOREIGN KEY (`apartment_id`) REFERENCES `Apartment` (`ID`)
    ) ENGINE=InnoDB;

-- 6. Bảng Contract (apartment_id nâng lên varchar(20))
CREATE TABLE IF NOT EXISTS `Contract` (
                                          `ID` char(10) NOT NULL,
    `apartment_id` varchar(20) NOT NULL,
    `resident_id` char(10) NOT NULL,
    `staff_id` char(10) NOT NULL,
    `type` ENUM('SALE', 'RENT') NOT NULL,
    `total_value` float NOT NULL,
    `start_date` date NOT NULL,
    `end_date` date DEFAULT NULL,
    `status` ENUM('ACTIVE', 'EXPIRED', 'TERMINATED') NOT NULL DEFAULT 'ACTIVE',
    `document_url` varchar(255) DEFAULT NULL,
    `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Contract_Apartment` FOREIGN KEY (`apartment_id`) REFERENCES `Apartment` (`ID`),
    CONSTRAINT `FK_Contract_Resident` FOREIGN KEY (`resident_id`) REFERENCES `Residents` (`ID`),
    CONSTRAINT `FK_Contract_Staff` FOREIGN KEY (`staff_id`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 7. Bảng access_cards
CREATE TABLE IF NOT EXISTS `access_cards` (
                                              `ID` char(10) NOT NULL,
    `card_number` char(8) NOT NULL,
    `issued_by` char(10) DEFAULT NULL,
    `issued_at` timestamp NULL DEFAULT NULL,
    `expired_at` timestamp NULL DEFAULT NULL,
    `status` ENUM('ACTIVE', 'BLOCKED', 'LOST') NOT NULL DEFAULT 'ACTIVE',
    `resident_id` char(10) NOT NULL,
    PRIMARY KEY (`ID`),
    UNIQUE KEY `unique_card_number` (`card_number`),
    CONSTRAINT `FK_AccessCards_Resident` FOREIGN KEY (`resident_id`) REFERENCES `Residents` (`ID`),
    CONSTRAINT `FK_AccessCards_Staff` FOREIGN KEY (`issued_by`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 8. Bảng Vehicle
CREATE TABLE IF NOT EXISTS `Vehicle` (
                                         `ID` char(10) NOT NULL,
    `type` varchar(100) NOT NULL,
    `license_plate` varchar(100) DEFAULT NULL,
    `registered_at` timestamp NULL DEFAULT NULL,
    `revoked_at` timestamp NULL DEFAULT NULL,
    `status` ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE',
    `resident_id` char(10) NOT NULL,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Vehicle_Resident` FOREIGN KEY (`resident_id`) REFERENCES `Residents` (`ID`)
    ) ENGINE=InnoDB;

-- 9. Bảng Unit_Price
CREATE TABLE IF NOT EXISTS `Unit_Price` (
                                            `ID` char(10) NOT NULL,
    `name` varchar(255) NOT NULL,
    `type` ENUM('ELECTRIC', 'WATER', 'SERVICE', 'PARKING', 'PENALTY') NOT NULL,
    `amount` float NOT NULL,
    `update_by` char(10) NOT NULL,
    `update_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_UnitPrice_Staff` FOREIGN KEY (`update_by`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 10. Bảng Fees (apartment_id nâng lên varchar(20))
CREATE TABLE IF NOT EXISTS `Fees` (
                                      `ID` char(10) NOT NULL,
    `apartment_id` varchar(20) NOT NULL,
    `name` varchar(255) NOT NULL,
    `description` varchar(255) DEFAULT NULL,
    `type` ENUM('SERVICE', 'PARKING', 'MANAGEMENT', 'OTHER') NOT NULL,
    `amount` float NOT NULL,
    `effective_from` date NOT NULL,
    `effective_to` date NOT NULL,
    `create_by` char(10) NOT NULL,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Fees_Apartment` FOREIGN KEY (`apartment_id`) REFERENCES `Apartment` (`ID`),
    CONSTRAINT `FK_Fees_Staff` FOREIGN KEY (`create_by`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 11. Bảng Invoice (apartment_id nâng lên varchar(20))
CREATE TABLE IF NOT EXISTS `Invoice` (
                                         `ID` char(10) NOT NULL,
    `apartment_id` varchar(20) NOT NULL,
    `fee_id` char(10) NOT NULL,
    `period_from` date NOT NULL,
    `period_to` date NOT NULL,
    `amount` float NOT NULL,
    `issued_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `due_date` date NOT NULL,
    `status` ENUM('UNPAID', 'PAID', 'OVERDUE') NOT NULL DEFAULT 'UNPAID',
    `paid_at` timestamp NULL DEFAULT NULL,
    `create_by` char(10) NOT NULL,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Invoice_Apartment` FOREIGN KEY (`apartment_id`) REFERENCES `Apartment` (`ID`),
    CONSTRAINT `FK_Invoice_Fee` FOREIGN KEY (`fee_id`) REFERENCES `Fees` (`ID`),
    CONSTRAINT `FK_Invoice_Staff` FOREIGN KEY (`create_by`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

-- 12. Bảng meter_reading (apartment_id nâng lên varchar(20))
CREATE TABLE IF NOT EXISTS `meter_reading` (
                                               `ID` char(10) NOT NULL,
    `apartment_id` varchar(20) NOT NULL,
    `meter_type` ENUM('ELECTRIC', 'WATER') NOT NULL,
    `month` int(10) NOT NULL,
    `year` int(10) NOT NULL,
    `previous_index` decimal(19,0) NOT NULL,
    `current_index` decimal(19,0) NOT NULL,
    `total_amount` float NOT NULL,
    `recorded_by` char(10) NOT NULL,
    `recorded_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`ID`),
    CONSTRAINT `FK_Meter_Apartment` FOREIGN KEY (`apartment_id`) REFERENCES `Apartment` (`ID`),
    CONSTRAINT `FK_Meter_Staff` FOREIGN KEY (`recorded_by`) REFERENCES `Staff` (`ID`)
    ) ENGINE=InnoDB;

ALTER TABLE `Building` ADD COLUMN `status` ENUM('ACTIVE', 'INACTIVE') NOT NULL DEFAULT 'ACTIVE';
ALTER TABLE `Contract`
    MODIFY COLUMN `status` ENUM('DRAFT', 'PENDING', 'ACTIVE', 'REJECT', 'EXPIRED', 'TERMINATED', 'REJECT') NOT NULL DEFAULT 'DRAFT';
SET FOREIGN_KEY_CHECKS = 1;