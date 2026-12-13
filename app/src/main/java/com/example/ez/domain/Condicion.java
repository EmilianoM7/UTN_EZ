package com.example.ez.domain;

public enum Condicion {
    Regular('R',"Reg."),
    Aprobado('A',"Apr."),
    Inscripto('I',"Ins."),
    Disponible('D',""),
    NoDisponible('N',"");

    private final char letra;
    private final String sigla;

    Condicion(char letra, String sigla){
        this.letra = letra;
        this.sigla = sigla;
    }

    public char getLetra(){
        return this.letra;
    }

    public String getSigla(){
        return this.sigla;
    }

    public static Condicion fromLetra(char let) {
        for (Condicion e : values()) {
            if (e.letra == Character.toUpperCase(let)) {
                return e;
            }
        }
        return NoDisponible; // equivalente NULL
    }

    public static int getOrden (char letra){
        return fromLetra(letra).ordinal();
    }

}
