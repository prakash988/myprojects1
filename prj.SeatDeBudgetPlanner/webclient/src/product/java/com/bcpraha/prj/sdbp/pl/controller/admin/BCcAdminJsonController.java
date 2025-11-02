package com.bcpraha.prj.sdbp.pl.controller.admin;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCcgdQuartzJobITO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiAdminFacade;

/**
 * <p>
 * Title: {@link BCcAdminJsonController}
 * </p>
 * <p>
 * Description: The admin JSON controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sreeraj.rajappan
 * @version $Rev$
 * @date 20-Dec-2016 4:39:16 pm
 */
@Controller
@RequestMapping("admin")
public class BCcAdminJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiAdminFacade adminFacade;

	/* Quartz job */

	/**
	 * Reads the quartz job browse view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readQuartzJobBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobBrowseView(
			ModelMap aModelMap) {

		BCiQuartzJobBrowseViewOTO quartzJobBrowseViewOTO = adminFacade.getQuartzJobBrowseView();
		getJsonSerializer().fillConvertedBasicData(aModelMap, quartzJobBrowseViewOTO);
	}

	/**
	 * Reads the quartz job detail
	 *
	 * @param aModelMap model map
	 * @param aQuartzJobId job id
	 */
	@RequestMapping(value = "/readQuartzJobDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobDetail(
			ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {

		BCiQuartzJobDetailOTO quartzJobDetailOTO = adminFacade.getQuartzJobDetail(aQuartzJobId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, quartzJobDetailOTO);
	}

	/**
	 * Modifies the quartz job
	 *
	 * @param aModelMap model map with data
	 * @param aQuartzJobITO modified quartz job data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyQuartzJob" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyQuartzJob(ModelMap aModelMap, @Valid BCcgdQuartzJobITO aQuartzJobITO, BindingResult aBindingResult) {
		adminFacade.modifyQuartJob(aQuartzJobITO);
	}

	/**
	 * Reads the quartz job detail
	 *
	 * @param aModelMap model map
	 * @param aQuartzJobId job id
	 */
	@RequestMapping(value = "/executeQuartzJob" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void executeQuartzJob(
			ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {

		adminFacade.executeQuartJob(aQuartzJobId);
	}

}
