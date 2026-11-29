public class Main {
   public static void main(String args[]){
    StudentDAO st=new StudentDAO();
    Student s1=new Student(101,"abc",19,"CSD","aaa@gmail.com");
    st.insertstudent(s1);
    st.displayStudents();
   } 
}
