class Solution {
    public void deleteMid(Stack<Integer> s) {

        int k = s.size() / 2;

        delete(s, k);
    }

    public void delete(Stack<Integer> s, int k) {

        if (k == 0) {
            s.pop();
            return;
        }

        int x = s.pop();

        delete(s, k - 1);

        s.push(x);
    }
}