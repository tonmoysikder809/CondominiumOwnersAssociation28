package cse213.condominiumownersassociation28.Sabbir_2520923.Model;

import java.io.Serializable;

public class ReportItem implements Serializable {
    private String category;
    private String item;
    private int count;

    public ReportItem(String category, String item, int count) {
        this.category = category;
        this.item = item;
        this.count = count;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "ReportItem{" +
                "category='" + category + "'" +
                ", item='" + item + "'" +
                ", count=" + count +
                '}';
    }
}
