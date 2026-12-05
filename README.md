
## Rotas
#### Autenticação

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/login` | `POST` | |
| `/logout` | `POST` | |

#### Usuário

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/cadastrar` | `POST` | |
| `/perfil/id` | `GET` | |
| `/perfil/id` | `PUT` | |
| `/perfil/locacao/id` | `GET` | |
| `/perfil/fila/id` | `GET` | |
| `/perfil/desativar/id` | `PUT` | |

#### Obra

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/obras` | `GET` | |
| `/obra/` | `POST` | Administrador |
| `/obra/id` | `GET` | |
| `/obra/` | `PUT` | Administrador |
| `/obra/fila/id` | `GET` | |
| `/obra/locacao/id` | `GET` | |
| `/obra/inativar/id` | `PUT` | |
| `/obra/livro/id` | `GET` | |

#### Livro

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/livros` | `GET` | |
| `/livro/id` | `GET` | |
| `/livro/` | `POST` | Administrador |
| `/livro/` | `PUT` | Administrador |

#### Alocação

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/alocacoes` | `GET` | |
| `/alocacao/id` | `GET` | |
| `/alocar` | `POST` | |
| `/alocar/renovar` | `POST` | |
| `/alocar/devolver` | `POST` | |

#### Fila

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/fila/idLivro` | `POST` | |

#### Relatório

| Rota | Método | Permissão / Observação |
| :--- | :---: | :--- |
| `/relatório/livro-mais-alugado` | `GET` | |
| `/relatório/usuarios-ativos` | `GET` | |
| `/relatório/inadimplencia` | `GET` | |
| `/relatório/movimentacao` | `GET` | |

## Modelo Entidade-Relacionamento (MER)
```mermaid
erDiagram
    USUARIO {
        int idusuario PK
        string nome
        string email
        string senha
        string token
        string tipoUsuario
    }

    OBRA {
        int idobra PK
        string titulo
        string autor
        string editora
        int ano_de_publicacao
        string ISBN
        string sinopse
        string capa
        string categoria
        int quantidadeFisica
        int quantidadeDigital
        decimal multa
    }

    LIVRO {
        int idlivro PK
        int idobra FK
        string tipoLivro
        string status
    }

    LOCACAO {
        int idlocacao PK
        int idcliente FK
        int idlivro FK
        date datalocacao
        int NumeroRenovacao
        date dataprevistadevolucao
        date datadevolucao
        date dataretirada
        string tipoalocacao
    }

    FILAALOCACAO {
        int idFila PK
        int idclinte FK
        int idobra FK
        date dataaviso
        string tipoobra
    }

    %% Relacionamentos
    OBRA ||--o{ LIVRO : "possui instâncias"
    USUARIO ||--o{ LOCACAO : "realiza (idcliente)"
    LIVRO ||--o{ LOCACAO : "é alocado em"
    USUARIO ||--o{ FILAALOCACAO : "entra na fila (idclinte)"
    OBRA ||--o{ FILAALOCACAO : "tem fila para"
```
