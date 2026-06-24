package com.gabriel.service.acesso;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.repository.ConsultaRepository;
import com.gabriel.util.HashUtil;


import java.security.NoSuchAlgorithmException;
import java.util.List;

public class LoginService {
    public  static  PessoaEntity login(String chave, String senha) throws Exception {

        var resultado = ConsultaRepository.consultarPessoaEmailouCpfeSenha(chave,HashUtil.gerarHash(senha));
        if ( resultado!= null){

        }else{
            throw new Exception("Cpf ou Email ou Senha estao errados");
        }
        return resultado;

    }
}
