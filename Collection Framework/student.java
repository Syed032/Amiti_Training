public class student implements Comparable<student>{
    Integer id;
    String name;
    String address;
    Double marks;

    public student(Integer id, String name, String address, Double marks) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "student [id=" + id + ", name=" + name + ", address=" + address + ", marks=" + marks + "]";
    }

    @Override
    public int compareTo(student o) {
        return this.id.compareTo(o.id);
    }

    
}


