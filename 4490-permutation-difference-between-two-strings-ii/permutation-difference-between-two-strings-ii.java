class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character, ArrayList<Long>> smap = new HashMap<>();
        HashMap<Character, ArrayList<Long>> tmap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (smap.containsKey(ch)) {
                smap.get(ch).add((long) i);
            } else {
                ArrayList<Long> list = new ArrayList<>();
                list.add((long) i);
                smap.put(ch, list);
            }
        }

        for (int j = 0; j < t.length(); j++) {
            char ch = t.charAt(j);
            if (tmap.containsKey(ch)) {
                tmap.get(ch).add((long) j);
            } else {
                ArrayList<Long> list = new ArrayList<>();
                list.add((long) j);
                tmap.put(ch, list);
            }
        }
        long sum = 0;
        for (Map.Entry<Character, ArrayList<Long>> entry : smap.entrySet()) {
            char key = entry.getKey();
            ArrayList<Long> tlist = tmap.get(key);
            ArrayList<Long> slist = entry.getValue();
            for (int i = 0; i < slist.size(); i++) {
                sum += Math.abs(slist.get(i) - tlist.get(i));
            }
        }
        return sum;
    }
}