import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //1. Tipo de Pokémon
        //Pide al usuario el tipo de un Pokémon ("fuego", "agua", "planta").
        //Si es:
        //
        //fuego → mostrar "Es fuerte contra planta"
        //
        //agua → mostrar "Es fuerte contra fuego"
        //
        //planta → mostrar "Es fuerte contra agua"

        //2. Nivel para evolucionar
        //3. Salud del Pokémon
        //4. Captura de Pokémon
        //5. Clasificación por tipo legendario
        //6. Edad del entrenador

          String tipo;
          int nivel;
          int salud;
          int captura;
          String clasificacion;
          int edad;

        System.out.println("Seleccione un tipo de pokemon (fuego, agua, planta): ");
        Scanner teclado = new Scanner(System.in);
        tipo = teclado.nextLine();

        if (tipo.equalsIgnoreCase("fuego")) {
            System.out.println("Es fuerte contra los pokemones de tipo planta");
        } else if (tipo.equalsIgnoreCase("agua")) {
            System.out.println("Es fuerte contra los pokemones de tipo fuego");
        } else if (tipo.equalsIgnoreCase("planta")) {
            System.out.println("Es fuerte contra los pokemones de tipo agua");
        }
        else {
            System.out.println("Tipo no valido");
        }

        System.out.println("Selecciona el nivel de un pokemon");
        Scanner teclado2 = new Scanner(System.in);
        nivel = teclado2.nextInt();

        if (nivel >=16) {
            System.out.println("Puede evolucionar");
        }
        else {
            System.out.println("Aún no puede evolucionar");
        }

        System.out.println("Asigna puntos de vida(HP) a tu pokemon");
        Scanner teclado3 = new Scanner(System.in);
        salud = teclado3.nextInt();

        if (salud >50){
            System.out.println("Pokemon en buen estado");
        }
        else{
            if (salud >=20 && salud <=50){
                System.out.println("Pokemon Herido");
            }
            else{
                if (salud <20){
                    System.out.println("Pokemon en estado critico");
                }
            }
        }

        System.out.println("Ingrese número de intentos de captura");
        Scanner teclado4 = new Scanner(System.in);
        captura = teclado4.nextInt();

        if (captura <=3){
            System.out.println("!Captura exitosa!");
        }
        else{
            System.out.println("!El pokemon escapo!");
        }

        System.out.println("Ingrese el nombre del Pokémon");
        Scanner teclado5 = new Scanner(System.in);
        clasificacion = teclado5.nextLine();

        if (clasificacion.equalsIgnoreCase("Mewto")){
            System.out.println("Es un pokémon legendario");
        }
        else {
            System.out.println("No es legendario");
        }

        System.out.println("Ingrese su edad");
        Scanner teclado6 = new Scanner(System.in);
        edad = teclado6.nextInt();

        if (edad >= 10){
            System.out.println("Puede iniciar su aventura Pokémon :)");
        }
        else {
            System.out.println("Aún es muy joven para ser entrenador :(");
        }
    }
}