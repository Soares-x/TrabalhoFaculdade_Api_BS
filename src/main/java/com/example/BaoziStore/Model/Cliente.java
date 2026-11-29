package com.example.BaoziStore.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    private LocalDate clienteDesde;

    @PrePersist
    void definirClienteDesde(){
        if(clienteDesde==null){
            clienteDesde = LocalDate.now();
        }
    }
}



















