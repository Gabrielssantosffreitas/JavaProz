package com.gabriel.Views;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.record.ConsutarPessoasEmailouCpfeSenhaRequest;
import com.gabriel.service.acesso.LoginService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Scanner;

public class LoginViws {
    public static void LiginExibir(Scanner scanner) throws InterruptedException {
        ClearUtil.LimparTerminal(0);

        ColoresUtil.printYellow("==============================Login==============================");
        ColoresUtil.printCyan("Digite Seu Email ou Cpf");
        scanner.nextLine();

        var chave = scanner.nextLine();

        ColoresUtil.printBlue("Digite a sua senha ");
        var senha = scanner.nextLine();
    try {
        var pessoa = LoginService.login(new ConsutarPessoasEmailouCpfeSenhaRequest(chave,senha));
        ClearUtil.LimparTerminal(0);

        ColoresUtil.printGreen("====================================/LOGADO\\==============================");
        ColoresUtil.printCyan("CPF: " +pessoa.cpf());
        ColoresUtil.printBlue("Email" +pessoa.email());
        ColoresUtil.printCyan("Nome" +pessoa.nome());

    }catch (Exception e){
        ColoresUtil.printRed(e.getMessage());
    }





    }
}
