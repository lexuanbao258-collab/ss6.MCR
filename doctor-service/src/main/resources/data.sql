INSERT INTO doctors (name, specialization, experience_years, email, status)
VALUES
    ('Nguyễn Văn Minh', 'Nội khoa', 8, 'minh.nguyen@hospital.com', true),
    ('Trần Thu Hà', 'Nhi khoa', 6, 'ha.tran@hospital.com', true),
    ('Lê Quốc Anh', 'Ngoại khoa', 10, 'anh.le@hospital.com', false)
ON CONFLICT (email) DO NOTHING;
