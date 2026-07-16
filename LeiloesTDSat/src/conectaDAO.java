
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        
        try {
            // Adicionado "?useSSL=false" e "&autoReconnect=true" para evitar falhas de comunicação
            String url = "jdbc:mysql://localhost/uc11?user=root&password=12345678&useSSL=false&autoReconnect=true";
            
            conn = DriverManager.getConnection(url);
            
        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO: " + erro.getMessage());
        }
        return conn;
    }
}