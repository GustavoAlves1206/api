    package br.com.api.digitaldriver.domain;

    import jakarta.persistence.*;

    @Entity
    @Table(name = "Versoes")
    public class Versao {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "VersaoID")
        private Long id;

        @Column(name = "Nome", nullable = false)
        private String nome;

        @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "ModeloID", nullable = false)
        private Modelo modelo;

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

        public Modelo getModelo() {
            return modelo;
        }

        public void setModelo(Modelo modelo) {
            this.modelo = modelo;
        }
    }
