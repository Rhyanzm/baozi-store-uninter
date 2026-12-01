package com.baozistore;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class BaoziStoreApiApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveCriarListarConsultarEExcluirClienteProdutoEPedido() throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Cria o cliente.
        ResponseEntity<String> respostaCliente = restTemplate.postForEntity(
                "/clientes",
                new HttpEntity<>(Map.of(
                        "nome", "RhyanGabrielSEURU",
                        "clienteDesde", "2026-11-30"
                ), headers),
                String.class
        );
        assertThat(respostaCliente.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        long clienteId = objectMapper.readTree(respostaCliente.getBody()).get("id").asLong();

        // Cria o produto.
        ResponseEntity<String> respostaProduto = restTemplate.postForEntity(
                "/produtos",
                new HttpEntity<>(Map.of(
                        "nome", "Baozi Tradicional de Carne",
                        "preco", 8.50,
                        "estoque", true
                ), headers),
                String.class
        );
        assertThat(respostaProduto.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        long produtoId = objectMapper.readTree(respostaProduto.getBody()).get("id").asLong();

        // Cria o pedido usando os IDs retornados pela API.
        ResponseEntity<String> respostaPedido = restTemplate.postForEntity(
                "/pedidos",
                new HttpEntity<>(Map.of(
                        "clienteId", clienteId,
                        "produtoId", produtoId,
                        "quantidade", 5
                ), headers),
                String.class
        );
        assertThat(respostaPedido.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        long pedidoId = objectMapper.readTree(respostaPedido.getBody()).get("id").asLong();

        // Confere listagem geral e consulta por ID.
        assertThat(restTemplate.getForEntity("/clientes", String.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);
        assertThat(restTemplate.getForEntity("/produtos", String.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);
        assertThat(restTemplate.getForEntity("/pedidos", String.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);
        assertThat(restTemplate.getForEntity("/pedidos/" + pedidoId, String.class).getStatusCode())
                .isEqualTo(HttpStatus.OK);

        // Exclui primeiro o pedido para preservar a integridade dos vínculos.
        assertThat(restTemplate.exchange("/pedidos/" + pedidoId, HttpMethod.DELETE,
                HttpEntity.EMPTY, Void.class).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(restTemplate.exchange("/clientes/" + clienteId, HttpMethod.DELETE,
                HttpEntity.EMPTY, Void.class).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
        assertThat(restTemplate.exchange("/produtos/" + produtoId, HttpMethod.DELETE,
                HttpEntity.EMPTY, Void.class).getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}
