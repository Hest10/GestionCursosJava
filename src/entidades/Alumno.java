package entidades;

public class Alumno {
    private int id, legajo, dni, paisId, provinciaId, localidadId, carreraId;
    private String nombre, apellido, email, fechaNac, direccion, telefono, paisDescripcion, provinciaDescripcion, localidadDescripcion;
    private boolean activo;

    public Alumno() {}
    public Alumno(int id,int legajo,int dni,String nombre,String apellido,String email){
        this.id=id;this.legajo=legajo;this.dni=dni;this.nombre=nombre;this.apellido=apellido;this.email=email;
    }
    public int getId(){return id;} public void setId(int v){id=v;}
    public int getLegajo(){return legajo;} public void setLegajo(int v){legajo=v;}
    public int getDni(){return dni;} public void setDni(int v){dni=v;}
    public int getPaisId(){return paisId;} public void setPaisId(int v){paisId=v;}
    public int getProvinciaId(){return provinciaId;} public void setProvinciaId(int v){provinciaId=v;}
    public int getLocalidadId(){return localidadId;} public void setLocalidadId(int v){localidadId=v;}
    public int getCarreraId(){return carreraId;} public void setCarreraId(int v){carreraId=v;}
    public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
    public String getApellido(){return apellido;} public void setApellido(String v){apellido=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getFechaNac(){return fechaNac;} public void setFechaNac(String v){fechaNac=v;}
    public String getDireccion(){return direccion;} public void setDireccion(String v){direccion=v;}
    public String getTelefono(){return telefono;} public void setTelefono(String v){telefono=v;}
    public String getPaisDescripcion(){return paisDescripcion;} public void setPaisDescripcion(String v){paisDescripcion=v;}
    public String getProvinciaDescripcion(){return provinciaDescripcion;} public void setProvinciaDescripcion(String v){provinciaDescripcion=v;}
    public String getLocalidadDescripcion(){return localidadDescripcion;} public void setLocalidadDescripcion(String v){localidadDescripcion=v;}
    public boolean isActivo(){return activo;} public void setActivo(boolean v){activo=v;}
}
