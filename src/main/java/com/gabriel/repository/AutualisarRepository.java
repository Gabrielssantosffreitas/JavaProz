package com.gabriel.repository;

import com.gabriel.record.AutualisarRequestDTO;

public class AutualisarRepository {
    public static boolean atualizarPessoa(AutualisarRequestDTO DTO) {

        String sql = """
            UPDATE PESSOA
            SET  senha = ?
            WHERE email = ?
            """;

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, DTO.senha());
            ps.setString(2, DTO.email());

            int linhas = ps.executeUpdate();

            return linhas > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
