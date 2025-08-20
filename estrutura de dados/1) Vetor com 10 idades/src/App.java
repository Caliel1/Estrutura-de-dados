//1.Criar um vetor com 10 idades e exibir em tela as idades maiores
//que 18 anos
public class App {
    public static void main(String[] args) throws Exception {
        int idades[] ={15,76,3,84,16,12,14,92,34,2} ;

        System.out.println("Essas são as idades maiores que 18: ");
        for(int idade: idades){
            if (idade > 18){
                System.out.println(idade);
            }
        }
    }
}
