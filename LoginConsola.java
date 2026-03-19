import java.sql.*;
import java.util.Scanner;

public class LoginConsola {
    
    // Configuración de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/login_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean sesionActiva = false;
        
        System.out.println("=== SISTEMA DE LOGIN ===\n");
        
        while (true) {
            if (!sesionActiva) {
                System.out.println("\n1. Iniciar sesión");
                System.out.println("2. Registrarse");
                System.out.println("3. Salir");
                System.out.print("\nElige una opción: ");
                
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                switch (opcion) {
                    case 1:
                        sesionActiva = iniciarSesion(scanner);
                        break;
                    case 2:
                        registrarUsuario(scanner);
                        break;
                    case 3:
                        System.out.println("\n¡Hasta luego!");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("\nOpción inválida. Intenta de nuevo.");
                }
            } else {
                System.out.println("\n=== MENÚ PRINCIPAL ===");
                System.out.println("1. Ver perfil");
                System.out.println("2. Listar usuarios");
                System.out.println("3. Cerrar sesión");
                System.out.print("\nElige una opción: ");
                
                int opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1:
                        System.out.println("\nPerfil de usuario - Puedes agregar más funciones aquí");
                        break;
                    case 2:
                        listarUsuarios();
                        break;
                    case 3:
                        sesionActiva = false;
                        System.out.println("\nSesión cerrada.\n");
                        break;
                    default:
                        System.out.println("\nOpción inválida.");
                }
            }
        }
    }
    
    private static boolean iniciarSesion(Scanner scanner) {
        System.out.print("\nUsuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, contrasena);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                System.out.println("\n✓ ¡Bienvenido " + usuario + "!");
                return true;
            } else {
                System.out.println("\n✗ Usuario o contraseña incorrectos.");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("\nError de conexión: " + e.getMessage());
            return false;
        }
    }
    
    private static void registrarUsuario(Scanner scanner) {
        System.out.print("\nNuevo usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO usuarios (usuario, contrasena, email) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, contrasena);
            pstmt.setString(3, email);
            
            pstmt.executeUpdate();
            System.out.println("\n✓ Usuario registrado correctamente.");
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                System.out.println("\n✗ El usuario ya existe.");
            } else {
                System.out.println("\nError: " + e.getMessage());
            }
        }
    }
    
    private static void listarUsuarios() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            String sql = "SELECT id, usuario, email, fecha_registro FROM usuarios";
            ResultSet rs = stmt.executeQuery(sql);
            
            System.out.println("\n=== Lista de Usuarios ===");
            System.out.println("ID | Usuario | Email | Fecha Registro");
            System.out.println("---+----------+--------------------+-------------------");
            
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s\n",
                    rs.getInt("id"),
                    rs.getString("usuario"),
                    rs.getString("email"),
                    rs.getTimestamp("fecha_registro"));
            }
            
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
