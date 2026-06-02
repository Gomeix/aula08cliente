package crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void adicionarCliente(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente (nomeCliente, cpfCliente, emailCliente) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNomeCliente());
            stmt.setString(2, cliente.getCpfCliente());
            stmt.setString(3, cliente.getEmailCliente());

            stmt.executeUpdate();
        }
    }

    public List<Cliente> listarCliente() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setNomeCliente(rs.getString("nomeCliente"));
                cliente.setCpfCliente(rs.getString("cpfCliente"));
                cliente.setEmailCliente(rs.getString("emailCliente"));

                clientes.add(cliente);
            }
        }

        return clientes;
    }

    public void editarCliente(Cliente cliente) throws SQLException {

        String sql = "UPDATE cliente SET nomeCliente = ?, emailCliente = ? WHERE cpfCliente = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNomeCliente());
            stmt.setString(2, cliente.getEmailCliente());
            stmt.setString(3, cliente.getCpfCliente());

            stmt.executeUpdate();
        }
    }

    public void excluirCliente(String cpfCliente) throws SQLException {

        String sql = "DELETE FROM cliente WHERE cpfCliente = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpfCliente);

            stmt.executeUpdate();
        }
    }
}