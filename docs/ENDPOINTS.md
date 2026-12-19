# 📋 Endpoints da API

## 🔐 Autenticação

### Login

```http
POST /auth/login
```

Retorna:

```json
{
  "token": "jwt_token"
}
```

---

### Usuário autenticado

```http
GET /auth/me
```

Retorna os dados do usuário logado.

---

### Registro de Aluno

```http
POST /auth/register
```

Acesso público.

Cria:

* Usuário (ROLE_ALUNO, inativo até o primeiro pagamento)
* Aluno
* Matrícula em `AGUARDANDO_PRIMEIRO_PAGAMENTO`, com o primeiro Pix na resposta

Além dos dados pessoais, o body exige `planoId` e `diaVencimento` (1, 5, 10, 15, 20 ou 25).

---

### Registro de Personal

```http
POST /auth/register/personal
```

Acesso: `SUPER_ADMIN`

Cria:

* Usuário (ROLE_PERSONAL)
* Personal

---

### Registro de Administrador

```http
POST /auth/register/admin
```

Acesso: `SUPER_ADMIN`

Cria:

* Usuário (ROLE_ADMIN)

---

## 👤 Alunos

```http
GET    /api/alunos
GET    /api/alunos/contador
GET    /api/alunos/me
GET    /api/alunos/{id}
GET    /api/alunos/busca-nome
GET    /api/alunos/busca-email
GET    /api/alunos/busca-sexo
GET    /api/alunos/busca-idade
POST   /api/alunos
PATCH  /api/alunos/{id}/ativo
PUT    /api/alunos/{id}
DELETE /api/alunos/{id}
```

---

## 🏋️ Personais

```http
GET    /api/personais
GET    /api/personais/contador
GET    /api/personais/me
GET    /api/personais/{id}
GET    /api/personais/busca-email
GET    /api/personais/busca-cref
GET    /api/personais/busca-nome
GET    /api/personais/ativos
GET    /api/personais/inativos
POST   /api/personais
PUT    /api/personais/{id}
PATCH  /api/personais/{id}/ativo
DELETE /api/personais/{id}
```

---

## 🛍️ Produtos

```http
GET    /api/produtos
GET    /api/produtos/{id}
GET    /api/produtos/busca-nome
POST   /api/produtos
PUT    /api/produtos/{id}
DELETE /api/produtos/{id}
```

## 🧾 Pedidos

```http
GET    /api/pedidos/meus-pedidos
GET    /api/pedidos/status-pagamento
GET    /api/pedidos/busca-nome-aluno
PATCH  /api/pedidos/{id}/status-pedido
POST   /api/pedidos
```

## 💳 Planos

```http
GET    /api/planos
GET    /api/planos/contador
GET    /api/planos/{id}
GET    /api/planos/busca-nome
GET    /api/planos/busca-valor
GET    /api/planos/busca-descricao
GET    /api/planos/busca-tipo
POST   /api/planos
PUT    /api/planos/{id}
DELETE /api/planos/{id}
```

---

## 📝 Matrículas

```http
GET    /api/matriculas
GET    /api/matriculas/me
GET    /api/matriculas/{id}
POST   /api/matriculas
PUT    /api/matriculas/{idMatricula}/plano/{idPlano}
POST   /api/matriculas/{id}/cancelamento
POST   /api/matriculas/{id}/reativacao
```

* `GET /api/matriculas/me`: retorna a matrícula do aluno logado. Quando há cobrança pendente, inclui o Pix (`pagamentoId`, `pixCopiaECola`, `qrCodeBase64`).
* `POST /api/matriculas`: cria a matrícula em `AGUARDANDO_PRIMEIRO_PAGAMENTO` e já retorna o primeiro Pix. Body: `{ "planoId": 1, "alunoId": 3, "diaVencimento": 10 }`. O `alunoId` é opcional (se omitido, usa o aluno logado) e o `diaVencimento` é obrigatório (1, 5, 10, 15, 20 ou 25). Retorna erro 400 se o aluno já tiver matrícula em andamento.
* `PUT .../plano/{idPlano}`: **agenda** a troca de plano para o próximo vencimento (só com a mensalidade em dia).
* `POST .../cancelamento`: cancela a assinatura; o acesso continua até o próximo vencimento.
* `POST .../reativacao`: reativa matrícula `INATIVA` e retorna um novo Pix.

---

## 💰 Pagamentos & Webhooks

```http
POST   /api/webhooks/mercadopago
```

---

## 📋 Treinos

```http
GET    /api/treinos
GET    /api/treinos/contador
GET    /api/treinos/{id}
GET    /api/treinos/ativos
GET    /api/treinos/inativos
GET    /api/treinos/aluno/{id}/historico
GET    /api/treinos/me
GET    /api/treinos/me/historico
GET    /api/treinos/busca-nome
GET    /api/treinos/personal/{personalId}
GET    /api/treinos/aluno/{alunoId}
POST   /api/treinos
PUT    /api/treinos/{id}
PATCH  /api/treinos/{id}/status
PATCH  /api/treinos/{id}/reatribuir-personal
DELETE /api/treinos/{id}
```

---

## 📋 Execuções de treinos

```http
POST    /api/execucoes/iniciar/{treinoId}
```

### Regra de Segurança dos Treinos

```text
SUPER_ADMIN -> acesso total
ADMIN       -> acesso total
PERSONAL    -> apenas treinos criados por ele
ALUNO       -> apenas consulta
```

---

## 💪 Exercícios

```http
GET    /api/exercicios
GET    /api/exercicios/{id}
GET    /api/exercicios/busca-nome
GET    /api/exercicios/grupo-muscular
POST   /api/exercicios
PUT    /api/exercicios/{id}
DELETE /api/exercicios/{id}
```

---

## 🏋️ Itens de Treino

```http
GET    /api/itens-treino
GET    /api/itens-treino/{id}
GET    /api/itens-treino/treino/{treinoId}
GET    /api/itens-treino/exercicio/{exercicioId}
PUT    /api/itens-treino/{id}
DELETE /api/itens-treino/{id}
```