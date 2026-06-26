package com.gabriel.Views;

import com.gabriel.service.acesso.ConsultarService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.util.Scanner;

public class ConsultarViews {
    public static void exibir(Scanner s) throws InterruptedException {
        ClearUtil.LimparTerminal(0);
        ColoresUtil.printYellow("===========================================================/Consutar por Nome/===========================================================");
        s.nextLine();
        ColoresUtil.printBlue("Digite o Nome: ");
        var nome =  s.nextLine();

        try {
            var listPessoas = ConsultarService.consultar(nome);

            listPessoas.forEach(

                    p -> {
                        ColoresUtil.printPurple("-------------");
                        ColoresUtil.printCyan(p.nome());
                        ColoresUtil.printBlue(p.email());
                        ColoresUtil.printCyan(p.cpf());

                    });

        }catch (Exception e){
            ColoresUtil.printRed(e.getMessage());
        }



    }
}
