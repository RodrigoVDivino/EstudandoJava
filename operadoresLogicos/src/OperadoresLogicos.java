public class OperadoresLogicos {
    public static void main ( String [] args){
        int x, y, z;
        x=4;
        y=7;
        z=12;
        boolean r,s,t;
        r = (x<y && y<z) ?true : false;
        System.out.println(r);
        s = ( x<y && y==z)? true : false;
        System.out.println(s);
        t = (x<y || y==z)? true : false;
        System.out.println(t);
    }
}
