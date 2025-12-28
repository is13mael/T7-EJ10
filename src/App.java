public class App {
    public static void main(String[] args) throws Exception {
        int [] numeros = new int[20];
        int [] pares = new int[20];
        int [] impares = new int[20];

        int ContadorPar = 0;
        int ContadorImpar = 0;

        System.out.println("Números genrados:");

        for(int i = 0; i < numeros.length; i++){
            numeros[i] = (int)(Math.random()*101);
            System.out.print(numeros[i] + " ");
        
            if (numeros[i] % 2 == 0) {
                pares[ContadorPar++] = numeros[i];
            }else{
                impares[ContadorImpar++] = numeros[i];
            }
        }

        int  indice = 0;

        for(int i = 0; i < ContadorPar; i++){
            numeros[indice++] = pares[i];
        }

        for(int i = 0; i < ContadorImpar; i++){
            numeros[indice++] = impares[i];
        }

        System.out.printf("%n%nArray reordenado (pares primero):");
        for(int n : numeros){
            System.out.print(n + " ");
        }
    }
}
