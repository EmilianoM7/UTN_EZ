package com.example.ez.backend;

import android.content.Context;

import com.example.ez.domain.Materia;
import com.example.ez.repo.InscripcionCSV;

import java.util.Arrays;

public class GuardarInscripcion {

    public static Materia[] excecute(
            Context context,
            Materia[] materias,
            Materia materia,
            char letraCarrera,
            String nombreAlumno,
            boolean eliminar
    ){
        Logger.logBackend("***** 1");
        for (Materia mat : materias) {
            Logger.logBackend("***** 1.5");
            Logger.logBackend("mat.getInscripcion() != null " + (mat.getInscripcion() != null));
            if(!eliminar) {
                if (
                        mat.getNotaInscripcion() != materia.getNotaInscripcion()
                        || mat.getOrdenCondicionActual() != materia.getOrdenCondicionActual()
                ){
                    Logger.logBackend("***** 2");
                    mat.actualizarInscripcion(materia.getInscripcion());
                    InscripcionCSV.guardarInscripcion(context,mat.getInscripcion(),letraCarrera,nombreAlumno);
                }
                Logger.logBackend("***** 3");
            }
            else if(mat.getInscripcion() != null){
                InscripcionCSV.eliminarInscripcionMateria(context, mat.getInscripcion(), letraCarrera, nombreAlumno);
                mat.setInscripcion(null);
            }

        }
        if(eliminar){
            InscripcionCSV.eliminarInscripcionMateria(context,materia.getInscripcion(),letraCarrera,nombreAlumno);
            materia.setInscripcion(null);
        }
        else {
            InscripcionCSV.guardarInscripcion(context,materia.getInscripcion(),letraCarrera,nombreAlumno);
        }
        Logger.logBackend("***** 4");
        Logger.logBackend("equivalentes:" + materias.length);
        Materia[] res = new Materia[materias.length +1];
        Logger.logBackend("res:" + res.length);
        res[0] = materia;
        for (int i = 1; i < res.length; i++) {
            res[i] = materias[i-1];
        }
        Logger.logBackend("***** 5");
        return res;
    }
}
