package com.internship.grid07assigm.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "bots")
public class Bot
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "persona_description")
    private String personaDescription;
}
