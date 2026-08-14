# 🏎️ F1 Deep Dive

Aplicação backend desenvolvida em **Java** e **Spring Boot** focada no consumo, processamento e mapeamento de dados da API pública da Fórmula 1.

## 🛠️ Tecnologias Utilizadas
* **Java 17**
* **Spring Boot**
* **Jackson** (Desserialização e mapeamento de JSON)
* **Maven**

## 📌 Funcionalidades Atuais
- Consumo de API REST com tratamento de respostas aninhadas.
- Mapeamento flexível de JSON para **Java Records** (DTOs).
- Prevenção de falhas e flexibilidade de tipagem com `@JsonAlias` e `@JsonIgnoreProperties`.

## 🚀 Próximos Passos
- [ ] Implementação das classes de Domínio (`Piloto`)
- [ ] Mapeamento via camada `Mapper` (`PilotoMapper`)
- [ ] Persistência de dados com **Spring Data JPA** e PostgreSQL
- [ ] Criação de Endpoints REST e filtros com **Java Stream API**
