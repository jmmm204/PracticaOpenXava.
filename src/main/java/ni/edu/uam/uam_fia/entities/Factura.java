package ni.edu.uam.uam_fia.entities;

import java.time.*;
import java.util.Collection;
import javax.persistence.*;

import ni.edu.uam.uam_fia.facturacion.CalculadorSiguienteNumeroParaAnyo;
import ni.edu.uam.uam_fia.facturacion.Detalle;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.*;
import org.openxava.calculators.*;
import lombok.*;
@Entity @Getter @Setter
@View(members =
"anyo, numero, fecha;" +
"cliente;" +
"detalles;" +
"observaciones")
public class Factura {

    @Id
    @GeneratedValue(generator = "system-uuid")
    @Hidden
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    @Column(length = 32)
    String oid;

    @Column(length=4)
    @DefaultValueCalculator(value = CalculadorSiguienteNumeroParaAnyo.class,
    properties = @PropertyValue(name="anyo"))
    int anyo;

    @Column(length=6)
    int numero;

    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    LocalDate fecha;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @ReferenceView("Simple")
    Cliente cliente;

    @ElementCollection
    @ListProperties("producto.nombre, producto.descripcion, cantidad")
    Collection<Detalle> detalles;

    @TextArea
    String observaciones;
}