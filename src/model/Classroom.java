package model;

public class Classroom {
    private String id;
    private int capacity;
    private boolean hasAV;
    private boolean computers;
    private boolean isLab;

    public Classroom(String id, int capacity, boolean hasAV, boolean computers, boolean isLab) {
        this.id = id;
        this.capacity = capacity;
        this.hasAV = hasAV;
        this.computers = computers;
        this.isLab = isLab;
    }

    // ID
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    // Capacity
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    // Audio‑Visual
    public boolean hasAV() { 
        return hasAV; 
    }
    public void setHasAV(boolean hasAV) { 
        this.hasAV = hasAV; 
    }

    // Computers
    public boolean hasComputers() { 
        return computers; 
    }
    public void setComputers(boolean computers) { 
        this.computers = computers; 
    }

    // Lab flag
    public boolean isLab() { 
        return isLab; 
    }
    public void setLab(boolean lab) { 
        this.isLab = lab; 
    }
}

