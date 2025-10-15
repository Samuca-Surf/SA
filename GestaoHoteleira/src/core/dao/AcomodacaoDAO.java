package core.dao;

import base.connection.ConexaoMySQL;
import base.exception.AcomodacaoException;
import base.exception.PessoaException;
import core.model.Acomodacao;
import core.model.Funcionario;
import core.model.Pessoa;

import java.sql.*;
import java.util.ArrayList;

public class AcomodacaoDAO {

    public ArrayList<Acomodacao> selecionar() throws AcomodacaoException {
        try {
            String sql = "SELECT id, nome, valor_diaria, limite_hospedes, descricao, id_funcionario_responsavel FROM ACOMODACAO";
            Statement declaracao = ConexaoMySQL.get().createStatement();
            ResultSet resultado = declaracao.executeQuery(sql);

            ArrayList<Acomodacao> acomodacoes = new ArrayList<>();
            while (resultado.next()) {
                Funcionario funcionario = new Funcionario();
                funcionario.setId(resultado.getLong("id_funcionario_responsavel"));

                Acomodacao acomodacao = new Acomodacao(
                        resultado.getLong("id"),
                        resultado.getString("nome"),
                        resultado.getDouble("valor_diaria"),
                        resultado.getInt("limite_hospedes"),
                        resultado.getString("descricao"),
                        funcionario
                );
                acomodacoes.add(acomodacao);
            }
            return acomodacoes;
        } catch (SQLException e){
            throw new AcomodacaoException("Erro desconhecido! Por favor, tente novamente mais tarde.");
        }
    }

    public Boolean inserir(Acomodacao acomodacao) throws AcomodacaoException{


        try{
            String sql= "INSERT INTO acomodacao(nome , valor_diaria, limite_hospedes, descricao, id_funcionario_responsavel) " +
                    "VALUES(?, ?, ?, ?, ?)";

            Funcionario funcionario = new Funcionario();
            funcionario.setId(Long.valueOf("id_funcionario_responsavel"));

            PreparedStatement preparacao = ConexaoMySQL.get().prepareStatement(sql);
            preparacao.setString(1, acomodacao.getNome());
            preparacao.setDouble(2, acomodacao.getValorDiaria());
            preparacao.setInt(3, acomodacao.getLimiteHospedes());
            preparacao.setString(4, acomodacao.getDescricao());
            preparacao.setLong(5, funcionario.getId());
            return preparacao.executeUpdate() > 0;

        } catch (SQLException e){
            throw new AcomodacaoException("Erro desconhecido! Por favor, tente novamente mais tarde.");
        }

    }

    


}
