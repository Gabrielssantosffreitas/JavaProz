package com.gabriel.service.acesso;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.util.HashUtil;


import java.security.NoSuchAlgorithmException;
import java.util.List;

public class LoginService {
    public  static  void login(List<PessoaEntity> pessoaEntities, String chave, String senha) throws Exception {
        for(var pessoaEntiy : pessoaEntities){
            if((pessoaEntiy.getCpf().equals(chave) || pessoaEntiy.getEmail().equals(chave)) && pessoaEntiy.getSenha().equals(HashUtil.gerarHash(senha))){
                return;
            };
        }

       throw new Exception("Nao foi possivel Logar");
    }
}
