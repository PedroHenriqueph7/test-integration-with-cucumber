# language: pt

Funcionalidade: Buscar usuario

  Como Funcionario do consultorio
  Eu quero buscar as informação de usuarios
  Para determinado fim

  Cenário: Deve lancar a exception de pessoa nao encontrada
  Quando eu tentar buscar um paciente por um id invalido 4
  Então verifico se retorno o status recomendado 404
  E a resposta deve conter a mensagem "Pessoa não encontrada!!"
