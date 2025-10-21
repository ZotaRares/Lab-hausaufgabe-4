public class Tastaura_USB {
    public int cheapestKeyboard(int[] keyboards){
        int min = Integer.MAX_VALUE;
        for(int keyboard : keyboards){
            if(keyboard < min){
                min = keyboard;
            }
        }
        return min;
    }

    public int expensiveAll(int[] keyboards, int[] usbs){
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

    public int expensiveOnBudget(int[] usbs, int budget){
        int max = Integer.MIN_VALUE;
        for(int usb : usbs){
            if(usb > max && budget > usb){
                max = usb;
            }
        }
        return max;
    }


}
