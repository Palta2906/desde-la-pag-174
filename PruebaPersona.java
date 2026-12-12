public class PruebaPersona {
    public static void main(String[] args) {
        Persona personal = new Persona();

        personal.setNombre("Alberto");
        personal.setApellidoPaterno("Arenas");
        personal.setApellidoMaterno("Aguirre");

        personal.imprimirCampos();
    }
}