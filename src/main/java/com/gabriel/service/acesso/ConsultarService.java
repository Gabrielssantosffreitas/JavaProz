package com.gabriel.service.acesso;

import com.gabriel.record.ConsultarPessoaResponseDTO;
import com.gabriel.repository.ConsultaRepository;

import java.util.List;

public class ConsultarService{
    public static List<ConsultarPessoaResponseDTO> consultar(String nome){
        return ConsultaRepository.consultarPessoaNome(nome);
    }

}
