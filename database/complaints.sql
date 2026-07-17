CREATE TABLE complaints
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    complaint_number VARCHAR(30) UNIQUE NOT NULL,

    title VARCHAR(200) NOT NULL,

    description TEXT NOT NULL,

    status VARCHAR(30) NOT NULL DEFAULT 'Pending',

    priority VARCHAR(30) NOT NULL DEFAULT 'Medium',

    user_id BIGINT NOT NULL,

    category_id BIGINT NOT NULL,

    department_id BIGINT NOT NULL,

    assigned_staff_id BIGINT,

    location VARCHAR(255),

    resolution TEXT,

    resolved_at DATETIME,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_complaint_user
        FOREIGN KEY(user_id)
        REFERENCES users(id),

    CONSTRAINT fk_complaint_category
        FOREIGN KEY(category_id)
        REFERENCES categories(id),

    CONSTRAINT fk_complaint_department
        FOREIGN KEY(department_id)
        REFERENCES departments(id),

    CONSTRAINT fk_complaint_staff
        FOREIGN KEY(assigned_staff_id)
        REFERENCES users(id)
);