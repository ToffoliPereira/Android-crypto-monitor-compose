# Projeto: Android-crypto-monitor-compose

Uma versão do projeto `Android-crypto-monitor` utilizando JetpackCompose para as telas do App e do Navigation para a navegação de telas.

## Tela

Funcionamento do app:

![App funcionando](assets/gif-Crypto.gif)

## Estrutura do projeto

```
 fundamentos-jetpack-compose-lista-lazy/
    └──app/
       ├── manifests/
       │   └── AndroidManifest.xml
       ├── kotlin+java/
       │   └── toffolipereira.com.github.anddroid_crypito_monitor_compose/
       │       ├── model/
       │       │   └── Game.kt
       │       ├── screens/
       │       │   ├── BitcoinScreen.kt
       │       │   └── LoginScreen.kt
       │       ├── service/
       │       │   ├── MerccadoBitcoinService
       │       │   └── MerccadoBitcoinServiceFactory
       │       ├── ui.theme/
       │       │   ├── Color.kt
       │       │   ├── Theme.kt
       │       │   └── Type.kt
       │       └── MainActivity.kt
       │
       ├── res/
       │   ├── drawable/
       │   │── mipmap/
       │   │── values/
       │   └── xml/  
       └── GradleScripts/ 
```

## Integrantes

- Gabriel Iruela del Pozo - rm551425

- Vinicius Toffoli Pereira - rm551170
