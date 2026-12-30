package com.kitfox.svg.test.issue_119;

import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGException;
import com.kitfox.svg.SVGUniverse;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.StringReader;

/**
 * Draws a 40x40 square centered in a 100x100 viewBox. The origin of the viewBox
 * must not move the square, so every case should report the same pixels.
 */
public class Issue119_ViewBoxOrigin {
    static void draw(String name, String size, int minX, int minY) throws SVGException {
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' " + size + " viewBox='" + minX + " " + minY + " 100 100'>"
                + "<rect x='" + (minX + 30) + "' y='" + (minY + 30) + "' width='40' height='40'/></svg>";
        SVGUniverse universe = new SVGUniverse();
        SVGDiagram diagram = universe.getDiagram(universe.loadSVG(new StringReader(svg), name));
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        try {
            diagram.render(g);
        } finally {
            g.dispose();
        }

        boolean ok = true;
        for (int y = 0; y < 100; ++y) {
            for (int x = 0; x < 100; ++x) {
                boolean inside = x >= 30 && x < 70 && y >= 30 && y < 70;
                ok &= inside == (image.getRGB(x, y) >>> 24 != 0);
            }
        }
        System.out.println(name + ": " + (ok ? "ok" : "WRONG POSITION"));
    }

    public static void main(String[] args) throws SVGException {
        draw("zero origin", "", 0, 0);
        draw("negative origin", "", -20, -10);
        draw("positive origin", "", 200, 200);
        draw("negative origin with size", "width='100' height='100'", -20, -10);
    }
}
