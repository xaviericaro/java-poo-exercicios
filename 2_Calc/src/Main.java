public class Main {
    public static void main(String[] args) {
        
        Calculadora calc = new Calculadora();

        System.out.println("Somar 2 numeros: " + calc.somar(5, 3));
        System.out.println("Somar 3 numeros: " + calc.somar(5, 3, 2));

        System.out.println("Subtrair 2 numeros: " + calc.subtrair(10, 4));
        System.out.println("Subtrair 3 numeros: " + calc.subtrair(20, 5, 3));

        System.out.println("Multiplicar 2 numeros: " + calc.multiplicar(4, 3));
        System.out.println("Multiplicar 3 numeros: " + calc.multiplicar(4, 3, 2));

        System.out.println("Dividir 2 numeros: " + calc.dividir(20, 5));
        System.out.println("Dividir 3 numeros: " + calc.dividir(40, 5, 2));

        System.out.println("Potencia 2^5: " + calc.potencia(2, 5));
    }
}


