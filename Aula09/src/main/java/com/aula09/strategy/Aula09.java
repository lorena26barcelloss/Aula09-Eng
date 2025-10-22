/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.aula09.strategy;

import br.padroes.strategy.Aritmetica;
import br.padroes.strategy.Geometrica;
import br.padroes.strategy.MediaStrategy;

public class Aula09 {
    public static void main(String[] args) {
        // Testando com Média Aritmética
        MediaStrategy estrategia1 = new Aritmetica();
        Disciplina d1 = new Disciplina(estrategia1);
        d1.setNome("Padrões de Desenvolvimento");
        d1.setP1(10);
        d1.setP2(5);
        d1.calcularMedia();

        System.out.printf("Disciplina: %s%nP1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d1.getNome(), d1.getP1(), d1.getP2(), d1.getMedia(), d1.getSituacao());

        // Testando com Média Geométrica
        MediaStrategy estrategia2 = new Geometrica();
        Disciplina d2 = new Disciplina(estrategia2);
        d2.setNome("Algoritmos");
        d2.setP1(10);
        d2.setP2(5);
        d2.calcularMedia();

        System.out.printf("Disciplina: %s%nP1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d2.getNome(), d2.getP1(), d2.getP2(), d2.getMedia(), d2.getSituacao());
    }
}
