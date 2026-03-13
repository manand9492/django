import java.util.*;
class Sgpa{
public static  void main (String...args)
{
Scanner s=new Scanner(System.in);
String[]sub={"graphic","pps","java","chemistry","english","technical skills","ds"};
double credits[]={2,4,3,3,2,1.5,4};
int gp=-1;
double sgpa=0,sum=0;
String g;
for(int i=0;i<7;i++)
{
System.out.println("enter  "+sub[i]+" Subject grade");
g=s.next();
switch(g)
{
case "A+":gp=10;break;
case "A":gp=9;break;
case "B":gp=8;break;
case "C":gp=7;break;
case "D+":gp=6;break;
case "E" :gp=5;break;
default:System.out.println("enter a valid grade");
i=i-1;
break;	
sum=sum+credits[i];
}
if(gp==0)
System.out.println("Student failed in exam");
else
System.out.println(String.format("sgpa is:%.2f",sgpa/sum));
}
}