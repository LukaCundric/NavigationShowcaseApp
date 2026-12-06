package si.mojglas.navigationshowcaseapp.model;

public class TechItem {

    // Ime tehnologije
    private String title;

    // Podnaslov tehnologije
    private String subtitle;

    // Opis tehnologije
    private String description;

    // Kategorija tehnologije
    private String category;

    // Dodatne informacije
    private String extraInfo;

    // Simbol oziroma ikona
    private int icon;

    // Stari konstruktor - ohranimo združljivost z obstoječo kodo
    public TechItem(String title, String description, int icon) {

        this.title = title;
        this.subtitle = "";
        this.description = description;
        this.category = "";
        this.extraInfo = "";
        this.icon = icon;
    }

    // Novi konstruktor za dodajanje in urejanje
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
    }

    // Getterji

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

    // Setterji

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
}
