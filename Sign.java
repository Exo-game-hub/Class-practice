public class Sign {
    private String message;
    private int width;

    public Sign(String message, int width) {
        this.message = message;
        this.width = width;
    }

    public int numberOfLines() {
    return (message.length() + width - 1) / width;
    }

    public String getLines() {
        if (message.length() == 0) {
            return null;
        }

        String lines = "";
        for (int i = 0; i < message.length(); i += width) {
            if (i > 0) {
                lines += ";";
            }
            int end = i + width;
            if (end > message.length()) {
                end = message.length();
            }
            lines += message.substring(i, end);
        }
        return lines;
    }
}
