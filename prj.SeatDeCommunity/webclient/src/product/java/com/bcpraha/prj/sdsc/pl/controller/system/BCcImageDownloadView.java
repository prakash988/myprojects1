package com.bcpraha.prj.sdsc.pl.controller.system;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;

/**
 * <p>
 * Title: {@link BCcImageDownloadView}
 * </p>
 * <p>
 * Description: Image download view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2019 15:58
 */
@Service
public class BCcImageDownloadView extends BCcMediaDownloadView {

	@Override
	protected void renderMergedOutputModel(
			Map<String, Object> aModel, HttpServletRequest aRequest, HttpServletResponse aResponse) throws Exception {
		aResponse.setHeader("Cache-Control", "max-age=86400, public");
		super.renderMergedOutputModel(aModel, aRequest, aResponse);

	}
}
