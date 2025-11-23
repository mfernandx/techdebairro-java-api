package br.com.techdebairro.Service;

import br.com.techdebairro.DTO.EstudanteDTO;
import br.com.techdebairro.Repository.EstudanteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.sql.SQLException;

@ApplicationScoped
public class EstudanteService {

    @Inject
    EstudanteRepository estudanteRepository;


    public void registraEstudante (EstudanteDTO estudanteDTO) throws SQLException{

        validaEstudante(estudanteDTO);
        estudanteRepository.cadastrarEstudanteBD(estudanteDTO);
    }

    public EstudanteDTO login(String email, String senha) throws SQLException {

        EstudanteDTO estudante = estudanteRepository.buscarPorLogin(email,senha);

        if (estudante == null) {
            throw new IllegalArgumentException("Estudante não encontrado.");
        }

        if (!estudante.getSenha().equals(senha)) {
            throw new IllegalArgumentException("Senha incorreta.");
        }

        return estudante;
    }

    public void excluirEstudante (String email, String senha) throws SQLException{

        if (email == null || email.isEmpty() || senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("E-mail e senha são obrigatórios.");
        }

        EstudanteDTO estudante = estudanteRepository.buscarPorLogin(email, senha);

        if (estudante == null){
            throw new IllegalArgumentException("Email ou senha incorretos!");
        }

        estudanteRepository.deletarEstudanteBD(email, senha);



    }

    public void atualizarEndereco(String email, String senha, String cep, String cidade, String bairro, String rua, int numero, String complemento) throws SQLException {

        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("O e-mail atual é obrigatório.");
        }
        if (senha == null || senha.isEmpty()){
            throw new IllegalArgumentException("A senha atual é obrigatória");
        }
        if (cep == null || cep.isEmpty()) {
            throw new IllegalArgumentException("O novo CEP é obrigatório.");
        }
        if (cidade == null || cidade.isEmpty()) {
            throw new IllegalArgumentException("A nova cidade é obrigatória.");
        }
        if (bairro == null || bairro.isEmpty()){
            throw new IllegalArgumentException("O novo bairro é obrigatório. ");
        }
        if (rua == null || rua.isEmpty()) {
            throw new IllegalArgumentException("A nova rua é obrigatória.");
        }
        if (numero <= 0 ) {
            throw new IllegalArgumentException("O novo número é obrigatória.");
        }

        estudanteRepository.alterarDadosEnderecoBD(email, senha, cep, cidade, bairro, rua, numero, complemento);

    }


    public void validaEstudante (EstudanteDTO estudanteDTO){
        if (estudanteDTO==null || estudanteDTO.getNomeEstudante().isEmpty() ){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getCpf().isEmpty()){
            throw new IllegalArgumentException("CPF inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getGrauEscolaridade().isEmpty()){
            throw new IllegalArgumentException("Grau de escolaridade inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getTelefone().isEmpty()){
            throw new IllegalArgumentException("Telefone inválido");
        }
        if (estudanteDTO==null || estudanteDTO.getEmail().isEmpty()){
            throw new IllegalArgumentException("E-mail inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getSenha().isEmpty()){
            throw new IllegalArgumentException("Senha inválida!");
        }
        if (estudanteDTO==null || estudanteDTO.getEndereco().getCep().isEmpty()){
            throw new IllegalArgumentException("CEP inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getEndereco().getCidade().isEmpty()){
            throw new IllegalArgumentException("Cidade inválida!");
        }
        if (estudanteDTO==null || estudanteDTO.getEndereco().getBairro().isEmpty()){
            throw new IllegalArgumentException("Bairro inválido!");
        }
        if (estudanteDTO==null || estudanteDTO.getEndereco().getRua().isEmpty()){
            throw new IllegalArgumentException("Rua inválida!");
        }
        if (estudanteDTO==null || estudanteDTO.getEndereco().getNumero() <= 0){
            throw new IllegalArgumentException("Número inválido!");
        }
    }

}

