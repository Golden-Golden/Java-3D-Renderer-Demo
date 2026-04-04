import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Importer {
    /**
    *@param filePath The path to the .obj file.
    *@param color The color to assign to all imported triangles.
    *@return ArrayList of Triangle objects.
    */
    public static ArrayList<Triangle> importOBJ(String filePath, Color color){
        // arraylists
        ArrayList<Vertex> vertices = new ArrayList<>();
        ArrayList<Triangle> triangles = new ArrayList<>();

        //try to read file
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] tokens = line.split("\\s+");
                String type = tokens[0];

                if (type.equals("v")) {
                    // Parse Vertex: v x y z
                    double x = Double.parseDouble(tokens[1]);
                    double y = Double.parseDouble(tokens[2]);
                    double z = Double.parseDouble(tokens[3]);
                    vertices.add(new Vertex(x, y, z));
                } else if (type.equals("f")) {
                    // Parse Face: f v1 v2 v3
                    // .obj is 1-indexed, so we subtract 1
                    int idx1 = Integer.parseInt(tokens[1].split("/")[0]) - 1;
                    int idx2 = Integer.parseInt(tokens[2].split("/")[0]) - 1;
                    int idx3 = Integer.parseInt(tokens[3].split("/")[0]) - 1;

                    triangles.add(new Triangle(
                        vertices.get(idx1),
                        vertices.get(idx2),
                        vertices.get(idx3),
                        color
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
        } catch (Exception e) {
            System.err.println("Error parsing file: " + e.getMessage());
        }

        return triangles;
    }
}
