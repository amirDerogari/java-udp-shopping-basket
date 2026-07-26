public class ClientMain{
    public static void main(String[] args){
        BasketProxy basket1 = new BasketProxy("basket1", "localhost");
        BasketProxy basket2 = new BasketProxy("basket2", "localhost");

        System.out.println("Basket 1 name: "+ basket1.getName());
        System.out.println("Basket 2 name: "+ basket2.getName());

        basket1.addItem("milk", 1.5, 2);
        basket1.addItem("bread", 2.0, 3);

        basket2.addItem("apple", 0.5, 3);

        System.out.println("Searching milk in Basket1");
        System.out.println(basket1.searchItem("milk"));

        System.out.println("All item in Basket1:");
        System.out.println(basket1.getItems());

        System.out.println("All item in Basket2: ");
        System.out.println(basket2.getItems());

    }

}