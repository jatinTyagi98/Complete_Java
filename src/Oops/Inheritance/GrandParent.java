package Oops.Inheritance;

public class GrandParent {
    private String skinTone;
    private String name;
    private int avgHeight;
    private int age;
    private boolean hasSuperPowers;

    public GrandParent(String name){
        this.name = name;
        System.out.println("My name is:" + this.name);
        hasSuperPowers = false;
        System.out.println("Granparent Constructor Called");
    }

    public String getSkinTone() {
        return skinTone;
    }

    public void setSkinTone(String skinTone) {
        this.skinTone = skinTone;
    }

    public String getName() {
        System.out.println(name);
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAvgHeight() {
        return avgHeight;
    }

    public void setAvgHeight(int avgHeight) {
        this.avgHeight = avgHeight;
    }

    public boolean isHasSuperPowers() {
        return hasSuperPowers;
    }

    public void setHasSuperPowers(boolean hasSuperPowers) {
        this.hasSuperPowers = hasSuperPowers;
    }
}
