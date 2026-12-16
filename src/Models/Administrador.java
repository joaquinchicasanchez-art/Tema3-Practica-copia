package Models;

public class Administrador {
    private int codigo;
    private String usuario;
    private String contrasenia;
    private String email;
    private String direccion;
    private String tlf;

    public Administrador() {
        this.codigo = 1;
        this.usuario = "carlos";
        this.contrasenia = "1234";
        this.email = "carlos@plataforma.com";
        this.direccion = "Oficina Central";
        this.tlf = "600000000";
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String pintaAdministrador() {
        return """
                ╭──────────────────────────────────────────╮
                │  🛡️ PERFIL DE ADMINISTRADOR              │
                ├──────────────────────────────────────────┤
                │  • Usuario:   %-26s │
                │  • Email:     %-26s │
                │  • Teléfono:  %-26s │
                │  • Dirección: %-26s │
                ╰──────────────────────────────────────────╯
                """.formatted(usuario, email, tlf, direccion);
    }

    @Override
    public String toString() {
        return "=== Administrador con ID: " + codigo + " ===\n"
                + "Usuario: " + usuario + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + tlf + "\n"
                + "Dirección: " + direccion;
    }
}