package pl.vistula.markethub;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/products")
public class ProductController {
private final ProductRepository repo; public ProductController(ProductRepository repo){this.repo=repo;}
@GetMapping public List<Product> all(){return repo.findAll();}
@GetMapping("/{id}") public Product one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ProductNotFoundException(id));}
@PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody Product p){p.setName(p.getName().trim());p.setCurrency(p.getCurrency().toUpperCase());return repo.save(p);}
@PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product input){Product p=repo.findById(id).orElseThrow(()->new ProductNotFoundException(id));p.setName(input.getName().trim());p.setPrice(input.getPrice());p.setCurrency(input.getCurrency().toUpperCase());return repo.save(p);}
@DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repo.existsById(id))throw new ProductNotFoundException(id);repo.deleteById(id);}
}
