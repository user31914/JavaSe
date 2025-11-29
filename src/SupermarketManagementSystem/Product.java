package SupermarketManagementSystem;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.math.BigDecimal;

/**
 * 商品类
 * id：商品id
 * name:商品名称
 * price:商品价格
 * count:商品数量
 * typeID:商品类型ID
 */
public class Product implements Externalizable {
    private String id;
    private String name;
    private BigDecimal price;
    private int count;
    private String typeID;

    public Product() {
    }

    public Product(String id, String name, BigDecimal price, int count, String typeID) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.count = count;
        this.typeID = typeID;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getTypeID() {
        return typeID;
    }

    public void setTypeID(String typeID) {
        this.typeID = typeID;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
      out.writeUTF(id);
      out.writeUTF(name);
      out.writeObject(price);
      out.writeInt(count);
      out.writeUTF(typeID);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
       id = in.readUTF();
       name = in.readUTF();
       price = (BigDecimal) in.readObject();
       count = in.readInt();
       typeID = in.readUTF();
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", count=" + count +
                ", typeID='" + typeID + '\'' +
                '}';
    }
}
