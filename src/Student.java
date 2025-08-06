public class Student {
	
	 private int ID;
	 private String Name;
	 private double marks;
	
	 public Student(int ID,String Name,double marks) {
		 this.ID=ID;
		 this.Name=Name;
		 this.marks=marks;
	 }
	public int getID() {
		return ID;
	}


	public void setID(int iD) {
		ID = iD;
	}


	public String getName() {
		return Name;
	}


	public void setName(String name) {
		Name = name;
	}


	public double getMarks() {
		return marks;
	}


	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	public String toString() {
        return "Student{ID = "+ID+", Name = "+Name+", Marks = "+marks+"}";
	}
}

