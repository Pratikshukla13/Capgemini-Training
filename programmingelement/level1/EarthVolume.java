public class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378;
        double kmPerMile = 1.6;
        double pi = Math.PI;
        double sphereFactor = 4.0 / 3.0;
        double volumeInCubicKm = sphereFactor * pi * radiusInKm * radiusInKm * radiusInKm;
        double radiusInMiles = radiusInKm / kmPerMile;
        double volumeInCubicMiles = sphereFactor * pi * radiusInMiles * radiusInMiles * radiusInMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeInCubicKm +
                " and cubic miles is " + volumeInCubicMiles);
    }
}
