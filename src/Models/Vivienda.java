package Models;

import java.time.LocalDate;

public class Vivienda {
    private int codigo;
    private static int contadorViviendas = 0;
    private String nombre;
    private String localidad;
    private String direccion;
    private int numHuespedes;
    private double precioNoche;
    private LocalDate noDisponibleInicio;
    private LocalDate noDisponibleFin;
    private Reserva reserva1;
    private Reserva reserva2;

    public Vivienda(String nombre, String localidad, String direccion, int numHuespedes, double precioNoche) {
        contadorViviendas++;
        this.codigo = contadorViviendas;
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.numHuespedes = numHuespedes;
        this.precioNoche = precioNoche;
        this.noDisponibleInicio = null;
        this.noDisponibleFin = null;
        this.reserva1 = null;
        this.reserva2 = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public static int getContadorViviendas() {
        return contadorViviendas;
    }

    public static void setContadorViviendas(int contadorViviendas) {
        Vivienda.contadorViviendas = contadorViviendas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumHuespedes() {
        return numHuespedes;
    }

    public void setNumHuespedes(int numHuespedes) {
        this.numHuespedes = numHuespedes;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public LocalDate getNoDisponibleInicio() {
        return noDisponibleInicio;
    }

    public void setNoDisponibleInicio(LocalDate noDisponibleInicio) {
        this.noDisponibleInicio = noDisponibleInicio;
    }

    public LocalDate getNoDisponibleFin() {
        return noDisponibleFin;
    }

    public void setNoDisponibleFin(LocalDate noDisponibleFin) {
        this.noDisponibleFin = noDisponibleFin;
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

    public String usuarioReserva1() {
        String titular = "";
        if (reserva1 != null) {
            titular = reserva1.titularReserva();
        }
        return titular;
    }

    public String usuarioReserva2() {
        String titular = "";
        if (reserva2 != null) {
            titular = reserva2.titularReserva();
        }
        return titular;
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

    public String pintaVivienda() {
        return """
                ╭──────────────────────────────────────────╮
                │  🏠 TU VIVIENDA                          │
                ├──────────────────────────────────────────┤
                │  • Nombre:            %-18s │
                │  • Localidad:         %-18s │
                │  • Precio por noche:  %-18.2f │
                │  • Num huespedes:     %-18d │
                │  • Direccion:         %-18s │
                ╰──────────────────────────────────────────╯
                """.formatted(nombre, localidad, precioNoche, numHuespedes, direccion);
    }

    public boolean cabenHuespedes(int huespedes) {
        return huespedes <= this.numHuespedes;
    }

    // Comprueba si esta libre entre dos fechas (ignorando opcionalmente una reserva al modificar)
    public boolean estaLibre(LocalDate entrada, LocalDate salida) {
        return estaLibreExcluyendo(entrada, salida, null);
    }

    public boolean estaLibreExcluyendo(LocalDate entrada, LocalDate salida, Reserva reservaIgnorada) {
        if (reserva1 != null && reserva1 != reservaIgnorada
                && !entrada.isAfter(reserva1.getFechaSalida())
                && !salida.isBefore(reserva1.getFechaEntrada())) {
            return false;
        }
        if (reserva2 != null && reserva2 != reservaIgnorada
                && !entrada.isAfter(reserva2.getFechaSalida())
                && !salida.isBefore(reserva2.getFechaEntrada())) {
            return false;
        }
        if (noDisponibleInicio != null && noDisponibleFin != null
                && !entrada.isAfter(noDisponibleFin)
                && !salida.isBefore(noDisponibleInicio)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "=== Alojamiento con ID: " + codigo + " ===\n"
                + "Vivienda: " + nombre + "\n"
                + "Dirección: " + direccion + "\n"
                + "Número de huéspedes máximo: " + numHuespedes + "\n"
                + "Precio por noche: " + precioNoche + " €";
    }
}