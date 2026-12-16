package Models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Reserva {
    //Formato de fecha dd/MM/yyyy, el mismo para todas las reservas
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int codigo = 0;
    private static int reservasCreadas = 0;
    private Usuario usuario;
    private Vivienda vivienda;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private long numNoches;
    private int numHuespedes;
    private double precioNoche;
    private double precioTotal;

    //Constructor
    public Reserva(int codigo, Usuario usuario, Vivienda vivienda, LocalDate fechaEntrada, LocalDate fechaSalida, int numHuespedes) {
        reservasCreadas++;
        this.codigo = reservasCreadas;
        this.usuario = usuario;
        this.vivienda = vivienda;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numHuespedes = numHuespedes;
        this.numNoches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        this.precioNoche = vivienda.getPrecioNoche();
        this.precioTotal = this.numNoches * this.precioNoche;
    }

    //Getters y setters


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public static int getReservasCreadas() {
        return reservasCreadas;
    }

    public static void setReservasCreadas(int reservasCreadas) {
        Reserva.reservasCreadas = reservasCreadas;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public long getNumNoches() {
        return numNoches;
    }

    public void setNumNoches(long numNoches) {
        this.numNoches = numNoches;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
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

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    //Otros metodos

    public String titularReserva() {
        return usuario.getUsuario();
    }

    //toString
    @Override
    public String toString() {
        return "=== Reserva con ID: " + codigo + " ===\n"
                //Pongo solo el nombre del usuario y de la vivienda, no el objeto entero
                + "Usuario: " + usuario.getUsuario() + "\n"
                + "Vivienda: " + vivienda.getNombre() + " (ID: " + vivienda.getCodigo() + ")\n"
                + "Noches: " + numNoches + "\n"
                //Las fechas las paso a texto con el formato de arriba
                + "Entrada: " + fechaEntrada.format(FORMATO) + "\n"
                + "Salida: " + fechaSalida.format(FORMATO) + "\n"
                + "Huéspedes: " + numHuespedes + "\n"
                + "Precio por noche: " + precioNoche + " € · Precio total: " + precioTotal + " €";
    }

}
