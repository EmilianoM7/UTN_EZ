package com.example.ez.backend;

import com.example.ez.MainActivity;
import com.example.ez.domain.Condicion;
import com.example.ez.domain.Materia;

public class ResumenCursada {

    public static String[] execute() {
        Materia[] materias = MainActivity.getMateriasDatos();
        // Ingenieria
        int contadorIng = 0;
        int aprobadasIng = 0;
        int acumPromedioIng = 0;
        int regular = 0;
        int inscriptos = 0;
        int disponible = 0;
        int horasCursadas = 0;
        int horasTotales = 0;
        // IA
        int contadorIA = 0;
        int aprobadasIA = 0;
        int acumPromedioIA = 0;
        // SEG
        int contadorSEG = 0;
        int aprobadasSEG = 0;
        int acumPromedioSEG = 0;
        // CD
        int contadorCD = 0;
        int aprobadasCD = 0;
        int acumPromedioCD = 0;
        // Electivas
        int aprobadasElect = 0;
        int electivas = 0;
        int pts = 0;
        int ptsTotales = 20;
        //
        int n = materias.length;

        for (Materia m : materias) {
            if (m.getInscripcion() != null){
                if (m.isElectiva()) {
                    if (m.getInscripcion().getCondicion() == Condicion.Aprobado){
                        aprobadasElect++;
                        pts += m.getPuntos();
                    }
                }
                else {
                    if (m.esCondicionAprobada()){
                        if (m.isEsDeIngenieria()){
                            aprobadasIng++;
                            acumPromedioIng += m.getInscripcion().getNota();
                            horasCursadas += m.getHoras();
                        }
                        if (m.isEsDeIA()){
                            aprobadasIA++;
                            acumPromedioIA += m.getNotaInscripcion();
                        }
                        if (m.isEsDeSEG()){
                            aprobadasSEG++;
                            acumPromedioSEG += m.getNotaInscripcion();
                        }
                        if (m.isEsDeCD()){
                            aprobadasCD++;
                            acumPromedioCD += m.getNotaInscripcion();
                        }
                    }
                    else if (m.esCondicionRegular()) {
                        regular++;
                        horasCursadas += m.getHoras();
                    }
                }
                if (m.esCondicionInscripta()){
                    disponible++;
                    inscriptos++;
                }
            }
            else if (m.isCursable()) {disponible++;}

            if (m.isEsDeIngenieria()){
                contadorIng++;
                horasTotales += m.getHoras();
            }
            if (m.isEsDeIA()){contadorIA++;}
            if (m.isEsDeSEG()){contadorSEG++;}
            if (m.isEsDeCD()){contadorCD++;}
            if (m.isElectiva()) {electivas++;}

        }

        // horas
        int horasRestantes = horasTotales - horasCursadas;

        return new String[]{
                // Ing
                "" + aprobadasIng,
                "" + contadorIng,
                "" + regular,
                "" + inscriptos,
                "" + disponible,
                "" + promedio(acumPromedioIng, aprobadasIng),
                "" + horasCursadas,
                "" + horasRestantes,
                // IA
                "" + aprobadasIA,
                "" + contadorIA,
                "" + promedio(acumPromedioIA,aprobadasIA),
                // SEG
                "" + aprobadasSEG,
                "" + contadorSEG,
                "" + promedio(acumPromedioSEG,aprobadasSEG),
                // CD
                "" + aprobadasCD,
                "" + contadorCD,
                "" + promedio(acumPromedioCD,aprobadasCD),
                // Elect
                "" + aprobadasElect,
                "" + pts,
                "" + ptsTotales,
                "" + n
        };
    }

    static Double promedio (int acum, int n){
        if (n == 0) return 0.0;
        return (double) Math.round((double) acum / n * 100) / 100;
    }

    static int porcentaje (int a, int b){
        if (b == 0) return 0;
        return Math.round( (float) a / b * 100);
    }

}
