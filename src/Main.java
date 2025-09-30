/*
*/
public class Main {
    /*
         Metodo principal de la aplicación
         */
    public static void main(String[] args) {

            //=== Tipo de datos Wrapper ===

        //Byte
        Byte edad = 25;
        System.out.println("Byte edad = "+edad);
        System.out.println("Byte MAX_:VALUE= " +Byte.MAX_VALUE );

        //Long
        Long poblacionMundial = 8_000_000_000L;
        System.out.println("\nLong poblacion mundial = "+ poblacionMundial);
        System.out.println("Long compare(100L, 200L) = "+ Long.compare(100L, 200L)); //-1

        //float
        Float precio = 99.99f;
        System.out.println("\nPrecio = "+precio);
        System.out.println("Float isNan(\"2.718\") = "+ Double.valueOf(0.f / 0.0f));

        //====  Operaciones con Wrapper
        Integer x = 10;
        Integer y = 20;

        //Autoboxing y Unboxing

        int suma = x + y; //detrás de cámaras se desempaca (unboxing)
        System.out.println("Suma (x + y) = "+ suma );

        //Comparaciones
        System.out.println("x.compareTo(y) = " + x.compareTo(y)); // -1
        System.out.println("x.equals(y) = " + x.equals(y));

        //Conversion de tipos
        String str = x.toString();
        System.out.println("x.toString() = " + str);

        int numero = Integer.parseInt("12345");
        System.out.println("Integer.parseInt(\"12345\") = " + numero);


    }
}