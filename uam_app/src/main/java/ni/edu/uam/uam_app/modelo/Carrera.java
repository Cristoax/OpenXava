package ni.edu.uam.uam_app.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.*;

@Entity
@Getter
@Setter

public class Carrera {

    @Id
    private String id;
    @Column (name = "Descripcion", length = 100, nullable = false)
    @Required(message = "Descripcion no puede quedar vacio...")
    private String descripcion;
    @Column (name = "Nombre", length = 50, nullable = false)
    @Required (message = "Nombre no puede quedar vacio...")
    private String nombre;

}
