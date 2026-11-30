# Deploy SafeRoute na AWS (Learner Lab) — roteiro pra apresentação de 03/12

Objetivo: configurar tudo esse fim de semana, deixar a VM num estado em que, no
dia da apresentação, o único passo é iniciar o Lab e ligar a instância.

Resumo da arquitetura: 1 EC2, Docker Compose com 2 containers (Postgres + API
Spring Boot), IP fixo via Elastic IP, containers sobem sozinhos quando a
instância liga (`restart: unless-stopped` + Docker habilitado no boot).

---

## 0. Antes de começar

- O build do Dockerfile compila os 3 módulos Maven (`commons`, `persistence`,
  `api`) dentro do próprio Docker — a VM só precisa ter Docker instalado, não
  precisa de Java nem Maven.
- Repo já é público (`github.com/MatheusGomeesDev/Safe-Route-API`), então dá
  pra clonar direto na instância em vez de copiar arquivo por arquivo.
- Confirma no console do Learner Lab se a região é `us-east-1` (padrão) e
  quais tipos de instância aparecem disponíveis pra você.

## 1. Subir a instância (fazer esse FDS)

1. No AWS Academy, **Start Lab** → abre o console AWS.
2. EC2 → Launch Instance:
   - AMI: **Ubuntu Server 22.04 LTS** (ou 24.04, o que estiver disponível)
   - Tipo: **t3.small** no mínimo (o build do Maven pesa; se travar/ficar
     lento, troca pra **t3.medium**)
   - Key pair: cria uma nova, guarda o `.pem`
   - Security Group: libera
     - porta **22** (SSH) — origem "Meu IP"
     - porta **8080** (API) — origem "Anywhere" (0.0.0.0/0), é o que o app
       vai chamar
   - Storage: 16GB já é suficiente
3. Espera a instância ficar "running" e anota o IP público por enquanto
   (vai trocar depois do Elastic IP, mas serve pro primeiro acesso).

## 2. Instalar Docker na instância

```bash
ssh -i sua-chave.pem ubuntu@<IP_PUBLICO>

sudo apt-get update
sudo apt-get install -y docker.io docker-compose-plugin git
sudo systemctl enable --now docker
sudo usermod -aG docker ubuntu
# desloga e loga de novo (ou `newgrp docker`) pra não precisar de sudo no docker
```

## 3. Clonar o repo e configurar o ambiente

```bash
git clone https://github.com/MatheusGomeesDev/Safe-Route-API.git
cd Safe-Route-API

cp .env.example .env
nano .env   # preenche DB_PASSWORD e JWT_SECRET com valores reais
```

## 4. Subir os containers

```bash
docker compose up -d --build
```

A primeira vez demora alguns minutos (baixa imagens + compila o Maven). No
final, confirma que os dois containers estão de pé:

```bash
docker compose ps
```

Teste rápido (de dentro da própria VM):

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" -d '{}'
```

Se vier uma resposta HTTP (mesmo que erro 400, tipo "credenciais inválidas"),
a API está de pé e respondendo — só não existe o usuário ainda. Connection
refused/timeout é que indica problema real.

## 5. Elastic IP (pra não mudar o endereço nunca mais)

No console: **EC2 → Network & Security → Elastic IPs → Allocate Elastic IP
address** → depois **Actions → Associate Elastic IP address** → escolhe a sua
instância.

Anota esse IP. Ele é fixo enquanto o Elastic IP continuar associado à
instância — mesmo parando/ligando a VM entre sessões do Lab, o endereço não
muda.

> Se a conta do Learner Lab não deixar alocar Elastic IP (permissão restrita),
> o plano B é só reanotar o IP público novo toda vez que a instância subir e
> atualizar o app antes de apresentar — mais um passo manual, mas funciona.

## 6. Apontar o app Flutter pra VM

O endereço da API entra na hora do build, sem mexer no código:

```powershell
flutter build apk --release --dart-define=API_BASE_URL=http://SEU_ELASTIC_IP:8080/api
```

Faz isso **uma vez**, esse FDS, testando com o celular de verdade batendo na
API na nuvem.

## 6.1 Dados da demonstração

Na primeira subida o banco já vem com o seed da apresentação
(`db_seed/seed_apresentacao.sql`, contas e cenários no `db_seed/README.md`).
Para "resetar" a demo (por exemplo, na manhã da apresentação, para o SOS
aberto e as trilhas em andamento ficarem com horário de hoje):

```bash
cd Safe-Route-API
docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql
```

Banco e API rodam no fuso `America/Sao_Paulo` (definido no compose). Sem isso
os horários saem 3h adiantados no app.

## 7. Testar o ciclo completo (crítico — faz isso esse FDS, não no dia)

1. Para a instância (EC2 → Stop instance).
2. Espera 1 minuto, inicia de novo (Start instance).
3. Espera ela ficar "running", dá o `curl` do passo 4 de novo (mesmo IP,
   graças ao Elastic IP).
4. Confirma que os containers voltaram sozinhos:
   ```bash
   ssh -i sua-chave.pem ubuntu@<ELASTIC_IP> "docker compose -C Safe-Route-API ps"
   ```
   (ou `cd Safe-Route-API && docker compose ps` depois de conectar)
5. Abre o app e testa um fluxo completo (login, ativar atividade, etc).

Se isso funcionar sem você digitar nenhum comando de deploy de novo, está
pronto pro dia 03/12.

## 8. Checklist do dia da apresentação

1. **Start Lab** no AWS Academy (abre a janela de 4h).
2. EC2 console → se a instância estiver parada, **Start instance**. Espera
   ficar "running" (~1 min).
3. Containers sobem sozinhos (restart policy + Docker habilitado no boot).
   Se quiser confirmar, um `curl` rápido do passo 4.
4. Abre o app — já está apontando pro Elastic IP, não precisa mexer em nada.
5. No fim: **não precisa desligar nada às pressas**; o Lab encerra sozinho
   quando acabar as 4h, ou você pode terminar antes em "End Lab".

## Custo

Mesmo deixando `t3.medium` ligado direto durante as 4h do Lab, o gasto fica
em centavos (bem abaixo do crédito de $50). O cuidado real aqui é de tempo e
configuração, não de dinheiro.
