package labxx.sict.must.edu.mn;

public class Division {
    /**
     * Хоёр тоог хуваана. Хэрэв хуваагч тэг бол алдаа үүсгэнэ.
     * @param a - Хуваагдагч
     * @param b - Хуваагч
     * @return Хуваалтын үр дүн
     */
    public double divide(double a, double b) {
        // Энэ бол JaCoCo Branch Coverage-ийг шаардах эхний branch
        if (b == 0) {
            throw new IllegalArgumentException("Тэгээр хуваах боломжгүй");
        }
        // Энэ бол JaCoCo Branch Coverage-ийг шаардах хоёр дахь branch
        return a / b;
    }
}