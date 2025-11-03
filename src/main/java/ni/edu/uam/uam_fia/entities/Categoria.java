package ni.edu.uam.uam_fia.entities;

import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.Files;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Money;
import javax.persistence.*;
import java.math.BigDecimal;

@Entity @Getter @Setter
public class Categoria {
    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    @Column(length = 9)
    String oid;

    @Column(length = 50)
    String descripcion;
}
