CREATE TABLE tb_characters(
    id UUID PRIMARY KEY,
    creator_id UUID NOT NULL,
    name VARCHAR(120) NOT NULL,
    tagline VARCHAR(100) NOT NULL,
    description VARCHAR(1500) NOT NULL,
    greeting VARCHAR(3000) NOT NULL
);