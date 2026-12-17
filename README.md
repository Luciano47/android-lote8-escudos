# Escudos Android — Lote 8 📱🛡️

Oitavo lote dos programas rodando no **Android Studio**, num app só.
Este lote protege o **celular e a rede de casa**.
Com ele são **80 programas** nos lotes Android.

Este lote usa `applicationId` próprio (`com.luciano.escudos8`), então
instala **sem substituir** os lotes anteriores no mesmo aparelho.

## Como testar no seu Linux (passo a passo, sem pressa)

1. Abra o **Android Studio** que você já instalou.
2. **File > New > Project from Version Control**
3. Cole o link de um lote, por exemplo o lote 1:
   `https://github.com/Luciano47/android-lote1-escudos`
4. Clique **Clone** e **espere o Sync terminar** (barra embaixo da tela;
   na primeira vez demora, é normal).
5. Em cima, escolha o aparelho: **emulador** ou seu **celular**
   (celular precisa de depuração USB ligada).
6. Clique no **Run ▶** verde.
7. **Deu certo** quando abre a tela "Escudos Android - Lote 1" com a lista
   dos 10 programas e "Mosca Imune ativa".
8. **Deu erro?** Não apague nada: tire foto da aba **Build** (embaixo,
   texto vermelho) e mande aqui — a gente acha e conserta juntos.
   Um lote por vez: só passe pro próximo depois que um rodar.

## Programas neste lote (10 + Mosca)
1. Escudo Senha Forte — 12+ caracteres, maiúscula, número e símbolo
2. Escudo Dois Fatores — conta importante só com senha forte + 2FA
3. Escudo Wi-Fi Público — rede aberta sem VPN: nada de banco/Pix
4. Escudo Bluetooth — só aparelho conhecido, escondido pros outros
5. Escudo Permissão de App — 2+ permissões sensíveis: bloquear
6. Escudo Backup do Celular — backup de até 7 dias, criptografado
7. Escudo Link Curto — encurtador esconde o destino: conferir antes
8. Escudo Loja de App — só loja oficial, desenvolvedor conferido
9. Escudo Rede de Casa — senha do roteador trocada + WPA2/WPA3
10. Contagem dos Lotes — 8 lotes × 10 = 80 programas

🪰 **Mosca Imune sempre ativa** — cabeça, corpo e asas com assinatura
SHA-256; ovo-armadilha eclode na hora e trava quem tentar infectar.

## Prova
`teste/Testar100.java` — **100/100** verificações (10 por programa),
rodadas em Java puro antes da publicação. O teste no Android Studio
é o Run no aparelho/emulador — se der erro, mande a foto da aba Build.

## Aberto para estudantes e universidades
Estudantes e universidades podem usar, estudar e melhorar este projeto.
Licença **MIT** — Copyright (c) 2026 Luciano Alves Bucci.
