package SupermarketManagementSystem;

import java.io.*;

/**
 * 产品类别
 * typeID:类别ID
 * typeName:类别名称
 */
public class ProductType implements Externalizable {
    private String typeID;
    private String typeName;

    public ProductType() {
    }

    public ProductType(String typeID, String typeName) {
        this.typeID = typeID;
        this.typeName = typeName;
    }

    public String getTypeID() {
        return typeID;
    }

    public void setTypeID(String typeID) {
        this.typeID = typeID;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(typeID);
        out.writeUTF(typeName);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        typeID = in.readUTF();
        typeName = in.readUTF();
    }
}
