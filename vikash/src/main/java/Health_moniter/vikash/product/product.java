package Health_moniter.vikash.product;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class product {
    private int id;
    private String name;
    private int age;
    private int ph_num;

}
