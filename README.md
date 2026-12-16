# Sistema de Controle de Estacionamento (Java)

Sistema de console para controlar um estacionamento de 10 vagas: cadastro de veículos, entrada, saída com cobrança e relatórios.

## Como executar (JDK 17+)
```bash
javac -d out $(find src -name "*.java")
java -cp out estacionamento.Main
```
Windows (PowerShell):
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dstdout.encoding=UTF-8 -cp out estacionamento.Main
```

## Funcionalidades
- **Veículos**: cadastrar, listar, editar e excluir (Carro ou Moto).
- **Entrada**: ocupa a primeira vaga livre.
- **Saída**: calcula a tarifa e mostra o recibo. Dá para informar os minutos de permanência para simular; com Enter, usa o tempo real.
- **Relatórios**: situação das vagas, recibos emitidos e faturamento total.

## Tarifa
- Até 15 minutos: grátis.
- Depois: R$ 5,00 por hora iniciada × fator (Carro 1,0 · Moto 0,5).

## Estrutura
```
estacionamento
├── Main.java               menu do console
├── Estacionamento.java     regras de negócio e coleções
├── excecao/EstacionamentoException.java
└── modelo/
    ├── Tarifavel.java      interface
    ├── Veiculo.java        classe abstrata
    ├── Carro.java / Moto.java
    ├── Vaga.java
    └── Recibo.java         record
```

## Conceitos de POO
- **Encapsulamento**: atributos privados, getters/setters com validação.
- **Herança e polimorfismo**: `Carro` e `Moto` herdam de `Veiculo` e implementam `getFator()` e `getTipo()` de formas diferentes.
- **Interface**: `Tarifavel` (com método `default`).
- **Record**: `Recibo`.
- **Coleções**: `HashMap` (veículos por placa) e `ArrayList` (vagas e recibos).
- **Exceções**: `EstacionamentoException` (placa inválida, veículo duplicado, lotado etc.).
- **Validação**: placa (formato antigo e Mercosul) e campos obrigatórios.

## Diagrama de classes
Arquivo `diagrama-classes.mermaid` (renderiza no GitHub, no VS Code ou em mermaid.live).
