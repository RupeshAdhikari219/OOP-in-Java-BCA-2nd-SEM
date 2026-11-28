package Unit_4;

// Q. Write a Java program to demonstrate multiple inheritance using interfaces.

interface CameraInterface {
    void takePhoto();
}

interface MusicInterface {
    void playMusic();
}

class SmartphoneInterfaceDemo implements CameraInterface, MusicInterface {

    public void takePhoto() {
        System.out.println("Taking Photo");
    }

    public void playMusic() {
        System.out.println("Playing Music");
    }
}

public class InterfaceMultipleInheritance {
    public static void main(String[] args) {

        SmartphoneInterfaceDemo phone = new SmartphoneInterfaceDemo();

        phone.takePhoto();
        phone.playMusic();
    }
}