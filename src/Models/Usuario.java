package Models;

import java.time.LocalDate;

public class Usuario {

    //Creacion de los atributos
    private int codigo = 0;
    private static int usuarioCreados = 0;
    private String usuario;
    private String contrasenia;
    private String email;
    private String direccion;
    private String tlf;
    private boolean esAdmin;
    private Reserva reserva1;
    private Reserva reserva2;

    //Constructor
    public Usuario(String usuario, String contrasenia) {
        usuarioCreados++;
        this.codigo = usuarioCreados;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        email = "";
        esAdmin = false;
        direccion = "";
        tlf = "";
        reserva1 = null;
        reserva2 = null;
    }

    //Getters y setters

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

    public boolean isEsAdmin() {
        return esAdmin;
    }

    public void setEsAdmin(boolean esAdmin) {
        this.esAdmin = esAdmin;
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


    //Otros metodos

    //Metodo para saber si se pueden crear usuarios o ya hemos llegado al maximo
    public static boolean crearUsuarios() {
        if (usuarioCreados >= 2) return false;
        return true;
    }

    public static boolean hayUsuarios() {
        if (usuarioCreados == 0) return false;
        return true;
    }

    //Guarda la reserva en el primer hueco libre del usuario
    //Devuelve false si ya tiene las dos reservas y no se puede guardar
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

    //Quita la reserva del usuario, comparando si es el mismo objeto
    //Devuelve false si el usuario no tenia esa reserva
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

    public String verReservas() {
        String reservas = "";
        if (reserva1 != null) {
            reservas += "Reserva " + reserva1.getCodigo() + ", usuario: "
                    + usuario + ", vivienda: " + reserva1.getVivienda().getNombre();
        }
        if (reserva2 != null) {
            //Si ya hay una reserva escrita, la segunda va en otra linea
            if (reserva1 != null) reservas += "\n";
            reservas += "Reserva " + reserva2.getCodigo() + ", usuario: "
                    + usuario + ", vivienda: " + reserva2.getVivienda().getNombre();
        }
        if (reserva1 == null && reserva2 == null) {
            reservas = "No hay reservas realizadas";
        }
        return reservas;
    }

    public String pintaUsuario() { //No se muestra contraseña porque seria fallo de seguridad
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


    //toString
    @Override
    public String toString() {
        return "=== Usuario con ID: " + codigo + " ===\n"
                + "Usuario: " + usuario + "\n"
                + "Email: " + email + "\n"
                + "Teléfono: " + tlf + "\n"
                + "Dirección: " + direccion;
    }
}
