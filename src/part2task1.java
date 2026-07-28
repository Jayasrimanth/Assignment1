public class part2task1 {
    public static void main(String[] args){
        for(int i =0; i<=100;i++){
            if(i%5==0){
                continue;
            } else if (i>=70) {
                break;
            } else{
                System.out.println(i);
            }
        }
    }
}
