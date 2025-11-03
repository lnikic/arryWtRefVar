public class Main {
    public static void main(String[] args) {

        Dog dog1 = new Dog();
        dog1.bark();
        dog1.name = "Bart";

        Dog[] myDogs = new Dog[3];
        myDogs[0] = new Dog();
        myDogs[1] = new Dog();
        myDogs[2] = dog1;

        myDogs[0].name = "Fred";
        myDogs[1].name = "Marge";

        System.out.print("Last dog's name is ");
        System.out.println(myDogs[2].name);

        int x = 0;
        while (x < myDogs.length) {
            myDogs[x].bark();
            x = x + 1;
        }

        int y = 0;
        int[] index = new int[4];
        String[] islands = new String[4];

        islands[0] = "Bermuda";
        islands[1] = "Fiji";
        islands[2] = "Azores";
        islands[3] = "Cozumel";

        index[0] = 1;
        index[1] = 3;
        index[2] = 0;
        index[3] = 2;

        int ref;
        while (y < 4) {
            ref = index[y];
            System.out.print("island = ");
            System.out.println(islands[ref]);
            y = y + 1;
        }

        int n = 0;
        Triangle[] ta = new Triangle[4];
        while ( n < 4) {
            ta[n] = new Triangle();
            ta[n].height = (n + 1) * 2;
            ta[n].length = n + 4;
            ta[n].setArea();

            System.out.print("triangle " + n + ", area");
            System.out.println(" = " + ta[n].area);

            n = n + 1;
        }
        int v = n;
        n = 27;
        Triangle t5 = ta[2];
        ta[2].area = 342;
        System.out.print("v = " + v);
        System.out.println(", t5 area = " + t5.area);

    }
}