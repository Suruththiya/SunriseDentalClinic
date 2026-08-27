-- Create Database
CREATE DATABASE IF NOT EXISTS dental_clinic;
USE dental_clinic;

-- Users Table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('admin', 'receptionist', 'dentist') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login DATETIME,
    is_active BOOLEAN DEFAULT TRUE
);

-- Dentists Table
CREATE TABLE dentists (
    dentist_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    specialization VARCHAR(100),
    phone VARCHAR(15),
    email VARCHAR(100),
    is_available BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Patients Table
CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    address TEXT,
    contact_number VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    date_of_birth DATE,
    gender ENUM('M', 'F', 'Other'),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

-- Treatments Table
CREATE TABLE treatments (
    treatment_id INT PRIMARY KEY AUTO_INCREMENT,
    treatment_name VARCHAR(100) NOT NULL,
    description TEXT,
    base_cost DECIMAL(10, 2) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE
);

-- Appointments Table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    appointment_number VARCHAR(20) UNIQUE NOT NULL,
    patient_id INT NOT NULL,
    dentist_id INT NOT NULL,
    treatment_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status ENUM('scheduled', 'completed', 'cancelled', 'no-show') DEFAULT 'scheduled',
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (dentist_id) REFERENCES dentists(dentist_id),
    FOREIGN KEY (treatment_id) REFERENCES treatments(treatment_id),
    FOREIGN KEY (created_by) REFERENCES users(user_id)
);

-- Bills Table
CREATE TABLE bills (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_number VARCHAR(20) UNIQUE NOT NULL,
    appointment_id INT NOT NULL,
    consultation_fee DECIMAL(10, 2) DEFAULT 500.00,
    treatment_cost DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    tax DECIMAL(10, 2) DEFAULT 0.08,
    total_amount DECIMAL(10, 2) NOT NULL,
    payment_status ENUM('pending', 'paid', 'partially_paid') DEFAULT 'pending',
    payment_method VARCHAR(50),
    payment_date DATETIME,
    generated_by INT,
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id),
    FOREIGN KEY (generated_by) REFERENCES users(user_id)
);

-- Insert Default Data
INSERT INTO users (username, password, full_name, role) VALUES
('admin', 'admin123', 'System Administrator', 'admin'),
('receptionist', 'reception123', 'Roja Theleep', 'receptionist'),
('dr_shuththiya', 'dentist123', 'Dr. Shuththiya', 'dentist');

INSERT INTO dentists (user_id, specialization, phone, email) VALUES
(3, 'General Dentistry, Orthodontics', '+94759964970', 'dr.shuththiya@sunrisedental.lk');

INSERT INTO treatments (treatment_name, description, base_cost) VALUES
('General Checkup', 'Routine dental examination and cleaning', 0.00),
('Root Canal', 'Endodontic treatment to save damaged tooth', 5000.00),
('Tooth Extraction', 'Surgical removal of tooth', 2000.00),
('Teeth Whitening', 'Professional teeth bleaching treatment', 8000.00),
('Dental Crown', 'Porcelain or ceramic crown placement', 10000.00),
('Braces', 'Orthodontic braces for teeth alignment', 25000.00),
('Dental Implant', 'Surgical placement of dental implant', 35000.00);

-- Insert Sample Patients
INSERT INTO patients (first_name, last_name, address, contact_number, email) VALUES
('Priya', 'Devi', '123 Colombo Road, Colombo', '+94771112222', 'priya@gmail.com'),
('yoga', 'Thas', '456 Kandy Road, Colombo', '+94772223333', 'yoga@gmail.com');