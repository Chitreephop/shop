package th.ac.utc.shop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private double price;
    private int stock;

    public double getTotalValue() { return price * stock; }

    public String getStockStatus() {
        if (stock == 0) return "OUT";
        if (stock < 15) return "LOW";
        return "OK";
    }
}