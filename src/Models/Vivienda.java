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

    //Constructor

    public Vivienda(String nombre, String localidad, String direccion, int numHuespedes, double precioNoche) {
        contadorViviendas++;
        codigo = contadorViviendas;
        this.nombre = nombre;
        this.localidad = localidad;
        this.direccion = direccion;
        this.numHuespedes = numHuespedes;
        this.precioNoche = precioNoche;
        noDisponibleInicio = null;
        noDisponibleFin = null;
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


    //Otros metodos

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

    //Guarda la reserva en el primer hueco libre de la vivienda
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

    //Quita la reserva de la vivienda, comparando si es el mismo objeto
    //Devuelve false si la vivienda no tenia esa reserva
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

    public String pintaVivienda() {
        return """
                ╭──────────────────────────────────────────╮
                │  👤 TU VIVIENDA                          │
                ├──────────────────────────────────────────┤
                │  • Nombre:            %s                 │
                │  • Localidad:         %s                 │
                │  • Precio por noche:  %.2f               │
                │  • Num huespedes:     %d                 │
                │  • Direccion:         %s                 │
                ╰──────────────────────────────────────────╯
                """.formatted(nombre, localidad, precioNoche, numHuespedes, direccion);
    }

    public boolean cabenHuespedes(int huespedes) {
        return huespedes <= this.numHuespedes;
    }

    //Dice si la vivienda esta libre entre las dos fechas
    //No esta libre si se solapa con alguna reserva o con el periodo no disponible
    public boolean estaLibre(LocalDate entrada, LocalDate salida) {
        //Miramos si se solapa con la primera reserva
        if (reserva1 != null && !entrada.isAfter(reserva1.getFechaSalida())
                && !salida.isBefore(reserva1.getFechaEntrada())) {
            return false;
        }
        //Miramos si se solapa con la segunda reserva
        if (reserva2 != null && !entrada.isAfter(reserva2.getFechaSalida())
                && !salida.isBefore(reserva2.getFechaEntrada())) {
            return false;
        }
        //Miramos si se solapa con el periodo que ha marcado el propietario
        if (noDisponibleInicio != null && !entrada.isAfter(noDisponibleFin)
                && !salida.isBefore(noDisponibleInicio)) {
            return false;
        }
        return true;
    }

    //toString
    @Override
    public String toString() {
        return "=== Alojamiento con ID: " + codigo + " ===\n"
                + "Vivienda: " + nombre + "\n"
                + "Dirección: " + direccion + "\n"
                + "Número de huéspedes máximo: " + numHuespedes + "\n"
                + "Precio por noche: " + precioNoche + " €";
    }

}
