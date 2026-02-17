class Task{
    String title;
    Task(String t){
	this.title=t;
    }
    public String getTitle(){
	return title;
    }
}

/*
     for API returning JSON, Spring typically needs:
         1. the field to be accessible (usually private)
	 2. a getter so it can convert to JSON cleanly

 */



