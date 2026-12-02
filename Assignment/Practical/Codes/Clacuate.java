public class Clacuate{
    public static void main(String[] args){
        int sub1Mark = 90;
        int sub2Mark = 80;
        int sub3Mark =  50;
        int sub4Mark = 40;
        int sub5Mark =  70;

        int TotalMarks = sub1Mark + sub2Mark + sub3Mark + sub4Mark + sub5Mark;
        int Percentage = (TotalMarks * 100 ) / 500;
        int AvgMark = TotalMarks / 5;

        System.out.println("Total Marks : "+ TotalMarks);
        System.out.println("Percentage : "+Percentage + "%");
        System.out.println("Avg marks is :"+ AvgMark);
    }
}