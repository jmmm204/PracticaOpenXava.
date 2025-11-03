package ni.edu.uam.uam_fia.facturacion;

import javax.persistence.*;
import lombok.*;
import ni.edu.uam.uam_fia.entities.Producto;

@Embeddable @Getter @Setter
public class Detalle {

    int cantidad;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    Producto producto;
}