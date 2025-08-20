/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grupo3_sistema_gimnasio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author ashle
 */
public class Metodos {

    // creamos arrgelo de actividades 
    private Actividad[] actividades = new Actividad[20];   // creamos arrgelo de actividades 
    private int totalDeActividades; // para recorrer el arreglo 

    // arreglo clases de dia 
    private Actividad[] actividadesDia = new Actividad[20];
    private int totalDeActividadesDia; // para recorrer el arreglo 

    // arreglo clases de noche
    private Actividad[] actividadesNoche = new Actividad[20];
    private int totalDeActividadesNoche; // para recorrer el arreglo 

    // objetosSocio es para poder hacer get al array de socios de la clase socio 
    Socio objetosSocio = new Socio();
    Socio[] socios = objetosSocio.getSocio();

    // inicilizar la sala de pesas 
    Pesas salaDePesas = new Pesas(50, 0);

    // Arreglo de cabinas insonorizadas
    cabinasInsonorizadas[] cabinas = new cabinasInsonorizadas[3];
    public static final int duracionMaxima = 30; // 30 minutos cada secion  

    // AREGLO AUDITORIO FITNESS
    private auditorioFitness[] eventosAuditorio = {
        new auditorioFitness("Lunes", "Charla Nutricion", LocalTime.of(10, 0)),
        new auditorioFitness("Martes", "Fisioterapia", LocalTime.of(15, 0)),
        new auditorioFitness("Miercoles", "Relajacion", LocalTime.of(10, 30)),
        new auditorioFitness("Jueves", "Motivavion Deportiva", LocalTime.of(15, 0)),
        new auditorioFitness("Viernes", "preveencion De Lesiones", LocalTime.of(10, 0))};

    // Espacios recreativos 
    espacioRecreativo[] espaciosRecreativos = new espacioRecreativo[6]; // solo hay 6 espacios

    public void incializarEspaciosRecreativos() {
        espaciosRecreativos[0] = new espacioRecreativo(12, 0, "Cancha Futbol 1", 100);
        espaciosRecreativos[1] = new espacioRecreativo(12, 0, "Cancha Futbol 2", 101);
        espaciosRecreativos[2] = new espacioRecreativo(2, 0, "Tenis 1", 102);
        espaciosRecreativos[3] = new espacioRecreativo(2, 0, "Tenis 2", 103);
        espaciosRecreativos[4] = new espacioRecreativo(10, 0, "Baloncesto", 104);
        espaciosRecreativos[5] = new Pinpong(2, 0, "Pinpong", 105);
    }

    //fin
    // Parqueo 
    Parqueo parqueoGymNova = new Parqueo();

    /**
     * This is just to startup parking
     */
    public void inicializarParqueo() {
        parqueoGymNova.inicializarNiveles();

    }

    // INCIALIZAR CLASES DE ACTIVIDADES 
    /**
     * THIS METHOD FILLS OUT RANDOMLY THE INITIAL DATA OF THE PREDITERMINATED
     * ACTIVITIES FOR THE GYM
     */
    public void generarDataInicialActividaddes() {

        String[] nombres = {"Yoga", "Crossfit", "Zumba", "Pilates", "funcionales", "Boxeo"}; // que tenga seis nombres de clases para escoger ojo se pueden repetir no hay problema

        Random rand = new Random(); // para usar de manera aleatoria  
        String momento = "";
        int minuto = 0;
        int hora = 0;
        LocalTime horario = LocalTime.of(0, 0); // inicializamos  horario

        for (int i = 0; i < 6; i++) { // ponemos 6 ya que aunque el espacio del array este predeterminado aun esta en 0 sin data entonces el for debe hacer el recorrido 

            String nombreActividad = nombres[rand.nextInt(nombres.length)]; // el siguiente nombre random del arreglo 
            // asignamos horario random 
            if (i <= 2) {
                /// de las 5 am a las 17 en caso de ser clase de dia 
                hora = 5 + rand.nextInt(13);

                minuto = rand.nextInt(60);  // de 0 a 59 minutos
                horario = LocalTime.of(hora, minuto);

                momento = "Dia";
            }

            if (i > 2) {
                /// de las 18 horas  a las 21 horas en caso de ser clase de noche  
                hora = 18 + rand.nextInt(4);

                minuto = rand.nextInt(60);  // de 0 a 59 minutos
                horario = LocalTime.of(hora, minuto);
                momento = "Noche";
            }

            int capacidadActividad = 5 + rand.nextInt(51); //de 5 personas a 50 personas
            int cantidadActual = 0; // 0 en todas ya que nadie esta inscrito aun 
            int numeroUnico = rand.nextInt(((500 - 100) + 1) + 100); // de 100 a 500

            Actividad actividad = new Actividad(nombreActividad, momento, horario, numeroUnico, capacidadActividad, cantidadActual); // asignamos los valores a las nuevas clases 

            actividades[totalDeActividades] = actividad; // anade 
            totalDeActividades++; //suma 

        }

    }

    /// METODOS REUTILIZABLES 
    
     /**
     * THIS METHOD IS CREATED BECAUSE REPEATLY THROUGHTOUT THE CODE IS NEEDED TO
     * SEE THE LIST AGAIN
     */
    public String verListaClasesGUI() {
        StringBuilder mostrar = new StringBuilder();
        if (totalDeActividades == 0) {
            return "No hay clases disponibles.";
        }
        for (int i = 0; i < totalDeActividades; i++) {
            Actividad a = actividades[i];
            if (a != null) {
                mostrar.append(a.toString()).append("\n");
            }
        }
        return mostrar.toString();
    }

    public void verListaClases() {
        int opcion1 = JOptionPane.showConfirmDialog(null, "¿Necesita ver la lista de Actividades de nuevo? Nota: debe ingresa el numero de unico.");
        boolean verLista = (opcion1 == JOptionPane.YES_OPTION);

        if (verLista) {
            JOptionPane.showInternalMessageDialog(null, "LAS ACTIVIDADES SON: \n" + verListaClasesGUI());
        }
    }

    /**
     * THIS METHOD ALLOWS TO VIEW ALL MEMBER OF THE GYM AND THEIR DATA
     */
    public void visualizarListaSocios() {
        int opcion2 = JOptionPane.showConfirmDialog(null, "¿Necesita ver la lista de Socios? Nota: va a ncesitar el ID unico");

        boolean verLista1 = (opcion2 == JOptionPane.YES_OPTION);

        if (verLista1) {
            StringBuilder mostrar = new StringBuilder();
            for (Socio s : socios) {
                mostrar.append(s.toString()).append("\n");
            }
            JOptionPane.showInternalMessageDialog(null, "LOS SOCIOS DE GYM NOVA SON: \n" + mostrar);
        }
    }

    /**
     * THIS METHOD ALLOWS TO SEARCH FOR A MEMBER
     */
    public Socio buscarSocios() {
        visualizarListaSocios();
        int idSocioIngresado = -1;
        while (idSocioIngresado < 0) {
            try {
                String inputClase = JOptionPane.showInputDialog("Digite el ID del socio que desea inscribir: ");
                if (inputClase == null) {
                    return null; // User cancelled
                }
                idSocioIngresado = Integer.parseInt(inputClase);
                if (idSocioIngresado < 0) {
                    JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
            }
        }
        Socio socioEncontrado = null;
        for (int i = 0; i < socios.length; i++) {
            Socio s = socios[i];
            if (s != null && s.getIdSocio() == idSocioIngresado && s.isMembresiaSocio() == true) {
                socioEncontrado = s;
                break;
            }
        }
        if (socioEncontrado == null) {
            JOptionPane.showMessageDialog(null, "Socio no encontrado o su membresia esta vencida");
        }
        return socioEncontrado;
    }

    public Socio buscarSocioPorId(int idSocio) {
        for (Socio s : socios) {
            if (s != null && s.getIdSocio() == idSocio) {
                return s;
            }
        }
        return null;
    }

    /// METODOS DE OBJETO ACTIVIDAD
    
    /**
     * THIS METHOD ALLOWS TO DIVIDE THE CLASES IN MORNING CLASES AND NIGHT CLASES 
     */
    public void dividirClases() {
        totalDeActividadesDia = 0;
        totalDeActividadesNoche = 0;

        for (int i = 0; i < actividadesDia.length; i++) {
            actividadesDia[i] = null;
        }
        for (int i = 0; i < actividadesNoche.length; i++) {
            actividadesNoche[i] = null;
        }

        for (int i = 0; i < totalDeActividades; i++) {
            Actividad a = actividades[i];
            if (a != null) {
                if (a.getMomento().equalsIgnoreCase("Dia")) {
                    actividadesDia[totalDeActividadesDia] = a;
                    totalDeActividadesDia++;
                } else if (a.getMomento().equalsIgnoreCase("Noche")) {
                    actividadesNoche[totalDeActividadesNoche] = a;
                    totalDeActividadesNoche++;
                }
            }
        }
    }

    /**
     * THIS METHOD ALLOWS TO SHOW THE AVAILABLE CLASES
     */
    public void mostrarclases() {
        JOptionPane.showInternalMessageDialog(null, "LAS ACTIVIDADES SON: \n" + verListaClasesGUI());

        StringBuilder dia = new StringBuilder();
        for (int i = 0; i < totalDeActividadesDia; i++) {
            Actividad a = actividadesDia[i];
            if (a != null) {
                dia.append(a.toString()).append("\n");
            }
        }
        JOptionPane.showInternalMessageDialog(null, "Las clases de dia son: \n" + (dia.length() > 0 ? dia.toString() : "No hay clases de día."));

        StringBuilder noche = new StringBuilder();
        for (int i = 0; i < totalDeActividadesNoche; i++) {
            Actividad a = actividadesNoche[i];
            if (a != null) {
                noche.append(a.toString()).append("\n");
            }
        }
        JOptionPane.showInternalMessageDialog(null, "Las clases de noche son: \n" + (noche.length() > 0 ? noche.toString() : "No hay clases de noche."));
    }

    /**
     * THIS METHOD ALLOWS TO EDIT PREXISTING CLASES
     */
    public boolean editarClase(int idClase, String nuevoNombre, int nuevaCapacidad) {
        for (int i = 0; i < totalDeActividades; i++) {
            Actividad a = actividades[i];
            if (a != null && a.getNumeroUnico() == idClase) {
                if (nuevoNombre != null && !nuevoNombre.isEmpty()) {
                    a.setNombreActividad(nuevoNombre);
                }
                if (nuevaCapacidad != -1) {
                    if (nuevaCapacidad < a.getCantidadActual() || nuevaCapacidad < 5) {
                        JOptionPane.showMessageDialog(null, "Error: la nueva capacidad no puede ser menor a la cantidad actual de inscritos o menor a 5.");
                        return false;
                    }
                    a.setCapacidadActividad(nuevaCapacidad);
                }
                dividirClases(); // Update day/night classes after editing
                return true;
            }
        }
        return false;
    }

    public void editarClases() {
        JOptionPane.showInternalMessageDialog(null, "BIENVENIDO A LA EDICION DE CLASES");
        verListaClases();

        boolean editarOtraClase = true;
        while (editarOtraClase) {
            int claseId = -1;
            while (claseId < 0) {
                try {
                    String inputClase = JOptionPane.showInputDialog("Digite el numero de la clase a editar: ");
                    if (inputClase == null) {
                        return; // User cancelled
                    }
                    claseId = Integer.parseInt(inputClase);
                    if (claseId < 0) {
                        JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
                }
            }

            Actividad actividadAEditar = null;
            for (int i = 0; i < totalDeActividades; i++) {
                if (actividades[i] != null && actividades[i].getNumeroUnico() == claseId) {
                    actividadAEditar = actividades[i];
                    break;
                }
            }

            if (actividadAEditar == null) {
                JOptionPane.showInternalMessageDialog(null, "El numero de clase no existe");
            } else {
                boolean editarDatos2 = true;
                while (editarDatos2) {
                    int option2 = Integer.parseInt(JOptionPane.showInputDialog("¿Que Deseas Editar?\n"
                            + "1. Nombre de la actividad\n"
                            + "2. Horario de la actividad\n"
                            + "3. Capacidad Maxima \n"
                            + "4. Cantidad de inscritos  \n"
                            + "5. Salir"));
                    switch (option2) {
                        case 1:
                            String nombre;
                            boolean correcto = false;
                            do {
                                nombre = JOptionPane.showInputDialog("Digite el nombre de la actividad");
                                if (nombre != null && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                                    correcto = true;
                                } else {
                                    JOptionPane.showInternalMessageDialog(null, "Digite unicamente letras por favor");
                                }
                            } while (!correcto);
                            actividadAEditar.setNombreActividad(nombre);
                            break;
                        case 2:
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                            while (true) {
                                try {
                                    String input = JOptionPane.showInputDialog("Digite el Horario de la clase en formato militar HH:mm");
                                    if (input == null) break; // User cancelled
                                    LocalTime horario = LocalTime.parse(input, formatter);
                                    actividadAEditar.setHorario(horario);
                                    if (horario.isBefore(LocalTime.of(17, 59))) {
                                        actividadAEditar.setMomento("Dia");
                                    } else {
                                        actividadAEditar.setMomento("Noche");
                                    }
                                    break;
                                } catch (DateTimeParseException e) {
                                    JOptionPane.showMessageDialog(null, "El formato de la fecha ingresada no es el correcto, se necesita ej 14:30");
                                }
                            }
                            break;
                        case 3:
                            int inputCapacidadActividad = -1;
                            try {
                                inputCapacidadActividad = Integer.parseInt(JOptionPane.showInputDialog("Digite la capacidad maxima de personas que se pueden inscribir SOLO SE PERMITEN NUMEROS:"));
                                if (inputCapacidadActividad < actividadAEditar.getCantidadActual() || inputCapacidadActividad < 0 || inputCapacidadActividad < 5) {
                                    JOptionPane.showMessageDialog(null, "Error: ya hay más personas inscritas que esa capacidad. O el valor no puede ser negativo. O menor a 5");
                                } else {
                                    actividadAEditar.setCapacidadActividad(inputCapacidadActividad);
                                }
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número.");
                            }
                            break;
                        case 4:
                            int inputCantidadActual = -1;
                            while (inputCantidadActual < 0 || inputCantidadActual > actividadAEditar.getCapacidadActividad()) {
                                try {
                                    String input = JOptionPane.showInputDialog("Digite la cantidad correcta de personas inscritas ");
                                    if (input == null) break; // User cancelled
                                    inputCantidadActual = Integer.parseInt(input);
                                    if (inputCantidadActual < 0 || inputCantidadActual > actividadAEditar.getCapacidadActividad()) {
                                        JOptionPane.showInternalMessageDialog(null, "El numero de inscritos no puede ser negativo o mayor a la capacidad de la clase");
                                    } else {
                                        actividadAEditar.setCantidadActual(inputCantidadActual);
                                    }
                                } catch (NumberFormatException e) {
                                    JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
                                }
                            }
                            break;
                        case 5:
                            editarDatos2 = false;
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "La opcion no es valida");
                            break;
                    }
                    if (editarDatos2) {
                        int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea cambiar algo mas de la MISMA clase?");
                        editarDatos2 = (respuesta == JOptionPane.YES_OPTION);
                    }
                }
            }
            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea cambiar otra clase?");
            editarOtraClase = (respuesta == JOptionPane.YES_OPTION);
        }
        dividirClases(); // Update day/night classes after all edits
        int opcion2 = JOptionPane.showConfirmDialog(null, "¿Desea ver la lista actualizada?");
        if (opcion2 == JOptionPane.YES_OPTION) {
            JOptionPane.showInternalMessageDialog(null, "LAS ACTIVIDADES SON: \n" + verListaClasesGUI());
        }
    }

    /**
     * THIS METHOD ALLOWS TO CREATE NEW CLASES
     */
    public boolean crearClase(String nombre, int capacidad, int hora, int minuto) {
        if (totalDeActividades >= actividades.length) {
            JOptionPane.showMessageDialog(null, "No se pueden crear más clases, el límite ha sido alcanzado.");
            return false;
        }

        if (nombre == null || !nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(null, "Nombre de actividad inválido.");
            return false;
        }
        if (capacidad < 5) {
            JOptionPane.showMessageDialog(null, "La capacidad mínima es de 5 personas.");
            return false;
        }
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59) {
            JOptionPane.showMessageDialog(null, "Horario inválido.");
            return false;
        }

        LocalTime horario = LocalTime.of(hora, minuto);
        String momento = (horario.isBefore(LocalTime.of(17, 59))) ? "Dia" : "Noche";
        Random rand = new Random();
        int numeroUnico = rand.nextInt(401) + 100; // de 100 a 500

        Actividad actividad = new Actividad(nombre, momento, horario, numeroUnico, capacidad, 0);
        actividades[totalDeActividades] = actividad;
        totalDeActividades++;
        dividirClases();
        return true;
    }

    public void crearClases() {
        JOptionPane.showInternalMessageDialog(null, "BIENVENIDO AL SISTEMA DE CREACION DE CLASES GRUPALES");

        String nombre;
        boolean correcto = false;
        do {
            nombre = JOptionPane.showInputDialog("Digite el nombre de la actividad");
            if (nombre == null) return; // User cancelled
            if (nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                correcto = true;
            } else {
                JOptionPane.showInternalMessageDialog(null, "Digite unicamente letras por favor");
            }
        } while (!correcto);

        LocalTime horario = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        while (horario == null) {
            try {
                String input = JOptionPane.showInputDialog("Digite el Horario de la clase en formato militar HH:mm");
                if (input == null) return; // User cancelled
                horario = LocalTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(null, "El formato de la fecha ingresada no es el correcto, se necesita ej 14:30");
            }
        }
        String momento = (horario.isBefore(LocalTime.of(17, 59))) ? "Dia" : "Noche";

        int inputCapacidadActividad = -1;
        while (inputCapacidadActividad < 5) {
            try {
                String inputCan = JOptionPane.showInputDialog("Digite la capacidad de la clase *MINIMO 5 PERSONAS*: ");
                if (inputCan == null) return; // User cancelled
                inputCapacidadActividad = Integer.parseInt(inputCan);
                if (inputCapacidadActividad < 5) {
                    JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo. O es menor que el minimo de 5");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
            }
        }

        int inputActual = 0; // Start with 0 actual members when creating a new class
        Random rand = new Random();
        int numeroUnico = rand.nextInt(401) + 100; // de 100 a 500

        Actividad actividad = new Actividad(nombre, momento, horario, numeroUnico, inputCapacidadActividad, inputActual);
        actividades[totalDeActividades] = actividad;
        totalDeActividades++;
        dividirClases();
        JOptionPane.showMessageDialog(null, "Clase creada correctamente.");
    }

    /**
     * This method allows the receptionist to delete a class
     */
    public boolean eliminarClase(int idClase) {
        for (int i = 0; i < totalDeActividades; i++) {
            if (actividades[i] != null && actividades[i].getNumeroUnico() == idClase) {
                for (int j = i; j < totalDeActividades - 1; j++) {
                    actividades[j] = actividades[j + 1];
                }
                actividades[totalDeActividades - 1] = null;
                totalDeActividades--;
                dividirClases();
                return true;
            }
        }
        return false;
    }

    public void eliminarClase() {
        JOptionPane.showInternalMessageDialog(null, "BIENVENIDO AL ESPACIO PARA ELIMINAR UNA CLASE");
        verListaClases();

        boolean eliminarOtraClase = true;
        while (eliminarOtraClase) {
            int claseId = -1;
            while (claseId < 0) {
                try {
                    String inputClase = JOptionPane.showInputDialog("Digite el numero de la clase a eliminar: ");
                    if (inputClase == null) {
                        return; // User cancelled
                    }
                    claseId = Integer.parseInt(inputClase);
                    if (claseId < 0) {
                        JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
                }
            }

            if (eliminarClase(claseId)) {
                JOptionPane.showMessageDialog(null, "Clase eliminada con exito");
            } else {
                JOptionPane.showInternalMessageDialog(null, "El numero de clase no existe");
            }

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea eliminar otra clase?");
            eliminarOtraClase = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    /**
     * THIS METHOD ALLOWS THE RECEPCIONIST TO REGISTER A MEMBER TO ANY CLASS
     */
    public String registrarSocioEnClase(int idSocio, int idClase) {
        Socio socioEncontrado = buscarSocioPorId(idSocio);
        if (socioEncontrado == null || !socioEncontrado.isMembresiaSocio()) {
            return "Socio no encontrado o su membresia esta vencida.";
        }

        Actividad actividadEncontrada = null;
        for (int i = 0; i < totalDeActividades; i++) {
            if (actividades[i] != null && actividades[i].getNumeroUnico() == idClase) {
                actividadEncontrada = actividades[i];
                break;
            }
        }

        if (actividadEncontrada == null) {
            return "Clase no encontrada.";
        }

        if (actividadEncontrada.getCantidadActual() >= actividadEncontrada.getCapacidadActividad()) {
            return "La clase ya esta llena.";
        }

        // Check if socio is already registered
        for (int i = 0; i < actividadEncontrada.getCantidadSocios(); i++) {
            if (actividadEncontrada.getSocios()[i] != null && actividadEncontrada.getSocios()[i].getIdSocio() == idSocio) {
                return "El socio ya está inscrito en esta clase.";
            }
        }

        actividadEncontrada.setCantidadActual(actividadEncontrada.getCantidadActual() + 1);
        Socio[] sociosInscritos = actividadEncontrada.getSocios();
        sociosInscritos[actividadEncontrada.getCantidadSocios()] = socioEncontrado;
        actividadEncontrada.setCantidadSocios(actividadEncontrada.getCantidadSocios() + 1);

        int cuposDisponibles = actividadEncontrada.getCapacidadActividad() - actividadEncontrada.getCantidadActual();
        return "EL SOCIO FUE REGISTRADO CON EXITO\n"
                + "Cantidad de cupos disponibles de la clase: " + cuposDisponibles;
    }

    public void registrarSocioClase() {
        JOptionPane.showMessageDialog(null, "BIENVENIDO AL REGISTRO DE SOCIOS A CLASES");
        boolean registrarOtroSocio = true;
        while (registrarOtroSocio) {
            Socio socioEncontrado = buscarSocios();
            if (socioEncontrado == null) {
                registrarOtroSocio = false; // User cancelled or socio not found
                continue;
            }

            verListaClases();
            int claseId = -1;
            while (claseId < 0) {
                try {
                    String inputClase = JOptionPane.showInputDialog("Digite el numero de la clase a la que va a inscribir al socio: ");
                    if (inputClase == null) {
                        registrarOtroSocio = false; // User cancelled
                        break;
                    }
                    claseId = Integer.parseInt(inputClase);
                    if (claseId < 0) {
                        JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
                }
            }
            if (claseId < 0) continue; // If user cancelled input

            String resultado = registrarSocioEnClase(socioEncontrado.getIdSocio(), claseId);
            JOptionPane.showMessageDialog(null, resultado);

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea registrar a otro Socio?");
            registrarOtroSocio = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    /**
     * This method allows to show which members are subscribe to which class
     */
    public String verInscritosEnTodasLasClases() {
        StringBuilder allInscritos = new StringBuilder("Inscritos en todas las clases:\n\n");
        if (totalDeActividades == 0) {
            return "No hay clases registradas.";
        }

        for (int i = 0; i < totalDeActividades; i++) {
            Actividad a = actividades[i];
            if (a != null) {
                allInscritos.append("--- Clase: ").append(a.getNombreActividad()).append(" (ID: ").append(a.getNumeroUnico()).append(") ---\n");
                allInscritos.append("Capacidad: ").append(a.getCapacidadActividad()).append(", Actual: ").append(a.getCantidadActual()).append("\n");
                if (a.getCantidadSocios() > 0) {
                    for (int j = 0; j < a.getCantidadSocios(); j++) {
                        Socio s = a.getSocios()[j];
                        if (s != null) {
                            allInscritos.append("  - ").append(s.getNombreSocio()).append(" (ID: ").append(s.getIdSocio()).append(")\n");
                        }
                    }
                } else {
                    allInscritos.append("  No hay socios inscritos en esta clase.\n");
                }
                allInscritos.append("\n");
            }
        }
        return allInscritos.toString();
    }

    public void verRegistradosEnClase() {
        boolean verRegistros = true;
        while (verRegistros) {
            verListaClases();
            int claseId = -1;
            while (claseId < 0) {
                try {
                    String inputClase = JOptionPane.showInputDialog("Digite el numero de la clase para ver los inscritos");
                    if (inputClase == null) {
                        return; // User cancelled
                    }
                    claseId = Integer.parseInt(inputClase);
                    if (claseId < 0) {
                        JOptionPane.showInternalMessageDialog(null, "El numero de la clase no puede ser negativo");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showInternalMessageDialog(null, "El numero debe ser entero ");
                }
            }

            Actividad actividadEncontrada = null;
            for (int i = 0; i < totalDeActividades; i++) {
                if (actividades[i] != null && actividades[i].getNumeroUnico() == claseId) {
                    actividadEncontrada = actividades[i];
                    break;
                }
            }

            if (actividadEncontrada == null) {
                JOptionPane.showInternalMessageDialog(null, "El numero de clase no existe");
            } else {
                StringBuilder mostrar = new StringBuilder();
                mostrar.append("LOS SOCIOS REGISTRADOS EN LA CLASE: ").append(actividadEncontrada.getNombreActividad()).append("\n");
                mostrar.append("Cantidad de cupos disponibles: ").append(actividadEncontrada.getCapacidadActividad() - actividadEncontrada.getCantidadActual()).append("\n\n");

                if (actividadEncontrada.getCantidadSocios() > 0) {
                    for (int i = 0; i < actividadEncontrada.getCantidadSocios(); i++) {
                        Socio s = actividadEncontrada.getSocios()[i];
                        if (s != null) {
                            mostrar.append(s.toString()).append("\n");
                        }
                    }
                } else {
                    mostrar.append("No hay inscritos en esta clase.");
                }
                JOptionPane.showMessageDialog(null, mostrar.toString());
            }

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea ver los inscritos de otra clase?");
            verRegistros = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    /**
     * This method is to delete a SOCIO from a class
     */
    public String eliminarSocioDeClase(int idSocio, int idClase) {
        Actividad actividadEncontrada = null;
        for (int i = 0; i < totalDeActividades; i++) {
            if (actividades[i] != null && actividades[i].getNumeroUnico() == idClase) {
                actividadEncontrada = actividades[i];
                break;
            }
        }

        if (actividadEncontrada == null) {
            return "Clase no encontrada.";
        }

        Socio[] sociosInscritos = actividadEncontrada.getSocios();
        int socioIndex = -1;
        for (int i = 0; i < actividadEncontrada.getCantidadSocios(); i++) {
            if (sociosInscritos[i] != null && sociosInscritos[i].getIdSocio() == idSocio) {
                socioIndex = i;
                break;
            }
        }

        if (socioIndex == -1) {
            return "Socio no encontrado en esta clase.";
        }

        // Shift elements to the left to fill the gap
        for (int i = socioIndex; i < actividadEncontrada.getCantidadSocios() - 1; i++) {
            sociosInscritos[i] = sociosInscritos[i + 1];
        }
        sociosInscritos[actividadEncontrada.getCantidadSocios() - 1] = null; // Clear the last element
        actividadEncontrada.setCantidadSocios(actividadEncontrada.getCantidadSocios() - 1);
        actividadEncontrada.setCantidadActual(actividadEncontrada.getCantidadActual() - 1);

        return "Socio eliminado de la clase correctamente.";
    }

    public void eliminarSocioDeClase() {
        JOptionPane.showMessageDialog(null, "BIENVENIDO AL ESPACIO PARA ELIMINAR UN SOCIO DE UNA CLASE");
        boolean eliminarOtroSocio = true;
        while (eliminarOtroSocio) {
            visualizarListaSocios();
            String inputSocioId = JOptionPane.showInputDialog("Digite el ID del socio que desea eliminar: ");
            if (inputSocioId == null) {
                eliminarOtroSocio = false;
                continue;
            }
            int idSocio;
            try {
                idSocio = Integer.parseInt(inputSocioId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de socio inválido.");
                continue;
            }

            verListaClases();
            String inputClaseId = JOptionPane.showInputDialog("Digite el ID de la clase de la que desea eliminar al socio: ");
            if (inputClaseId == null) {
                eliminarOtroSocio = false;
                continue;
            }
            int idClase;
            try {
                idClase = Integer.parseInt(inputClaseId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de clase inválido.");
                continue;
            }

            String resultado = eliminarSocioDeClase(idSocio, idClase);
            JOptionPane.showMessageDialog(null, resultado);

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea eliminar a otro socio de una clase?");
            eliminarOtroSocio = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    // FIN METODOS CLASE ACTIVIDAD
    // METODOS SALA DE PESAS
    /**
     * This method allows to register any member on the available gym spaces
     */
    public String ingresarSalaPesas(int idSocio) {
        Socio socio = buscarSocioPorId(idSocio);
        if (socio == null || !socio.isMembresiaSocio()) {
            return "Socio no encontrado o su membresía no está activa.";
        }
        if (salaDePesas.getCapcacidadActual() < salaDePesas.getCapacidadMaxima()) {
            salaDePesas.setCapcacidadActual(salaDePesas.getCapcacidadActual() + 1);
            return "Socio registrado con éxito en la sala de pesas.";
        } else {
            return "La sala de pesas ya está llena.";
        }
    }

    /**
     * THIS METHOD ALLOWS TO REGISTER WHEN A MEMBER LEAVES A SPACE
     */
    public String salirSalaPesas(int idSocio) {
        Socio socio = buscarSocioPorId(idSocio);
        if (socio == null) {
            return "Socio no encontrado.";
        }
        if (salaDePesas.getCapcacidadActual() > 0) {
            salaDePesas.setCapcacidadActual(salaDePesas.getCapcacidadActual() - 1);
            return "Salida del socio registrada con éxito de la sala de pesas.";
        } else {
            return "La sala de pesas ya está vacía.";
        }
    }

    public String obtenerEstadoSalaPesas() {
        return "Personas en sala de pesas: " + salaDePesas.getCapcacidadActual() + " / " + salaDePesas.getCapacidadMaxima();
    }

    /**
     * THIS METHOD MANAGES ALL THE ACTIVITY ON THE WEIGHTS ROOM
     */
    public void salaPesas() {
        boolean seguir = true;
        while (seguir) {
            int option4 = Integer.parseInt(JOptionPane.showInputDialog(" BIENVENIDO A LA SALA DE PESAS \n"
                    + "1. Registrar Entrada \n"
                    + "2. Registrar Salida \n"
                    + "3. Ver Cantidad de personas dentro \n"
                    + "4. Salir"));
            switch (option4) {
                case 1:
                    Socio socioEncontrado = buscarSocios();
                    if (socioEncontrado != null) {
                        JOptionPane.showMessageDialog(null, ingresarSalaPesas(socioEncontrado.getIdSocio()));
                    }
                    break;
                case 2:
                    Socio socioSalir = buscarSocios();
                    if (socioSalir != null) {
                        JOptionPane.showMessageDialog(null, salirSalaPesas(socioSalir.getIdSocio()));
                    }
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, obtenerEstadoSalaPesas());
                    break;
                case 4:
                    seguir = false;
                    break;
                default:
                    JOptionPane.showInternalMessageDialog(null, "La opcion no es valida");
            }
        }
    }

    // METODOS DE CABINAS 
    /**
     * THIS METHOD IS TO FILL OUT THE 3 PREXISTING CABINS FOR SOCIOS
     */
    public void llenarCabinas() {
        cabinas[0] = new cabinasInsonorizadas(1, "Concentracion");
        cabinas[1] = new cabinasInsonorizadas(2, "Meditacion");
        cabinas[2] = new cabinasInsonorizadas(3, "Ejercicios personalizados");
    }

    /**
     * This method is to convert the hour reserved to the index of how many
     * reservations can be made
     *
     * @param hora
     * @return
     */
    public int horaIndice(LocalTime hora) {
        LocalTime apertura = LocalTime.of(9, 0);
        int minutosDiferencia = (hora.getHour() - apertura.getHour()) * 60 + hora.getMinute();
        int indice = minutosDiferencia / duracionMaxima;
        return indice;
    }

    /**
     * This method allows to make reservations on cabins
     */
    public String reservarCabina(int idSocio, int cabinaId) {
        Socio socio = buscarSocioPorId(idSocio);
        if (socio == null || !socio.isMembresiaSocio()) {
            return "Socio no encontrado o su membresía no está activa.";
        }

        int eleccion = cabinaId - 1;
        if (eleccion < 0 || eleccion >= cabinas.length) {
            return "ID de cabina no válida (1-3).";
        }

        String horaInput = JOptionPane.showInputDialog("Digite la hora de inicio (HH:mm): ");
        if (horaInput == null) {
            return "Reserva cancelada.";
        }
        if (horaInput.length() == 4) {
            horaInput = "0" + horaInput;
        }
        LocalTime horarioSolicitado;
        try {
            horarioSolicitado = LocalTime.parse(horaInput);
        } catch (DateTimeParseException e) {
            return "Formato de hora inválido. Use HH:mm.";
        }

        LocalTime apertura = LocalTime.of(9, 0);
        LocalTime cierre = LocalTime.of(18, 0);
        if (horarioSolicitado.isBefore(apertura) || horarioSolicitado.isAfter(cierre)) {
            return "Hora solicitada fuera del horario de servicio (09:00 - 18:00).";
        }

        int indice = horaIndice(horarioSolicitado);
        if (indice < 0 || indice >= cabinasInsonorizadas.maxReservas) {
            return "Hora de reserva fuera de los bloques disponibles.";
        }

        Reserva[] reservas = cabinas[eleccion].getReservas();
        if (reservas[indice] != null) {
            return "Ya hay una reserva en ese horario en la cabina " + cabinas[eleccion].getNombreCabina() + ".";
        } else {
            reservas[indice] = new Reserva(horarioSolicitado, socio.getIdSocio(), socio.getNombreSocio());
            return "Reserva confirmada en la cabina " + cabinas[eleccion].getNombreCabina() + " para " + socio.getNombreSocio() + " a las " + horarioSolicitado + ".";
        }
    }

    public void reservarCabina() {
        JOptionPane.showMessageDialog(null, "Bienvenido a la reserva de cabinas, primero debe buscar al socio");
        boolean continuar = true;
        while (continuar) {
            Socio socio = buscarSocios();
            if (socio == null) {
                return;
            }

            String mensaje = "Seleccione la cabina: \n"
                    + "1. Concentracion \n"
                    + "2. Meditacion \n"
                    + "3. Ejercicios Personalizado";
            String opcion = JOptionPane.showInputDialog(null, mensaje);
            if (opcion == null) {
                return;
            }
            int cabinaId;
            try {
                cabinaId = Integer.parseInt(opcion);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opción no válida.");
                continue;
            }

            String resultado = reservarCabina(socio.getIdSocio(), cabinaId);
            JOptionPane.showMessageDialog(null, resultado);

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea hacer otra reserva?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (respuesta != JOptionPane.YES_OPTION) {
                continuar = false;
            }
        }
    }

    /**
     * this method shows the reserved times
     */
    public String mostrarReservarCabinas() {
        StringBuilder allCabinasReservas = new StringBuilder("Estado de las Cabinas Insonorizadas:\n\n");
        for (int k = 0; k < cabinas.length; k++) {
            cabinasInsonorizadas cabina = cabinas[k];
            allCabinasReservas.append("--- Cabina: ").append(cabina.getNombreCabina()).append(" (ID: ").append(cabina.getIdCabina()).append(") ---\n");
            Reserva[] reservas = cabina.getReservas();
            boolean tieneReservas = false;
            for (int i = 0; i < reservas.length; i++) {
                if (reservas[i] != null) {
                    tieneReservas = true;
                    allCabinasReservas.append("- ").append(reservas[i].getHora())
                            .append(" - ").append(reservas[i].getNombreSocio())
                            .append("\n");
                }
            }
            if (!tieneReservas) {
                allCabinasReservas.append("  No hay reservas.\n");
            }
            allCabinasReservas.append("\n");
        }
        return allCabinasReservas.toString();
    }

    public void mostrarReservarCabinasMenu() {
        String mensaje = "Seleccione la cabina de la cual desea ver los horarios ocupados: \n"
                + "1. Concentracion \n"
                + "2. Meditacion \n"
                + "3. Ejercicios Personalizado";
        String opcion = JOptionPane.showInputDialog(mensaje);
        if (opcion == null) return; // User cancelled
        int eleccion;
        try {
            eleccion = Integer.parseInt(opcion) - 1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Opción no válida.");
            return;
        }

        if (eleccion < 0 || eleccion >= cabinas.length) {
            JOptionPane.showMessageDialog(null, "Opción no válida.");
            return;
        }

        cabinasInsonorizadas cabinaSeleccionada = cabinas[eleccion];
        Reserva[] reservas = cabinaSeleccionada.getReservas();
        StringBuilder mostrar = new StringBuilder();
        mostrar.append("Reservas en Cabina ").append(cabinaSeleccionada.getNombreCabina()).append(":\n");

        boolean tieneReservas = false;
        for (int i = 0; i < reservas.length; i++) {
            if (reservas[i] != null) {
                tieneReservas = true;
                mostrar.append("- ").append(reservas[i].getHora())
                        .append(" - ").append(reservas[i].getNombreSocio())
                        .append("\n");
            }
        }

        if (!tieneReservas) {
            mostrar.append("No hay reservas.");
        }
        JOptionPane.showMessageDialog(null, mostrar.toString());
    }

    /**
     * This method allows to delete a reservation from a cabin
     */
    public String eliminarReservaDecabina(int idSocio, int cabinaId) {
        int eleccion = cabinaId - 1;
        if (eleccion < 0 || eleccion >= cabinas.length) {
            return "ID de cabina no válida (1-3).";
        }

        String horaInput = JOptionPane.showInputDialog("Digite la hora de la reserva a eliminar (HH:mm): ");
        if (horaInput == null) {
            return "Eliminación de reserva cancelada.";
        }
        if (horaInput.length() == 4) {
            horaInput = "0" + horaInput;
        }
        LocalTime horarioSolicitado;
        try {
            horarioSolicitado = LocalTime.parse(horaInput);
        } catch (DateTimeParseException e) {
            return "Formato de hora inválido. Use HH:mm.";
        }

        int indice = horaIndice(horarioSolicitado);
        if (indice < 0 || indice >= cabinasInsonorizadas.maxReservas) {
            return "Hora de reserva fuera de los bloques disponibles.";
        }

        Reserva[] reservas = cabinas[eleccion].getReservas();
        if (reservas[indice] == null) {
            return "No hay reserva en ese horario en la cabina " + cabinas[eleccion].getNombreCabina() + ".";
        } else if (reservas[indice].getIdSocio() != idSocio) {
            return "El socio no tiene una reserva en este horario.";
        } else {
            reservas[indice] = null;
            return "Reserva eliminada correctamente de la cabina " + cabinas[eleccion].getNombreCabina() + ".";
        }
    }

    public void eliminarReservaDecabina() {
        String mensaje = "Seleccione la cabina de la cual Eliminar una reserva: \n"
                + "1. Concentracion \n"
                + "2. Meditacion \n"
                + "3. Ejercicios Personalizado";
        String opcion = JOptionPane.showInputDialog(mensaje);
        if (opcion == null) return; // User cancelled
        int cabinaId;
        try {
            cabinaId = Integer.parseInt(opcion);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Opción no válida.");
            return;
        }

        String inputSocioId = JOptionPane.showInputDialog("Digite el ID del socio que hizo la reserva: ");
        if (inputSocioId == null) return; // User cancelled
        int idSocio;
        try {
            idSocio = Integer.parseInt(inputSocioId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID de socio inválido.");
            return;
        }

        String resultado = eliminarReservaDecabina(idSocio, cabinaId);
        JOptionPane.showMessageDialog(null, resultado);
    }

    //FIN METODOS CABINA
    // METODOS AUDITORIO FITNESS
    /**
     * This method shows the available talks on the auditorium
     */
    public String mostrarHorarioAuditorio() {
        StringBuilder mostrar = new StringBuilder("Programacion semanal del Auditorio: \n\n");
        for (int i = 0; i < eventosAuditorio.length; i++) {
            auditorioFitness a = eventosAuditorio[i];
            mostrar.append(i + 1).append(". ")
                    .append(a.getDia())
                    .append(" - ")
                    .append(a.getNombre())
                    .append(" a las ")
                    .append(a.getHora())
                    .append(" (Inscritos: ").append(a.getContadorInscritos()).append("/30)\n");
        }
        return mostrar.toString();
    }

    /**
     * This method allows to subscribe a SOCIO to an auditorium event
     */
    public String inscribirSocioAuditorio(int idSocio, int idEvento) {
        Socio socio = buscarSocioPorId(idSocio);
        if (socio == null || !socio.isMembresiaSocio()) {
            return "Socio no encontrado o su membresía no está activa.";
        }

        if (idEvento < 1 || idEvento > eventosAuditorio.length) {
            return "ID de evento no válido.";
        }
        auditorioFitness eventoSeleccionado = eventosAuditorio[idEvento - 1];

        if (eventoSeleccionado.getContadorInscritos() >= eventoSeleccionado.getInscritos().length) {
            return "El evento ya está en la capacidad máxima de 30 personas.";
        }

        // Check if socio is already registered
        for (int i = 0; i < eventoSeleccionado.getContadorInscritos(); i++) {
            if (eventoSeleccionado.getInscritos()[i] != null && eventoSeleccionado.getInscritos()[i].getIdSocio() == idSocio) {
                return "El socio ya está inscrito en este evento.";
            }
        }

        boolean agregado = eventoSeleccionado.agregarSocio(socio);
        if (agregado) {
            return "El socio se inscribió al evento con éxito.";
        } else {
            return "No se pudo inscribir al socio al evento.";
        }
    }

    public void inscribirSocioAuditorio() {
        JOptionPane.showMessageDialog(null, mostrarHorarioAuditorio());
        String inputEventoId = JOptionPane.showInputDialog("Digite el ID del Evento en el que desea inscribir al Socio: ");
        if (inputEventoId == null) return; // User cancelled
        int idEvento;
        try {
            idEvento = Integer.parseInt(inputEventoId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID de evento inválido.");
            return;
        }

        Socio socio = buscarSocios();
        if (socio == null) return; // User cancelled or socio not found

        String resultado = inscribirSocioAuditorio(socio.getIdSocio(), idEvento);
        JOptionPane.showMessageDialog(null, resultado);
    }

    /**
     * this method is to show the people in an event
     */
    public String mostrarInscritosAuditorio(int idEvento) {
        if (idEvento < 1 || idEvento > eventosAuditorio.length) {
            return "ID de evento no válido.";
        }
        auditorioFitness eventoSeleccionado = eventosAuditorio[idEvento - 1];

        StringBuilder mostrar = new StringBuilder("Inscritos para " + eventoSeleccionado.getNombre() + " (ID: " + idEvento + "):\n");
        Socio[] inscritos = eventoSeleccionado.getInscritos();
        boolean haySocios = false;
        for (int i = 0; i < eventoSeleccionado.getContadorInscritos(); i++) {
            Socio s = inscritos[i];
            if (s != null) {
                mostrar.append("  - ID: ").append(s.getIdSocio()).append(" - ").append(s.getNombreSocio()).append("\n");
                haySocios = true;
            }
        }
        if (!haySocios) {
            mostrar.append("No hay socios inscritos.");
        }
        return mostrar.toString();
    }

    public void mostrarInscritosAuditorio() {
        JOptionPane.showMessageDialog(null, mostrarHorarioAuditorio());
        String inputEventoId = JOptionPane.showInputDialog("Digite el ID del Evento para ver los inscritos: ");
        if (inputEventoId == null) return; // User cancelled
        int idEvento;
        try {
            idEvento = Integer.parseInt(inputEventoId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID de evento inválido.");
            return;
        }
        JOptionPane.showMessageDialog(null, mostrarInscritosAuditorio(idEvento));
    }

    /**
     * This method allows to delete a seat on an event
     */
    public String eliminarSocioInscripcion(int idSocio, int idEvento) {
        if (idEvento < 1 || idEvento > eventosAuditorio.length) {
            return "ID de evento no válido.";
        }
        auditorioFitness eventoSeleccionado = eventosAuditorio[idEvento - 1];

        Socio[] inscritos = eventoSeleccionado.getInscritos();
        int contador = eventoSeleccionado.getContadorInscritos();
        int socioIndex = -1;

        for (int i = 0; i < contador; i++) {
            if (inscritos[i] != null && inscritos[i].getIdSocio() == idSocio) {
                socioIndex = i;
                break;
            }
        }

        if (socioIndex == -1) {
            return "El socio no está inscrito en este evento.";
        }

        // Shift elements to the left to fill the gap
        for (int i = socioIndex; i < contador - 1; i++) {
            inscritos[i] = inscritos[i + 1];
        }
        inscritos[contador - 1] = null; // Clear the last element
        eventoSeleccionado.setContadorInscritos(contador - 1);

        return "Socio eliminado del evento correctamente.";
    }

    public void eliminarSocioInscripcion() {
        JOptionPane.showMessageDialog(null, mostrarHorarioAuditorio());
        String inputEventoId = JOptionPane.showInputDialog("Digite el ID del Evento del que desea eliminar un socio: ");
        if (inputEventoId == null) return; // User cancelled
        int idEvento;
        try {
            idEvento = Integer.parseInt(inputEventoId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID de evento inválido.");
            return;
        }

        String inputSocioId = JOptionPane.showInputDialog("Digite el ID del socio que desea eliminar: ");
        if (inputSocioId == null) return; // User cancelled
        int idSocio;
        try {
            idSocio = Integer.parseInt(inputSocioId);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID de socio inválido.");
            return;
        }

        String resultado = eliminarSocioInscripcion(idSocio, idEvento);
        JOptionPane.showMessageDialog(null, resultado);
    }

    // FIN METODOS AUDITORIO FITNESS
    // Inicio metodos parqueo 
    public void parqueo() {
        int opcion = JOptionPane.showConfirmDialog(null, "¿Desea parquear?");
        boolean parquear = (opcion == JOptionPane.YES_OPTION);

        while (parquear) {
            int parqueo1;
            try {
                parqueo1 = Integer.parseInt(JOptionPane.showInputDialog("Seleccione 1. Menu de Parqueo, 2. Salir"));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opción no válida.");
                continue;
            }

            switch (parqueo1) {
                case 1:
                    JOptionPane.showMessageDialog(null, "ESTE ES EL ESTADO ACTUAL DE LOS PARQUEOS");
                    String nivelInput = JOptionPane.showInputDialog("Seleccione el nivel del parqueo: G1, G2, G3");
                    if (nivelInput == null) break; // User cancelled

                    char[][] nivelSeleccionado;
                    int[][] idsSeleccionado;
                    String nombreNivel;

                    switch (nivelInput.toUpperCase()) {
                        case "G1":
                            nivelSeleccionado = parqueoGymNova.getNivelG1();
                            idsSeleccionado = parqueoGymNova.getIdsG1();
                            nombreNivel = "G1";
                            break;
                        case "G2":
                            nivelSeleccionado = parqueoGymNova.getNivelG2();
                            idsSeleccionado = parqueoGymNova.getIdsG2();
                            nombreNivel = "G2";
                            break;
                        case "G3":
                            nivelSeleccionado = parqueoGymNova.getNivelG3();
                            idsSeleccionado = parqueoGymNova.getIdsG3();
                            nombreNivel = "G3";
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Nivel de parqueo no válido.");
                            continue;
                    }

                    parqueoGymNova.mostrarNivel(nivelSeleccionado, nombreNivel);

                    int accion = JOptionPane.showConfirmDialog(null, "¿Desea asignar un espacio?");
                    if (accion == JOptionPane.YES_OPTION) {
                        Socio socioSelec = buscarSocios();
                        if (socioSelec != null) {
                            if (parqueoGymNova.asignarEspacio(nivelSeleccionado, idsSeleccionado, socioSelec.getIdSocio())) {
                                JOptionPane.showMessageDialog(null, "Espacio asignado correctamente.");
                            } else {
                                JOptionPane.showMessageDialog(null, "No se pudo asignar el espacio.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo parquear el socio.");
                        }
                    } else {
                        accion = JOptionPane.showConfirmDialog(null, "¿Desea liberar un espacio?");
                        if (accion == JOptionPane.YES_OPTION) {
                            Socio socioSelec = buscarSocios();
                            if (socioSelec != null) {
                                if (parqueoGymNova.liberarEspacio(nivelSeleccionado, idsSeleccionado, socioSelec.getIdSocio())) {
                                    JOptionPane.showMessageDialog(null, "Espacio liberado correctamente.");
                                } else {
                                    JOptionPane.showMessageDialog(null, "No se pudo liberar el espacio.");
                                }
                            } else {
                                JOptionPane.showMessageDialog(null, "No se pudo liberar el espacio del socio.");
                            }
                        }
                    }
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el parqueo!!");
                    parquear = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "La opcion seleccionada no es valida");
                    break;
            }
            if (parquear) { // Only ask to continue if not exiting
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea ingresar de nuevo al parqueo?");
                parquear = (respuesta == JOptionPane.YES_OPTION);
            }
        }
    }

    public String getEstadoNivelParqueo(String nivelSeleccionado) {
        char[][] nivel;
        String nombreNivel;
        switch (nivelSeleccionado.toUpperCase()) {
            case "G1":
                nivel = parqueoGymNova.getNivelG1();
                nombreNivel = "G1";
                break;
            case "G2":
                nivel = parqueoGymNova.getNivelG2();
                nombreNivel = "G2";
                break;
            case "G3":
                nivel = parqueoGymNova.getNivelG3();
                nombreNivel = "G3";
                break;
            default:
                return "Nivel de parqueo no válido.";
        }

        StringBuilder resultado = new StringBuilder();
        resultado.append("Nivel ").append(nombreNivel).append(":\n");

        for (int i = 0; i < nivel.length; i++) {
            char filaChar = (char) ('A' + i);
            resultado.append(filaChar).append(" ");
            for (int j = 0; j < nivel[0].length; j++) {
                resultado.append("|").append(nivel[i][j]);
            }
            resultado.append("|\n");
        }
        return resultado.toString();
    }

    public boolean asignarEspacioParqueo(String nivelSeleccionado, int idSocio) {
        char[][] nivel;
        int[][] ids;
        switch (nivelSeleccionado.toUpperCase()) {
            case "G1":
                nivel = parqueoGymNova.getNivelG1();
                ids = parqueoGymNova.getIdsG1();
                break;
            case "G2":
                nivel = parqueoGymNova.getNivelG2();
                ids = parqueoGymNova.getIdsG2();
                break;
            case "G3":
                nivel = parqueoGymNova.getNivelG3();
                ids = parqueoGymNova.getIdsG3();
                break;
            default:
                return false;
        }
        return parqueoGymNova.asignarEspacio(nivel, ids, idSocio);
    }

    public boolean liberarEspacioParqueo(String nivelSeleccionado, int idSocio) {
        char[][] nivel;
        int[][] ids;
        switch (nivelSeleccionado.toUpperCase()) {
            case "G1":
                nivel = parqueoGymNova.getNivelG1();
                ids = parqueoGymNova.getIdsG1();
                break;
            case "G2":
                nivel = parqueoGymNova.getNivelG2();
                ids = parqueoGymNova.getIdsG2();
                break;
            case "G3":
                nivel = parqueoGymNova.getNivelG3();
                ids = parqueoGymNova.getIdsG3();
                break;
            default:
                return false;
        }
        return parqueoGymNova.liberarEspacio(nivel, ids, idSocio);
    }

    // Fin metodos del parqueo 
    // METODOS ESPACIOS RECREATIVOS 
    /**
     * THIS METHOD ALLOWS TO SEE RECREATIVE SPACES
     */
    public String visualizarEspaciosRecreativos() {
        StringBuilder mostrar = new StringBuilder();
        if (espaciosRecreativos.length == 0) {
            return "No hay espacios recreativos disponibles.";
        }
        for (espacioRecreativo e : espaciosRecreativos) {
            if (e != null) {
                mostrar.append(e.toString()).append("\n");
            }
        }
        return mostrar.toString();
    }

    /**
     * This method is to register a member on a space
     */
    public String registrarSocioEnEspacio(int idSocio, int idEspacio) {
        Socio socioEncontrado = buscarSocioPorId(idSocio);
        if (socioEncontrado == null || !socioEncontrado.isMembresiaSocio()) {
            return "Socio no encontrado o su membresía no está activa.";
        }

        espacioRecreativo espacioSelec = null;
        for (espacioRecreativo e : espaciosRecreativos) {
            if (e != null && e.getIdUnicoEspacio() == idEspacio) {
                espacioSelec = e;
                break;
            }
        }

        if (espacioSelec == null) {
            return "Espacio recreativo no encontrado.";
        }

        // Check if socio is already registered
        for (int i = 0; i < espacioSelec.getCantidadSocios(); i++) {
            if (espacioSelec.getSocios()[i] != null && espacioSelec.getSocios()[i].getIdSocio() == idSocio) {
                return "El socio ya está inscrito en este espacio.";
            }
        }

        if (espacioSelec instanceof Pinpong) {
            Pinpong p = (Pinpong) espacioSelec;
            String horaInput = JOptionPane.showInputDialog("Digite la hora de inicio (HH:mm) para la mesa de Pinpong: ");
            if (horaInput == null) {
                return "Reserva de Pinpong cancelada.";
            }
            if (horaInput.length() == 4) {
                horaInput = "0" + horaInput;
            }
            LocalTime horarioSolicitado;
            try {
                horarioSolicitado = LocalTime.parse(horaInput);
            } catch (DateTimeParseException e) {
                return "Formato de hora inválido. Use HH:mm.";
            }

            LocalTime apertura = LocalTime.of(9, 0);
            LocalTime cierre = LocalTime.of(18, 0);
            if (horarioSolicitado.isBefore(apertura) || horarioSolicitado.isAfter(cierre)) {
                return "Hora solicitada fuera del horario de servicio (09:00 - 18:00).";
            }

            int indice = horaIndice(horarioSolicitado);
            if (indice < 0 || indice >= cabinasInsonorizadas.maxReservas) {
                return "Hora de reserva fuera de los bloques disponibles.";
            }

            Reserva[] reservas = p.getReserva();
            if (reservas[indice] != null) {
                return "Ya hay una reserva en ese horario para la mesa de Pinpong.";
            } else {
                reservas[indice] = new Reserva(horarioSolicitado, socioEncontrado.getIdSocio(), socioEncontrado.getNombreSocio());
                p.setCantidadReservas(p.getCantidadReservas() + 1); // Increment the count of reservations for Pinpong
                return "Reserva confirmada en la mesa de Pinpong para " + socioEncontrado.getNombreSocio() + " a las " + horarioSolicitado + ".";
            }
        } else {
            if (espacioSelec.getCapacidadActual() < espacioSelec.getCapacidadMaxima()) {
                espacioSelec.setCapacidadActual(espacioSelec.getCapacidadActual() + 1);
                Socio[] sociosEnEspacio = espacioSelec.getSocios();
                sociosEnEspacio[espacioSelec.getCantidadSocios()] = socioEncontrado;
                espacioSelec.setCantidadSocios(espacioSelec.getCantidadSocios() + 1);
                int cuposDisponibles = espacioSelec.getCapacidadMaxima() - espacioSelec.getCapacidadActual();
                return "EL SOCIO FUE REGISTRADO CON EXITO en " + espacioSelec.getNombreEspacio() + "\n"
                        + "Cantidad de cupos disponibles: " + cuposDisponibles;
            } else {
                return "El espacio " + espacioSelec.getNombreEspacio() + " ya está lleno.";
            }
        }
    }

    public void registrarSocioEnEspacio() {
        JOptionPane.showMessageDialog(null, "BIENVENIDO AL REGISTRO DE SOCIOS A ESPACIO RECREATIVO");
        boolean registrarOtroSocio = true;
        while (registrarOtroSocio) {
            Socio socioEncontrado = buscarSocios();
            if (socioEncontrado == null) {
                registrarOtroSocio = false;
                continue;
            }

            JOptionPane.showMessageDialog(null, visualizarEspaciosRecreativos());
            String inputEspacioId = JOptionPane.showInputDialog("Digite el ID único del espacio: ");
            if (inputEspacioId == null) {
                registrarOtroSocio = false;
                continue;
            }
            int idEspacio;
            try {
                idEspacio = Integer.parseInt(inputEspacioId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de espacio inválido.");
                continue;
            }

            String resultado = registrarSocioEnEspacio(socioEncontrado.getIdSocio(), idEspacio);
            JOptionPane.showMessageDialog(null, resultado);

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea registrar a otro Socio?");
            registrarOtroSocio = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    /**
     * This method allows to see the register users on recreative spaces
     */
    public String verInscritosEspacioRec(int idEspacio) {
        espacioRecreativo espacioSelec = null;
        for (espacioRecreativo e : espaciosRecreativos) {
            if (e != null && e.getIdUnicoEspacio() == idEspacio) {
                espacioSelec = e;
                break;
            }
        }

        if (espacioSelec == null) {
            return "El número del espacio no existe.";
        }

        StringBuilder mostrar = new StringBuilder();
        if (espacioSelec instanceof Pinpong) {
            Pinpong p = (Pinpong) espacioSelec;
            mostrar.append("LOS SOCIOS CON RESERVAS EN EL ESPACIO PINPONG (ID: ").append(idEspacio).append("):\n");
            Reserva[] reservas = p.getReserva();
            boolean hayReservas = false;
            for (int i = 0; i < reservas.length; i++) {
                if (reservas[i] != null) {
                    hayReservas = true;
                    mostrar.append("  - ").append(reservas[i].toString()).append("\n");
                }
            }
            if (!hayReservas) {
                mostrar.append("No hay reservas en este espacio.");
            }
        } else {
            mostrar.append("LOS SOCIOS REGISTRADOS EN EL ESPACIO: ").append(espacioSelec.getNombreEspacio()).append(" (ID: ").append(idEspacio).append(")\n");
            mostrar.append("Cantidad de cupos disponibles: ").append(espacioSelec.getCapacidadMaxima() - espacioSelec.getCapacidadActual()).append("\n\n");
            if (espacioSelec.getCantidadSocios() > 0) {
                for (int i = 0; i < espacioSelec.getCantidadSocios(); i++) {
                    Socio s = espacioSelec.getSocios()[i];
                    if (s != null) {
                        mostrar.append("  - ").append(s.toString()).append("\n");
                    }
                }
            } else {
                mostrar.append("No hay inscritos en este espacio.");
            }
        }
        return mostrar.toString();
    }

    public void verInscritosEspacioRec() {
        boolean verRegistros = true;
        while (verRegistros) {
            JOptionPane.showMessageDialog(null, visualizarEspaciosRecreativos());
            String inputEspacioId = JOptionPane.showInputDialog("Digite el ID del espacio para ver los inscritos: ");
            if (inputEspacioId == null) {
                verRegistros = false;
                continue;
            }
            int idEspacio;
            try {
                idEspacio = Integer.parseInt(inputEspacioId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de espacio inválido.");
                continue;
            }

            JOptionPane.showMessageDialog(null, verInscritosEspacioRec(idEspacio));

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea ver los inscritos de otro Espacio recreativo?");
            verRegistros = (respuesta == JOptionPane.YES_OPTION);
        }
    }

    /**
     * THIS METHOD ALLOWS TO DELETE USERS FROM A SPACE
     */
    public String eliminarSocioEspacio(int idSocio, int idEspacio) {
        espacioRecreativo espacioSelec = null;
        for (espacioRecreativo e : espaciosRecreativos) {
            if (e != null && e.getIdUnicoEspacio() == idEspacio) {
                espacioSelec = e;
                break;
            }
        }

        if (espacioSelec == null) {
            return "Espacio recreativo no encontrado.";
        }

        if (espacioSelec instanceof Pinpong) {
            Pinpong p = (Pinpong) espacioSelec;
            String horaInput = JOptionPane.showInputDialog("Digite la hora de la reserva de Pinpong a eliminar (HH:mm): ");
            if (horaInput == null) {
                return "Eliminación de reserva de Pinpong cancelada.";
            }
            if (horaInput.length() == 4) {
                horaInput = "0" + horaInput;
            }
            LocalTime horarioSolicitado;
            try {
                horarioSolicitado = LocalTime.parse(horaInput);
            } catch (DateTimeParseException e) {
                return "Formato de hora inválido. Use HH:mm.";
            }

            int indice = horaIndice(horarioSolicitado);
            if (indice < 0 || indice >= cabinasInsonorizadas.maxReservas) {
                return "Hora de reserva fuera de los bloques disponibles.";
            }

            Reserva[] reservas = p.getReserva();
            if (reservas[indice] == null) {
                return "No hay reserva en ese horario para la mesa de Pinpong.";
            } else if (reservas[indice].getIdSocio() != idSocio) {
                return "El socio no tiene una reserva en este horario para Pinpong.";
            } else {
                reservas[indice] = null;
                p.setCantidadReservas(p.getCantidadReservas() - 1); // Decrement the count of reservations for Pinpong
                return "Reserva de Pinpong eliminada correctamente.";
            }
        } else {
            Socio[] sociosEnEspacio = espacioSelec.getSocios();
            int socioIndex = -1;
            for (int i = 0; i < espacioSelec.getCantidadSocios(); i++) {
                if (sociosEnEspacio[i] != null && sociosEnEspacio[i].getIdSocio() == idSocio) {
                    socioIndex = i;
                    break;
                }
            }

            if (socioIndex == -1) {
                return "Socio no encontrado en este espacio.";
            }

            for (int i = socioIndex; i < espacioSelec.getCantidadSocios() - 1; i++) {
                sociosEnEspacio[i] = sociosEnEspacio[i + 1];
            }
            sociosEnEspacio[espacioSelec.getCantidadSocios() - 1] = null;
            espacioSelec.setCantidadSocios(espacioSelec.getCantidadSocios() - 1);
            espacioSelec.setCapacidadActual(espacioSelec.getCapacidadActual() - 1);
            return "Socio eliminado del espacio " + espacioSelec.getNombreEspacio() + " correctamente.";
        }
    }

    public void eliminarSocioEspacio() {
        boolean eliminarOtroSocio = true;
        while (eliminarOtroSocio) {
            visualizarListaSocios();
            String inputSocioId = JOptionPane.showInputDialog("Digite el ID del socio que desea eliminar: ");
            if (inputSocioId == null) {
                eliminarOtroSocio = false;
                continue;
            }
            int idSocio;
            try {
                idSocio = Integer.parseInt(inputSocioId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de socio inválido.");
                continue;
            }

            JOptionPane.showMessageDialog(null, visualizarEspaciosRecreativos());
            String inputEspacioId = JOptionPane.showInputDialog("Digite el ID del espacio del que desea eliminar al socio: ");
            if (inputEspacioId == null) {
                eliminarOtroSocio = false;
                continue;
            }
            int idEspacio;
            try {
                idEspacio = Integer.parseInt(inputEspacioId);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "ID de espacio inválido.");
                continue;
            }

            String resultado = eliminarSocioEspacio(idSocio, idEspacio);
            JOptionPane.showMessageDialog(null, resultado);

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea eliminar a otro socio de un espacio?");
            eliminarOtroSocio = (respuesta == JOptionPane.YES_OPTION);
        }
    }
}
