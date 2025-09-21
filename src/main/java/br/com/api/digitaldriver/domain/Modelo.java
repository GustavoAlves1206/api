package br.com.api.digitaldriver.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "Modelos")
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ModeloID")
    private Long id;

    @Column(name = "Nome", nullable = false)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "MarcaID")
    private Marca marca;

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
}