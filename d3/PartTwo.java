void main(){
    char [][] map = Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .map(String::toCharArray)
        .toArray(char[][]::new);
    long squares = 0;
    int n = map.length;
    for(int i = 0; i < n; i++){
        for(int j = 0; j < n; j++){
            if(map[i][j] != '#') continue;

            for(int dr = 0; dr <= j && i + dr < n; dr++){
                for(int dc = 1; j + dc < n && i + dc < n; dc++){
                    int bRow = i + dr, bCol = j + dc;
                    int cRow = bRow + dc, cCol = bCol - dr;
                    int dRow = i + dc, dCol = j - dr;

                    if(dentro(bRow, bCol, n) && dentro(cRow, cCol, n) && dentro(dRow, dCol, n) &&
                            map[bRow][bCol] == '#' && map[cRow][cCol] == '#' && map[dRow][dCol] == '#')
                        squares++;
                }
            }
        }
    }
    IO.println(squares);
}


boolean dentro(int r, int c, int n){
    return r >= 0 && r < n && c >= 0 && c < n;
}
