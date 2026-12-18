import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String nomeInsumo;
        int codUnidade;
        double qtdEstoque, minEstoque, precoUnitario, qtdCompra;

        System.out.println("Digite o nome do Insumo: \n");
        nomeInsumo = sc.nextLine();

        System.out.println("Digite o código correspondente a Unidade de Medida: \n");
        codUnidade = sc.nextInt();

        System.out.println("Digite a quantidade em Estoque: \n");
        qtdEstoque = sc.nextDouble();

        System.out.println("Digite a quantidade mínima de estoque necessária: \n");
        minEstoque = sc.nextDouble();

        System.out.println("Digite o preço unitário do produto: \n");
        precoUnitario = sc.nextDouble();

        System.out.println("Digite a quantidade de Compra: \n");
        qtdCompra = sc.nextDouble();



    }
}