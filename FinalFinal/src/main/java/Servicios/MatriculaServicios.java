package servicios;

import com.fasterxml.jackson.databind.ObjectMapper;
import modelo.Matricula;
import org.apache.hc.client5.http.classic.methods.*;
import org.apache.hc.client5.http.entity.EntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import java.util.List;
import java.util.Arrays;
/**
 *
 * @author josth
 */
public class MatriculaServicios {
    private static final String BASE_URL = "https://apirestfinal-antigua.onrender.com/api/pagos";
    private static final ObjectMapper mapper = new ObjectMapper();

    public List<Matricula> getMatriculasPorCarnet(String carnet) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(new HttpGet(BASE_URL + "/carnet/" + carnet))) {
            
            if (response.getCode() == 200) {
                Matricula[] matriculas = mapper.readValue(response.getEntity().getContent(), Matricula[].class);
                return Arrays.asList(matriculas);
            }
            return List.of();
        }
    }

    public void createMatricula(Matricula m) throws Exception {
        HttpPost request = new HttpPost(BASE_URL);
        String json = mapper.writeValueAsString(m);
        request.setEntity(EntityBuilder.create()
                .setText(json)
                .setContentType(ContentType.APPLICATION_JSON)
                .build());

        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(request)) {}
    }

    public void updateMatricula(int id, Matricula m) throws Exception {
        HttpPut request = new HttpPut(BASE_URL + "/" + id);
        String json = mapper.writeValueAsString(m);
        request.setEntity(EntityBuilder.create()
                .setText(json)
                .setContentType(ContentType.APPLICATION_JSON)
                .build());

        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(request)) {}
    }

    public void deleteMatricula(int id) throws Exception {
        HttpDelete request = new HttpDelete(BASE_URL + "/" + id);
        try (CloseableHttpClient client = HttpClients.createDefault();
             CloseableHttpResponse response = client.execute(request)) {}
    }
}