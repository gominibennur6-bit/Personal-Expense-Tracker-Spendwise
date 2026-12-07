package personalexpensetracker;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates a flashy, professional multi-resolution icon for Personal Expense Tracker.
 * Used both at runtime for JFrame title/taskbar icons and to export Windows .ico files.
 */
public final class AppIcon {

    private AppIcon() {}

    public static List<Image> getAppIcons() {
        List<Image> icons = new ArrayList<>();
        int[] sizes = {16, 32, 48, 64, 128, 256};
        for (int s : sizes) {
            icons.add(renderIcon(s));
        }
        return icons;
    }

    public static BufferedImage renderIcon(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        float pad = Math.max(1f, size * 0.04f);
        float box = size - (pad * 2f);
        float arc = size * 0.24f;

        // 1. Soft drop shadow for 3D depth
        if (size >= 32) {
            g2.setColor(new Color(15, 23, 42, 70));
            g2.fill(new RoundRectangle2D.Float(pad, pad + size * 0.025f, box, box, arc, arc));
        }

        // 2. Main squircle background (Rich Indigo -> Vivid Purple gradient)
        Shape squircle = new RoundRectangle2D.Float(pad, pad, box, box, arc, arc);
        GradientPaint bgGrad = new GradientPaint(
                pad, pad, new Color(79, 70, 229),
                size - pad, size - pad, new Color(30, 27, 75));
        g2.setPaint(bgGrad);
        g2.fill(squircle);

        // 3. Decorative glowing orbs inside clipped squircle
        Shape oldClip = g2.getClip();
        g2.setClip(squircle);

        // Top-right warm coral/gold glow
        g2.setPaint(new RadialGradientPaint(
                size * 0.82f, size * 0.18f, size * 0.55f,
                new float[]{0f, 1f},
                new Color[]{new Color(255, 107, 74, 170), new Color(255, 107, 74, 0)}));
        g2.fillOval((int) (size * 0.25f), (int) (-size * 0.25f), size, size);

        // Bottom-left emerald/teal glow
        g2.setPaint(new RadialGradientPaint(
                size * 0.2f, size * 0.85f, size * 0.55f,
                new float[]{0f, 1f},
                new Color[]{new Color(16, 185, 129, 150), new Color(16, 185, 129, 0)}));
        g2.fillOval((int) (-size * 0.2f), (int) (size * 0.35f), size, size);

        // Glossy top sheen
        GradientPaint gloss = new GradientPaint(
                0, pad, new Color(255, 255, 255, 75),
                0, size * 0.45f, new Color(255, 255, 255, 0));
        g2.setPaint(gloss);
        g2.fillRect(0, 0, size, (int) (size * 0.48f));

        // 4. Mini rising financial bars at bottom-right
        if (size >= 24) {
            Color[] barCols = {
                new Color(16, 185, 129, 210),
                new Color(56, 189, 248, 220),
                new Color(245, 158, 11, 230)
            };
            float bw = size * 0.085f;
            float gap = size * 0.035f;
            float baseBottom = size - pad - size * 0.10f;
            float startX = size - pad - size * 0.12f - (3 * bw + 2 * gap);
            float[] heights = {size * 0.14f, size * 0.22f, size * 0.31f};
            for (int i = 0; i < 3; i++) {
                g2.setColor(barCols[i]);
                g2.fill(new RoundRectangle2D.Float(
                        startX + i * (bw + gap), baseBottom - heights[i], bw, heights[i], bw * 0.5f, bw * 0.5f));
            }
        }

        g2.setClip(oldClip);

        // 5. Outer metallic gold/coral accent border
        float strokeW = Math.max(1.2f, size * 0.035f);
        g2.setStroke(new BasicStroke(strokeW));
        GradientPaint rimGrad = new GradientPaint(
                pad, pad, new Color(251, 191, 36),
                size - pad, size - pad, new Color(255, 107, 74));
        g2.setPaint(rimGrad);
        g2.draw(new RoundRectangle2D.Float(pad + strokeW / 2f, pad + strokeW / 2f,
                box - strokeW, box - strokeW, arc, arc));

        // 6. Center-left Golden/Coral Coin Badge with Bold White ₹
        float coinD = size * 0.52f;
        float coinX = size * 0.16f;
        float coinY = size * 0.18f;

        // Coin drop shadow
        g2.setColor(new Color(15, 23, 42, 95));
        g2.fillOval((int) coinX, (int) (coinY + size * 0.03f), (int) coinD, (int) coinD);

        // Coin gradient fill (Warm Amber -> Coral Orange)
        GradientPaint coinGrad = new GradientPaint(
                coinX, coinY, new Color(251, 191, 36),
                coinX + coinD, coinY + coinD, new Color(234, 88, 12));
        g2.setPaint(coinGrad);
        g2.fillOval((int) coinX, (int) coinY, (int) coinD, (int) coinD);

        // Inner coin highlight ring
        g2.setColor(new Color(255, 255, 255, 170));
        g2.setStroke(new BasicStroke(Math.max(1f, size * 0.02f)));
        g2.drawOval((int) (coinX + size * 0.02f), (int) (coinY + size * 0.02f),
                (int) (coinD - size * 0.04f), (int) (coinD - size * 0.04f));

        // Crisp ₹ Rupee symbol centered inside coin
        String rupee = "₹";
        int fontSize = Math.max(10, Math.round(coinD * 0.66f));
        g2.setFont(new Font("Segoe UI", Font.BOLD, fontSize));
        FontMetrics fm = g2.getFontMetrics();
        int tx = Math.round(coinX + (coinD - fm.stringWidth(rupee)) / 2f);
        int ty = Math.round(coinY + ((coinD - fm.getHeight()) / 2f) + fm.getAscent());

        g2.setColor(new Color(124, 45, 18, 130));
        g2.drawString(rupee, tx + Math.max(1, size / 64), ty + Math.max(1, size / 64));
        g2.setColor(Color.WHITE);
        g2.drawString(rupee, tx, ty);

        g2.dispose();
        return img;
    }

    /**
     * Exports PNG and multi-resolution Windows .ico file (16, 32, 48, 64, 128, 256 px).
     */
    public static void exportIconFiles(File pngFile, File icoFile) throws IOException {
        if (pngFile.getParentFile() != null) pngFile.getParentFile().mkdirs();
        if (icoFile.getParentFile() != null) icoFile.getParentFile().mkdirs();

        BufferedImage large = renderIcon(256);
        ImageIO.write(large, "png", pngFile);

        int[] icoSizes = {16, 32, 48, 64, 128, 256};
        byte[][] pngBlobs = new byte[icoSizes.length][];
        for (int i = 0; i < icoSizes.length; i++) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(renderIcon(icoSizes[i]), "png", baos);
            pngBlobs[i] = baos.toByteArray();
        }

        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(icoFile))) {
            // ICONDIR header (6 bytes, little-endian)
            writeShortLE(out, 0);                 // Reserved
            writeShortLE(out, 1);                 // Type 1 = Icon
            writeShortLE(out, icoSizes.length);   // Image count

            int offset = 6 + (16 * icoSizes.length);
            for (int i = 0; i < icoSizes.length; i++) {
                int dim = icoSizes[i] >= 256 ? 0 : icoSizes[i];
                out.writeByte(dim);               // Width (0 means 256)
                out.writeByte(dim);               // Height (0 means 256)
                out.writeByte(0);                 // Color palette count
                out.writeByte(0);                 // Reserved
                writeShortLE(out, 1);             // Color planes
                writeShortLE(out, 32);            // Bits per pixel
                writeIntLE(out, pngBlobs[i].length);
                writeIntLE(out, offset);
                offset += pngBlobs[i].length;
            }

            for (byte[] blob : pngBlobs) {
                out.write(blob);
            }
        }
    }

    private static void writeShortLE(DataOutputStream out, int v) throws IOException {
        out.writeByte(v & 0xFF);
        out.writeByte((v >> 8) & 0xFF);
    }

    private static void writeIntLE(DataOutputStream out, int v) throws IOException {
        out.writeByte(v & 0xFF);
        out.writeByte((v >> 8) & 0xFF);
        out.writeByte((v >> 16) & 0xFF);
        out.writeByte((v >> 24) & 0xFF);
    }

    public static void main(String[] args) throws Exception {
        String outDir = args.length > 0 ? args[0] : "assets";
        File png = new File(outDir, "app_icon.png");
        File ico = new File(outDir, "app.ico");
        exportIconFiles(png, ico);
        System.out.println("Exported icon files: " + png.getAbsolutePath() + " & " + ico.getAbsolutePath());
    }
}
