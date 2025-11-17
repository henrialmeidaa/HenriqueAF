package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

// Classe que conecta ao banco e verificar login
public class User {

    // Armazena o nome retornado do banco caso o login esteja correto
    public String nome = "";
    public boolean result = false;

    // Método para conectar ao banco de dados, ideal seria usar variáveis de ambiente
    public Connection conectarBD() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.jdbc.Driver").newInstance(); 
            
            // URL do banco. Isso deveria estar em outro arquivo, mas deixei aqui para fins didáticos.
            String url = "jdbc:mysql://127.0.0.1/test?user=lopes&password=123";

            conn = DriverManager.getConnection(url);
        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }

        return conn;
    }

    // Método que verifica se o usuário existe no banco
    public boolean verificarUsuario(String login, String senha) {
        
        // Sempre evitar montar SQL na mão por risco de SQL Injection
        String sql = "select nome from usuarios where login = '" + login + "' and senha = '" + senha + "';";

        Connection conn = conectarBD();

        try {
            // Garante que a conexão não veio nula
            if (conn == null) {
                System.out.println("Conexão veio nula");
                return false;
            }

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            // Se encontrou algum usuário, pega o nome
            if (rs.next()) {
                result = true;
                nome = rs.getString("nome");
            }

            // Fecha os recursos
            rs.close();
            st.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Erro ao verificar usuário: " + e.getMessage());
        }

        return result;
    }
}
