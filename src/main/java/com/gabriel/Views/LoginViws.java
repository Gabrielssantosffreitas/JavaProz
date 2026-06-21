package com.gabriel.Views;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.service.acesso.LoginService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Scanner;

public class LoginViws {
    public static void LiginExibir(Scanner scanner, List<PessoaEntity> pessoaEntities) throws Exception {
        ClearUtil.LimparTerminal(2000);

        ColoresUtil.printYellow("==============================Login==============================");
        ColoresUtil.printCyan("Digite Seu Email ou Cpf");
        scanner.nextLine();

        var chave = scanner.nextLine();

        ColoresUtil.printBlue("Digite a sua senha ");
        var senha = scanner.nextLine();

        LoginService.login(pessoaEntities,chave,senha);

        ColoresUtil.printGreen("Logado");

        ClearUtil.LimparTerminal(2500);

    }
}
