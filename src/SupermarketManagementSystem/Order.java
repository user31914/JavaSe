package SupermarketManagementSystem;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.math.BigDecimal;
import java.util.Map;

public class Order implements Externalizable {
    /**
     * 订单类
     * orderID:订单编号
     * cashierID:收银员ID
     * product:key为产品ID，value为产品数量
     * totalPrice:订单总价
     * orderDate:收银日期
     */
    private String orderID;
    private String cashierId;
    private Map<String, Integer> product;
    private BigDecimal totalPrice;
    private String orderDate;

    public Order() {
    }

    public Order(String orderID, String cashierId, Map<String, Integer> product, BigDecimal totalPrice, String orderDate) {
        this.orderID = orderID;
        this.cashierId = cashierId;
        this.product = product;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public String getCashierId() {
        return cashierId;
    }

    public void setCashierId(String cashierId) {
        this.cashierId = cashierId;
    }

    public Map<String, Integer> getProduct() {
        return product;
    }

    public void setProduct(Map<String, Integer> product) {
        this.product = product;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(orderID);
        out.writeObject(cashierId);
        out.writeObject(product);
        out.writeObject(totalPrice);
        out.writeUTF(orderDate);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        orderID = in.readUTF();
        cashierId = (String) in.readObject();
        product = (Map<String, Integer>) in.readObject();
        totalPrice = (BigDecimal) in.readObject();
        orderDate = in.readUTF();
    }
}
