package com.kitfox.svg.test.issue_117;

import com.kitfox.svg.SVGDiagram;
import com.kitfox.svg.SVGUniverse;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.StringReader;

public class Issue117_recursiveLink {
	static String svg_doc = "<svg xmlns='http://www.w3.org/2000/svg' xmlns:xlink='http://www.w3.org/1999/xlink' width='32' height='32' viewBox='0 0 32 32'>"
			+ "<defs><linearGradient id='g' xlink:href='#g'/></defs>"
			+ "<rect width='32' height='32' fill='url(#g)'/>"
			+ "</svg>";
	
    static void draw(String name, String svg, int w, int h) {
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
        
    }
    
    public static void main(String[] args) {
        draw("recur_link", svg_doc, 1000, 1000);
        
    }
}
