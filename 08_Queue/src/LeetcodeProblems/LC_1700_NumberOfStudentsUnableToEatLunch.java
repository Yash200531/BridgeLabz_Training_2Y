import java.util.*;
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] count = new int[2];
        for (int s : students) count[s]++;
        for (int sandwich : sandwiches) {
            if (count[sandwich] == 0) return count[1 - sandwich];
            count[sandwich]--;
        }
        return 0;
    }
}
