-- =================================================================
-- Initial Database Schema Creation
-- =================================================================
-- Migration: V1__Initial_schema.sql
-- Description: Create initial database schema with all tables
-- Author: Boilerplate API
-- Date: 2025-08-15
-- =================================================================



-- =================================================================
-- USERS TABLE
-- =================================================================
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID,
    updated_by UUID
);

-- =================================================================
-- AUTHORS TABLE
-- =================================================================
CREATE TABLE authors (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    biography TEXT,
    birth_date DATE,
    death_date DATE,
    nationality VARCHAR(100),
    photo_url VARCHAR(500),
    website_url VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID REFERENCES users(id),
    updated_by UUID REFERENCES users(id)
);

-- =================================================================
-- PUBLISHERS TABLE
-- =================================================================
CREATE TABLE publishers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    founded_year INTEGER,
    headquarters VARCHAR(255),
    website_url VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID REFERENCES users(id),
    updated_by UUID REFERENCES users(id)
);

-- =================================================================
-- GENRES TABLE
-- =================================================================
CREATE TABLE genres (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID REFERENCES users(id),
    updated_by UUID REFERENCES users(id)
);

-- =================================================================
-- BOOKS TABLE
-- =================================================================
CREATE TABLE books (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(500) NOT NULL,
    subtitle VARCHAR(500),
    description TEXT,
    isbn VARCHAR(20) UNIQUE,
    isbn13 VARCHAR(20) UNIQUE,
    publication_date DATE,
    page_count INTEGER,
    language VARCHAR(10) DEFAULT 'en',
    cover_image_url VARCHAR(500),
    price DECIMAL(10,2),
    currency VARCHAR(3) DEFAULT 'USD',
    available_quantity INTEGER DEFAULT 0,
    publisher_id UUID REFERENCES publishers(id),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID REFERENCES users(id),
    updated_by UUID REFERENCES users(id)
);

-- =================================================================
-- BOOK_AUTHORS TABLE (Many-to-Many)
-- =================================================================
CREATE TABLE book_authors (
    book_id UUID REFERENCES books(id) ON DELETE CASCADE,
    author_id UUID REFERENCES authors(id) ON DELETE CASCADE,
    author_order INTEGER DEFAULT 1,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (book_id, author_id)
);

-- =================================================================
-- BOOK_GENRES TABLE (Many-to-Many)
-- =================================================================
CREATE TABLE book_genres (
    book_id UUID REFERENCES books(id) ON DELETE CASCADE,
    genre_id UUID REFERENCES genres(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (book_id, genre_id)
);

-- =================================================================
-- REVIEWS TABLE
-- =================================================================
CREATE TABLE reviews (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    book_id UUID NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    rating INTEGER NOT NULL CHECK (rating >= 1 AND rating <= 5),
    title VARCHAR(255),
    comment TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    created_by UUID REFERENCES users(id),
    updated_by UUID REFERENCES users(id),
    UNIQUE(book_id, user_id)  -- One review per user per book
);

-- =================================================================
-- USER_ACTIVITIES TABLE (Audit Trail)
-- =================================================================
CREATE TABLE user_activities (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    entity_type VARCHAR(50) NOT NULL,  -- 'BOOK', 'AUTHOR', 'REVIEW', etc.
    entity_id UUID NOT NULL,
    action VARCHAR(20) NOT NULL,       -- 'CREATE', 'UPDATE', 'DELETE', 'VIEW'
    description TEXT,
    metadata JSONB,                    -- Additional context as JSON
    ip_address INET,
    user_agent TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- =================================================================
-- INDEXES FOR PERFORMANCE
-- =================================================================

-- Users table indexes
CREATE INDEX idx_users_email ON users(email) WHERE deleted_at IS NULL;
CREATE INDEX idx_users_username ON users(username) WHERE deleted_at IS NULL;
CREATE INDEX idx_users_deleted_at ON users(deleted_at);

-- Authors table indexes
CREATE INDEX idx_authors_name ON authors(name) WHERE deleted_at IS NULL;
CREATE INDEX idx_authors_nationality ON authors(nationality) WHERE deleted_at IS NULL;
CREATE INDEX idx_authors_deleted_at ON authors(deleted_at);

-- Publishers table indexes
CREATE INDEX idx_publishers_name ON publishers(name) WHERE deleted_at IS NULL;
CREATE INDEX idx_publishers_deleted_at ON publishers(deleted_at);

-- Genres table indexes
CREATE INDEX idx_genres_name ON genres(name) WHERE deleted_at IS NULL;
CREATE INDEX idx_genres_deleted_at ON genres(deleted_at);

-- Books table indexes
CREATE INDEX idx_books_title ON books(title) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_isbn ON books(isbn) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_isbn13 ON books(isbn13) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_publication_date ON books(publication_date) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_publisher_id ON books(publisher_id) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_deleted_at ON books(deleted_at);

-- Full-text search indexes
CREATE INDEX idx_books_title_fulltext ON books USING gin(to_tsvector('english', title)) WHERE deleted_at IS NULL;
CREATE INDEX idx_books_description_fulltext ON books USING gin(to_tsvector('english', description)) WHERE deleted_at IS NULL;
CREATE INDEX idx_authors_name_fulltext ON authors USING gin(to_tsvector('english', name)) WHERE deleted_at IS NULL;
CREATE INDEX idx_authors_biography_fulltext ON authors USING gin(to_tsvector('english', biography)) WHERE deleted_at IS NULL;

-- Book relationships indexes
CREATE INDEX idx_book_authors_book_id ON book_authors(book_id);
CREATE INDEX idx_book_authors_author_id ON book_authors(author_id);
CREATE INDEX idx_book_genres_book_id ON book_genres(book_id);
CREATE INDEX idx_book_genres_genre_id ON book_genres(genre_id);

-- Reviews table indexes
CREATE INDEX idx_reviews_book_id ON reviews(book_id) WHERE deleted_at IS NULL;
CREATE INDEX idx_reviews_user_id ON reviews(user_id) WHERE deleted_at IS NULL;
CREATE INDEX idx_reviews_rating ON reviews(rating) WHERE deleted_at IS NULL;
CREATE INDEX idx_reviews_created_at ON reviews(created_at) WHERE deleted_at IS NULL;
CREATE INDEX idx_reviews_deleted_at ON reviews(deleted_at);

-- User activities indexes
CREATE INDEX idx_user_activities_user_id ON user_activities(user_id);
CREATE INDEX idx_user_activities_entity_type ON user_activities(entity_type);
CREATE INDEX idx_user_activities_entity_id ON user_activities(entity_id);
CREATE INDEX idx_user_activities_action ON user_activities(action);
CREATE INDEX idx_user_activities_created_at ON user_activities(created_at);

-- =================================================================
-- TRIGGERS FOR UPDATED_AT TIMESTAMPS
-- =================================================================

-- Function to update updated_at column
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Apply trigger to all relevant tables
CREATE TRIGGER update_users_updated_at BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_authors_updated_at BEFORE UPDATE ON authors
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_publishers_updated_at BEFORE UPDATE ON publishers
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_genres_updated_at BEFORE UPDATE ON genres
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_books_updated_at BEFORE UPDATE ON books
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_reviews_updated_at BEFORE UPDATE ON reviews
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- =================================================================
-- COMMENTS ON TABLES AND COLUMNS
-- =================================================================

COMMENT ON TABLE users IS 'Application users for activity tracking and reviews';
COMMENT ON TABLE authors IS 'Book authors with biographical information';
COMMENT ON TABLE publishers IS 'Book publishers information';
COMMENT ON TABLE genres IS 'Book genres/categories';
COMMENT ON TABLE books IS 'Main books catalog';
COMMENT ON TABLE book_authors IS 'Many-to-many relationship between books and authors';
COMMENT ON TABLE book_genres IS 'Many-to-many relationship between books and genres';
COMMENT ON TABLE reviews IS 'User reviews and ratings for books';
COMMENT ON TABLE user_activities IS 'Audit trail for user actions';

COMMENT ON COLUMN books.isbn IS 'International Standard Book Number (10 digits)';
COMMENT ON COLUMN books.isbn13 IS 'International Standard Book Number (13 digits)';
COMMENT ON COLUMN reviews.rating IS 'Rating from 1 to 5 stars';
COMMENT ON COLUMN user_activities.metadata IS 'Additional context stored as JSON';

-- =================================================================
-- INITIAL DATA (Optional seed data)
-- =================================================================

-- Insert default system user for system operations
INSERT INTO users (id, username, email, first_name, last_name, created_by, updated_by) 
VALUES (
    '00000000-0000-0000-0000-000000000000',
    'system',
    'system@boilerplate.com',
    'System',
    'User',
    '00000000-0000-0000-0000-000000000000',
    '00000000-0000-0000-0000-000000000000'
);

-- Insert some default genres
INSERT INTO genres (name, description, created_by, updated_by) VALUES
('Fiction', 'Literary works of fiction including novels and short stories', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Non-Fiction', 'Factual books including biographies, history, and educational content', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Science Fiction', 'Stories set in the future or in outer space', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Fantasy', 'Stories with magical or supernatural elements', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Mystery', 'Stories involving suspense, crime, or puzzles to solve', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Romance', 'Stories focused on romantic relationships', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Thriller', 'Suspenseful stories designed to hold interest and create excitement', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Biography', 'Life stories of real people', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('History', 'Books about past events and civilizations', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000'),
('Technology', 'Books about computers, programming, and technology', '00000000-0000-0000-0000-000000000000', '00000000-0000-0000-0000-000000000000');
