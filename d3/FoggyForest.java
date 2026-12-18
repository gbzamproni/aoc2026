void main(){
    char [][] map = Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .map(String::toCharArray)
        .toArray(char[][]::new);
    int squares = 0;
    int n = map.length;
    for(int i = 0; i < n; i++){
        for(int j = 0; j < n; j++){
            if(map[i][j] == '#'){
                for(int side = 1; i + side < n && j + side < n; side++){
                    if(map[i+side][j] == '#' && map[i][j+side] == '#' && map[i+side][j+side] == '#')
                        squares++;
                }
            }
        }
    }
    IO.println(squares);
}
