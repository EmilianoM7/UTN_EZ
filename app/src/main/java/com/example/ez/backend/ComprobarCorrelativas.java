package com.example.ez.backend;

import com.example.ez.domain.Materia;

import java.util.HashSet;
import java.util.Set;

public class ComprobarCorrelativas {

    public static boolean excecute(Materia mat, int[] reg, int[] apr){
        // juntar reg y apr
        int[] alMenosRegular = juntarVectores(reg,apr);

        // comprobar
        return contieneTodos(alMenosRegular, mat.getCorrelativasReg())
                && contieneTodos(apr, mat.getCorrelativasAp());
    }

    private static boolean contieneTodos(int[] actuales, int[] necesarias) {

        if (necesarias[0] != 0){
            Set<Integer> conjunto = new HashSet<>();
            for (int valor : actuales) {
                conjunto.add(valor);
            }

            for (int elemento : necesarias) {
                if (!conjunto.contains(elemento)) {
                    return false;
                }
            }
        }

        return true;
    }

    private static int[] juntarVectores(int[] reg, int[] apr){
        int[] juntado = new int[reg.length + apr.length];
        for (int i = 0; i < reg.length; i++) {
            juntado[i] = reg[i];
        }
        for (int i = 0; i < apr.length; i++) {
            juntado[i + reg.length] = apr[i];
        }
        return juntado;
    }

}
