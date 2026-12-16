package Models;

public class Propietario {
    private int codigo = 0;
    private static int propietariosCreados = 0;
    private String propietario;
    private String contrasenia;
    private String email;
    private String direccion;
    private String tlf;
    private Vivienda vivienda1;

    public Propietario(String propietario, String contrasenia) {
        propietariosCreados++;
        this.codigo = propietariosCreados;
        this.propietario = propietario;
        this.contrasenia = contrasenia;
        this.direccion = "";
        this.tlf = "";
        this.email = "";
        this.vivienda1 = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public static int getPropietariosCreados() {
        return propietariosCreados;
    }

    public static void setPropietariosCreados(int propietariosCreados) {
        Propietario.propietariosCreados = propietariosCreados;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTlf() {
        return tlf;
    }

    public void setTlf(String tlf) {
        this.tlf = tlf;
    }

    public Vivienda getVivienda1() {
        return vivienda1;
    }

    public void setVivienda1(Vivienda vivienda1) {
        this.vivienda1 = vivienda1;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static boolean crearPropietarios() {
        return propietariosCreados < 2;
    }

    public static boolean haypropietarios() {
        return propietariosCreados > 0;
    }

    public String mostrarViviendas() {
        if (vivienda1 == null) {
            return "No hay viviendas disponibles";
        }
        return vivienda1.toString();
    }

    public String verReservasViviendas() {
        if (vivienda1 == null) {
            return "No hay viviendas creadas";
        }
        String resViv = "";
        if (vivienda1.getReserva1() != null) {
            resViv += vivienda1.getReserva1().toString();
        }
        if (vivienda1.getReserva2() != null) {
            if (vivienda1.getReserva1() != null) resViv += "\n\n";
            resViv += vivienda1.getReserva2().toString();
        }
        if (resViv.isEmpty()) {
            return "No hay reservas realizadas en esta vivienda";
        }
        return resViv;
    }

    public String pintaPropietario() {
        return """
                ╭──────────────────────────────────────────╮
                │  👤 PERFIL DE PROPIETARIO                │
                ├──────────────────────────────────────────┤
                │  • Nombre:    %-26s │
                │  • Email:     %-26s │
                │  • Teléfono:  %-26s │
                │  • Dirección: %-26s │
                ╰──────────────────────────────────────────╯
                """.formatted(propietario, email, tlf, direccion);
    }

    @Override
    public String toString() {
        return "=== Propietario con ID: " + codigo + " ===\n"
                + "Nombre: " + propietario + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + tlf + "\n"
                + "Dirección: " + direccion;
    }
}