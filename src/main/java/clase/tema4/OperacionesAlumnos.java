package clase.tema4;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.Scanner;

public class OperacionesAlumnos {
    static Scanner sc = new Scanner(System.in);

    public static void listarTodosAlumnos() {

        String sql = "SELECT * FROM ALUMNOS";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Nota: " + rs.getDouble("nota")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al listar alumnos: " + e.getMessage());
        }
    }


    public static void insertarAlumnoBasico() {

        String sql = "INSERT INTO ALUMNOS VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Apellido: ");
            String apellido = sc.nextLine();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            System.out.print("Nota: ");
            int nota = Integer.parseInt(sc.nextLine());

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, apellido);
            ps.setInt(4, edad);
            ps.setInt(5, nota);

            ps.executeUpdate();

            System.out.println("Alumno insertado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }
    }


    public static void insertarAlumnoVerificandoID() {

        String comprobar = "SELECT * FROM ALUMNOS WHERE id = ?";
        String insertar = "INSERT INTO ALUMNOS VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionAlumnos.getConnection()) {

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            try (PreparedStatement ps = conn.prepareStatement(comprobar)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Ese ID ya existe.");
                        return;
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertar)) {

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Apellido: ");
                String apellido = sc.nextLine();

                System.out.print("Edad: ");
                int edad = Integer.parseInt(sc.nextLine());

                System.out.print("Nota: ");
                int nota = Integer.parseInt(sc.nextLine());

                ps.setInt(1, id);
                ps.setString(2, nombre);
                ps.setString(3, apellido);
                ps.setInt(4, edad);
                ps.setInt(5, nota);

                ps.executeUpdate();

                System.out.println("Alumno insertado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }
    }


    public static void modificarNotaAlumno() {

        String sql = "UPDATE ALUMNOS SET nota = ? WHERE id = ?";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("ID del alumno: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nueva nota: ");
            int nota = Integer.parseInt(sc.nextLine());

            ps.setInt(1, nota);
            ps.setInt(2, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Nota modificada correctamente.");
            } else {
                System.out.println("No existe ese alumno.");
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar nota: " + e.getMessage());
        }
    }


    public static void borrarAlumnoPorID() {

        String sql = "DELETE FROM ALUMNOS WHERE id = ?";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("ID del alumno: ");
            int id = Integer.parseInt(sc.nextLine());

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Alumno eliminado correctamente.");
            } else {
                System.out.println("No existe ese alumno.");
            }

        } catch (SQLException e) {
            System.out.println("Error al borrar alumno: " + e.getMessage());
        }
    }


    public static void listarPrimerRegistro() {

        String sql = "SELECT * FROM ALUMNOS LIMIT 1";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Nota: " + rs.getInt("nota")
                );

            } else {
                System.out.println("No hay alumnos registrados.");
            }

        } catch (SQLException e) {
            System.out.println("Error al listar primer registro: " + e.getMessage());
        }
    }



    public static void listarUltimoRegistro() {

        String sql = "SELECT * FROM ALUMNOS ORDER BY id DESC LIMIT 1";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Nota: " + rs.getInt("nota")
                );

            } else {
                System.out.println("No hay alumnos registrados.");
            }

        } catch (SQLException e) {
            System.out.println("Error al listar último registro: " + e.getMessage());
        }
    }


    public static void listarSegundoTercerRegistro() {

        String sql = "SELECT * FROM ALUMNOS ORDER BY id LIMIT 2 OFFSET 1";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Nota: " + rs.getInt("nota")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al listar segundo y tercer registro: " + e.getMessage());
        }
    }


    public static void listarPenultimoRegistro() {

        String sql = "SELECT * FROM ALUMNOS ORDER BY id DESC LIMIT 1 OFFSET 1";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Nota: " + rs.getInt("nota")
                );

            } else {
                System.out.println("No hay suficientes alumnos registrados.");
            }

        } catch (SQLException e) {
            System.out.println("Error al listar penúltimo registro: " + e.getMessage());
        }
    }


    public static void visualizarColumnas() {

        String sql = "SELECT * FROM ALUMNOS";

        try (Connection conn = ConexionAlumnos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData datos = rs.getMetaData();

            for (int i = 1; i <= datos.getColumnCount(); i++) {
                System.out.println(
                        "Columna " + i + ": " + datos.getColumnName(i) +
                                " | Tipo: " + datos.getColumnTypeName(i)
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al visualizar columnas: " + e.getMessage());
        }
    }



    public static void MostrarAlumnosHTML() {

        String sql = "SELECT * FROM ALUMNOS";
        File file = new File("tabla_alumnos_generada.html");

        try (Connection conn = ConexionAlumnos.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder html = new StringBuilder();
            html.append("<html>\n<head>\n<title>Tabla de Alumnos</title>\n</head>\n<body>\n");
            html.append("<table border='1' style='border-collapse: collapse;'>\n");

            /* Codigo para imprimir los datos */
            html.append("<tr>")
                    .append("<th style='padding: 15px;'>Identificador</th>")
                    .append("<th style='padding: 15px;'>Nombre</th>")
                    .append("<th style='padding: 15px;'>Apellido</th>")
                    .append("<th style='padding: 15px;'>Edad</th>")
                    .append("<th style='padding: 15px;'>Nota</th>")
                    .append("</tr>\n");

            while (rs.next()) {
                html.append("<tr>")
                        .append("<td style='padding: 15px;'>").append(rs.getInt("id")).append("</td>")
                        .append("<td style='padding: 15px;'>").append(rs.getString("nombre")).append("</td>")
                        .append("<td style='padding: 15px;'>").append(rs.getString("apellido")).append("</td>")
                        .append("<td style='padding: 15px;'>").append(rs.getInt("edad")).append("</td>")
                        .append("<td style='padding: 15px;'>").append(rs.getInt("nota")).append("</td>")
                        .append("</tr>\n");
            }

            html.append("</table>\n</body>\n</html>");

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(html.toString());
            }

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
            }

            System.out.println("La tabla alumnos se ha generado correctamente y se ha abierto en el navegador.");

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void MostrarAlumnosHTMLEncabezadoRojo() {

        String sql = "SELECT * FROM ALUMNOS";
        File file = new File("tabla_alumnos_encabezado_rojo.html");

        try (Connection conn = ConexionAlumnos.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int numeroColumnas = metaData.getColumnCount();

            StringBuilder html = new StringBuilder();
            html.append("<html>\n<head>\n<title>Tabla de Alumnos</title>\n</head>\n<body>\n");
            html.append("<table border='1' style='border-collapse: collapse;'>\n");

            /* Código para mostrar la primera fila en rojo */
            html.append("<tr style='background-color: red; color: white;'>");

            for (int i = 1; i <= numeroColumnas; i++) {
                html.append("<th style='padding: 15px;'>")
                        .append(metaData.getColumnName(i))
                        .append("</th>");
            }

            html.append("</tr>\n");

            while (rs.next()) {
                html.append("<tr>");

                for (int i = 1; i <= numeroColumnas; i++) {
                    html.append("<td style='padding: 15px;'>")
                            .append(rs.getString(i))
                            .append("</td>");
                }

                html.append("</tr>\n");
            }

            html.append("</table>\n</body>\n</html>");

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(html.toString());
            }

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
            }

            System.out.println("Tabla generada correctamente con encabezado en rojo.");

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void MostrarAlumnosHTMLFilasColoreadas() {

        String sql = "SELECT * FROM ALUMNOS";
        File file = new File("tabla_alumnos_colores.html");

        try (Connection conn = ConexionAlumnos.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int numeroColumnas = metaData.getColumnCount();

            StringBuilder html = new StringBuilder();
            html.append("<html>\n<head>\n<title>Tabla de Alumnos</title>\n</head>\n<body>\n");
            html.append("<table border='1' style='border-collapse: collapse;'>\n");

            /* Cabecera amarilla */
            html.append("<tr style='background-color: yellow;'>");

            for (int i = 1; i <= numeroColumnas; i++) {
                html.append("<th style='padding: 15px;'>")
                        .append(metaData.getColumnName(i))
                        .append("</th>");
            }

            html.append("</tr>\n");

            /* Filas impares rojas y pares azules */
            int contador = 1;

            while (rs.next()) {

                if (contador % 2 != 0) {
                    html.append("<tr style='background-color: red;'>");
                } else {
                    html.append("<tr style='background-color: blue; color: white;'>");
                }

                for (int i = 1; i <= numeroColumnas; i++) {
                    html.append("<td style='padding: 15px;'>")
                            .append(rs.getString(i))
                            .append("</td>");
                }

                html.append("</tr>\n");

                contador++;
            }

            html.append("</table>\n</body>\n</html>");

            try (FileWriter writer = new FileWriter(file)) {
                writer.write(html.toString());
            }

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
            }

            System.out.println("Tabla generada con cabecera amarilla y filas de colores alternos.");

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
