public class PasswordChecker {
    private int minLength;
    private int maxRepeats;

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException("Вы ввели недопустимое значение минимальной длины пароля!");
        }
        this.minLength = minLength;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats > 0) {
            this.maxRepeats = maxRepeats;
        } else {
            throw new IllegalArgumentException("Вы ввели недопустимое значение максимально допустимого количества повторений символа подряд!");
        }
    }

    public boolean verify(String password) {
        if (minLength == 0 || maxRepeats ==0) {
            throw new IllegalStateException("Значения максимальной длинны и количества повторений не указаны!");
        }
        if (password.length() < minLength) {
            return false;
        }
        String[] split = password.split("");
        int count = 0;

        for (int i = 0; i < split.length - 1; i++) {
            if (count <= maxRepeats) {
                if (split[i].equals(split[i + 1])) {
                    count++;
                } else {
                    count = 0;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
