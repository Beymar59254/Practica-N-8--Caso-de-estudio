public class Producto { 
 
	private String Codigo;  
	private String Nombre;  
	private double Precio; 
	private int Cantidad; 

	public Producto() {  
	 	this.Codigo="A000";  
	 	this.Nombre="sn";  
	 	this.Precio=0; 
	 	this.Cantidad=0; 
	} 

	public Producto(String codigo, String nombre, double precio, int cantidad) { 
	 	Codigo = codigo; 
	 	Nombre = nombre; 
	 	Precio = precio; 
	 	Cantidad = cantidad; 
	} 

	public String getCodigo() { 
	 	return Codigo; 
	} 

	public void setCodigo(String codigo) { 
	 	Codigo = codigo; 
	} 

	public String getNombre() { 
	 	return Nombre; 
	} 

	public void setNombre(String nombre) { 
	 	Nombre = nombre; 
	} 

	public double getPrecio() { 
	 	return Precio; 
	} 

	public void setPrecio(double precio) { 
	 	Precio = precio; 
	} 

	public int getCantidad() {  
	 	return Cantidad; 
	} 

	public void setCantidad(int cantidad) { 
	 	Cantidad = cantidad; 
	} 
 
	public void Mostrar() { 
	 	System.out.println("Producto: "+this.getCodigo()+" "+this.getNombre()+" "+this.getPrecio()+" Bs  "+this.getCantidad()+" Unidades "); 
	} 
}
