public class GutscheinCode {
    private String code;
    private boolean verbraucht;

    public GutscheinCode(String code, boolean verbraucht) {
        this.code = code;
        this.verbraucht = verbraucht;
    }
    public String getCode() {
        return code;
    }
    public boolean isVerbraucht() {
        return verbraucht;
    }

    public void alsVerbrauchtMarkieren(GutscheinCode gutscheinCode) {
        verbraucht = true;
    }
}
