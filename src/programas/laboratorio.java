package programas;
import java.util.Scanner;
import java.util.Random;
public class laboratorio {
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        int opcion;
        while (!salir){
            System.out.println("--- Menu pricipal ---");
            System.out.println("1. Calculadora básica");
            System.out.println("2. Validacion contraseña");
            System.out.println("3. Números primos");
            System.out.println("4. Suma de numeros pares");
            System.out.println("5. Conversión de temperatura");
            System.out.println("6. Contador de vocales");
            System.out.println("7. Calculo factorial");
            System.out.println("8. Juego de adivinanza");
            System.out.println("9. Paso por preferencia");
            System.out.println("10. Tabla de multiplicar");
            System.out.println("11. Salir");
        try {
            System.out.println("Ingrese la opcion deseada: ");
            opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                calculadorabasica(sc);
                break;
            case 2:
                validacioncontraseña(sc);
                break;
            case 3:
                numeroprimo(sc);
                break;
            case 4:
                sumapares(sc);
                break;
            case 5:
                conversiontemperatura(sc);
                break;
            case 6:
                Contadorvocales(sc);
                break;
            case 7:
                calculofactorial(sc);
                break;
            case 8:
                adivinanumero(sc);
                break;
            case 9:
                probarintercambio(sc);
                break;
            case 10:
                tablamultiplicar(sc);
                break;
            case 11:
                salir = true;
                System.out.println("Saliendo del programa ...");
                break;
            default:
                System.out.println("Solo se pueden ingresar a las opciones del 1 al 11");
            }
        } catch (Exception e) {
            System.out.println("Debes ingresar una opcion valida");
            sc.next();
        }
        }
    }
    //1. Calculadora basica
   static void calculadorabasica(Scanner sc) {
        try {
            System.out.println("--- Calculadora básica ---");
            System.out.println("Ingrese el primer numero: ");
            while (!sc.hasNextInt()) {
                sc.next();
                System.out.print("Error. Ingrese un número: ");
            }
            int num1 = sc.nextInt();
// Validación para el segundo número
            System.out.println("Ingrese el segundo numero: ");
            while (!sc.hasNextInt()) {
                sc.next();
                System.out.print("Error. Ingrese un número: ");
            }
            int num2 = sc.nextInt();

            System.out.println("--- Seleccione la operacion ---");
            System.out.println("1. Suma (+)");
            System.out.println("2. Resta (-)");
            System.out.println("3. Multiplicación (*)");
            System.out.println("4. Division (/)");
            int opcion = sc.nextInt();

            // Llama a los métodos según la opción
            if (opcion == 1)
                sumar(num1, num2);
            else if (opcion == 2)
                restar(num1, num2);
            else if (opcion == 3)
                multiplicar(num1, num2);
            else if (opcion == 4)
                dividir(num1, num2);
            else
                System.out.println("Opción no válida.");
            
        } catch (Exception e) {
            System.out.println("Error: Debes ingresar un número.");
        }
    }

    // Métodos para cada operación 
    static void sumar(int a, int b) {
        System.out.println("Resultado: " + (a + b));
    }
    static void restar(int a, int b) {
        System.out.println("Resultado: " + (a - b));
    }
    static void multiplicar(int a, int b) {
        System.out.println("Resultado: " + (a * b));
    }
     static void dividir(int a, int b) {
        if (b == 0) {
            System.out.println("Error: No se puede dividir entre cero.");
        } else {
            System.out.println("Resultado: " + (a / b));
        }
    }
    //2. Validacion de contraseña
     static void validacioncontraseña(Scanner sc) {
        System.out.println("--- Validacion de contraseña  ---");
        String contraseñacorrecta = "1234";
        String contraseña;
        try {
            do {
                System.out.println("Ingrese la contraseña");
                contraseña = sc.nextLine();
                if (!contraseña.equals(contraseñacorrecta)) {
                    System.out.println("Contraseña incorrecta, vuelva a intentarlo. ");
                }
            } while (!contraseña.equals(contraseñacorrecta));
            System.out.println("--- Acceso concedido  iniciando... ---");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
    //3. números primos
     static void numeroprimo(Scanner sc) {
        System.out.println("--- Numero primo ---");

        try {
            System.out.print("Ingrese un número: ");
            int num = sc.nextInt();
            if (esPrimo(num)) {
                System.out.println("Es primo");
            } else {
                System.out.println("No es primo");
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }

    //4. Función para ver si es primo
     static boolean esPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false; 
        }
        return true; 
    }
     static void sumapares(Scanner sc) {
        int numero = -1;
        int sumapar = 0;

        System.out.println("--- Suma de numeros pares ---");

        try {
            while (numero != 0) {
                System.out.print("Ingrese un numero entero (0 para acabar): ");
                numero = sc.nextInt();
                if (numero % 2 == 0 && numero != 0) {
                    sumapar += numero;
                }
            }
            System.out.println("La suma de los numeros pares es: " + sumapar);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
    //5. Conversion de temperatura
     static void conversiontemperatura(Scanner sc) {
        System.out.println("--- Conversion de temperatura ---");
        System.out.println("-*-Elija una opcion-*-");
        System.out.println("1: C a F | 2: F a C | 3: Salir ");

        try {
            int opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println("Ha seleccionado Celsius: ");
                double c = sc.nextDouble();
                System.out.println("Resultado: " + cToF(c) + "°F");
            } else if (opcion == 2) {
                System.out.println("Ha selecionado Fahrenheit: ");
                double f = sc.nextDouble();
                System.out.println("Reuslatdo: " + fToC(f) + "°C");
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
    static double cToF(double c) { return (c * 9/5) + 32; }
    static double fToC(double f) { return (f - 32) * 5/9; }

    //6. Contador de Vocales
    static void Contadorvocales(Scanner sc) {
        System.out.println("--- Contador de Vocales ---");
        try {
            System.out.print("Ingrese una palabra o frase: ");
            sc.nextLine(); // Limpiar el buffer
            String texto = sc.nextLine();
            int total = obtenerCantidadVocales(texto);
            System.out.println("La frase contiene " + total + " vocales.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
     static int obtenerCantidadVocales(String cadena) {
        int contador = 0;
        String vocales = "aeiouAEIOU";
        for (int i = 0; i < cadena.length(); i++) {
            if (vocales.indexOf(cadena.charAt(i)) != -1) {
                contador++;
            }
        }
        return contador;
    }
    //7. Calculo de factorial
     static void calculofactorial(Scanner sc) {
        System.out.println("--- Calculo de Factorial ---");
        try {
            System.out.println("Ingrese un numero y que nos ea negativo: ");
            int numero = sc.nextInt();
            if (numero < 0) {
                System.out.println("Error. No se pueden ingresar numeros negativos");
            } else {
                long resultado = obtenerfactorial(numero);
                System.out.println("EL factorial de" + numero + "es: " + resultado);
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
     static long obtenerfactorial(int n) {
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i; 
        }
        return factorial;
    }
    //8. Adivina el número
     static void adivinanumero(Scanner sc) {
        Random random = new Random();
        int numerorandom = random.nextInt(100) + 1;
        int intentos;
        int contador = 0;
        System.out.println("--- Adivina el numero en el que he pensado del 1 - 100 ---");
        try {
            do {
                System.out.print("Ingrese un numero: ");
                intentos = sc.nextInt();
                contador++;
                if (intentos < numerorandom) {
                    System.out.println("El numero que he pensado es mayor a ese, intenta de nuevo");
                } else if (intentos > numerorandom) {
                    System.out.println("El numero que he pensado es menor a ese, intenta de nuevo");
                } else {
                    System.out.println("Felicidades has acertado en " + contador + " intentos en total");
                }
            } while (intentos != numerorandom);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
    static class Contenedor {
        int valor;
        Contenedor(int valor) {
            this.valor = valor;
        }
    }
    //9. intercabio
    static void probarintercambio(Scanner sc) {
        System.out.println("--- Paso por Referencia ---");

        try {
            Contenedor num1 = new Contenedor(5);
            Contenedor num2 = new Contenedor(24);

            System.out.println("--- ANTES DEL INTERCAMBIO ---");
            System.out.println("Número 1: " + num1.valor);
            System.out.println("Número 2: " + num2.valor);

            intercambiar(num1, num2);

            System.out.println("\n--- DESPUÉS DEL INTERCAMBIO ---");
            System.out.println("Número 1: " + num1.valor);
            System.out.println("Número 2: " + num2.valor);

        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }

     static void intercambiar(Contenedor n1, Contenedor n2) {
        int auxiliar = n1.valor;
        n1.valor = n2.valor;
        n2.valor = auxiliar;
    }
    //10. Tabla de Multiplicar
     static void tablamultiplicar(Scanner sc) {
        System.out.println("--- Tabla de Multiplicar ---");
        try {
            System.out.print("Ingrese un número entero: ");

            while (!sc.hasNextInt()) {
                System.out.print("Error. Ingrese un número válido: ");
                sc.next(); 
            }
            int numero = sc.nextInt();
            generarTabla(numero);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        }
    }
    static void generarTabla(int n) {
        System.out.println("Tabla del " + n + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}
