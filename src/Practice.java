import java.util.*;

public class Practice {
    /**
     * Returns the difference between the largest and smallest integer in an array.
     * 
     * @param nums a non-empty, non-null array of numbers
     * @return the difference between the largest and smallest number
     */
    public static int maxDiff(int[] nums) {
        int min = nums[0];
        int max = nums[0];

        for(int num : nums) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }

        return max - min;
    }

    // TODO: Implement the other methods from the study guide AND tests for each one

    // For each method you are only required to implement it for one of the data
    // structures. But use a different data structure for each method. For example,
    // do maxDiff with an array, the next question with a Set, etc.

    // Find the longest word that starts with a specific character in an ArrayList
    public static String longestWord(List<String> list, char letter) {
        String longestWord = null;
        List<String> validStrings = new ArrayList<>();
        for(String s : list) {
            if(s.charAt(0) == letter) {
                validStrings.add(s);
            }
        }

        if(!validStrings.isEmpty()) {
            longestWord = validStrings.get(0);
            for(String s : validStrings) {
            if(s.length() > longestWord.length()) {
                longestWord = s;
            }
        }
        }

        return longestWord;
    }

    // Count how many words are longer than n characters and shorter than m characters in a Set
    public static int countWords(int n, int m, Set<String> set) {
        int result = 0;

        if(set.isEmpty()) {
            return 0;
        }

        for(String s : set) {
            int wordLenghth = s.length();
            if(wordLenghth > n && wordLenghth < m) {
                result++;
            }
        }

        return result;
    }

    // Find the difference between the how many odd and even numbers there are in the values of a HashMap
    public static int differenceOddEven(Map<Integer, Integer> map) {
        int evenCount = 0;
        int oddCount = 0;

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int value = entry.getValue();
            if(value % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        return oddCount - evenCount;
    }

    // Find the second-largest number in the keys of a HashMap
    public static int secondLargest(Map<Integer, Integer> map) {
        List<Integer> list = new ArrayList<>();

        if(map.size() < 2)  {
            throw new NullPointerException("Map must have 2 or more entries.");
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            list.add(key);
        }
        Collections.sort(list);

        return list.get(list.size() - 2);
    }
}