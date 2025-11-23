package br.com.techdebairro.Resource;

import br.com.techdebairro.DTO.AlteracaoEnderecoDTO;
import br.com.techdebairro.DTO.EnderecoDTO;
import br.com.techdebairro.DTO.EstudanteDTO;
import br.com.techdebairro.DTO.LoginDTO;
import br.com.techdebairro.Service.EstudanteService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.util.Map;

@Path("/estudantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class EstudanteResource {

    @Inject
    EstudanteService estudanteService;

    @POST
    public Response cadastrar(EstudanteDTO estudanteDTO) {
        try {
            estudanteService.registraEstudante(estudanteDTO);
            return Response.status(Response.Status.CREATED).entity(Map.of("mensagem","Estudante cadastrado com sucesso!")).build();

        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(Map.of("mensagem","Erro com a base de dados!!")).build();

        } catch (IllegalArgumentException e) {
            return Response.status(422).entity(Map.of("erro",e.getMessage())).build();
        }
    }

    @POST
    @Path("/login")
    public Response login(LoginDTO loginDTO) {

        try {
            EstudanteDTO estudante = estudanteService.login(loginDTO.getEmail(), loginDTO.getSenha());
            return Response.ok(estudante).build();

        } catch (IllegalArgumentException e) {
            // erro de senha ou email incorreto
            return Response.status(Response.Status.UNAUTHORIZED).entity(Map.of("erro", e.getMessage())).build();

        } catch (Exception e) {
            // erro inesperado
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(Map.of("erro", "Erro interno!")).build();
        }
    }

    @DELETE
    @Path("/excluir")
    public Response excluir(LoginDTO loginDTO){

        try {
            estudanteService.excluirEstudante(loginDTO.getEmail(), loginDTO.getSenha());
            return Response.ok(Map.of("mensagem","Conta excluída com sucesso!")).build();

        } catch (SQLException e){
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(Map.of("erro","Erro com a base de dados!")).build();

        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity(Map.of("erro", e.getMessage())).build();
        }

    }

    @PUT
    @Path("/atualizar")
    public Response alterar (AlteracaoEnderecoDTO alteracaoEnderecoDTO){
        try{
            estudanteService.atualizarEndereco(alteracaoEnderecoDTO.getEmail(), alteracaoEnderecoDTO.getSenha(), alteracaoEnderecoDTO.getCep(), alteracaoEnderecoDTO.getCidade(), alteracaoEnderecoDTO.getBairro(), alteracaoEnderecoDTO.getRua(), alteracaoEnderecoDTO.getNumero(),alteracaoEnderecoDTO.getComplemento());
            return Response.ok(Map.of("mensagem", "Endereço atualizado com sucesso!")).build();

        }catch (IllegalArgumentException e){
            return Response.status(Response.Status.UNAUTHORIZED).entity(Map.of("erro", e.getMessage())).build();

        }catch (SQLException e){
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(Map.of("erro", "Erro ao acessar a base de dados!")).build();
        }


    }
}

