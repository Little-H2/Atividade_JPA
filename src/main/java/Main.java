import dao.ClientDao;
import dao.ProductDao;
import dao.interfaces.Dao;
import dao.interfaces.IClientDao;
import models.Client;
import models.Product;
import utils.JPAUtil;

    
import export.DataExporter;
import export.JsonExportStrategy;
import export.CsvExportStrategy;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        IClientDao clientDao = new ClientDao();
        Dao<Product, Long> productDao = new ProductDao();

        System.out.println("--- CADASTRANDO DADOS ---");
        Client client1 = new Client("João Silva", "joao.silva@example");
        Client client2 = new Client("Maria Oliveira", "maria.oliveira@example");
        clientDao.save(client1);
        clientDao.save(client2);
        System.out.println("Clientes cadastrados: " + clientDao.findAll().size());

        Product product1 = new Product("Notebook", 3500.00);
        Product product2 = new Product("Smartphone", 1500.00);
        productDao.save(product1);
        productDao.save(product2);
        System.out.println("Produtos cadastrados: " + productDao.findAll().size());

        System.out.println("\n--- BUSCANDO TODOS OS CLIENTES ---");
        List<Client> clientes = clientDao.findAll();
        clientes.forEach(System.out::println);
        
        System.out.println("\n--- BUSCANDO TODOS OS PRODUTOS ---");
        List<Product> produtos = productDao.findAll();
        produtos.forEach(System.out::println);

        System.out.println("\n--- EXPORTANDO DADOS (PADRÃO STRATEGY) ---");
        
        // 1. Exportando Clientes para JSON
        System.out.println("-> Exportando clientes para JSON...");
        DataExporter<Client> clientExporter = new DataExporter<>(new JsonExportStrategy<>());
        clientExporter.exportData(clientes, "clientes_exportados.json");

        // 2. Trocando a estratégia e Exportando Clientes para CSV dinamicamente
        System.out.println("-> Trocando estratégia e exportando clientes para CSV...");
        clientExporter.setStrategy(new CsvExportStrategy<>());
        clientExporter.exportData(clientes, "clientes_exportados.csv");
        
        // 3. Exportando Produtos para JSON demonstrando a flexibilidade da classe genérica
        System.out.println("-> Exportando produtos para JSON...");
        DataExporter<Product> productExporter = new DataExporter<>(new JsonExportStrategy<>());
        productExporter.exportData(produtos, "produtos_exportados.json");

        // Fecha a fábrica do JPA
        JPAUtil.closeFactory();
        System.out.println("\nProcesso finalizado com sucesso!");
    }
}