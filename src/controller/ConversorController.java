package controller;
import model.Conversor;
public class ConversorController {
    public Conversor conversor(double v1, double cota){
        return new Conversor(v1, cota);
    }
}
