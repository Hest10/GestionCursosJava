package entidades;

/*La idea principal es esta: OpcionCatalogo es una entidad genérica que permite representar una opción de un 
 catálogo de la base de datos.  En este proyecto se utiliza para representar tres tipos de datos:
1. Países.  2. Provincias.  3. Localidades.
En lugar de crear tres entidades diferentes (Pais, Provincia y Localidad), el proyecto utiliza una sola clase: OpcionCatalogo.
Lo interesante es que esta clase no solamente guarda el identificador y el nombre de cada elemento, sino 
también el identificador de su elemento superior o padre.  */

public class OpcionCatalogo {
 private int id, padreId; private String descripcion;
 public OpcionCatalogo() {}
 public OpcionCatalogo(int id,String descripcion,int padreId){
	 this.id=id;this.descripcion=descripcion;this.padreId=padreId;
}
 public int getId(){
	 return id;
} 
 
 public void setId(int v){
	 id=v;
}
 public String getDescripcion(){
	 return descripcion;
} 
 
 public void setDescripcion(String v){
	 descripcion=v;
}
 
 public int getPadreId(){
	 return padreId;
} 
 
 public void setPadreId(int v){
	 padreId=v;
 	}
}
