package com.bcpraha.prj.hdsm.pl.controller.reportarchiv;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractDownloadMediaController;
import com.bcpraha.common.spring.web.file.BCsFileHolderFactory;
import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;
import com.bcpraha.prj.hdsm.bl.facade.reportarchiv.BCiReportArchivFacade;

/**
 * <p>
 * Title: {@link BCcReportArchivDownloadMediaController}
 * </p>
 * <p>
 * Description: Controller for "ReportArchiv" - download media.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vladislav.kostka
 * @date 24. 7. 2019 15:27
 */

@Controller
@RequestMapping(value = "/reportArchiv")
public class BCcReportArchivDownloadMediaController extends BCcAbstractDownloadMediaController {

	@Autowired
	private BCiReportArchivFacade reportArchivFacade;

	/**
	 * Read Report Archive document.
	 *
	 * @param aModelMap map with output data
	 * @param aIdReportArchiv filter id
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseReportDocument" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseReportDocument(ModelMap aModelMap, @RequestParam("id") Long aIdReportArchiv)
			throws Exception {
		BCiDocumentOTO document = this.reportArchivFacade.getReportDocument(aIdReportArchiv);
		aModelMap.addAttribute(BCcMediaDownloadView.MEDIA_FILE, BCsFileHolderFactory.createFileHolderFromDocument(document));
	}

}
