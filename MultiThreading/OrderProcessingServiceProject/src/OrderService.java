public class OrderService {


    public String processOrder(Order order) throws InterruptedException {

        Thread.sleep(3000);

        if (order.getOrder_amt()<=0 ){
            return "Order"+order.getOrder_id()+"->Rejected" ;
        }

      return "Order"+order.getOrder_id()+"->Processed";

    }
}
