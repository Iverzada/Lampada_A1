package dal;

import dto.LampadaDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LampadaDAL {

    public void inserir(LampadaDTO lampada) throws SQLException {
        String sql = "INSERT INTO Lampada (lamFabricante, lamModelo) VALUES (?, ?)";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, lampada.getLamFabricante());
            stmt.setString(2, lampada.getLamModelo());
            
            stmt.executeUpdate();
        }
    }

    public List<LampadaDTO> listar() throws SQLException {
        List<LampadaDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM Lampada";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                LampadaDTO lampada = new LampadaDTO();
                lampada.setLamID(rs.getInt("lamID"));
                lampada.setLamFabricante(rs.getString("lamFabricante"));
                lampada.setLamModelo(rs.getString("lamModelo"));
                lista.add(lampada);
            }
        }
        return lista;
    }

    public void atualizar(LampadaDTO lampada) throws SQLException {
        String sql = "UPDATE Lampada SET lamFabricante = ?, lamModelo = ? WHERE lamID = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, lampada.getLamFabricante());
            stmt.setString(2, lampada.getLamModelo());
            stmt.setInt(3, lampada.getLamID()); // O ID diz QUAL lâmpada vamos alterar
            
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM Lampada WHERE lamID = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}