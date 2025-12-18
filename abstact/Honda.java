package abstact;
class Honda extends bike {
    void run(){
        System.out.println("running safely ..");
    }
    
        @Override
    void stop() {
}
    public static void main(String[] args) {
        bike obj = new Honda ();
        obj.run();
    }


}
