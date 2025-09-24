 Class TooYoungException {
    public TOOYoungException(String message){
        super(message);
    }
    
}
Class tooOldexception extends RuntimeException{
    public tooOldexception(String message)
    super(message);
} 

public class BootcampEnrollment{
    public static void enroll(String name,int age) throws tooyoungExceptiion
    if(age<15){
        throw new TooYoungException("Sorry " +name +", you");
    }
}
