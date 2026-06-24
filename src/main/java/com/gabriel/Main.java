package com.gabriel;

import com.gabriel.Views.CadastroViws;
import com.gabriel.Views.LoginViws;
import com.gabriel.Views.MenuViws;
import com.gabriel.entity.PessoaEntity;
import com.gabriel.repository.ConsultaRepository;
import com.gabriel.util.ColoresUtil;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        System.out.println(ConsultaRepository.ConsultarPessoa("gabriel"));
        System.out.println(ConsultaRepository.consultarTodasPessoas().toString());









        /*List<PessoaEntity> pessoaEntities = new LinkedList<PessoaEntity>();
        var opcao = 0;
        Scanner scanner = new Scanner(System.in);

        while (opcao !=3) {


            MenuViws.ExibirMenu();

            opcao = scanner.nextByte();

            switch (opcao) {
                case 1 -> CadastroViws.CadastroExibir(scanner, pessoaEntities);
                case 2 -> LoginViws.LiginExibir(scanner, pessoaEntities);
                case 3 -> ColoresUtil.printYellow("Ate Mais");
                default -> ColoresUtil.printRed("Opcao invalida");
            }
        }
        */

    }
}