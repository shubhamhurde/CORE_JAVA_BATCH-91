//Interface problem-2 in java

interface Sim {
    void startSim();
}

class JIOSim implements Sim {
    public void startSim() {
        System.out.println("Welcome to Jio network");
    }
}

class VISim implements Sim {
    public void startSim() {
        System.out.println("Welcome to VI network");
    }
}

class AIRTELSim implements Sim {
    public void startSim() {
        System.out.println("Welcome to Airtel network");
    }
}

class BSNLSim implements Sim {
    public void startSim() {
        System.out.println("Welcome to BSNL network");
    }
}

class RelianceMobile {
    private Sim r = new JIOSim();

    RelianceMobile() {
        startMobile();
        r.startSim();
    }

    private void startMobile() {
        System.out.println("WELCOME TO RELIANCE MOBILE");
    }
}

class MainClass2 {
    public static void main(String[] args) {
        new RelianceMobile();
    }
}
