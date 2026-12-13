package com.example.ez;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.ez.backend.Backend;
import com.example.ez.backend.Logger;
import com.example.ez.domain.Condicion;
import com.example.ez.domain.Inscripcion;
import com.example.ez.domain.Materia;
import com.example.ez.domain.Nivel;

import java.util.List;

public class VistaListarFragment extends Fragment {

    // container
    private LinearLayout containerLista;
    private Button btnOptions;

    int grisClaro = Color.parseColor("#E5E5E5");
    int grisMedio = Color.parseColor("#E0E0E0");
    int grisOscuro = Color.parseColor("#9E9E9E");
    int azul = Color.parseColor("#AFCBFF");
    int azulLetra = Color.parseColor("#3465a4");
    int verde = Color.parseColor("#77bc65");
    int verdeLetra = Color.parseColor("#0c4d16");
    int amarillo = Color.parseColor("#ffd428");
    int naranja = Color.parseColor("#ffb66c");
    int grisLetra = Color.parseColor("#666666");
    String separadorInfo = "   |   ";

    // ENV
    MainActivity mainActivity;
    Materia materiaActual;

    // logica de Filtrado de materias
    String[] nombresElectivas = {"Electivas"};
    private boolean[] mostrarElectivas = {true};
    String[] nombresCondicion = {"Aprobadas","Regulares", "Inscriptas", "Disponibles", "No Disponibles"};
    private boolean[] mostrarCondicion = {true,true,true,true,true};
    String[] nombresCarreras = {"Sistemas", "IA", "Seguridad", "Ciencias de Datos"};
    private boolean[] mostrarCarreras = {true,false,false,false};

    //

    public static VistaListarFragment newInstance() {
        VistaListarFragment fragment = new VistaListarFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vista_listar, container, false);

        // titulo
        TextView txtTitulo = view.findViewById(R.id.txtTitulo);
        txtTitulo.setText("Lista de Materias");
        // boton back
        Button btnBack = view.findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> getActivity().onBackPressed());
        //boton opciones
        Button btnMenu = view.findViewById(R.id.btnMenu);
        btnMenu.setOnClickListener(v -> { accionBotonOpciones();});

        // get ID container principal de la lista
        containerLista = view.findViewById(R.id.containerLista);

        actualizarLista();
        return view;
    }

    public void actualizarLista() {
        // Limpiar contenedor
        containerLista.removeAllViews();

        // Crear los niveles y añadirlos al containerLista
        for (Nivel n : Nivel.values()) {
            if (n.getNumero() != 0) {
                LinearLayout nuevoNivel = crearGrupoNivel(n.getNumero());
                if (nuevoNivel != null){
                    containerLista.addView(nuevoNivel);
                }
            }
        }
    }

    private LinearLayout crearGrupoNivel(int nivel) {

        // Contenedor principal del grupo
        LinearLayout grupoLayout = nuevoLinar(true, Color.WHITE, 0, 0);
        setMargins(grupoLayout, 0, 0, 0, 8);

        // buscar datos filtrados
        List<Materia> filtrado = Backend.filtrarMateriasCC(nivel, this.mostrarElectivas[0],this.mostrarCondicion, this.mostrarCarreras);
        Logger.log(nivel + ":" + filtrado.size());

        // si al filtrar mateias, hay materias en ese nivel, crea HEADER y CONTENIDO
        if (!filtrado.isEmpty()){
            // crear
            LinearLayout nuevoContenido = crearContenido(filtrado, true);
            LinearLayout nuevoHeader = crearHeader(nivel, filtrado.size(), nuevoContenido, true);
            //agregar
            grupoLayout.addView(nuevoHeader);
            grupoLayout.addView(nuevoContenido);
            //
            return grupoLayout;
        }
        return null;
    }

    public LinearLayout crearHeader(int nivel, int cantidadMaterias, LinearLayout contenidoMostrar, boolean hayMaterias ){

        LinearLayout header = nuevoLinar(false, grisMedio, 8, 8);

        // TextView del nivel
        String nombreHeader = Nivel.fromNumero(nivel).name() + " (" + cantidadMaterias + ")";
        TextView tvNivel = nuevoTexto(nombreHeader, 16, Color.BLACK,0, true, true, true);

        // TextView del indicador (flecha)
        TextView tvIndicador = nuevoTexto("▼", 14, grisLetra, 0, false, false, false);

        header.addView(tvNivel);
        header.addView(tvIndicador);

        // Click listener para colapsar/expandir
        header.setOnClickListener(v -> {
            if (contenidoMostrar.getVisibility() == View.VISIBLE) {
                contenidoMostrar.setVisibility(View.GONE);
                tvIndicador.setText("▼");
            } else {
                contenidoMostrar.setVisibility(View.VISIBLE);
                tvIndicador.setText("▲");
            }
        });

        // expandir si contiene materias
        if (hayMaterias){
            header.performClick();
        }
        return header;
    }

    public LinearLayout crearContenido(List<Materia> materias, boolean hayMaterias){

        //layout principal
        LinearLayout layoutContenido = nuevoLinar(true,0,8,8);

        // colapsar layoutContenido por defecto
        layoutContenido.setVisibility(View.GONE);

        // Creat y agregar cada dato al layoutContenido
        for (Materia mat : materias) {

            // layout por item
            LinearLayout layoutItem = nuevoLinar(false, 0, 4, 6);

            // TextView clave
            TextView tvNombreMateria = nuevoTexto("", 14, Color.BLACK, 0, false, false, true);

            // TextView valor
            TextView tvNota = nuevoTexto("", 16, Color.BLACK, 0, true, false, false);

            // si hay materias setea materias de materia
            int color;
            if (hayMaterias){
                // orden - nombre
                tvNombreMateria.setText(ordenElectiva(mat.getOrden()) + mat.getNombre());
                tvNombreMateria.setTextColor(Color.BLACK);
                color = colorCondicion(mat.getLetraCodicion());
                // nota
                String nota = mat.esCondicionAprobada() ? "" + mat.getNotaInscripcion() : "";
                tvNota.setText(nota);
                // accion seleccionar materia
                layoutItem.setOnClickListener(v -> {
                    accionSeleccionarMateria(mat);
                });
            }
            else {
                tvNombreMateria.setText("sin_materias");
                tvNombreMateria.setTextColor(Color.WHITE);
                color = grisOscuro;
            }

            // insetrat clave y valor
            layoutItem.addView(tvNombreMateria);
            layoutItem.addView(tvNota);

            //estilo
            layoutItem.setBackground(nuevoFondo(color,1,Color.GRAY,8));
            setMargins(layoutItem, 0, 0, 0, 4);

            //insertar materia
            layoutContenido.addView(layoutItem);
        }
        return layoutContenido;
    }

    // ACCION

    private void accionBotonOpciones() {
        AlertDialog dialog1 = nuevoDialogo("Menu opciones");
        // Layout ppal OPCIONES
        LinearLayout layoutDialogo = nuevoLinar(true,0,8,4);
        CheckBox[] cbx_electivas = new CheckBox[nombresElectivas.length];
        layoutDialogo.addView(nuevoConjuntoCBX(
                "Mostrar Electivas:", cbx_electivas, nombresElectivas, mostrarElectivas));
        // conjunto CBX carreras
        CheckBox[] cbx_carreras = new CheckBox[nombresCarreras.length];
        layoutDialogo.addView(nuevoConjuntoCBX(
                "Mostrar por Carrera:", cbx_carreras, nombresCarreras, mostrarCarreras));
        // conjunto CBX condiciones
        CheckBox[] cbx_condiciones = new CheckBox[nombresCondicion.length];
        layoutDialogo.addView(nuevoConjuntoCBX(
                "Mostrar por Condicion:", cbx_condiciones, nombresCondicion, mostrarCondicion));
        // scroll
        ScrollView scroll = new ScrollView(requireContext());
        scroll.addView(layoutDialogo);
        dialog1.setView(scroll);
        dialog1.setButton(AlertDialog.BUTTON_NEUTRAL, "Cancelar", (dialog, which) -> {});
        // Aplicar config
        dialog1.setButton(AlertDialog.BUTTON_POSITIVE, "Aceptar", (
                dialog, which) ->
            {
                boolean hayCambiosConfig = cbx_electivas[0].isChecked() != mostrarElectivas[0];
                if (!hayCambiosConfig) {
                    for (int i = 0; i < cbx_carreras.length; i++) {
                        if (cbx_carreras[i].isChecked() != mostrarCarreras[i]) {
                            hayCambiosConfig = true;
                            break;
                        }
                    }
                    if (!hayCambiosConfig) {
                        for (int i = 0; i < cbx_condiciones.length; i++) {
                            if (cbx_condiciones[i].isChecked() != mostrarCondicion[i]) {
                                hayCambiosConfig = true;
                                break;
                            }
                        }
                    }
                }
                if (hayCambiosConfig){
                    mostrarElectivas[0] = cbx_electivas[0].isChecked();
                    for (int i = 0; i < mostrarCondicion.length; i++) {
                        mostrarCondicion[i] = cbx_condiciones[i].isChecked();
                    }
                    for (int i = 0; i < mostrarCarreras.length; i++) {
                        mostrarCarreras[i] = cbx_carreras[i].isChecked();
                    }
                    //
                    Logger.log("Actualizar con opciones");
                    actualizarLista();
                }
            }
        );
        dialog1.show();
    }

    private LinearLayout nuevoConjuntoCBX (String titulo, CheckBox[] checks, String[] nombresCBX, boolean[] valores){
        LinearLayout layoutConjunto = nuevoLinar(true,0,8,4);
        layoutConjunto.addView(nuevoTexto(titulo, 14, Color.BLACK, 0,
                true, false, false));
        for (int i = 0; i < checks.length; i++) {
            // setear nombre y valor a cada CBX
            checks[i] = nuevoCbx(nombresCBX[i],valores[i]);
            // agregar cada  CBX al layoutDialogo
            layoutConjunto.addView(checks[i]);
        }
        return layoutConjunto;
    }

    private CheckBox nuevoCbx(String texto, boolean valorReferencia){
        CheckBox nuevo = new CheckBox(requireContext());
        nuevo.setText(texto);
        nuevo.setChecked(valorReferencia);
        return nuevo;
    }

    private void accionSeleccionarMateria(Materia mat) {
        AlertDialog dialog1 = nuevoDialogo("");
        // Layout ppal inf
        LinearLayout layoutDialogo = nuevoLinar(true,0,8,4);
        // cuadro titulo materia
        layoutDialogo.addView(nuevoCuadroTituloMateria(mat));
        // cuadro info materia
        layoutDialogo.addView(nuevoCuadroDetallesMateria(mat));
        // cuadro equivalentes
        Materia[] equivalentes = Backend.materiasEquivalentes(mat);
        if (equivalentes.length != 0){
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    equivalentes, "Materias Equivalentes", 0, Color.BLACK, true));
        }
        // cuadro correlativas reg
        Materia[] regulares = MainActivity.getMateriasPorOrden(mat.getCorrelativasReg());
        if (regulares != null){
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    regulares, "<< Correlativas Regulares (R-A)", verde, verdeLetra, true));
        }
        // cuadro correlativas apr
        Materia[] aprobadas = MainActivity.getMateriasPorOrden(mat.getCorrelativasAp());
        if (aprobadas != null){
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    aprobadas, "<< Correlativas Aprobadas (A)", azul, azulLetra, true));
        }
        // cuadro materias que libera Reg
        Materia[] liberadasReg = Backend.materiasQueLibera(mat.getOrden(),'R');
        if (liberadasReg.length > 0){
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    liberadasReg, "Al Regularizar, habilita >>", 0, grisLetra,false));
        }
        // cuadro materias que libera Apr
        Materia[] liberadasApr = Backend.materiasQueLibera(mat.getOrden(),'A');
        if (liberadasApr.length > 0) {
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    liberadasApr, "Al Aprobar, habilita >>", 0, grisLetra, false));
        }
        //
        ScrollView scroll = new ScrollView(requireContext());
        scroll.addView(layoutDialogo);
        dialog1.setView(scroll);
        dialog1.setButton(AlertDialog.BUTTON_NEUTRAL, "Editar", (
                dialog, which) -> accionEditarMateria(mat));
        dialog1.setButton(AlertDialog.BUTTON_POSITIVE, "Aceptar", (
                dialog, which) -> {});
        dialog1.show();
    }

    private void accionEditarMateria(Materia mat) {
        AlertDialog dialog1 = nuevoDialogo("EDITAR");
        // Layout info
        LinearLayout layoutDialogo = nuevoLinar(true,0,8,4);
        layoutDialogo.addView(nuevoCuadroTituloMateria(mat));
        // LayoutEditar
        LinearLayout layoutEditar = nuevoLinar(false,0,4,8);
        // seccion editar condicion
        NumberPicker npk_condicion = nuevoSeccionSelector(
                "Condicion:", layoutEditar, Backend.getNombresCondiciones(true));
        // seccion editar nota
        NumberPicker npk_nota = nuevoSeccionSelector(
                "Nota:", layoutEditar, Backend.getNotasString());
        // seccion editar nota
        String[] nombresComision = Backend.cargarNombresComision(mat);
        if (nombresComision != null){
            NumberPicker npk_comision = nuevoSeccionSelector(
                    "Comision:", layoutEditar, nombresComision);
            layoutEditar.setBackground(nuevoFondo(0,2,grisOscuro,8));
        }
        // -
        layoutDialogo.addView(layoutEditar);
        dialog1.setView(layoutDialogo);
        if (mat.getInscripcion() != null){
            dialog1.setButton(AlertDialog.BUTTON_NEUTRAL, "Borrar", (dialog, which) ->
                    accionBorrarInscripcion(mat)
            );
            // preseleccionar condicion y nota, si es que la materia las tiene
            npk_condicion.setValue(mat.getOrdenCondicionActual());
            npk_nota.setValue(mat.getNotaInscripcion());
            //npk_comision.setValue();
        }
        dialog1.setButton(AlertDialog.BUTTON_NEGATIVE, "Cancelar", (dialog, which) -> {});
        dialog1.setButton(AlertDialog.BUTTON_POSITIVE, "Aceptar", (dialog, which) ->

                accionAceptarEdicion(
                mat,
                npk_condicion.getValue(),
                npk_nota.getValue(),
                ""//npk_comision.getDisplayedValues()[npk_comision.getValue()]
            )
        );

        dialog1.show();
    }

    NumberPicker nuevoSeccionSelector(String titulo, LinearLayout parent, String[] valores){
        LinearLayout layoutSelector = nuevoLinar(true,0,0,0);
        layoutSelector.addView(nuevoTexto(
                titulo,16, Color.BLACK, grisMedio, true, true, false
        ));
        NumberPicker npk_selector = nuevoPickerOpciones(valores);
        layoutSelector.addView(npk_selector);
        parent.addView(layoutSelector);
        return npk_selector;
    }

    private void accionAceptarEdicion(Materia mat, int indiceCondicion, int nota, String nombreComision){
        // si la materia tiene inscripcion
        Materia[] guardado;
        boolean actualizar;
        if (mat.getInscripcion() != null){
            // si hay cambios
            if(mat.getOrdenCondicionActual() != indiceCondicion || mat.getNotaInscripcion() != nota){
                // guardar Inscripcion
                Logger.log("aceptarEdicion-cambios: "
                        + mat.getOrdenCondicionActual() + " > " + indiceCondicion
                        + " - " + mat.getNotaInscripcion() + " > " + nota);
                        //+ " - " + mat.getNombreComision() + " > " + nombreComision);
                guardado = guardarInscripcion(mat, indiceCondicion, nota, nombreComision);
                actualizar = true;
            }
            // si no hay cambios
            else {
                guardado = null;
                actualizar = false;
            }
        }
        // si no tiene inscripcion
        else{
            // guardar inscripcion
            guardado = guardarInscripcion(mat, indiceCondicion, nota, nombreComision);
            actualizar = true;
        }
        mostrarMensajeConfirmacionEdicion("guardar",guardado, actualizar);
    }

    private void accionBorrarInscripcion(Materia mat){
        new AlertDialog.Builder(getContext())
                .setTitle("Borrar:")
                .setMessage("Inscripcion a " + mat.getNombre())
                .setPositiveButton("Sí", (dialog, which) -> {
                    Materia[] borrado = Backend.eliminarInscripcion(this.getContext(), mat);
                    mostrarMensajeConfirmacionEdicion("eliminar", borrado, true);
                })
                .setNegativeButton("No", null)
                .show();
    }

    private Materia[] guardarInscripcion(Materia mat, int indiceCondicion, int nota, String nombreComision){
        Logger.log("guardarInscripcion: " + mat.getOrden() + " - " + indiceCondicion + " - " + nota);

        mat.setInscripcion(new Inscripcion(
                mat.getOrden(),
                mat.getAnoInscripcion(),
                nota,
                nombreComision,
                Condicion.values()[indiceCondicion]
        ));
        return Backend.guardarInscripcion(this.getContext(), mat);
    }

    private void mostrarMensajeConfirmacionEdicion(String accion, Materia[] guardado, boolean actualizar){
        if (guardado == null){
            AlertDialog dialogSinCambios = nuevoDialogo("Sin Cambios");
            dialogSinCambios.setButton(AlertDialog.BUTTON_POSITIVE, "Aceptar", (
                    dialog, which) -> {});
            dialogSinCambios.show();
        }
        else {
            AlertDialog dialogGuardado = nuevoDialogo("Exito al " + accion + ".");
            // Layout ppal inf
            LinearLayout layoutDialogo = nuevoLinar(true,0,8,4);
            // cuadro equivalentes
            layoutDialogo.addView(nuevoLayoutCorrelativas(
                    guardado, "Materias modificadas:", 0, Color.BLACK, true));

            ScrollView scroll = new ScrollView(requireContext());
            scroll.addView(layoutDialogo);
            dialogGuardado.setView(scroll);

            dialogGuardado.setButton(AlertDialog.BUTTON_POSITIVE, "Aceptar", (
                    dialog, which) -> {});
            dialogGuardado.show();
        }

        if (actualizar){
            MainActivity.actualizarInscripicones(this.getContext());
            actualizarLista();
        }
    }

    // GRAFICO GENERICO

    LinearLayout nuevoCuadroTituloMateria(Materia mat){
        LinearLayout layoutTitulo = nuevoLinar(false,0,8,8);
        layoutTitulo.addView(nuevoTexto(
                ordenElectiva(mat.getOrden()) + mat.getNombre(),
                20, Color.BLACK, 0, false, false, true
        ));
        String condicionNota = "";
        if(mat.getInscripcion() != null){
            condicionNota = mat.getNombreCondicion() + ": " + mat.getNotaInscripcion();
        }
        else{
            condicionNota = mat.esCursable() ? Condicion.Disponible.name() : Condicion.NoDisponible.name();
        }
        layoutTitulo.addView(nuevoTexto(condicionNota,
                16, Color.BLACK, 0, true, false, false
        ));
        layoutTitulo.setBackground(nuevoFondo(
                colorCondicion(mat.getLetraCodicion()),
                2,Color.BLACK,8));
        setMargins(layoutTitulo, 0, 8, 0, 8);
        return layoutTitulo;
    }

    LinearLayout nuevoCuadroDetallesMateria(Materia mat){
        LinearLayout layoutDetalles = nuevoLinar(true,0,0,8);

        String detalles =
                mat.getEspecialiad().name() + separadorInfo +
                mat.getModalidad() + separadorInfo +
                (mat.getPuntos() != 0 ? mat.getPuntos() + " pts" : mat.getHoras() + " hs");

        layoutDetalles.addView(nuevoTexto(detalles, 16, Color.BLACK, 0, false, true, false));

        layoutDetalles.setBackground(nuevoFondo(0,2,Color.BLACK,8));
        setMargins(layoutDetalles, 0, 0, 0, 8);
        return layoutDetalles;
    }

    LinearLayout nuevoLayoutCorrelativas(Materia[] materias, String titulo, int colorFondo,
                                         int colorBorde, boolean mostrarLetra){
        LinearLayout layoutCorrelativas = nuevoLinar(true,0,4,8);
        TextView txtReg = nuevoTexto(titulo, 16, Color.BLACK, 0, true, true, false);
        layoutCorrelativas.addView(txtReg);

        for (Materia mat : materias) {
            LinearLayout linearMateria = nuevoLinar(false, 0, 0, 0);
            linearMateria.addView(nuevoTexto(
                    ordenElectiva(mat.getOrden()) + mat.getNombre(),
                    14, Color.BLACK, 0, false, false, true
            ));
            if (mostrarLetra) {
                linearMateria.addView(nuevoTexto(
                        "" + mat.getLetraCodicion(),
                        14, Color.BLACK, 0, true, false, false
                ));
            }
            linearMateria.setBackgroundColor(colorCondicion(mat.getLetraCodicion()));
            layoutCorrelativas.addView(linearMateria);
        }

        layoutCorrelativas.setBackground(nuevoFondo(colorFondo,2,colorBorde,8));
        setMargins(layoutCorrelativas, 0, 0, 0, 8);

        return layoutCorrelativas;
    }

    // TODO selector

    LinearLayout nuevoLinar (boolean vertical, int colorFondo, int paddingH, int paddingV) {
        LinearLayout linear = new LinearLayout(requireContext());

        // Asignar LayoutParams al LinearLayout
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
        );
        linear.setLayoutParams(params);

        if (vertical) {linear.setOrientation(LinearLayout.VERTICAL);}
        else {linear.setOrientation(LinearLayout.HORIZONTAL);}

        if (colorFondo != 0){
            linear.setBackgroundColor(colorFondo);
        }
        linear.setGravity(Gravity.CENTER);
        linear.setPadding(dpToPx(paddingH), dpToPx(paddingV), dpToPx(paddingH), dpToPx(paddingV));

        return linear;
    }
    
    TextView nuevoTexto(String texto, int tamano, int colorTexto, int colorFondo,
                        boolean bold, boolean centrado, boolean ajustarAncho){
        TextView txt = new TextView(requireContext());
        // atrib
        txt.setText(texto);
        txt.setTextSize(tamano == 0 ? 16 : tamano);
        txt.setTextColor(Color.BLACK);
        if (bold) {
            txt.setTypeface(null, Typeface.BOLD);
        }
        if (centrado){
            txt.setGravity(Gravity.CENTER);
        }
        txt.setTextColor(colorTexto);
        if (colorFondo != 0){
            txt.setBackgroundColor(colorFondo);
        }
        txt.setPadding(12,4,12,4);
        if (ajustarAncho){
            LinearLayout.LayoutParams nivelParams = new LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1
            );
            txt.setLayoutParams(nivelParams);
        }

        //return
        return txt;
    }

    AlertDialog nuevoDialogo(String titulo){
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(titulo);
        AlertDialog dialog = builder.create();

        // estilo
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(nuevoFondo(grisClaro,1,Color.BLACK,20));
        }

        return dialog;
    }

    GradientDrawable nuevoFondo (int colorFondo, int borde, int colorBorde, int radio){
        GradientDrawable drawable = new GradientDrawable();
        if (colorFondo != 0){
            drawable.setColor(colorFondo);
        }
        drawable.setCornerRadius(radio);
        drawable.setStroke(borde, colorBorde);
        return drawable;
    }

    NumberPicker nuevoPickerOpciones(String[] condiciones) {
        NumberPicker picker = new NumberPicker(requireContext());
        picker.setMinValue(0);
        picker.setMaxValue(condiciones.length - 1);
        picker.setDisplayedValues(condiciones);
        return picker;
    }

    // AUX

    int colorCondicion(char condicion){
        int c = grisClaro; // NoDisponible
        switch (condicion) {
            case 'A': c = azul; break; // Aprobado
            case 'R': c = verde; break; // Regular
            case 'D': c = amarillo; break; // Disponible
            case 'I': c = naranja; break; // Inscripto
        }
        return c;
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    public void setMargins(LinearLayout linearLayout, int left, int top, int right, int bottom) {
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        params.setMargins(left, top, right, bottom);
        linearLayout.setLayoutParams(params);
    }

    private String ordenElectiva(int orden){
        // refactor Licenciaturas
        String r = "";
        if (orden >= 100 && orden <= 199){ r += ("E"); }
        else if (orden >= 200 && orden <= 299){ r += ("IA"); }
        else if (orden >= 300 && orden <= 399){ r += ("SEG"); }
        else if (orden >= 400){ r += ("CD"); }
        else {r += (orden); }
        return (r + " - ");
    }

}