package com.gabriel.Views;

import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

public class MenuViws {
    public static void ExibirMenu() throws InterruptedException {
        ClearUtil.LimparTerminal(0);
        ColoresUtil.printYellow("==========MENU==========");
        ColoresUtil.printBlue("1 - Cadastrar");
        ColoresUtil.printCyan("2 - Consultar");
        ColoresUtil.printBlue("3 - Atualisar");
        ColoresUtil.printCyan("4 - Excluir");
        ColoresUtil.printBlue("5 - Login");
        ColoresUtil.printCyan("6 - listar");
        ColoresUtil.printBlue("7 - sair ");
    }
}
