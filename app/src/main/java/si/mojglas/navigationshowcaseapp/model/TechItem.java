package si.mojglas.navigationshowcaseapp.model;

public class TechItem {

    private String title;
    private String subtitle;
    private String description;
    private String category;
    private String extraInfo;
    private int icon;

    // Prvotno ime elementa, ki ga uporabimo pri urejanju
    private String originalTitle;

    public TechItem(String title, String description, int icon) {
        this(title, "", description, "", "", icon);
    }

    public TechItem(
            String title,
            String subtitle,
            String description,
            String category,
            String extraInfo,
            int icon) {

        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.category = category;
        this.extraInfo = extraInfo;
        this.icon = icon;
        this.originalTitle = title;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getExtraInfo() {
        return extraInfo;
    }

    public int getIcon() {
        return icon;
    }

    public String getOriginalTitle() {
        return originalTitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public void setOriginalTitle(String originalTitle) {
        this.originalTitle = originalTitle;
    }
}
