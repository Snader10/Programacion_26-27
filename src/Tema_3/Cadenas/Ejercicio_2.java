package Tema_3.Cadenas;

public class Ejercicio_2 {

        /*
        Haz un metodo 'boolean sonValidos(String em, String pa)'
        que compruebe que:
            - El email contiene la @
            - El email contiene .com o .es
            - El password tiene que tener una longitud de más de 10 caracteres
            - El password debe tener al menos 3 mayúsculas
            - El password debe tener al menos un símbolo de estos (#, ?, @, $, %, &)

            Si no cumple alguna que pinte el mensaje: email o password no válido
        */

    static boolean sonVanlidos(String em, String pa){
        boolean valido = true;

        //email
        //@
        if (!em.contains("@")){
            IO.println("El email debe contener una @");
            valido = false;
        }

        //.com - .es
        if (!em.contains(".com") && !em.contains(".es")){
            IO.println("El email debe contener uno de los siguientes caracteres: .com, .es ");
            valido = false;
        }


        //password
        //longitud
        if (pa.length() < 10){
            IO.println("La contraseña debe tener minimo 10 caracteres");
            valido = false;
        }

        //mayusculas
        int contenedor = 0;
        for (int i = 0; i < pa.length(); i++){
            if (Character.isUpperCase(pa.charAt(i))){
                contenedor++;
            }
        }
        if (contenedor < 3){
            IO.println("La contraseña debe tener al menos 3 mayusculas");
            valido = false;
        }

        //simbolo
        if (!pa.contains("#") && !pa.contains("?") && !pa.contains("@") && !pa.contains("$") && !pa.contains("%") && !pa.contains("&")){
            IO.println("Password no contiene ningún símbolo (#, ?, @, $, %, &)");
            valido = false;
        }

        return valido;
    }

    static void main(String[] args) {

        String email = "javierprofe@gmail.com";
        String password = "JRp12A3%fff4";

        if (sonVanlidos(email, password)){
            IO.println("Credenciales correctos");
        } else {
            IO.println("Credenciales incorrectos");
        }
    }
}
