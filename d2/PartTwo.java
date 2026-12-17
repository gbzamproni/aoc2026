void main(){
    String program = IO.readln().trim();
    long distance = 0;
    int[] distances = new int[128];
    distances['r'] = 0;
    distances['o'] = 1;
    distances['y'] = 2;
    distances['g'] = 3;
    distances['b'] = 4;
    distances['v'] = 5;
    char current = 'r';
    int[] counts = new int[128];
    for(int i = 0; i < program.length(); i++){
        counts[program.charAt(i)]++;
    }

    char[] leds = {'r', 'v', 'b', 'g', 'y', 'o'};
    for(char led: leds){
        int count = counts[led];
        if(count > 0){
            int run = ((distances[led] - distances[current]) % 6 + 6) % 6;
            if(run == 0) run = 6;
            distance += run + (count-1)*6L;
            current = led;
        }
    }
    IO.println(distance);
}
