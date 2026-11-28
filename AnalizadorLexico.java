import java.util.ArrayList;

public class AnalizadorLexico {
    private String texto;
    private int posicion;


private static final String[] RESERVADAS = {
        "class", "public", "private", "static", "void", "new", "this",
        "return", "if", "else", "while", "for", "int", "char", "boolean",
        "true", "false", "import"
 };

    public AnalizadorLexico(String texto){
        this.texto = texto;
        this.posicion = 0;
    }

      private boolean esReservada(String lexema) {
        for (String r : RESERVADAS) {
            if (r.equals(lexema)) {
                return true;
            }
        }
        return false;
    }

    public Token leerNumero(){
      
        int inicio = posicion;
        for(; posicion<texto.length(); posicion++){
            if(!Character.isDigit(texto.charAt(posicion))){
                break;
            }
        }
        return new Token("NUMERO", texto.substring(inicio, posicion));

    }

public Token error() {
        Token t = new Token("ERROR", String.valueOf(texto.charAt(posicion)));
        posicion++;
        return t;
}

        public Token leerIdentificador(){
      
        int inicio = posicion;
        for(; posicion<texto.length(); posicion++){
            if(!(Character.isLetterOrDigit(texto.charAt(posicion)) || (texto.charAt(posicion) == '_'))){
                break;
            }
        }
           String lexema = texto.substring(inicio, posicion);
        if (esReservada(lexema)) {
           return new Token("PALABRA_RESERVADA", lexema);
            }
        return new Token("IDENTIFICADOR", lexema);    }

public Token leerDelimitador() {
    Token t = new Token("DELIMITADOR", String.valueOf(texto.charAt(posicion)));
    posicion++;
    return t;
}


public Token leerOperador() {
        int inicio = posicion;
        char primero = texto.charAt(posicion);
        posicion++;

        if (posicion < texto.length()) {
            char siguiente = texto.charAt(posicion);

            if (primero == '+' && (siguiente == '+' || siguiente == '=')) {
            posicion++;
            } else if (primero == '-' && (siguiente == '-' || siguiente == '=')) {
        posicion++;
      } else if ((primero == '=' || primero == '<' || primero == '>' || primero == '!') && siguiente == '=') {
          posicion++;
            } else if (primero == '&' && siguiente == '&') {
                posicion++;
            } else if (primero == '|' && siguiente == '|') {
             posicion++;
            }
        }
        return new Token("OPERADOR", texto.substring(inicio, posicion));
    }

public Token leerCadena() {
    int inicio = posicion;
    posicion++;  
    while (posicion < texto.length() && texto.charAt(posicion) != '"') {
        posicion++;  
    }

    if (posicion < texto.length()) {
        posicion++;  
        return new Token("CADENA", texto.substring(inicio, posicion));
    }
    return new Token("ERROR", texto.substring(inicio, posicion));
}


public Token leerCaracter() {
    int inicio = posicion;
    posicion++;  

    if (posicion + 1 < texto.length() && texto.charAt(posicion + 1) == '\'') {
        posicion += 2;
        return new Token("CARACTER", texto.substring(inicio, posicion));
    }
    return new Token("ERROR", texto.substring(inicio, posicion));
         }          


    public ArrayList<Token> analizar() {
    ArrayList<Token> tokens = new ArrayList<>();
    while (posicion < texto.length()) {
        
        char c = texto.charAt(posicion);

        if (Character.isWhitespace(c)) {
            posicion++;
        } else if (Character.isDigit(c)) {
                        tokens.add(leerNumero());

        } else if (Character.isLetter(c) || c == '_') {
    tokens.add(leerIdentificador());
        } else if (c == '"') {
    tokens.add(leerCadena());
        } else if (c == '\'') {
    tokens.add(leerCaracter());
        } else if ("(){}[];,.".indexOf(c) != -1) {   // se agregó el punto
    tokens.add(leerDelimitador());
        } else if ("=<>+-!*/&|".indexOf(c) != -1) {
    tokens.add(leerOperador());
      } else {
    tokens.add(error());
}
    }

    return tokens;

}
}