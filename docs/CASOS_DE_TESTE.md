# Casos de verificação funcional

Os testes foram realizados com dados fictícios, verificando os principais requisitos funcionais do sistema de locação de veículos.

| ID | Cenário | Procedimento / dados utilizados | Resultado esperado | Resultado observado | Situação |
|---|---|---|---|---|---|
| CT01 | Cadastrar veículo com placa inédita | Cadastrar um veículo com placa ainda não utilizada. | Cadastro aceito. | Veículo cadastrado com sucesso. | **APROVADO** |
| CT02 | Cadastrar dois veículos com mesma placa | Cadastrar um veículo e tentar cadastrar outro utilizando a mesma placa. | Segunda tentativa recusada. | O sistema bloqueou o cadastro da placa duplicada. | **APROVADO** |
| CT03 | Locar carro por 2 dias com diária de R$ 100 | Registrar a locação de um carro por 2 dias, com diária de R$ 100. | Total de R$ 240. | Valor calculado corretamente: R$ 240,00. | **APROVADO** |
| CT04 | Locar motocicleta por 7 dias com diária de R$ 100 | Registrar a locação de uma motocicleta por 7 dias, com diária de R$ 100. | Total de R$ 630. | Valor calculado corretamente: R$ 630,00, com desconto de 10%. | **APROVADO** |
| CT05 | Locar veículo já indisponível | Tentar registrar uma locação utilizando um veículo que já está indisponível. | Operação recusada e estado preservado. | O sistema bloqueou a tentativa de locação. | **APROVADO** |
| CT06 | Informar 0 dias para locação | Tentar registrar uma locação com duração de 0 dias. | Operação recusada com mensagem clara. | O sistema bloqueou a locação com quantidade de dias igual a zero. | **APROVADO** |
| CT07 | Devolver veículo de locação ativa | Registrar uma locação e realizar sua devolução. | Locação encerrada e veículo disponível. | Devolução realizada com sucesso e veículo liberado. | **APROVADO** |
| CT08 | Devolver veículo sem locação ativa | Tentar devolver uma locação inexistente ou realizar uma segunda devolução. | Operação recusada. | O sistema bloqueou a devolução de locação inexistente e a segunda devolução. | **APROVADO** |
| CT09 | Reiniciar aplicativo após cadastrar dados (bônus JDBC) | Cadastrar dados no banco SQLite, encerrar o aplicativo e executá-lo novamente para verificar a recuperação dos registros. | Dados persistidos recuperados. | A conexão, as tabelas e as operações dos DAOs foram testadas, mas a recuperação após reiniciar o aplicativo ainda não foi verificada. | **PENDENTE** |

**Observação:** os valores indicados em CT03 e CT04 são dados fictícios de teste que aplicam as fórmulas do enunciado.

## Resultado geral

- Testes funcionais CT01 a CT08: **8 aprovados**.
- Teste CT09: **pendente**.
- Testes gerais dos requisitos funcionais: **30 aprovados e 0 reprovados**.
- Testes específicos do banco SQLite: **14 aprovados e 0 reprovados**.

Os resultados acima correspondem às execuções realizadas durante a validação do sistema. O CT09 permanece pendente porque ainda não foi realizada a verificação específica da persistência dos dados após reiniciar o aplicativo.
