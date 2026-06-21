package com.gabriel.Views;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.service.acesso.CadastroService;
import com.gabriel.util.ClearUtil;
import com.gabriel.util.ColoresUtil;

import java.util.List;
import java.util.Scanner;

public class CadastroViws {
    public static void CadastroExibir(Scanner scanner, List<PessoaEntity> pessoaEntities) throws Exception {
        ClearUtil.LimparTerminal(2000);

        ColoresUtil.printYellow("====================CADASTRO====================");
        ColoresUtil.printBlue("Digite seu nome");

        scanner.nextLine();

        var nome = scanner.nextLine();

        ColoresUtil.printCyan("Digite seu Cpf");

        var cpf = scanner.nextLine();

        ColoresUtil.printBlue("Digite seu Email");

        var email = scanner.nextLine();

        ColoresUtil.printCyan("Digite sua senha");
        ColoresUtil.printRed("Obs: \nPelo menos 1 letra Maiuscula\nPelo menos 1 numero\nPelo menos 1 carecter especial\n no minimo 8 digitos");
        var senha = scanner.nextLine();

        CadastroService.cadastro(pessoaEntities, PessoaEntity.builder().nome(nome).senha(senha).cpf(cpf).email(email).build());

        ColoresUtil.printGreen("Cadastrado com sucesso ");
        ClearUtil.LimparTerminal(3500);

    }
}
