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
    IO.println(partTwo(map));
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


String partTwo(Map<Integer, List<Integer>> map){
    List<Integer> corners = new ArrayList<>();
    map.forEach((id, neighbor) -> {
        if(neighbor.size() == 2) corners.add(id);
    });

    int c0 = corners.get(0);
    int n = (int) Math.sqrt(map.size());
    Map<Integer, Integer> d1 = bfs(map, c0);

    int c1 = -1;
    for(int corner : corners){
        if(d1.get(corner) == n - 1){
            c1 = corner;
            break;
        }
    }
    Map<Integer, Integer> d2 = bfs(map, c1);
    double[] p1 = localCoord(1, d1, d2, n);
    double[] p2 = localCoord(2, d1, d2, n);
    double[] p3 = localCoord(3, d1, d2, n);
    double[] p2026 = localCoord(2026, d1, d2, n);

    double[] targetX = {47, 29, 56};
    double[] targetY = {30, 59, 35};

    double[] coefX = solveCramer(p1, p2, p3, targetX);
    double[] coefY = solveCramer(p1, p2, p3, targetY);

    long x2026 = Math.round(coefX[0] * p2026[0] + coefX[1] * p2026[1] + coefX[2]);
    long y2026 = Math.round(coefY[0] * p2026[0] + coefY[1] * p2026[1] + coefY[2]);

    return x2026 + "," + y2026;
}

double[] localCoord(int id, Map<Integer, Integer> d1, Map<Integer, Integer> d2, int n){
    double dist1 = d1.get(id);
    double dist2 = d2.get(id);
    double r = (dist1 + dist2 - (n - 1)) / 2.0;
    double c = (dist1 - dist2 + (n - 1)) / 2.0;
    return new double[]{r, c};
}

double det(double[][] m){
    return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
        - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
        + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
}

double[] solveCramer(double[] p1, double[] p2, double[] p3, double[] target){
    double[][] m = {
        {p1[0], p1[1], 1},
        {p2[0], p2[1], 1},
        {p3[0], p3[1], 1}
    };
    double d = det(m);

    double[][] mA = {
        {target[0], p1[1], 1},
        {target[1], p2[1], 1},
        {target[2], p3[1], 1}
    };

    double[][] mB = {
        {p1[0], target[0], 1},
        {p2[0], target[1], 1},
        {p3[0], target[2], 1}
    };

    double[][] mT = {
        {p1[0], p1[1], target[0]},
        {p2[0], p2[1], target[1]},
        {p3[0], p3[1], target[2]}
    };

    return new double[]{det(mA) / d, det(mB) / d, det(mT) / d};
}
