void main(){
    String input = IO.readln();
    List<LongUnaryOperator> operations = new ArrayList<>();
    List<String> buttons = new ArrayList<>();
    int i = 0;
    while(i < input.length()){
        int abre = input.indexOf('[', i);
        int fecha = input.indexOf(']', i);
        buttons.add(input.substring(abre+1, fecha));
        i = fecha + 1;
    }
    buttons.forEach(button -> {
        LongUnaryOperator op = switch(button) {
            case "bksp" -> n -> n / 10;
            case "oct"  -> n -> Long.parseLong(Long.toOctalString(n));
            case String s when s.startsWith("*") -> {
                long factor = Long.parseLong(s.substring(1));
                yield n -> n * factor;
            }
            case String s when s.startsWith("/") -> {
                long divisor = Long.parseLong(s.substring(1));
                yield n -> n / divisor;
            }
            case String s when s.contains("->") -> {
                String[] parts = s.split("->");
                yield n -> Long.parseLong(String.valueOf(n).replace(parts[0], parts[1]));
            }
            default -> {
                long digit = Long.parseLong(button);
                yield n -> n * 10 + digit;
            }
        };
        operations.add(op);
    });
    IO.println(partOne(operations));
    IO.println(partTwo(operations));
}


long partOne(List<LongUnaryOperator> operations){
    Set<Long> numbers = new HashSet<>();
    for(LongUnaryOperator op1 : operations){
        long res1 = op1.applyAsLong(0L);
        numbers.add(res1);

        for(LongUnaryOperator op2 : operations){
            long res2 = op2.applyAsLong(res1);
            numbers.add(res2);

            for(LongUnaryOperator op3 : operations){
                long res3 = op3.applyAsLong(res2);
                numbers.add(res3);
            }
        }
    }
    return numbers.stream().mapToLong(Long::longValue).sum();
}


long partTwo(List<LongUnaryOperator> operations){
    Set<Long> visited = new HashSet<>();
    visited.add(0L);

    Queue<Long> queue = new ArrayDeque<>();
    queue.add(0L);

    while(!queue.isEmpty()){
        long current = queue.poll();
        for(LongUnaryOperator op : operations){
            long next = op.applyAsLong(current);
            if(next < 10000 && visited.add(next))
                queue.add(next);
        }
    }
    return visited.stream().mapToLong(Long::longValue).sum();
}
