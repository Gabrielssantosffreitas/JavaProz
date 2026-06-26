package com.gabriel.service.acesso;

import com.gabriel.record.ConsultarPessoaResponseDTO;
import com.gabriel.repository.ConsultaRepository;

import java.util.List;

public class ListarServices {
    public static List<ConsultarPessoaResponseDTO> listar (){
        return ConsultaRepository.consultarTodasPessoas();
    }
}
