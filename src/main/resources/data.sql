INSERT INTO USERS (username, password, fullName) VALUES
('admin', '$2a$10$/yocc/e7K8CLmSEMphJup.r9CMgy4VfVocYjjX5r7Sn4hNB/gxhFG', 'An Khoa');
-- password = "secret"

INSERT INTO USER_ROLE (user_id, role) VALUES
(1, 'USER'),
(1, 'ADMIN');
