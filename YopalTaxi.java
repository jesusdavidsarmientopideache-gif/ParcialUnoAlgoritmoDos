import java.util.Scanner;

public class YopalTaxi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===== SISTEMA TARIFICADOR TAXI YOPAL =====\n");
        System.out.print("Ingrese su nombre: ");
        String nombres = sc.nextLine();
        System.out.println("¡Hola " + nombres + "! Bienvenido a Taxi Yopal\n");
        
        System.out.println("Escoja el vehículo:");
        System.out.println("1. Motocarro");
        System.out.println("2. Automóvil");
        System.out.println("3. Camioneta 4x4");
        System.out.print("Ingrese el número: ");
        int tipoVehiculo = sc.nextInt();
        
        if (tipoVehiculo < 1 || tipoVehiculo > 3) {
            System.out.println("Tipo de vehículo no válido");
            sc.close();
            return;
        }
        sc.nextLine();

        System.out.println("\n====== DISTANCIA ENTRE CIUDADES ======");
        System.out.print("Ingrese su ubicación actual: ");
        String ubicacion = sc.nextLine();
        
        System.out.println("\nDestinos disponibles: Morichal, Yopal, Paz de Ariporo, Aguazul, Mani, Villanueva, Trinidad, Monterrey, Hato Corozal, Sabanalarga");
        System.out.print("Ingrese su destino: ");
        String destino = sc.nextLine().toLowerCase();
        
        double km = 0;
        if (destino.equals("morichal")) km = 14;
        else if (destino.equals("yopal")) km = 0;
        else if (destino.equals("paz de ariporo")) km = 93;
        else if (destino.equals("aguazul")) km = 26;
        else if (destino.equals("mani")) km = 85;
        else if (destino.equals("villanueva")) km = 143;
        else if (destino.equals("trinidad")) km = 85;
        else if (destino.equals("monterrey")) km = 96;
        else if (destino.equals("hato corozal")) km = 135;
        else if (destino.equals("sabanalarga")) km = 142;
        else {
            System.out.println("Destino no reconocido");
            sc.close();
            return;
        }
        System.out.println("\n===== HORARIO DE SERVICIO =====");
        System.out.print("Hora inicio (24h): ");
        int horaInicio = sc.nextInt();
        System.out.print("Hora fin (24h): ");
        int horaFin = sc.nextInt();
        
        if (horaInicio < 0 || horaInicio > 23 || horaFin < 0 || horaFin > 23) {
            System.out.println("Hora inválida");
            sc.close();
            return;
        }
        System.out.println("\n===== CONDICIONES ESPECIALES =====");
        System.out.print("¿Es domingo o festivo? (S/N): ");
        char diaFestivo = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("¿Hay lluvia fuerte? (S/N): ");
        char lluviaFuerte = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("¿Viaje rural o urbano? (R/U): ");
        char tipoViaje = Character.toUpperCase(sc.next().charAt(0));
        
        System.out.println("\n===== TIPO DE PASAJERO =====");
        System.out.println("1. Frecuente (10%)  2. Estudiante (8%)  3. Adulto mayor (12%)  4. Ocasional");
        System.out.print("Seleccione: ");
        int tipoPasajero = sc.nextInt();
        
        if (tipoPasajero < 1 || tipoPasajero > 4) {
            System.out.println("Tipo de pasajero no válido");
            sc.close();
            return;
        }
        
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        
        if (edad < 0 || edad > 120) {
            System.out.println("Edad inválida");
            sc.close();
            return;
        }
        if (tipoPasajero == 3 && edad < 60) {
            tipoPasajero = 4;
        }
        
        sc.close();
        
        double tarifaKm = 0;
        double tarifaMinima = 0;
        String nombreVehiculo = "";
        
        if (tipoVehiculo == 1) {
            tarifaKm = 1200; tarifaMinima = 5000; nombreVehiculo = "Motocarro";
        } else if (tipoVehiculo == 2) {
            tarifaKm = 2000; tarifaMinima = 8000; nombreVehiculo = "Automóvil";
        } else if (tipoVehiculo == 3) {
            tarifaKm = 2800; tarifaMinima = 12000; nombreVehiculo = "Camioneta 4x4";
        }
        
        double subtotal = km * tarifaKm;
        char seAplicoMinima = 'N';
        if (subtotal < tarifaMinima) {
            subtotal = tarifaMinima;
            seAplicoMinima = 'S';
        }
        
        double porcentajeRecargo = 0;
        if (horaInicio >= 22 || horaInicio < 5 || horaFin >= 22 || horaFin < 5) {
            porcentajeRecargo += 20;
        }
        if (diaFestivo == 'S') porcentajeRecargo += 15;
        if (lluviaFuerte == 'S') porcentajeRecargo += 10;
        if (tipoViaje == 'R') porcentajeRecargo += 25;
        
        double valorRecargo = subtotal * (porcentajeRecargo / 100);
        double subtotalConRecargos = subtotal + valorRecargo;
        
        double porcentajeDescuento = 0;
        String tipoDescuento = "";
        if (tipoPasajero == 1) {
            porcentajeDescuento = 10; tipoDescuento = "Pasajero frecuente";
        } else if (tipoPasajero == 2) {
            porcentajeDescuento = 8; tipoDescuento = "Estudiante";
        } else if (tipoPasajero == 3) {
            porcentajeDescuento = 12; tipoDescuento = "Adulto mayor";
        } else {
            tipoDescuento = "Pasajero ocasional";
        }
        
        double valorDescuento = subtotalConRecargos * (porcentajeDescuento / 100);
        double totalFinal = subtotalConRecargos - valorDescuento;
        
        char seAplicoSolidaria = 'N';
        if (tipoViaje == 'U' && totalFinal < tarifaMinima) {
            totalFinal = tarifaMinima;
            seAplicoSolidaria = 'S';
        }
        
        System.out.println("\n\n╔══════════════════════════════════════════════╗");
        System.out.println("║         RECIBO DE VIAJE - TAXI YOPAL          ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        
        System.out.println("\n--- DATOS DEL PASAJERO ---");
        System.out.println("Pasajero: " + nombres);
        System.out.println("Tipo: " + tipoDescuento);
        
        System.out.println("\n--- INFORMACIÓN DEL VIAJE ---");
        System.out.println("Vehículo: " + nombreVehiculo);
        System.out.println("Origen: " + ubicacion);
        System.out.println("Destino: " + destino.substring(0,1).toUpperCase() + destino.substring(1));
        System.out.println("Distancia: " + km + " km");
        System.out.println("Hora inicio: " + String.format("%02d:00", horaInicio));
        System.out.println("Hora fin: " + String.format("%02d:00", horaFin));
        
        System.out.println("\n--- TARIFA BASE ---");
        System.out.println("Tarifa/km: $" + (int)tarifaKm);
        if (seAplicoMinima == 'S') {
            System.out.println("Se aplicó tarifa mínima: $" + (int)tarifaMinima);
        }
        System.out.println("Subtotal: $" + (int)subtotal);
        
        System.out.println("\n--- RECARGOS ---");
        System.out.println("Porcentaje: " + (int)porcentajeRecargo + "%");
        System.out.println("Valor recargo: $" + (int)valorRecargo);
        System.out.println("Subtotal + recargos: $" + (int)subtotalConRecargos);
        
        System.out.println("\n--- DESCUENTO ---");
        System.out.println("Tipo: " + tipoDescuento + " (" + (int)porcentajeDescuento + "%)");
        System.out.println("Valor descuento: $" + (int)valorDescuento);
        
        System.out.println("\n--- TARIFA SOLIDARIA ---");
        if (seAplicoSolidaria == 'S') {
            System.out.println("Se aplicó tarifa solidaria mínima");
        } else {
            System.out.println("No aplica tarifa solidaria");
        }
        System.out.println("\n¡Gracias por usar Taxi Yopal!");
    }
}