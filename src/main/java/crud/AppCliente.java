package crud;

import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AppCliente {

    public static void main(String[] args) {

        ClienteDAO clienteDAO = new ClienteDAO();

        while (true) {

            System.out.println("\n========= MENU =========");
            System.out.println("1 - Inserir Cliente");
            System.out.println("2 - Listar Cliente");
            System.out.println("3 - Editar Cliente");
            System.out.println("4 - Excluir Cliente");
            System.out.println("5 - Sair");

            int op = Integer.parseInt(
                    JOptionPane.showInputDialog("Escolha uma opção:")
            );

            try {

                switch (op) {

                case 1:

                    String nomeCliente = JOptionPane.showInputDialog("Nome do Cliente:");
                    String cpfCliente = JOptionPane.showInputDialog("CPF do Cliente:");
                    String emailCliente = JOptionPane.showInputDialog("E-mail do Cliente:");

                    Cliente cliente = new Cliente();

                    cliente.setNomeCliente(nomeCliente);
                    cliente.setCpfCliente(cpfCliente);
                    cliente.setEmailCliente(emailCliente);

                    clienteDAO.adicionarCliente(cliente);

                    System.out.println("Cliente adicionado com sucesso!");
                    break;

                case 2:

                    System.out.println("\n===== LISTA DE CLIENTES =====");

                    clienteDAO.listarCliente().forEach(c -> {

                        System.out.println("Nome: " + c.getNomeCliente());
                        System.out.println("CPF: " + c.getCpfCliente());
                        System.out.println("E-mail: " + c.getEmailCliente());
                        System.out.println("--------------------------");

                    });

                    break;

                case 3:

                    System.out.println("\n===== EDITAR CLIENTE =====");

                    String editCpfCliente =
                            JOptionPane.showInputDialog("CPF do cliente que deseja editar:");

                    String editNomeCliente =
                            JOptionPane.showInputDialog("Novo nome:");

                    String editEmailCliente =
                            JOptionPane.showInputDialog("Novo e-mail:");

                    Cliente clienteAtual = new Cliente();

                    clienteAtual.setCpfCliente(editCpfCliente);
                    clienteAtual.setNomeCliente(editNomeCliente);
                    clienteAtual.setEmailCliente(editEmailCliente);

                    clienteDAO.editarCliente(clienteAtual);

                    System.out.println("Cliente atualizado com sucesso!");
                    break;

                case 4:

                    String cpfDeletar =
                            JOptionPane.showInputDialog("CPF do cliente a excluir:");

                    clienteDAO.excluirCliente(cpfDeletar);

                    System.out.println("Cliente excluído com sucesso!");
                    break;

                case 5:

                    System.out.println("Programa encerrado.");
                    System.exit(0);
                    break;

                default:

                    System.out.println("Opção inválida!");
                }

            } catch (SQLException e) {

                System.out.println("Erro no banco de dados: " + e.getMessage());

            } catch (NumberFormatException e) {

                System.out.println("Digite apenas números para a opção do menu.");
            }
        }
    }
}   	 	