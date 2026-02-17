class Task{
    String title;
    Task(String t){
	this.title=t;
    }
    void print(){
	System.out.println(title);
    }
}
/*
+----------------------+
|        Task          |
+----------------------+
| - title : String     |
+----------------------+
| + Task(t : String)   |
| + print() : void     |
+----------------------+

A Task object is a small container that stores one string (title) and has one behavior (print) to display that string. The constructor forces us to provide the title when creating the object.

Task t1 = new Task("Gym");
Task t2 = new Task("Homework");

t1.print();  // prints Gym
t2.print();  // prints Homework


	  */
