public class larger {
    int Larger(int x, int y) {
        if (x > y) {
            return x;
        }
        return y;
    }

    void main(){
        IO.println(Larger(5, 10));
        IO.println(Larger(2, 1));
    }
}

