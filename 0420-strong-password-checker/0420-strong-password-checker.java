class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();
        boolean hasLower = false, hasUpper = false, hasDigit = false;
        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }
        int missingTypes = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);
        if (n < 6) return Math.max(6 - n, missingTypes);

        List<Integer> repeats = new ArrayList<>();
        int i = 2;
        while (i < n) {
            if (password.charAt(i) == password.charAt(i - 1) && password.charAt(i) == password.charAt(i - 2)) {
                int len = 2;
                while (i < n && password.charAt(i) == password.charAt(i - 1)) {
                    len++;
                    i++;
                }
                repeats.add(len);
            } else {
                i++;
            }
        }

        if (n <= 20) {
            int replace = 0;
            for (int len : repeats) replace += len / 3;
            return Math.max(replace, missingTypes);
        }

        int deleteCnt = n - 20, d = deleteCnt;
        for (int j = 0; j < repeats.size(); j++) {
            if (d > 0 && repeats.get(j) % 3 == 0) {
                repeats.set(j, repeats.get(j) - 1);
                d--;
            }
        }
        for (int j = 0; j < repeats.size(); j++) {
            if (d >= 2 && repeats.get(j) % 3 == 1) {
                repeats.set(j, repeats.get(j) - 2);
                d -= 2;
            }
        }
        int totalReplace = 0;
        for (int len : repeats) totalReplace += len / 3;
        totalReplace -= Math.min(totalReplace, d / 3);

        return deleteCnt + Math.max(totalReplace, missingTypes);
    }
}