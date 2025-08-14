class HCF_of_3_numbers{
    public static void main(String[] args) {
        int a=24;
        int b=36;
        int c=48;
        int min=Math.min(a,Math.min(b,c));
        while (min>0){
            if(a%min==0 && b%min==0 && c%min==0){
                break;
            }
            min--;
        }
        System.out.println("HCF of "+a+", "+b+", and "+c+" is: "+min);
}
}