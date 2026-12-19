
package api_marketplace.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(nullable = false, length = 150)
    private String nome;

    @NotBlank
    @Column(length = 500)
    private String descricaoProduto;

    @NotBlank    
    @Column(nullable=false)
    private String tamanho;

    @NotBlank    
    @Column(nullable=false)
    private String cor;

    @NotBlank    
    private String imagemUrl;

    
    @Column(nullable = false)
    private Boolean ativo;

    
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorUnitario;

    // Construtor exigido pelo JPA
    public Produto() {
    }

    // Construtor para criação de produtos
    public Produto(
        String nome,
        String descricaoProduto,
        String tamanho,
        String cor,
        String imagemUrl,
        Boolean ativo,
        BigDecimal valorUnitario
    ) {
        this.nome = nome;
        this.descricaoProduto = descricaoProduto;
        this.tamanho = tamanho;
        this.cor = cor;
        this.imagemUrl = imagemUrl;
        this.ativo = ativo;
        this.valorUnitario = valorUnitario;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public void setDescricaoProduto(String descricaoProduto) {
        this.descricaoProduto = descricaoProduto;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public Boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }
}
