// Last updated: 29/12/2026, 09:26:06
1class ParkingSystem {
2
3    int big;
4    int medium;
5    int small;
6
7    public ParkingSystem(int big, int medium, int small) {
8        this.big = big;
9        this.medium = medium;
10        this.small = small;
11    }
12
13    public boolean addCar(int carType) {
14
15        if (carType == 1 && big > 0) {
16            big--;
17            return true;
18        }
19
20        else if (carType == 2 && medium > 0) {
21            medium--;
22            return true;
23        }
24
25        else if (carType == 3 && small > 0) {
26            small--;
27            return true;
28        }
29
30        return false;
31    }
32}