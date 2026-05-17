package PackageVideo.Singleton;

public class singleTon {
    private singleTon(){

    }
    private static singleTon Instance;
    static singleTon getInstance(){
        //The instance is created first time where the Instance in "private singleTon Instance;" is null.
        if (Instance == null){
            Instance=new singleTon();
        }
        //After first instance point to an object, the remain will also point to the same object
        return Instance;
    }
}
