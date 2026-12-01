public class TudoMaiuscula extends ProcessadorTexto {

	// Antes: métodos static. Método static não pode ser sobrescrito,
	// então o Template Method não funcionaria com eles.
	@Override
	protected char[] converterCaracteres(char[] chars) {
		// Ajuste: criamos um novo vetor em vez de alterar o recebido,
		// para a etapa não ter efeito colateral sobre a entrada.
		char[] resultado = new char[chars.length];
		for (int i = 0; i < chars.length; i++) {
			resultado[i] = Character.toUpperCase(chars[i]);
		}
		return resultado;
	}
}
