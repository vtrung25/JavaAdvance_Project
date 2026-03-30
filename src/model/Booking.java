package model;

import java.time.LocalDateTime;

public class Booking {
    private int id;
    private int userId;
    private int roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private int supportStaffId;
    private String prepareStatus;

    public Booking() {}

    // Constructor 6 tham số (cũ)
    public Booking(int id, int userId, int roomId,
                   LocalDateTime startTime, LocalDateTime endTime,
                   String status) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.supportStaffId = 0;          // mặc định chưa phân công
        this.prepareStatus = "PREPARING"; // mặc định trạng thái chuẩn bị
    }

    // Constructor 8 tham số (mới)
    public Booking(int id, int userId, int roomId,
                   LocalDateTime startTime, LocalDateTime endTime,
                   String status, int supportStaffId, String prepareStatus) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.supportStaffId = supportStaffId;
        this.prepareStatus = prepareStatus;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getSupportStaffId() { return supportStaffId; }
    public void setSupportStaffId(int supportStaffId) { this.supportStaffId = supportStaffId; }

    public String getPrepareStatus() { return prepareStatus; }
    public void setPrepareStatus(String prepareStatus) { this.prepareStatus = prepareStatus; }
}