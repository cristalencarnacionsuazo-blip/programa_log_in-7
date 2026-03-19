import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginGUI extends JFrame {
    
    private static final String URL = "jdbc:mysql://localhost:3306/login_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private JPanel panelLogin;
    private JPanel panelMenu;
    private JTextField usuarioField;
    private JPasswordField contrasenaField;
    private JLabel labelBienvenida;
    private String usuarioActual = null;
    
    public LoginGUI() {
        setTitle("Sistema de Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        
        crearPanelLogin();
        crearPanelMenu();
        
        setContentPane(panelLogin);
        setVisible(true);
    }
    
    private void crearPanelLogin() {
        panelLogin = new JPanel(new GridBagLayout());
        panelLogin.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel titulo = new JLabel("INICIAR SESIÓN", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelLogin.add(titulo, gbc);
        
        // Label Usuario
        JLabel labelUsuario = new JLabel("Usuario:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panelLogin.add(labelUsuario, gbc);
        
        // Campo Usuario
        usuarioField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panelLogin.add(usuarioField, gbc);
        
        // Label Contraseña
        JLabel labelContrasena = new JLabel("Contraseña:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelLogin.add(labelContrasena, gbc);
        
        // Campo Contraseña
        contrasenaField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panelLogin.add(contrasenaField, gbc);
        
        // Botón Iniciar Sesión
        JButton btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBackground(new Color(70, 130, 180));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogin.addActionListener(e -> iniciarSesion());
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panelLogin.add(btnLogin, gbc);
        
        // Botón Registrarse
        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.setBackground(new Color(34, 139, 34));
        btnRegistro.setForeground(Color.WHITE);
        btnRegistro.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistro.addActionListener(e -> abrirFormularioRegistro());
        gbc.gridx = 1;
        gbc.gridy = 3;
        panelLogin.add(btnRegistro, gbc);
    }
    
    private void crearPanelMenu() {
        panelMenu = new JPanel(new GridBagLayout());
        panelMenu.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        labelBienvenida = new JLabel("");
        labelBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelMenu.add(labelBienvenida, gbc);
        
        JButton btnListarUsuarios = new JButton("Listar Usuarios");
        btnListarUsuarios.setBackground(new Color(70, 130, 180));
        btnListarUsuarios.setForeground(Color.WHITE);
        btnListarUsuarios.addActionListener(e -> listarUsuarios());
        gbc.gridy = 1;
        panelMenu.add(btnListarUsuarios, gbc);
        
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(220, 20, 60));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.addActionListener(e -> cerrarSesion());
        gbc.gridy = 2;
        panelMenu.add(btnCerrarSesion, gbc);
    }
    
    private void iniciarSesion() {
        String usuario = usuarioField.getText();
        String contrasena = new String(contrasenaField.getPassword());
        
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarError("Por favor completa todos los campos");
            return;
        }
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, contrasena);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                usuarioActual = usuario;
                labelBienvenida.setText("¡Bienvenido " + usuario + "!");
                setContentPane(panelMenu);
                panelMenu.revalidate();
                panelMenu.repaint();
                usuarioField.setText("");
                contrasenaField.setText("");
            } else {
                mostrarError("Usuario o contraseña incorrectos");
            }
        } catch (SQLException e) {
            mostrarError("Error de conexión: " + e.getMessage());
        }
    }
    
    private void cerrarSesion() {
        usuarioActual = null;
        setContentPane(panelLogin);
        panelLogin.revalidate();
        panelLogin.repaint();
        usuarioField.setText("");
        contrasenaField.setText("");
    }
    
    private void abrirFormularioRegistro() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTextField nuevoUsuario = new JTextField();
        JPasswordField nuevaContrasena = new JPasswordField();
        JTextField nuevoEmail = new JTextField();
        
        panel.add(new JLabel("Usuario:"));
        panel.add(nuevoUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(nuevaContrasena);
        panel.add(new JLabel("Email:"));
        panel.add(nuevoEmail);
        
        int resultado = JOptionPane.showConfirmDialog(this, panel, "Registrarse",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (resultado == JOptionPane.OK_OPTION) {
            registrarUsuario(nuevoUsuario.getText(), 
                            new String(nuevaContrasena.getPassword()),
                            nuevoEmail.getText());
        }
    }
    
    private void registrarUsuario(String usuario, String contrasena, String email) {
        if (usuario.isEmpty() || contrasena.isEmpty() || email.isEmpty()) {
            mostrarError("Por favor completa todos los campos");
            return;
        }
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO usuarios (usuario, contrasena, email) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, contrasena);
            pstmt.setString(3, email);
            
            pstmt.executeUpdate();
            mostrarExito("¡Usuario registrado correctamente!");
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate")) {
                mostrarError("El usuario ya existe");
            } else {
                mostrarError("Error: " + e.getMessage());
            }
        }
    }
    
    private void listarUsuarios() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            
            String sql = "SELECT id, usuario, email FROM usuarios";
            ResultSet rs = stmt.executeQuery(sql);
            
            StringBuilder sb = new StringBuilder();
            sb.append("ID | Usuario | Email\n");
            sb.append("---+----------+--------------------\n");
            
            while (rs.next()) {
                sb.append(String.format("%d | %s | %s\n",
                    rs.getInt("id"),
                    rs.getString("usuario"),
                    rs.getString("email")));
            }
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            JOptionPane.showMessageDialog(this, scrollPane, "Lista de Usuarios", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (SQLException e) {
            mostrarError("Error: " + e.getMessage());
        }
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGUI());
    }
}
