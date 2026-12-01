public class Main {

	public static void main(String[] args) {
		String texto = "Padrões de Projeto: Template Method em Ação!";

		// O cliente usa o tipo abstrato; só a etapa de conversão muda
		ProcessadorTexto[] processadores = { new TudoMaiuscula(), new TudoMinuscula() };

		System.out.println("Original:      " + texto);
		for (ProcessadorTexto p : processadores) {
			System.out.printf("%-14s %s%n", p.getClass().getSimpleName() + ":", p.processar(texto));
		}
		System.out.println("Entrada nula:  \"" + new TudoMaiuscula().processar(null) + "\"");
	}
}
