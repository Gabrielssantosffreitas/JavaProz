package com.gabriel.service.acesso;
import com.gabriel.exception.PessoaNaoEncontradaException;
import com.gabriel.exception.SenhaForteException;
import com.gabriel.record.AutualisarRequestDTO;
import com.gabriel.repository.AutualisarRepository;
import com.gabriel.util.HashUtil;
import com.gabriel.util.RegexUtil;
import java.security.NoSuchAlgorithmException;

public class AutualisarService {
  public  static void atulisar (AutualisarRequestDTO DTO) throws NoSuchAlgorithmException {
      if (RegexUtil.eSenhaForte(DTO.senha())) {
          var DTOSenhaCriptcrafia = new AutualisarRequestDTO(HashUtil.gerarHash(DTO.senha()), DTO.email());

          if (!AutualisarRepository.atualizarPessoa(DTOSenhaCriptcrafia)){
            throw new PessoaNaoEncontradaException();
          }

      }else {
          throw new SenhaForteException();
      }
  }
}
