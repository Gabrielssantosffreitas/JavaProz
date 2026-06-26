package com.gabriel;

import com.gabriel.Views.*;
import com.gabriel.entity.PessoaEntity;

import com.gabriel.util.ColoresUtil;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws Exception {

        var opcao = 0;
        Scanner scanner = new Scanner(System.in);

        while (opcao !=7) {


            MenuViws.ExibirMenu();

            opcao = scanner.nextByte();

            switch (opcao) {
                case 1 -> CadastroViws.CadastroExibir(scanner);
                case 2 -> ConsultarViews.exibir(scanner);
                case 3 -> AutualisarViws.exibir(scanner);
                case 4 -> ExcluirView.exibir(scanner);
                case 5 -> LoginViws.LiginExibir(scanner);
                case 6 -> Listarviews.exibir(scanner);
                case 7 -> ColoresUtil.printYellow("Ate Mais");
                default -> ColoresUtil.printRed("Opcao invalida");
            }
        }


    }
}