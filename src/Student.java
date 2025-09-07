public class Student {
    int ID;
    float Grade1,Grade2,Grade3;

    String Name=new String();


    public float Calculate_AVG(float Grade1,float Grade2,float Grade3)
    {
        float avg;
        avg=(Grade1+Grade2+Grade3)/3;
        return avg;
    }

    public boolean Ispassed(float avg)
    {
        if(avg>=50)
        {
            //System.out.println("congratulation");
            return true;
        }
        else
        {
            return false;
        }
    }

    public void Display_Info(float avg, boolean passed)
    {
        System.out.println("Student info : ");
        System.out.println("Student name : "+Name);
        System.out.println("Student Id : "+ID);
        System.out.println("Student 1st Grade : "+Grade1);
        System.out.println("Student 2nd Grade : "+Grade2);
        System.out.println("Student 3rd Grade : "+Grade3);
        System.out.println("Student avg_grade : "+avg);

        if(passed==true)
        {
            System.out.println("passed");
        }
        else {
            System.out.println("Failed");
        }

    }


}
