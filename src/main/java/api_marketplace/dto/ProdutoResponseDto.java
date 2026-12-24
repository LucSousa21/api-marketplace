package api_marketplace.dto;

import java.math.BigDecimal;

public class ProdutoResponseDto {

    private Long id;
    private String nome;
    private String descricaoProduto;
    private String tamanho;
    private String cor;
    private String imagemUrl;
    private Boolean ativo;
    private BigDecimal valorUnitario;

    public ProdutoResponseDto(
        Long id,
        String nome,
        String descricaoProduto,
        String tamanho,
        String cor,
        String imagemUrl,
        Boolean ativo,
        BigDecimal valorUnitario) {
            this.id = id;
            this.nome = nome;
            this.descricaoProduto = descricaoProduto;
            this.tamanho = tamanho;
            this.cor = cor;
            this.imagemUrl = imagemUrl;
            this.ativo = ativo;
            this.valorUnitario = valorUnitario;
        }

        public Long getId() {
            return id;
        }

        public String getNome() {
            return nome;
        }

        public String getDescricaoProduto() {
            return descricaoProduto;
        }

        public String getTamanho() {
            return tamanho;            
        }

        public String getCor() {
            return cor;
        }

        public String getImagemUrl() {
            return imagemUrl;
        }

        public Boolean getAtivo() {
            return ativo;
        }

        public BigDecimal getValorUnitario() {
            return valorUnitario;
        }
}