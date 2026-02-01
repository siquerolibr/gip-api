# Gerenciamento de Imóveis Públicos

## 📖 Sobre o Projeto
**Gerenciamento de Imóveis Públicos** é uma API REST desenvolvida em Java com Spring Boot para auxiliar na administração, controle e monitoramento de imóveis do setor público. O sistema permite a gestão completa de ativos, contratos, manutenções documentos e movimentações.

## 🚀 Tecnologias Utilizadas
- **Linguagem**: Java 17
- **Framework**: Spring Boot 3.5.3
- **Banco de Dados**: PostgreSQL
- **ORM**: Hibernate / Spring Data JPA
- **Segurança**: Spring Security + JWT
- **Build Tool**: Maven

## 📦 Funcionalidades Principais

### 🏢 Gestão de Imóveis (`/imovel`)
- Cadastro, atualização e consulta de imóveis.
- Controle de detalhes e especificações de cada propriedade.

### 📝 Gestão de Contratos (`/contrato`)
- Criação e administração de contratos de locação ou concessão.
- Filtros avançados por data, status, contratante e número do contrato.
- Controle de vigência e renovações.

### 🛠️ Manutenções (`/manutencao`)
- Registro de manutenções realizadas ou agendadas.
- Histórico de reparos por imóvel.

### 📂 Ativos e Movimentações (`/ativo`, `/historico-movimentacao`)
- Controle de ativos vinculados aos imóveis.
- Histórico de movimentação de ativos entre setores ou locais.

### 📄 Documentação (`/documento`)
- Upload e gerenciamento de documentos anexos aos imóveis ou contratos.

### 👥 Usuários e Segurança (`/usuario`, `/auth`)
- Autenticação via JWT.
- Criptografia de senhas.
- Gestão de usuários e permissões de acesso.

## ⚙️ Configuração do Ambiente

### Pré-requisitos
- Java JDK 17+
- Maven
- PostgreSQL

### Variáveis de Ambiente
O projeto utiliza as seguintes variáveis de ambiente (definidas no `application.yml`):

| Variável | Descrição | Valor Padrão (Exemplo) |
| :--- | :--- | :--- |
| `ACTIVE_PROFILE` | Profile do Spring (local, development, production) | `local` |
| `DB_URL` | URL de conexão JDBC | `jdbc:postgresql://localhost:5432/GerenciamentoImoveis` |
| `DB_USER` | Usuário do Banco | `postgres` |
| `DB_PASSWD` | Senha do Banco | `123` |
| `JWT_SECRET` | Chave secreta para tokens JWT | `Y2VtZXRlcnlfbWFuYWdlcg==` |

## 🏃 Como Rodar

### Via VS Code (Recomendado)
1. Certifique-se de ter as extensões **Java Extension Pack** instaladas.
2. Abra a aba **"Run and Debug"** (Ctrl+Shift+D).
3. Selecione o perfil desejado no topo (ex: `Spring Boot - Local`).
4. Clique no botão **Play**.

### Via Terminal
```bash
# Clone o repositório
git clone https://github.com/siquerolibr/gerenciamento-imoveis-publicos-api.git

# Acesse a pasta
cd gerenciamento-imoveis-publicos-api

# Execute com Maven
./mvnw spring-boot:run
```

## 🤝 Contribuição
1. Faça um Fork do projeto.
2. Crie uma Branch para sua Feature (`git checkout -b feature/MinhaFeature`).
3. Faça o Commit de suas mudanças (`git commit -m 'Adiciona legal feature'`).
4. Faça o Push para a Branch (`git push origin feature/MinhaFeature`).
5. Abra um Pull Request.

---
Desenvolvido como parte do Trabalho de Conclusão de Curso (TCC).
