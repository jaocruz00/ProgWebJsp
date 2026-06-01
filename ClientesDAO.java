
package DAO;

import Conexao.Conexao;
import VO.Cliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;

public class ClientesDAO {

    private final Conexao conexao;

    public ClientesDAO() {
        conexao = new Conexao();
    }

    public boolean inserir(Cliente c) {

        try {

            PreparedStatement ps;

            String sql = "insert into cliente "
                    + "(nome, cpf, rg, senha_gov, cnh, idade, endereco, telefone, caso_processo) "
                    + "values (?,?,?,?,?,?,?,?,?)";

            ps = conexao.conectar().prepareStatement(sql);

            ps.setString(1, c.getNome());
            ps.setString(2, c.getCpf());
            ps.setString(3, c.getRg());
            ps.setString(4, c.getSenhaGov());
            ps.setString(5, c.getCnh());
            ps.setInt(6, c.getIdade());
            ps.setString(7, c.getEndereco());
            ps.setString(8, c.getTelefone());
            ps.setString(9, c.getCasoProcesso());

            boolean resultado = ps.executeUpdate() != 0;

            if(resultado){
                gerarFichaTXT(c);
            }

            return resultado;

        } catch (SQLException erro) {
            System.out.println("Erro ao inserir cliente: " + erro.getMessage());
            return false;
        } finally {
            conexao.desconectar();
        }
    }

    public ArrayList<Cliente> listar() {

        PreparedStatement ps;
        ResultSet rs;

        try {

            String sql = "select * from cliente";

            ps = conexao.conectar().prepareStatement(sql);

            rs = ps.executeQuery();

            ArrayList<Cliente> lista = new ArrayList<>();

            while (rs.next()) {

                Cliente c = new Cliente();

                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setRg(rs.getString("rg"));
                c.setSenhaGov(rs.getString("senha_gov"));
                c.setCnh(rs.getString("cnh"));
                c.setIdade(rs.getInt("idade"));
                c.setEndereco(rs.getString("endereco"));
                c.setTelefone(rs.getString("telefone"));
                c.setCasoProcesso(rs.getString("caso_processo"));

                lista.add(c);
            }

            return lista;

        } catch (SQLException erro) {
            System.out.println("Erro ao listar clientes: " + erro.getMessage());
            return null;
        } finally {
            conexao.desconectar();
        }
    }

    private void gerarFichaTXT(Cliente c) {

        try {

            String nomeArquivo = "ficha_" + c.getCpf() + ".txt";

            FileWriter fw = new FileWriter(nomeArquivo);
            PrintWriter pw = new PrintWriter(fw);

            pw.println("===== FICHA DO CLIENTE =====");
            pw.println("");
            pw.println("Nome: " + c.getNome());
            pw.println("CPF: " + c.getCpf());
            pw.println("RG: " + c.getRg());
            pw.println("Senha GOV: " + c.getSenhaGov());
            pw.println("CNH: " + c.getCnh());
            pw.println("Idade: " + c.getIdade());
            pw.println("Endereco: " + c.getEndereco());
            pw.println("Telefone: " + c.getTelefone());
            pw.println("Caso do Processo: " + c.getCasoProcesso());

            pw.close();
            fw.close();

        } catch (Exception erro) {
            System.out.println("Erro ao gerar TXT: " + erro.getMessage());
        }
    }
}
