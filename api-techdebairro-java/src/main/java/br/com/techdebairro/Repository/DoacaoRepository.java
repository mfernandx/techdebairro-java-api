package br.com.techdebairro.Repository;

import br.com.techdebairro.DTO.DoacaoDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@ApplicationScoped
public class DoacaoRepository {

    @Inject
    DataSource dataSource;

    public void registrarDoacaoBD(DoacaoDTO doacaoDTO) throws SQLException{

        String sql = "insert into t_tdb_doacao (nm_doador,tp_doador,contato_doador,tp_equipamento,marca,modelo,ds_estado) values (?,?,?,?,?,?,?)";

        try(Connection con = dataSource.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){

            preparedStatement.setString(1,doacaoDTO.getNomeDoador());
            preparedStatement.setString(2, doacaoDTO.getTipoDoador());
            preparedStatement.setString(3, doacaoDTO.getContatoDoador());
            preparedStatement.setString(4,doacaoDTO.getEquipamento().getTipoEquipamento());
            preparedStatement.setString(5,doacaoDTO.getEquipamento().getMarca());
            preparedStatement.setString(6,doacaoDTO.getEquipamento().getModelo());
            preparedStatement.setString(7,doacaoDTO.getEquipamento().getDescricaoEstado());

            preparedStatement.executeUpdate();
        }



    }
}
