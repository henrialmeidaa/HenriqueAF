# Revisão de Código - Atividade

## O que foi feito

- Adicionado comentários no código explicando o que cada parte faz
- Arrumados pontos básicos, como fechar ResultSet, Statement e Connection
- Mantida a estrutura original do código o máximo possível, só ajustando o necessário
- Foram implementadas verificações simples para evitar NullPointer
- Adicionadas mensagens de erro mais claras para ajudar no entendimento

## Problemas encontrados no código original

- Não existia fechamento de conexão nenhuma
- SQL concatenado diretamente, o que é inseguro
- Variáveis com nomes muito genéricos
- Falta de tratamento adequado de exceções
- Alto risco de NullPointerException
- Código sem nenhum comentário explicando o fluxo
- Não havia qualquer estrutura de organização ou boas práticas

## Grafo de fluxo

<img width="362" height="445" alt="image" src="https://github.com/user-attachments/assets/56bf6538-7cfd-472a-9445-1b7bf540c612" />


(1) Início  
     |  
(2) Montagem do SQL  
     |  
(3) Conexão com o BD  
     |  
(4) Execução da query  
     |-----------------------------|  
     |                             |  
   Sucesso                      Erro/Exceção  
     |                             |  
(5) rs.next()?                 return false  
     |  
     |------------|  
     |            |  
   true         false  
     |            |  
(6) result=true   return false  
     |  
 return true

## Complexidade ciclomática

O método tem 2 pontos de decisão:

- if (rs.next())
- possibilidade de cair no bloco catch

Cálculo:

M = decisões + 1  
M = 2 + 1  
M = 3  

## Caminhos básicos

1. Login válido  
   1 → 2 → 3 → 4 → 5(true) → 6 → return true

2. Login inválido  
   1 → 2 → 3 → 4 → 5(false) → return false

3. Erro durante execução  
   1 → 2 → 3 → 4(erro) → return false


