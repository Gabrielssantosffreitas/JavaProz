package com.gabriel.service.acesso;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.util.HashUtil;
import com.gabriel.util.RegexUtil;
import java.util.List;

public class CadastroService {
    public  static void cadastro (List<PessoaEntity> pessoaEntities, PessoaEntity pessoaEntity) throws Exception {
        if(pessoaEntity.getNome().isEmpty()){
           throw new Exception("Nome vasio");
        } else if (!RegexUtil.eCpf(pessoaEntity.getCpf())) {
            throw new Exception("Cpf invalido");
        } else if (!RegexUtil.eEmail(pessoaEntity.getEmail())) {
            throw new Exception("Email invalido");
        }else if (!RegexUtil.eSenhaForte(pessoaEntity.getSenha())) {
            throw new Exception("Senha invalido");
        }
        pessoaEntity.setSenha(HashUtil.gerarHash(pessoaEntity.getSenha()));
        pessoaEntities.add(pessoaEntity);
    }
}
