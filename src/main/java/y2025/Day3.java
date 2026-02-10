package y2025;

import all.Utils;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

public class Day3 {

    static BigInteger getGreaterNumberWith2Digits(String line){
        BigInteger biggest = BigInteger.ZERO;
        for (int i = 0; i < line.length(); i++){
            for (int j = i+1; j < line.length(); j++){
                String s = String.valueOf(line.charAt(i))+String.valueOf(line.charAt(j));
                BigInteger contestent = new BigInteger(s);

                if (contestent.compareTo(biggest) > 0) {
                    biggest = contestent;
                }
            }
        }
        return new BigInteger(biggest.toString());
    }

    static BigInteger process1(List<String> inputs){
        BigInteger voltage = BigInteger.ZERO;

        for (var line : inputs){
            voltage = voltage.add(getGreaterNumberWith2Digits(line));
        }

        return voltage;
    }

    static BigInteger getGreaterNumberWith12Digits(String line){
        var array = line.chars()
                .mapToObj(c -> (char) c)
                .mapToInt(i -> Integer.parseInt(String.valueOf(i)))
                .sorted()
                .mapToObj(Integer::valueOf)
                .toArray();

        System.out.println(Arrays.deepToString(array));

        return BigInteger.ZERO;
    }

    static BigInteger process2(List<String> inputs) {
        for (var line : inputs){
            getGreaterNumberWith12Digits(line);
        }

        return BigInteger.ZERO;
    }

    public static void main(String[] args) {
        List<String> inputs = Utils.listFromDemoFile();
        //List<String> inputs = Utils.listForDay(2025, 3);

        //System.out.println("process1(inputs) = " + process1(inputs));
        System.out.println("process2(inputs) = " + process2(inputs));


    }
}
