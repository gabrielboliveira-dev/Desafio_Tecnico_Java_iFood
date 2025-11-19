# Desafio Técnico: Estimativa de Entrega (iFood)

## Contexto

Este projeto é uma API RESTful para cálculo de estimativa de entrega de pedidos. O sistema recebe as coordenadas de origem (restaurante) e destino (cliente) e aplica regras de negócio (tempo de preparo) e dados geográficos (distância/tempo de viagem) para fornecer uma estimativa de tempo total.

## 🚀 Requisitos Funcionais

1.  **Simulação de APIs:** O sistema deve simular a integração com uma API de geolocalização para obter o tempo de viagem (em minutos) e a distância (em km) entre dois pontos.
2.  **Estimativa de Entrega (`POST /delivery/estimate`):**
    * Recebe: Coordenadas (lat/lon) do Restaurante e Coordenadas (lat/lon) do Cliente, e o Tempo de Preparo do Pedido (em minutos).
    * Cálculo: Tempo Total = Tempo de Preparo + Tempo de Viagem (Geográfico).
    * Retorna a estimativa de tempo mínima e máxima.

3.  **Regras de Negócio (Opcionais):**
    * Tempo de Preparo: 20 minutos (simulado).
    * Fator de Tráfego: Adicionar 10 minutos fixos para simular o tráfego da cidade.

## 🛠️ Tecnologias Utilizadas

* Java 17 / Spring Boot 3
* **Padrão Strategy:** Para cálculo de rotas (se necessário).
* **DTOs Imutáveis:** Uso de `records` para dados de entrada e saída.

## 🎯 Objetivos de Aprendizado (Clean Code)

* **Integração Externa (Simulada):** Isolar a lógica de consumo de APIs externas (Geográfica) num serviço dedicado.
* **Domain Services:** Criar um serviço de domínio que orquestra o cálculo da estimativa.
* **Imutabilidade:** Uso de `records` para DTOs.
