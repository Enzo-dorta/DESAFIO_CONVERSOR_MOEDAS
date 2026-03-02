package com.example.conversor_moedas;

import com.example.conversor_moedas.convert.Convert;
import com.example.conversor_moedas.types.CoinType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class ConversorMoedasApplication implements CommandLineRunner{

    public static void main (String[] args) {
        SpringApplication.run(ConversorMoedasApplication.class, args);
    }

    @Override
    public void run(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        CoinType[] moedas = CoinType.values();

        System.out.println("Selecione a moeda de origem:");
        for (int i = 0; i < moedas.length; i++) {
            System.out.println(i + " - " + moedas[i]);
        }
        CoinType origin = moedas[scanner.nextInt()];

        System.out.println("Selecione a moeda de DESTINO:");
        for (int i = 0; i < moedas.length; i++) {
            System.out.println(i + " - " + moedas[i]);
        }
        CoinType destine = moedas[scanner.nextInt()];

        System.out.println("Qual valor deseja converter?");
        double valor = scanner.nextDouble();

        Convert conversor = new Convert();
        conversor.setCoin1(origin);
        conversor.setCoin2(destine);
        conversor.value = valor;


        conversor.converter();
    }
}
