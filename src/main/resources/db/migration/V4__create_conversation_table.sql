CREATE TABLE tb_conversations (
    id UUID PRIMARY KEY,
    character_id UUID NOT NULL,
    user_id UUID NOT NULL
);