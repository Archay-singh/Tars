package com.traffsys.component;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ImageCompressor {

	private final float QUALITY = 0.6f;
	private final int WIDTH = 140;
	private final int HEIGHT = 30;

	public byte[] compress(byte[] original) throws IOException {
		BufferedImage image = ImageIO.read(new ByteArrayInputStream(original));
		BufferedImage resized = fastResize(image, WIDTH, HEIGHT);
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		ImageWriter writer = ImageIO.getImageWritersByFormatName("jpg").next();
		ImageWriteParam param = writer.getDefaultWriteParam();

		param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
		param.setCompressionQuality(QUALITY);

		try (ImageOutputStream ios = ImageIO.createImageOutputStream(baos)) {
			writer.setOutput(ios);
			writer.write(null, new IIOImage(resized, null, null), param);
		} finally {
			writer.dispose();
		}
		return baos.toByteArray();
	}

	public static BufferedImage fastResize(BufferedImage src, int targetW, int targetH) {

		int type = BufferedImage.TYPE_INT_RGB;
		BufferedImage img = src;

		int w = src.getWidth();
		int h = src.getHeight();

		do {
			if (w > targetW)
				w /= 2;
			if (h > targetH)
				h /= 2;

			w = Math.max(w, targetW);
			h = Math.max(h, targetH);

			BufferedImage tmp = new BufferedImage(w, h, type);
			Graphics2D g2 = tmp.createGraphics();
			g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
			g2.drawImage(img, 0, 0, w, h, null);
			g2.dispose();

			img = tmp;

		} while (w != targetW || h != targetH);

		return img;
	}

	public static BufferedImage ultraFastResize(BufferedImage src, int targetW, int targetH) {
		BufferedImage dst = new BufferedImage(targetW, targetH, BufferedImage.TYPE_INT_RGB);
		Graphics2D g = dst.createGraphics();
		g.drawImage(src, 0, 0, targetW, targetH, null);
		g.dispose();
		return dst;
	}
}
