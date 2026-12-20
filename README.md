# Vallim Engenharia — Aplicativo Android

Aplicativo oficial da **Vallim Engenharia**, desenvolvido em **Kotlin** e **Jetpack Compose (Material 3)** com base no site e material institucional do escritório.

## Conteúdo do pacote

- **Identidade & Recursos**
  - `app/src/main/res/drawable/img_logistics_center.jpg` — Foto real de centro logístico
  - `app/src/main/res/drawable/img_commercial_office.jpg` — Foto real de escritório comercial
  - `app/src/main/res/drawable/app_icon_vallim_1797709950964.jpg` e `mipmap-*/ic_launcher*.png` — Ícone adaptativo e fallbacks em todas as densidades (`mdpi` a `xxxhdpi`)
  - `app/src/main/res/font/lora.ttf` e `app/src/main/res/font/plus_jakarta_sans.ttf` — Fontes locais embarcadas
  - `app/src/main/res/values/strings.xml` — Textos e recursos em português do Brasil
- **Arquitetura (MVVM + Room)**
  - `data/model/VallimModels.kt` — Modelos de dados imutáveis
  - `data/model/VallimCatalog.kt` — Catálogo verificado (serviços, obras, métricas, processo, FAQ e fórmula do simulador)
  - `data/local/` — Banco local **Room** (`QuoteRequestEntity`, `QuoteRequestDao`, `VallimDatabase`) para salvar rascunhos e histórico de solicitações
  - `data/repository/QuoteRepository.kt` — Camada de repositório
  - `ui/VallimViewModel.kt` — Gerenciamento de estado com `StateFlow`
  - `ui/VallimApp.kt` — Navegação adaptativa (`NavigationBar` em celulares e `NavigationRail` em telas maiores), barra superior e `ModalBottomSheet`s
- **Telas**
  - `ui/screens/HomeScreen.kt` — Hero editorial, provas de confiança, 4 métricas de credenciais, obras em destaque, serviços e contato direto
  - `ui/screens/ServicesScreen.kt` — Catálogo filtrável dos 5 serviços, diagramas técnicos em `Canvas`, processo em 4 etapas e ficha detalhada
  - `ui/screens/PortfolioScreen.kt` — Galeria filtrável de experiência comprovada com fotos reais, esquemas técnicos e estudo de caso
  - `ui/screens/QuoteScreen.kt` — Simulador “Quanto custa um projeto?”, formulário validado com envio direto para WhatsApp, histórico local Room e FAQ
- **Tema e Componentes**
  - `ui/theme/` — `Color.kt`, `Type.kt`, `Shape.kt`, `Theme.kt` (modos claro e escuro)
  - `ui/components/VallimBranding.kt` — Logotipo geométrico duplo-V, grade de projeto em `Canvas` e esquemas CAD
  - `ui/components/CommonUi.kt` — Formatadores, cards, chips e atalhos seguros para WhatsApp, telefone, cópia e Instagram

## Como abrir e compilar

1. Extraia o arquivo ZIP do projeto.
2. Abra a pasta no **Android Studio** (JDK 17+ / Gradle Kotlin DSL).
3. Aguarde a sincronização automática do Gradle.
4. Para gerar o APK de debug via terminal:
   ```bash
   ./gradlew :app:assembleDebug
   ```
   O APK será gerado em `app/build/outputs/apk/debug/app-debug.apk`.

## Contatos configurados no app

- **Responsável técnica:** Camila Vallim de Melo · Engenheira Civil
- **Telefone / WhatsApp:** (19) 99179-8790
- **Instagram:** @vallimengenharia
- **Atuação:** Região de Campinas · SP (laudos e obras) · Projetos em todo o Brasil
