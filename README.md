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
        string tiporetirada
    }

    FILAALOCACAO {
        int idclinte PK, FK
        int idobra PK, FK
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
