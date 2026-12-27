package pl.vistula.markethub;
import org.springframework.beans.factory.annotation.Value; import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory; import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient; import org.springframework.web.client.RestClientException;
import java.time.Duration; import java.util.List;
@Service public class PartnerCatalogService {
private final RestClient client;
public PartnerCatalogService(@Value("${partner.api.base-url}") String baseUrl){
SimpleClientHttpRequestFactory factory=new SimpleClientHttpRequestFactory();
factory.setConnectTimeout(Duration.ofSeconds(2)); factory.setReadTimeout(Duration.ofSeconds(3));
this.client=RestClient.builder().baseUrl(baseUrl).requestFactory(factory).build();
}
public List<PartnerProduct> fetchProducts(){try{List<PartnerProduct> result=client.get().uri("/api/products").retrieve().body(new ParameterizedTypeReference<List<PartnerProduct>>(){});return result==null?List.of():result;}catch(RestClientException ex){return List.of();}}
}
