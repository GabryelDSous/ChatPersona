ALTER TABLE tb_characters
ADD CONSTRAINT fk_character_user
FOREIGN KEY (creator_id)
REFERENCES tb_users(id)
ON CASCADE DELETE