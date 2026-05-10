package com.example.macquarie;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LeetCodePractice {

    public static void main (String[] args){
        String[] input = new String[]{"AAPL", "GOOG", "AAPL", "MSFT", "GOOG", "AAPL"};
        String  s = "abcbdefgh";

        List<Map.Entry<String,Long>> freqMap = Arrays.stream(input).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                        .entrySet()
                                .stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                        .limit(2).toList();
        int i = slidingWindowLongestSubstringOfChar(s);
        int maxSum = slidingWindowMaxSumConsecutive(new int[]{2,3,45,6,7,8,9,2},3);
        int[] inputArray = new int[]{1,21,3,6,7,5};
        bubbleSort(inputArray);
        mergeSort(inputArray);
        countCharInString("wolom oolo");
        int indexOfTarget = binarySearch(inputArray,3);
        System.out.println(freqMap);

    }

    private static int slidingWindowLongestSubstringOfChar(String s){
        Set<Character> window = new HashSet<>();

        int left = 0;
        int maxLength = 0;
        for( int right = 0 ; right < s.length() ; right ++){
            char current = s.charAt(right);
            while( window.contains(current)){
                window.remove(s.charAt(left));
                left++;
            }
            window.add(current);
            maxLength = Math.max(maxLength, right - left + 1);

        }
        return maxLength;

    }

    private static int slidingWindowMaxSumConsecutive(int[] input,int limit){
        int maxSum = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        int left = 0;
        //[2,3,45,6,7,8,9,2]
        for( int right = 0; right < input.length ; left++){
            if(left > 0){
                deque.removeLast();
            }
            int windowSum = 0;
            while( right - left < limit){
                windowSum = windowSum + input[right];
                deque.offerFirst(input[right]);
                right++;
            }
            maxSum = Math.max(maxSum,deque.stream().mapToInt(Integer::intValue).sum());
        }
        System.out.println("Max Sum : " + maxSum);
        return maxSum;
    }

    private static int binarySearch(int[] input, int target){

        //1,3,5,6,7
        int left=0, right=input.length -1 ,mid = 0;
        Arrays.sort(input);

        while( left <= right ){
            mid = left  + (right -  left)/2;
            if(input[mid] == target){
                return mid;
            }

            if (input[mid] < target){
                left = mid + 1;
            }
            else{
                right = mid -1;
            }
        }

        return -1;
    }

    private static void bubbleSort(int[] input){
        System.out.println("before " + Arrays.toString(input));
        //1,3,2,5,8,6
        for(int i =0 ; i < input.length -1; i++){

            for ( int j = 0; j < input.length - i -1; j++){
                if(input[j] > input[j+1]){
                    int temp = input[j];
                    input[j] = input[j+1];
                    input[j+1] = temp;
                }
            }

        }

        System.out.println("after " + Arrays.toString(input));

    }

    private static void mergeSort(int[] input){

    }

    private static void countCharInString(String input){
        Map<String,Long> mapOfChar = Arrays.stream(input.split("")).filter( r -> !r.isBlank()).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(mapOfChar);
    }

    private static void rateLimiter(String userId,String requestId){
        Map<String,PriorityQueue<String>> requestTrack = new ConcurrentHashMap<>();

        int limit = 2;

        PriorityQueue<String> requests = requestTrack.get(userId);

        if(requests == null ){
            requests = new PriorityQueue<>();
        }
        if (requests.size() > limit -1){
            requests.poll();
        }else {
            requests.offer(requestId);
        }
    }
}
