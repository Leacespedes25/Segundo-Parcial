/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepciones;

/**
 *
 * @author leand
 */
public class AtraccionExistenteException extends Exception {

    /**
     * Creates a new instance of <code>AtraccionExistenteException</code>
     * without detail message.
     */
    public AtraccionExistenteException() {
    }

    /**
     * Constructs an instance of <code>AtraccionExistenteException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public AtraccionExistenteException(String msg) {
        super(msg);
    }
}
