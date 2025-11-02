package com.bcpraha.prj.sdsc.bl.facade.resource;

import net.coobird.thumbnailator.Thumbnails;
import net.coobird.thumbnailator.geometry.Positions;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Base64;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCcImageTOResolver}
 * </p>
 * <p>
 * Description: Image TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1665 $
 * @date 18.10.2016 16:34:30
 */
@Service
public class BCcImageTOResolver extends BCcCommonTOResolver implements BCiImageTOResolver {

	@Autowired
	private BCcImageTOHelper imageTOHelper;

	@Override
	public BCiDocumentOTO getImage(BCcDataId aImageId, BCnImageType aImageType) {
		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcImageEO imageEO = resourceDAO.getImage(aImageId);

		Collection<BCcResponsiveImageEO> responsiveImageCollection = imageEO.getResponsiveImageCollection();
		BCcResponsiveImageEO responsiveImageEO = responsiveImageCollection.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getImageType(), aImageType))
				.findFirst()
				.orElse(responsiveImageCollection.stream()
						.max(Comparator.comparing(BCcResponsiveImageEO::getImageType))
						.orElseThrow(() -> new IllegalStateException("The image [" + aImageId + "] doesn't contain any data!")));

		BCiDocumentOTO imageOTO = imageTOHelper.fillDocumentOTO(new BCcgdDocumentOTO(), responsiveImageEO);
		return imageOTO;
	}

	@Override
	public BCcImageEO uploadImage(
			BCiSessionUser aSessionUser,
			BCiDocumentITO aNewImageITO,
			BCiImageCropDataITO aImageCropDataITO,
			BCnImageType... aImageTypes) {

		String imageFileName = resolveImageFileName(aNewImageITO.getDocumentName(), aNewImageITO.getDocumentExtension());

		BCcImageEO imageEO = uploadImage(
				imageFileName,
				aNewImageITO.getDocumentData(),
				aImageCropDataITO,
				aImageTypes);

		return imageEO;
	}

	@Override
	public BCcImageEO uploadBase64Image(String aBase64ImageData, String aImageName, BCnImageType... aImageTypes) {

		String[] splittedBase64Info = aBase64ImageData.split(",");
		if (splittedBase64Info.length < 2 || !StringUtils.startsWith(splittedBase64Info[0], "data:image")) {
			return null;
		}

		String documentExtension;
		if ("data:image/jpeg;base64".equals(splittedBase64Info[0])) {
			documentExtension = "jpeg";
		}
		else if ("data:image/png;base64".equals(splittedBase64Info[0])) {
			documentExtension = "png";
		}
		else {
			documentExtension = "jpg";
		}

		String imageFileName = resolveImageFileName(aImageName, documentExtension);
		byte[] imageData = Base64.getDecoder().decode(splittedBase64Info[1]);

		BCcImageEO imageEO = uploadImage(
				imageFileName,
				imageData,
				null,
				aImageTypes);

		return imageEO;
	}

	/**
	 * Uploads new image
	 *
	 * @param aImageFileName the image file name
	 * @param aImageData the image data
	 * @param aImageCropDataITO the image crop data
	 * @param aImageTypes Required image types. If <code>null</code> or empty, all image types will be
	 * 		generated
	 * @return the uploaded image (EO)
	 */
	private BCcImageEO uploadImage(
			String aImageFileName,
			byte[] aImageData,
			BCiImageCropDataITO aImageCropDataITO,
			BCnImageType... aImageTypes) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcImageEO imageEO = new BCcImageEO();

		imageEO.setFileName(aImageFileName);
		imageEO.setTemporal(false);

		imageEO = resourceDAO.insertImage(imageEO);

		BCnImageType[] imageTypes = aImageTypes;
		if ((imageTypes == null) || (imageTypes.length == 0)) {
			imageTypes = BCnImageType.values();
		}

		for (BCnImageType imageType : imageTypes) {

			int width = imageType.getWidth();
			int height = imageType.getHeight();

			InputStream inputStream = new ByteArrayInputStream(aImageData);

			byte[] convertedImageData;
			int imageWidth;
			int imageHeight;

			try {

				if (aImageCropDataITO == null) {

					BufferedImage bufferedImage = ImageIO.read(inputStream);

					if ((width != -1 && bufferedImage.getWidth() > width) || (height != -1 && bufferedImage.getHeight() > height)) {
						inputStream.reset();
						ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

						Thumbnails.of(inputStream)
								.size(width, height)
								.toOutputStream(outputStream);

						convertedImageData = outputStream.toByteArray();
					}
					else {
						convertedImageData = aImageData;
					}
				}
				else {

					int cropWidth = aImageCropDataITO.getWidth();
					int cropHeight = aImageCropDataITO.getHeight();

					if (width == -1) {
						width = cropWidth;
					}
					if (height == -1) {
						height = cropHeight;
					}

					double scale = cropWidth > width || cropHeight > height ? Math.min((double) width / cropWidth, (double) height / cropHeight) : 1;

					ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

					Thumbnails.of(inputStream)
							.scale(scale)
							.sourceRegion(aImageCropDataITO.getX(), aImageCropDataITO.getY(), cropWidth, cropHeight)
							.toOutputStream(outputStream);

					convertedImageData = outputStream.toByteArray();
				}

				InputStream convertedImageInputStream = new ByteArrayInputStream(convertedImageData);
				BufferedImage bufferedImage = ImageIO.read(convertedImageInputStream);
				imageWidth = bufferedImage.getWidth();
				imageHeight = bufferedImage.getHeight();
			}
			catch (IOException ex) {
				throw new BCxFatalException("Image conversion fails!", ex);
			}

			BCcResponsiveImageEO responsiveImageEO = new BCcResponsiveImageEO();
			responsiveImageEO.setImage(imageEO);

			imageTOHelper.handleResponsiveImage(responsiveImageEO, imageType, convertedImageData, imageWidth, imageHeight);

			resourceDAO.insertResponsiveImage(responsiveImageEO);
		}

		return imageEO;
	}

	@Override
	public BCcImageEO createThumbnail(BCiSessionUser aSessionUser, BCcImageEO aImageEO) {

		Collection<BCcResponsiveImageEO> responsiveImageCollection = aImageEO.getResponsiveImageCollection();

		if (responsiveImageCollection.isEmpty()) {
			throw new IllegalStateException("Responsive image collection can't be empty!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		String outputFormat = resolveImageOutputFormat(aImageEO);
		String fileName = StringUtils.defaultIfEmpty(FilenameUtils.removeExtension(aImageEO.getFileName()), StringUtils.EMPTY);

		fileName = "thumb-" + fileName + "." + outputFormat;

		BCcImageEO newImageEO = new BCcImageEO();
		newImageEO.setFileName("thumb-" + fileName);
		newImageEO.setTemporal(false);
		newImageEO = resourceDAO.insertImage(newImageEO);

		Map<BCnImageType, BCcResponsiveImageEO> responsiveImageMap = responsiveImageCollection.stream()
				.collect(Collectors.toMap(BCcResponsiveImageEO::getImageType, r -> r));

		BCcResponsiveImageEO responsiveImageEO;
		if (responsiveImageMap.containsKey(BCnImageType.ORIGINAL)) {
			responsiveImageEO = responsiveImageMap.get(BCnImageType.ORIGINAL);
		}
		else if (responsiveImageMap.containsKey(BCnImageType.LARGE)) {
			responsiveImageEO = responsiveImageMap.get(BCnImageType.LARGE);
		}
		else if (responsiveImageMap.containsKey(BCnImageType.MEDIUM)) {
			responsiveImageEO = responsiveImageMap.get(BCnImageType.MEDIUM);
		}
		else if (responsiveImageMap.containsKey(BCnImageType.SMALL)) {
			responsiveImageEO = responsiveImageMap.get(BCnImageType.SMALL);
		}
		else {
			throw new IllegalStateException("Unknown image type!");
		}

		try {
			byte[] imageData = BCsCommonDaoUtils.decodeResourceBinaryData(responsiveImageEO.getResourceData());

			if (imageData == null) {
				return aImageEO;
			}

			BufferedImage bufferedImage = resizeImageDataByRation(imageData, 4, 3);

			BCnImageType[] imageTypes = BCnImageType.values();
			for (BCnImageType imageType : imageTypes) {

				int width = imageType.getWidth();
				int height = imageType.getHeight();

				BufferedImage convertedImage;
				if ((width != -1 && bufferedImage.getWidth() > width) || (height != -1 && bufferedImage.getHeight() > height)) {
					convertedImage = Thumbnails.of(bufferedImage)
							.size(width, height)
							.keepAspectRatio(true)
							.asBufferedImage();
				}
				else {
					convertedImage = bufferedImage;
				}

				ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
				ImageIO.write(convertedImage, outputFormat, outputStream);
				byte[] convertedImageData = outputStream.toByteArray();

				BCcResponsiveImageEO newResponsiveImageEO = new BCcResponsiveImageEO();
				newResponsiveImageEO.setImage(newImageEO);

				imageTOHelper.handleResponsiveImage(
						newResponsiveImageEO,
						imageType,
						convertedImageData,
						convertedImage.getWidth(),
						convertedImage.getHeight());
				resourceDAO.insertResponsiveImage(newResponsiveImageEO);
			}
		}
		catch (IOException ex) {
			throw new BCxFatalException("Image conversion fails!", ex);
		}
		return newImageEO;
	}

	private String resolveImageOutputFormat(BCcImageEO aImageEO) {
		/* there are some issues with color channels for png */
		String extension = FilenameUtils.getExtension(aImageEO.getFileName());
		if (!"png".equals(extension)) {
			return "jpg";
		}
		return extension;
	}

	private BufferedImage resizeImageDataByRation(byte[] aImageData, int aWidthRation, int aHeightRation) throws IOException {
		ByteArrayInputStream imageInputStream = new ByteArrayInputStream(aImageData);
		BufferedImage bufferedImage = ImageIO.read(imageInputStream);

		int imageWidth = bufferedImage.getWidth();
		int imageHeight = bufferedImage.getHeight();

		BigDecimal i = BigDecimal.valueOf(imageWidth / (double) aWidthRation);
		BigDecimal j = BigDecimal.valueOf(imageHeight / (double) aHeightRation);

		if (i.compareTo(j) > 0) {
			BigDecimal widthRation = BigDecimal.valueOf(aWidthRation);
			imageWidth = BCsCommonUtils.multiplyBigDecimals(j, widthRation, 2, false).intValue();
		}
		else if (i.compareTo(j) < 0) {
			BigDecimal heightRation = BigDecimal.valueOf(aHeightRation);
			imageWidth = BCsCommonUtils.multiplyBigDecimals(i, heightRation, 2, false).intValue();
		}

		BufferedImage outBufferedImage;
		if (i.compareTo(j) == 0) {
			outBufferedImage = bufferedImage;
		}
		else {
			outBufferedImage = Thumbnails.of(bufferedImage)
					.size(imageWidth, imageHeight)
					.crop(Positions.CENTER)
					.asBufferedImage();
		}

		return outBufferedImage;
	}

	private String resolveImageFileName(String aDocumentName, String aDocumentExtension) {
		String fileName = "";
		if (StringUtils.isNotEmpty(aDocumentName)) {
			fileName += aDocumentName;
		}
		if (StringUtils.isNotEmpty(aDocumentExtension)) {
			fileName += "." + aDocumentExtension;
		}

		return fileName;
	}

}
