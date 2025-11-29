package SupermarketManagementSystem;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * 收银员类
 * id:收银员id
 * account:账号
 * password:密码
 * name:姓名
 * gender:性别
 * age:年龄
 * address:地址
 * phoneNumber:手机号码
 */
public class Cashier implements Externalizable {
    private String id;
    private String account;
    private String password;
    private String name;
    private String gender;
    private int age;
    private String address;
    private String phoneNumber;

    public Cashier() {
    }

    public Cashier(String id, String account, String password, String name, String gender, int age, String phoneNumber ,String address) {
        this.id = id;
        this.account = account;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Cashier{" +
                "id='" + id + '\'' +
                ", account='" + account + '\'' +
                ", password='" + password + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(id);
        out.writeUTF(account);
        out.writeUTF(password);
        out.writeUTF(name);
        out.writeUTF(gender);
        out.writeInt(age);
        out.writeUTF(phoneNumber);
        out.writeUTF(address);

    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
         id = in.readUTF();
         account = in.readUTF();
         password = in.readUTF();
         name = in.readUTF();
         gender = in.readUTF();
         age = in.readInt();
         phoneNumber = in.readUTF();
        address = in.readUTF();
    }
}
