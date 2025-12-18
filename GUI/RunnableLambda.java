package GUI;
public class RunnableLambda {
    public static void main(String[] args) {
Runnable task = () ->
System.out.println("Running from LambdaExpression");
Thread thread = new Thread(task);
thread.start();
}
}

