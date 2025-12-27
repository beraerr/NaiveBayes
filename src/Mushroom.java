public class Mushroom {
    private String label;            // 'e' or 'p'
    private String[] attributes;     // attribute values

    public Mushroom(String label, String[] attributes) {
        this.label = label;
        this.attributes = attributes;
    }

    public String getLabel() {
        return label;
    }

    public String[] getAttributes() {
        return attributes;
    }
}
