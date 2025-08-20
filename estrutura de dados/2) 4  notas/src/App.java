//2.Criar um vetor com 4 notas e exibir em tela a média aritmética
//das notas

public class App {
    public static void main(String[] args){
        double[] nota = {10,5.5,8.5,9};
        double soma = 0;
        for (int i = 0; i < nota.length; i ++) {
            soma += nota[i];
        }
        double media= soma / nota.length;

        System.out.println("A média é: " + media );
    }
}
