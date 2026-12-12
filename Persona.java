class Persona {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;

    public Persona() {
        nombre = "";
        apellidoPaterno = "";
        apellidoMaterno = "";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String pNombre) {
        nombre = pNombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String pApellidoPaterno) {
        apellidoPaterno = pApellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String pApellidoMaterno) {
        apellidoMaterno = pApellidoMaterno;
    }

    public void imprimirCampos() {
        System.out.println("Persona:" +
                "\n\tnombre = " + nombre +
                "\n\tapellidoPaterno = " + apellidoPaterno +
                "\n\tapellidoMaterno = " + apellidoMaterno);
    }
}