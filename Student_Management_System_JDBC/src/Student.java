public class Student{
	private int id;
	private String name;
	private int age;
	private int marks;
	
	public Student(int id , String name ,int age,int marks ) {
		this.id=id;
		this.name=name;
		this.age=age;
		this.marks=marks;
	}
	public int getid(){
		return id;
		
	}
	public String getname() {
		return name;
	}
	public int getage() {
		return age;
		
	}
	public int getmarks() {
		return marks;
	}
	public void setid(int id) {
		this.id=id;
	}
	public void setname(String name) {
		this.name=name;
	}
	public void setage(int age) {
		this.age=age;
	}
	public void setmarks(int marks) {
		this.marks = marks;
	}
    public void display() {
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Marks : " + marks);
    }

	
	
	

	
}