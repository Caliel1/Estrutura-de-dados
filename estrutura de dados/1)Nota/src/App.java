//1.Crie um programa que armazene as notas de 10 alunos
//recebidas pelo usuário. O programa deve retornar a maior nota
//em tela.
public class App {
    public static void main(String[] args) throws Exception {
       double notas[] = {9.5,4.3,8,5.6,5,7,9,10,3,8.7};
       double maiorNota = notas[0];
       for(int i =1; i < notas.length; i++ ){
        if (notas[i] > maiorNota){
            maiorNota = notas[i];
        }
       }
       System.out.println("A maior nota é: "+ maiorNota);
    }
}
]