

public class Main {
    public static void main(String[] args) {

        Object[] objects = {new Orange(), new Tiger(), new Chicken(), new Apple()};

        for(int i = 0; i < objects.length; i++){
            if(objects[i] instanceof Edible){
                System.out.println(((Edible)objects[i]).howToEat());
            }

            if(objects[i] instanceof Animal){
                System.out.println(((Animal)objects[i]).sound());
            }
        }

        // Circle c1 = new Circle();
        // Circle c2 = new Circle();
        // Rectangle r1 = new Rectangle();

        // System.out.println("Is c1 and r1 equal in area? " + equalArea(c1, r1));
        // System.out.println("Is c1 and c2 equal in area? " + equalArea(c1, c2));

        // Integer i = 5;
        // System.out.println(i.longValue());

        // GeometricObject geoOb = new GeometricObject();
        // Circle c = new Circle();
        // displayObject(c);
        // Cat cat = new Cat();
        // displayObject(cat);
        // Rectangle r = new Rectangle();
        // displayObject(r);

        // m(new GraduateStudent());
        // Object o = new Student();
        // Object p = new Circle();
        // Student s = makeStudent(o);
        

        // m(o);
        // //m(new Student());
        // m(new Person());
        // m(new Object());
        // m(new Circle());

        
        // Student b = (Student) o;
        // Student c = (Student) p;

        // Object o = new Circle(1.0,"red",false);
        // System.out.println(o.toString());

        // Object r = new Rectangle();
        // System.out.println(r.toString());


        // displayObject(new Circle(1,"red",false));
        // displayObject(new Rectangle(1,1,"black", true));

        //  Circle circl = new Circle(35.2);
        //  System.out.println(circl);

        // Person guy = new Person();
        // System.out.println(guy);
    //    Faculty drt =  new Faculty();

        // Rectangle rectangle = new Rectangle(2,4);
        // System.out.println("A rectangle " + rectangle.toString());
        // System.out.println("The area is " + rectangle.getArea());
        // System.out.println("The perimeter is " + rectangle.getPerimeter());

        //  Circle c1 = new Circle();

        //  System.out.println(c1.getColor());
        //  c1.printCircle();
        //  System.out.println(c1.getArea());
        //  System.out.println(c1.getPerimeter());
        //  System.out.println(c1.getColor());

        // StackOfIntegers stack = new StackOfIntegers();

        // for(int i = 0; i < 10; i++){
        //     stack.push(i);
        // }

        // stack.push(7);
        // stack.push(18);
        // System.out.println(stack.getSize());
        // stack.pop();
        // System.out.println(stack.getSize());
        // System.out.println(stack.peek());
        // System.out.println(stack.getSize());


        // Person jack = new Person("Jack");
        // Person mack = new Person("Mack");

        // jack.setSupervisor(mack);
        // System.out.println(mack.getSupervisor());

        // System.out.println(jack.getSupervisor());

        // Engine v6 = new Engine(400);
        // v6.start();

        // Car civic = new Car("Civic", 158);
        // civic.start();
        // Engine civicEngine = civic.getEngine();

        // Engine stolen = civic.getEngine();

        // civic = null;

        // System.out.println(stolen);

        // Professor drt = new Professor("Dr. Trevor Tomesh");
        // Professor drv = new Professor("Dr. Anthony Varghese");
        // Professor drh = new Professor("Dr. Jacob Hendricks");

        // ArrayList<Professor> deptList = new ArrayList<>();
        // deptList.add(drv);
        // deptList.add(drh);

        // Department cids = new Department("Computer, Information and Data Science", deptList);
        // cids.addProfessor(drt);
        // cids.printFaculty();

        // cids = null;
        // //cids.printFaculty();

        // System.out.println("After dept. is gone, still here: " + drt.getName());
        // Student maya = new Student("Maya");
        // Student liam = new Student ("Liam");
        // Course cids235 = new Course("CIDS 235");
        // Course cids325 = new Course("CIDS 325");

        // maya.enroll(cids235);
        // maya.enroll(cids325);
        // liam.enroll(cids235);

        // maya.printSchedule();
        // System.out.println(cids235);

        // maya.drop(cids235);
        // maya.printSchedule();
        // System.out.println(cids235);

        // ArrayList<Song> playlist = new ArrayList<>();

        // playlist.add(new Song("Party in the USA", "Miley Cyrus"));
        // playlist.add(new Song("Clair de Lune", "Claude Debussy"));
        // playlist.add(new Song("Jolene", "Dolly Parton"));

        // System.out.println("Playlist (" + playlist.size() + " songs):");
        // for(Song s : playlist){
        //     System.out.println(" " + s);
        // }

        // ArrayList<Integer> scores = new ArrayList<>();
        // scores.add(88);
        // scores.add(94);
        // scores.add(71);
        // scores.add(100);

        // int total = 0;
        // for(int s : scores){
        //     total += s;
        // }
        // System.out.println("Average: " + total / scores.size());

        // scores.remove(2);
        // System.out.println("After remove(2): " + scores);
        // scores.remove(Integer.valueOf(94));
        // System.out.println("scores is now: " + scores);

        // ArrayList<String> roster = new ArrayList<>();
        // roster.add("Maya");
        // roster.add("Stevie");
        // roster.add("Jessi");
        // roster.add("Blevin");

        // System.out.println("Size: " + roster.size());
        // System.out.println("Second: " + roster.get(1));

        // roster.set(3, "Devin");
        // roster.remove(2);
        // System.out.println(roster.get(2));
        // System.out.println("Size after drop: " + roster.size());
        // System.out.println(roster);

        // for(String name : roster){
        //     System.out.println(" " + name);
        // }

        // System.out.println("Contains Sofia? " + roster.contains("Sofia"));
        // String[] roster = new String[3];
        // roster[0] = "Stevie";
        // roster[1] = "Maya";
        // roster[2] = "Jessi";
        // roster[4] = "Blevin";


        // Loan loan = new Loan(6.5, 5, 39900);
        // System.out.println(loan.getTotalPayment());

        // Random rand = new Random();

        // for(int i = 0; i < 30; i++){
        //     System.out.println(rand.nextBoolean());
        // }
        // F f1 = new F();
        // F f2 = new F();
        // f1.setI(10);
        // f2.setI(40);

        // F f = new F();
        // f.p();

        // Mailbox[] mailBoxes; 
        // mailBoxes = createMailboxArray(300);

        // Nintendo myNintendo = new Nintendo();

        // mailBoxes[123].deliverMail(myNintendo);

        // //Nintendo myNintendo = mailBoxes[123].getMail();

        // Circle[] circleArray; //create a circle array

        // circleArray = createCircleArray();
        // //System.out.println(circleArray[3].getRadius());
        // System.out.println(circleArray);
        // printCircleArray(circleArray);

        //System.out.println(circleArray[0].getArea());



        // Circle[] circleArray = new Circle[10];
        // System.out.println(circleArray);

        // for(int i = 0; i < circleArray.length; i++){
        //     circleArray[i] = new Circle(i+1);
        //     System.out.println(circleArray[i] + " " + circleArray[i].getArea());
        // }

        // Circle c1 = circleArray[0];
        // c1.setRadius(13.0);
        // System.out.println(circleArray[0].getRadius());
        

        // Circle myCircle = new Circle(1);
        // int n = 10;
        // printAreas(myCircle, n);
        // System.out.println("\n" + "Radius is " + myCircle.getRadius());
        // System.out.println("n is " + n );
        // System.out.println(Circle.getNumberOfObjects());
        //  Circle circle1 = new Circle();
        //  Circle circle2 = new Circle(34.0);
        //  circle2.setRadius(5);
        //  System.out.println(circle2.getRadius());
        //  printCircle(circle2);
        //  System.out.println(circle2.getRadius());

        //  int a = 5;
        //  add1(a);
        //  System.out.println(a);

         //System.out.println(circle2.numberOfObjects);
         //Circle.numberOfObjects = 1000;
        // Circle circle2 = new Circle(5);

        //System.out.println(circle1.getArea());
        //System.out.println(circle1.numberOfObjects);
       //System.out.println(Circle.getNumberOfObjects());
        //circle1.setRadius(100);
        //System.out.println(circle1.getRadius()); 
        // System.out.println(Circle.getNumberOfObjects());



        // int i;
        // int j;
        // i = 1;
        // j = 2;
        // i = j;
        // System.out.println("i is " + i);
        // System.out.println("j is " + j);
        // j = 3;
        // System.out.println("i is " + i);
        // System.out.println("j is " + j);


        // Circle c1;
        // Circle c2;
        // Circle c3;
        // c1 = new Circle();
        // c2 = new Circle();
        // c3 = c1;
        
        // System.out.println("c1 address: " + c1 + " c1 radius: " + c1.radius);
        // System.out.println("c2 address: " + c2 + " c2 radius: " + c2.radius);
        // System.out.println("c3 address: " + c3 + " c3 radius: " + c3.radius);

        // c1 = c2;
        // c3 = c1;
        // c2.radius = 20;

        // System.out.println("c1 address is: " + c1 + " c1 radius is now: " + c1.radius);
        // System.out.println("c2 address is: " + c2 + " c2 radius is now: " + c2.radius);
        // System.out.println("c3 address is: " + c3 + " c3 radius is now: " + c3.radius);


        //System.out.println(c);


        // Table table1 = new Table(2.333); //height in programming textbooks
        // //table1.height = 3.0;
        // System.out.println(table1.height);
        // System.out.println("tableCircle radius " + table1.tableCircle.radius);

        // int a = 5;
        // boolean x = true;
        // double z = 1.2;

        // int aName[] = {1,2,3,4,5};
        // String str = "Hi!";
        // System.out.println(a);
        // System.out.println(x);
        // System.out.println(z);
        // System.out.println(aName);
        // System.out.println(table1.height);


        // Circle c1;
        // c1 = new Circle(1.5);
        // System.out.println(c1);
        
        // System.out.println("c1 radius is: " + c1.radius);
        // c1.radius = 10;
        // System.out.println("radius is now " + c1.radius);
        // System.out.println(c1.getArea());
        // System.out.println(c1.getPerimeter());

        // Circle roundy = new Circle();
        // roundy.radius = 3.0;
        // System.out.println("roundy has a radius of : " + roundy.radius);
        // System.out.println("c1 still has a radius of : " + c1.radius);

        // Cat newcat = new Cat();
        // System.out.println(newcat.name);

        // Cat glitch = new Cat("Glitch McPixel Tomesh", 'M', "Orange",
        //     "DSH", 15, 12.0);
        // glitch.meow();

        // Cat haku = new Cat();
        // haku.name = "Haku Gihbli Tomesh";
        // haku.age = 6;
        // haku.sex = 'M';
        // haku.weight = 8.0;
        // haku.color = "Tuxedo";
        // haku.breed = "Domestic Short Hair";

        // System.out.println("Name: " + glitch.name + " age: " + glitch.age + " sex: " + glitch.sex 
        //     + " weight: " + glitch.weight + " color: " + glitch.color + " breed: " + glitch.breed);
        



        // String cat1Name = "Glitch";
        // String cat2Name = "Haku";
        // String cat3Name = "Genki";
        // String cat4Name = "Susu";
        // String cat5Name = "Pippin";

        // int cat1Age = 15;
        // int cat2Age = 6;
        // int cat3Age = 3;
        // int cat4Age = 2;
        // int cat5Age = 1;

        // double cat1Weight = 12.0;
        // double cat2Weight = 9.0;
        // double cat3Weight = 12.0;
        // double cat4Weight = 6.0;
        // double cat5Weight = 5.0; 

        // System.out.println(cat1Name + " : Age: " + cat1Age + " Weight: " + cat1Weight);
        // System.out.println(cat2Name + " : Age: " + cat2Age + " Weight: " + cat2Weight);
        // System.out.println(cat3Name + " : Age: " + cat3Age + " Weight: " + cat3Weight);
        // System.out.println(cat4Name + " : Age: " + cat4Age + " Weight: " + cat4Weight);
        // System.out.println(cat5Name + " : Age: " + cat5Age + " Weight: " + cat5Weight);


    }

    public static Student makeStudent(Object x){
        if(x instanceof Student){
            return (Student) x;
        }
        else{
            return new Student();
        }
    }

    public static void m(Object x){
        System.out.println(x.toString());
    }

    public static void displayObject(Object object){
        if(object instanceof Circle){
            System.out.println("Created on " + ((Circle)object).getDateCreated() + 
            ". Color is " + ((Circle)object).getColor());
            System.out.println("The circle area is " + ((Circle)object).getArea());
            System.out.println("The circle diameter is " + 2*((Circle)object).getRadius());
        }
        else if(object instanceof Rectangle){
            System.out.println("The rectangle area is " + ((Rectangle)object).getArea());
        }else{System.out.println(object.toString());}

    }

    public static void printCircle(Circle c){
        //c.setRadius(100);
        System.out.println("The area of the circle of radius " + 
            c.getRadius() + " is " + c.getArea()
        );
    }

    public static void add1(int a){
        a = a + 1;
        System.out.println(a);
    }

    public static void printAreas(Circle c, int times){
        System.out.println("Radius \t\tArea");
        while(times >=1){
            System.out.println(c.getRadius() + "\t\t" + c.getArea());
            c.setRadius(c.getRadius() + 1);
            times--;
        }
    }

    public static Circle[] createCircleArray(){
        Circle[] circleArray = new Circle[5];
        for(int i = 0; i < circleArray.length; i++){
            circleArray[i] = new Circle(Math.random()*100);
        }

        return circleArray;
    }

    public static Mailbox[] createMailboxArray(int n){
        Mailbox[] mailboxArray = new Mailbox[n];
        for(int i = 0; i < mailboxArray.length; i++){
            mailboxArray[i] = new Mailbox();
        }
        return mailboxArray;
    }

    public static void printCircleArray(Circle[] circleArray){
        for(int i = 0; i < circleArray.length; i++){
            System.out.println(circleArray[i] + " r: " + circleArray[i].getRadius());
        }
    }

    public static boolean equalArea(GeometricObject object1, GeometricObject object2){
        return object1.getArea() == object2.getArea();
    }
}
