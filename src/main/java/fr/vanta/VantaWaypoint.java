
package fr.vanta;

public class VantaWaypoint {

    public String name;
    public String dimension;

    // Icône facultative
    public String icon;

    public double x;
    public double y;
    public double z;

    public VantaWaypoint(
            String name,
            String dimension,
            double x,
            double y,
            double z
    ) {
        this(name, dimension, x, y, z, "");
    }

    public VantaWaypoint(
            String name,
            String dimension,
            double x,
            double y,
            double z,
            String icon
    ) {
        this.name = name;
        this.dimension = dimension;
        this.x = x;
        this.y = y;
        this.z = z;
        this.icon = icon == null ? "" : icon;
    }

    public void rename(String newName) {
        this.name = newName;
    }

    public void setIcon(String newIcon) {
        this.icon = newIcon == null ? "" : newIcon;
    }
}
