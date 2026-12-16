import Models.Administrador;
import Models.Propietario;
import Models.Reserva;
import Models.Usuario;
import Models.Vivienda;
import Menus.Menus;
import Utils.Utils;
import java.time.LocalDate;

void main() {

    Usuario usuarioRef = null;
    Usuario user1 = null;
    Usuario user2 = null;

    Propietario prop1 = null;
    Propietario prop2 = null;
    Propietario propRef = null;

    Administrador admin = new Administrador();
    Administrador adminRef = null;

    Vivienda vivRef = null;

    String usuario = "", contrasenia = "", usuarioMod, contraseniaMod, contraseniaTecladoMod,
            direccionMod, tlfMod, emailMod, emailTecladoMod = "", nombreViv, localidadViv,
            direccionViv, nombreVivMod, localidadVivMod, direccionVivMod, nombreProp, contraseniaPropTeclado,
            contraseniaProp, direccionProp, tlfProp, emailProp, emailPropTeclado = "",
            adminMod, contraseniaAdminTecladoMod, contraseniaAdminMod, emailAdminTecladoMod = "",
            emailAdminMod, tlfAdminMod, direccionAdminMod;

    int op, op2, opcionUser = 0, opcionProp = 0, opcionAdmin = 0, opcionModPerfil = 0,
            numHuespedesViv = 0, numHuespedesVivMod = 0, opModViv = 0, opcionModVivienda = 0,
            opcionModProp = 0, opcionModAdmin = 0;

    double precioNocheViv = 0, precioNocheVivMod = 0;

    int anio = 0, mes = 0, dia = 0, diasDelMes = 0;
    LocalDate inicio = null, fin = null;

    boolean ejecutar = true, logueado = false;

    String cargarSimulacion;
    do {
        cargarSimulacion = IO.readln("¿Desea cargar datos de simulación (usuario, propietario y vivienda)? (s/n): ").trim();
        if (!cargarSimulacion.equalsIgnoreCase("s") && !cargarSimulacion.equalsIgnoreCase("n")) {
            IO.println("Por favor, responde 's' o 'n'.");
        }
    } while (!cargarSimulacion.equalsIgnoreCase("s") && !cargarSimulacion.equalsIgnoreCase("n"));

    if (cargarSimulacion.equalsIgnoreCase("s")) {
        user1 = new Usuario("lucia", "1234");
        user1.setEmail("lucia@ejemplo.com");
        user1.setTlf("611223344");
        user1.setDireccion("Calle Real 10");

        prop1 = new Propietario("javier", "1234");
        prop1.setEmail("javier@ejemplo.com");
        prop1.setTlf("622334455");
        prop1.setDireccion("Paseo del Salón 5");

        Vivienda vivSimulada = new Vivienda(
                "Piso en Granada",
                "Granada",
                "Pedro Antonio de Alarcón",
                6,
                40.0
        );
        prop1.setVivienda1(vivSimulada);

        IO.println("Datos de simulación cargados: usuario 'lucia', propietario 'javier' y vivienda 'Piso en Granada'. Contraseñas todas 1234");
    }

    do {

        IO.println(Menus.logo());

        do {
            op = Integer.parseInt(IO.readln(Menus.menuInicioSesion() + "👉 Elige una opción: "));

            switch (op) {
                case 1: {
                    if (!Usuario.hayUsuarios()) IO.println("AVISO: No hay usuarios registrados en la aplicacion");
                    if (!Propietario.haypropietarios()) IO.println("AVISO: No hay propietarios registrados en la aplicacion");

                    do {
                        usuario = IO.readln("Introduce usuario: ");
                        contrasenia = IO.readln("Introduce contraseña: ");

                        if (user1 != null && user1.getUsuario().equalsIgnoreCase(usuario) &&
                                user1.getContrasenia().equals(contrasenia)) {
                            usuarioRef = user1;
                            logueado = true;
                        } else if (user2 != null && user2.getUsuario().equalsIgnoreCase(usuario) &&
                                user2.getContrasenia().equals(contrasenia)) {
                            usuarioRef = user2;
                            logueado = true;
                        } else if (prop1 != null && prop1.getPropietario().equalsIgnoreCase(usuario) &&
                                prop1.getContrasenia().equals(contrasenia)) {
                            propRef = prop1;
                            logueado = true;
                        } else if (prop2 != null && prop2.getPropietario().equalsIgnoreCase(usuario) &&
                                prop2.getContrasenia().equals(contrasenia)) {
                            propRef = prop2;
                            logueado = true;
                        } else if (admin.getUsuario().equalsIgnoreCase(usuario) &&
                                admin.getContrasenia().equals(contrasenia)) {
                            adminRef = admin;
                            logueado = true;
                        } else {
                            IO.println("Credenciales incorrectas");
                        }

                    } while (!logueado);

                    break;
                }
                case 2: {
                    if (!Usuario.crearUsuarios() && !Propietario.crearPropietarios()) {
                        IO.println("Lo sentimos, ya has llegado al limite de usuarios y propietarios que se pueden crear");
                    } else {
                        do {
                            op2 = Integer.parseInt(IO.readln("""
                                    ╭────────────────────────────────────╮
                                    │         📝 NUEVO REGISTRO          │
                                    ├────────────────────────────────────┤
                                    │  [1] 👤 Registrarse como usuario   │
                                    │  [2] 🏠 Registrarse como propietario│
                                    ├────────────────────────────────────┤
                                    │  [3] 🔙 Volver                     │
                                    ╰────────────────────────────────────╯
                                    👉 Elige una opción:\s"""));

                            switch (op2) {
                                case 1: {
                                    if (!Usuario.crearUsuarios()) IO.println("No se pueden crear mas usuarios");
                                    else {
                                        IO.println("REGISTRO DE USUARIO");
                                        usuario = IO.readln("Introduce usuario: ");
                                        contrasenia = IO.readln("Introduce contraseña: ");

                                        if (user1 == null) {
                                            user1 = new Usuario(usuario, contrasenia);
                                            usuarioRef = user1;
                                            logueado = true;
                                        } else if (user2 == null) {
                                            user2 = new Usuario(usuario, contrasenia);
                                            usuarioRef = user2;
                                            logueado = true;
                                        }
                                    }
                                    break;
                                }
                                case 2: {
                                    if (!Propietario.crearPropietarios()) IO.println("No se pueden crear mas propietarios");
                                    else {
                                        IO.println("REGISTRO DE PROPIETARIOS");
                                        usuario = IO.readln("Introduce usuario: ");
                                        contrasenia = IO.readln("Introduce contraseña: ");

                                        if (prop1 == null) {
                                            prop1 = new Propietario(usuario, contrasenia);
                                            propRef = prop1;
                                            logueado = true;
                                        } else if (prop2 == null) {
                                            prop2 = new Propietario(usuario, contrasenia);
                                            propRef = prop2;
                                            logueado = true;
                                        }
                                    }
                                    break;
                                }
                                case 3: {
                                    IO.println("Volviendo...");
                                    Utils.pausa(500);
                                    break;
                                }
                                default:
                                    IO.println("Opcion invalida");
                            }

                        } while (op2 != 3 && op2 != 2 && op2 != 1);
                    }
                    break;
                }
                case 3: {
                    ejecutar = false;
                    logueado = true;
                    break;
                }
                default:
                    IO.println("Opcion incorrecta");
            }

        } while (ejecutar && !logueado);

        IO.println(Utils.limpiaPantalla());

        // ==================== MENU DE USUARIO ====================
        if (usuarioRef != null) {
            IO.println("Bienvenido/a %s, busque un alojamiento para sus próximas vacaciones"
                    .formatted(usuarioRef.getUsuario()));

            do {
                IO.println(Menus.menuUsuario());
                opcionUser = Integer.parseInt(IO.readln("Elige opcion (1-6): "));

                switch (opcionUser) {
                    case 1: { // Búsqueda de alojamientos y reserva
                        String ciudadBuscada = IO.readln("Introduzca una ciudad para buscar: ");

                        IO.println("Introduzca la fecha de entrada:");
                        do {
                            anio = Integer.parseInt(IO.readln("Año: "));
                            if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                        } while (anio < 2026 || anio > 2100);
                        do {
                            mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                            if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                        } while (mes < 1 || mes > 12);
                        diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                        do {
                            dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                            if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                        } while (dia < 1 || dia > diasDelMes);
                        LocalDate fechaEntrada = LocalDate.of(anio, mes, dia);

                        IO.println("Introduzca la fecha de salida:");
                        do {
                            anio = Integer.parseInt(IO.readln("Año: "));
                            if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                        } while (anio < 2026 || anio > 2100);
                        do {
                            mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                            if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                        } while (mes < 1 || mes > 12);
                        diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                        do {
                            dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                            if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                        } while (dia < 1 || dia > diasDelMes);
                        LocalDate fechaSalida = LocalDate.of(anio, mes, dia);

                        if (!fechaSalida.isAfter(fechaEntrada)) {
                            IO.println("La fecha de salida debe ser posterior a la de entrada.");
                            break;
                        }

                        int numHuespedes = Integer.parseInt(IO.readln("Introduzca el número de huéspedes: "));
                        IO.println("Buscando alojamientos...\n");

                        Vivienda v1 = (prop1 != null) ? prop1.getVivienda1() : null;
                        Vivienda v2 = (prop2 != null) ? prop2.getVivienda1() : null;

                        boolean v1EnCiudad = v1 != null && v1.getLocalidad().equalsIgnoreCase(ciudadBuscada);
                        boolean v2EnCiudad = v2 != null && v2.getLocalidad().equalsIgnoreCase(ciudadBuscada);

                        if (!v1EnCiudad && !v2EnCiudad) {
                            IO.println("No hay ninguna vivienda en esa localidad.");
                            break;
                        }

                        // Clasificación en los 3 apartados (cada vivienda en uno solo)
                        Vivienda disp1 = null, disp2 = null;
                        Vivienda ocup1 = null, ocup2 = null;
                        Vivienda peq1 = null, peq2 = null;

                        if (v1EnCiudad) {
                            if (!v1.cabenHuespedes(numHuespedes)) {
                                peq1 = v1;
                            } else if (v1.estaLibre(fechaEntrada, fechaSalida)) {
                                disp1 = v1;
                            } else {
                                ocup1 = v1;
                            }
                        }

                        if (v2EnCiudad) {
                            if (!v2.cabenHuespedes(numHuespedes)) {
                                if (peq1 == null) peq1 = v2;
                                else peq2 = v2;
                            } else if (v2.estaLibre(fechaEntrada, fechaSalida)) {
                                if (disp1 == null) disp1 = v2;
                                else disp2 = v2;
                            } else {
                                if (ocup1 == null) ocup1 = v2;
                                else ocup2 = v2;
                            }
                        }

                        if (disp1 != null) {
                            IO.println("Hemos encontrado los siguientes alojamientos con disponibilidad:");
                            IO.println(disp1);
                            if (disp2 != null) IO.println("\n" + disp2);
                            IO.println("");
                        } else {
                            IO.println("No hay alojamientos con disponibilidad en esas fechas.\n");
                        }

                        if (ocup1 != null) {
                            IO.println("Alojamientos sin disponibilidad en esas fechas:");
                            IO.println(ocup1);
                            IO.println("-> No está disponible en las fechas seleccionadas; prueba con otras fechas.");
                            if (ocup2 != null) {
                                IO.println("\n" + ocup2);
                                IO.println("-> No está disponible en las fechas seleccionadas; prueba con otras fechas.");
                            }
                            IO.println("");
                        }

                        if (peq1 != null) {
                            IO.println("Alojamientos para menos huéspedes de los que buscas:");
                            IO.println(peq1);
                            if (peq1.estaLibre(fechaEntrada, fechaSalida)) {
                                IO.println("-> Está disponible en esas fechas, pero no para " + numHuespedes
                                        + " huéspedes (capacidad máxima: " + peq1.getNumHuespedes() + ").");
                            } else {
                                IO.println("-> No tiene capacidad para " + numHuespedes
                                        + " huéspedes (máximo: " + peq1.getNumHuespedes() + ") y además está ocupada en esas fechas.");
                            }
                            if (peq2 != null) {
                                IO.println("\n" + peq2);
                                if (peq2.estaLibre(fechaEntrada, fechaSalida)) {
                                    IO.println("-> Está disponible en esas fechas, pero no para " + numHuespedes
                                            + " huéspedes (capacidad máxima: " + peq2.getNumHuespedes() + ").");
                                } else {
                                    IO.println("-> No tiene capacidad para " + numHuespedes
                                            + " huéspedes (máximo: " + peq2.getNumHuespedes() + ") y además está ocupada en esas fechas.");
                                }
                            }
                            IO.println("");
                        }

                        // Opción de reservar si hay al menos una disponible
                        if (disp1 != null) {
                            String quiereReservar = IO.readln("¿Deseas reservar alguno de los alojamientos disponibles? (s/n): ");
                            if (quiereReservar.equalsIgnoreCase("s")) {
                                if (!usuarioRef.tieneHuecoReserva()) {
                                    IO.println("Has alcanzado el límite máximo de 2 reservas por usuario.");
                                } else {
                                    int idElegido = Integer.parseInt(IO.readln("Introduce el ID del alojamiento a reservar: "));
                                    Vivienda elegida = null;
                                    if (disp1.getCodigo() == idElegido) elegida = disp1;
                                    else if (disp2 != null && disp2.getCodigo() == idElegido) elegida = disp2;

                                    if (elegida == null) {
                                        IO.println("El ID introducido no corresponde a un alojamiento disponible.");
                                    } else if (!elegida.tieneHuecoReserva()) {
                                        IO.println("Esta vivienda ya ha alcanzado el límite máximo de 2 reservas.");
                                    } else {
                                        Reserva nuevaReserva = new Reserva(usuarioRef, elegida, fechaEntrada, fechaSalida, numHuespedes);
                                        usuarioRef.anadirReserva(nuevaReserva);
                                        elegida.anadirReserva(nuevaReserva);
                                        IO.println("¡Reserva realizada con éxito!");
                                        IO.println(nuevaReserva);
                                    }
                                }
                            }
                        }
                        break;
                    }

                    case 2: // Ver reservas
                        Utils.pausa(500);
                        IO.println(usuarioRef.verReservas());
                        break;

                    case 3: { // Modificar o cancelar mis reservas
                        if (usuarioRef.getReserva1() == null && usuarioRef.getReserva2() == null) {
                            IO.println("No tienes reservas para modificar o cancelar.");
                            break;
                        }

                        IO.println(usuarioRef.verReservas());
                        int idRes = Integer.parseInt(IO.readln("\nIntroduce el ID de la reserva a gestionar (0 para volver): "));
                        if (idRes == 0) break;

                        Reserva resGestion = usuarioRef.buscarReservaPorCodigo(idRes);
                        if (resGestion == null) {
                            IO.println("No se ha encontrado ninguna reserva tuya con ese ID.");
                            break;
                        }

                        int opGestionRes = Integer.parseInt(IO.readln("""
                                1.- Modificar fechas o huéspedes
                                2.- Cancelar reserva
                                3.- Volver
                                Elige una opción:\s"""));

                        if (opGestionRes == 1) {
                            IO.println("Nueva fecha de entrada:");
                            do {
                                anio = Integer.parseInt(IO.readln("Año: "));
                                if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                            } while (anio < 2026 || anio > 2100);
                            do {
                                mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                                if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                            } while (mes < 1 || mes > 12);
                            diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                            do {
                                dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                                if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                            } while (dia < 1 || dia > diasDelMes);
                            LocalDate nuevaEntrada = LocalDate.of(anio, mes, dia);

                            IO.println("Nueva fecha de salida:");
                            do {
                                anio = Integer.parseInt(IO.readln("Año: "));
                                if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                            } while (anio < 2026 || anio > 2100);
                            do {
                                mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                                if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                            } while (mes < 1 || mes > 12);
                            diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                            do {
                                dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                                if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                            } while (dia < 1 || dia > diasDelMes);
                            LocalDate nuevaSalida = LocalDate.of(anio, mes, dia);

                            int nuevosHuespedes = Integer.parseInt(IO.readln("Nuevo número de huéspedes: "));

                            Vivienda vivRes = resGestion.getVivienda();
                            if (!nuevaSalida.isAfter(nuevaEntrada)) {
                                IO.println("La fecha de salida debe ser posterior a la de entrada.");
                            } else if (!vivRes.cabenHuespedes(nuevosHuespedes)) {
                                IO.println("La vivienda no admite tantos huéspedes.");
                            } else if (!vivRes.estaLibreExcluyendo(nuevaEntrada, nuevaSalida, resGestion)) {
                                IO.println("La vivienda no está disponible en esas nuevas fechas.");
                            } else {
                                resGestion.setFechaEntrada(nuevaEntrada);
                                resGestion.setFechaSalida(nuevaSalida);
                                resGestion.setNumHuespedes(nuevosHuespedes);
                                resGestion.recalcularImporte();
                                IO.println("Reserva modificada correctamente:");
                                IO.println(resGestion);
                            }
                        } else if (opGestionRes == 2) {
                            // Cancelar en AMBOS sitios (usuario y vivienda)
                            Vivienda vivRes = resGestion.getVivienda();
                            usuarioRef.quitarReserva(resGestion);
                            vivRes.quitarReserva(resGestion);
                            IO.println("Reserva cancelada correctamente.");
                        }
                        break;
                    }

                    case 4: // Ver perfil
                        IO.println(usuarioRef.pintaUsuario());
                        break;

                    case 5: // Modificar perfil
                        do {
                            IO.println(usuarioRef.pintaUsuario());
                            IO.println(Menus.editarUsuario());
                            opcionModPerfil = Integer.parseInt(IO.readln("👉 Elige una opción: "));

                            switch (opcionModPerfil) {
                                case 1:
                                    usuarioMod = IO.readln("Introduce usuario a cambiar: ");
                                    usuarioRef.setUsuario(usuarioMod);
                                    IO.println("Nombre de usuario cambiado");
                                    break;
                                case 2:
                                    contraseniaTecladoMod = IO.readln("Escribe tu contraseña actual: ");
                                    if (contraseniaTecladoMod.equals(usuarioRef.getContrasenia())) {
                                        contraseniaMod = IO.readln("Introduce contraseña a cambiar: ");
                                        usuarioRef.setContrasenia(contraseniaMod);
                                        IO.println("Contraseña cambiada");
                                    } else IO.println("Contraseña incorrecta");
                                    break;
                                case 3:
                                    if (!usuarioRef.getEmail().equalsIgnoreCase("")) {
                                        emailTecladoMod = IO.readln("Introduce email actual: ");
                                    }
                                    if (emailTecladoMod.equalsIgnoreCase(usuarioRef.getEmail()) ||
                                            usuarioRef.getEmail().equalsIgnoreCase("")) {
                                        emailMod = IO.readln("Introduce nuevo email: ");
                                        usuarioRef.setEmail(emailMod);
                                        IO.println("Email actualizado");
                                    } else IO.println("Email incorrecto");
                                    break;
                                case 4:
                                    tlfMod = IO.readln("Introduce telefono: ");
                                    usuarioRef.setTlf(tlfMod);
                                    IO.println("Telefono actualizado");
                                    break;
                                case 5:
                                    direccionMod = IO.readln("Introduce tu nueva direccion: ");
                                    usuarioRef.setDireccion(direccionMod);
                                    break;
                                case 6:
                                    IO.println("Saliendo del perfil");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModPerfil != 6);
                        break;

                    case 6: // Cerrar sesión
                        IO.println("Cerrando sesion");
                        Utils.pausa(1000);
                        logueado = false;
                        usuarioRef = null;
                        break;

                    default:
                        IO.println("Opcion invalida");
                }
            } while (opcionUser != 6);

            // ==================== MENU DE PROPIETARIO ====================
        } else if (propRef != null) {
            IO.println("Bienvenido/a %s, gestione sus viviendas en alquiler".formatted(propRef.getPropietario()));

            do {
                IO.println(Menus.menuPropietario());
                opcionProp = Integer.parseInt(IO.readln("Elige una opcion (1-7): "));

                switch (opcionProp) {
                    case 1:
                        IO.println(propRef.mostrarViviendas());
                        break;

                    case 2:
                        do {
                            IO.println("""
1. Añadir viviendas
2. Editar datos de tus viviendas
3. Salir
                                    """);
                            opModViv = Integer.parseInt(IO.readln("Elige opcion (1-3): "));

                            switch (opModViv) {
                                case 1:
                                    if (propRef.getVivienda1() != null) {
                                        IO.println("Has alcanzado el maximo de numero de viviendas");
                                    } else {
                                        nombreViv = IO.readln("Introduce nombre de la vivienda: ");
                                        localidadViv = IO.readln("Introduce localidad de la vivienda: ");
                                        direccionViv = IO.readln("Introduce direccion de la vivienda: ");
                                        numHuespedesViv = Integer.parseInt(IO.readln("Introduce numero de huespedes: "));
                                        precioNocheViv = Double.parseDouble(IO.readln("Introduce precio por noche: "));

                                        Vivienda nuevaVivienda = new Vivienda(nombreViv, localidadViv, direccionViv,
                                                numHuespedesViv, precioNocheViv);
                                        propRef.setVivienda1(nuevaVivienda);
                                        IO.println("Vivienda añadida correctamente");
                                    }
                                    break;

                                case 2:
                                    if (propRef.getVivienda1() == null) {
                                        IO.println("No hay viviendas disponibles");
                                    } else {
                                        vivRef = propRef.getVivienda1();
                                        do {
                                            IO.println(vivRef.pintaVivienda());
                                            IO.println(Menus.editarVivienda());
                                            opcionModVivienda = Integer.parseInt(IO.readln("Elige opcion (1-6): "));

                                            switch (opcionModVivienda) {
                                                case 1:
                                                    nombreVivMod = IO.readln("Introduce nombre: ");
                                                    vivRef.setNombre(nombreVivMod);
                                                    IO.println("Nombre actualizado");
                                                    break;
                                                case 2:
                                                    localidadVivMod = IO.readln("Introduce localidad: ");
                                                    vivRef.setLocalidad(localidadVivMod);
                                                    IO.println("Localidad actualizada");
                                                    break;
                                                case 3:
                                                    precioNocheVivMod = Double.parseDouble(IO.readln("Introduce el nuevo precio por noche: "));
                                                    vivRef.setPrecioNoche(precioNocheVivMod);
                                                    IO.println("Nuevo precio actualizado");
                                                    break;
                                                case 4:
                                                    numHuespedesVivMod = Integer.parseInt(IO.readln("Introduce nuevo numero de huespedes: "));
                                                    vivRef.setNumHuespedes(numHuespedesVivMod);
                                                    IO.println("Nuevo numero de huespedes actualizado");
                                                    break;
                                                case 5:
                                                    direccionVivMod = IO.readln("Introduce nueva direccion: ");
                                                    vivRef.setDireccion(direccionVivMod);
                                                    IO.println("Direccion actualizada");
                                                    break;
                                                case 6:
                                                    IO.println("Saliendo...");
                                                    break;
                                                default:
                                                    IO.println("Opcion invalida");
                                            }
                                            Utils.pausa(500);
                                        } while (opcionModVivienda != 6);
                                    }
                                    break;

                                case 3:
                                    IO.println("Saliendo");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opModViv != 3);
                        break;

                    case 3:
                        IO.println(propRef.verReservasViviendas());
                        Utils.pausa(500);
                        break;

                    case 4:
                        IO.println("=== ESTABLECER PERIODO DE NO DISPONIBILIDAD ===");
                        if (propRef.getVivienda1() == null) {
                            IO.println("No tienes ninguna vivienda en alquiler");
                        } else {
                            IO.println("Fecha de inicio:");
                            do {
                                anio = Integer.parseInt(IO.readln("Año: "));
                                if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                            } while (anio < 2026 || anio > 2100);
                            do {
                                mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                                if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                            } while (mes < 1 || mes > 12);
                            diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                            do {
                                dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                                if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                            } while (dia < 1 || dia > diasDelMes);
                            inicio = LocalDate.of(anio, mes, dia);

                            IO.println("Fecha de fin:");
                            do {
                                anio = Integer.parseInt(IO.readln("Año: "));
                                if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                            } while (anio < 2026 || anio > 2100);
                            do {
                                mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                                if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                            } while (mes < 1 || mes > 12);
                            diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                            do {
                                dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                                if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                            } while (dia < 1 || dia > diasDelMes);
                            fin = LocalDate.of(anio, mes, dia);

                            if (fin.isBefore(inicio)) {
                                IO.println("La fecha de fin no puede ser anterior a la de inicio");
                            } else {
                                propRef.getVivienda1().setNoDisponibleInicio(inicio);
                                propRef.getVivienda1().setNoDisponibleFin(fin);
                                IO.println("Periodo no disponible establecido");
                            }
                        }
                        break;

                    case 5:
                        IO.println(propRef.pintaPropietario());
                        break;

                    case 6:
                        do {
                            IO.println(propRef.pintaPropietario());
                            IO.println(Menus.editarUsuario());
                            opcionModProp = Integer.parseInt(IO.readln("👉 Elige una opción: "));

                            switch (opcionModProp) {
                                case 1:
                                    nombreProp = IO.readln("Introduce nombre a cambiar: ");
                                    propRef.setPropietario(nombreProp);
                                    IO.println("Nombre de usuario cambiado");
                                    break;
                                case 2:
                                    contraseniaPropTeclado = IO.readln("Escribe tu contraseña actual: ");
                                    if (contraseniaPropTeclado.equals(propRef.getContrasenia())) {
                                        contraseniaProp = IO.readln("Introduce contraseña a cambiar: ");
                                        propRef.setContrasenia(contraseniaProp);
                                        IO.println("Contraseña cambiada");
                                    } else IO.println("Contraseña incorrecta");
                                    break;
                                case 3:
                                    if (!propRef.getEmail().equalsIgnoreCase("")) {
                                        emailPropTeclado = IO.readln("Introduce email actual: ");
                                    }
                                    if (emailPropTeclado.equalsIgnoreCase(propRef.getEmail()) ||
                                            propRef.getEmail().equalsIgnoreCase("")) {
                                        emailProp = IO.readln("Introduce nuevo email: ");
                                        propRef.setEmail(emailProp);
                                        IO.println("Email actualizado");
                                    } else IO.println("Email incorrecto");
                                    break;
                                case 4:
                                    tlfProp = IO.readln("Introduce telefono: ");
                                    propRef.setTlf(tlfProp);
                                    IO.println("Telefono actualizado");
                                    break;
                                case 5:
                                    direccionProp = IO.readln("Introduce tu nueva direccion: ");
                                    propRef.setDireccion(direccionProp);
                                    break;
                                case 6:
                                    IO.println("Saliendo del perfil");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModProp != 6);
                        break;

                    case 7:
                        IO.println("Cerrando sesion");
                        Utils.pausa(1000);
                        propRef = null;
                        logueado = false;
                        break;

                    default:
                        IO.println("Opcion invalida");
                }

            } while (opcionProp != 7);

            // ==================== MENU DE ADMINISTRADOR ====================
        } else if (adminRef != null) {
            IO.println("Bienvenido/a %s, perfil administración".formatted(adminRef.getUsuario()));

            do {
                IO.println("""
                        1.- Ver todas las viviendas en alquiler
                        2.- Ver todos los usuarios del sistema
                        3.- Ver todas las reservas de viviendas
                        4.- Cancelar una reserva
                        5.- Ver mi perfil
                        6.- Modificar mi perfil
                        7.- Cerrar sesión
                        """);
                opcionAdmin = Integer.parseInt(IO.readln("Elige una opcion (1-7): "));

                switch (opcionAdmin) {
                    case 1: // Ver todas las viviendas
                        if ((prop1 == null || prop1.getVivienda1() == null) &&
                                (prop2 == null || prop2.getVivienda1() == null)) {
                            IO.println("No hay viviendas en alquiler.");
                        } else {
                            if (prop1 != null && prop1.getVivienda1() != null) {
                                IO.println(prop1.getVivienda1());
                            }
                            if (prop2 != null && prop2.getVivienda1() != null) {
                                IO.println(prop2.getVivienda1());
                            }
                        }
                        break;

                    case 2: // Ver todos los usuarios (y propietarios si aplica)
                        if (user1 == null && user2 == null && prop1 == null && prop2 == null) {
                            IO.println("No hay usuarios registrados.");
                        } else {
                            if (user1 != null) IO.println(user1);
                            if (user2 != null) IO.println(user2);
                            if (prop1 != null) IO.println(prop1);
                            if (prop2 != null) IO.println(prop2);
                        }
                        break;

                    case 3: { // Ver todas las reservas
                        boolean hayAlguna = false;
                        if (prop1 != null && prop1.getVivienda1() != null) {
                            if (prop1.getVivienda1().getReserva1() != null) {
                                IO.println(prop1.getVivienda1().getReserva1());
                                hayAlguna = true;
                            }
                            if (prop1.getVivienda1().getReserva2() != null) {
                                IO.println(prop1.getVivienda1().getReserva2());
                                hayAlguna = true;
                            }
                        }
                        if (prop2 != null && prop2.getVivienda1() != null) {
                            if (prop2.getVivienda1().getReserva1() != null) {
                                IO.println(prop2.getVivienda1().getReserva1());
                                hayAlguna = true;
                            }
                            if (prop2.getVivienda1().getReserva2() != null) {
                                IO.println(prop2.getVivienda1().getReserva2());
                                hayAlguna = true;
                            }
                        }
                        if (!hayAlguna) {
                            IO.println("No hay reservas en el sistema.");
                        }
                        break;
                    }

                    case 4: { // Cancelar una reserva
                        int idCancelar = Integer.parseInt(IO.readln("Introduce el ID de la reserva a cancelar: "));
                        Reserva reservaEncontrada = null;

                        if (prop1 != null && prop1.getVivienda1() != null) {
                            reservaEncontrada = prop1.getVivienda1().buscarReservaPorCodigo(idCancelar);
                        }
                        if (reservaEncontrada == null && prop2 != null && prop2.getVivienda1() != null) {
                            reservaEncontrada = prop2.getVivienda1().buscarReservaPorCodigo(idCancelar);
                        }

                        if (reservaEncontrada == null) {
                            IO.println("No se ha encontrado ninguna reserva con ese ID.");
                        } else {
                            // Quitar de AMBOS sitios: del usuario titular y de la vivienda
                            reservaEncontrada.getUsuario().quitarReserva(reservaEncontrada);
                            reservaEncontrada.getVivienda().quitarReserva(reservaEncontrada);
                            IO.println("Reserva cancelada correctamente por el administrador.");
                        }
                        break;
                    }

                    case 5: // Ver mi perfil
                        IO.println(adminRef.pintaAdministrador());
                        break;

                    case 6: // Modificar mi perfil
                        do {
                            IO.println(adminRef.pintaAdministrador());
                            IO.println(Menus.editarUsuario());
                            opcionModAdmin = Integer.parseInt(IO.readln("👉 Elige una opción: "));

                            switch (opcionModAdmin) {
                                case 1:
                                    adminMod = IO.readln("Introduce usuario a cambiar: ");
                                    adminRef.setUsuario(adminMod);
                                    IO.println("Nombre de usuario cambiado");
                                    break;
                                case 2:
                                    contraseniaAdminTecladoMod = IO.readln("Escribe tu contraseña actual: ");
                                    if (contraseniaAdminTecladoMod.equals(adminRef.getContrasenia())) {
                                        contraseniaAdminMod = IO.readln("Introduce contraseña a cambiar: ");
                                        adminRef.setContrasenia(contraseniaAdminMod);
                                        IO.println("Contraseña cambiada");
                                    } else IO.println("Contraseña incorrecta");
                                    break;
                                case 3:
                                    if (!adminRef.getEmail().equalsIgnoreCase("")) {
                                        emailAdminTecladoMod = IO.readln("Introduce email actual: ");
                                    }
                                    if (emailAdminTecladoMod.equalsIgnoreCase(adminRef.getEmail()) ||
                                            adminRef.getEmail().equalsIgnoreCase("")) {
                                        emailAdminMod = IO.readln("Introduce nuevo email: ");
                                        adminRef.setEmail(emailAdminMod);
                                        IO.println("Email actualizado");
                                    } else IO.println("Email incorrecto");
                                    break;
                                case 4:
                                    tlfAdminMod = IO.readln("Introduce telefono: ");
                                    adminRef.setTlf(tlfAdminMod);
                                    IO.println("Telefono actualizado");
                                    break;
                                case 5:
                                    direccionAdminMod = IO.readln("Introduce tu nueva direccion: ");
                                    adminRef.setDireccion(direccionAdminMod);
                                    break;
                                case 6:
                                    IO.println("Saliendo del perfil");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModAdmin != 6);
                        break;

                    case 7: // Cerrar sesión
                        IO.println("Cerrando sesion");
                        Utils.pausa(1000);
                        adminRef = null;
                        logueado = false;
                        break;

                    default:
                        IO.println("Opcion invalida");
                }
            } while (opcionAdmin != 7);
        }

    } while (ejecutar);
}