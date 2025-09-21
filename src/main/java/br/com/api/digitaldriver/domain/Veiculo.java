package br.com.api.digitaldriver.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "Veiculos")
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VeiculoID")
    private Long id;

    // ================= Relacionamentos =================
    @ManyToOne
    @JoinColumn(name = "UsuarioID")
    @JsonIgnore  // Ignora o objeto completo no JSON
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "MarcaID")
    @JsonIgnore  // Ignora o objeto completo no JSON
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "ModeloID")
    @JsonIgnore  // Ignora o objeto completo no JSON
    private Modelo modelo;

    // ================= Campos do veículo =================
    @Column(name = "Placa", unique = true, nullable = false)
    private String placa;

    @Column(name = "Ano")
    private Integer ano;

    @Column(name = "Cor")
    private String cor;

    @Column(name = "Quilometragem")
    private Integer quilometragem;

    @Column(name = "Preco")
    private BigDecimal preco;

    @Column(name = "Observacoes")
    private String observacoes;

    @Column(name = "DataCadastro")
    private LocalDateTime dataCadastro;

    // ================= Getters e Setters =================
    public Long getId() { return id; }

    public Long getUsuarioId() { return usuario != null ? usuario.getId() : null; }

    public Long getMarcaId() { return marca != null ? marca.getId() : null; }

    public Long getModeloId() { return modelo != null ? modelo.getId() : null; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public Integer getQuilometragem() { return quilometragem; }
    public void setQuilometragem(Integer quilometragem) { this.quilometragem = quilometragem; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getObservacoJes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }

    public Modelo getModelo() { return modelo; }
    public void setModelo(Modelo modelo) { this.modelo = modelo; }
}