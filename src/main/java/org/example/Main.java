package org.example;

import static bs.OrderAgnosticBS.orderAgnosticBS;

public class Main {
    public static void main(String[] args) {
       //BS
        int[] arr = {99, 80, 75, 22, 11, 10, 5, 2, -3};
        int target = -3;
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);

    }
        };


