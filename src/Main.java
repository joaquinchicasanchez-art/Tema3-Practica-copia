import Models.Propietario;
import Models.Usuario;
import Menus.Menus;
import Models.Vivienda;
import Utils.Utils;
import java.time.LocalDate;

void main()  {

    Usuario usuarioRef = null;
    Usuario user1 = null;
    Usuario user2 = null;

    Propietario prop1 = null;
    Propietario prop2 = null;
    Propietario propRef = null;

    Vivienda vivRef = null;

    String usuario = "", contrasenia = "", usuarioMod, contraseniaMod, contraseniaTecladoMod,
            direccionMod, tlfMod, emailMod, emailTecladoMod = "", nombreViv, localidadViv,
            direccionViv, nombreVivMod, localidadVivMod, direccionVivMod, nombreProp, contraseniaPropTeclado,
            contraseniaProp, direccionProp, tlfProp, emailProp, emailPropTeclado = "";

    int op, op2, opcionUser = 0, opcionProp = 0, opcionModPerfil = 0, numHuespedesViv = 0, numHuespedesVivMod = 0,
            opModViv = 0, opcionModVivienda = 0, opElegirViv = 0, opcionModProp = 0;

    double precioNocheViv = 0, precioNocheVivMod = 0;

    //Variables para pedir las fechas por teclado
    int anio = 0, mes = 0, dia = 0, diasDelMes = 0;
    LocalDate inicio = null, fin = null;

    boolean ejecutar = true, logueado = false;

    //TODO: Nos queda la busqueda de alojamientos, añadir y modificar reservas y establecer periodo no disponible

    //Opcion mod lo usamos para modificar el usuario (los que tenga mod igual)
    //Añadimos este while para cuando el usuario cierre sesion no se termine el programa
    do {

        IO.println(Menus.logo());

        do {
            op = Integer.parseInt(IO.readln(Menus.menuInicioSesion() + "👉 Elige una opción: "));

            switch (op) {
                case 1: {

                    if (!Usuario.hayUsuarios() && !Propietario.haypropietarios()) {
                        IO.println("No hay usuarios ni propietarios en la aplicacion");
                    } else {
                        if (!Usuario.hayUsuarios()) IO.println("AVISO: No hay usuarios en la aplicacion");
                        if (!Propietario.haypropietarios()) IO.println("AVISO: No hay propietarios en la aplicacion");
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
                            } else {
                                IO.println("Credenciales incorrectas");
                            }

                        } while (!logueado);

                    }


                    break;
                }
                case 2: {

                    //Hacemos este if para saber si se ha llegado al maximo de usuarios creados (2)
                    if (!Usuario.crearUsuarios() && !Propietario.crearPropietarios()) {
                        IO.println("Lo sentimos, ya has llegado al limite de usuario y propietarios que se pueden crear");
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
                                    if (!Propietario.crearPropietarios()) IO.println("No se pueden crear mas usuarios");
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

        //Entramos en la aplicacion una vez iniciado sesion

        IO.println(Utils.limpiaPantalla());

        //MENU DE USUARIO //Por hacer: buscar alojamientos, modificar reservas
        if (usuarioRef != null) {
            IO.println("Bienvenido/a %s, busque un alojamiento para sus próximas vacaciones"
                    .formatted(usuarioRef.getUsuario()));
            //Utilizamos el utils para escribir el menu

            do {

                IO.println(Menus.menuUsuario());

                opcionUser = Integer.parseInt(IO.readln("Elige opcion (1-6): "));
                switch (opcionUser) {
                    case 1://Buscar alojamientos //TODO

                        break;
                    case 2://Ver reservas
                        Utils.pausa(1000);
                        IO.println(usuarioRef.verReservas());
                        break;
                    case 3://Modificar reservas //TODO

                        break;
                    case 4://Ver perfil
                        IO.println(usuarioRef.pintaUsuario());
                        break;
                    case 5://Modificar perfil
                        do {

                            IO.println(usuarioRef.pintaUsuario());
                            IO.println(Menus.editarUsuario());
                            opcionModPerfil = Integer.parseInt(IO.readln("👉 Elige una opción: "));

                            switch (opcionModPerfil) {
                                case 1:

                                    IO.println("\nCAMBIAR USUARIO\n");
                                    usuarioMod = IO.readln("Introduce usuario a cambiar: ");
                                    usuarioRef.setUsuario(usuarioMod);
                                    IO.println("Nombre de usuario cambiado");

                                    break;
                                case 2:

                                    IO.println("\nCAMBIAR CONTRASEÑA\n");
                                    contraseniaTecladoMod = IO.readln("Escribe tu contraseña actual: ");

                                    if (contraseniaTecladoMod.equalsIgnoreCase(usuarioRef.getContrasenia())) {

                                        contraseniaMod = IO.readln("Introduce contraseña a cambiar: ");
                                        usuarioRef.setContrasenia(contraseniaMod);
                                        IO.println("Contraseña cambiada");

                                    } else IO.println("Contraseña incorrecta");

                                    break;
                                case 3:
                                    IO.println("\nCAMBIAR EMAIL\n");
                                    //Preguntamos email actual si ya hemos introducido uno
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

                                    IO.println("\nCAMBIAR TELEFONO\n");
                                    tlfMod = IO.readln("Introduce telefono: ");
                                    usuarioRef.setTlf(tlfMod);
                                    IO.println("Telefono actualizado");
                                    break;

                                case 5:

                                    IO.println("\nCAMBIAR DIRECCION\n");
                                    direccionMod = IO.readln("Introduce tu nueva direccion: ");
                                    usuarioRef.setDireccion(direccionMod);

                                    break;
                                case 6:

                                    IO.println("Saliendo del sistema");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModPerfil != 6);

                        break;
                    case 6://Cerrar sesion
                        IO.println("Cerrando sesion");
                        Utils.pausa(1500);
                        logueado = false;
                        usuarioRef = null;
                        break;
                    default:
                        IO.println("Opcion invalida");
                }
            } while (opcionUser != 6);

        } else if (propRef != null) { //MENU DE PROPIETARIO

            IO.println("Bienvenido/a %s, gestione sus viviendas en alquiler".formatted(propRef.getPropietario()));
            do {
                IO.println(Menus.menuPropietario());
                opcionProp = Integer.parseInt(IO.readln("Elige una opcion (1-7): "));

                switch (opcionProp) {
                    case 1: //VER MIS VIVIENDAS EN ALQUILER
                        IO.println(propRef.mostrarViviendas());
                        break;
                    case 2://EDITAR MIS VIVIENDAS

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
                                    //Primero elegimos cual vivienda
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
                                                    IO.println("Nombre actualizado");
                                                    break;
                                                case 3:
                                                    precioNocheVivMod = Double.parseDouble
                                                            (IO.readln("Introduce el nuevo precio por noche: "));
                                                    vivRef.setPrecioNoche(precioNocheVivMod);
                                                    IO.println("Nuevo precio actualizado");
                                                    break;
                                                case 4:
                                                    numHuespedesVivMod = Integer.parseInt
                                                            (IO.readln("Introduce nuevo numero de huespedes: "));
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

                                            Utils.pausa(1000);
                                        } while (opcionModVivienda != 6);
                                    }   //llave else
                                    break;
                                case 3:
                                    IO.println("Saliendo");
                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opModViv != 3);


                        break;
                    case 3: //VER RESERVAS DE MIS VIVIENDAS
                        IO.println(propRef.verReservasViviendas());
                        Utils.pausa(1000);
                        break;
                    case 4: //ESTABLECER PERIODO NO DISPONIBILIDAD
                        //Las variables inicio, fin, anio, mes y dia estan declaradas al principio de main
                        IO.println("=== ESTABLECER PERIODO DE NO DISPONIBILIDAD ===");
                        if (propRef.getVivienda1() == null) {
                            IO.println("No tienes ninguna vivienda en alquiler");
                        } else {
                            //Fecha de inicio: se pide año, mes y dia, y cada numero se comprueba al escribirlo
                            IO.println("Fecha de inicio:");
                            do {
                                anio = Integer.parseInt(IO.readln("Año: "));
                                if (anio < 2026 || anio > 2100) IO.println("El año tiene que estar entre 2026 y 2100");
                            } while (anio < 2026 || anio > 2100);

                            do {
                                mes = Integer.parseInt(IO.readln("Mes (1-12): "));
                                if (mes < 1 || mes > 12) IO.println("El mes tiene que estar entre 1 y 12");
                            } while (mes < 1 || mes > 12);

                            //Con el año y el mes ya sabemos cuantos dias tiene ese mes
                            diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
                            do {
                                dia = Integer.parseInt(IO.readln("Dia (1-" + diasDelMes + "): "));
                                if (dia < 1 || dia > diasDelMes) IO.println("Ese dia no existe en ese mes");
                            } while (dia < 1 || dia > diasDelMes);

                            inicio = LocalDate.of(anio, mes, dia);

                            //Fecha de fin: el mismo proceso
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
                                //Guardamos las dos fechas a la vez, que es lo que espera estaLibre()
                                propRef.getVivienda1().setNoDisponibleInicio(inicio);
                                propRef.getVivienda1().setNoDisponibleFin(fin);
                                IO.println("Periodo no disponible establecido");
                            }
                        }


                        break;
                    case 5://VER PROPIETARIO
                        IO.println(propRef.pintaPropietario());
                        break;
                    case 6://EDITAR PROPIETARIO

                        do {
                            IO.println(propRef.pintaPropietario());
                            IO.println(Menus.editarUsuario());
                            opcionModProp = Integer.parseInt(IO.readln("👉 Elige una opción: "));

                            switch (opcionModProp) {
                                case 1:

                                    IO.println("\nCAMBIAR NOMBRE\n");
                                    nombreProp = IO.readln("Introduce nombre a cambiar: ");
                                    propRef.setPropietario(nombreProp);
                                    IO.println("Nombre de usuario cambiado");

                                    break;
                                case 2:

                                    IO.println("\nCAMBIAR CONTRASEÑA\n");
                                    contraseniaPropTeclado = IO.readln("Escribe tu contraseña actual: ");

                                    if (contraseniaPropTeclado.equalsIgnoreCase(propRef.getContrasenia())) {

                                        contraseniaProp = IO.readln("Introduce contraseña a cambiar: ");
                                        propRef.setContrasenia(contraseniaProp);
                                        IO.println("Contraseña cambiada");

                                    } else IO.println("Contraseña incorrecta");

                                    break;
                                case 3:
                                    IO.println("\nCAMBIAR EMAIL\n");
                                    //Preguntamos email actual si ya hemos introducido uno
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

                                    IO.println("\nCAMBIAR TELEFONO\n");
                                    tlfProp = IO.readln("Introduce telefono: ");
                                    propRef.setTlf(tlfProp);
                                    IO.println("Telefono actualizado");
                                    break;

                                case 5:

                                    IO.println("\nCAMBIAR DIRECCION\n");
                                    direccionProp = IO.readln("Introduce tu nueva direccion: ");
                                    propRef.setDireccion(direccionProp);

                                    break;
                                case 6:

                                    IO.println("Saliendo del sistema");

                                    break;
                                default:
                                    IO.println("Opcion invalida");
                            }
                        } while (opcionModProp != 6);

                        break;
                    case 7://SALIR
                        IO.println("Cerrando sesion");
                        Utils.pausa(1500);
                        propRef = null;
                        logueado = false;
                        break;
                    default:
                        IO.println("Opcion invalida");
                }

            } while (opcionProp != 7);


        }
    } while (ejecutar);

    //Aqui segun el tipo de usuario que sea le aparecera un menu




    tonto
}
