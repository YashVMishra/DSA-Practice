public class Koko_Eating_Bananas {
    public static void main(String[] args) {
        int[] piles = new int[] { 30, 11, 23, 4, 20 };
        int h = 6;

        System.out.println(minEatingSpeed(piles, h));
    }

    public static int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0) {
            return 0;
        }

        // taken the var as potential speed
        int potentialMinSpeed = 0;
        int leftSpeed = 0, rightSpeed = Integer.MIN_VALUE;

        // find the max in the piles - as this can be the highest speed, since Koko
        // can only eat as many as the bananas in the pile
        for (int pile : piles) {
            rightSpeed = Math.max(rightSpeed, pile);
        }

        while (leftSpeed <= rightSpeed) {
            int midSpeed = leftSpeed + (rightSpeed - leftSpeed) / 2;

            // we dont do Math.min as we are checking if the midSpeed is enough to finish
            // the piles, if its enough we update our potential speed and try to decrease
            // the speed to find minimal possibe speed, otherwise we increase the speed
            if (canFinish(piles, midSpeed, h)) {
                potentialMinSpeed = midSpeed;
                rightSpeed = midSpeed - 1;
            } else {
                leftSpeed = midSpeed + 1;
            }
        }

        return potentialMinSpeed;
    }

    // logic of this function is simple, just iterate over the piles,
    // check the time it takes for each pile with the given speed and
    // check if it is within the total hours
    public static boolean canFinish(int[] piles, int speed, int totalHours) {
        int currentHours = 0;

        for (int pile : piles) {
            currentHours += (int) Math.ceil((1.0 * pile) / speed);

            if (currentHours > totalHours) {
                return false;
            }
        }

        return true;
    }
}
