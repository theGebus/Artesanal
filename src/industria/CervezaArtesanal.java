package industria;

public class CervezaArtesanal {
	
	private String nombreCerveza;
	private String descripcion;
	private double precioPorMl;
	private double capacidadMaxima;
	private double cantidadActual;
	private String codigo;
	
	
	public CervezaArtesanal(String nombreCerveza, String descripcion,double precioPorMl,double capacidadMaxima,double cantidadActual,String codigo) {
		this.nombreCerveza=nombreCerveza;
		this.descripcion = descripcion;
		this.precioPorMl = precioPorMl;
		this.capacidadMaxima = 10000;
		this.cantidadActual = 0;
		this.codigo = codigo;
	}
	
	
	
	public CervezaArtesanal(String nombreCerveza, String descripcion,double precioPorMl,String codigo) {
		this.nombreCerveza=nombreCerveza;
		this.descripcion = descripcion;
		this.precioPorMl = precioPorMl;
		this.capacidadMaxima = 10000;
		this.cantidadActual = 0;
		this.codigo = codigo;
	}
	
	
	public String getCodigo() {
		return codigo;
	}
	
	
	public String getNombreCerveza() {
		return nombreCerveza;
	}
	public void setNombreCerveza(String nombreCerveza) {
		this.nombreCerveza = nombreCerveza;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public double getPrecioPorMl() {
		return precioPorMl;
	}
	public void setPrecioPorMl(double precioPorMl) {
		this.precioPorMl = precioPorMl;
	}
	public double getCapacidadMaxima() {
		return capacidadMaxima;
	}

	public double getCantidadActual() {
		return cantidadActual;
	}

	
	public void imprimir() {
		String mensaje;
		
		mensaje = "Nombre cerveza: "+ nombreCerveza +
				" ,Descripcion: "+ descripcion +
				" ,Precio por Ml: "+ precioPorMl +
				" ,Capaciadad Maxima: "+capacidadMaxima+
				" ,Cantidad Actual: "+cantidadActual+
				" , Codigo del Producto: "+codigo;
		
		System.out.println(mensaje);
	}
	
	public void llenarMaquina() {
		this.cantidadActual = this.capacidadMaxima -200;
	}
	
	public boolean recargarCerveza(double cantidad) {
		double limitePermitido;
		limitePermitido = capacidadMaxima - 200;
		if(cantidadActual + cantidad <= limitePermitido) {
			cantidadActual = cantidadActual + cantidad;
			return true;
		}else {
			return false;
		}
	}
	
	
	public double servirCervaza(double cantidad) {
		if(cantidadActual >= cantidad) {
			cantidadActual=cantidadActual - cantidad;
			
			double valor;
			valor = cantidad * precioPorMl;
			return valor;
		}else {
			System.out.println("La maquina ya no tiene contenido disponible");
			return 0;
		}
	}
}
