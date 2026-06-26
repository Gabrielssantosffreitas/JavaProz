package com.gabriel.service.acesso;

import com.gabriel.exception.PessoaNaoEncontradaException;
import com.gabriel.repository.ExcluirRepository;

public class ExcluirService {
    public  static void  excluir (String cpf){
        if(!ExcluirRepository.deletarPessoa(cpf)){
            throw new PessoaNaoEncontradaException();
        }
    }
}
