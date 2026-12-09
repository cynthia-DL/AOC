package y2023;

import all.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

record SpringLine(String line, ArrayList<Long> damagedClusters) {
    private static ArrayList<Long> damagedClusters(String input){
        return new ArrayList<>( Arrays.stream(input.split(",")).mapToLong(Long::parseLong).boxed().toList());
    }

    static SpringLine unfold(String string){
        var array = string.split(" ");
        var clusterString = IntStream.range(0, 5)
                .mapToObj(i -> array[1])
                .collect(Collectors.joining(","));
        String line = IntStream
                .range(0, 5)
                .mapToObj(i -> array[0])
                .collect(Collectors.joining("?"));

        ArrayList<Long> damagedClusters = new ArrayList<>(damagedClusters(clusterString));

        return new SpringLine(line, damagedClusters);
    }

    static SpringLine fromString(String string) {
        var array = string.split(" ");

        return new SpringLine(array[0], damagedClusters(array[1]));
    }

    long possibilities() {
        long possibilities = 0;
        long nbQuestionMarks = line.replaceAll("\\.", "").replace("#", "").length();

        for (long i = 0; i < Math.pow(2, nbQuestionMarks); i++) {
            long pos = 0;
            String tmp = line;
            for (long j = 0; j < line.length(); j++) {
                if (line.charAt((int) j) == '?') {
                    var p1 = tmp.substring(0, (int) (j));
                    var p2 = tmp.substring((int) j + 1, line.length());

                    long mask = 1L << (long) pos;
                    char thisChar = ((i & mask)) != 0 ? '#' : '.';

                    tmp = p1 + thisChar + p2;
                    pos++;
                }
            }

            //System.out.println("tmp = " + tmp);
            while (tmp.contains("..")) {
                tmp = tmp.replaceAll("\\.\\.", ".");
            }

            if (tmp.startsWith(".")) tmp = tmp.substring(1);

            var array = tmp.split("\\.");

            if (array.length != damagedClusters.size())
                continue;

            boolean flag = true;
            for (int k = 0; k < damagedClusters.size() && flag; k++) {
                if (array[k].length() != damagedClusters.get(k)) {
                    flag = false;
                }
            }

            possibilities += flag ? 1 : 0;


        }

        return possibilities;
    }
}

public class Day12 {
    public static void main(String[] args) {
        var lines = Utils.listFromDemoFile();
        //var lines = Utils.listFromFile("inputs/y2023/day12_input.txt");


        var result_p1 = lines.stream()
                .map(SpringLine::fromString)
                .mapToLong(SpringLine::possibilities)
                //.peek(System.out::println)
                .sum();

        System.out.println("result_p1 = " + result_p1);

        var result_p2 = lines.stream()
                .map(SpringLine::unfold)
                .peek(System.out::println)
                .mapToLong(SpringLine::possibilities)
                .sum();

        System.out.println("result_p2 = " + result_p2);

    }
}
