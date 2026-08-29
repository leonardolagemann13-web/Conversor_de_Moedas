package model;

public class Conversor {
    private double v1;
    private double cota;

    // Construtor
    public Conversor(double v1, double cota){
        this.v1 = v1;
        this.cota = cota;
    }

    // metodo para converter para dolar
    public double paraDolar(){
        return v1 / cota;
    }

    // metodo que retorna o resultado parDolar
    public String getResutadoDolar(){
        String resultado;
        resultado = "Conversão Real -> Dólar\n" +
                "R$ " + v1 + " = $ " + paraDolar() + "\n\n";
        return resultado;
    }

    // metodo para converter para real
    public double paraReal(){
        return v1 * cota;
    }

    // metodo que retorna o resultado paraReal
    public String getResultadoReal(){
        String resultado;
        resultado = "Conversão Dólar - > Real\n" +
                "R$ " + v1 + " = $ " + paraReal() + "\n\n";
        return resultado;
    }
}
