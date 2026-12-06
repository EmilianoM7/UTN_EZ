package com.example.ez;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class VistaInfoResumenFragment extends Fragment {

    private String tipo;
    private String[] datos;
    private LinearLayout containerInfo;

    public static VistaInfoResumenFragment newInstance(String tipo, String[] datos) {
        VistaInfoResumenFragment fragment = new VistaInfoResumenFragment();
        Bundle args = new Bundle();
        args.putString("tipo", tipo);
        args.putStringArray("datos", datos);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vista_info_resumen, container, false);

        if (getArguments() != null) {
            tipo = getArguments().getString("tipo");
            datos = getArguments().getStringArray("datos");
        }

        TextView txtTitulo = view.findViewById(R.id.txtTitulo);
        txtTitulo.setText(tipo);

        Button btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> getActivity().onBackPressed());

        containerInfo = view.findViewById(R.id.containerInfo);

        if (tipo.equals("InfoCarrera")) {
            mostrarInfoCarrera();
        } else if (tipo.equals("ResumenCursada")) {
            mostrarResumenCursada();
        } else if (tipo.equals("InfoMateria")) {
            mostrarInfoMateria();
        }

        return view;
    }

    private void mostrarInfoCarrera() {
        // [letraCarrera, nombreCarrera, titulo, tituloMedio, horasCarrera, materiasCarrera, descripcionCarrera]
        agregarTexto(datos[1]  + " - " + datos[0], true);
        //agregarTexto("", false);
        agregarTexto("Título: ", true);
        agregarTexto(datos[2], false);
        agregarTexto("", false);
        agregarTexto("Título Intermedio: ", true);
        agregarTexto(datos[3], false);
        agregarTexto("", false);
        agregarTexto("Horas totales: ", true);
        agregarTexto(datos[4], false);
        agregarTexto("", false);
        agregarTexto("Cantidad de materias: ", true);
        agregarTexto(datos[5], false);
        agregarTexto("", false);
        agregarTexto("Descripción:", true);
        agregarTexto(datos[6], false);
    }

    private void mostrarResumenCursada() {
        // Ing
        agregarTexto("Ingenieria", true);
        agregarTexto("Aprobadas: " + datos[0] + "/" + datos[1], false);
        agregarTexto("Regulares: " + datos[2], false);
        agregarTexto("Inscriptas: " + datos[3] + "/" + datos[4], false);
        agregarTexto("Promedio: " + datos[5], false);
        agregarTexto("Horas: " + datos[6] + " (" + datos[7] + " restantes)", false);
        agregarTexto("", false);
        if(MainActivity.getCarreraActual() == 'K'){
            // IA
            agregarTexto("IA", true);
            agregarTexto("Aprobadas: " + datos[8] + "/" + datos[9], false);
            agregarTexto("Promedio: " + datos[10], false);
            agregarTexto("", false);
            // SEG
            agregarTexto("Seguridad", true);
            agregarTexto("Aprobadas: " + datos[11] + "/" + datos[12], false);
            agregarTexto("Promedio: " + datos[13], false);
            agregarTexto("", false);
            // CD
            agregarTexto("Ciencia de Datos", true);
            agregarTexto("Aprobadas: " + datos[14] + "/" + datos[15], false);
            agregarTexto("Promedio: " + datos[16], false);
            agregarTexto("", false);
        }
        // Elect
        agregarTexto("Electivas", true);
        agregarTexto("Aprobadas: " + datos[17] + " (" + datos[18] + "/" + datos[19] + " pts)" , false);
    }

    private void mostrarInfoMateria() {
        // [orden, sigla, nombreMateria, descripcionMateria, programaMateria]
        agregarTexto(datos[0] + " - " + datos[1] + ":", true);
        agregarTexto(datos[2], false);
        agregarTexto("", false);
        agregarTexto("Descripción:", true);
        agregarTexto(datos[3], false);
        agregarTexto("", false);
        agregarTexto("Programa:", true);
        agregarTexto(datos[4], false);
    }

    private void agregarTexto(String texto, boolean bold) {
        TextView txt = new TextView(getContext());
        txt.setText(texto);
        txt.setTextSize(16);
        txt.setTextColor(Color.parseColor("#000000"));
        if (bold) {
            txt.setTypeface(null, android.graphics.Typeface.BOLD);
            txt.setBackgroundColor(Color.parseColor("#AFCBFF"));
        }
        txt.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) txt.getLayoutParams();
        params.setMargins(0, 8, 0, 8);
        txt.setLayoutParams(params);
        containerInfo.addView(txt);
    }



}