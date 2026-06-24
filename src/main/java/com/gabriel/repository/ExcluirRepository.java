package com.gabriel.repository;

public class ExcluirRepository {

    public static String deletarPessoa(String cpf) {

        String sql = "DELETE FROM PESSOA WHERE cpf = ?";

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, cpf);

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                return "Pessoa deletada com sucesso.";
            }

            return "Pessoa não encontrada.";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
