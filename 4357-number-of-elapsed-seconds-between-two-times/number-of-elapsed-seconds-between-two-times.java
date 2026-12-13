class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        String[] arr1 = startTime.split(":");
        String[] arr2 = endTime.split(":");
        int hour = (Integer.parseInt(arr1[0]) - Integer.parseInt(arr2[0])) * 3600;
        int minute = (Integer.parseInt(arr1[1]) - Integer.parseInt(arr2[1])) * 60;
        int second = Integer.parseInt(arr1[2]) - Integer.parseInt(arr2[2]);
        return Math.abs(hour + minute + second);
    }
}