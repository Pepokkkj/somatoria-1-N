import javax.swing.JOptionPane;
public class ex6rec3 {

    public static long fatorial(int n) {

        /*
         * CONDIÇÃO DE PARADA:
         * Se n for 0 ou 1, o fatorial é 1.
         */
        if (n <= 1) {
            return 1;
        }

        // n! = n * (n - 1)!
         
        return n * fatorial(n - 1);
    }

    public static double somatoria(int n) {

        /*
         * CONDIÇÃO DE PARADA:
         * Se n for 1, retornamos 1,
         * pois 1/1! = 1.
         */
        if (n == 1) {
            return 1.0;
        }

        /*
         * S(n) = S(n - 1) + 1/n!
         *
         * Ou seja, a somatória até N
         * é a somatória até N-1
         * mais o termo atual (1 dividido por N fatorial).
         */
        return somatoria(n - 1) + (1.0 / fatorial(n));
    }

    public static void main(String[] args) {

        int numero = Integer.parseInt(
                JOptionPane.showInputDialog("Digite um número inteiro positivo (N):")
        );

        if (numero < 1) {
            JOptionPane.showMessageDialog(null,
                    "O número deve ser maior ou igual a 1.");
            return;
        }

        double resultado = somatoria(numero);

        JOptionPane.showMessageDialog(null,
                "Resultado da somatória é: " + resultado);
    }
}