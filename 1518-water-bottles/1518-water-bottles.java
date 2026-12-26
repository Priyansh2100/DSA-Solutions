class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {

        int totalsum = numBottles;

        int remaining = numBottles / numExchange;

        numBottles = remaining + (numBottles % numExchange);

        totalsum = totalsum + remaining;

        while (remaining > 0) {

            remaining = numBottles / numExchange;

            numBottles = remaining + (numBottles % numExchange);

            totalsum = totalsum + remaining;

        }

        totalsum = totalsum + (numBottles / numExchange);

        return totalsum;

    }
}