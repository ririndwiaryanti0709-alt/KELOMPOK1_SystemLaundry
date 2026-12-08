package SystemLaundryMVCModel;

/** Model ringkas untuk merepresentasikan informasi usaha laundry pada dashboard. */
public class SystemLaundry {
    private final String namaUsaha;
    private final String tagline;
    public SystemLaundry(String namaUsaha, String tagline) { this.namaUsaha=namaUsaha; this.tagline=tagline; }
    public String getNamaUsaha() { return namaUsaha; }
    public String getTagline() { return tagline; }
}
