class Solution {
    public String trafficSignal(int timer) {
        return (timer>30 && timer<=90)?("Red"):(timer==0)?("Green"):(timer==30)?("Orange"):"Invalid";
    }
}
