package com.bcpraha.prj.sdsc.pl.controller.community;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiActivityFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcActivityJsonController}
 * </p>
 * <p>
 * Description: Activity JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 07.12.2016 13:47
 */
@Controller
@RequestMapping(value = "/activity")
public class BCcActivityJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiActivityFacade activityFacade;

	/**
	 * Reads the activity browse view
	 *
	 * @param aModelMap model map
	 * @param aMemberId topic ID
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 */
	@RequestMapping(value = "/readActivityBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readArticleBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "memberId", required = false) BCcDataId aMemberId,
			@RequestParam(value = "startIndex", required = false) Integer aStartIndex,
			@RequestParam(value = "recordCount", required = false) Integer aRecordCount) {

		BCiCommunityActivityBrowseViewOTO activityBrowseView = activityFacade.getActivityBrowseView(
				aMemberId,
				aStartIndex,
				aRecordCount);

		getJsonSerializer().fillConvertedBasicData(aModelMap, activityBrowseView);
	}
}
