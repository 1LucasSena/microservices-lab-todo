<div align="center">

# 📝 To-Do List Microservices Lab

### Java Microservices | Spring Cloud | Distributed Systems

Ecossistema de microsserviços para gerenciamento de tarefas com notificações automáticas, focado em **comunicação síncrona**, **descoberta de serviços** e **configuração centralizada** por meio de um repositório externo de Config Server.

</div>

---

## 🛠️ Tecnologias Utilizadas

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-Config%20%26%20Eureka-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![OpenFeign](https://img.shields.io/badge/OpenFeign-HTTP%20Client-blue?style=for-the-badge)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Persistence-success?style=for-the-badge)
![H2](https://img.shields.io/badge/H2-Database-003B57?style=for-the-badge)
![Lombok](https://img.shields.io/badge/Lombok-Productivity-red?style=for-the-badge)
![Eureka](https://img.shields.io/badge/Eureka-Service_Discovery-purple?style=for-the-badge)

---

## 🏗️ Arquitetura do Sistema

O sistema é composto por **três serviços principais** e uma camada externa de configuração remota.

### **Service Main**
Responsável pela infraestrutura central da aplicação, reunindo:

- **Spring Cloud Config Server**
- **Service Discovery com Eureka**

É o núcleo do ecossistema. Sem ele, os demais serviços não conseguem carregar as configurações externas nem se registrar corretamente.

### **Service Tasks**
Serviço responsável pelo **CRUD de tarefas** e pela execução das regras de negócio relacionadas a vencimento e monitoramento de prazos.

Também conta com agendamento automático usando `@Scheduled` para verificação contínua de tarefas pendentes ou próximas do vencimento.

### **Service Notification**
Serviço encarregado de receber e processar alertas enviados pelos demais módulos.

A comunicação ocorre de forma síncrona por meio de **Feign Client**.

### **Repositório Externo de Configuração**
Este projeto possui uma particularidade importante: as configurações dos microsserviços não ficam apenas localmente.

O **Config Server** consome propriedades externas a partir deste repositório:

- **Config repository:** `https://github.com/1LucasSena/config-server-microservices-lab-todo`

Isso permite centralização, desacoplamento das configurações e maior flexibilidade para evolução do ambiente.

---

## 🚀 Como Rodar o Projeto

Para o sistema funcionar corretamente, é importante respeitar a dependência entre os serviços e garantir que o repositório remoto de configuração esteja acessível.

### **Pré-requisitos**

- Java 21+
- Maven
- Git
- Acesso ao repositório de configuração remota

### **Repositórios envolvidos**

#### **Projeto principal**
```bash
git clone https://github.com/1LucasSena/microservices-lab-todo.git
cd microservices-lab-todo
```

#### **Repositório de configuração**
O Config Server deste projeto depende deste repositório remoto:

```bash
https://github.com/1LucasSena/config-server-microservices-lab-todo
```

### **Ordem de inicialização dos serviços**

#### **1. Service Main, Porta 8888**
É o coração do sistema. Sem ele, os outros serviços não conseguem localizar as configurações nem se enxergar dentro do ecossistema.

#### **2. Service Notification, Porta 8082**
Deve estar disponível para receber as chamadas realizadas via **Feign Client**.

#### **3. Service Tasks, Porta 8081**
Responsável por processar as regras de negócio, persistir os dados e executar a lógica de verificação de prazos.

### **Execução**
A inicialização pode variar de acordo com a estrutura do projeto, mas o fluxo geral é executar cada serviço individualmente com Maven ou pela IDE, respeitando a ordem acima.

Exemplo genérico:

```bash
mvn spring-boot:run
```

---

## 💡 Objetivo do Laboratório

Este projeto foi estruturado com foco em prática e aprendizado de conceitos essenciais de arquitetura distribuída no ecossistema Java, incluindo:

- separação de responsabilidades entre serviços
- configuração centralizada via repositório remoto
- descoberta de serviços com Eureka
- comunicação síncrona entre microsserviços
- automação de rotinas com agendamento
- organização de aplicações escaláveis com Spring Cloud

---

## 📌 Fluxo Geral

O fluxo principal do sistema acontece da seguinte forma:

1. O **Service Main** sobe a infraestrutura de configuração e descoberta
2. O **Config Server** busca as propriedades externas no repositório remoto
3. O **Service Notification** se registra no ecossistema
4. O **Service Tasks** sobe, consome configuração externa e registra-se no Eureka
5. O **Service Tasks** gerencia o cadastro e atualização das tarefas
6. O agendamento interno verifica prazos automaticamente
7. Quando necessário, o serviço realiza chamadas síncronas para o **Service Notification**

---

## 🧪 Particularidade do Projeto

Diferente de projetos monolíticos ou microsserviços com configuração totalmente local, este laboratório utiliza um **repositório dedicado exclusivamente às configurações externas**.

Essa separação permite praticar um padrão muito utilizado em arquiteturas distribuídas reais:

- código da aplicação isolado da configuração
- centralização de propriedades
- facilidade para evolução entre ambientes
- desacoplamento entre serviço e configuração

---

## 📚 Stack de estudo

Projeto ideal para prática dos seguintes tópicos:

- Microsserviços com Spring Boot
- Spring Cloud Config Server
- Repositório remoto de configuração
- Eureka Server
- OpenFeign
- Agendamento com `@Scheduled`
- Persistência com Spring Data JPA
- Banco em memória com H2

---

## 👨‍💻 Autor

Desenvolvido por **Lucas Sena** 🚀
