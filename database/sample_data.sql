INSERT INTO roles(role_name,description)
VALUES
('ADMIN','System Administrator'),
('STAFF','Complaint Staff'),
('USER','Application User');

INSERT INTO departments(department_name,description)
VALUES
('Electricity','Electricity Department'),
('Water Supply','Water Department'),
('Hostel','Hostel Department'),
('Transport','Transport Department'),
('Library','Library Department'),
('Laboratory','Laboratory Department'),
('Maintenance','Maintenance Department');

INSERT INTO categories(category_name,description)
VALUES
('Electricity','Electrical Issues'),
('Water Supply','Water Issues'),
('Internet','Internet Issues'),
('Hostel','Hostel Issues'),
('Transport','Transport Issues'),
('Library','Library Issues'),
('Laboratory','Lab Issues'),
('Classroom','Classroom Issues'),
('Cleaning','Cleaning Issues'),
('Maintenance','Maintenance Issues'),
('Other','Other Complaints');

INSERT INTO users
(
    first_name,
    last_name,
    email,
    phone,
    password,
    gender,
    enabled,
    role_id,
    department_id
)
VALUES
(
    'System',
    'Administrator',
    'admin@cms.com',
    '9876543210',
    '$2a$10$7QJ4Q5eVvF6H4c7jvS7v3u6iW7t4Y4P8xJk4n9lL7R5Q2tG6hYw6G',
    'Male',
    TRUE,
    1,
    NULL

);

INSERT INTO complaints
(
    complaint_number,
    title,
    description,
    status,
    priority,
    user_id,
    category_id,
    department_id,
    location
)
VALUES
(
    'CMP-2026-0001',
    'Fan Not Working',
    'The classroom ceiling fan is not working properly.',
    'Pending',
    'High',
    1,
    10,
    7,
    'Block A - Room 201'
);