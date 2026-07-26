public class Main {
    public static void main(String[] args){
        Basket basket = new Basket("Basket 1");

        basket.addItem("Milk", 1.79, 2);
        basket.addItem("Bread", 1.39, 3);
        basket.addItem("Tee", 0.79, 1);

        System.out.println(basket.getName());

        for(Item item: basket.getItem()){
            System.out.println(item.getName()+ "-"
                    +item.getPrice()+ "-"
                    +item.getQuantity());
        }

        Item foundItem= basket.searchItem("Egg");

        if (foundItem != null) {
            System.out.println("Found: " + foundItem.getName());
        } else {
            System.out.println("Item not found.");
        }

        double totalValue = 0;

        for (Item item : basket.getItem()) {
            totalValue += item.getPrice() * item.getQuantity();
        }

        System.out.println("Total value: " + totalValue);
    }
}
