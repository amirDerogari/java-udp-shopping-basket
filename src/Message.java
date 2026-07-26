import java.io.*;
public class Message implements Serializable {

    private String objectName;
    private String methodeName;
    private Object[] parameters;


    public Message(String objectName, String methodeName, Object[] parameters){
        this.objectName = objectName;
        this.methodeName = methodeName;
        this.parameters = parameters;
    }

    public String getObjectName(){
        return objectName;
    }

    public String getMethodName(){
        return methodeName;
    }

    public Object[] getParameters(){
        return parameters;
    }

}
