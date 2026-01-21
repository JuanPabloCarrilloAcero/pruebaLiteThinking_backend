package com.pruebatecnica.util;

import com.pruebatecnica.model.Categoria;
import com.pruebatecnica.model.Producto;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.awt.*;
import java.io.IOException;
import java.util.stream.Collectors;

public class PDFGenerator {

    static PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
    static PDType1Font bold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
    static float m = 40, rowH = 16, titleH = 26, headerH = 18;

    public static void generatePDF(Producto[] products, String filePath) throws IOException {
        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.LETTER);
            doc.addPage(page);
            PDRectangle box = page.getMediaBox();
            float w = box.getWidth(), h = box.getHeight();
            float y = h - m;

            float x0 = m;
            float[] colW = {90, 110, 45, 70, (w - 2 * m) - (90 + 110 + 45 + 70)}; // code, name, mon, price, caracs
            float x1 = x0 + colW[0], x2 = x1 + colW[1], x3 = x2 + colW[2], x4 = x3 + colW[3];

            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
                text(cs, bold, 14, x0, y, "Productos");
                y -= titleH;

                // header bg
                cs.setNonStrokingColor(new Color(245, 245, 245));
                cs.addRect(x0, y - headerH + 4, w - 2 * m, headerH);
                cs.fill();
                cs.setNonStrokingColor(Color.BLACK);

                text(cs, bold, 10, x0 + 4, y - 10, "CODIGO");
                text(cs, bold, 10, x1 + 4, y - 10, "NOMBRE");
                text(cs, bold, 10, x2 + 4, y - 10, "MON");
                text(cs, bold, 10, x3 + 4, y - 10, "PRECIO");
                text(cs, bold, 10, x4 + 4, y - 10, "CARACTERISTICAS");
                y -= headerH;

                cs.setStrokingColor(new Color(220, 220, 220));

                for (Producto p : products) {
                    if (y < m + 40) break; // keep it simple: 1 page (add paging later if you want)

                    String caracs = p.getCategorias() == null ? "" : p.getCategorias().stream().map(Categoria::getNombre).collect(Collectors.joining(", "));


                    // row line
                    cs.moveTo(x0, y - rowH + 4);
                    cs.lineTo(w - m, y - rowH + 4);
                    cs.stroke();

                    text(cs, font, 10, x0 + 4, y - 10, fit(font, 10, safe(p.getCodigo()), colW[0] - 8));
                    text(cs, font, 10, x1 + 4, y - 10, fit(font, 10, safe(p.getNombre()), colW[1] - 8));
                    text(cs, font, 10, x2 + 4, y - 10, fit(font, 10, safe(p.getMoneda()), colW[2] - 8));
                    text(cs, font, 10, x3 + 4, y - 10, fit(font, 10, safe(p.getPrecio()), colW[3] - 8));
                    text(cs, font, 10, x4 + 4, y - 10, fit(font, 10, caracs, colW[4] - 8));

                    y -= rowH;
                }
            }

            doc.save(filePath);
        }
    }

    private static void text(PDPageContentStream cs, PDType1Font f, float sz, float x, float y, String s) throws IOException {
        cs.beginText();
        cs.setFont(f, sz);
        cs.newLineAtOffset(x, y);
        cs.showText(s);
        cs.endText();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static String fit(PDType1Font f, float sz, String s, float maxW) throws IOException {
        if (s == null) return "";
        if (f.getStringWidth(s) / 1000f * sz <= maxW) return s;
        String t = s;
        while (t.length() > 0 && f.getStringWidth(t + "…") / 1000f * sz > maxW) t = t.substring(0, t.length() - 1);
        return t.isEmpty() ? "" : (t + "…");
    }
}
