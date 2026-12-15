public class Helloworld {

    public String getMessage() {
        return "Hello world from Maven and Jenkins pipeline build------!";
    }
    public static void main(String[] args) {
        Helloworld app = new Helloworld();
        System.out.println(app.getMessage());
    }
}