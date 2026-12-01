/**
 * Template Method: o algoritmo (extrair -> converter -> juntar) é definido
 * uma única vez aqui. As subclasses só implementam a etapa que muda.
 */
public abstract class ProcessadorTexto {

	/**
	 * Método-template. É final para que nenhuma subclasse altere
	 * a ordem das etapas do algoritmo.
	 */
	public final String processar(String entrada) {
		char[] caracteres = extrairCaracteres(entrada);
		char[] convertidos = converterCaracteres(caracteres);
		return juntarCaracteres(convertidos);
	}

	/** Etapa comum (implementada no próximo passo). */
	protected char[] extrairCaracteres(String texto) {
		return null;
	}

	/** Etapa que varia: cada subclasse decide como converter. */
	protected abstract char[] converterCaracteres(char[] chars);

	/** Etapa comum (implementada no próximo passo). */
	protected String juntarCaracteres(char[] chars) {
		return null;
	}
}
