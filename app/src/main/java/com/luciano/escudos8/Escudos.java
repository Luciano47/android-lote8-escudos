package com.luciano.escudos8;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/** Lote 8: protecao do celular e da rede de casa, no Android Studio.
 *  Logica pura em Java (sem Android), para testar 100/100 fora do aparelho.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}

    public static final class Mosca {
        private final String assinatura;
        private int anomalias = 0;
        public Mosca(String conteudoProtegido) { this.assinatura = sha256(conteudoProtegido); }
        public boolean integro(String conteudoAtual) { return assinatura.equals(sha256(conteudoAtual)); }
        public boolean ovoArmadilha(String conteudoAtual) {
            if (integro(conteudoAtual)) return false;
            anomalias++; return true;
        }
        public int anomalias() { return anomalias; }
    }

    public static String sha256(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x));
            return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }

    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }

    // 1) Escudo Senha Forte: tamanho + maiuscula + minuscula + numero + simbolo
    public static int forcaSenha(String senha) {
        if (senha == null) return 0;
        int p = 0;
        if (senha.length() >= 12) p += 40; else if (senha.length() >= 8) p += 20;
        boolean mai = false, min = false, num = false, sim = false;
        for (char c : senha.toCharArray()) {
            if (Character.isUpperCase(c)) mai = true;
            else if (Character.isLowerCase(c)) min = true;
            else if (Character.isDigit(c)) num = true;
            else sim = true;
        }
        if (mai) p += 15;
        if (min) p += 15;
        if (num) p += 15;
        if (sim) p += 15;
        return p;
    }
    public static boolean senhaForte(String senha) { return forcaSenha(senha) >= 85; }

    // 2) Escudo Dois Fatores: conta importante sem 2FA = risco
    public static boolean contaProtegida(boolean senhaForte, boolean doisFatores) {
        return senhaForte && doisFatores;
    }
    public static String faltaNaConta(boolean senhaForte, boolean doisFatores) {
        if (!senhaForte && !doisFatores) return "senha e 2fa";
        if (!senhaForte) return "senha";
        if (!doisFatores) return "2fa";
        return "nada";
    }

    // 3) Escudo Wi-Fi Publico: rede aberta sem VPN = nao usar banco/Pix
    public static boolean wifiSeguroParaBanco(boolean redeAberta, boolean vpnLigada) {
        return !redeAberta || vpnLigada;
    }

    // 4) Escudo Bluetooth: parear so aparelho conhecido, visivel so na hora
    public static boolean bluetoothSeguro(boolean conhecido, boolean visivelParaTodos) {
        return conhecido && !visivelParaTodos;
    }

    // 5) Escudo Permissao de App: 2+ permissoes sensiveis = bloquear
    public static int permissoesSensiveis(String... permissoes) {
        if (permissoes == null) return 0;
        Set<String> sensiveis = Set.of("sms", "contatos", "microfone", "camera", "localizacao");
        int n = 0;
        for (String p : permissoes) if (sensiveis.contains(norm(p))) n++;
        return n;
    }
    public static boolean bloquearApp(String... permissoes) {
        return permissoesSensiveis(permissoes) >= 2;
    }

    // 6) Escudo Backup do Celular: backup recente e criptografado
    public static boolean backupOk(int diasDesdeBackup, boolean criptografado) {
        return diasDesdeBackup >= 0 && diasDesdeBackup <= 7 && criptografado;
    }

    // 7) Escudo Link Curto: encurtador esconde o destino = conferir antes
    public static boolean linkEscondido(String url) {
        String u = norm(url);
        if (!u.startsWith("https://") && !u.startsWith("http://")) return true;
        String host = u.split("://", 2)[1].split("/")[0].split(":")[0];
        return host.equals("bit.ly") || host.equals("tinyurl.com")
            || host.equals("t.co") || host.equals("encurtador.com.br");
    }

    // 8) Escudo Loja de App: so loja oficial, desenvolvedor conferido
    public static boolean appOficial(String loja, boolean desenvolvedorConferido) {
        String l = norm(loja);
        boolean oficial = l.equals("google play") || l.equals("play store") || l.equals("app store");
        return oficial && desenvolvedorConferido;
    }

    // 9) Escudo Rede de Casa: senha do roteador trocada + WPA2/WPA3
    public static boolean redeCasaSegura(boolean senhaPadraoTrocada, String protocolo) {
        String p = norm(protocolo);
        return senhaPadraoTrocada && (p.equals("wpa2") || p.equals("wpa3"));
    }

    // 10) Contagem dos Lotes: 8 lotes x 10 = 80 programas
    public static int programasNosLotes(int lotesProntos) {
        return Math.max(0, lotesProntos) * 10;
    }
    public static int lotesRestantes(int totalLotes, int lotesProntos) {
        return Math.max(0, totalLotes - lotesProntos);
    }

    public static String demonstracao() {
        Mosca mosca = new Mosca("lote8");
        return "1. Senha forte: " + senhaForte("Mosca#2026Segura") + "\n"
            + "2. Conta com 2FA: " + contaProtegida(true, true) + "\n"
            + "3. Wi-Fi aberto sem VPN pra banco: " + wifiSeguroParaBanco(true, false) + "\n"
            + "4. Bluetooth conhecido e escondido: " + bluetoothSeguro(true, false) + "\n"
            + "5. App com sms+contatos bloquear: " + bloquearApp("sms", "contatos") + "\n"
            + "6. Backup de 3 dias criptografado: " + backupOk(3, true) + "\n"
            + "7. Link bit.ly escondido: " + linkEscondido("https://bit.ly/abc") + "\n"
            + "8. App da Play conferido: " + appOficial("Google Play", true) + "\n"
            + "9. Rede de casa WPA3 senha trocada: " + redeCasaSegura(true, "WPA3") + "\n"
            + "10. Programas nos lotes: " + programasNosLotes(8) + "\n\n"
            + "Mosca Imune ativa, integro: " + mosca.integro("lote8");
    }
}
