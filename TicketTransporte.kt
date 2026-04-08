fun main() {
    var nombre = ""
    var apellido = ""
    var edad = 0
    var genero = ""
    var pasajeroRegistrado = false

    val precioBase = 20.00

    while (true) {
        println("\n========== TRANSPORTE UTP S.A. ==========")
        println("1. Registrar pasajero")
        println("2. Realizar compra del boleto")
        println("3. Salir")
        print("Seleccione una opción: ")

        when (readLine()?.trim()) {
            "1" -> {
                print("Ingrese su nombre: ")
                nombre = readLine()?.trim() ?: ""

                print("Ingrese su apellido: ")
                apellido = readLine()?.trim() ?: ""

                print("Ingrese su edad: ")
                edad = readLine()?.trim()?.toIntOrNull() ?: 0

                print("Ingrese su género (M/F): ")
                genero = readLine()?.trim()?.uppercase() ?: ""

                if (nombre.isBlank() || apellido.isBlank() || edad <= 0 || (genero != "M" && genero != "F")) {
                    println("\nDatos inválidos. Por favor ingrese todos los campos correctamente.")
                } else {
                    pasajeroRegistrado = true
                    val nombreCompleto = "$nombre $apellido"
                    println("\nPasajero registrado exitosamente.")
                    println("Nombre completo: $nombreCompleto")
                }
            }

            "2" -> {
                if (!pasajeroRegistrado) {
                    println("\nDebe registrar un pasajero primero (opción 1).")
                } else {
                    // Calcular descuento
                    val descuento: Double
                    val motivoDescuento: String

                    when {
                        edad < 12 -> {
                            descuento = 0.05
                            motivoDescuento = "Menor de 12 años (5%)"
                        }
                        (genero == "F" && edad > 57) || (genero == "M" && edad > 62) -> {
                            descuento = 0.15
                            motivoDescuento = if (genero == "F") "Dama mayor de 57 años (15%)" else "Caballero mayor de 62 años (15%)"
                        }
                        else -> {
                            descuento = 0.0
                            motivoDescuento = "Sin descuento"
                        }
                    }

                    val montoDescuento = precioBase * descuento
                    val total = precioBase - montoDescuento

                    println("\n--- Tipos de pago disponibles ---")
                    println("1. Visa")
                    println("2. Clave")
                    println("3. Cheque")
                    println("4. Efectivo")
                    println("5. Transferencia bancaria")
                    print("Seleccione tipo de pago: ")

                    val tipoPago = when (readLine()?.trim()) {
                        "1" -> "Visa"
                        "2" -> "Clave"
                        "3" -> "Cheque"
                        "4" -> "Efectivo"
                        "5" -> "Transferencia Bancaria"
                        else -> "Efectivo"
                    }

                    val nombreCompleto = "$nombre $apellido"
                    val generoTexto = if (genero == "F") "Femenino" else "Masculino"

                    // Imprimir recibo
                    println()
                    println("------ TRANSPORTE UTP S.A. ------")
                    println("       RUC: 01-2531-4507          ")
                    println()
                    println("       TERMINAL PRINCIPAL         ")
                    println("---------------------------------")
                    println("CLIENTE : $nombreCompleto")
                    println("GÉNERO  : $generoTexto")
                    println("EDAD    : $edad años")
                    println("---------------------------------")
                    println("PRECIO BASE  : B/ ${"%.2f".format(precioBase)}")
                    if (descuento > 0) {
                        println("DESCUENTO    : $motivoDescuento")
                        println("MONTO DESC.  : -B/ ${"%.2f".format(montoDescuento)}")
                    }
                    println("TOTAL        : B/ ${"%.2f".format(total)}")
                    println("TIPO DE PAGO : $tipoPago")
                    println("---------------------------------")
                    println()
                    println("         BUEN VIAJE!             ")
                    println("---------------------------------")
                }
            }

            "3" -> {
                println("\nGracias por usar Transporte UTP S.A. ¡Hasta pronto!")
                break
            }

            else -> {
                println("\nOpción inválida. Por favor seleccione 1, 2 o 3.")
            }
        }
    }
}
