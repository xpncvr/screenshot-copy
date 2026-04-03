package xpncvr.screenshot.copy;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.File;


public class Main implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("screenshotcopy");


	@Override
	public void onInitialize() {
		LOGGER.info("Screenshot Copy initialised");
    }


    static {
        System.setProperty("java.awt.headless", "false");
    }

    private static DataFlavor pngFlavor = new DataFlavor("image/png", "PNG Image");

    public static void copyImageToClipboard(java.nio.file.Path path) {
        new Thread(() -> {
            try {
                File file = path.toFile();

                BufferedImage image = ImageIO.read(file);
                if (image == null) {
                    LOGGER.error("Failed to copy image (error reading image)");
                }

                Transferable multiFlavorTransferable = new Transferable() {
                    @Override
                    public DataFlavor[] getTransferDataFlavors() {
                        return new DataFlavor[]{
                                pngFlavor,
                                DataFlavor.imageFlavor,
                                //DataFlavor.javaFileListFlavor
                        };
                    }

                    @Override
                    public boolean isDataFlavorSupported(DataFlavor flavor) {
                        for (DataFlavor f : getTransferDataFlavors()) {
                            if (f.equals(flavor)) return true;
                        }
                        return false;
                    }

                    @Override
                    public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
                        if ( flavor.equals(pngFlavor) || flavor.equals(DataFlavor.imageFlavor)) {
                            return image;
                        } /*else if (flavor.equals(DataFlavor.javaFileListFlavor)) {
                            return Collections.singletonList(file);
                        }*/
                        throw new UnsupportedFlavorException(flavor);
                    }
                };

                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(multiFlavorTransferable, null);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

}