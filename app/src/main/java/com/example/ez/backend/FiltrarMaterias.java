package com.example.ez.backend;

import com.example.ez.domain.Materia;

import java.util.ArrayList;
import java.util.List;

public class FiltrarMaterias {

    public static List<Materia> excecute(Materia[] materias, int nivel, boolean mostrarElectivas, boolean[] mostrarCondicion, boolean[] mostrarCarreras){
        boolean
                mostrarApDi = mostrarCondicion[0],
                mostrarReg = mostrarCondicion[1],
                mostrarInsc = mostrarCondicion[2],
                mostrarDisp = mostrarCondicion[3],
                mostrarNoDisp = mostrarCondicion[4],
                // refactor Licenciaturas
                mostrarING = mostrarCarreras[0],
                mostrarIA = mostrarCarreras[1],
                mostrarSEG = mostrarCarreras[2],
                mostrarCD = mostrarCarreras[3];

        List<Materia> filtro = new ArrayList<>();

        for (Materia mat : materias){
            // comparar Nivel
            if (mat.esDeNivel(nivel)) {
                // comparar Carrera
                if (
                        (mat.isEsDeIngenieria() && mostrarING)
                                || (mat.isElectiva() && mostrarElectivas)
                                || (mat.isEsDeIA() && mostrarIA)
                                || (mat.isEsDeSEG() && mostrarSEG)
                                || (mat.isEsDeCD() && mostrarCD)
                ) {
                    // comparar Condicion de Inscripta
                    if (mat.getInscripcion() != null) {
                        if (
                                (mostrarApDi && mat.getInscripcion().esAprobado())
                                        || (mostrarReg && mat.getInscripcion().esRegular())
                                        || (mostrarInsc && !mat.getInscripcion().esRegular() && !mat.getInscripcion().esAprobado())
                        ) {
                            filtro.add(mat);
                        }
                    }
                    // comparar Disponibilidad de NoInscripta
                    else if (
                            (mostrarDisp && mat.esCursable())
                                    || (mostrarNoDisp && !mat.esCursable())
                    ) {
                        filtro.add(mat);
                    }
                }
            }
        }
        return filtro;
    }
}
