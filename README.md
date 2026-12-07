<p align="center"><img src="assets/logo.svg" width="120" alt="RecordScreen"></p>
<h1 align="center">🔴 RecordScreen</h1>
<p align="center"><strong>Gravador de tela Android • Fitowaylabs</strong><br>Capture sua tela. Controle seu tempo. Compartilhe sua criatividade.</p>

<p align="center">
<img src="https://img.shields.io/badge/Android-10%2B-3DDC84?logo=android&logoColor=white" alt="Android">
<img src="https://img.shields.io/badge/Java-17-orange" alt="Java">
<img src="https://img.shields.io/badge/QHD-1440p-blue" alt="QHD">
<img src="https://img.shields.io/badge/FPS-30%20%7C%2060-red" alt="FPS">
<img src="https://github.com/alemaodacapa/recordscreen/actions/workflows/build.yml/badge.svg" alt="Build">
<img src="https://img.shields.io/github/v/release/alemaodacapa/recordscreen" alt="Versão">
<img src="https://img.shields.io/github/downloads/alemaodacapa/recordscreen/total" alt="Downloads">
<img src="https://img.shields.io/github/commit-activity/m/alemaodacapa/recordscreen" alt="Commits">
</p>

<p align="center">
<a href="https://github.com/alemaodacapa/recordscreen/releases/latest"><img src="https://img.shields.io/badge/BAIXAR-APK-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Baixar APK"></a>
<a href="https://github.com/alemaodacapa/recordscreen/releases/latest"><img src="https://img.shields.io/badge/BAIXAR-AAB-2563EB?style=for-the-badge&logo=googleplay&logoColor=white" alt="Baixar AAB"></a>
</p>
<p align="center"><a href="https://github.com/alemaodacapa/recordscreen/releases">Versões</a> • <a href="https://github.com/alemaodacapa/recordscreen/actions">Compilação</a> • <a href="https://github.com/alemaodacapa/recordscreen/issues">Suporte</a> • <a href="https://fitowaylabs.com.br">Fitowaylabs</a></p>

---

<h3 align="center">Versão 1.3.0</h3>

## 🎥 Sobre o projeto

O **RecordScreen** é um gravador de tela nativo para Android, inspirado na praticidade dos controles flutuantes do Mobizen, com foco em gravação local, produção de conteúdo e formatos de redes sociais. Utiliza MediaProjection e AudioPlaybackCapture com autorização do usuário.

## 📆 Funcionalidades

- [x] Gravação MP4/H.264 com áudio interno AAC de 192 kbps quando suportado.
- [x] Resoluções HD, Full HD e QHD (2K, no sentido comercial de 1440p).
- [x] Seleção de 30 ou 60 FPS, sujeita ao codificador.
- [x] Formatos horizontal, vertical, quadrado e retrato para redes sociais.
- [x] Controle flutuante ocultado durante a gravação e restaurado após salvar.
- [x] Atalhos opcionais Volume + (iniciar) e Volume − (parar e salvar), mediante autorização de acessibilidade.
- [x] Cronômetro na notificação durante a captura.
- [x] Contagem regressiva animada e configurável de 1 a 30 segundos.
- [x] Opção de desativar a espera.
- [x] Arrastar o controle até o X para fechar e encerrar a captura.
- [x] Armazenamento local em Movies/RecordScreen.
- [ ] Validação completa em dispositivos físicos.
- [ ] Publicação na Google Play.

## 📐 Formatos de vídeo

Dimensões-alvo em pixels, antes dos ajustes de alinhamento e capacidade do codificador:

| Perfil | Proporção | HD | Full HD | QHD |
| --- | --- | --- | --- | --- |
| TikTok / Instagram Reels / YouTube Shorts | 9:16 | 720×1280 | 1080×1920 | 1440×2560 |
| YouTube / Facebook vídeo | 16:9 | 1280×720 | 1920×1080 | 2560×1440 |
| Instagram / Facebook Feed | 1:1 | 720×720 | 1080×1080 | 1440×1440 |
| Instagram / Facebook Feed retrato | 4:5 | 720×900 | 1080×1350 | 1440×1800 |
| Facebook paisagem | 1.91:1 | 1280×670 | 1920×1004 | 2560×1340 |
| Tela original | Automática | Proporcional | Proporcional | Proporcional |

Os perfis são formatos de criação, não garantias de aceitação ou de resolução máxima em cada rede social. O Android pode inserir margens para preservar toda a tela; não há recorte automático nem aumento de detalhes da fonte. O aplicativo consulta as capacidades H.264 e tenta reduzir FPS ou tamanho quando necessário. O desempenho real pode variar.

## 📱 Instalação

1. Baixe o APK em [Releases](https://github.com/alemaodacapa/recordscreen/releases).
2. Autorize a instalação pela origem utilizada, se necessário.
3. Abra o aplicativo e configure resolução, FPS, formato, áudio e contagem regressiva.
4. Autorize a sobreposição e ative o botão flutuante.
5. Toque em REC e confirme a captura pelo Android.
6. Toque novamente para parar ou arraste até o X.
7. Consulte Movies/RecordScreen no gerenciador de arquivos.

O APK é assinado em modo de desenvolvimento. O AAB não é instalável diretamente e exige assinatura apropriada para distribuição na Google Play. Atualizações podem exigir reinstalação caso a chave de desenvolvimento mude.

## 🛡️ Instalação e autorizações seguras

Baixe somente os arquivos da seção Releases oficial. O Android verifica a assinatura do APK e o Play Protect pode realizar uma análise adicional. Mantenha o Play Protect ativo. A compilação publica SHA256SUMS.txt para conferência de integridade e informações do certificado do APK. Isso não equivale a uma certificação antivírus ou aprovação da Google Play.

Na primeira abertura, leia o aviso de privacidade e aceite ou cancele. A central de segurança mostra o estado de cada autorização. Sobreposição e acessibilidade são opcionais; a captura exige confirmação no diálogo oficial a cada sessão. O aplicativo requer notificações habilitadas para oferecer um controle de parada visível. A permissão RECORD_AUDIO é solicitada apenas para captura de áudio interno. A opção Revogar autorização local e parar encerra os serviços; permissões do sistema podem ser retiradas nas configurações do Android. Não há permissão INTERNET no manifesto.

## 🎛️ Controle por volume

Ative a opção Volume + REC / Volume − STOP e autorize o serviço RecordScreen nas configurações de acessibilidade do Android. Ative o botão flutuante. Os atalhos funcionam enquanto o controle estiver ativo; fora desse modo o volume permanece normal. Volume + solicita a autorização de compartilhamento exigida pelo Android a cada nova sessão. Volume − encerra a gravação, salva um MP4 em Movies/RecordScreen e restaura o botão. O cronômetro fica na notificação, que também oferece Parar e salvar. Não há leitura de textos ou conteúdo de janelas pelo serviço de acessibilidade. A função depende de o Android entregar os eventos de tecla ao serviço.

## 🖥️ Compilação

Requisitos: JDK 17, Android SDK 35, Gradle 8.9 e AGP 8.7.3.

```bash
git clone https://github.com/alemaodacapa/recordscreen.git
cd recordscreen
gradle assembleDebug bundleDebug
```

Saídas: app/build/outputs/apk/debug/app-debug.apk e app/build/outputs/bundle/debug/app-debug.aab. O GitHub Actions verifica a assinatura do APK e publica os dois arquivos após compilação bem-sucedida.

## 📂 Estrutura

```text
recordscreen/
├── .github/workflows/build.yml
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/br/com/recordscreen/
│       │   ├── MainActivity.java
│       │   ├── Bubble.java
│       │   └── Recorder.java
│       └── res/drawable/logo.xml
├── assets/logo.svg
├── build.gradle
├── settings.gradle
└── README.md
```

## 🔐 Privacidade e compatibilidade

A captura utiliza autorização explícita do Android e não seleciona o microfone como fonte. Conteúdo protegido pode bloquear a captura. A gravação é local. O botão flutuante é ocultado antes de iniciar a captura; o comportamento deve ser validado em aparelhos reais. Rotação, sincronização audiovisual, margens e desempenho em 60 FPS ainda exigem testes em aparelhos reais. Use apenas conteúdo que tenha autorização para gravar.

## 🤝 Contribuições

Envie sugestões e erros em [Issues](https://github.com/alemaodacapa/recordscreen/issues), incluindo modelo do aparelho e versão do Android. Código público não implica uma licença específica de redistribuição.

## 👨‍💻 Desenvolvedor

**Fitowaylabs — Alemaodacapa**

[![GitHub](https://img.shields.io/badge/GitHub-alemaodacapa-181717?logo=github)](https://github.com/alemaodacapa)
[![Website](https://img.shields.io/badge/Website-Fitowaylabs-2563EB)](https://fitowaylabs.com.br)

---

<p align="center">Desenvolvido por <a href="https://fitowaylabs.com.br">Fitowaylabs</a> • Brasil 🇧🇷</p>
<p align="center">RecordScreen — Capture sua tela, controle seu tempo.</p>
