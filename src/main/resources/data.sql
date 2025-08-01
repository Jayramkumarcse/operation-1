-- Sample data for LearningEra platform
-- Insert sample users (passwords are 'password' encoded with BCrypt)

INSERT INTO users (first_name, last_name, email, password, role, enabled, email_verified, created_at, updated_at) VALUES
('Admin', 'User', 'admin@learningera.com', '$2a$10$yKdlkqWb/Qf1.SJKxKpZOeLvOL8ZJP5CrVvCyJ3Z8Y/NJbdKOYxE2', 'ADMIN', true, true, NOW(), NOW()),
('John', 'Instructor', 'instructor@learningera.com', '$2a$10$yKdlkqWb/Qf1.SJKxKpZOeLvOL8ZJP5CrVvCyJ3Z8Y/NJbdKOYxE2', 'INSTRUCTOR', true, true, NOW(), NOW()),
('Jane', 'Student', 'student@learningera.com', '$2a$10$yKdlkqWb/Qf1.SJKxKpZOeLvOL8ZJP5CrVvCyJ3Z8Y/NJbdKOYxE2', 'STUDENT', true, true, NOW(), NOW()),
('Mike', 'Wilson', 'mike.instructor@learningera.com', '$2a$10$yKdlkqWb/Qf1.SJKxKpZOeLvOL8ZJP5CrVvCyJ3Z8Y/NJbdKOYxE2', 'INSTRUCTOR', true, true, NOW(), NOW()),
('Sarah', 'Davis', 'sarah.student@learningera.com', '$2a$10$yKdlkqWb/Qf1.SJKxKpZOeLvOL8ZJP5CrVvCyJ3Z8Y/NJbdKOYxE2', 'STUDENT', true, true, NOW(), NOW());

-- Insert sample courses
INSERT INTO courses (title, description, full_description, price, level, status, category, language, estimated_duration, instructor_id, created_at, updated_at) VALUES
('Introduction to Java Programming', 'Learn Java programming from basics to advanced concepts', 'This comprehensive course covers Java fundamentals, object-oriented programming, collections, and more. Perfect for beginners who want to start their programming journey.', 99.99, 'BEGINNER', 'PUBLISHED', 'Programming', 'English', 40, 2, NOW(), NOW()),
('Advanced React Development', 'Master React with hooks, context, and modern patterns', 'Deep dive into React development with advanced concepts including custom hooks, performance optimization, state management, and testing strategies.', 149.99, 'ADVANCED', 'PUBLISHED', 'Web Development', 'English', 60, 2, NOW(), NOW()),
('Python for Data Science', 'Complete guide to data science with Python', 'Learn data analysis, visualization, and machine learning using Python libraries like pandas, matplotlib, and scikit-learn.', 0, 'INTERMEDIATE', 'PUBLISHED', 'Data Science', 'English', 50, 4, NOW(), NOW()),
('Full Stack Web Development', 'Build modern web applications from scratch', 'Learn to build complete web applications using modern technologies including HTML5, CSS3, JavaScript, Node.js, and databases.', 199.99, 'INTERMEDIATE', 'PUBLISHED', 'Web Development', 'English', 80, 2, NOW(), NOW()),
('Machine Learning Fundamentals', 'Introduction to machine learning concepts and algorithms', 'Understand the fundamentals of machine learning, including supervised and unsupervised learning, neural networks, and practical applications.', 0, 'BEGINNER', 'PUBLISHED', 'Data Science', 'English', 45, 4, NOW(), NOW());

-- Insert sample lessons
INSERT INTO lessons (title, description, content, type, duration, order_index, is_free, course_id, created_at, updated_at) VALUES
-- Java Course Lessons
('Getting Started with Java', 'Introduction to Java programming environment', 'Welcome to Java programming! In this lesson, we will set up your development environment and write your first Java program.', 'TEXT', 30, 1, true, 1, NOW(), NOW()),
('Variables and Data Types', 'Understanding Java variables and primitive data types', 'Learn about different data types in Java including int, double, boolean, char, and String.', 'TEXT', 45, 2, false, 1, NOW(), NOW()),
('Control Structures', 'If statements, loops, and decision making', 'Master control flow in Java with if-else statements, for loops, while loops, and switch statements.', 'TEXT', 60, 3, false, 1, NOW(), NOW()),

-- React Course Lessons
('React Hooks Introduction', 'Understanding useState and useEffect', 'Learn how to use React hooks to manage state and side effects in functional components.', 'TEXT', 40, 1, true, 2, NOW(), NOW()),
('Context API and State Management', 'Managing global state with Context', 'Understand how to use React Context API for global state management and when to choose it over other solutions.', 'TEXT', 50, 2, false, 2, NOW(), NOW()),

-- Python Data Science Lessons
('Introduction to Pandas', 'Data manipulation with pandas library', 'Learn the basics of pandas for data manipulation, including DataFrames, Series, and common operations.', 'TEXT', 45, 1, true, 3, NOW(), NOW()),
('Data Visualization with Matplotlib', 'Creating charts and graphs', 'Master matplotlib for creating various types of visualizations including line plots, bar charts, and histograms.', 'TEXT', 40, 2, true, 3, NOW(), NOW()),

-- Full Stack Course Lessons
('HTML5 and Semantic Web', 'Modern HTML development', 'Learn HTML5 semantic elements, forms, and best practices for modern web development.', 'TEXT', 35, 1, true, 4, NOW(), NOW()),
('CSS3 and Responsive Design', 'Styling with modern CSS', 'Master CSS3 features including flexbox, grid, animations, and responsive design principles.', 'TEXT', 55, 2, false, 4, NOW(), NOW()),

-- Machine Learning Lessons
('What is Machine Learning?', 'Introduction to ML concepts', 'Understand the fundamentals of machine learning, types of learning, and real-world applications.', 'TEXT', 25, 1, true, 5, NOW(), NOW()),
('Supervised Learning Basics', 'Classification and regression', 'Learn about supervised learning algorithms including linear regression and decision trees.', 'TEXT', 50, 2, true, 5, NOW(), NOW());

-- Insert sample enrollments
INSERT INTO enrollments (student_id, course_id, enrolled_at, paid_amount, status, progress) VALUES
(3, 1, NOW(), 99.99, 'ACTIVE', 25),
(3, 3, NOW(), 0, 'ACTIVE', 50),
(5, 1, NOW(), 99.99, 'ACTIVE', 10),
(5, 3, NOW(), 0, 'COMPLETED', 100),
(5, 5, NOW(), 0, 'ACTIVE', 75);