package e1.istad.springapp2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class ProductControl {
    @GetMapping("/api/product")
    public List<Product> getProducts(){
        return List.of(
                new Product("P001","laptop",1000.00),
                new Product("P002","Monitor",90.00),
                new Product("P003","Telephone",1200.00),
                new Product("P004","Ram",120.00),
                new Product("P005","AirPort",100.00)
        );
    }
}
