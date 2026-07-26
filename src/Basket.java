import java.util.Set;
import java.util.HashSet;

public class Basket {
    private String name;
    private Set<Item> item;

    public Basket(String  name){
        this.name = name;
        this.item = new HashSet<>();
    }

    public Item searchItem(String name){
        for(Item items: item){
            if(items.getName().equals(name)){
                return items;
            }
        }
        return null;
    }

    public void addItem(String name, double price, int quantity){
        Item items = new Item(name, price, quantity);
        item.add(items);
    }

    public Set<Item> getItem(){
        return item;
    }

    public String getName(){
        return name;
    }
}
