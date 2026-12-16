package Models;

public class Usuario {

    private int codigo = 0;
    private static int usuarioCreados = 0;
    private String usuario;
    private String contrasenia;
    private String email;
    private String direccion;
    private String tlf;
    private Reserva reserva1;
    private Reserva reserva2;

    public Usuario(String usuario, String contrasenia) {
        usuarioCreados++;
        this.codigo = usuarioCreados;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.email = "";
        this.direccion = "";
        this.tlf = "";
        this.reserva1 = null;
        this.reserva2 = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public static int getUsuarioCreados() {
        return usuarioCreados;
    }

    public static void setUsuarioCreados(int usuarioCreados) {
        Usuario.usuarioCreados = usuarioCreados;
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

    public Reserva getReserva1() {
        return reserva1;
    }

    public void setReserva1(Reserva reserva1) {
        this.reserva1 = reserva1;
    }

    public Reserva getReserva2() {
        return reserva2;
    }

    public void setReserva2(Reserva reserva2) {
        this.reserva2 = reserva2;
    }

    public static boolean crearUsuarios() {
        return usuarioCreados < 2;
    }

    public static boolean hayUsuarios() {
        return usuarioCreados > 0;
    }

    public boolean tieneHuecoReserva() {
        return reserva1 == null || reserva2 == null;
    }

    public boolean anadirReserva(Reserva reserva) {
        if (reserva1 == null) {
            reserva1 = reserva;
            return true;
        }
        if (reserva2 == null) {
            reserva2 = reserva;
            return true;
        }
        return false;
    }

    public boolean quitarReserva(Reserva reserva) {
        if (reserva1 == reserva) {
            reserva1 = null;
            return true;
        }
        if (reserva2 == reserva) {
            reserva2 = null;
            return true;
        }
        return false;
    }

    public Reserva buscarReservaPorCodigo(int codigoReserva) {
        if (reserva1 != null && reserva1.getCodigo() == codigoReserva) {
            return reserva1;
        }
        if (reserva2 != null && reserva2.getCodigo() == codigoReserva) {
            return reserva2;
        }
        return null;
    }

    public String verReservas() {
        String reservas = "";
        if (reserva1 != null) {
            reservas += reserva1.toString();
        }
        if (reserva2 != null) {
            if (reserva1 != null) reservas += "\n\n";
            reservas += reserva2.toString();
        }
        if (reserva1 == null && reserva2 == null) {
            reservas = "No hay reservas realizadas";
        }
        return reservas;
    }

    public String pintaUsuario() {
        return """
                ╭──────────────────────────────────────────╮
                │  👤 PERFIL DE USUARIO                    │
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
        return "=== Usuario con ID: " + codigo + " ===\n"
                + "Usuario: " + usuario + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + tlf + "\n"
                + "Dirección: " + direccion;
    }
}