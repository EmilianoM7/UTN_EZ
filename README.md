# UTN_EZ
Seguimiento de carrera simplificado

## Funcionalidades 

```
* Visualizar materias inscritas y disponibles para cursar agrupadas por nivel(año), filtrando por condicion y por Carrera
* Incluido el sistema de correlativas de las Licenciaturas de Sistemas
* Resumen de cursada (progreso, promedios, y puntos de electiva)
* Mostrar info de cada materia 
* Visualizar horarios de materias inscriptas
```

![Lista de materias](images/EZ_0.png)
![Filtro de lista](images/EZ_1.png)
![Resumen de cursada](images/EZ_2.png)
![Lista de usuarios](images/EZ_3.png)
![Lista de carreras](images/EZ_4.png)

## Estructura del Proyecto

```
app/src/main/java/com/example/ez/
├── backend/                            //usaCases y logica
├── domain/                             //clases de dominio
├── repo/                               //ORM
├── MainActivity.java
├── VistaCarrerasFragment.java
├── VistaMenuFragment.java
├── VistaListarFragment.java
├── VistaEditarMateriaFragment.java
├── VistaInfoResumenFragment.java
└── VistaHorariosFragment.java

```

## Notas Técnicas

```
* Hecho en XML básico, sin dependencias pesadas
* Compatible con API 21+
* Corriendo todo en local, sin coneccion
```
