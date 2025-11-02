package com.bcpraha.prj.sdsc.pl.controller.system;

import java.util.Calendar;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractUploadMediaController;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiImageFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;

/**
 * <p>
 * Title: {@link BCcSystemUpmediaController}
 * </p>
 * <p>
 * Description: System upload media controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 30.11.2016 11:06
 */
@Controller
@RequestMapping("/system")
public class BCcSystemUpmediaController extends BCcAbstractUploadMediaController {

	@Autowired
	private BCiImageFacade imageFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	/**
	 * Handles upload of a document.
	 *
	 * @param aModelMap model map with data
	 * @param aImage multipart file
	 * @param aImageCropDataITO image crop data ITO
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/insertImage" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void insertDocument(
			ModelMap aModelMap,
			@RequestParam("image") MultipartFile aImage,
			@RequestParam(value = "imageCropData", required = false) BCiImageCropDataITO aImageCropDataITO)
			throws Exception {

		BCigdDocumentITO newImageITO = new BCcgdDocumentITO();

		newImageITO.setDocumentData(aImage.getBytes());
		newImageITO.setCreateDate(Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, LocaleContextHolder.getLocale()).getTime());
		newImageITO.setDocumentExtension(BCsFileUtils.getFileExtension(aImage.getOriginalFilename()));
		newImageITO.setDocumentName(BCsFileUtils.getFileName(aImage.getOriginalFilename()));
		newImageITO.setTemporary(true);

		BCcDataId imageId = this.imageFacade.uploadImage(newImageITO, aImageCropDataITO);

		BCigdKeyValueOTO<BCcDataId, String> documentKeyValueOTO = new BCcgdKeyValueOTO<>();
		documentKeyValueOTO.setId(imageId);
		documentKeyValueOTO.setText(newImageITO.getDocumentName());

		getJsonSerializer().fillConvertedBasicData(aModelMap, documentKeyValueOTO);
	}

	/**
	 * Handles upload of a document.
	 *
	 * @param aModelMap model map with data
	 * @param aDocument multipart file
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/insertDocument" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void insertDocument(ModelMap aModelMap, @RequestParam("document") MultipartFile aDocument) throws Exception {

		Locale locale = LocaleContextHolder.getLocale();
		BCigdDocumentITO documentITO = new BCcgdDocumentITO();

		documentITO.setDocumentData(aDocument.getBytes());
		documentITO.setCreateDate(Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, locale).getTime());
		documentITO.setDocumentExtension(BCsFileUtils.getFileExtension(aDocument.getOriginalFilename()));
		documentITO.setDocumentName(BCsFileUtils.getFileName(aDocument.getOriginalFilename()));
		documentITO.setTemporary(true);

		BCcDataId documentId = this.documentFacade.uploadDocument(documentITO);

		BCigdKeyValueOTO<BCcDataId, String> documentKeyValueOTO = new BCcgdKeyValueOTO<>();
		documentKeyValueOTO.setId(documentId);
		documentKeyValueOTO.setText(documentITO.getDocumentName());

		getJsonSerializer().fillConvertedBasicData(aModelMap, documentKeyValueOTO);
	}
}
