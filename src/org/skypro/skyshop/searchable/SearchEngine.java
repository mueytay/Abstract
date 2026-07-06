package org.skypro.skyshop.searchable;

public class SearchEngine {
    private final Searchable[] items;

    private int currentindex=0;

    public SearchEngine(int size){

        this.items =new Searchable[size];
    }
    public Searchable[] search(String searchTherm){
        Searchable[] results = new Searchable[5];
        int resultindex =0;
        for (Searchable item:items) {
            if (item != null && item.getSearchTerm().toLowerCase().contains(searchTherm.toLowerCase())) {
                results[resultindex] = item;
                resultindex++;
                if (resultindex >= 5) {
                    break;
                }
            }
        }
        return results;
        }
        public  void  add(Searchable searchable){
        if (currentindex <items.length){
            items[currentindex]=searchable;
            currentindex++;
        }
    }
    }
