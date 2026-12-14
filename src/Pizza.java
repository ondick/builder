import java.lang.module.ModuleDescriptor;

public class Pizza {
    private final String size;
    private final boolean cheese, ham, mushroom;


    private Pizza(Builder b) {
        this.size = b.size;
        this.cheese = b.cheese;
        this.ham = b.ham;
        this.mushroom = b.mushroom;
    }

    public String getSize() {
        return size;
    }

    public boolean isCheese() {
        return cheese;
    }

    public boolean isHam() {
        return ham;
    }

    public boolean isMushrooms() {
        return mushroom;
    }
    public void display() {

    }
    public static class Builder {
        public final  String size;
        public boolean cheese, ham, mushroom;

        public Builder(String size, boolean cheese, boolean ham, boolean mushroom) {
            if(!("S".equals(size)) && !("M".equals(size)) && !("L".equals(size))) {
                throw new IllegalArgumentException("Size must be either S or M or L");
            }
            this.size = size;
        }
        public Builder cheese() {
            this.cheese = true; return  this;
        }
        public Builder ham() {
            this.ham = true; return  this;
        }
        public Builder mushroom() {
            this.mushroom = true; return  this;
        }
        public Pizza build() {
            return new Pizza(this);
        }
    }
}
