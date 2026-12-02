class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (groupSize <= 0 || hand.length % groupSize != 0)
            return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < hand.length; i++) {
            map.put(hand[i], map.getOrDefault(hand[i], 0) + 1);
        }
        int gs = hand.length / groupSize;
        while (gs > 0) {
            ArrayList<Integer> sample = new ArrayList<>();
            ArrayList<Integer> remove = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (sample.size() == groupSize) {
                    break;
                }
                if (entry.getValue() == 0) {
                    continue;
                }
                if (sample.isEmpty()) {
                    sample.add(entry.getKey());
                } else {
                    if (sample.get(sample.size() - 1) + 1 != entry.getKey()) {
                        continue;
                    } else {
                        sample.add(entry.getKey());
                    }
                }
                if (entry.getValue() == 1) {
                    remove.add(entry.getKey());
                } else {
                    entry.setValue(entry.getValue() - 1);
                }
            }
            if (sample.size() != groupSize) {
                return false;
            }
            for (int key : remove) {
                map.remove(key);
            }
            gs--;
        }

        return true;
    }
}