package pl.vistula.markethub;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.GetMapping;
@Controller public class HomeController {
private final ProductRepository local; private final PartnerCatalogService partner;
public HomeController(ProductRepository local,PartnerCatalogService partner){this.local=local;this.partner=partner;}
@GetMapping("/") public String home(Model model){model.addAttribute("localProducts",local.findAll());model.addAttribute("partnerProducts",partner.fetchProducts());return "index";}
}
