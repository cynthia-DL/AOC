package y2023;

import all.AbstractGrid;
import all.Utils;

import java.math.BigInteger;
import java.util.List;

abstract class Rock {

}

class RoundRock extends Rock {
    @Override
    public String toString() {
        return "O";
    }
}

class CubicRock extends Rock {
    @Override
    public String toString() {
        return "#";
    }
}

class Plateform extends AbstractGrid<Rock> {
    Plateform(int height, int width) {
        super(height, width);
    }

    static Plateform fromList(List<String> list){
        int height = list.size();
        int width = list.get(0).length();
        var plateform = new Plateform(height, width);

        for (int i = 0; i < height; i++){
            var line = list.get(i);
            for (int j = 0; j < width; j++){
                switch (line.charAt(j)){
                    case '#': plateform.set(i, j, new CubicRock()); break;
                    case 'O': plateform.set(i, j, new RoundRock()); break;
                    default:  break;
                }
            }
        }

        return plateform;
    }

    private boolean isFree(int line, int column){
        return isValid(line, column) && get(line, column) == null;
    }

    private void moveRock(int line, int column){
        for (int current = line, target = line-1; isFree(target, column); current--, target--){
            set(target, column, get(current, column));
            empty(current, column);
        }
    }

    public void move(){
        for (var line = 0; line <height(); line++){
            for (var column = 0; column < width(); column++){
                Rock rock = get(line, column);
                if (rock instanceof RoundRock){
                    moveRock(line, column);
                }
            }
        }
    }

    public BigInteger weight(){
        BigInteger weight = BigInteger.ZERO;
        for (int i = 0; i < height(); i++){
            long rocks = internal().get(i).stream().filter(e -> e instanceof RoundRock).count();
            weight = weight.add(new BigInteger(String.valueOf((height() - i) * rocks)));
        }
        return weight;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < height(); i++){
            for (int j = 0; j < width(); j++){
                var str = get(i, j);
                sb.append(str == null ? "." : str);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

public class Day14 {
    public static void main(String[] args) {
        //var plateform = Plateform.fromList(Utils.listFromDemoFile());
        var plateform = Plateform.fromList(Utils.listForDay(2023, 14));
        System.out.println(plateform);
        System.out.println("__________________");
        plateform.move();
        System.out.println(plateform);
        System.out.println(plateform.weight());
    }
}
