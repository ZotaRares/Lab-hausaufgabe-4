public class Tastaura_USB {
    public static int cheapestKeyboard(int[] keyboards){
        int min = Integer.MAX_VALUE;
        for(int keyboard : keyboards){
            if(keyboard < min){
                min = keyboard;
            }
        }
        return min;
    }

    public static int expensiveAll(int[] keyboards, int[] usbs){
        int max = Integer.MIN_VALUE;
        for(int keyboard : keyboards){
            if(keyboard > max){
                max = keyboard;
            }
        }
        for(int usb : usbs){
            if(usb > max){
                max = usb;
            }
        }
        return max;
    }

    public static int expensiveOnBudgetUSB(int[] usbs, int budget){
        int max = -1;
        for(int usb : usbs){
            if(usb > max && budget >= usb){
                max = usb;
            }
        }
        return max;
    }

    public static int getMaxMoneySpent(int[] keyboards, int[] usbs, int budget) {
        int maxSpent = -1;

        for (int k : keyboards) {
            for (int u : usbs) {
                int total = k + u;
                if (total <= budget && total > maxSpent) {
                    maxSpent = total;
                }
            }
        }

        return maxSpent;
    }

    }



