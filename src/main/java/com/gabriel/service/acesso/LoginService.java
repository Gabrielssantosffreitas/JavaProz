package com.gabriel.service.acesso;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.record.ConsultarPessoaResponseDTO;
import com.gabriel.record.ConsutarPessoasEmailouCpfeSenhaRequest;
import com.gabriel.repository.ConsultaRepository;
import com.gabriel.util.HashUtil;


import java.security.NoSuchAlgorithmException;
import java.util.List;

public class LoginService {
    public  static ConsultarPessoaResponseDTO login(ConsutarPessoasEmailouCpfeSenhaRequest request) throws Exception {

        var requestCriptografado = new ConsutarPessoasEmailouCpfeSenhaRequest(request.chave(),HashUtil.gerarHash(request.senha()));


        var resultado = ConsultaRepository.consultarPessoaEmailouCpfeSenha(requestCriptografado);
        if ( resultado!= null){

        }else{
            throw new Exception("Cpf ou Email ou Senha estao errados");
        }
        return resultado;

    }
}
