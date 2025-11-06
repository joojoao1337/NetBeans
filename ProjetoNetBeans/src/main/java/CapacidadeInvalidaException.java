/*
 * RA: 2779730
 * Nome: Gabriel Mohamad
*/

public class CapacidadeInvalidaException extends Exception {
    
    //mensagem personalizada
    public CapacidadeInvalidaException(String message) {
        super(message);
    }
    
    //mensagem padrão
    public CapacidadeInvalidaException() {
        super("Capacidade informada é inválida!");
    }
}