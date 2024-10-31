package Fuente;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class ManagerFuente {
    private Font customFont;

    public ManagerFuente() {
        loadFont();
    }
    
    private void loadFont() {
        try {
        	File fontFile = new File("src/Fuente/prstartk.ttf");
        	customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            // En caso de error, usar una fuente del sistema
            customFont = new Font("Arial", Font.PLAIN, 12);
        }
    }

    public Font getFont(float size) {
        return customFont.deriveFont(size);
    }
}