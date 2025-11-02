package com.bcpraha.prj.hdsm.pl.controller.admin;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBenutzerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdChangedBenutzerITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcAdminJsonController}
 * </p>
 * <p>
 * Description: Controller for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:07:52
 */

@Controller
@RequestMapping(value = "/admin")
public class BCcAdminJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiAdminFacade adminFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read users.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		BCiBenutzerBrowseViewOTO benutzerBrowseView = this.adminFacade.getBenutzerBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, benutzerBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {
		BCnBenutzerGridViewType viewType = BCnBenutzerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyBenutzerGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read user data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.adminFacade.getBenutzerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get admin detail.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readAdminDetail" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAdminDetail(ModelMap aModelMap) throws Exception {
		BCiAdminManagementPermissionOTO adminViewsPermissionLevel = adminFacade.getAdminViewsPermissionLevel();
		getJsonSerializer().fillConvertedBasicData(aModelMap, adminViewsPermissionLevel);
	}

	/**
	 * Get user detail
	 *
	 * @param aModelMap map with output data
	 * @param aIdBenutzer user ID
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerDetail" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerDetail(ModelMap aModelMap, @RequestParam(value = "idBenutzer") Long aIdBenutzer) throws Exception {
		BCiBenutzerDetailOTO benutzerDetailOTO = this.adminFacade.getBenutzerDetail(aIdBenutzer);
		getJsonSerializer().fillConvertedBasicData(aModelMap, benutzerDetailOTO);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap map with output data
	 * @param aIdBenutzer User id
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerRollen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerRollen(
			ModelMap aModelMap,
			@RequestParam(value = "idBenutzer") Long aIdBenutzer) throws Exception {
		List<BCiKeyValueOTO<String, String>> availableBenutzerRollenList = this.adminFacade.getVisibleBenutzerRolleList(aIdBenutzer);
		getJsonSerializer().fillConvertedList(aModelMap, availableBenutzerRollenList);
	}

	/**
	 * Gets available user districts for user
	 *
	 * @param aModelMap map with output data
	 * @param aIdBenutzer User id
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerDistrikte(
			ModelMap aModelMap,
			@RequestParam(value = "idBenutzer") Long aIdBenutzer) throws Exception {
		List<BCiDistriktOTO> availableBenutzerDistrikteList = this.adminFacade.getAvailableDistrictList(aIdBenutzer);
		getJsonSerializer().fillConvertedList(aModelMap, availableBenutzerDistrikteList);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap map with output data
	 * @param aIdBenutzer User id
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerRegionen(
			ModelMap aModelMap,
			@RequestParam(value = "idBenutzer") Long aIdBenutzer) throws Exception {
		List<BCiRegionOTO> availableBenutzerRegionenList = this.adminFacade.getAvailableRegionList(aIdBenutzer);
		getJsonSerializer().fillConvertedList(aModelMap, availableBenutzerRegionenList);
	}

	/**
	 * Gets available dealers
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBenutzerBrowseDealers" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerBrowseDealers(
			ModelMap aModelMap) throws Exception {
		List<BCiKeyValueOTO<Long, String>> availableBenutzerBrowseDealersList = this.adminFacade.getHaendlerArtList();
		getJsonSerializer().fillConvertedList(aModelMap, availableBenutzerBrowseDealersList);
	}

	/**
	 * Modify user
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBenutzerITO Changed user data
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/updateBenutzer" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void updateBenutzer(ModelMap aModelMap, @Valid BCcgdChangedBenutzerITO aChangedBenutzerITO, BindingResult aBindingResult) throws Exception {
		this.adminFacade.modifyBenutzer(aChangedBenutzerITO);
	}
}
