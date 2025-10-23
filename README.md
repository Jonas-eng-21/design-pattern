# Padrão de Projeto Bridge (Java 1.8)

Este projeto é uma implementação em Java do padrão de projeto estrutural Bridge, baseado no exemplo "Controles Remotos e Dispositivos".

O objetivo deste projeto é demonstrar o desacoplamento de uma abstração de sua implementação, permitindo que ambas evoluam de forma independente.

## Por que usar Docker?

A disciplina de Engenharia de Software solicitou que o projeto fosse compilado e executado utilizando o **Java 1.8 (JDK 8)**.

Para evitar a necessidade de instalar e configurar uma versão antiga do Java globalmente na máquina (o que poderia conflitar com versões mais novas já instaladas), a solução mais limpa é usar o Docker.

O Docker nos permite criar um ambiente leve e isolado (um "container") que contém **exclusivamente o Java 1.8**. Isso garante que o projeto será compilado e executado no ambiente correto, sem "sujar" o sistema operacional principal e garantindo que funcione em qualquer máquina que tenha o Docker.

---

## Como Executar o Projeto (com Docker)

Esta é a forma recomendada, pois garante o ambiente correto (Java 1.8).

**Requisitos:**
* Docker
* Docker Compose 

### Passo 1: Iniciar o Ambiente

Na raiz do projeto (onde está o arquivo `docker-compose.yml`), execute o comando para construir e iniciar o container em segundo plano:

```bash
  docker compose up -d
```

### Passo 2: Acessar o Container

Agora que o container está rodando, acesse o terminal (bash) dele:

```bash
  docker compose exec java8-dev bash
```

(Seu prompt de terminal mudará, indicando que você está dentro do container).

### Passo 3: Compilar o Código (com Java 1.8)
Dentro do container, crie um diretório bin para os arquivos .class e execute o compilador javac:

```bash
  mkdir bin
```

```bash
  javac -d bin $(find src -type f -name "*.java")
```

### Passo 4: Executar o Programa
Ainda dentro do container, execute a classe Demo principal, apontando o "classpath" (-cp) para o diretório bin:

```bash
  java -cp bin refactoring.bridge.example.Demo
```

Você deverá ver a saída de teste do programa, demonstrando o funcionamento do BasicRemote e do AdvancedRemote com a Tv e o Radio.

### Passo 5: Parar o Ambiente
Quando terminar, saia do container (digitando exit) e desligue os serviços do Docker:

- (Opcional) Para apenas "pausar" o container sem perdê-lo:

```bash
  docker compose stop
```

- Para desligar e remover o container (limpeza total):

```bash
  docker compose down
```