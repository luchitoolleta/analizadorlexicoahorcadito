import java.util.Scanner;
public class Ahorcadito {

private String palabraSecreta;
private char[] guiones;
private int numeroIntentosrestantes;
private String letrasusadas;

public Ahorcadito(String palabraSecreta, int numeroIntentosrestantes){

String minuscula = palabraSecreta.toLowerCase();
this.palabraSecreta = minuscula;

this.numeroIntentosrestantes = numeroIntentosrestantes;
this.letrasusadas = "";

guiones = new char[palabraSecreta.length()];
for(int i=0 ; i<palabraSecreta.length();i++){
guiones[i] = '_';
}
}

public boolean Adivinar(char letra){

letra = Character.toLowerCase(letra);

boolean adivinado = false;
letrasusadas += letra;

for(int i=0; i<palabraSecreta.length(); i++){
if(letra == palabraSecreta.charAt(i)){
    guiones[i] = letra;
    adivinado = true;
}
}

if(!adivinado){
numeroIntentosrestantes -= 1;
} 
return adivinado;
}

public boolean Letrausada(char letra) {
    letra = Character.toLowerCase(letra);
    return letrasusadas.indexOf(letra) != -1;
}

public boolean Gano(){    
    return new String(guiones).equals(palabraSecreta);
}

public boolean Perdio(){
return numeroIntentosrestantes <= 0;
}

public void Mostrarestado(){
    System.out.println("palabra: " + new String(guiones) + ". Numero de intentos restantes: "+ numeroIntentosrestantes +". Letras que se usaron: "+ letrasusadas+".");
}

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        Ahorcadito juego1 = new Ahorcadito("LUCHOAOAO", 6);

        juego1.Mostrarestado();

        while (!juego1.Gano() && !juego1.Perdio()) {
            
            System.out.println("Ingrese una letra: ");
            String e = s.nextLine();

            if(e.length() > 0){
            char letra = e.charAt(0);

            if (juego1.Letrausada(letra)) {
        System.out.println("Ya usaste esa letra, probá con otra.");
        } else{
            juego1.Adivinar(letra);
            juego1.Mostrarestado();
             }
            }
            else {
                System.out.println("No ingresaste nada");
            }
        }

        if(juego1.Gano()){
            System.out.println("GANÓ EL JUEGO.");
        }
        else if(juego1.Perdio()){
            System.out.println("PERDIÓ EL JUEGO");
        }

    }
}