
void main(String args[]){
    Map<Integer,Integer> counts = new HashMap<Integer,Integer>();
    Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .mapToInt(Integer::parseInt)
        .forEach(n -> counts.put(n, counts.getOrDefault(n, 0) + 1));
    Integer[] top = new Integer[3];
    counts.forEach((key, value) -> {
        if(top[0] == null || value < counts.get(top[0])){
            IO.println("top key: " + key);
            IO.println("top value: " + value);
            top[2] = top[1];
            top[1] = top[0];
            top[0] = key;
        }
        else if(top[1] == null || value < counts.get(top[1])){
            IO.println("top key: " + key);
            IO.println("top 2 value: " + value);
            top[2] = top[1];
            top[1] = key;
        }
        else if(top[2] == null || value < counts.get(top[2])){
            IO.println("top key: " + key);
            IO.println("top 3 value: " + value);
            top[2] = key;
        }
    });
    int total = top[2] * top[1] * top[0];
    IO.println(total);
    IO.println(top[2]);
    IO.println(top[1]);
    IO.println(top[0]);
    //counts.forEach((key, value) -> IO.println(key + " -> " + value));
}
