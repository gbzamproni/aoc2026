void main(){
    char [][] map = Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .map(String::toCharArray)
        .toArray(char[][]::new);
    int squares = 0;
    for(int i = 0; i < map.length; i++){
        for(int j = 0; j < map[0].length; j++){
            if(map[i][j] == '#'){
                for(int side = 1; i + side < map.length && j + side < map[0].length; side++){
                    if(map[i+side][j] == '#' && map[i][j+side] == '#' && map[i+side][j+side] == '#')
                        squares++;
                }
            }
        }
    }
    IO.println(squares);
}


/**
 * dado uma posição i,j árvore
 * é quadrado se:
 * i+x,j é árvore,
 * i,j+x é árvore,
 * i+x,j+x é árvore;
 *
 *
 */
