ALTER TABLE tb_conversations
ADD CONSTRAINT fk_conversation_character
FOREIGN KEY (character_id)
REFERENCES tb_characters(id)
ON DELETE CASCADE;