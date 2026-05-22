package edu.caio.conversor;

public class NumberConverter {
    public static double convertToDouble(String strNumber) throws Exception {
        if (strNumber == null)
            throw new Exception();

        String number = strNumber.replaceAll(",", ".");

        if (isNumeric(number))
            return (Double.parseDouble(number));
        else
            throw new Exception();
    }

    public static boolean isNumeric(String strNumber) {
        if (strNumber == null)
            return false;

        String number = strNumber.replaceAll(",", ".");

        return (number.matches("[-+]?[0-9]*\\.?[0-9]+"));
    }    
}
