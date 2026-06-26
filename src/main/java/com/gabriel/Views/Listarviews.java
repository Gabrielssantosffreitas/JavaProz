package com.gabriel.Views;

import com.gabriel.service.acesso.ConsultarService;
import com.gabriel.service.acesso.ListarServices;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.util.Scanner;

public class Listarviews {
    public static void exibir(Scanner s) throws InterruptedException {

        ClearUtil.LimparTerminal(0);
        ColoresUtil.printYellow("===========================================================/Listar Pessoas/===========================================================");s.nextLine();

        try {
            var listPessoas = ListarServices.listar();
            listPessoas.forEach(
                    p -> {
                        ColoresUtil.printPurple("----------");
                        ColoresUtil.printCyan(p.nome());
                        ColoresUtil.printBlue(p.email());
                        ColoresUtil.printCyan(p.cpf());

                    });
        }catch (Exception e){
            ColoresUtil.printRed(e.getMessage());
        }



    }
}
