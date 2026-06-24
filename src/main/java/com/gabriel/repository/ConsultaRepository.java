package com.gabriel.repository;

import com.gabriel.entity.PessoaEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaRepository {
     public static PessoaEntity consultarPessoaNome (String nome){
         PessoaEntity pessoa = null;
         try (
                 var cn = ConexaoDataBaseRepository.connection();
                 var ps = cn.prepareStatement("SELECT * FROM PESSOA WHERE nome = ?")
         ){
                ps.setString(1,nome);

                try(var rs = ps.executeQuery()){
                    if(rs.next()){
                         pessoa = PessoaEntity.builder()
                                 .nome(rs.getString("nome"))
                                 .email(rs.getString("email"))
                                 .cpf(rs.getString("cpf"))
                                 .senha(rs.getString("senha"))
                                 .build();
                    }
                }catch (Exception e){ e.printStackTrace();}

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

         return pessoa;
     }

    public static PessoaEntity consultarPessoaEmailouCpfeSenha (String chave, String senha){
        PessoaEntity pessoa = null;
        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement("SELECT * FROM PESSOA WHERE (cpf = ? OR email = ?) AND senha = ?")
        ){
            ps.setString(1,chave);
            ps.setString(2,chave);
            ps.setString(3,senha);

            try(var rs = ps.executeQuery()){
                if(rs.next()){
                    pessoa = PessoaEntity.builder()
                            .nome(rs.getString("nome"))
                            .email(rs.getString("email"))
                            .cpf(rs.getString("cpf"))
                            .senha(rs.getString("senha"))
                            .build();
                }else {
                    return null;
                }
            }catch (Exception e){ e.printStackTrace();}

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return pessoa;
    }

    public static List<PessoaEntity> consultarTodasPessoas() {

        List<PessoaEntity> pessoas = new ArrayList<>();

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement("SELECT * FROM PESSOA");
                var rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                PessoaEntity pessoa = PessoaEntity.builder()
                        .nome(rs.getString("nome"))
                        .email(rs.getString("email"))
                        .cpf(rs.getString("cpf"))
                                .build();

                pessoas.add(pessoa);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return pessoas;
    }
}

