package carconfigurator;

public class CarConfiguration {

    private int id;
    private String modelName;
    private String trimLevel;
    private String fuelType;
    private String engine;
    private String transmission;
    private String bodyStyle;
    private String exteriorColor;
    private String interiorMaterial;
    private String interiorColor;
    private String infotainmentOption;
    private String climateControl;
    private String cruiseControl;
    private String interiorTrim;

    /** Празен конструктор. */
    public CarConfiguration() {
    }

    /** Пълен конструктор (използва се при четене от базата и при UPDATE). */
    public CarConfiguration(int id, String modelName, String trimLevel, String fuelType,
                            String engine, String transmission, String bodyStyle,
                            String exteriorColor, String interiorMaterial,
                            String interiorColor, String infotainmentOption,
                            String climateControl, String cruiseControl,
                            String interiorTrim) {
        this.id = id;
        this.modelName = modelName;
        this.trimLevel = trimLevel;
        this.fuelType = fuelType;
        this.engine = engine;
        this.transmission = transmission;
        this.bodyStyle = bodyStyle;
        this.exteriorColor = exteriorColor;
        this.interiorMaterial = interiorMaterial;
        this.interiorColor = interiorColor;
        this.infotainmentOption = infotainmentOption;
        this.climateControl = climateControl;
        this.cruiseControl = cruiseControl;
        this.interiorTrim = interiorTrim;
    }

    public CarConfiguration(String modelName, String trimLevel, String fuelType,
                            String engine, String transmission, String bodyStyle,
                            String exteriorColor, String interiorMaterial,
                            String interiorColor, String infotainmentOption,
                            String climateControl, String cruiseControl,
                            String interiorTrim) {
        this(0, modelName, trimLevel, fuelType, engine, transmission, bodyStyle,
                exteriorColor, interiorMaterial, interiorColor, infotainmentOption,
                climateControl, cruiseControl, interiorTrim);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getTrimLevel() {
        return trimLevel;
    }

    public void setTrimLevel(String trimLevel) {
        this.trimLevel = trimLevel;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public String getTransmission() {
        return transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public String getBodyStyle() {
        return bodyStyle;
    }

    public void setBodyStyle(String bodyStyle) {
        this.bodyStyle = bodyStyle;
    }

    public String getExteriorColor() {
        return exteriorColor;
    }

    public void setExteriorColor(String exteriorColor) {
        this.exteriorColor = exteriorColor;
    }

    public String getInteriorMaterial() {
        return interiorMaterial;
    }

    public void setInteriorMaterial(String interiorMaterial) {
        this.interiorMaterial = interiorMaterial;
    }

    public String getInteriorColor() {
        return interiorColor;
    }

    public void setInteriorColor(String interiorColor) {
        this.interiorColor = interiorColor;
    }

    public String getInfotainmentOption() {
        return infotainmentOption;
    }

    public void setInfotainmentOption(String infotainmentOption) {
        this.infotainmentOption = infotainmentOption;
    }

    public String getClimateControl() {
        return climateControl;
    }

    public void setClimateControl(String climateControl) {
        this.climateControl = climateControl;
    }

    public String getCruiseControl() {
        return cruiseControl;
    }

    public void setCruiseControl(String cruiseControl) {
        this.cruiseControl = cruiseControl;
    }

    public String getInteriorTrim() {
        return interiorTrim;
    }

    public void setInteriorTrim(String interiorTrim) {
        this.interiorTrim = interiorTrim;
    }

    @Override
    public String toString() {
        return id + " - " + modelName + " " + trimLevel + " (" + engine + ")";
    }
}
