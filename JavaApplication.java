class JavaApplication{
	public static void execute(){
		Student s=new Student();
		
		//Indirect read operation - safe
		System.out.println(s.getId());
		System.out.println(s.getName());
		
		//Indirect write operation - safe
		s.setId(1);
		s.setName("Raj");
		//Indirect read operation - safe
		System.out.println(s.getId());
		System.out.println(s.getName());
		
		System.out.println();
		
		Employee e=new Employee();
		e.setId(12);
		e.setSalary(25000);
		e.setName("Shantanu");
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		System.out.println(e.getSalary());
		
		

	}
}