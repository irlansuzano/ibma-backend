# IBMA - Sistema de Gestão Eclesiástica

Este repositório se trata do Backend do sistema da Igreja Batista Missão Avivada (IBMA).

## 📋 Visão Geral do Projeto

O projeto IBMA é um sistema de gestão eclesiástica desenvolvido para facilitar a administração de eventos, ministérios e usuários de uma igreja. Ele oferece uma interface pública para visitantes consultarem a agenda e os ministérios, e um painel administrativo seguro para a liderança gerir o conteúdo.

### 🚀 Tecnologias Utilizadas

**Frontend (repositório ibma-frontend):**
- **React 19**: Biblioteca para construção de interfaces.
- **TypeScript**: Tipagem estática para maior segurança.
- **Tailwind CSS**: Estilização responsiva e moderna.
- **Vite**: Ferramenta de build rápida.
- **Shadcn UI**: Componentes de UI acessíveis.
- **AG Grid**: Gestão eficiente de dados em tabelas.

**Backend:**
- **Java 25**: Versão mais recente da linguagem.
- **Spring Boot 3.4.x**: Framework principal para a API.
- **Spring Security + JWT**: Camada de autenticação e autorização robusta.
- **Spring Data JPA**: Abstração de persistência de dados.
- **PostgreSQL**: Banco de dados relacional para produção.
- **Lombok**: Redução de código boilerplate.

### 🧠 Principais Desafios

- **Segurança**: Implementação de autenticação Stateless com JWT e controle de acesso baseado em roles (RBAC) para diferentes níveis de usuários (Admin, Pastor, Ministro).
- **Responsividade**: Adaptação de tabelas complexas e painéis de gestão para dispositivos móveis utilizando Tailwind CSS.
- **Integração**: Sincronização entre o frontend React e o backend Spring Boot, lidando com CORS e tratamento global de erros.

---

## 💻 Como Rodar a Aplicação Localmente

### Pré-requisitos
- **JDK 25** instalado.
- **Node.js 18+** instalado.
- **PostgreSQL** rodando localmente (ou use o H2 em memória para testes rápidos).

### 1. Configuração do Backend

1. Navegue até a pasta `ibma-backend`:
   ```bash
   cd ibma-backend
   ```
2. Configure as variáveis no arquivo `src/main/resources/application.properties` (URL do banco, usuário e senha).
3. Execute o projeto usando o Maven Wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```
   A API estará disponível em `http://localhost:8080`.

### 2. Configuração do Frontend

1. Navegue até a pasta `ibma-frontend`:
   ```bash
   cd ibma-frontend
   ```
2. Instale as dependências:
   ```bash
   npm install
   ```
3. Inicie o servidor de desenvolvimento:
   ```bash
   npm run dev
   ```
   O frontend estará disponível em `http://localhost:5173`.

---

## 🚀 Instruções de Deploy

### Backend
1. Gere o arquivo JAR:
   ```bash
   ./mvnw clean package -DskipTests
   ```
2. O arquivo JAR será gerado em `target/ibma-backend-0.0.1-SNAPSHOT.jar`.
3. Para execução em produção, certifique-se de definir as variáveis de ambiente para o banco de dados e a chave secreta do JWT.

### Frontend
1. Gere o build de produção:
   ```bash
   npm run build
   ```
2. Os arquivos estáticos estarão na pasta `dist/`, prontos para serem servidos por Nginx, Vercel ou Netlify.

---

## 🧪 Testes

### Backend
O backend possui testes unitários e de integração utilizando JUnit 5 e Mockito.
- Para rodar os testes:
  ```bash
  ./mvnw test
  ```
- **Foco dos testes**: Lógica de autenticação (`JwtServiceTest`), gestão de usuários (`UserServiceTest`) e controladores de API.

### Frontend
O frontend utiliza **Vitest** e **React Testing Library**.
- Para rodar os testes:
  ```bash
  npm test
  ```
- **Foco dos testes**: Renderização de componentes, fluxos de navegação e integração com serviços de API.
