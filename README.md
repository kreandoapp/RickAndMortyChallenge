# 🛸 Rick and Morty Challenge
![Rick and Morty](https://cdn.hobbyconsolas.com/sites/navi.axelspringer.es/public/media/image/2016/10/rick-morty-critica.jpg)
Una aplicación Android construida con **Jetpack Compose**, que consume la API pública de **Rick and Morty** para mostrar personajes con paginación, búsqueda y navegación a detalle.

---

## ✨ Características

- 🔍 **Búsqueda de personajes** por nombre.
- 📄 **Paginación** con botones "Anterior" y "Siguiente".
- 🧑‍🚀 **Detalle del personaje** con información completa (origen, especie, estado, imagen, etc).
- ⚡ UI moderna y 100% declarativa usando **Jetpack Compose**.
- 💡 Arquitectura limpia, modular y basada en principios **SOLID**.
- ✅ **Tests unitarios** para ViewModels y casos de uso.
- 🌐 Implementación de **flow**, manejo de estados (`ResultState`), y eventos de UI.

---

## 🧱 Arquitectura

El proyecto sigue la **Clean Architecture**, separando claramente las capas:

```text
|-- data
|   |-- source (remoto)
|   |-- repository
|
|-- domain
|   |-- model
|   |-- use_case
|
|-- ui
|   |-- home
|   |-- detail
|   |-- components
```

- `data`: Contiene la implementación de la API, DTOs, y repositorio.
- `domain`: Define modelos de negocio y casos de uso.
- `ui`: Toda la interfaz gráfica y lógica de presentación con Jetpack Compose.

---

## 🧠 Principios SOLID aplicados

- **S (Single Responsibility)**: Cada clase tiene una única responsabilidad. Por ejemplo, `GetCharactersUseCase` solo se encarga de traer personajes.
- **O (Open/Closed)**: Las clases están abiertas a extensión, pero cerradas a modificación. Por ejemplo, los `UseCase` permiten inyectar repositorios.
- **L (Liskov Substitution)**: Las interfaces como el `CharacterRepository` permiten ser reemplazadas por cualquier implementación.
- **I (Interface Segregation)**: Se exponen interfaces específicas para cada capa.
- **D (Dependency Inversion)**: `ViewModel` y `UseCases` no dependen directamente de `data` sino de abstracciones (`Repository`).

---

## 🧪 Tests

- ✅ `HomeViewModelTest`:
- ✅ `DetailViewModelTest`:
- ✅ `GetCharactersUseCaseTest`:
- ✅ `GetCharacterUseCaseTest`: 
---

## 🧰 Tecnologías usadas

| Herramienta       | Uso principal                          |
|-------------------|----------------------------------------|
| Kotlin            | Lenguaje base                          |
| Jetpack Compose   | UI moderna y declarativa               |
| Hilt              | Inyección de dependencias              |
| Retrofit          | Llamadas a la API                      |
| Flow / Coroutines | Programación reactiva asincrónica     |
| MockK             | Mockeo en tests unitarios              |
| Turbine           | Test de Flows                          |
| Material 3        | Diseño moderno                         |

---

## 🚀 Ejecución del proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/rick-and-morty-challenge.git
cd rick-and-morty-challenge
```

### 2. Abrir en Android Studio

> ✅ **Requisitos**: Android Studio Giraffe o superior, SDK 33+.

---

## 🧑‍💻 Autor

Desarrollado por **[Kreandoapp]**  
📧 [kreandoapp@gmail.com]  
📎 [https://www.linkedin.com/in/matias-diazfrontandroid/]

---

## ⚖️ Licencia

MIT © 2025 - Puedes usar este código libremente mencionando al autor.
