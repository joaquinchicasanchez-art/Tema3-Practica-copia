package Menus;

public class Menus {
    public static String menuUsuario() {
        return """
                 ╭──────────────────────────────────────────╮
                 │       🏠 jpBNB · MENÚ DE USUARIO         │
                 ├──────────────────────────────────────────┤
                 │  [1] 🔍 Búsqueda de alojamientos         │
                 │  [2] 📅 Ver mis reservas                 │
                 │  [3] ✏️  Modificar mis reservas          │
                 │  [4] 👤 Ver mi perfil                    │
                 │  [5] ⚙️  Modificar mi perfil             │
                 ├──────────────────────────────────────────┤
                 │  [6] 🚪 Cerrar sesión                    │
                 ╰──────────────────────────────────────────╯
                """;
    }

    public static String menuPropietario() {
        return """
                ╭──────────────────────────────────────────────────╮
                │           🛠️  jpBNB · PANEL DE PROPIETARIO       │
                ├──────────────────────────────────────────────────┤
                │  [1] 🏘️ Ver mis viviendas en alquiler            │
                │  [2] 📝 Editar mis viviendas                     │
                │  [3] 📋 Ver las reservas de mis viviendas        │
                │  [4] 🚫 Establecer periodo de no disponibilidad  │
                │  [5] 👤 Ver mi perfil                            │
                │  [6] ⚙️ Modificar mi perfil                      │
                ├──────────────────────────────────────────────────┤
                │  [7] 🚪 Cerrar sesión                            │
                ╰──────────────────────────────────────────────────╯
                """;
    }

    public static String menuAdmin() {
        return """
                Menú principal
                1.- Ver todas las viviendas en alquiler
                2.- Ver todos los usuarios del sistema
                3.- Ver todas las reservas de viviendas
                4.- Cancelar una reserva
                5.- Ver mi perfil
                6.- Modificar mi perfil
                7.- Cerrar sesión
                """;
    }

    public static String logo() {
        return """
                     ██╗██████╗ ██████╗ ███╗   ██╗██████╗
                     ██║██╔══██╗██╔══██╗████╗  ██║██╔══██╗
                     ██║██████╔╝██████╔╝██╔██╗ ██║██████╔╝
                ██   ██║██╔═══╝ ██╔══██╗██║╚██╗██║██╔══██╗
                ╚█████╔╝██║     ██████╔╝██║ ╚████║██████╔╝
                 ╚════╝ ╚═╝     ╚═════╝ ╚═╝  ╚═══╝╚═════╝
                        Tu hogar lejos de casa
                """;
    }

    public static String editarUsuario() {
        return """
                ╭──────────────────────────────────╮
                │       ⚙️  MODIFICAR PERFIL       │
                ├──────────────────────────────────┤
                │  [1] 👤 Editar usuario           │
                │  [2] 🔒 Editar contraseña        │
                │  [3] 📧 Editar email             │
                │  [4] 📱 Editar teléfono          │
                │  [5] 📍 Editar dirección         │
                ├──────────────────────────────────┤
                │  [6] 🚪 Salir                    │
                ╰──────────────────────────────────╯
                """;
    }

    public static String editarVivienda() {
        return """
                ╭──────────────────────────────────╮
                │      ⚙️ MODIFICAR VIVIENDA       │
                ├──────────────────────────────────┤
                │  [1] 👤 Editar nombre            │
                │  [2] 🔒 Editar localidad         │
                │  [3] 📧 Editar precio por noche  │
                │  [4] 📱 Editar numero huespedes  │
                │  [5] 📍 Editar dirección         │
                ├──────────────────────────────────┤
                │  [6] 🚪 Salir                    │
                ╰──────────────────────────────────╯
                """;
    }

    public static String menuInicioSesion() {
        return """
                ╭────────────────────────────────────╮
                │     🔐 SISTEMA DE INICIO DE SESIÓN │
                ├────────────────────────────────────┤
                │  [1] 🔑 Iniciar Sesión             │
                │  [2] 📝 Registrarse                │
                │  [3] 🚪 Salir                      │
                ╰────────────────────────────────────╯
                """;
    }
}
