void main(){
    char[][] barCodes = Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .map(String::toCharArray)
        .toArray(char[][]::new);
    long instructions = 0;
    for(char[] barCode : barCodes){
        for(int k = 1; k <= barCode.length; k++){
            boolean valido = true;
            char[] letters = new char[k];
            for(int i = 0; i < barCode.length; i++){
                if(barCode[i] == '?') continue;

                char letter = letters[i % k];

                if(letter != 0 && letter != barCode[i]){
                    valido = false;
                    break;
                }
                letters[i % k] = barCode[i];
            }
            if(valido){ 
                instructions += k;
                break;
            } 
        }
    }
    IO.println(instructions);
}

/**
 * Objetivo: menor número de instruções
 * buscar o maior padrão que se repete
 * 
 * Se ? -> 1
 * Se ? e letra ->  ?r 1
 *
 */
