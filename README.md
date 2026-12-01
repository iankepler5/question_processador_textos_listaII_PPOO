# Processador de Textos — Padrão Template Method

`TudoMaiuscula` e `TudoMinuscula` repetiam o mesmo algoritmo: extrair caracteres → converter → juntar.
A classe abstrata `ProcessadorTexto` define esse algoritmo no método-template `processar()` (que é `final`).
Extrair e juntar ficam na classe base; cada subclasse implementa só `converterCaracteres()`.

## Executar
```
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
