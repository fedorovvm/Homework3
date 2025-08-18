public class Main {
    public static void main(String[] args) {
        //Задание 1 и 2
        int a=-159;
        byte b=67;
        short c=27897;
        long d=987678965549L;
        float e=2.786f;
        double f=27.12;
        System.out.printf ( "Значение переменной a с типом int равно " + a+ ".%n" +
                            "Значение переменной b с типом byte равно " + b + ".%n"+
                            "Значение переменной c с типом short равно " + c + ".%n"+
                            "Значение переменной d с типом long равно " + d + ".%n"+
                            "Значение переменной e с типом float равно " + e + ".%n"+
                            "Значение переменной f с типом float равно " + f + ".%n");
        //Задание 3
        byte studentLP=23;
        byte studentAS=27;
        byte studentEA=30;
        int totalSheetPaper=480;
        int sheetPaper1Student=totalSheetPaper/(studentLP+studentAS+studentEA);
        System.out.printf ("На каждого ученика рассчитано " + sheetPaper1Student + " листов бумаги.%n");
        //Задание 4
        byte numberBottles=16;
        byte timeMin=2;
        int efficiencyPer1Min=numberBottles/timeMin;
        byte time1=20;
        int efficiency1=efficiencyPer1Min*time1;
        int time2=24*60;
        int efficiency2=efficiencyPer1Min*time2;
        int time3=3*24*60;
        int efficiency3=efficiencyPer1Min*time3;
        int time4=31*3*24*60;
        int efficiency4=efficiencyPer1Min*time4;
        System.out.printf ("За " + time1 + " минут машина произвела " +efficiency1+ " бутылок.%n" +
                "За " + time2 + " минут машина произвела " +efficiency2+ " бутылок.%n" +
                "За " + time3 + " минут машина произвела " +efficiency3+ " бутылок.%n" +
                "За " + time4 + " минут машина произвела " +efficiency4+ " бутылок.%n");
        // Задание 5
        byte totalPaintCan=120;
        int classRooms=totalPaintCan/(4+2);
        int whitePaintCan=classRooms*2;
        int brownPaintCan=classRooms*4;
        System.out.printf ("В школе, где "+classRooms+" классов, нужно "+whitePaintCan+" банок белой краски и "+
                brownPaintCan+" банок коричневой краски.%n");
        //Задание 6
        byte bananas=5;
        byte weight1Bananas=80;
        short milk=200;
        float weight1Milk=1.05f;
        byte iceCreams=2;
        byte weight1IceCream=100;
        byte eggs=4;
        byte weight1Egg=70;
        float totalWeightG=(bananas*weight1Bananas)+(milk*weight1Milk)+(iceCreams*weight1IceCream)+(eggs*weight1Egg);
        float totalWeightKG=totalWeightG/1000;
        System.out.printf ("Вес спортзавтрака в граммах "+totalWeightG+". Вес спортзавтрака в килограммах "
                +totalWeightKG+".%n");
        //Задание 7
        short totalWeight=7000;
        short lossWeight1=250;
        short lossWeight2=500;
        int numberDays1=totalWeight/lossWeight1;
        int numberDays2=totalWeight/lossWeight2;
        int numberDays3=(numberDays1+numberDays2)/2;
        System.out.printf ("При потере "+lossWeight1+" грамм в день потребуется "+numberDays1+ " дней.%n"+
                        "При потере "+lossWeight2+" грамм в день потребуется "+numberDays2+ " дней.%n"+
                "В среднем потребуется "+numberDays3+ " день.%n");
        //Задание 8
        int salaryM=67760;
        int salaryD=83690;
        int salaryK=76230;
        double deltaM1=salaryM*0.1;
        double deltaD1=salaryD*0.1;
        double deltaK1=salaryK*0.1;
        double newSalaryM1=salaryM+deltaM1;
        double newSalaryD1=salaryD+deltaD1;
        double newSalaryK1=salaryK+deltaK1;
        double deltaM12=12*deltaM1;
        double deltaD12=12*deltaD1;
        double deltaK12=12*deltaK1;
        System.out.printf ("Маша теперь получает "+ newSalaryM1 +" рублей. Годовой доход вырос на "+deltaM12+" рублей.%n"+
                "Денис теперь получает "+ newSalaryD1 +" рублей. Годовой доход вырос на "+deltaD12+" рублей.%n"+
                "Кристина теперь получает "+ newSalaryK1 +" рублей. Годовой доход вырос на "+deltaK12+" рублей.%n");
            }
    }