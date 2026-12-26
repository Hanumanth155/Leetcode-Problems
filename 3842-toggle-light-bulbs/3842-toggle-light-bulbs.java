class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Boolean> h = new HashMap<>();
        for(Integer i : bulbs){
            if(h.containsKey(i)){
                boolean value = !h.get(i);
                h.put(i,value);
            }else{
                h.put(i,true);
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(Integer i : h.keySet()){
            if(h.get(i)){
                list.add(i);
            }
        }
        Collections.sort(list);
        return list;
    }
}