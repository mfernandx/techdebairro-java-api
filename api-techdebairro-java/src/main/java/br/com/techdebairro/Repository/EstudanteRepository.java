package br.com.techdebairro.Repository;

import br.com.techdebairro.DTO.EnderecoDTO;
import br.com.techdebairro.DTO.EstudanteDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@ApplicationScoped
public class EstudanteRepository {

    @Inject
    DataSource dataSource;

    public void cadastrarEstudanteBD(EstudanteDTO estudanteDTO) throws SQLException {

        String sql = "insert into t_tdb_estudante (nm_estudante,cpf,grau_escolaridade,telefone,email,senha,cep,cidade,bairro,rua,numero,complemento) values (?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {

            preparedStatement.setString(1, estudanteDTO.getNomeEstudante());
            preparedStatement.setString(2, estudanteDTO.getCpf());
            preparedStatement.setString(3, estudanteDTO.getGrauEscolaridade());
            preparedStatement.setString(4, estudanteDTO.getTelefone());
            preparedStatement.setString(5, estudanteDTO.getEmail());
            preparedStatement.setString(6, estudanteDTO.getSenha());
            preparedStatement.setString(7, estudanteDTO.getEndereco().getCep());
            preparedStatement.setString(8, estudanteDTO.getEndereco().getCidade());
            preparedStatement.setString(9, estudanteDTO.getEndereco().getBairro());
            preparedStatement.setString(10, estudanteDTO.getEndereco().getRua());
            preparedStatement.setInt(11, estudanteDTO.getEndereco().getNumero());
            preparedStatement.setString(12, estudanteDTO.getEndereco().getComplemento());

            preparedStatement.executeUpdate();
        }
    }

    public EstudanteDTO buscarPorLogin(String email, String senha) throws SQLException {

        String sql = "select * from t_tdb_estudante WHERE email = ? AND senha = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement preparedStatement = con.prepareStatement(sql)) {

            preparedStatement.setString(1, email.trim());
            preparedStatement.setString(2, senha.trim());

            try (ResultSet resultSet = preparedStatement.executeQuery();) {

                if (resultSet.next()) {
                    EstudanteDTO estudante = new EstudanteDTO();

                    estudante.setNomeEstudante(resultSet.getString("nm_estudante"));
                    estudante.setCpf(resultSet.getString("cpf"));
                    estudante.setGrauEscolaridade(resultSet.getString("grau_escolaridade"));
                    estudante.setTelefone(resultSet.getString("telefone"));
                    estudante.setEmail(resultSet.getString("email"));
                    estudante.setSenha(resultSet.getString("senha"));

                    EnderecoDTO endereco = new EnderecoDTO();
                    endereco.setCep(resultSet.getString("cep"));
                    endereco.setCidade(resultSet.getString("cidade"));
                    endereco.setBairro(resultSet.getString("bairro"));
                    endereco.setRua(resultSet.getString("rua"));
                    endereco.setNumero(resultSet.getInt("numero"));
                    endereco.setComplemento(resultSet.getString("complemento"));

                    estudante.setEndereco(endereco);

                    return estudante;

                } else {
                    System.out.println("Nenhum registro encontrado pelo banco");
                }

            }
        }
        return null;
    }

    public void deletarEstudanteBD(String email, String senha) throws SQLException{

        String sql ="DELETE from t_tdb_estudante WHERE email = ? AND senha = ?";

        try(Connection con = dataSource.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){

            preparedStatement.setString(1,email);
            preparedStatement.setString(2,senha);

            int linhasAfetadas = preparedStatement.executeUpdate();

            if (linhasAfetadas == 0){
                throw new SQLException("Não deletou.");
            }
        }
    }

    public void alterarDadosEnderecoBD(String email, String senha, String novoCep, String novaCidade, String novoBairro, String novaRua, int novoNumero, String novoComplemento) throws SQLException{

        String sql = "UPDATE t_tdb_estudante SET cep = ?, cidade = ?, bairro = ?, rua = ?, numero = ?, complemento = ? WHERE email = ? AND senha = ?";

        try(Connection con = dataSource.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(sql)){

            preparedStatement.setString(1,novoCep);
            preparedStatement.setString(2,novaCidade);
            preparedStatement.setString(3,novoBairro);
            preparedStatement.setString(4,novaRua);
            preparedStatement.setInt(5,novoNumero);
            preparedStatement.setString(6,novoComplemento);
            preparedStatement.setString(7,email.trim());
            preparedStatement.setString(8,senha.trim());

            preparedStatement.executeUpdate();
        }
    }

}
