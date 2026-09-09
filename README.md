# Hospital Appointments Management System

A console-based Java application for managing hospital operations — doctors, patients, doctor-patient assignments, and appointments — built using core Object-Oriented Programming principles.

## Overview

This system supports three types of users, each with a dedicated menu and permission set:

- **Admin** — manages the whole system
- **Doctor** — manages their own patients and appointments
- **Patient** — books and manages their own appointments

## Features

### Admin
- Add a new doctor
- Register a new patient
- Assign a patient to a doctor
- Create an appointment
- View all doctors, patients, and appointments
- Search for a doctor or patient by ID
- Generate system reports (totals by role, appointment counts by status, top-performing doctor)
- Save data to file

### Doctor
- View personal profile
- View assigned patients
- View appointments
- Update an appointment's status (Confirmed / Completed / Cancelled)

### Patient
- View personal profile
- View assigned doctor
- View appointments
- Book an appointment with their assigned doctor
- Cancel an appointment

## OOP Concepts Demonstrated

- **Inheritance** — `Doctor` and `Patient` both extend an abstract `User` base class
- **Encapsulation** — private fields with controlled access through getters/setters
- **Class relationships** — `HospitalSystem` composes and coordinates `Doctor`, `Patient`, and `Appointment` objects
- **Exception handling** — custom validation logic (e.g. rejecting a doctor double-booking) plus input handling around the console menus


## Tech Stack

- Java (console I/O via `Scanner`)
- Plain text files for data storage — no external database

Then choose to log in as Admin, Doctor, or Patient from the main menu. The default Admin credentials are `admin` / `1234`.


 built for an Object-Oriented Programming course at the Faculty of Computers and Data Science, Alexandria University.
