package game1;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class User implements Externalizable {

    private String userName;
    private String password;
    private String registrationTime;
    private int score;

   public User(String userName, String password, String registrationTime) {
       this.userName = userName;
       this.password = password;
      this.registrationTime = registrationTime;
       this.score = 0;
   }

    public User() {
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRegistrationTime() {
        return registrationTime;
    }

    public void setRegistrationTime(String registrationTime) {
        this.registrationTime = registrationTime;
    }

    public int getStartingScore() {
        return score;
    }

    public void setStartingScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "玩家信息:" +
                "用户名:" + userName +
                ", 用户密码:" + password +
                ", 注册时间:" + registrationTime +
                ", 分数:" + score +
                '}';
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(userName);
        out.writeUTF(password);
        out.writeUTF(registrationTime);
        out.writeInt(score);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        userName=in.readUTF();
        password=in.readUTF();
        registrationTime=in.readUTF();
        score=in.readInt();
    }
}
