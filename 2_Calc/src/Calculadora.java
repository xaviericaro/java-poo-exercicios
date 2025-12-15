public class Calculadora {
    
    public int somar(int a, int b) {
        return a + b;
    }
    
    public int somar(int a, int b, int c) {
        return a + b + c;
    }
    
    public int subtrair(int a, int b) {
        return a - b;
    }

    public int subtrair(int a, int b, int c) {
        return a - b - c;
    }

    public int multiplicar(int a, int b){
        return a * b;
    }
    
    public int multiplicar(int a, int b, int c){
        return a * b * c;
    }
    
    public int dividir(int a, int b){
        return a / b;
    }
    
    public int dividir(int a, int b, int c){
            return a / b / c;
    }
    
    public int potencia(int base, int expoente){
        int resultado = 1;
        for(int i = 0; i < expoente; i++){
            resultado *= base;
        }
        return resultado;
    }
}