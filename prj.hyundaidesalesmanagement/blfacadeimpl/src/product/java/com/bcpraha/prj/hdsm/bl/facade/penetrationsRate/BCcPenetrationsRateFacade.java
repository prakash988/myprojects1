package com.bcpraha.prj.hdsm.bl.facade.penetrationsRate;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnPenetrationsRateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRateColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRateNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCiPenetrationsRateCore;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCiPenetrationsRateSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCiPenetrationsRateTOHelper;
import com.bcpraha.prj.hdsm.bl.core.common.BCiRegionDistrictCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerBasicInfoData;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateFahrzeugeBrowseExportOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRatePortletDataItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRatePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateReportOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletDataItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.penetrationsRate.BCiPenetrationsRateDAO;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateFacade}
 * </p>
 * <p>
 * Description: penetrationsRate Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@Transactional
@Service
public class BCcPenetrationsRateFacade extends BCcCommonFacade implements BCiPenetrationsRateFacade {

	private static Integer BENOETIGTE_RATE = 60;

	protected static final String REPORT_SPACE_FOR_NAME_REGION = "  ";
	protected static final String REPORT_SPACE_FOR_NAME_DISTRIKT = "   ";
	protected static final String REPORT_SPACE_FOR_NAME_HAENDLER = "     ";
	protected static final String REPORT_SPACE_FOR_NAME_GROUP_MODEL = "       ";
	protected static final String REPORT_SPACE_FOR_NAME_MODELL = "        ";

	@Autowired
	private BCiDaoManager daoManager;
	@Autowired
	private BCiPenetrationsRateTOHelper penetrationsRateTOHelper;
	@Autowired
	private BCiAdminTOHelper adminTOHelper;
	@Autowired
	private BCiHaendlerCore haendlerCore;
	@Autowired
	private BCiRegionDistrictCore regionDistrictCore;
	@Autowired
	private BCiHaendlerTOHelper haendlerTOHelper;
	@Autowired
	private BCiPenetrationsRateSecurityResolver securityResolver;
	@Autowired
	private BCiPenetrationsRateCore penetrationsRateCore;
	@Autowired
	private BCcPenetrationsRateService penetrationsRateService;
	@Autowired
	private BCcPenetrationsRateFahrzeugBrowseExportService penetrationsRateFahrzeugBrowseExportService;

	private void checkFilterObj(BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		if (aFilterObj.getStatusDatum() == null || aFilterObj.getColumnType() == null) {
			throw BCsExceptionFactory.illegalArgumentException("Invalid argument.", null);
		}
	}

	/**
	 * Get browse view for the haendlers
	 *
	 * @param aDataFilter Data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return browse view for the haendlers
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public BCiPenetrationsRateFahrzeugeBrowseViewOTO getFahrzeugeBrowseView(
			BCiDataFilterITO<?> aDataFilter,
			BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiPenetrationsRateDAO baDao = daoManager.gePenetrationsRateDAO();

		List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> items = baDao.getFahrzeugeItemList(aDataFilter, aFilterObj, false);
		Long itemCount = baDao.getFahrzeugeItemCount(aDataFilter, aFilterObj);

		BCnPermissionLevel penetrationsRateFahrzeugeListExportPermissionLevel = securityResolver.resolvePenetrationsRateViewingPermissionLevel(
				sessionBenutzer);

		return penetrationsRateTOHelper.fillBrowseViewOTO(
				new BCcgdPenetrationsRateFahrzeugeBrowseViewOTO(),
				items,
				itemCount,
				penetrationsRateFahrzeugeListExportPermissionLevel);

	}

	/**
	 * @param aFilter data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return process identifier.
	 */
	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public String getFahrzeugeBrowseExportAsyncProcess(
			BCiExportDataFilterITO<?> aFilter,
			BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask ->
						createpenetrationsRateFahrzeugeBrowseExport(
								aFilter,
								aProcessTask,
								aFilterObj));
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createpenetrationsRateFahrzeugeBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<Long> aProcessTask,
			BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		final BCiPenetrationsRateDAO kabDao = daoManager.gePenetrationsRateDAO();

		List<Object[]> reportObjectList = new ArrayList<>();
		List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> data
				= kabDao.getFahrzeugeItemList(aFilter, aFilterObj, true);

		for (var dataItem : data) {
			reportObjectList.add(getPenetrationsRateFahrzeugBrowseExportObjectArray(dataItem));
		}

		Map<Integer, String> header = new HashMap<>();
		int count = 1;
		for (var item : aFilter.getExportedFields()) {
			header.put(count++, item.getName());
		}

		var report = new BCcgdPenetrationsRateFahrzeugeBrowseExportOTO();

		report.setPenetrationsRateFahrzeugeBrowseExportData(reportObjectList);
		report.setHeader(header);
		var date = Calendar.getInstance().getTime();
		report.setReportErstellt(date);

		Long docId = getDataReportExecutor().generateReport(
				penetrationsRateFahrzeugBrowseExportService,
				aProcessTask,
				() -> report);

		return docId;
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public List<BCiPenetrationsRateItemOTO> getData(@NotNull Date aDate) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		return penetrationsRateCore.getData(aDate, sessionBenutzer.getCurrentIdHaendler(), null, null, false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public BCiPenetrationsRateBasicInfoOTO getBasicInfo() {
		return penetrationsRateCore.getBasicInfo();
	}

	/**
	 * @param aDate date
	 * @return penetrationsRate Report doc Id
	 */
	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public String createReportAsync(@NotNull Date aDate) {

		BCcgdPenetrationsRateReportOTO dataForReport = getDataForPenetrationsRateReport(aDate);

		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createpenetrationsRateReportAsync(
				dataForReport,
				aProcessTask));
	}

	/**
	 * Gets portlet basic info for input components (comboboxes and so on)
	 *
	 * @return portlet basic info
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public BCiPenetrationsRatePortletBasicInfoOTO getPortletBasicInfo() {
		Date today = new Date();
		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();
		LinkedList<BCnPenetrationsRatePortletFilteringEntity> listAllowedFilteringEntities = penetrationsRateTOHelper.fillAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				currentBenutzerRole);
		LinkedList<BCiKeyValueOTO<String, String>> filteringEntities = penetrationsRateTOHelper.convertAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				listAllowedFilteringEntities);

		BCnPermissionLevel firstComponentPermission = BCnPermissionLevel.ENABLED;
		List<BCigdKeyValueOTO<BCnPenetrationsRatePortletFilteringEntity, BCnPermissionLevel>> secondComponentPermissions = new ArrayList<>();
		penetrationsRateTOHelper.fillSecondComponentPermissions(secondComponentPermissions, listAllowedFilteringEntities);

		BCnPenetrationsRatePortletFilteringEntity defaultValueForFirstComponent;
		BCigdKeyValueOTO<String, String> defaultValueForSecondComponent = null;

		switch (currentBenutzerRole) {
		case DISTRICT_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for DL = DISTRICT_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Distrikt
			defaultValueForFirstComponent = BCnPenetrationsRatePortletFilteringEntity.DISTRIKT;

			// Second component default value is Distrikt that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerDistriktEO> allBenutzerDistrikt = regionDistrictCore.findAllBenutzerDistrikt(
					getSessionBenutzer().getIdBenutzer());
			List<BCiDistriktOTO> distriktOTOList = new ArrayList<>();
			allBenutzerDistrikt.forEach(distrikt -> distriktOTOList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
			distriktOTOList.sort(Comparator.comparing(BCiDistriktTO::getIdDistrikt));
			Iterator<BCiDistriktOTO> iteratorDistrikt = distriktOTOList.iterator();
			if (iteratorDistrikt.hasNext()) {
				BCiDistriktOTO distrikt = iteratorDistrikt.next();
				defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
				defaultValueForSecondComponent.setId(String.valueOf(distrikt.getIdDistrikt()));
				defaultValueForSecondComponent.setText(distrikt.getCode());
			}
			break;
		case REGION_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for RGL = REGION_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Region
			defaultValueForFirstComponent = BCnPenetrationsRatePortletFilteringEntity.REGION;

			// Second component default value is Region that the user is responsible for.
			// In the case he is responsible for more than 1 district, the system preselects the district with the lowest code
			List<BCcBenutzerVerantwortlichFuerRegionEO> allBenutzerRegion = regionDistrictCore.findAllBenutzerRegion(
					getSessionBenutzer().getIdBenutzer());
			List<BCiRegionOTO> regionOTOList = new ArrayList<>();
			allBenutzerRegion.forEach(region -> regionOTOList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
			regionOTOList.sort(Comparator.comparing(BCiRegionTO::getIdRegion));
			Iterator<BCiRegionOTO> iteratorRegion = regionOTOList.iterator();
			if (iteratorRegion.hasNext()) {
				BCiRegionOTO region = iteratorRegion.next();
				defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
				defaultValueForSecondComponent.setId(String.valueOf(region.getIdRegion()));
				defaultValueForSecondComponent.setText(region.getName());
			}
			break;
		case INTERNAL_DEPARTMENTS_READ_ONLY:
		case INTERNAL_DEPARTMENTS_ADMIN:
		case INTERNAL_DEPARTMENTS_PRAEMIEN:
		case SYS_ADM:
			/////////////////////////////////////////////////////////
			// Processing users with role of the category "HMD"
			/////////////////////////////////////////////////////////

			// First component default value is Haendlernetz gesamt
			defaultValueForFirstComponent = BCnPenetrationsRatePortletFilteringEntity.HAENDLERNETZ_GESAMT;

			break;
		case DEALER:
			firstComponentPermission = BCnPermissionLevel.DISABLED;
			secondComponentPermissions = new ArrayList<>(); // return empty list

			defaultValueForFirstComponent = BCnPenetrationsRatePortletFilteringEntity.HAENDLER;

			defaultValueForSecondComponent = new BCcgdKeyValueOTO<>();
			BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
					getSessionBenutzer().getCurrentIdHaendler(),
					Calendar.getInstance().get(Calendar.YEAR),
					today,
					null,
					false);
			defaultValueForSecondComponent.setId(haendlerBasicInfoData.getHaendlerEO().getNummer());
			defaultValueForSecondComponent.setText(null);

			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported Benutzer Rolle", null);
		}

		BCcgdPenetrationsRatePortletBasicInfoOTO oto = (BCcgdPenetrationsRatePortletBasicInfoOTO) penetrationsRateTOHelper.fillPortletBasicInfo(
				new BCcgdPenetrationsRatePortletBasicInfoOTO(),
				firstComponentPermission,
				new ArrayList<>(secondComponentPermissions),
				defaultValueForFirstComponent,
				defaultValueForSecondComponent,
				filteringEntities);

		oto.setBasicInfo(getBasicInfo());
		return oto;
	}

	/**
	 * Gets portlet data, based on filtering criteria
	 *
	 * @param aFilteringEntity filtering condition
	 * @param aSecondComponentValue value in second component
	 * @return portlet data (without basic info)
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public BCiPenetrationsRatePortletDataOTO getPortletData(
			@NotNull BCnPenetrationsRatePortletFilteringEntity aFilteringEntity,
			@NotNull Date aStatusDatum,
			String aSecondComponentValue) {

		Long idRegion = null;
		Long idDistrikt = null;
		Long idHaendler = null;

		// if the user is haenler, then he will only see his data
		if (getSessionBenutzer().getCurrentIdHaendler() != null) {
			idHaendler = getSessionBenutzer().getCurrentIdHaendler();
		}
		else if (aFilteringEntity != BCnPenetrationsRatePortletFilteringEntity.HAENDLERNETZ_GESAMT
				&& StringUtils.isEmpty(aSecondComponentValue)) {
			throw BCsExceptionFactory.illegalArgumentException("Invalid argument.", null);
		}
		else {
			switch (aFilteringEntity) {
			// all IDs with null value mean the HAENDLERNETZ_GESAMT
			case HAENDLERNETZ_GESAMT:
				break;
			case HAENDLER:
				idHaendler = Long.parseLong(aSecondComponentValue);
				break;
			case DISTRIKT:
				idDistrikt = Long.parseLong(aSecondComponentValue);
				break;
			case REGION:
				idRegion = Long.parseLong(aSecondComponentValue);
				break;
			}
		}

		var data = penetrationsRateCore.getPortletData(aStatusDatum, idHaendler, idRegion, idDistrikt);
		return createPortletOto(data);
	}

	private BCcgdPenetrationsRatePortletDataItemOTO setPortletDataItem(String value, BCnPenetrationsRateColumnTyp penetrationsRateColumnTyp, String backgroundColor)
	{
		var portletDataItemOTO = new BCcgdPenetrationsRatePortletDataItemOTO();

		portletDataItemOTO.setValue(value);
		portletDataItemOTO.setColumnType(penetrationsRateColumnTyp);
		portletDataItemOTO.setBackgroundColor(backgroundColor);

		return portletDataItemOTO;
	}

	private BCcgdPenetrationsRatePortletDataOTO createPortletOto(BCiPenetrationsRateItemOTO aSumItem) {
		BCcgdPenetrationsRatePortletDataOTO portletDataOTO = new BCcgdPenetrationsRatePortletDataOTO();
		if (aSumItem == null)
			return portletDataOTO;

		List<BCiPenetrationsRatePortletDataItemOTO> list = new ArrayList<>();

		list.add(setPortletDataItem(String.valueOf(aSumItem.getEndKundenAuslieferungenCount()),BCnPenetrationsRateColumnTyp.GESAMT, null));
		list.add(setPortletDataItem(String.valueOf(aSumItem.getFinanceCount()),BCnPenetrationsRateColumnTyp.FINANCE, null));
		list.add(setPortletDataItem(String.valueOf(aSumItem.getLeasingCount()),BCnPenetrationsRateColumnTyp.LEASING, null));
		list.add(setPortletDataItem(String.valueOf(aSumItem.getPenetrationsRate()),null, null));

		var rate = aSumItem.getPenetrationsRate() > BENOETIGTE_RATE ? "erreicht" : "nicht erreicht";
		var bColor = aSumItem.getPenetrationsRate() > BENOETIGTE_RATE ? "#92D050" : "#F8CBAD";
		list.add(setPortletDataItem(rate,null, bColor));

		portletDataOTO.setTableData(list);

		portletDataOTO.setRateValue(BENOETIGTE_RATE);

		return portletDataOTO;
	}

	/**
	 * Get list of regions sorted alphabetically
	 *
	 * @return List of regions which user can use for filtering
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public List<BCiRegionOTO> getRegionList() {
		List<BCiRegionOTO> regionList = new ArrayList<>();
		List<BCcRegionEO> availableRegionList = regionDistrictCore.getAvailableRegionList();
		availableRegionList.forEach(region -> regionList.add(adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), region)));
		regionList.sort(Comparator.comparing(BCiRegionTO::getName));
		return regionList;
	}

	/**
	 * Get list of districts sorted alphabetically
	 *
	 * @return List of districts which user can use for filtering
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public List<BCiDistriktOTO> getDistriktList() {
		List<BCiDistriktOTO> distriktList = new ArrayList<>();
		List<BCcDistriktEO> availableDistriktList = regionDistrictCore.getAvailableDistriktList();
		availableDistriktList.forEach(distrikt -> distriktList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
		distriktList.sort(Comparator.comparing(BCiDistriktTO::getCode));
		return distriktList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(
			String aSearchedHaendler,
			BCnPenetrationsRatePortletFilteringEntity aFilteringEntity) {

		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		Date today = new Date();
		List<BCcHaendlerEO> haendlerListByCriteria = new ArrayList<>();

		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();

		if (BCnBenutzerRolle.DEALER == currentBenutzerRole) {

			// Get haupt haendler from haendler basic info.
			BCiHaendlerBasicInfoData haendlerBasicInfoData = haendlerCore.getHaendlerBasicInfoData(
					getSessionBenutzer().getCurrentIdHaendler(),
					jahr,
					today,
					null,
					false);
			BCcHaendlerEO hauptHaendler = haendlerBasicInfoData.getHauptHaendler();

			// If user is logged in as dealer
			if (BCnPenetrationsRatePortletFilteringEntity.HAENDLER == aFilteringEntity) {
				haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(
						jahr,
						aSearchedHaendler,
						hauptHaendler.getIdHaendler());
			}
		}
		else {

			haendlerListByCriteria = getDaoManager().getHaendlerDAO().findHaendlerListByCriteria(jahr, aSearchedHaendler);

		}

		List<BCiHaendlerShortInfoOTO> haendlerShortInfoOTOS = new ArrayList<>();
		haendlerListByCriteria.forEach(haendlerEO ->
				haendlerShortInfoOTOS.add(haendlerTOHelper.fillHaendlerShortList(new BCcgdHaendlerShortInfoOTO(), haendlerEO))
		);
		return haendlerShortInfoOTOS;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PENETRATIONS_RATE_SECURITY_ACTION.VIEW_PENETRATIONSRATE_LIST)
	public BCnPenetrationsRateFahrzeugeGridViewType modifyViewType(BCnPenetrationsRateFahrzeugeGridViewType aViewType) {
		if (getSessionBenutzer().getCurrentIdHaendler() != null) {
			return BCnPenetrationsRateFahrzeugeGridViewType.DEALER;
		}

		return aViewType;
	}

	private Object[] getPenetrationsRateFahrzeugBrowseExportObjectArray(
			BCiPenetrationsRateFahrzeugeBrowseViewItemOTO aReportItem) {
		Object[] rptObjArr = new Object[13];
		int index = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		rptObjArr[index++] = aReportItem.getDistrictCode();
		rptObjArr[index++] = aReportItem.getHauptHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerName();
		rptObjArr[index++] = aReportItem.getFgn();
		rptObjArr[index++] = aReportItem.getModellName();
		rptObjArr[index++] = aReportItem.getBankname();
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypCode();
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypName();
//		rptObjArr[index++] = (aReportItem.getEndkundeZulassungDatum() == null)
//				? null
//				: sdf.format(aReportItem.getEndkundeZulassungDatum());
//		rptObjArr[index++] = (aReportItem.getEndkundeZulassungErfassungDatum() == null)
//				? null
//				: sdf.format(aReportItem.getEndkundeZulassungErfassungDatum());

		rptObjArr[index++] = aReportItem.getEndkundeZulassungDatum();
		rptObjArr[index++] = aReportItem.getEndkundeZulassungErfassungDatum();

		return rptObjArr;
	}

	private BCcgdPenetrationsRateReportOTO getDataForPenetrationsRateReport(Date aDate) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		var dataForExport = penetrationsRateCore.getDataForExport(aDate, sessionBenutzer);

		BCcgdPenetrationsRateReportOTO reportData = new BCcgdPenetrationsRateReportOTO();
		reportData.setReportErstellt(aDate);
		reportData.setIdHaendler(sessionBenutzer.getCurrentIdHaendler());
		List<Object[]> reportObjectList = new ArrayList<>();

		for (var item : dataForExport) {
			var itemObj = getPenetrationsRateReportObjectArray(item);
			reportObjectList.add(itemObj);
		}

		reportData.setPenetrationsRateReportData(reportObjectList);

		return reportData;
	}

	String getSpaceForName(BCnPenetrationsRateNodeTyp aNodeType) {
		switch (aNodeType) {
		case REGION:
			return REPORT_SPACE_FOR_NAME_REGION;
		case DISTRIKT:
			return REPORT_SPACE_FOR_NAME_DISTRIKT;
		case HAENDLER:
			return REPORT_SPACE_FOR_NAME_HAENDLER;
		default:
			return "";
		}
	}

	private Object[] getPenetrationsRateReportObjectArray(BCiPenetrationsRateItemTO aReportItem) {
		Object[] rptObjArr = new Object[7];
		int index = 0;
		rptObjArr[index++] = getSpaceForName(aReportItem.getNodeTyp()) + aReportItem.getName();
		rptObjArr[index++] = aReportItem.getEndKundenAuslieferungenCount();
		rptObjArr[index++] = aReportItem.getFinanceCount();
		rptObjArr[index++] = aReportItem.getLeasingCount();
		rptObjArr[index++] = aReportItem.getAndereCount();
		rptObjArr[index++] = aReportItem.getPenetrationsRate();

		// row type for color
		rptObjArr[index++] = aReportItem.getNodeTyp().getItemCode();
		return rptObjArr;
	}

	private Long createpenetrationsRateReportAsync(
			BCcgdPenetrationsRateReportOTO aDataForReport,
			BCcProcessTask<Long> aProcessTask) {

		Long docId = getDataReportExecutor().generateReport(
				penetrationsRateService,
				aProcessTask,
				() -> aDataForReport);
		return docId;

	}
}
