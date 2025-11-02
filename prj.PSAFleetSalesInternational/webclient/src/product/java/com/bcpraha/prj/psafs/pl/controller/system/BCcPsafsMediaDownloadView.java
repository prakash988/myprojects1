package com.bcpraha.prj.psafs.pl.controller.system;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;

/**
 * <p>
 * Title: {@link BCcPsafsMediaDownloadView}
 * </p>
 * <p>
 * Description: PSAFS Media download view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.10.2023 9:35
 */
public class BCcPsafsMediaDownloadView extends BCcMediaDownloadView {

	@Override
	protected void renderMergedOutputModel(
			Map<String, Object> aModel, HttpServletRequest aRequest, HttpServletResponse aResponse) throws Exception {

		aResponse.setHeader("Cache-Control", "no-store");
		aResponse.setHeader("Pragma", "no-cache");
		aResponse.setDateHeader("Expires", 0);

		super.renderMergedOutputModel(aModel, aRequest, aResponse);

	}

}
