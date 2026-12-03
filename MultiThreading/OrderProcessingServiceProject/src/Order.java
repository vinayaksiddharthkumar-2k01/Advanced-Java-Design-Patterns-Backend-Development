public class Order {
    private int order_id ;
    private int order_amt;

    public Order(int order_id, int order_amt) {
        this.order_id = order_id;
        this.order_amt = order_amt;
    }

    public Order() {
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getOrder_amt() {
        return order_amt;
    }

    public void setOrder_amt(int order_amt) {
        this.order_amt = order_amt;
    }
}
