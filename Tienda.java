public class Tienda { 

	private String Codigo;  
	private String Nombre;  
	private String Ubicacion;  
	private Producto Prod[]=new Producto[50]; 
	private int Np; 
 
	public Tienda() {  
	 	this.Codigo="T0000";  
	 	this.Nombre="sn";  
	 	this.Ubicacion="sub"; 
	 	this.Np=0; 
	} 
 
	public Tienda(String codigo, String nombre, String ubicacion,String codprod, String nombreprod, double precio, int  cantidad) { 
	 	this.Codigo=codigo;  
	 	this.Nombre=nombre; 
	 	this.Ubicacion=ubicacion; 
	 	this.Np=0;
	 	this.AdicionarProducto(codprod, nombreprod, precio, cantidad); 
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

	public String getUbicacion() {  
	 	return Ubicacion; 
	} 

	public void setUbicacion(String ubicacion) { 
	 	Ubicacion = ubicacion; 
	} 
 
	public Producto getProducto(int i) {  
		if (i >= 1 && i <= this.Np) {
			return this.Prod[i];
		}
		return null;
	}  
	public void setProducto(int i, Producto ProdX) { 
	 	if (i >= 1 && i <= 50) {
			this.Prod[i]=ProdX; 
		}
	} 
 
	public int getNp() { 
	 	return Np; 
	} 

	public void setNp(int np) { 
	 	Np = np; 
	} 
	public void setProducto(int i, String codprod, String nombreprod, double precio, int  cantidad) { 
	 	Producto p = this.getProducto(i);
	 	if (p != null) {
			p.setCodigo(codprod);  
			p.setNombre(nombreprod);  
			p.setPrecio(precio); 
			p.setCantidad(cantidad); 
		}
	} 
 
	public void Mostrar() { 
	 	System.out.println("----TIENDA----"); 
	 	System.out.println("Codigo tienda: "+this.getCodigo()); 
	 	System.out.println("Nombre: "+this.getNombre());  
	 	System.out.println("Ubicacion: "+this.getUbicacion()); 
	 	for(int i=1; i<=this.Np; i++) {  
	 	 	System.out.print(i+" -> "); 
	 	 	Producto p = this.getProducto(i);
	 	 	if (p != null) {
	 	 		p.Mostrar(); 
	 	 	}
	 	} 
	} 

	public void AdicionarProducto(String codprod, String nombreprod, double precio, int cantidad) {  
	 	this.Np++; 
	 	if (this.Np < 50) {
			this.Prod[this.Np]=new Producto(codprod, nombreprod, precio, cantidad); 
		}
	} 	 
 
	public double CostoDeProductos() { 
	 	double CostoTotal = 0; 
	 	for(int i=1; i<=this.Np; i++) {  
	 	 	Producto p = this.getProducto(i);
	 	 	if (p != null) {
	 	 		double aux = p.getPrecio()*p.getCantidad(); 
	 	 		CostoTotal += aux; 
	 	 	}
	 	} 
	 	return CostoTotal; 
	} 

	// Nuevo método c): Producto más barato (código y nombre)
	public void productoMasBarato() {
		if (this.Np == 0) {
			System.out.println("No hay productos.");
			return;
		}
		double minPrecio = Double.MAX_VALUE;
		String codMin = "";
		String nomMin = "";
		for (int i=1; i<=this.Np; i++) {
			Producto p = this.getProducto(i);
			if (p != null && p.getPrecio() < minPrecio) {
				minPrecio = p.getPrecio();
				codMin = p.getCodigo();
				nomMin = p.getNombre();
			}
		}
		System.out.println("Producto más barato: " + codMin + " - " + nomMin + " (" + minPrecio + " Bs)");
	}

	// Nuevo método d): Productos con <5 unidades
	public void productosMenor5Unidades() {
		System.out.println("--- Productos con menos de 5 unidades ---");
		boolean hayBajoStock = false;
		for (int i=1; i<=this.Np; i++) {
			Producto p = this.getProducto(i);
			if (p != null && p.getCantidad() < 5) {
				System.out.print(i + " -> ");
				p.Mostrar();
				hayBajoStock = true;
			}
		}
		if (!hayBajoStock) {
			System.out.println("No hay productos con menos de 5 unidades.");
		}
	}
}
