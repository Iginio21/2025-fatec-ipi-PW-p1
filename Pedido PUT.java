PUT http://localhost:8080/api/pedidos/1
Content-Type: application/json

{
  "clienteEmail": "novoemail@teste.com",
  "itens": [
    { "produto": "Teclado", "quantidade": 1 }
  ]
}
