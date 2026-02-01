#  Aprovação de Cadastro de Usuário

Projeto simples e didático para praticar o spring framework

---

##  Objetivo

Avaliar se um cadastro de usuário pode ser **aprovado ou reprovado** aplicando uma sequência de validações independentes, desacopladas e extensíveis.


---

##  Problema Resolvido

Em sistemas reais, um cadastro precisa passar por várias regras, como:

* Nome válido
* Email válido
* Senha forte
* Idade mínima

Essas regras podem mudar ao longo do tempo. Utilizar o **Chain of Responsibility** permite adicionar, remover ou alterar validações sem impactar o restante do sistema.

---

##  Design Pattern Utilizado

### Chain of Responsibility

Cada validação é representada por um *handler* independente que:

* Recebe o usuário
* Valida uma única regra
* Decide se o processamento continua ou é interrompido

Fluxo simplificado:

```
Usuário → Nome → Email → Senha → Idade → Resultado
```

---

## Estrutura do Projeto

```
src/
 ├── domain/
 │   ├── Usuario
 │   └── StatusCadastro
 │
 ├── validation/
 │   ├── chain/
 │   │   └── ValidationHandler
 │   │
 │   └── rules/
 │       ├── NomeValidation
 │       ├── EmailValidation
 │       ├── SenhaValidation
 │       └── IdadeValidation
 │
 └── application/
     └── CadastroService
```

---


Este projeto foi criado com fins educacionais e de portfólio.
