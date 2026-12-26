class Solution {
    public String destCity(List<List<String>> paths) {
        HashMap<String, String> map = new HashMap<>();
        for (List<String> p : paths) {
            map.put(p.get(0), p.get(1));
        }
        for (List<String> p : paths) {
            if (map.getOrDefault(p.get(1), "").equals("")) {
                return p.get(1);
            }
        }
        return "";
    }
}