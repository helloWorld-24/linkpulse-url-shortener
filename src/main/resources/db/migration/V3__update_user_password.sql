
UPDATE users
SET password = '$2a$10$xC2y1uCw3hX6IhwKqXWOpucuRhJYE1gsL/deYGjR0iHBJW8EAZm.C'
WHERE email = 'admin@gmail.com';

UPDATE users
SET password = '$2a$10$vcI7Drspv3ODYB7UuXNibu5ZoDIDuEtZAhyGKqDkrUQi6Irinh6zO'
WHERE email = 'siva@gmail.com';

-- Verify updated rows before committing:
-- SELECT id, email, LEFT(password, 10) AS hash_prefix, CHAR_LENGTH(password) AS len FROM users WHERE email IN ('admin@gmail.com', 'siva@gmail.com');
-- COMMIT;