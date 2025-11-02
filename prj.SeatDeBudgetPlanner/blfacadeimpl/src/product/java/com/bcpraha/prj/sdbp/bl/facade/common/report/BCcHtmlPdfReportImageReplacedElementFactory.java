package com.bcpraha.prj.sdbp.bl.facade.common.report;

import java.io.InputStream;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;
import org.xhtmlrenderer.extend.FSImage;
import org.xhtmlrenderer.extend.ReplacedElement;
import org.xhtmlrenderer.extend.ReplacedElementFactory;
import org.xhtmlrenderer.extend.UserAgentCallback;
import org.xhtmlrenderer.layout.LayoutContext;
import org.xhtmlrenderer.pdf.ITextFSImage;
import org.xhtmlrenderer.pdf.ITextImageElement;
import org.xhtmlrenderer.pdf.ITextOutputDevice;
import org.xhtmlrenderer.pdf.ITextReplacedElementFactory;
import org.xhtmlrenderer.render.BlockBox;

import com.lowagie.text.Image;

/**
 * <p>
 * Title: {@link BCcHtmlPdfReportImageReplacedElementFactory}
 * </p>
 * <p>
 * Description: Html pdf report image replaced element factory
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.11.2017 15:33
 */
public class BCcHtmlPdfReportImageReplacedElementFactory extends ITextReplacedElementFactory implements ReplacedElementFactory {

	private static final Integer MAX_IMAGE_WIDTH = 500;

	private static final Integer MAX_IMAGE_HEIGHT = 800;

	private final double dotsPerPoint;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * @param aOutputDevice output device
	 */
	public BCcHtmlPdfReportImageReplacedElementFactory(
			ITextOutputDevice aOutputDevice) {
		super(aOutputDevice);
		dotsPerPoint = aOutputDevice.getDotsPerPoint();
	}

	@Override
	public ReplacedElement createReplacedElement(
			LayoutContext aLayoutContext, BlockBox aBlockBox, UserAgentCallback aUserAgentCallback, int aWidth, int aHeight) {
		Element element = aBlockBox.getElement();
		if (element == null) {
			return null;
		}

		String nodeName = element.getNodeName();
		if ("img".equals(nodeName)) {
			String src = element.getAttribute("src");

			FSImage fsImage = loadImage(src);
			if (fsImage != null) {
				if (aWidth != -1 || aHeight != -1) {
					fsImage.scale(aWidth, aHeight);
				}

				scaleImageToPage(fsImage);
				return new ITextImageElement(fsImage);
			}
		}

		return super.createReplacedElement(aLayoutContext, aBlockBox, aUserAgentCallback, aWidth, aHeight);
	}

	private FSImage loadImage(String aSrc) {

		if (StringUtils.isEmpty(aSrc)) {
			return null;
		}

		Image image;
		try {
			InputStream imageStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(aSrc);
			if (imageStream == null) {
				log.error("Resource not found: " + aSrc);
				return null;
			}
			byte[] imageBytes = IOUtils.toByteArray(imageStream);
			image = Image.getInstance(imageBytes);
			image.scaleAbsolute((float) (image.getPlainWidth() * dotsPerPoint), (float) (image.getPlainHeight() * dotsPerPoint));

		}
		catch (Exception e) {
			log.error("Image could not be loaded! [" + aSrc + "]", e);
			return null;
		}

		FSImage fsImage = new ITextFSImage(image);
		return fsImage;

	}

	/**
	 * Scales the image
	 *
	 * @param aFsImage the image
	 */
	public void scaleImageToPage(FSImage aFsImage) {

		int width = aFsImage.getWidth();
		int height = aFsImage.getHeight();

		int maxWidth = (int) (dotsPerPoint * MAX_IMAGE_WIDTH);
		int maxHeight = (int) (dotsPerPoint * MAX_IMAGE_HEIGHT);
		int newWidth = width;
		int newHeight = height;

		if (width > maxWidth) {
			newWidth = maxWidth;
			newHeight = (newWidth * height) / width;
		}

		if (newHeight > maxHeight) {
			newHeight = maxHeight;
			newWidth = (newHeight * width) / height;
		}

		aFsImage.scale(newWidth, newHeight);
	}

}
