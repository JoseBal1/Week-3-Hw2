import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class ArrayListUtils <T>{
    private ArrayList<T> list;
    private Predicate<T> predicate;
    public static <T> void swap(ArrayList<T> list, int index1, int index2){
        T temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    public static <T extends Comparable<T>> T findMax(ArrayList<T> list){
        T max = list.get(0);
        for(int i = 1; i < list.size(); i++){
            if(max.compareTo(list.get(i)) > 0){
                max = list.get(i);
            }
        }
        return max;
    }

    public static <T> ArrayList<T> filter(ArrayList<T> list, Predicate<T> condition){
        ArrayList<T> result = new ArrayList<>();
        for(T item : list){
            if(condition.test(item)){
                result.add(item);
            }
        }
        return result;
    }

    public static <T> void reverse(ArrayList<T> list){
        Collections.reverse(list);
    }

    public static <T> ArrayList<T> merge(ArrayList<T> list1, ArrayList<T> list2) {
        ArrayList<T> result = new ArrayList<>(list1);
        result.addAll(list2);
        return result;
    }

    //For Numbers
    public static <T extends Number> double sum(ArrayList<T> numbers){
        double sum = 0;
        for(T number : numbers){
            sum += number.doubleValue();
        }
        return sum;
    }

    public static <T extends Number> double average(ArrayList<T> numbers){
        double sum = 0;
        for(T number : numbers){
            sum += number.doubleValue();
        }
        return sum/numbers.size();
    }

    public static <T extends Number & Comparable<T>> ArrayList<T> filterAbove(ArrayList<T> numbers, T threshold){
        ArrayList<T> result = new ArrayList<>(numbers);
        for(T number : numbers){
            if(number.compareTo(threshold) > 0){
                result.add(number);
            }
        }
        return result;
    }

    //Wildcards
    public static double sumNumbers(ArrayList<? extends Number> numbers){
        double sum = 0;
        for(Number number : numbers){
            sum += number.doubleValue();
        }
        return sum;
    }
    public static void addNumbers(ArrayList<? super Integer> list){
        list.add(1);
        list.add(2);
        list.add(3);
    }
    public static void printList(ArrayList<?> list){
        for(Object item : list){
            System.out.println(item);
        }
    }

}
