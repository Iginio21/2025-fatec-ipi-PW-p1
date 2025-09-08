POST http://localhost:8080/api/pedidos
Content-Type: application/json

{
  "clienteEmail": "cliente@teste.com",
  "itens": [
    { "produto": "Notebook", "quantidade": 1 },
    { "produto": "Mouse", "quantidade": 2 }
  ]
}
