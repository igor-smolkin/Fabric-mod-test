package com.ataraxii.fabricmod.database.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "uuid", nullable = false)
    private UUID uuid;

    @Column(name = "text", nullable = false, length = 256)
    private String text;

    public Message() {}

    public Message(UUID uuid, String text) {
        this.uuid = uuid;
        this.text = text;
    }

    public Integer getId() {
        return id;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getText() {
        return text;
    }
}
