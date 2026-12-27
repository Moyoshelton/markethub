package pl.vistula.markethub;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@NotBlank @Column(nullable=false) private String name;
@NotNull @DecimalMin("0.0") @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
@NotBlank @Size(min=3,max=3) @Column(nullable=false,length=3) private String currency="PLN";
public Product(){} public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;} public String getCurrency(){return currency;} public void setCurrency(String v){currency=v;}
}
