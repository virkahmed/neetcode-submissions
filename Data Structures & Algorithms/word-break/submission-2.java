class Solution {
    // "applepenapple"   "app, apple, pen"
    private HashMap<String, Boolean> store;

    public boolean wordBreak(String s, List<String> wordDict) {
        store = new HashMap<>();

        return aux(s, wordDict);
    }


    private boolean aux(String s, List<String> wordDict) {

        if (s.equals("")) { 
            return true;

        }
       

        if (store.get(s)!=null) { 
            return store.get(s);

            
        }

        for (int i = 0; i < s.length(); i++) { 
            String check = s.substring(0, i);
            if (wordDict.contains(check)) { 
                if (aux(s.substring(i), wordDict)){ 

                    store.put(s.substring(i), true);
                    return true;
                }


            }


        }
        if (wordDict.contains(s)) { 
                if (aux("", wordDict)){
                    store.put(s, true);
                    return true;
                }
        }
        store.put(s, false);
        return false;
    }
}
