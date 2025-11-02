package com.bcpraha.prj.sdbp.pl.controller.system;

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
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCiDocumentFacade;

/**
 * <p>
 * Title: {@link BCcSystemUpmediaController}
 * </p>
 * <p>
 * Description: System upload media controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author priyanka.khatawate
 * @date 09-08-2019 13:33
 */
@Controller
@RequestMapping("/system")
public class BCcSystemUpmediaController extends BCcAbstractUploadMediaController {

	@Autowired
	private BCiDocumentFacade documentFacade;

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

		String originalFilename = aDocument.getOriginalFilename();

		BCigdDocumentITO documentITO = new BCcgdDocumentITO();
		documentITO.setDocumentData(aDocument.getBytes());
		documentITO.setCreateDate(Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, locale).getTime());
		documentITO.setDocumentExtension(originalFilename == null ? null : BCsFileUtils.getFileExtension(originalFilename));
		documentITO.setDocumentName(originalFilename == null ? null : BCsFileUtils.getFileName(originalFilename));
		documentITO.setTemporary(true);

		BCcDataId documentId = this.documentFacade.uploadDocument(documentITO);

		BCigdKeyValueOTO<BCcDataId, String> documentKeyValueOTO = new BCcgdKeyValueOTO<>();
		documentKeyValueOTO.setId(documentId);
		documentKeyValueOTO.setText(documentITO.getDocumentName());

		getJsonSerializer().fillConvertedBasicData(aModelMap, documentKeyValueOTO);
	}
}

