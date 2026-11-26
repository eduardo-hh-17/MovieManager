package org.example.data.error;

/**
 * @author manana
 **/
public class TresholdException extends RuntimeException {
    public TresholdException(String message) {
        super(message);
    }

    public TresholdException (){
        super("El valor debe estar entre " +  MINIMUMSIZE + " y " + MAXIMUMSIZE);
    }

    public static final int MAXIMUMSIZE = 100;
    public static final int MINIMUMSIZE = 0;


}
