package com.bcpraha.prj.hdsm.pl.controller.system;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCcgdQuartzJobITO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customers.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.prj.hdsm.bl.facade.system.BCiEnumFacade;
import com.bcpraha.prj.hdsm.bl.facade.system.BCiNachrichtFacade;
import com.bcpraha.prj.hdsm.bl.facade.system.BCiSystemFacade;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiDatenverarbeitungDatenstandOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;

/**
 * <p>
 * Title: {@link BCcSystemJsonController}
 * </p>
 * <p>
 * Description: System-specific controller handlers.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev: $
 * @date 3.9.2010 15:06:10
 */
@Controller
@RequestMapping("system")
public class BCcSystemJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiEnumFacade enumFacade;

	@Autowired
	private BCiNachrichtFacade nachrichtFacade;

	@Autowired
	private BCiSystemFacade systemFacade;

	/**
	 * Load data for combobox type of enum.
	 *
	 * @param aModelMap map with output data
	 * @param aEnumName name of the enum
	 */
	@RequestMapping(value = "/readEnumDataList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void loadEnumCombo(ModelMap aModelMap, @RequestParam(value = "enumName", required = true) String aEnumName) {
		List<BCiLocalizedEnumOTO> resultDataList = enumFacade.getEnumPropertiesList(aEnumName);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

//	/**
//	 * Modify user password.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aOriginalPassword original user password
//	 * @param aNewPassword a new password
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/updatePassword" + EXTENSION_TYPE, method = RequestMethod.GET)
//	public void updatePassword(
//			ModelMap aModelMap,
//			@RequestParam(value = "originalPassword") String aOriginalPassword,
//			@RequestParam(value = "newPassword") String aNewPassword) throws Exception {
//		this.systemFacade.changeUserPassword(aOriginalPassword, aNewPassword);
//	}

	/**
	 * Confirms the system message for logged user
	 *
	 * @param aModelMap        map with output data
	 * @param aSystemMessageId Identifier of the system message
	 */
	@RequestMapping(value = "/confirmSystemMessage" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void confirmSystemMessage(ModelMap aModelMap, @RequestParam(value = "systemMessageId") final Long aSystemMessageId) {
		this.systemFacade.confirmSystemMessage(aSystemMessageId);
	}

	/**
	 * Get Datenstand
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getDatenstand" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void confirmSystemMessage(ModelMap aModelMap) {
		BCiDatenverarbeitungDatenstandOTO datenstandOTO = this.systemFacade.getDatenstand();
		getJsonSerializer().fillConvertedObject(aModelMap, datenstandOTO);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHomeNachricht" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHomeNachricht(
			ModelMap aModelMap) throws Exception {
		String processId = this.nachrichtFacade.getHomeNachricht();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap     map with output data
	 * @param aNachrichtITO nachricht ITO
	 * @param aBindingResult binding result
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/updateNachricht" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void updateNachricht(
			ModelMap aModelMap,
			@Valid BCcgdNachrichtITO aNachrichtITO,
			BindingResult aBindingResult) throws Exception {
		this.nachrichtFacade.saveNachricht(aNachrichtITO);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readNachricht" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readNachricht(
			ModelMap aModelMap) throws Exception {
		BCiNachrichtOTO nachricht = this.nachrichtFacade.getNachricht();
		getJsonSerializer().fillConvertedBasicData(aModelMap, nachricht);
	}

	// QUARTZ JOBS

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

		BCiQuartzJobBrowseViewOTO quartzJobBrowseViewOTO = this.systemFacade.getQuartzJobBrowseView();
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

		BCiQuartzJobDetailOTO quartzJobDetailOTO = this.systemFacade.getQuartzJobDetail(aQuartzJobId);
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
		this.systemFacade.modifyQuartJob(aQuartzJobITO);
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

		this.systemFacade.executeQuartJob(aQuartzJobId);
	}
}
