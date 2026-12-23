package com.kitfox.svg.test.issue_116;

import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGUniverse;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.StringReader;

public class Issue116_FallbackColor {
    static void draw(String name, String svg, int w, int h, int... xy) {
        SVGUniverse universe = new SVGUniverse();
        SVGDiagram diagram = universe.getDiagram(universe.loadSVG(new StringReader(svg), name));
        diagram.setDeviceViewport(new Rectangle(w, h));
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        try {
            diagram.render(g);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            g.dispose();
        }
        for (int i = 0; i < xy.length; i += 2) {
            int c = image.getRGB(xy[i], xy[i + 1]);
            System.out.printf("%s (%d,%d) rgba(%d,%d,%d,%d)%n", name, xy[i], xy[i + 1], (c >>> 16) & 255, (c >>> 8) & 255, c & 255, c >>> 24);
        }
    }

    public static void main(String[] args) {
        draw("fallback", "<svg xmlns='http://www.w3.org/2000/svg' width='32' height='32'><rect width='32' height='32' fill='url(#missing) #ff0000'/></svg>", 32, 32, 8, 8);
        draw("aspect", "<svg xmlns='http://www.w3.org/2000/svg' width='50' height='100' viewBox='0 0 100 100'><rect width='50' height='100' fill='#ff0000'/><rect x='50' width='50' height='100' fill='#0000ff'/></svg>", 50, 100, 5, 10, 5, 50, 5, 90);
    }
}
