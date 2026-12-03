//by using clonning process
class Demo4 implements Cloneable { 
    int a, b; 

    void display() { 
        System.out.println("a=" + a + " b=" + b); 
    } 

    // Added missing parentheses () and corrected the type cast
    @Override
    protected Demo4 clone() { 
        Demo4 d1 = null; 
        try { 
            d1 = (Demo4) super.clone(); // Changed (Demo) to (Demo4)
        } catch (CloneNotSupportedException e) { 
            System.out.println(e); 
        } 
        return d1; 
    }
}

class MainClass4 { 
    public static void main(String[] args) { 
        Demo4 d1 = new Demo4(); 
        d1.a = 100; 
        d1.b = 200; 
        
        Demo4 d2 = d1.clone(); 
        
        d1.display(); 
        d2.display(); 
        
        // This will print false because d1 and d2 point to two different objects in memory
        System.out.println(d1 == d2); 
    }
}