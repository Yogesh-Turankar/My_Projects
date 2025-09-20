package constructor;

public class Employee {	//This program will eplain why we use constructor
	
	String name;		//declared string for employee name
	int emp_id;			//declared integer for employee ID
	
	Employee(String name1, int emp_id1){	//Creating parameterized constructor
		this.name=name1;					//Parameters of constructors stored in variables.
		this.emp_id=emp_id1;
		System.out.println(name+emp_id);
	}

	public static void main(String[] args) {
		//Employee e1=new Employee();		//Object created, variables name & emp_id will occupy memory in object e1, there values will be "null & 0". 
		//Employee e2=new Employee();		//2nd object created, variables name & emp_id will occupy memory in object e2, there values will be "null & 0".
											//Here every object is getting same values and this is not good programming.
		
		//e1.name="Yogesh";				//We have initialized the value of object here by providing values to variables.
		//e1.emp_id=10;					//But if we have 1000 values then we have to write 2000 extra lines which is not good approach.
		//e2.name="abc";
		//e2.emp_id=11;
		
		Employee e3=new Employee("Yogesh",10);	//Here we have created object and directly passed the parameters to constructor.
		Employee e4=new Employee("Satish",11);	//This approach will save time & program lines.
	}

}
