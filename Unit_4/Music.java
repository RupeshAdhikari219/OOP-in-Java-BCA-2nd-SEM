// Program to demonstrate multiple inheritance using interfaces:
package Unit_4;

interface Camera {
    void takePhoto();
}
interface musicPlayer {
    void playMusic();
}
class Smartphone implements Camera,musicPlayer {
    public void takePhoto(){
        System.out.println("Taking Photo");
    }
    public void playMusic(){
        System.out.println("Playing Music");
    }
}
class Music {
    public static void main(String[] args){
    Smartphone s = new Smartphone();
    s.takePhoto();
    s.playMusic();
    }
}