ALTER TABLE tb_messages
ADD CONSTRAINT fk_message_conversation
FOREIGN KEY (conversation_id)
REFERENCES tb_conversation(id)
ON CASCADE DELETE