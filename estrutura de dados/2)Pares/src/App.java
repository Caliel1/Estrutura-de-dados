//Crie um programa com um vetor de 10 elementos inteiros. Exibir em tela os valores pares

public class App {
    public static void main(String[] args) throws Exception {
        int numeros[]= {3,4,10,46,78,99,33,44,54,67};
        System.out.println("Os números pares são: ");

        for(int numero : numeros) {
            if (numero % 2 == 0){
                System.out.println(numero);
            }
        }
    }
}
