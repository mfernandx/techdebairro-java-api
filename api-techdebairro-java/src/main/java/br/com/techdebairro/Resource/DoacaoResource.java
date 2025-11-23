package br.com.techdebairro.Resource;

import br.com.techdebairro.DTO.DoacaoDTO;
import br.com.techdebairro.Service.DoacaoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.Map;

@Path("/doacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)


public class DoacaoResource {

    @Inject
    DoacaoService doacaoService;

    @POST
    public Response registrarSolicitacaoDoacao (DoacaoDTO doacaoDTO){
        try{
            doacaoService.registraSolicitacaoDoacao(doacaoDTO);
            return Response.status(Response.Status.CREATED).entity(Map.of("mensagem","Solicitação de doação registrada com sucesso!!")).build();

        } catch (SQLException e) {//erro de conexão com a base
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(Map.of("mensagem","Erro com a base de dados!!")).build();

        } catch (IllegalArgumentException e) { //erro de dados na validação
            return Response.status(422).entity(Map.of("erro",e.getMessage())).build();
        }
    }
}
