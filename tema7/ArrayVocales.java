public class ArrayVocales {
    public static void main(String[] args) {
        char[] vocales = new char[100];
        int random;
        int a = 0;
        int e = 0;
        int ii = 0;
        int o = 0;
        int u = 0;
        for (int i = 0; i < vocales.length; i++) {
            random = (int) (Math.random() * 5);
            switch(random){
                case 0: 
                    vocales[i] = 'a';
                    break;
                case 1: 
                    vocales[i] = 'e';
                    break;
                case 2: 
                    vocales[i] = 'i';
                    break;
                case 3: 
                    vocales[i] = 'o';
                    break;
                case 4: 
                    vocales[i] = 'u';
                    break;
            }
        } 
        for(int i = 0; i < vocales.length; i++){
            if(vocales[i] == 'a'){
                a++;
            } else if(vocales[i] == 'e'){
                e++;
            }else if(vocales[i] == 'i'){
                ii++;
            }else if(vocales[i] == 'o'){
                o++;
            }else if(vocales[i] == 'u'){
                u++;
            }
        }
        System.out.println("Veces que aparecen:");
        System.out.println("a: " + a);
        System.out.println("e: " + e);
        System.out.println("i: " + ii);
        System.out.println("o: " + o);
        System.out.println("u: " + u);
    }
}
