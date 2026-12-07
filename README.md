<p align="center"><img src="app/src/main/res/drawable/logo.xml" alt="RecordScreen"></p>
<h1 align="center">🔴 RecordScreen</h1>
<p align="center">Gravador de tela Android • Fitowaylabs</p>

<p align="center"><img src="https://img.shields.io/badge/Android-10%2B-green"> <img src="https://img.shields.io/badge/MP4-H264-blue"> <img src="https://github.com/alemaodacapa/recordscreen/actions/workflows/build.yml/badge.svg"> <img src="https://img.shields.io/github/v/release/alemaodacapa/recordscreen"></p>

## 📱 Download
- [Releases — APK e AAB](https://github.com/alemaodacapa/recordscreen/releases)
- [Compilação](https://github.com/alemaodacapa/recordscreen/actions)

## 🎥 Funcionalidades
- Gravação MP4 H.264, 30 FPS, até 1920 pixels no lado maior.
- Áudio interno AAC estéreo de 192 kbps quando autorizado e suportado.
- Botão flutuante arrastável com cronômetro MM:SS.
- Contagem regressiva animada de 1 a 30 segundos, desativável.
- Arraste o botão até o X para encerrar a captura e fechar o controle.
- Armazenamento local em Movies/RecordScreen.

## Como usar
Instale o APK, autorize a sobreposição, configure a contagem e ative o botão flutuante. Toque em REC e confirme o compartilhamento de tela. Toque novamente para parar. O cronômetro começa somente quando a gravação começa.

## Compilação
JDK 17, Gradle 8.9, SDK 35.
```sh
gradle assembleDebug bundleDebug
```
O GitHub Actions gera os arquivos de desenvolvimento. AAB não é instalável diretamente. A assinatura de produção não está configurada.

## Privacidade e limitações
A captura usa MediaProjection e AudioPlaybackCapture, sem fonte de microfone. Aplicativos protegidos podem impedir captura de vídeo ou áudio. A interface flutuante pode aparecer no vídeo. A versão inicial exige validação em aparelho físico; sincronização audiovisual e comportamento durante rotação precisam de testes.

Desenvolvido por [Fitowaylabs](https://fitowaylabs.com.br) • [Alemaodacapa](https://github.com/alemaodacapa) 🇧🇷
