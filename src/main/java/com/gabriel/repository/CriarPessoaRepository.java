package com.gabriel.repository;

import com.gabriel.entity.PessoaEntity;

import java.sql.SQLException;

public class CriarPessoaRepository {


    public static boolean CriarPessoaRepository(PessoaEntity pessoa){
        String sql = """
                INSERT INTO PESSOA
                (nome, cpf, email, senha)
                VALUES (?, ?, ?, ?)
                """;

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getCpf());
            ps.setString(3, pessoa.getEmail());
            ps.setString(4, pessoa.getSenha());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
