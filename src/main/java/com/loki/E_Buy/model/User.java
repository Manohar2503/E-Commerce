package com.loki.E_Buy.model;

import jakarta.persistence.*;
import lombok.Data;

    @Data
    @Table(name = "Users")
    @Entity
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String username;
        private String password;
    }
