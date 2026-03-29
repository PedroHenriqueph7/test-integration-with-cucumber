# language: pt

Funcionalidade: Atualizar email do Paciente

  Usuario solicita funcionario da clinica
  a alteração do seu email para que
  as informações de exames/consulta cheguem no seu novo email

  Cenário: Atualizar email com sucesso com dados corretos
    Dado que ja existe um paciente com esse email cadastrado no sistema:
      | nome           | email              | cpf          |
      | PH             | pedro.ph@gmail.com | 12345678910  |
    Quando o funcionario realiza uma solicitacao PATCH para atualizacao do email
    Entao a resposta deve conter o status code 200
    E o retorno da requisicao deve conter a mensagem esperada "Email atualizado com sucesso"
    E garantir que alteracao foi feita no banco de dados