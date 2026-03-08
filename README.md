# Trabalho 1 - Geração de Código Assistida (Pokédex Virtual)

**Disciplina:** Desenvolvimento de Aplicações Móveis (DAM)
**Aluno:** Martim Machado Ramos
**Data:** 7 de março de 2026
**URL do Repositório:** https://github.com/martimramos32/VirtualPokedex

## 1. Introdução
O objetivo desta fase do trabalho foi explorar a criação autónoma de código usando Inteligência Artificial. A missão foi criar uma aplicação nova do zero, uma "Pokédex Virtual", com a ajuda de ferramentas inteligentes.

## 2. Visão Geral do Sistema
A aplicação mostra uma grelha inicial com as fotografias e nomes dos 150 Pokémon originais. Ao tocar num deles, o utilizador vai para um segundo ecrã que mostra o peso, a altura e os tipos (Fogo, Água, etc.). A aplicação vai buscar estes dados em tempo real à internet.

## 3. Arquitetura e Desenho
A aplicação foi construída em Kotlin, usando o sistema visual tradicional (XML) e o Material Design 3. Usa uma ferramenta (Retrofit) para ir buscar a informação ao site público "PokeAPI" e outra ferramenta para carregar as imagens rapidamente (Coil).

## 4. Implementação
O código foi todo gerado pelo Google Antigravity. Para evitar erros na criação, dei instruções rigorosas para que o projeto fosse compatível com a minha versão do Java (versão 25) e usasse uma versão recente do motor de construção (Gradle).

## 5. Testes e Validação
A aplicação foi testada tanto no emulador embutido no Android Studio como no meu telemóvel físico (Xiaomi) para garantir que conseguia deslizar a lista (scroll) e que tudo funcionava de forma rápida e correta.

## 6. Instruções de Utilização
Abre o projeto no Android Studio, confirma que tens o Java compatível configurado, e corre a aplicação. É obrigatório teres o telemóvel ligado à internet para que os dados e as imagens consigam carregar.

# Secções de Engenharia de Software Autónomo

## 7. Estratégia de Comandos (Prompting)
Usei uma estratégia de comandos diretos com o Google Antigravity. O meu texto foi muito estruturado e dividido em: Contexto, Objetivo, Restrições, Plano e Verificação. O comando teve de ser ajustado para ser mais rigoroso com as versões do Java após o programa ter falhado inicialmente.

## 8. Fluxo de Trabalho do Agente Autónomo
Coloquei o agente em "Planning Mode". Primeiro, ele escreveu um plano de como ia fazer a aplicação. Após eu aprovar o plano, ele começou a sugerir os comandos para criar os ficheiros e escrever o código. Eu limitei-me a supervisionar e a aceitar os comandos corretos.

## 9. Verificação do Código Gerado por IA
Verifiquei o código testando-o no meu telemóvel real. Quando a IA tentou usar um motor antigo (Gradle) que chocou com o meu Java 25 e deu erro ("major version 69"), intervi imediatamente, parei o processo e corrigi as instruções para forçar as configurações certas.

## 10. Contribuição Humana vs IA
A IA escreveu 100% do código e criou as pastas todas. A minha parte (Humana) focou-se no desenho da ideia, na escrita correta das instruções, na resolução do conflito do Java e nos testes finais no telemóvel.

## 11. Uso Ético e Responsável
Como usei uma base de dados totalmente pública e gratuita (PokeAPI), garanti que nenhuma informação privada ou palavra-passe fosse partilhada com a Inteligência Artificial.

# Processo de Desenvolvimento

## 12. Controlo de Versões e Histórico
Neste projeto, devido a algumas dúvidas quanto à criação de um possível repositório (que é o caso deste em questão) todas as alterações realizadas ao longo do projeto ficaram guardadas localmente no disco do meu computador. Mais tarde quando percebi realmente que era necessário criar um repositório para este projeto já tinha feito todas as alterações ao projeto, por isso a existência de um único "commit" dado.

## 13. Dificuldades e Aprendizagens
A maior dor de cabeça foram as configurações do computador. A IA tentou construir o projeto com ferramentas antigas que não funcionavam com o meu Java moderno. Aprendi que é preciso dar instruções muito estritas e exatas sobre as versões que a máquina deve usar.

## 14. Melhorias Futuras
Seria excelente adicionar uma barra de pesquisa para encontrar um Pokémon pelo nome, ou fazer com que a aplicação guardasse os dados para funcionar sem ligação à internet.

## 15. Declaração de Uso de IA (Obrigatório)
Usei a ferramenta Google Antigravity para gerar todo o código deste projeto através de instruções de texto. Usei também um LLM como assistente para ser como explicador para me ajudar a resolver os erros do Java e a preparar estes relatórios. Sou o responsável final pelo conteúdo apresentado.