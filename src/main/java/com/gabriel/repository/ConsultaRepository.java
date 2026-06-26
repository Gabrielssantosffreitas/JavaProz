package com.gabriel.repository;

import com.gabriel.entity.PessoaEntity;
import com.gabriel.record.ConsultarPessoaResponseDTO;
import com.gabriel.record.ConsutarPessoasEmailouCpfeSenhaRequest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ConsultaRepository {
     public static List<ConsultarPessoaResponseDTO> consultarPessoaNome (String nome){
         List<ConsultarPessoaResponseDTO> listaPessoasResponseDTO = new LinkedList<>();
         try (
                 var cn = ConexaoDataBaseRepository.connection();
                 var ps = cn.prepareStatement("SELECT * FROM PESSOA WHERE nome = ?")
         ){
                ps.setString(1,nome);

                try(var rs = ps.executeQuery()){
                    while (rs.next()){
                         listaPessoasResponseDTO.add(new ConsultarPessoaResponseDTO(rs.getString("nome"),rs.getString("cpf"),rs.getString("email")));
                    }
                }catch (Exception e){ throw new RuntimeException(e);}

            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }

         return listaPessoasResponseDTO;
     }

    public static ConsultarPessoaResponseDTO consultarPessoaEmailouCpfeSenha (ConsutarPessoasEmailouCpfeSenhaRequest request){
        ConsultarPessoaResponseDTO pessoa = null;
        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement("SELECT * FROM PESSOA WHERE (cpf = ? OR email = ?) AND senha = ?")
        ){
            ps.setString(1,request.chave());
            ps.setString(2, request.chave());
            ps.setString(3, request.senha());

            try(var rs = ps.executeQuery()){
                if(rs.next()){

                    pessoa = new ConsultarPessoaResponseDTO(rs.getString("nome"),rs.getString("cpf"),rs.getString("email"));

                }else {
                    return null;
                }
            }catch (Exception e){ e.printStackTrace();}

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return pessoa;
    }

    public static List<ConsultarPessoaResponseDTO> consultarTodasPessoas() {

        List<ConsultarPessoaResponseDTO> pessoas = new LinkedList<>();

        try (
                var cn = ConexaoDataBaseRepository.connection();
                var ps = cn.prepareStatement("SELECT * FROM PESSOA");
                var rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                pessoas.add(new ConsultarPessoaResponseDTO(rs.getString("nome"),rs.getString("cpf"),rs.getString("email")));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return pessoas;
    }
}

