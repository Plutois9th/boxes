import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BoxParameters {

    public static class Box {
        private final int width;
        private final int height;
        private final int depth;

        public Box(int width, int height, int depth) {
            this.width = width;
            this.height = height;
            this.depth = depth;
        }

        public int getWidth() {
            return width;
        }

        @Override
        public String toString() {
            return "Коробка(" +
                    "ширина=" + width +
                    ", высота=" + height +
                    ", глубина=" + depth +
                    ')';


        }


        public static List<Box> CheckWidth(List<Box> CheckBoxes) {
            List<Box> bigBoxes = new ArrayList<>();
            Iterator<Box> iterator = CheckBoxes.iterator();

            while (iterator.hasNext()) {
                Box currentBox = iterator.next();
                if (currentBox.getWidth() > 30) {
                    bigBoxes.add(currentBox);
                    iterator.remove();
                }
            }

            return bigBoxes;
        }


        public static void main(String[] args) {

            List<Box> allBoxParameters = new ArrayList<>();
            allBoxParameters.add(new Box(15, 18, 12));
            allBoxParameters.add(new Box(31, 43, 78));
            allBoxParameters.add(new Box(30, 35, 15));
            allBoxParameters.add(new Box(53, 10, 10));

            System.out.println("Исходная коллекция: " + allBoxParameters);


            List<Box> BigBoxParameters = CheckWidth(allBoxParameters);

            System.out.println("Коллекция коробок шириной более 30 см: " + BigBoxParameters);
            System.out.println("Коллекция коробок шириной менее 30 см: " + allBoxParameters);
        }
    }
}
