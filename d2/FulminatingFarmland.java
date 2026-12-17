void main(){
   String program = IO.readln();
   program = program.trim();
   long distance = 0;
   int[] distances = new int[128];
   distances['r'] = 0;
   distances['o'] = 1;
   distances['y'] = 2;
   distances['g'] = 3;
   distances['b'] = 4;
   distances['v'] = 5;
   char current = 'r';
   for(int i = 0; i < program.length(); i++){
       int run = ((distances[program.charAt(i)] - distances[current])%6 + 6) % 6;
       if(run == 0) run = 6;
       distance += run;
       current = program.charAt(i);
   }
   IO.println(distance);
}
