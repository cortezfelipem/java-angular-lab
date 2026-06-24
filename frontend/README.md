# Frontend

Angular 22 com standalone components, signals, rotas lazy, `inject()`, Reactive Forms e templates com `@if`, `@for` e `@switch`.

## Rodar

Angular 22 exige Node `>=22.22.3`, `>=24.15.0` ou `>=26.0.0`.

```powershell
npm install
npm start
```

Abra `http://localhost:4200`.

## Onde estudar

- `src/app/app.routes.ts`: lazy loading com `loadComponent`.
- `src/app/shared/api.service.ts`: `HttpClient` moderno com `inject()`.
- `src/app/features/users`: signals, computed, effect e Reactive Forms.
- `src/app/features/products`: `@switch` e computed.
- `src/app/features/orders`: formulario simples chamando o backend.
