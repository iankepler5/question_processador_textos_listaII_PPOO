# Uso de IA (Claude) — Processador de Textos / Template Method

Conforme exigido na lista, a IA foi usada para gerar um **passo a passo** da solução.
Cada passo sugerido corresponde a um commit neste repositório.

## Prompt 1
> (anexado o PDF da Lista Avaliativa II) "trabalho de padroes de projeto"

Resposta da IA: passo a passo com 6 etapas (código original → classe abstrata com
método-template → remover `static` → etapas comuns → refatorar subclasses → demonstração).

## Prompt 2
> "ainda nao fiz nenhuma questão / vc pode usar meu not pra fazer"

A IA implementou cada etapa do passo a passo em um commit separado.

## Ajustes sobre a sugestão da IA
Cada ajuste está explicado na mensagem do commit correspondente e em comentários no código:
- **`static` removido:** método estático não pode ser sobrescrito, então o padrão não funcionaria com o código original.
- **Entrada nula:** vira texto vazio em vez de `NullPointerException`.
- **Conversão sem efeito colateral:** gera um vetor novo em vez de alterar o recebido.
- **Demonstração:** usa os dois processadores pelo tipo abstrato no mesmo laço.
