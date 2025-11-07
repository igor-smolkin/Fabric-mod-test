CREATE TABLE messages
(
    id   SERIAL PRIMARY KEY,
    uuid UUID         NOT NULL,
    text VARCHAR(256) NOT NULL
);

-- Где id — уникальное ID записи;
-- uuid — уникальный ID игрока, который отправил данное сообщение;
-- text — содержимое Protobuf сообщения = поле text.