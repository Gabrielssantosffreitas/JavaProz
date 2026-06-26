package com.gabriel.Views;

import com.gabriel.service.acesso.ExcluirService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.util.Scanner;

public class ExcluirView {
    public static void exibir(Scanner s) throws InterruptedException {
        ClearUtil.LimparTerminal(0);
        ColoresUtil.printYellow("===========================================================/Excluir/===========================================================");
        s.nextLine();
        ColoresUtil.printRed("AO EXCLUIR SUAS INFROMACOAS SEREM EXCLUIDAS PERMANENTIMENTE ");

        ColoresUtil.printPurple(" Digite S para poder prossequir");

        if(s.nextLine().equalsIgnoreCase("s")){
            ColoresUtil.printBlue("Digite o CPF ");
            var cpf =  s.nextLine();
            try {
                ExcluirService.excluir(cpf);
                ColoresUtil.printBlue("Foi excluido com sucesso");

            }catch (Exception e){
                ColoresUtil.printRed(e.getMessage());
            }

        }






    }
}
