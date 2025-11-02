package com.bcpraha.prj.hdsm.pl.controller.anfrage;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractDownloadMediaController;
import com.bcpraha.common.spring.web.file.BCsFileHolderFactory;
import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;
import com.bcpraha.prj.hdsm.bl.facade.anfrage.BCiAnfrageFacade;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageBasicInfoRequestITO;

/**
 * <p>
 * Title: {@link BCcAnfrageDownloadMediaController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 25-10-2023 17:06
 */
@Controller
@RequestMapping(value = "/anfrage")
public class BCcAnfrageDownloadMediaController extends BCcAbstractDownloadMediaController {


	@Autowired
	private BCiAnfrageFacade anfrageFacade;

	/**
	 * Sample document as input for the import routine.
	 *
	 * @param aModelMap model map to fill in
	 * @param aRequest request from PL for Kulanz detail
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSampleDocument4Import" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSampleDocument4Import(ModelMap aModelMap, @Valid BCcgdAnfrageBasicInfoRequestITO aRequest, BindingResult aBindingResult) {
		BCiDocumentOTO resultData = anfrageFacade.getSampleDocument4Import(aRequest);
		aModelMap.addAttribute(BCcMediaDownloadView.MEDIA_FILE, BCsFileHolderFactory.createFileHolderFromDocument(resultData));
	}
}
