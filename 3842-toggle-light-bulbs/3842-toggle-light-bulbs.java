class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        TreeMap<Integer, Boolean> map = new TreeMap<>();

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {

            if (map.containsKey(bulbs.get(i)) && map.get(bulbs.get(i))) {
                map.put(bulbs.get(i), false);
            }

            else {

                map.put(bulbs.get(i), true);

            }

        }

        for(int key : map.keySet()){

            if(map.get(key)== true){
                result.add(key);
            }
        }
        return result;
    }
}