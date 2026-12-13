package com.example.ez.domain;

import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Materia {

    private int orden;
    private String nombre;
    private String sigla;
    private String modalidad;
    private boolean electiva;
    private boolean cursable;
    private int[] correlativasReg;
    private int[] correlativasAp;
    private int puntos;
    private int horas;
    private Inscripcion inscripcion = null;
    private Nivel nivel;
    private Especialiad especialiad;
    private boolean esDeIngenieria;
    private boolean esDeIA;
    private boolean esDeSEG;
    private boolean esDeCD;

    public boolean esOrdenMteria(int ord){
        return this.orden == ord;
    }

    public int getNumeroNivel(){return this.nivel.getNumero();}

    public boolean esCursable(){ return this.cursable;}

    public boolean esCondicionInscripta(){
        if (getInscripcion() != null){
            return getInscripcion().esInscrito();
        }
        return false;
    }

    public boolean esCondicionAprobada(){
        if (getInscripcion() != null){
            return getInscripcion().esAprobado();
        }
        return false;
    }

    public boolean esCondicionRegular(){
        if (getInscripcion() != null){
            return getInscripcion().esRegular();
        }
        return false;
    }

    public boolean esDeNivel(int nivel){
        return this.nivel.getNumero() == nivel;
    }

    public void actualizarInscripcion (Inscripcion inscripcion){
        this.inscripcion = new Inscripcion(
                this.getOrden(),
                inscripcion.getAnoInscripcion(),
                inscripcion.getNota(),
                inscripcion.getNombreComison(),
                inscripcion.getCondicion()
        );
    }

    public char getLetraCodicion(){
        if (inscripcion != null){
            return inscripcion.getLetraCondicion();
        }
        return cursable ? 'D' : 'N';
    }

    public String getSiglaCodicion(){
        if (inscripcion != null){
            return inscripcion.getSiglaCondicion();
        }
        return "";
    }

    public char getLetraEspecialidad(){
        if (especialiad != null){
            return especialiad.getLetra();
        }
        return 'X';
    }

    public String getNombreCondicion(){
        return Condicion.fromLetra(getLetraCodicion()).name();
    }

    public int getOrdenCondicionActual (){
        if (inscripcion != null){
            return inscripcion.getOrdenCondicion(getLetraCodicion());
        }
        return cursable ? Condicion.Disponible.ordinal() : Condicion.NoDisponible.ordinal();
    }

    public String getNombreComision(){
        if (inscripcion != null){
            return inscripcion.getNombreComison();
        }
        return "noComision";
    }

    public int getAnoInscripcion(){
        if (inscripcion != null){
            return inscripcion.getAnoInscripcion();
        }
        return 0;
    }

    public int getNotaInscripcion() {
        if (inscripcion != null){
            return inscripcion.getNota();
        }
        return 0;
    }

    public String getNombreEspecialidad(){
        return especialiad.name();
    }

    public char contieneCorrelativa(int orden){
        if (this.correlativasReg[0] != 0){
            Set<Integer> setRegulares = new HashSet<>();
            for (int valor : this.correlativasReg) {
                setRegulares.add(valor);
            }
            if (setRegulares.contains(orden)){
                return 'R';
            }
        }
        if (this.correlativasAp[0] != 0){
            Set<Integer> setAprobadas = new HashSet<>();
            for (int valor : this.correlativasAp) {
                setAprobadas.add(valor);
            }
            if (setAprobadas.contains(orden)){
                return 'A';
            }
        }
        return 'N';
    }

    public String str(){
        return nivel.getNumero() + "." + orden + "." + especialiad.getLetra() + "." + sigla;
    }
}
