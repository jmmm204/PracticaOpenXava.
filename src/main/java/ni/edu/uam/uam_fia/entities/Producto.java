package ni.edu.uam.uam_fia.entities;

import javax.persistence.*;
import lombok.*;
import org.apache.logging.log4j.core.config.plugins.validation.constraints.Required;
import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.Files;
import org.openxava.annotations.Money;
import org.openxava.annotations.TextArea;

import java.math.BigDecimal;

@Entity @Getter @Setter
public class Producto {
    @Id
    @Column(length = 9)
    int numero;

    @Column(length = 50)
    @Required
    String descripcion;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @DescriptionsList
    Categoria categoria;

    @Money
    BigDecimal precio;

    @Files
    @Column(length = 32)
    String fotos;

    @TextArea
    String observaciones;
}