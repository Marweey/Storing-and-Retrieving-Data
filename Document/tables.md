```mysql
-- MySQL dump 10.13  Distrib 8.0.28, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: cityu5003
-- ------------------------------------------------------
-- Server version	8.0.28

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

-- Table structure for table `accounts`
DROP TABLE IF EXISTS `accounts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `accounts` (
  `account` varchar(100) NOT NULL COMMENT 'Account',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Password',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Name',
  `power` varchar(100) NOT NULL COMMENT 'Permission (Organizer, Faculty Advisor, Administrator, Student Affairs Office)',
  PRIMARY KEY (`account`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `organizer`
--
DROP TABLE IF EXISTS `organizer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `organizer` (
  `organizer_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Organizer ID',
  `organizer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Organizer Name',
  `unit` varchar(100) NOT NULL COMMENT 'Unit',
  `mobile_phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Mobile Phone',
  `office_phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Office Phone',
  `office_phone_2` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Office Phone 2',
  `emergency_contact_name` varchar(100) NOT NULL COMMENT 'Emergency Contact Name',
  `emergency_contact_phone` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Emergency Contact Phone',
  `email_1` varchar(100) NOT NULL COMMENT 'Email Address 1',
  `email_2` varchar(100) DEFAULT NULL COMMENT 'Email Address 2',
  `affiliated_unit` varchar(100) DEFAULT NULL COMMENT 'Affiliated Unit',
  `position` varchar(100) DEFAULT NULL COMMENT 'Job Position',
  `excellent_proposals` int DEFAULT NULL COMMENT 'Excellent Proposals Count',
  `good_proposals` int DEFAULT NULL COMMENT 'Good Proposals Count',
  `fair_proposals` int DEFAULT NULL COMMENT 'Fair Proposals Count',
  `failed_proposals` int DEFAULT NULL COMMENT 'Failed Proposals Count',
  `assignment_status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Assignment Status',
  PRIMARY KEY (`organizer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `teachers`
--
DROP TABLE IF EXISTS `teachers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `teachers` (
  `faculty_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Faculty Advisor ID',
  `faculty_name` varchar(100) NOT NULL COMMENT 'Faculty Advisor Name',
  `mobile_phone` varchar(100) NOT NULL COMMENT 'Mobile Phone',
  `office_phone` varchar(100) DEFAULT NULL COMMENT 'Office Phone',
  `email` varchar(100) NOT NULL COMMENT 'Email',
  `supervision_category` varchar(100) DEFAULT NULL COMMENT 'Supervision Category',
  `function` varchar(100) DEFAULT NULL COMMENT 'Function',
  `category` varchar(100) DEFAULT NULL COMMENT 'Category',
  PRIMARY KEY (`faculty_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `review_rules`
--
DROP TABLE IF EXISTS `review_rules`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `review_rules` (
  `rule_id` int NOT NULL AUTO_INCREMENT,
  `review_item` varchar(255) DEFAULT NULL,
  `review_element` varchar(255) DEFAULT NULL,
  `max_score` int DEFAULT NULL,
  PRIMARY KEY (`rule_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

-- 
--
-- Table structure for table `login_logs`
--
DROP TABLE IF EXISTS `login_logs`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login_logs` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Serial Number',
  `user_account` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'User Account',
  `login_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Login Time',
  `ip_address` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Login IP Address',
  PRIMARY KEY (`id`),
  KEY `login_logs_FK` (`user_account`),
  CONSTRAINT `login_logs_FK` FOREIGN KEY (`user_account`) REFERENCES `accounts` (`account`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `distribution`
--
DROP TABLE IF EXISTS `distribution`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `distribution` (
  `faculty_id` varchar(100) NOT NULL COMMENT 'Faculty Advisor ID',
  `organizer_id` varchar(100) NOT NULL COMMENT 'Organizer ID',
  KEY `distribution_FK` (`faculty_id`),
  KEY `distribution_FK_1` (`organizer_id`),
  CONSTRAINT `distribution_FK` FOREIGN KEY (`faculty_id`) REFERENCES `teachers` (`faculty_id`),
  CONSTRAINT `distribution_FK_1` FOREIGN KEY (`organizer_id`) REFERENCES `organizer` (`organizer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `session`
--
DROP TABLE IF EXISTS `session`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `session` (
  `session_id` int NOT NULL AUTO_INCREMENT COMMENT 'Session ID',
  `faculty_id` varchar(100) NOT NULL COMMENT 'Faculty Advisor ID',
  `organizer_id` varchar(100) NOT NULL COMMENT 'Organizer ID',
  `session_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Session Time',
  PRIMARY KEY (`session_id`),
  KEY `session_FK` (`faculty_id`),
  KEY `session_FK_1` (`organizer_id`),
  CONSTRAINT `session_FK` FOREIGN KEY (`faculty_id`) REFERENCES `teachers` (`faculty_id`),
  CONSTRAINT `session_FK_1` FOREIGN KEY (`organizer_id`) REFERENCES `organizer` (`organizer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `activity_proposals`
--
DROP TABLE IF EXISTS `activity_proposals`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `activity_proposals` (
  `proposal_id` int NOT NULL AUTO_INCREMENT COMMENT 'Activity Proposal ID',
  `organizer_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Organizer ID',
  `organizer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Organizer Name',
  `faculty_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Faculty Advisor ID',
  `faculty_name` varchar(100) NOT NULL COMMENT 'Faculty Advisor Name',
  `title` varchar(100) NOT NULL COMMENT 'Activity Proposal Title',
  `comment` varchar(200) DEFAULT NULL COMMENT 'Evaluation',
  `opinion` varchar(100) DEFAULT NULL COMMENT 'Faculty Advisor Opinion',
  `opinion_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Faculty Advisor Preliminary Attachment URL',
  `status` varchar(100) NOT NULL COMMENT 'Proposal Status',
  `proposal_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Proposal Storage URL',
  `review_times` int DEFAULT NULL COMMENT 'Review Count',
  `activity_details_url` varchar(100) DEFAULT NULL COMMENT 'Activity Details URL',
  PRIMARY KEY (`proposal_id`),
  KEY `activity_proposals_FK_1` (`faculty_name`),
  KEY `activity_proposals_FK` (`organizer_id`),
  KEY `activity_proposals_FK_2` (`faculty_id`),
  CONSTRAINT `activity_proposals_FK` FOREIGN KEY (`organizer_id`) REFERENCES `organizer` (`organizer_id`),
  CONSTRAINT `activity_proposals_FK_2` FOREIGN KEY (`faculty_id`) REFERENCES `teachers` (`faculty_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `reviews`
--
DROP TABLE IF EXISTS `reviews`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reviews` (
  `review_id` int NOT NULL AUTO_INCREMENT COMMENT 'Review ID',
  `proposal_id` int DEFAULT NULL COMMENT 'Proposal ID',
  `reviewer_1_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Reviewer 1 ID',
  `reviewer_1_organizer_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Reviewer 1 Comment on Organizer',
  `reviewer_1_proposal_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Reviewer 1 Comment on Proposal',
  `reviewer_1_score` int DEFAULT NULL COMMENT 'Reviewer 1 Score',
  `reviewer_2_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Reviewer 2 ID',
  `reviewer_2_organizer_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Reviewer 2 Comment on Organizer',
  `reviewer_2_proposal_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Reviewer 2 Comment on Proposal',
  `reviewer_2_score` int DEFAULT NULL COMMENT 'Reviewer 2 Score',
  `review_date` date DEFAULT NULL COMMENT 'Review Date',
  PRIMARY KEY (`review_id`),
  KEY `reviews_FK` (`proposal_id`),
  KEY `reviews_FK_1` (`reviewer_1_id`),
  KEY `reviews_FK_2` (`reviewer_2_id`),
  CONSTRAINT `reviews_FK` FOREIGN KEY (`proposal_id`) REFERENCES `activity_proposals` (`proposal_id`),
  CONSTRAINT `reviews_FK_1` FOREIGN KEY (`reviewer_1_id`) REFERENCES `teachers` (`faculty_id`),
  CONSTRAINT `reviews_FK_2` FOREIGN KEY (`reviewer_2_id`) REFERENCES `teachers` (`faculty_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `session_message`
--
DROP TABLE IF EXISTS `session_message`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `session_message` (
  `message_id` int NOT NULL AUTO_INCREMENT,
  `session_id` int DEFAULT NULL,
  `title` varchar(200) DEFAULT NULL,
  `remarks` varchar(5000) DEFAULT NULL,
  `message_url` varchar(200) DEFAULT NULL,
  `message_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`message_id`),
  KEY `session_message_session_session_id_fk` (`session_id`),
  CONSTRAINT `session_message_session_session_id_fk` FOREIGN KEY (`session_id`) REFERENCES `session` (`session_id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-11 21:32:48
```

