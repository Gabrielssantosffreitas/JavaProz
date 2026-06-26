package com.gabriel.Views;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.service.acesso.CadastroService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.util.List;
import java.util.Scanner;

public class CadastroViws {
    public static void CadastroExibir(Scanner scanner ) throws InterruptedException {
        ClearUtil.LimparTerminal(0);

        ColoresUtil.printYellow("====================CADASTRO====================");
        ColoresUtil.printBlue("Digite seu nome");

        scanner.nextLine();

        var nome = scanner.nextLine();

        ColoresUtil.printCyan("Digite seu Cpf");
        ColoresUtil.printRed("CPF tem que sequir essa regra: XXX.XXX.XXX-XX");

        var cpf = scanner.nextLine();

        ColoresUtil.printBlue("Digite seu Email");
        ColoresUtil.printRed("CPF tem que sequir essa regra: Tester@Tester.tester");

        var email = scanner.nextLine();

        ColoresUtil.printCyan("Digite sua senha");
        ColoresUtil.printRed("Obs: \nPelo menos 1 letra Maiuscula\nPelo menos 1 numero\nPelo menos 1 carecter especial\n no minimo 8 digitos\nPelo menos uma letra minuscula");
        var senha = scanner.nextLine();

        try {
            CadastroService.cadastro(PessoaEntity.builder().nome(nome).senha(senha).cpf(cpf).email(email).build());
        } catch (Exception e) {
            ColoresUtil.printRed(e.getMessage());
        }



        ColoresUtil.printGreen("Cadastrado com sucesso ");
        ClearUtil.LimparTerminal(0);

    }
}
