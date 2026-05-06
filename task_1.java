@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);
    
    	assertEquals("Должно возвращать true, если возраст больше 18", true, isAdult); 
}
