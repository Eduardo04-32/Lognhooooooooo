/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JESUSSANCHEZ
 */
package com.senac.authswingorm.model;
import jakarta.persistence.*;

/*****
 * Entity = classe que representa a tabela no banco
 * 
 * classe usuario <--> tabela usuario
 * atributos <--> coluna
 * 
 * @author JESUSSANCHEZ
 */
@Entity
@Table (name = "Usuarios")

public class Usuario {
 
    // @id = chave primaria
    @Id@GeneratedValue(strategy = GenerationType.AUTO) // auto_incremente
    private Long id; 
    // colunas nome (não podem ser null)
    @Column(nullable = false, length = 80)
    private String nome;
    
    // coluna email (não pode ser null e é UNIQUE)
    @Column(nullable = false, unique = true, length = 120)
    private String email;
    
    // coluna senha-hast (não pode ser null e é UNIQUE)
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    
}
