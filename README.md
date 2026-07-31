# Sistema de Notificação em Java 

Projeto de estudo em Java aplicando **interfaces**, **inversão de controle** e **injeção de dependência**.

##  Objetivo

Notificar um usuário por **E-mail**, **SMS** ou **WhatsApp**, sem que a classe `UsuarioService` precise saber qual canal está sendo usado.

##  Conceitos aplicados

- **Interface (`Notificador`)**: contrato comum com o método `enviarMensagem`.
- **Polimorfismo**: `EmailNotificador`, `SmsNotificador` e `WhatsappNotificador` implementam esse contrato de formas diferentes.
- **Injeção de Dependência via construtor**: o notificador é passado de fora para dentro de `UsuarioService`, deixando o código desacoplado.

##  Estrutura do projeto

```
src/
├── Notificador.java
├── EmailNotificador.java
├── SmsNotificador.java
├── WhatsappNotificador.java
├── UsuarioService.java
└── Main.java
```

##  Exemplo de uso

```java
new UsuarioService(new EmailNotificador()).registrar("Vinicius");
new UsuarioService(new SmsNotificador()).registrar("Juliana");
new UsuarioService(new WhatsappNotificador()).registrar("Tania");
```

### Saída esperada (exemplo)

```
Usuário Vinicius registrado.
Email enviado com sucesso seja muito bem-vindo(a) Vinicius!

Usuário Juliana registrado.
SMS: bem-vindo(a) Juliana!

Usuário Tania registrado.
WhatsApp: bem-vindo(a) Tania!
```

##  Como executar

```bash
javac *.java
java Main
```

---

*Projeto desenvolvido como exercício prático de estudo em Java.*
