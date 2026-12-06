package si.mojglas.navigationshowcaseapp.model;

public class TechItem {

    // Ime tehnologije
    private String title;

    // Opis tehnologije
    private String description;

    // Simbol oziroma ikona
    private int icon;

    // Konstruktor
    public TechItem(String title, String description, int icon) {
        this.title = title;
        this.description = description;
        this.icon = icon;
    }

    // Vrne ime tehnologije
    public String getTitle() {
        return title;
    }

    // Vrne opis tehnologije
    public String getDescription() {
        return description;
    }

    // Vrne ikono tehnologije
    public int getIcon() {
        return icon;
    }

    // Nastavi ime tehnologije
    public void setTitle(String title) {
        this.title = title;
    }

    // Nastavi opis tehnologije
    public void setDescription(String description) {
        this.description = description;
    }

    // Nastavi ikono tehnologije
    public void setIcon(int icon) {
        this.icon = icon;
    }
}
