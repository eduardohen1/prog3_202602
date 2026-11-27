<div align="center">

# 📱 Programação III — Desenvolvimento Android

**Universidade do Estado de Minas Gerais (UEMG) — Unidade Acadêmica de Passos**
🎓 Curso de Sistemas de Informação · 📅 2º semestre de 2026

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle_KTS-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)

Repositório com os projetos desenvolvidos em sala de aula na disciplina de **Programação III**.

</div>

---

## 📚 Sumário

- [🗂️ Visão geral dos projetos](#️-visão-geral-dos-projetos)
- [🧮 Calculadora](#-calculadora)
- [🎨 SimplePaint](#-simplepaint)
- [📦 AppCadProdutos](#-appcadprodutos)
- [📷 AppUseCamera](#-appusecamera)
- [🔔 LembreteInteligente](#-lembreteinteligente)
- [🗺️ SmartWalk](#️-smartwalk)
- [🛠️ Tecnologias e requisitos](#️-tecnologias-e-requisitos)
- [▶️ Como executar](#️-como-executar)
- [🧠 Conceitos abordados](#-conceitos-abordados)

---

## 🗂️ Visão geral dos projetos

| # | Projeto | Pasta | Tema principal | Recursos do Android | SDK (min / target) |
|:-:|---|---|---|---|:-:|
| 1 | 🧮 **Calculadora** | [`Calculadora/`](Calculadora) | Eventos e lógica | `Button`, `TextView`, `OnClickListener` | 24 / 33 |
| 2 | 🎨 **SimplePaint** | [`SimplePain/`](SimplePain) | Desenho com toque | `View` customizada, `Canvas`, `Path`, `MotionEvent` | 23 / 33 |
| 3 | 📦 **AppCadProdutos** | [`AppCadProdutos/`](AppCadProdutos) | CRUD com banco local | `SQLiteOpenHelper`, `ListView`, `Intent`, menu de contexto | 23 / 33 |
| 4 | 📷 **AppUseCamera** | [`AppUseCamera/`](AppUseCamera) | Câmera e arquivos | `MediaStore`, permissões em tempo de execução, `FileProvider` | 23 / 33 |
| 5 | 🔔 **LembreteInteligente** | [`LembreteInteligente/`](LembreteInteligente) | Notificações | `NotificationChannel`, `PendingIntent`, `POST_NOTIFICATIONS` | 23 / 36 |
| 6 | 🗺️ **SmartWalk** | [`SmartWalk/`](SmartWalk) | Mapas, GPS e sensores | `osmdroid`, `LocationManager`, `SensorManager` | 23 / 33 |

---

## 🧮 Calculadora

> 📁 `Calculadora/` · 📦 `br.edu.uemg.calculadora`

Calculadora de inteiros que introduz a ligação entre **layout XML** e **código Java**.

**✨ Funcionalidades**
- 🔢 Teclado numérico de 0 a 9, com limite de 7 dígitos por número
- ➕ ➖ Operações de soma e subtração (os botões de multiplicação e divisão já estão no layout)
- 🟰 Resultado com encadeamento: o resultado vira o primeiro operando da próxima conta
- 🧹 Botão **Limpar** e exibição de `ERROR` quando o valor ultrapassa o limite

**🧩 Conceitos:** `findViewById`, `setOnClickListener`, vetor `int[2]` para os operandos, `switch` sobre o operador.

---

## 🎨 SimplePaint

> 📁 `SimplePain/` · 📦 `br.edu.uemg.simplepaint`

Aplicativo de desenho livre com o dedo na tela.

**✨ Funcionalidades**
- ✍️ Desenho suave com curvas quadráticas (`Path.quadTo`) e tolerância de movimento
- 🟣 Traço padrão magenta e 🟢 opção de traço verde
- 🧽 Botão para limpar o desenho

**🗃️ Estrutura**

| Classe | Responsabilidade |
|---|---|
| `MainActivity` | Liga os botões (`onClick` no XML) ao canvas |
| `ViewCanvas` | `View` customizada: trata `onTouchEvent` e desenha em `onDraw` |
| `Linha` | Agrupa um `Path` e um `Paint` |
| `Estilo` | Fábrica de estilos de pincel (cor, espessura, junção) |

---

## 📦 AppCadProdutos

> 📁 `AppCadProdutos/` · 📦 `br.edu.uemg.appcadprodutos`

Cadastro de produtos com persistência em **SQLite**: o primeiro CRUD completo da disciplina.

**✨ Funcionalidades**
- 📋 Lista de produtos na tela inicial (`ListView`)
- ➕ Cadastrar: nome, descrição e quantidade
- ✏️ Editar: toque em um item da lista
- 🗑️ Excluir: toque longo e opção **Deletar produto** no menu de contexto

**🗃️ Arquitetura (Model + DAO)**

```
br.edu.uemg.appcadprodutos
├── MainActivity.java      → lista e menu de contexto
├── Produtos.java          → formulário de cadastro/edição
├── Model/ProdutosModel.java → entidade (Serializable)
└── DAO/ProdutosDAO.java   → acesso ao SQLite (CRUD)
```

**🛢️ Tabela `produtos`** (banco `cadprodutos`)

| Coluna | Tipo |
|---|---|
| `id` | `INTEGER PRIMARY KEY AUTOINCREMENT` |
| `nome` | `TEXT NOT NULL` |
| `descricao` | `TEXT NOT NULL` |
| `quantidade` | `INTEGER NOT NULL DEFAULT 0` |

**🧩 Conceitos:** `SQLiteOpenHelper`, `ContentValues`, `Cursor`, passagem de objetos entre telas com `Intent.putExtra` + `Serializable`, ciclo de vida (`onResume` recarrega a lista).

---

## 📷 AppUseCamera

> 📁 `AppUseCamera/` · 📦 `br.edu.uemg.appusecamera`

Uso da câmera do dispositivo para capturar e exibir fotos.

**✨ Funcionalidades**
- 🔐 Solicita a permissão `CAMERA` em tempo de execução
- 📸 Abre a câmera nativa (`MediaStore.ACTION_IMAGE_CAPTURE`) e mostra a miniatura em um `ImageView`
- 🖼️ Tela `Fotos`: lista as imagens `.jpg` salvas na pasta `midias` (mais recentes primeiro) e devolve o caminho da escolhida

> ℹ️ **Observação:** existe uma segunda versão da `MainActivity` no pacote `br.com.uemg.appusecamera`, que evolui o exemplo: salva a foto em arquivo com `FileProvider` (`FOTO_yyyyMMdd_HHmmss.jpg`) e abre a galeria `Fotos`. O namespace do projeto é `br.edu...`, então a versão que roda por padrão é a mais simples.

**🧩 Conceitos:** permissões perigosas, `startActivityForResult` / `onActivityResult`, `Bitmap`, `BitmapFactory`, armazenamento em `getExternalFilesDir`.

---

## 🔔 LembreteInteligente

> 📁 `LembreteInteligente/` · 📦 `br.com.uemg.lembreteinteligente`

O usuário digita um lembrete e o app gera uma **notificação do sistema**.

**✨ Funcionalidades**
- 📝 Validação do campo (não aceita lembrete vazio)
- 🔐 Pede a permissão `POST_NOTIFICATIONS` no Android 13+ (API 33)
- 📣 Cria o canal `canal_lembretes` (Android 8+) e envia a notificação com `BigTextStyle`
- 👆 Ao tocar na notificação, o app é reaberto (`PendingIntent`)

**🧩 Conceitos:** `NotificationChannel`, `Notification.Builder`, `PendingIntent.FLAG_IMMUTABLE`, `onRequestPermissionsResult`, checagem de versão com `Build.VERSION.SDK_INT`, lambdas em Java.

> ⚙️ Projeto mais recente: usa **Version Catalog** (`gradle/libs.versions.toml`), AGP 8.13 e `compileSdk 36`.

---

## 🗺️ SmartWalk

> 📁 `SmartWalk/` · 📦 `br.edu.uemg.smartwalk` · 🚧 *em desenvolvimento*

App para registrar caminhadas com mapa, GPS e contador de passos.

**✨ Funcionalidades (já implementadas)**
- 🗺️ Mapa OpenStreetMap com a biblioteca **osmdroid** (zoom e multitoque)
- 📍 Estrutura de GPS (`LocationManager`) e acelerômetro (`SensorManager`) inicializada
- 〰️ `Polyline` pronta para desenhar o trajeto

**🔜 Próximos passos:** tratar `onLocationChanged` para traçar a rota, `onSensorChanged` para contar passos e solicitar as permissões de localização.

**🔐 Permissões:** `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`.

---

## 🛠️ Tecnologias e requisitos

| Ferramenta | Versão |
|---|---|
| ☕ Linguagem | Java |
| 🤖 IDE | Android Studio |
| 🐘 Build | Gradle com Kotlin DSL (`*.gradle.kts`) |
| 🔧 Android Gradle Plugin | 8.1.0 (8.13.2 em AppUseCamera e LembreteInteligente) |
| 🎨 UI | AppCompat, Material Components, ConstraintLayout |
| 🗺️ Mapas | osmdroid 6.1.10 (SmartWalk) |
| 📲 Android mínimo | API 23 (Android 6.0); Calculadora: API 24 |

---

## ▶️ Como executar

1. 📥 Clone o repositório:
   ```bash
   git clone https://github.com/eduardohen1/prog3_202602.git
   cd prog3_202602
   ```
2. 🧭 No **Android Studio**, use **File › Open** e selecione **a pasta de um projeto** (ex.: `Calculadora/`), não a raiz do repositório.
3. ⏳ Aguarde o *Gradle Sync* baixar as dependências.
4. 📱 Escolha um emulador ou um dispositivo físico com depuração USB ativada.
5. ▶️ Clique em **Run** (`Shift + F10`).

Ou pela linha de comando, dentro da pasta do projeto:

```bash
./gradlew assembleDebug      # Linux / macOS
gradlew.bat assembleDebug    # Windows
```

> 💡 O arquivo `local.properties` guarda o caminho do Android SDK da máquina local. Se der erro de SDK, apague-o e deixe o Android Studio recriá-lo.

---

## 🧠 Conceitos abordados

- 🧱 Estrutura de um projeto Android: `AndroidManifest.xml`, `res/layout`, `Activity`
- 🖱️ Tratamento de eventos e ligação XML ↔ Java
- 🔀 Navegação entre telas com `Intent` e troca de dados entre Activities
- ✍️ Views customizadas e desenho com `Canvas`
- 🛢️ Persistência local com SQLite e padrão **DAO**
- 🔐 Permissões em tempo de execução
- 📷 Integração com a câmera e com o sistema de arquivos
- 🔔 Canais e envio de notificações
- 🗺️ Mapas, geolocalização e sensores

---

<div align="center">

Feito com 💚 nas aulas de **Programação III** · **UEMG Passos**

</div>
