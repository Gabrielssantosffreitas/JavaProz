package com.gabriel.Views;

import com.gabriel.util.ColoresUtil;

public class MenuViws {
    public static void ExibirMenu() throws InterruptedException {


        ColoresUtil.printYellow("==========MENU==========");
        ColoresUtil.printBlue("1 - Cadastrar");
        ColoresUtil.printCyan("2 - Login");
        ColoresUtil.printBlue("3 - Sair");
    }
}
