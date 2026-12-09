# Java Backend Studies

Repositório criado para organizar meus estudos de Java com base no curso Maratona Java do DevDojo.

O projeto contém exemplos práticos, anotações e módulos organizados com foco em aprendizado contínuo, prática e revisão futura.

---

## Objetivos

- Praticar fundamentos do Java e conceitos de backend.
- Organizar os estudos por módulos e assuntos.
- Manter um repositório estruturado para futuras revisões.
- Documentar os conceitos aprendidos durante o curso.

---

## Estrutura do Projeto

O projeto utiliza a estrutura padrão do Maven, separando o código-fonte, os recursos da aplicação e os arquivos auxiliares utilizados nos exemplos.

```text
java-backend-studies/
├── Files/
│   └── com/leonardobarbosa/
│       ├── serialized/
│       └── txt_files/
│
├── src/
│   ├── main/
│   │    ├── java/
│   │    │   └── com/leonardobarbosa/javastudy/
│   │    │       ├── exceptions/
│   │    │       │   ├── custom/
│   │    │       │   ├── flow/
│   │    │       │   ├── throwing/
│   │    │       │   └── types/
│   │    │       │       ├── checked/
│   │    │       │       ├── error/
│   │    │       │       └── unchecked/
│   │    │       │
│   │    │       ├── fundamentals/
│   │    │       │   ├── arrays/
│   │    │       │   ├── conditionals/
│   │    │       │   └── loops/
│   │    │       │
│   │    │       ├── generics/
│   │    │       │   ├── classes/
│   │    │       │   ├── intro/
│   │    │       │   ├── methods/
│   │    │       │   └── wildcard/
│   │    │       │
│   │    │       ├── innerclasses/
│   │    │       │   ├── anonymous/
│   │    │       │   ├── intro/
│   │    │       │   ├── local/
│   │    │       │   └── staticnested/
│   │    │       │
│   │    │       ├── jdbc/
│   │    │       │   ├── connection/
│   │    │       │   ├── crud/
│   │    │       │   │   ├── connection/
│   │    │       │   │   ├── domain/
│   │    │       │   │   ├── repository/
│   │    │       │   │   ├── service/
│   │    │       │   │   └── test/
│   │    │       │   ├── domain/
│   │    │       │   ├── listener/
│   │    │       │   ├── repository/
│   │    │       │   ├── service/
│   │    │       │   └── test/
│   │    │       │
│   │    │       ├── junit/
│   │    │       │   ├── domain/
│   │    │       │   ├── patternmatching/
│   │    │       │   │   └── domain/
│   │    │       │   └── service/
│   │    │       │
│   │    │       ├── lambdas/
│   │    │       │   ├── behavior/
│   │    │       │   ├── consumer/
│   │    │       │   ├── function/
│   │    │       │   └── predicate/
│   │    │       │
│   │    │       ├── methodreference/
│   │    │       │   ├── constructor/
│   │    │       │   ├── instancemethod/
│   │    │       │   └── staticmethod/
│   │    │       │
│   │    │       ├── oop/
│   │    │       │   ├── abstraction/
│   │    │       │   ├── association/
│   │    │       │   ├── classes/
│   │    │       │   ├── constructors/
│   │    │       │   ├── enums/
│   │    │       │   ├── finalmodifier/
│   │    │       │   ├── inheritance/
│   │    │       │   ├── initialization/
│   │    │       │   ├── interfaces/
│   │    │       │   ├── methods/
│   │    │       │   ├── overriding/
│   │    │       │   ├── polymorphism/
│   │    │       │   └── staticmodifier/
│   │    │       │
│   │    │       ├── patterns/
│   │    │       │   ├── builder/
│   │    │       │   ├── dto/
│   │    │       │   ├── factory/
│   │    │       │   └── singleton/
│   │    │       │       ├── eager/
│   │    │       │       ├── enumeration/
│   │    │       │       └── lazy/
│   │    │       │
│   │    │       ├── threads/
│   │    │       │   ├── intro/
│   │    │       │   ├── priority/
│   │    │       │   ├── states/
│   │    │       │   ├── synchronization/
│   │    │       │   └── yieldjoin/
│   │    │       │
│   │    │       └── utils/
│   │    │           ├── collections/
│   │    │           ├── concurrency/
│   │    │           ├── date/
│   │    │           ├── io/
│   │    │           ├── nio/
│   │    │           ├── optional/
│   │    │           ├── resourcebundle/
│   │    │           ├── serialization/
│   │    │           ├── streams/
│   │    │           ├── string/
│   │    │           └── wrappers/
│   │    │
│   │    └── resources/
│   │        ├── log4j2.xml
│   │        ├── messages.properties
│   │        ├── messages_en_US.properties
│   │        └── messages_pt_BR.properties
│   │
│   └── test/
│      └── java/
│          └── com/
│              └── leonardobarbosa/
│                  └── javastudy/
│                      └── junit/
│                          ├── domain
│                          │   └── PersonRecordTest.java 
│                          ├── patternmatching/
│                          │   └── domain/
│                          │      └── DeveloperTest.java
│                          └── service/
│                              └── PersonServiceTest.java
│
├── .gitignore
├── pom.xml
├── README.md
└── file.txt
```

---

## Organização dos Módulos

Os pacotes são organizados por assunto, mantendo os exemplos relacionados agrupados em seus respectivos módulos.

Cada módulo pode conter:

- Exemplos práticos organizados em classes e subpacotes.
- Pacotes separados por assunto ou responsabilidade.
- Arquivo README com explicações e anotações.
- Estrutura organizada para facilitar consultas e revisões.

---

## Tecnologias

- Java 21
- Maven
- JDBC
- MySQL Connector/J
- Lombok
- Log4j2
- IntelliJ IDEA
- Git
- GitHub
- JUnit 6

---

## Referência

Este repositório segue a estrutura de estudos do curso Maratona Java do DevDojo.

Além dos exemplos apresentados no curso, o projeto também contém exercícios, anotações e implementações adicionais desenvolvidas durante os estudos e revisões dos conteúdos.