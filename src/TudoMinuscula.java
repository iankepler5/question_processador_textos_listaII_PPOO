public class TudoMinuscula extends ProcessadorTexto {

	// Antes: métodos static. Método static não pode ser sobrescrito,
	// então o Template Method não funcionaria com eles.
	@Override
	protected char[] converterCaracteres(char[] chars) {
		// TODO implementar conversão
		return chars;
	}
}
