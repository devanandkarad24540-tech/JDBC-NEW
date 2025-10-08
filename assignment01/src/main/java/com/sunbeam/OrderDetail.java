package org.example;

public class OrderDetail {
    private int oid;
    private int fid;
    private int quantity;
    // Add constructors, getters, and setters


    public OrderDetail() {
    }

    public OrderDetail(int oid, int fid, int quantity) {
        this.oid = oid;
        this.fid = fid;
        this.quantity = quantity;
    }

    public int getOid() {
        return oid;
    }

    public void setOid(int oid) {
        this.oid = oid;
    }

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderDetail{" +
                "oid=" + oid +
                ", fid=" + fid +
                ", quantity=" + quantity +
                '}';
    }
}
