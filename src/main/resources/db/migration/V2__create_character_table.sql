CREATE TABLE tb_characters(
    id UUID PRIMARY KEY,
    creator_id UUID NOT NULL,
    name VARCHAR(120) NOT NULL,
    tagline VARCHAR(100) NOT NULL,
    description VARCHAR(400) NOT NULL,
    greeting VARCHAR(1000) NOT NULL
);