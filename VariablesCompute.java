package Lessons.unclassified;

public class VariablesCompute {
    public static void main(String[]args){
        //double radius=1.0;
        //double area=radius*radius*3.14159;
        //System.out.println("The area is "+area+" for radius "+radius);


        //float radius=(float)1.0; //float is not recognize by java. it must be casted by casting operator
        float radius=1.0F;
        //float area=radius*radius*(float)3.14159; // 3.14159 is double, must convert to float
        float area=radius*radius*3.14159F;
        System.out.println("The area is "+area+" for radius "+radius);
    }
}
