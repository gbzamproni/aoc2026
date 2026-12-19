void main(){
    char[] barCode = Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .collect(Collectors.joining())
        .toCharArray();
    long instructions = 0;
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
    IO.println(instructions);
}
