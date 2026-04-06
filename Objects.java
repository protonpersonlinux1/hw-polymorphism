abstract class wonders {
    abstract void showWonder();
    
    public void wonder(){
        System.out.println("wonder");
    }
}

class TajMahal extends wonders{
    void showWonder(){
        System.out.println("taj mahal");
        System.out.println("india");
    }
}

class Pyramid extends wonders {
    void showWonder(){
        System.out.println("pyrmid");
        System.out.println("egypt");
    }
}

class brazilStatue extends wonders {
    void showWonder(){
        System.out.println("hi");
        System.out.println("brazil");
    }
}

class liberty extends wonders{
    void showWonder(){
        System.out.println("stattue of liberty");
        System.out.println("america");
    }
}

class wall extends wonders{
    void showWonder(){
        System.out.println("wall china");
        System.out.println("china");
    }
}

class machu extends wonders {
    void showWonder(){
        System.out.println("machu pichu");
        System.out.println("peru");
    }
}

class kremlin extends wonders {
    void showWonder(){
        System.out.println("kremlin (this is not a wonder)");
        System.out.println("russia");
    }
}

public class Objects {
    public static void main(String[] args){
        wonders obj = new TajMahal();
        wonders obj1 = new Pyramid();
        wonders obj2 = new brazilStatue();
        wonders obj3 = new liberty();
        wonders obj4 = new wall();
        wonders obj5 = new machu();
        wonders obj6 = new kremlin();
        
        obj.showWonder();
        obj1.showWonder();
        obj2.showWonder();
        obj3.showWonder();
        obj4.showWonder();
        obj5.showWonder();
        obj6.showWonder();
    }
}
