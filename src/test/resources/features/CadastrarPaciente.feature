# language: pt
Funcionalidade: Cadastro de Paciente

  Como um usuário externo da api
  Eu quero cadastrar um novo paciente
  Para que eu possa manter um registro dos pacientes

  Cenário: Cadastrar um paciente com sucesso
    Dado que eu possuo os seguintes dados do paciente:
      | nome           | email              | cpf          |
      | Pedro Henrique | pedro.ph@gmail.com | 12345678910  |
    Quando eu faço uma requisição POST para cadastrar o paciente
    Então a resposta deve ter o status code 201
    E a resposta deve conter o nome "Pedro Henrique"
    E o paciente deve estar salvo no banco de dados


  Cenário: Deve falhar ao tentar cadastrar um paciente com CPF já cadastrado
    Dado que já existe um paciente cadastrado com o CPF "12345678911"
    Quando eu tento cadastrar um novo paciente com o CPF "12345678911"
    Então a resposta deve ter o status code de 409
    E o corpo da resposta deve conter a mensagem "CPF já cadastrado"


