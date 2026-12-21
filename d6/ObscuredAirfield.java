void main(){
    Map<Integer, List<Integer>> map = new HashMap<>();

    Stream.generate(IO::readln)
        .takeWhile(Objects::nonNull)
        .forEach(line -> {
            String[] parts = line.split("-");
            int from = Integer.parseInt(parts[0]);

            for(String target : parts[1].split(",")){
                int to = Integer.parseInt(target);
                map.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
                map.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
            }
        });

    IO.println(partOne(map));
}


int partOne(Map<Integer, List<Integer>> map){
    Queue<Integer> lights = new ArrayDeque<>();
    Map<Integer, Integer> distances = new HashMap<>();
    map.forEach((id, neighbors) -> {
        if(neighbors.size()< 4){
            lights.add(id);
            distances.put(id, 0);
        }
    });

    int lastLight = -1;
    while(!lights.isEmpty()){
        int current = lights.poll();
        lastLight = current;
        List<Integer> neighbors = map.get(current);
        neighbors.forEach(neighbor -> {
            if(!distances.containsKey(neighbor)){
                distances.put(neighbor, distances.get(current) + 1);
                lights.add(neighbor);
            }
        });
    }
    int maxDist = Collections.max(distances.values());
    List<Integer> centerCandidates = distances.entrySet().stream()
        .filter(e -> e.getValue() == maxDist)
        .map(Map.Entry::getKey)
        .toList();

    IO.println("Candidatos no meio: " + centerCandidates);
    return lastLight;
}
