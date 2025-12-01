package clases;

import java.util.ArrayList;

public class CalculadoraCredito {

    public static class Cuota {
        public int numero;
        public double cuotaMensual;
        public double interes;
        public double capital;
        public double saldo;

        public Cuota(int numero, double cuota, double interes, double capital, double saldo) {
            this.numero = numero;
            this.cuotaMensual = cuota;
            this.interes = interes;
            this.capital = capital;
            this.saldo = saldo;
        }
    }

    public static ArrayList<Cuota> generarCronograma(double prestamo, double tasaAnual, int meses) {
        ArrayList<Cuota> cronograma = new ArrayList<>();

        double tasaMensual = (tasaAnual / 100) / 12;

        double cuota = prestamo * (tasaMensual * Math.pow(1 + tasaMensual, meses)) 
                                / (Math.pow(1 + tasaMensual, meses) - 1);
        
        double saldo = prestamo;
        
        for (int i = 1; i <= meses; i++) {
            double interesMes = saldo * tasaMensual;
            double capitalMes = cuota - interesMes;
            saldo -= capitalMes;
            
            if (saldo < 0) saldo = 0; // Ajuste final
            
            cronograma.add(new Cuota(i, cuota, interesMes, capitalMes, saldo));
        }
        
        return cronograma;
    }
}