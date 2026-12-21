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
    List<Integer> corners = new ArrayList<>();
    map.forEach((id, neighbors) -> {
        if(neighbors.size() == 2) corners.add(id);
    });

    List<Map<Integer, Integer>> cornerDists = corners.stream().map(c -> bfs(map, c)).toList();
    for(int id : map.keySet()){
        int d0 = cornerDists.get(0).get(id);
        boolean isCenter = cornerDists.stream().allMatch(distMap -> distMap.get(id) == d0);
        if(isCenter) return id;
    }
    return -1;
}


Map<Integer, Integer> bfs(Map<Integer, List<Integer>> map, int start){
    Queue<Integer> queue = new ArrayDeque<>();
    Map<Integer, Integer> distances = new HashMap<>();

    queue.add(start);
    distances.put(start, 0);

    while(!queue.isEmpty()){
        int current = queue.poll();
        for(int neighbor : map.get(current)){
            if(!distances.containsKey(neighbor)){
                distances.put(neighbor, distances.get(current) + 1);
                queue.add(neighbor);
            }
        }
    }

    return distances;
}
