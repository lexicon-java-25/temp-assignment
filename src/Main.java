import java.util.*;

public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        double[] weeklyTemp = new double[7];
        String[] weekDays = {"Mon", "Tue", "Wens", "Thur", "Fri", "Sat", "Sun"};


        double avgTemp = 0.0;
        double allTemp = 0.0;
        for (int i = 0; i < 7; i++)
        {
            System.out.printf("Write the temp for the day %s \n", weekDays[i]);
            double temp = scanner.nextDouble();
            weeklyTemp[i] = temp;
            allTemp += temp;
        }
        avgTemp = allTemp / 7;
        System.out.printf("The average temprature this week is: %.2f%n", avgTemp);

        double highestTemp = weeklyTemp[0];
        int highestDay = 0;

        for (int i = 1; i < weeklyTemp.length; i++)
        {
            if (weeklyTemp[i] > highestTemp)
            {
                highestTemp = weeklyTemp[i];
                highestDay = i;
            }
        }

        double lowestTemp = weeklyTemp[0];
        int lowestDay = 0;

        for (int i = 1; i < weeklyTemp.length; i++)
        {
            if (weeklyTemp[i] < lowestTemp)
            {
                lowestTemp = weeklyTemp[i];
                lowestDay = i;
            }
        }

        System.out.printf("Highest day is %s and highest temp is %.2f%n", weekDays[highestDay], highestTemp);

        System.out.printf("Lowest day is %s and lowest temp is %.2f%n", weekDays[lowestDay], lowestTemp);

        int daysOver20 = 0;
        for (double temp : weeklyTemp)
        {
            System.out.printf("Temperatures are %.2f%n", temp);

            if (temp >= 20)
            {
                daysOver20++;
            }
        }
        System.out.printf("Days where temp is hot and nice over 20 is %s %n", daysOver20);
        

    }


}