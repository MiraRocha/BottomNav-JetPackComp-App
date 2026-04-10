# BottomNavJetPackCompApp

Este projeto é uma aplicação Android desenvolvida com **Jetpack Compose** para fins de estudo, focada na implementação de **Bottom Navigation** (Navegação Inferior) e gestão de rotas com passagem de argumentos.

## 🚀 Tecnologias Utilizadas

*   **Kotlin**: Linguagem de programação principal.
*   **Jetpack Compose**: Toolkit moderno para construção de interfaces nativas.
*   **Navigation Compose**: Biblioteca oficial para navegação entre ecrãs no Compose.
*   **Material Design 3**: Sistema de design para componentes e estilos.

## 📚 Conceitos Estudados

### 1. Navegação com BottomBar
Implementação de uma barra de navegação inferior que sincroniza automaticamente o ícone selecionado com a rota atual do utilizador, utilizando `navController.currentBackStackEntryAsState()`.

### 2. Gestão de Rotas (NavGraph)
Estruturação centralizada das rotas da aplicação através de um `NavHost`. O projeto utiliza `Sealed Classes` para definir caminhos de navegação de forma segura e organizada.

### 3. Passagem de Argumentos
Demonstração de como enviar dados entre ecrãs. Exemplo prático no ecrã de Perfil (`ProfileScreen`), que recebe um `ID` (Int) e um estado `showDetails` (Boolean) através da URL da rota.

### 4. UI e Estilização
*   Uso de `Scaffold` para organizar a estrutura básica (TopBar, BottomBar e Content).
*   Personalização de fundos com cores suaves para diferenciar visualmente cada secção.
*   Alinhamento e espaçamento de componentes com `Modifiers`.

## 📂 Estrutura do Projeto

*   **`MainActivity.kt`**: Ponto de entrada que configura o `Scaffold` e o `NavHost`.
*   **`navigation/`**:
    *   `NavRoute`: Define os caminhos das rotas.
    *   `NavItem`: Define os itens da barra inferior (ícones e etiquetas).
    *   `NavGraph`: Configura o grafo de navegação e os composables correspondentes.
    *   `BottomNavigationBar`: Implementação da barra de navegação inferior.
*   **`screens/`**: Contém os ecrãs da aplicação (`Home`, `Profile`, `Settings`).

## 🛠️ Como Executar

1.  Clonar o repositório.
2.  Abrir no **Android Studio**.
3.  Sincronizar o projeto com os ficheiros Gradle.
4.  Executar num Emulador ou Dispositivo Físico (API 24+ recomendada).

---
*Este projeto foi desenvolvido como parte de um exercício prático de aprendizagem de Android Moderno.*

---
<img width="453" height="928" alt="Captura de ecrã 2026-04-10 102944" src="https://github.com/user-attachments/assets/c7ba300f-48ee-4d97-8d65-767ba88cf83b" />
<img width="451" height="929" alt="Captura de ecrã 2026-04-10 102955" src="https://github.com/user-attachments/assets/c852ceed-eb0b-4086-ba90-850151db13b9" />
<img width="458" height="931" alt="Captura de ecrã 2026-04-10 103008" src="https://github.com/user-attachments/assets/57057c1e-fe84-484c-8d94-0e085c0222cb" />

