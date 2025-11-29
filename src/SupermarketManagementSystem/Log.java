package SupermarketManagementSystem;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * 日志类
 * id:日志id
 * title:日志概要
 * description:日志详情
 * date:记录时间
 * success:是否记录成功
 * logType：日志类型
 */
public class Log implements Externalizable {
    private String id;
    private String title;
    private String description;
    private String date;
    private boolean success;
    private int logType;

    public Log() {
    }

    public Log(String id, String title, String description, String date, boolean success, int logType) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.success = success;
        this.logType = logType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getLogType() {
        return logType;
    }

    public void setLogType(int logType) {
        this.logType = logType;
    }

    @Override
    public String toString() {
        return "Log{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", success=" + success +
                ", logType=" + logType +
                '}';
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(id);
        out.writeUTF(title);
        out.writeUTF(description);
        out.writeUTF(date);
        out.writeBoolean(success);
        out.writeInt(logType);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        id = in.readUTF();
        title = in.readUTF();
        description = in.readUTF();
        date = in.readUTF();
        success = in.readBoolean();
        logType = in.readInt();
    }
}
