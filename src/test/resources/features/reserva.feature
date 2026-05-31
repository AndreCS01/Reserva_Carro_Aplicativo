# language: pt
Funcionalidade: Reserva de Carro por Aplicativo
  Como passageiro de um aplicativo de transporte,
  Quero reservar um carro informando meu local,
  Para que eu possa me deslocar com comodidade e segurança.

  Cenario: Reserva dentro da area de cobertura
    Dado que o passageiro esta na cidade "Belo Horizonte" e no endereco "Afonso Pena"
    Quando ele solicitar a reserva
    Entao o sistema deve retornar a mensagem "Motorista a caminho"

  Cenario: Reserva fora da area de cobertura
    Dado que o passageiro esta na cidade "Betim" e no endereco "Centro"
    Quando ele solicitar a reserva
    Entao o sistema deve retornar a mensagem "Área fora de cobertura"