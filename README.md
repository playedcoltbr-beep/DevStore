# DevStore — Sistema de Gestão de Estoque e Vendas

## 1. Descrição do Projeto

O DevStore é um sistema de gestão de estoque e vendas desenvolvido em Java para a disciplina de Programação Orientada a Objetos. O projeto tem como objetivo aplicar conceitos de orientação a objetos, gerenciamento de produtos, organização de estoque e persistência de dados.

## 2. Desenvolvedor

- **Nome:** Paulo Estevão Dias de Brito
- **Matrícula:** 17038
- **Curso:** Análise e Desenvolvimento de Sistemas
- **Instituição:** UNIFANAP

## 3. Funcionalidades

- Cadastro de produtos do tipo Vestuário e Eletrônico.
- Busca de produtos por código.
- Listagem de produtos cadastrados.
- Remoção de produtos.
- Ordenação por preço e nome.
- Alocação de produtos em um galpão utilizando matriz 16x4.
- Exibição do mapa de armazenamento.
- Cálculo de preço final com desconto promocional ou imposto.
- Aplicação de cupom de desconto.
- Geração de nota fiscal por meio de método.
- Validação de códigos e estoque por meio de exceções personalizadas.
- Persistência dos dados em arquivo.
- Recuperação automática dos produtos e das posições de armazenamento.

## 4. Tecnologias Utilizadas

- Java
- Visual Studio Code
- Programação Orientada a Objetos

## 5. Conceitos de Programação Aplicados

- Classes e objetos.
- Encapsulamento.
- Herança.
- Polimorfismo.
- Classes abstratas.
- Interfaces.
- ArrayList.
- Matrizes.
- Algoritmos de ordenação.
- Exceções personalizadas.
- Manipulação de arquivos.

## 6. Desenvolvimento por Módulos

- **Módulo 1:** Cadastro de produtos, herança e busca por código.
- **Módulo 2:** Gerenciamento de armazenamento por meio de matriz bidimensional.
- **Módulo 3:** Ordenação de produtos utilizando Bubble Sort e Selection Sort.
- **Módulo 4:** Sobrescrita de métodos, polimorfismo e downcasting.
- **Módulo 5:** Classe abstrata Produto e implementação de interfaces.
- **Módulo 6:** Gerenciamento de produtos utilizando ArrayList, incluindo cadastro, busca, remoção e ordenação.
- **Módulo 7:** Implementação de exceções personalizadas para validação e controle.
- **Módulo 8:** Persistência e recuperação dos dados por meio de arquivos.
- **Módulo 9:** Integração dos módulos, testes funcionais e documentação.

## 7. Organização do Projeto

- `model`: classes de produtos e galpão.
- `interfaces`: interfaces do sistema.
- `service`: gerenciamento do estoque.
- `repository`: persistência e recuperação dos dados.
- `exception`: exceções personalizadas.
- `main`: classe principal do sistema.
- `dados`: arquivos de armazenamento.

## 8. Como Executar

1. Instale o Java e o Visual Studio Code.
2. Instale a extensão Extension Pack for Java no Visual Studio Code.
3. Abra a pasta do projeto no Visual Studio Code.
4. Acesse `src/br/com/devstore/main`.
5. Abra a classe `PrincipalDevStore.java`.
6. Execute o método `main` utilizando o botão Run do Visual Studio Code.

Os dados cadastrados são armazenados em arquivo e recuperados automaticamente na inicialização do sistema.


## 9. Evidências de Funcionamento

As capturas de tela abaixo demonstram as funcionalidades implementadas e os testes realizados no sistema.

### Menu Principal
![Menu Principal](screenshots/menu_principal.png)

### Listagem de Produtos
![Listagem de Produtos](screenshots/listagem_produtos.png)

### Ordenação por Preço
![Ordenação por Preço](screenshots/ordenacao_preco.png)

### Mapa do Galpão
![Mapa do Galpão](screenshots/mapa_galpao.png)

### Persistência do Galpão
![Persistência do Galpão](screenshots/persistencia_galpao.png)

## 10. Considerações Finais

O projeto DevStore possibilitou a aplicação prática dos conceitos de Programação Orientada a Objetos em Java, incluindo herança, encapsulamento, polimorfismo, abstração, interfaces, estruturas de dados, exceções e persistência de dados.

Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos.
