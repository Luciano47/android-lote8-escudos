import com.luciano.escudos8.Escudos;
public class Testar100 {
 static int ok=0,total=0;
 static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
 public static void main(String[] a){
  // 1 Senha (10)
  c(Escudos.forcaSenha(null)==0);
  c(Escudos.forcaSenha("")==0);
  c(Escudos.forcaSenha("abc")==15);
  c(Escudos.forcaSenha("abcdefgh")==35);
  c(Escudos.forcaSenha("Abcdefgh")==50);
  c(Escudos.forcaSenha("Abcdefg1")==65);
  c(Escudos.forcaSenha("Abcdef1#")==80);
  c(Escudos.forcaSenha("Mosca#2026Segura")==100);
  c(Escudos.senhaForte("Mosca#2026Segura"));
  c(!Escudos.senhaForte("123456"));
  // 2 Dois fatores (10)
  c(Escudos.contaProtegida(true,true));
  c(!Escudos.contaProtegida(true,false));
  c(!Escudos.contaProtegida(false,true));
  c(!Escudos.contaProtegida(false,false));
  c(Escudos.faltaNaConta(true,true).equals("nada"));
  c(Escudos.faltaNaConta(true,false).equals("2fa"));
  c(Escudos.faltaNaConta(false,true).equals("senha"));
  c(Escudos.faltaNaConta(false,false).equals("senha e 2fa"));
  c(!Escudos.faltaNaConta(true,true).equals("2fa"));
  c(Escudos.contaProtegida(Escudos.senhaForte("Mosca#2026Segura"),true));
  // 3 Wi-Fi publico (10)
  c(Escudos.wifiSeguroParaBanco(false,false));
  c(Escudos.wifiSeguroParaBanco(false,true));
  c(Escudos.wifiSeguroParaBanco(true,true));
  c(!Escudos.wifiSeguroParaBanco(true,false));
  c(!Escudos.wifiSeguroParaBanco(true,false)==true);
  c(Escudos.wifiSeguroParaBanco(false,false)==true);
  c(!Escudos.wifiSeguroParaBanco(true,false)&&true);
  c(Escudos.wifiSeguroParaBanco(true,true)&&true);
  c(!(!Escudos.wifiSeguroParaBanco(false,true)));
  c(Escudos.wifiSeguroParaBanco(false,true)||false);
  // 4 Bluetooth (10)
  c(Escudos.bluetoothSeguro(true,false));
  c(!Escudos.bluetoothSeguro(true,true));
  c(!Escudos.bluetoothSeguro(false,false));
  c(!Escudos.bluetoothSeguro(false,true));
  c(Escudos.bluetoothSeguro(true,false)==true);
  c(!Escudos.bluetoothSeguro(false,false)==true);
  c(Escudos.bluetoothSeguro(true,false)&&true);
  c(!Escudos.bluetoothSeguro(true,true)&&true);
  c(!(!Escudos.bluetoothSeguro(true,false)));
  c(Escudos.bluetoothSeguro(true,false)||false);
  // 5 Permissoes (10)
  c(Escudos.permissoesSensiveis()==0);
  c(Escudos.permissoesSensiveis("internet")==0);
  c(Escudos.permissoesSensiveis("sms")==1);
  c(Escudos.permissoesSensiveis("sms","contatos")==2);
  c(Escudos.permissoesSensiveis("SMS"," Camera ")==2);
  c(Escudos.bloquearApp("sms","contatos"));
  c(Escudos.bloquearApp("microfone","camera","localizacao"));
  c(!Escudos.bloquearApp("camera"));
  c(!Escudos.bloquearApp("internet","vibracao"));
  c(!Escudos.bloquearApp());
  // 6 Backup (10)
  c(Escudos.backupOk(0,true));
  c(Escudos.backupOk(7,true));
  c(!Escudos.backupOk(8,true));
  c(!Escudos.backupOk(3,false));
  c(!Escudos.backupOk(-1,true));
  c(Escudos.backupOk(3,true));
  c(!Escudos.backupOk(30,true));
  c(!Escudos.backupOk(0,false));
  c(Escudos.backupOk(1,true));
  c(!Escudos.backupOk(100,false));
  // 7 Link curto (10)
  c(Escudos.linkEscondido("https://bit.ly/abc"));
  c(Escudos.linkEscondido("https://tinyurl.com/xyz"));
  c(Escudos.linkEscondido("https://t.co/abc"));
  c(!Escudos.linkEscondido("https://github.com/Luciano47"));
  c(!Escudos.linkEscondido("https://luciano47.github.io/central"));
  c(Escudos.linkEscondido(""));
  c(Escudos.linkEscondido(null));
  c(Escudos.linkEscondido("bit.ly/abc"));
  c(!Escudos.linkEscondido("HTTPS://GITHUB.COM/x"));
  c(Escudos.linkEscondido("https://encurtador.com.br/abc"));
  // 8 Loja de app (10)
  c(Escudos.appOficial("Google Play",true));
  c(Escudos.appOficial("play store",true));
  c(Escudos.appOficial("App Store",true));
  c(!Escudos.appOficial("Google Play",false));
  c(!Escudos.appOficial("site estranho",true));
  c(!Escudos.appOficial("",true));
  c(!Escudos.appOficial(null,true));
  c(Escudos.appOficial(" GOOGLE PLAY ",true));
  c(!Escudos.appOficial("apk gratis",true));
  c(!Escudos.appOficial("App Store",false));
  // 9 Rede de casa (10)
  c(Escudos.redeCasaSegura(true,"WPA3"));
  c(Escudos.redeCasaSegura(true,"wpa2"));
  c(!Escudos.redeCasaSegura(false,"WPA3"));
  c(!Escudos.redeCasaSegura(true,"WEP"));
  c(!Escudos.redeCasaSegura(true,"aberta"));
  c(!Escudos.redeCasaSegura(true,""));
  c(!Escudos.redeCasaSegura(true,null));
  c(Escudos.redeCasaSegura(true," WPA3 "));
  c(!Escudos.redeCasaSegura(false,"WPA2"));
  c(!Escudos.redeCasaSegura(false,"WEP"));
  // 10 Contagem + Mosca (10)
  c(Escudos.programasNosLotes(8)==80);
  c(Escudos.programasNosLotes(7)==70);
  c(Escudos.programasNosLotes(0)==0);
  c(Escudos.programasNosLotes(-3)==0);
  c(Escudos.lotesRestantes(13,8)==5);
  c(Escudos.lotesRestantes(13,13)==0);
  c(Escudos.lotesRestantes(13,20)==0);
  Escudos.Mosca m=new Escudos.Mosca("lote8");
  c(m.integro("lote8"));
  c(!m.integro("mexido"));
  c(m.ovoArmadilha("invasor")&&m.anomalias()==1);
  System.out.println(ok+"/"+total+(ok==total?" APROVADO":" REPROVADO"));
  if(ok!=total) System.exit(1);
 }
}
