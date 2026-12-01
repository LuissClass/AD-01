
package clase.tema4;

import java.sql.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.Desktop;

public class OperacionesEmpleados {

    // 1. Mostrar el empleado con el salario máximo (SQL)
    public void mostrarEmpleadoMaxSalario() {
        String sql = "SELECT * FROM empleados ORDER BY salario DESC LIMIT 1";
        mostrarConsulta(sql);
    }

    // 2. Mostrar empleados del departamento 10 (SQL)
    public void mostrarEmpleadosDept10() {
        String sql = "SELECT * FROM empleados WHERE dept_no = 10";
        mostrarConsulta(sql);
    }

    // 3. Insertar un empleado
    public void insertarEmpleado(int empNo, String apellido, String oficio,
                                 int dir, double salario, int comision, int dept) {

        String sql = "INSERT INTO empleados " +
                "(emp_no, apellido, oficio, dir, fecha_alt, salario, comision, dept_no) " +
                "VALUES (?, ?, ?, ?, CURRENT_DATE, ?, ?, ?)";

        try (Connection con = ConexionEmpleados.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empNo);
            ps.setString(2, apellido);
            ps.setString(3, oficio);
            ps.setInt(4, dir);
            ps.setDouble(5, salario);
            ps.setInt(6, comision);
            ps.setInt(7, dept);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Empleado insertado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar el empleado: " + e.getMessage());
        }
    }

    // 4. Mostrar empleados de un departamento (SQL)
    public void mostrarEmpleadosPorDept(int i) {
        String sql = "SELECT * FROM empleados WHERE dept_no = " + i;
        mostrarConsulta(sql);
    }

    // 5. Exportar todos los empleados a HTML (SQL)
    public void exportarHTML() {
        String sql = "SELECT * FROM EMPLEADOS";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnas = meta.getColumnCount();

            StringBuilder html = new StringBuilder();

            html.append("<html><head><meta charset='UTF-8'>");
            html.append("<title>Empleados</title></head><body>");
            html.append("<h1>Listado de empleados</h1>");
            html.append("<table border='1' cellpadding='8'>");

            // Encabezados
            html.append("<tr style='background-color: yellow;'>");

            for (int i = 1; i <= columnas; i++) {
                html.append("<th>")
                        .append(meta.getColumnName(i))
                        .append("</th>");
            }

            html.append("</tr>");

            // Filas
            while (rs.next()) {
                html.append("<tr>");

                for (int i = 1; i <= columnas; i++) {
                    html.append("<td>")
                            .append(rs.getString(i) == null ? "" : rs.getString(i))
                            .append("</td>");
                }

                html.append("</tr>");
            }

            html.append("</table></body></html>");

            guardarHTML(html.toString());

        } catch (SQLException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    // 6. Mostrar los vendedores (SQL)
    public void mostrarVendedores() {
        String sql = "SELECT * FROM empleados WHERE oficio = 'VENDEDOR'";
        mostrarConsulta(sql);
    }

    // 7. Mostrar empleados del departamento 10 (Java)
    public void mostrarEmpleadosDept10VersionJava() {
        String sql = "SELECT * FROM empleados";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                if (rs.getInt("dept_no") == 10) {
                    imprimirEmpleado(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 8. Mostrar el empleado con el salario máximo (Java)
    public void mostrarEmpleadoMaxSalarioVersionJava() {
        String sql = "SELECT * FROM empleados";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            double salarioMaximo = Double.MIN_VALUE;
            String empleadoMaximo = "";

            while (rs.next()) {
                double salario = rs.getDouble("salario");

                if (salario > salarioMaximo) {
                    salarioMaximo = salario;

                    empleadoMaximo =
                            "Número: " + rs.getInt("emp_no") +
                                    ", Apellido: " + rs.getString("apellido") +
                                    ", Oficio: " + rs.getString("oficio") +
                                    ", Salario: " + salario +
                                    ", Departamento: " + rs.getInt("dept_no");
                }
            }

            System.out.println(empleadoMaximo);

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 9. Mostrar empleados de un departamento (Java)
    public void mostrarEmpleadosPorDeptVersionJava(int i) {
        String sql = "SELECT * FROM empleados";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                if (rs.getInt("dept_no") == i) {
                    imprimirEmpleado(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 10. Exportar empleados a HTML (Java)
    public void exportarHTMLVersionJava() {
        String sql = "SELECT * FROM empleados";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder html = new StringBuilder();

            html.append("<html><head><meta charset='UTF-8'>");
            html.append("<title>Empleados</title></head><body>");
            html.append("<h1>Listado de empleados</h1>");
            html.append("<table border='1' cellpadding='8'>");

            html.append("<tr style='background-color: yellow;'>");
            html.append("<th>emp_no</th>");
            html.append("<th>apellido</th>");
            html.append("<th>oficio</th>");
            html.append("<th>dir</th>");
            html.append("<th>fecha_alt</th>");
            html.append("<th>salario</th>");
            html.append("<th>comision</th>");
            html.append("<th>dept_no</th>");
            html.append("</tr>");

            while (rs.next()) {
                html.append("<tr>");

                html.append("<td>").append(rs.getInt("emp_no")).append("</td>");
                html.append("<td>").append(rs.getString("apellido")).append("</td>");
                html.append("<td>").append(rs.getString("oficio")).append("</td>");
                html.append("<td>").append(rs.getString("dir") == null ? "" : rs.getString("dir")).append("</td>");
                html.append("<td>").append(rs.getDate("fecha_alt")).append("</td>");
                html.append("<td>").append(rs.getDouble("salario")).append("</td>");
                html.append("<td>").append(rs.getString("comision") == null ? "" : rs.getString("comision")).append("</td>");
                html.append("<td>").append(rs.getInt("dept_no")).append("</td>");

                html.append("</tr>");
            }

            html.append("</table></body></html>");

            guardarHTML(html.toString());

        } catch (SQLException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    // 11. Mostrar vendedores (Java)
    public void mostrarVendedoresVersionJava() {
        String sql = "SELECT * FROM empleados";

        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                if (rs.getString("oficio").equalsIgnoreCase("VENDEDOR")) {
                    imprimirEmpleado(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Método auxiliar para mostrar una consulta
    private void mostrarConsulta(String sql) {
        try (Connection con = ConexionEmpleados.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                imprimirEmpleado(rs);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Método auxiliar para imprimir un empleado
    private void imprimirEmpleado(ResultSet rs) throws SQLException {
        System.out.println(
                "Número: " + rs.getInt("emp_no") +
                        ", Apellido: " + rs.getString("apellido") +
                        ", Oficio: " + rs.getString("oficio") +
                        ", Director: " + rs.getString("dir") +
                        ", Fecha alta: " + rs.getDate("fecha_alt") +
                        ", Salario: " + rs.getDouble("salario") +
                        ", Comisión: " + rs.getString("comision") +
                        ", Departamento: " + rs.getInt("dept_no")
        );
    }

    // Método auxiliar para guardar y abrir el HTML
    private void guardarHTML(String contenido) {
        File file = new File("empleados.html");

        try (FileWriter fw = new FileWriter(file)) {
            fw.write(contenido);
            System.out.println("Archivo HTML generado correctamente.");

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
            }

        } catch (IOException e) {
            System.out.println("Error al crear el HTML: " + e.getMessage());
        }
    }
}
