package fr.fortytwo.avaj.aircraft;

public class Coordinates {
    private int longitude;
    private int latitude;
    private int height;

    public Coordinates(int p_longitude, int p_latitude, int p_height) {
        this.longitude = p_longitude;
        this.latitude = p_latitude;
        if (p_height > 100) {
            this.height = 100;
        } else {
            this.height = p_height;
        }
    }

    public int getLongitude() {
        return longitude;
    }

    public int getLatitude() {
        return latitude;
    }

    public int getHeight() {
        return height;
    }

    public void adjustHeight(int height) {
        if (this.height + height > 100) {
            this.height = 100;
        } else if (this.height + height < 0) {
            this.height = 0;
        } else {
            this.height += height;
        }
    }

    public void adjustLongitude(int longitude) {
        if (this.longitude + longitude < 0) {
            this.longitude = 0;
        } else {
            this.longitude += longitude;
        }
    }

    public void adjustLatitude(int latitude) {
        if (this.latitude + latitude < 0) {
            this.latitude = 0;
        } else {
            this.latitude += latitude;
        }
    }
}