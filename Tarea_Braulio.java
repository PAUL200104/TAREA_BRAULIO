package Tarea_Braulio;

public class Tarea_Braulio {
    public static void main(String[] args) {
Tarea1 profesor = new Tarea1();
profesor.Nombre = "Braulio";
profesor.edad = 40;
profesor.DNI = "20341525";
profesor.saludar();

        System.out.println("Hola me llamo " + profesor.Nombre + "  Mi edad que tengo es de " + profesor.edad + " Mi DNI es " + profesor.DNI);

        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------");

Tarea1 Coche = new Tarea1();
Coche.Nombre = "Paul";
Coche.Marca = "Toyota";
Coche.Modelo = "4X4";
Coche.Color = "Negro";
Coche.año = 2025;
Coche.Cohe();
        System.out.println("Nombre del Propetario de auto " + Coche.Nombre + " Que marca de auto es " + Coche.Marca + " Que modelo es " + Coche.Modelo + " Que color es " + Coche.Color + " De que año es " + Coche.año );

        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");


Tarea1 Autor = new Tarea1();
Autor.Nombre = "Julio";
Autor.autor = "Ciro Alegria";
Autor.titulo = "Los perros ambrientos";
Autor.paginas = 214;
Autor.Autor();


        System.out.println("HOLA ME LLAMO " + Autor.Nombre + "Y SOY EL CREADOR DE LIBRO LLAMADO  " + Autor.titulo + " Y FUE ESCRITO POR EL AUTOR " + Autor.autor + " SON COMO " + Autor.paginas);


        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

Tarea1 Estudiante = new Tarea1();
Estudiante.nombre = "Jean";
Estudiante.promedio = 4;
Estudiante.carrera = " ARQUITECTURA DE PLATAFORMAS";
Estudiante.Estudiante();

        System.out.println("HOLA ME LLAMO " + Estudiante.nombre + " Y ESTOY EN EL CICLO " + Estudiante.promedio + " MI CARRERA QUE ESTUDIO  ES DE " + Estudiante.carrera );


        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");


Tarea1 Animal = new Tarea1();
        Animal.Nombre_de_ANIMAL = "TIGRE";
        Animal.edad_que_tiene = 3;
        Animal.especie = "CARNÍVORO";
        Animal.Animal();

        System.out.println(" ES EL MAS FUERTE " + Animal.Nombre_de_ANIMAL + " LA EDAD QUE TIENE EL TIGRE ES DE " + Animal.edad_que_tiene + " AÑOS Y SU ESPECIE ES " + Animal.especie );









    }
}
