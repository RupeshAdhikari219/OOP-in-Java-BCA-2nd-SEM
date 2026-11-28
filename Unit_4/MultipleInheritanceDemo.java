package Unit_4;

// Q. Write a Java program to demonstrate multiple inheritance using interfaces.

interface CameraDevice {
    void takePhoto();
}

interface MusicPlayerDevice {
    void playMusic();
}

class SmartphoneDemo implements CameraDevice, MusicPlayerDevice {

    public void takePhoto() {
        System.out.println("Taking Photo");
    }

    public void playMusic() {
        System.out.println("Playing Music");
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {

        SmartphoneDemo obj = new SmartphoneDemo();

        obj.takePhoto();
        obj.playMusic();
    }
}