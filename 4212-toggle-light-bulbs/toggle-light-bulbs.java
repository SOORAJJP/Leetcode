class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(Integer x:bulbs){
            hm.put(x,hm.getOrDefault(x,0)+1);
        }
        System.out.println(hm);
        List<Integer> l=new ArrayList<>();
        for(Map.Entry<Integer,Integer> e:hm.entrySet()){
            if(e.getValue()%2!=0){
                l.add(e.getKey());
            }
        }
        Collections.sort(l);
        return l;
    }
}