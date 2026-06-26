package com.gabriel.repository;

public class ExcluirRepository {

    public static boolean deletarPessoa(String cpf) {

        String sql = "DELETE FROM PESSOA WHERE cpf = ?";

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, cpf);

            int linhas = ps.executeUpdate();

                return linhas > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
