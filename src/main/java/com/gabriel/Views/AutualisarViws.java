package com.gabriel.Views;

import com.gabriel.record.AutualisarRequestDTO;
import com.gabriel.service.acesso.AutualisarService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class AutualisarViws {
 public static void exibir(Scanner s) throws InterruptedException, NoSuchAlgorithmException {
     ClearUtil.LimparTerminal(0);
     ColoresUtil.printYellow("=============================================================================/Alterar Senha/=============================================================================");
     s.nextLine();

     ColoresUtil.printBlue("Digite Seu Email: ");
     var email = s.nextLine();

     ColoresUtil.printCyan("Digite sua nova senha: ");
     var senha = s.nextLine();

     try {
         AutualisarService.atulisar(new AutualisarRequestDTO(senha,email));
     }catch (Exception e){
         ColoresUtil.printRed(e.getMessage());
     }



 }


}
