public class Calculadora {
    private int n1;
    private int n2;

    public Calculadora() {
        this.n1 = 0;
        this.n2 = 0;
    }

    public Calculadora(int numero1, int numero2) {
        this.n1 = numero1;
        this.n2 = numero2;
    }

    public int sumar() {
        return this.n1 + this.n2;
    }

    public int multiplicar() {
        return this.n1 * this.n2;
    }

    public void setNumero1(int numero1) {
        this.n1 = numero1;
    }

    public void setNumero2(int numero2) {
        this.n2 = numero2;
    }
}
