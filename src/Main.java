import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();
        CategoriasDAO dao2 = new CategoriasDAO();
        Scanner sc = new Scanner(System.in);
        int seletor;

        
        do {
            System.out.println("\n\n\n\n\n\n1 - Editar Produtos | 2 - Editar Categorias | 3 - Fechar programa");
            seletor = sc.nextInt();
            sc.nextLine();

            switch (seletor) {
                case 1:
                    System.out.println("1 - Inserir Pro. | 2 - Listar Pro. | 3 - Atualizar Pro. | 4 - Deletar Pro.");
                    int opcao = sc.nextInt();
                    sc.nextLine();

                    switch (opcao) {
                        case 1:
                            System.out.print("Nome: ");
                            String nome = sc.nextLine();
                            System.out.print("Preço: ");
                            double preco = sc.nextDouble();
                            Produto p = new Produto(nome, preco);
                            dao.inserir(p);
                            break;
                    
                        case 2:
                            for (Produto prod : dao.listar()) {
                                System.out.println(prod.getId() + " - " + prod.getNome() + " - R$" +  prod.getPreco());
                            }
                            break;

                        case 3: 
                            System.out.print("ID do produto: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Novo nome: ");
                            nome = sc.nextLine();
                            System.out.print("Novo preço: ");
                            preco = sc.nextDouble();
                            p = new Produto(nome, preco);
                            p.setId(id);
                            dao.atualizar(p);
                            break;

                        case 4: 
                            System.out.print("ID do produto a deletar: ");
                            id = sc.nextInt();
                            dao.deletar(id);
                            break;

                        default:
                            System.err.println("Opção inválida.");
                            break;
                    }
                    break;
    
                case 2:
                    System.out.println("1 - Inserir Cat. | 2 - Listar Cat. | 3 - Atualizar Cat. | 4 - Deletar Cat.");
                    int opcao2 = sc.nextInt();
                    sc.nextLine();
                    switch (opcao2) {
                        case 1:
                            System.out.print("Nome: ");
                            String nome = sc.nextLine();
                            System.out.print("Ativo (true ou false): ");
                            boolean ativo = sc.nextBoolean();
                            Categorias p = new Categorias(nome, ativo);
                            dao2.inserir(p);
                            break;
                    
                        case 2:
                            for (Categorias cat : dao2.listar()) {
                                System.out.println(cat.getId() + " - " + cat.getNome() + " - " +  cat.isAtivo());
                            }
                            break;

                        case 3: 
                            System.out.print("ID do produto: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Novo nome: ");
                            nome = sc.nextLine();
                            System.out.print("Está ativo (true ou false): ");
                            ativo = sc.nextBoolean();
                            p = new Categorias(nome, ativo);
                            p.setId(id);
                            dao2.atualizar(p);
                            break;

                        case 4: 
                            System.out.print("ID do produto a deletar: ");
                            id = sc.nextInt();
                            dao2.deletar(id);
                            break;

                        default:
                            System.err.println("Opção inválida.");
                            break;
                    }
                    break;
    
                case 3:
                    System.out.println("Fechando!");
                    sc.close();
                    break;
            
                default:
                    System.out.println("Essa opção não existe!");
                    break;
            }
        } while (seletor != 3);
    }
}