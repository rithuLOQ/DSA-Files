package OOPS.interfaces.car;

interface vehicle{
    void seating();
    int charges();
}

class sedan implements vehicle{
    @Override
    public void seating(){
        System.out.println("This can accomodate 4 members.");
    }

    @Override
    public int charges(){
        return 100;
    }

}

class hatchBack implements vehicle{
    @Override
    public void seating(){
        System.out.println("This can accomodate 4 members.");
    }

    @Override
    public int charges(){
        return 50;
    }

}

class muv implements vehicle{
    @Override
    public void seating(){
        System.out.println("This can accomodate 6 members.");
    }

    @Override
    public int charges(){
        return 150;
    }

    //If you try to access this in the travel agent clash it won't because it's not present in the interface the vehicle
    //We will create the object reference to the vehicle with the type of the Subclass which is Hatchback MUV and sedan
    //So we can't access this which is present in Muv
    public void offroad(){
        System.out.println("Supports offroad");
    }
}

abstract class travelAgent{
    vehicle createJourney(){
        return new hatchBack();
    }

    public void details(){
        vehicle selected = createJourney();
        selected.seating();
        System.out.println("Charges for 10KM : " + selected.charges() + " $.");
    }
}

class cityTaxi extends travelAgent{
    @Override
    public vehicle createJourney(){
        return new hatchBack();
    }
}

class officeTaxi extends travelAgent{
    @Override
    public vehicle createJourney(){
        return new sedan();
    }
}

class longTaxi extends travelAgent{
    @Override
    public vehicle createJourney(){
        return new muv();
    }
}

public class finalMain {
    public static void main(String[] args) {
        System.out.println("For Hatchback");
        travelAgent hatch = new cityTaxi();
        hatch.details();
        System.out.println();

        System.out.println("For Sedan");
        travelAgent sedan = new officeTaxi();
        sedan.details();
        System.out.println();

        System.out.println("For MUV");
        travelAgent MUV = new longTaxi();
        MUV.details();
        System.out.println();
    }
}
