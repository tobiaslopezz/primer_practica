public class diagnostico {
    
    public static void main(String[] args) {
        estudiante[] comision = new estudiante[3];
        
        estudiante e1 = new estudiante("Ana", 8);
        estudiante e2 = new estudiante("Juan", 6);
        
        comision[0] = e1;
        comision[1] = e2;
        
        // Operación clave
        estudiante e3 = comision[0];
        e3.nota = 10;
        
        // Pregunta 1: ¿Qué imprime la siguiente línea?
        System.out.println("La nota de Ana es: " + e1.nota);
        // imprime: LA nota de Ana es: 10, porque e1 y e1 apuntan al mismo objeto
        // Pregunta 2: ¿Qué sucede si ejecutamos la siguiente línea?
         System.out.println(comision[1].nombre);
         //imprime: NullPonteir Exxception 
         System.out.println("el mejor estudiante es: "+buscarMejorPromedio(comision).nombre);
    }
    
    // Pregunta 3: Implementar este método
    public static estudiante buscarMejorPromedio(estudiante[] arreglo) {
        // Escribimos entre todos este método
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] != null) {
                estudiante mejor = arreglo[i];
                for (int j = 0; j < arreglo.length; j++) {
                    if (arreglo[j] != null && arreglo[j].nota > mejor.nota) {
                        mejor = arreglo[j];
                    }
                }
                return mejor;
            }
        } 
        return null;
    }}
    
    
