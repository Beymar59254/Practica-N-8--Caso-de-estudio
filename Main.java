public class Main { 

	public static void main(String[] args) { 
	 	 
	 	Tienda T01=new Tienda("T-S001", "IMCRUZ", "Sopocachi calle 4 N.934", "SN8451", "BOMBA EMBRAGUE",420, 15); 
	 	// Actividad b): Instanciar con 10 productos total (1 del ctor + 9 Adicionar)
	 	T01.AdicionarProducto("SN7457","BOMBA FRENO",3400.0,20); 
	 	T01.AdicionarProducto("SN8647", "BUJIA", 120, 50); 
	 	T01.AdicionarProducto("SN1234", "FILTRO ACEITE", 80, 3);  // <5
	 	T01.AdicionarProducto("SN5678", "PASTILLAS FRENO", 250, 12); 
	 	T01.AdicionarProducto("SN9012", "CORREA", 150, 8); 
	 	T01.AdicionarProducto("SN3456", "BUJIA NGK", 25, 2);  // <5 + más barato
	 	T01.AdicionarProducto("SN7890", "FILTRO AIRE", 90, 30); 
	 	T01.AdicionarProducto("SN2345", "ACEITE 5W30", 450, 6); 
	 	T01.AdicionarProducto("SN6789", "ESCOBILLA", 60, 4);  // <5
	 	T01.AdicionarProducto("SN0123", "RADIO", 1200, 1);  // <5
	 	T01.Mostrar(); 
	 	 
	 	System.out.println("\nEl costo de productos de la tienda "+T01.getNombre()+" es: "+T01.CostoDeProductos()+" Bs "); 
	 	T01.productoMasBarato();  // c)
	 	T01.productosMenor5Unidades();  // d)
	} 
}
