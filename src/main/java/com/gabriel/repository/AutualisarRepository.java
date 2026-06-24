package com.gabriel.repository;

import com.gabriel.entity.PessoaEntity;

public class AutualisarRepository {
    public static String atualizarPessoa(PessoaEntity pessoa) {

        String sql = """
            UPDATE PESSOA
            SET  senha = ?
            WHERE email = ?
            """;

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, pessoa.getSenha());
            ps.setString(3, pessoa.getEmail());

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                return "Cadastro atualizado.";
            }

            return "Pessoa não encontrada.";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
