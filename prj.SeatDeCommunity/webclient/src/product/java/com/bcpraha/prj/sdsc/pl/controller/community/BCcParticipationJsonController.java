package com.bcpraha.prj.sdsc.pl.controller.community;

import java.io.InputStream;

import javax.servlet.ServletContext;
import javax.validation.Valid;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.spring.web.file.BCsFileHolderFactory;
import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.participation.BCiParticipationFacade;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocUserAgreementITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescExportDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcParticipationJsonController}
 * </p>
 * <p>
 * Description: Participation Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author adam.dressler
 * @date 17.01.2019 7:38
 */

@Controller
@RequestMapping(value = "/participation")
public class BCcParticipationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiParticipationFacade participationFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired(required = false)
	private ServletContext servletContext;

	private static final String BUSINESS_CONDITION_DIR = "/WEB-INF/data/businessCondition/";

	protected static final String DONW_EXTENSION_TYPE = ".downmedia";

	/**
	 * Reads the the view configuration for the member detail view
	 *
	 * @param aModelMap model map
	 * @param aMemberId member ID
	 */
	@RequestMapping(value = "/readParticipationViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readParticipationViewConfiguration(
			ModelMap aModelMap, @RequestParam(value = "memberId") BCcDataId aMemberId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.PARTICIPATION);

		participationFacade.modifyParticipationViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @param aTocCode aTocCode
	 * @throws Exception the exception
	 */
	@RequestMapping(value = "/readBusinessConditionsHtml" + EXTENSION_TYPE)
	public void readBusinessConditionsHtml(
			ModelMap aModelMap,
			@RequestParam(value = "tocCode") String aTocCode
	)
			throws Exception {
		String requiredPath = BUSINESS_CONDITION_DIR + aTocCode + "/html/" + "conditions"
				+ "."
				+ "html";

		InputStream inputStream = this.servletContext.getResourceAsStream(requiredPath);
		String html = IOUtils.toString(inputStream);

		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "html", html);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @throws Exception the exception
	 */
	@RequestMapping(value = "/readCarForm" + DONW_EXTENSION_TYPE)
	public void readCarForm(
			ModelMap aModelMap
	)
			throws Exception {

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentName("SEAT_Formular_Fahrzeuge_2019.pdf");

		documentOTO.setDocumentExtension("pdf");
		String requiredPath = BUSINESS_CONDITION_DIR + "SEAT_Formular_Fahrzeuge_2019"
				+ "."
				+ "pdf";

		InputStream inputStream = this.servletContext.getResourceAsStream(requiredPath);
		documentOTO.setDocumentData(IOUtils.toByteArray(inputStream));

		aModelMap.addAttribute(BCcMediaDownloadView.MEDIA_FILE, BCsFileHolderFactory.createFileHolderFromDocument(documentOTO));

		inputStream.close();
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @param aTocCode aTocCode
	 * @throws Exception the exception
	 */
	@RequestMapping(value = "/readBusinessConditions" + DONW_EXTENSION_TYPE)
	public void readBusinessConditions(
			ModelMap aModelMap,
			@RequestParam(value = "tocCode") String aTocCode
	)
			throws Exception {

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentName("verkauferwettbewerb.pdf");

		documentOTO.setDocumentExtension("pdf");
		String requiredPath = BUSINESS_CONDITION_DIR + aTocCode + "/data/" + "verkauferwettbewerb"
				+ "."
				+ "pdf";

		InputStream inputStream = this.servletContext.getResourceAsStream(requiredPath);
		documentOTO.setDocumentData(IOUtils.toByteArray(inputStream));

		aModelMap.addAttribute(BCcMediaDownloadView.MEDIA_FILE, BCsFileHolderFactory.createFileHolderFromDocument(documentOTO));

		inputStream.close();
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @param aEmail email
	 * @param aChangeTimeStamp changeTimeStamp
	 */
	@RequestMapping(value = "/modifySalesCompetitionEmail" + EXTENSION_TYPE)
	public void modifySalesCompetitionEmail(
			ModelMap aModelMap,
			@RequestParam(value = "email") String aEmail,
			@RequestParam(value = "changeTimeStamp") Long aChangeTimeStamp
	) {
		participationFacade.modifySalesCompetitionEmail(aEmail, aChangeTimeStamp);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 */
	@RequestMapping(value = "/readTocUserSummary" + EXTENSION_TYPE)
	public void readTocUserSummary(
			ModelMap aModelMap
	) {
		BCiTocUserSummaryOTO tocUserSummaryOTO = participationFacade.getTocUserSummary();

		getJsonSerializer().fillConvertedObject(aModelMap, tocUserSummaryOTO);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 */
	@RequestMapping(value = "/readTocUserAgreement" + EXTENSION_TYPE)
	public void readTocAgreement(
			ModelMap aModelMap
	) {
		BCiTocUserAgreementOTO tocUserAgreement = participationFacade.getTocUserAgreement();

		getJsonSerializer().fillConvertedObject(aModelMap, tocUserAgreement);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @param aSalesmanRegistrationITO salesmanRegistrationITO
	 */
	@RequestMapping(value = "/registerSalesman" + EXTENSION_TYPE)
	public void registerSalesman(
			ModelMap aModelMap,
			@Valid BCcgdSalesmanRegistrationITO aSalesmanRegistrationITO
	) {
		participationFacade.registerSalesman(aSalesmanRegistrationITO);
		sessionFacade.reloadLoggedUser();
	}

	/**
	 * reads user list report async process id
	 *
	 * @param aModelMap the model map
	 */
	@RequestMapping(value = "/readUserListReportAsyncProcess" + EXTENSION_TYPE)
	public void readUserListReportAsyncProcess(
			ModelMap aModelMap
	) {
		String processId = participationFacade.getUserListReportAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 * @param aUserAgreement the user agreement
	 */
	@RequestMapping(value = "/acceptTermOfConditions" + EXTENSION_TYPE)
	public void acceptTermOfConditions(
			ModelMap aModelMap,
			@Valid BCcgdTocUserAgreementITO aUserAgreement
	) {
		participationFacade.acceptTermOfConditions(aUserAgreement);
		sessionFacade.reloadLoggedUser();
	}

	/**
	 * Downloads business conditions
	 *
	 * @param aModelMap the model map
	 */
	@RequestMapping(value = "/rejectTermOfConditions" + EXTENSION_TYPE)
	public void rejectTermOfConditions(
			ModelMap aModelMap
	) {
		participationFacade.rejectTermOfConditions();
		sessionFacade.logout();
	}

	// --------------------------------------------------------------------------------
	//  USER LIST
	// --------------------------------------------------------------------------------

	/**
	 * Reads the the view configuration for the user list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readUserListViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.USER_LIST);

		participationFacade.modifyUserListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserListBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserListBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiUserBrowseViewOTO activityBrowseView = participationFacade.getUserBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, activityBrowseView);
	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserListBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserListBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = participationFacade.getUserBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Information for the user list grid-settings.
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserListBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserListBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnUserGridViewType viewType = BCnUserGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		participationFacade.modifyUserGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}
}