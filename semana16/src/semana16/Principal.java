package semana16;
public class Principal {
	public static void main(String[]args) {
	Procesador xp=new Procesador();
	CalculadoraFacturacion xf=new CalculadoraFacturacion();
	double resultado;
	resultado = xp.p(100, 2, true);
	System.out.println(resultado);
	resultado=xf.calcularTotalFactura(100, 2, true);
	System.out.println(resultado);
	}

}
