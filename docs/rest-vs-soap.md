# REST vs SOAP

REST costuma expor recursos com URLs e verbos HTTP:

- `GET /api/users`
- `POST /api/orders`
- `DELETE /api/products/{id}`

SOAP costuma usar XML envelopado, contratos formais como WSDL e operacoes mais rigidas.

Use REST quando voce quer APIs simples, leves e comuns em frontends/web/mobile.
Use SOAP quando existe contrato legado, forte padronizacao XML ou integracao corporativa antiga.

Neste projeto:

- REST: controllers em `controller/`.
- SOAP fake: `soap/FakeSoapPaymentController.java`.
