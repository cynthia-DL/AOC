package y2023;

import all.AbstractGrid;
import all.Utils;

import java.math.BigInteger;
import java.util.List;
import java.util.Objects;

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

interface Tiltable {
    void tilts(Platform platform);
}

class Platform extends AbstractGrid<Rock> implements Cloneable {
    Platform(int height, int width) {
        super(height, width);
    }

    @Override
    public Platform clone() {
        Platform copy = new Platform(height(), width());

        for (int i = 0; i < height(); i++) {
            for (int j = 0; j < width(); j++) {
                if (get(i, j) != null) {
                    copy.set(i, j, get(i, j));
                }
            }
        }

        return copy;
    }

    enum Direction implements Tiltable{
        NORTH(-1, 0) {
            @Override
            public void tilts(Platform platform){
                for (var line = 0; line < platform.height(); line++){
                    for (var column = 0; column < platform.width(); column++){
                        Rock rock = platform.get(line, column);
                        if (rock instanceof RoundRock){
                            platform.moveRock(line, column, this);
                        }
                    }
                }
            }
        },
        WEST(0, -1){
            @Override
            public void tilts(Platform platform){
                for (var column = 0; column < platform.width(); column++){
                for (var line = 0; line < platform.height(); line++){
                        Rock rock = platform.get(line, column);
                        if (rock instanceof RoundRock){
                            platform.moveRock(line, column, this);
                        }
                    }
                }
            }
        },
        SOUTH(1, 0){
            @Override
            public void tilts(Platform platform){
                for (var line = platform.height()-1; line >= 0; line--){
                    for (var column = 0; column < platform.width(); column++){
                        Rock rock = platform.get(line, column);
                        if (rock instanceof RoundRock){
                            platform.moveRock(line, column, this);
                        }
                    }
                }
            }
        },
        EAST(0, 1){
            @Override
            public void tilts(Platform platform){
                for (var column = platform.width()-1; column >= 0; column--){
                    for (var line = platform.height()-1; line >= 0; line--){

                        Rock rock = platform.get(line, column);
                        if (rock instanceof RoundRock){
                            platform.moveRock(line, column, this);
                        }
                    }
                }
            }
        };

        private final int movementLine;
        private final int movementColumn;

        Direction(int movementLine, int movementColumn){
            this.movementLine = movementLine;
            this.movementColumn = movementColumn;
        }

        public Direction next(){
            return switch (this){
                case NORTH -> WEST;
                case WEST -> SOUTH;
                case SOUTH -> EAST;
                case EAST -> NORTH;
                default -> throw new IllegalStateException();
            };
        }

    }

    public boolean equals(Objects other){
        return this.toString().equals(other.toString());
    }

    static Platform fromList(List<String> list){
        int height = list.size();
        int width = list.get(0).length();
        var plateform = new Platform(height, width);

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

    private void moveRock(int line, int column, Direction direction){
        int currentLine = line;
        int currentColumn = column;
        int targetLine = line + direction.movementLine;
        int targetColumn = column + direction.movementColumn;
        while (isFree(targetLine, targetColumn)){
            set(targetLine, targetColumn, get(currentLine, currentColumn));
            empty(currentLine, currentColumn);
            currentLine+=direction.movementLine;
            targetLine+=direction.movementLine;
            currentColumn+= direction.movementColumn;
            targetColumn+= direction.movementColumn;
        }
    }

    public void move(long cycles){
        Direction direction = Direction.NORTH;
        long totalRotation = cycles*4;
        Platform clone = this.clone();
        for (long current = 0; current < totalRotation; current++){
            direction.tilts(this);

            if(current%80000 == 0){
                System.out.println((current*100)/totalRotation+"%, current = "+current);
                if (this.equals(clone)) return;
                clone = this.clone();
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
        var platform = Platform.fromList(Utils.listFromDemoFile());
        //var platform = Platform.fromList(Utils.listForDay(2023, 14));
        System.out.println(platform);
        System.out.println("__________________");
        platform.move(1000000000L);
        System.out.println(platform);
        System.out.println(platform.weight());
    }
}
