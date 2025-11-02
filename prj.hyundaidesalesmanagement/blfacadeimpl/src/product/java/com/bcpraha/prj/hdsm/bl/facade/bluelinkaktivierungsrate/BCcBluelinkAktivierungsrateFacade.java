package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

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
import java.util.function.Consumer;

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
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBluelinkAktivierungsrateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateCore;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateTOHelper;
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
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateFahrzeugeBrowseExportOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletDataItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsratePortletTableRowOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateReportOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletTableRowOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateFacade}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrate Facade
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
public class BCcBluelinkAktivierungsrateFacade extends BCcCommonFacade implements BCiBluelinkAktivierungsrateFacade {

	protected static final String REPORT_SPACE_FOR_NAME_REGION = "  ";
	protected static final String REPORT_SPACE_FOR_NAME_DISTRIKT = "   ";
	protected static final String REPORT_SPACE_FOR_NAME_HAENDLER = "     ";
	protected static final String REPORT_SPACE_FOR_NAME_GROUP_MODEL = "       ";
	protected static final String REPORT_SPACE_FOR_NAME_MODELL = "        ";
	protected static final float SOLL_STUFE1_QUOTE = 90;
	protected static final float SOLL_STUFE2_QUOTE = 70;
	@Autowired
	private BCiDaoManager daoManager;
	@Autowired
	private BCiBluelinkAktivierungsrateTOHelper bluelinkAktivierungsrateTOHelper;
	@Autowired
	private BCiAdminTOHelper adminTOHelper;
	@Autowired
	private BCiHaendlerCore haendlerCore;
	@Autowired
	private BCiRegionDistrictCore regionDistrictCore;
	@Autowired
	private BCiHaendlerTOHelper haendlerTOHelper;
	@Autowired
	private BCiBluelinkAktivierungsrateSecurityResolver securityResolver;
	@Autowired
	private BCiBluelinkAktivierungsrateCore bluelinkAktivierungsrateCore;
	@Autowired
	private BCcBluelinkAktivierungsrateService bluelinkAktivierungsrateService;
	@Autowired
	private BCcBluelinkAktivierungsrateFahrzeugBrowseExportService bluelinkAktivierungsrateFahrzeugBrowseExportService;

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public float getSollStufe1Quote() {
		return SOLL_STUFE1_QUOTE;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public float getSollStufe2Quote() {
		return SOLL_STUFE2_QUOTE;
	}

	private void checkFilterObj(BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		if (aFilterObj.getShowOnlyDelivered() == null || aFilterObj.getStatusDatum() == null || aFilterObj.getColumnType() == null) {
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO getFahrzeugeBrowseView(
			BCiDataFilterITO<?> aDataFilter,
			BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiBluelinkAktivierungsrateDAO baDao = daoManager.geBluelinkAktivierungsrateDAO();

		List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> items = baDao.getFahrzeugeItemList(aDataFilter, aFilterObj, false);
		Long itemCount = baDao.getFahrzeugeItemCount(aDataFilter, aFilterObj);

		BCnPermissionLevel BluelinkAktivierungsrateFahrzeugeListExportPermissionLevel = securityResolver.resolveBluelinkAktivierungsrateViewingPermissionLevel(
				sessionBenutzer);

		return bluelinkAktivierungsrateTOHelper.fillBrowseViewOTO(
				new BCcgdBluelinkAktivierungsrateFahrzeugeBrowseViewOTO(),
				items,
				itemCount,
				BluelinkAktivierungsrateFahrzeugeListExportPermissionLevel);

	}

	/**
	 * @param aFilter data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return process identifier.
	 */
	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public String getFahrzeugeBrowseExportAsyncProcess(
			BCiExportDataFilterITO<?> aFilter,
			BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask ->
						createBluelinkAktivierungsrateFahrzeugeBrowseExport(
								aFilter,
								aProcessTask,
								aFilterObj));
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createBluelinkAktivierungsrateFahrzeugeBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<Long> aProcessTask,
			BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		checkFilterObj(aFilterObj);
		final BCiBluelinkAktivierungsrateDAO kabDao = daoManager.geBluelinkAktivierungsrateDAO();

		List<Object[]> reportObjectList = new ArrayList<>();
		List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> data
				= kabDao.getFahrzeugeItemList(aFilter, aFilterObj, true);

		for (var dataItem : data) {
			reportObjectList.add(getBluelinkAktivierungsrateFahrzeugBrowseExportObjectArray(dataItem));
		}

		Map<Integer, String> header = new HashMap<>();
		int count = 1;
		for (var item : aFilter.getExportedFields()) {
			header.put(count++, item.getName());
		}

		var report = new BCcgdBluelinkAktivierungsrateFahrzeugeBrowseExportOTO();

		report.setBluelinkAktivierungsrateFahrzeugeBrowseExportData(reportObjectList);
		report.setHeader(header);
		var date = Calendar.getInstance().getTime();
		report.setReportErstellt(date);

		Long docId = getDataReportExecutor().generateReport(
				bluelinkAktivierungsrateFahrzeugBrowseExportService,
				aProcessTask,
				() -> report);

		return docId;
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public List<BCiBluelinkAktivierungsrateItemOTO> getData(@NotNull Date aDate, @NotNull BCnShowDelivered aShowDelivered) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		return bluelinkAktivierungsrateCore.getData(aDate, aShowDelivered, sessionBenutzer.getCurrentIdHaendler(), null, null, false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public BCiBluelinkAktivierungsrateBasicInfoOTO getBasicInfo() {
		return bluelinkAktivierungsrateCore.getBasicInfo();
	}

	/**
	 * @param aDate date
	 * @return BluelinkAktivierungsrate Report doc Id
	 */
	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public String createReportAsync(@NotNull Date aDate, @NotNull BCnShowDelivered aShowDelivered) {

		BCcgdBluelinkAktivierungsrateReportOTO dataForReport = getDataForBluelinkAktivierungsrateReport(aDate, aShowDelivered);

		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createBluelinkAktivierungsrateReportAsync(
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public BCiBluelinkAktivierungsratePortletBasicInfoOTO getPortletBasicInfo() {
		Date today = new Date();
		BCnBenutzerRolle currentBenutzerRole = getSessionBenutzer().getCurrentBenutzerRole();
		LinkedList<BCnBluelinkAktivierungsratePortletFilteringEntity> listAllowedFilteringEntities = bluelinkAktivierungsrateTOHelper.fillAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				currentBenutzerRole);
		LinkedList<BCiKeyValueOTO<String, String>> filteringEntities = bluelinkAktivierungsrateTOHelper.convertAllowedFilteringEntitiesForUserRolle(
				new LinkedList<>(),
				listAllowedFilteringEntities);

		BCnPermissionLevel firstComponentPermission = BCnPermissionLevel.ENABLED;
		List<BCigdKeyValueOTO<BCnBluelinkAktivierungsratePortletFilteringEntity, BCnPermissionLevel>> secondComponentPermissions = new ArrayList<>();
		bluelinkAktivierungsrateTOHelper.fillSecondComponentPermissions(secondComponentPermissions, listAllowedFilteringEntities);

		BCnBluelinkAktivierungsratePortletFilteringEntity defaultValueForFirstComponent;
		BCigdKeyValueOTO<String, String> defaultValueForSecondComponent = null;

		switch (currentBenutzerRole) {
		case DISTRICT_DIRECTOR:
			/////////////////////////////////////////////////////////
			// Processing for DL = DISTRICT_DIRECTOR
			/////////////////////////////////////////////////////////

			// First component default value is Distrikt
			defaultValueForFirstComponent = BCnBluelinkAktivierungsratePortletFilteringEntity.DISTRIKT;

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
			defaultValueForFirstComponent = BCnBluelinkAktivierungsratePortletFilteringEntity.REGION;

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
			defaultValueForFirstComponent = BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLERNETZ_GESAMT;

			break;
		case DEALER:
			firstComponentPermission = BCnPermissionLevel.DISABLED;
			secondComponentPermissions = new ArrayList<>(); // return empty list

			defaultValueForFirstComponent = BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER;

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

		BCcgdBluelinkAktivierungsratePortletBasicInfoOTO oto = (BCcgdBluelinkAktivierungsratePortletBasicInfoOTO) bluelinkAktivierungsrateTOHelper.fillPortletBasicInfo(
				new BCcgdBluelinkAktivierungsratePortletBasicInfoOTO(),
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public BCiBluelinkAktivierungsratePortletDataOTO getPortletData(
			@NotNull BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity,
			@NotNull Date aStatusDatum,
			@NotNull BCnShowDelivered aShowDelivered,
			String aSecondComponentValue) {

		Long idRegion = null;
		Long idDistrikt = null;
		Long idHaendler = null;

		// if the user is haenler, then he will only see his data
		if (getSessionBenutzer().getCurrentIdHaendler() != null) {
			idHaendler = getSessionBenutzer().getCurrentIdHaendler();
		}
		else if (aFilteringEntity != BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLERNETZ_GESAMT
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

		var data = bluelinkAktivierungsrateCore.getPortletData(aStatusDatum, aShowDelivered, idHaendler, idRegion, idDistrikt);
		return createPortletOto(data);
	}

	private void setItem(
			Consumer<BCcgdBluelinkAktivierungsratePortletDataItemOTO> aSetter,
			String aValue,
			BCnBluelinkAktivierungsrateColumnTyp aType,
			String aFormat) {
		var item = new BCcgdBluelinkAktivierungsratePortletDataItemOTO();
		item.setValue(aValue);
		item.setColumnType(aType);
		item.setFormat(aFormat);
		aSetter.accept(item);
	}

	private void setItem(
			Consumer<BCcgdBluelinkAktivierungsratePortletDataItemOTO> aSetter,
			String aValue,
			BCnBluelinkAktivierungsrateColumnTyp aType) {
		setItem(aSetter, aValue, aType, null);
	}

	private BCcgdBluelinkAktivierungsratePortletDataOTO createPortletOto(BCiBluelinkAktivierungsrateItemOTO aSumItem) {
		BCcgdBluelinkAktivierungsratePortletDataOTO portletDataOTO = new BCcgdBluelinkAktivierungsratePortletDataOTO();
		if (aSumItem == null)
			return portletDataOTO;

		setItem(
				portletDataOTO::setIstHdlzulKfzNichtAktiv,
				String.valueOf(aSumItem.getIstHdlzulKfzNichtAktiv()),
				BCnBluelinkAktivierungsrateColumnTyp.IST_HDLZUL_KFZ_NICHTAKTIV);
		setItem(
				portletDataOTO::setIstKunzulKfzNichtAktiv,
				String.valueOf(aSumItem.getIstKunzulKfzNichtAktiv()),
				BCnBluelinkAktivierungsrateColumnTyp.IST_KUNZUL_KFZ_NICHTAKTIV);
		setItem(
				portletDataOTO::setIstKunzulAppNichtAktiv,
				String.valueOf(aSumItem.getIstKunzulAppNichtAktiv()),
				BCnBluelinkAktivierungsrateColumnTyp.IST_KUNZUL_APP_NICHTAKTIV);

		portletDataOTO.setTableData(createPortletTableRows(aSumItem));

		return portletDataOTO;
	}

	List<BCiBluelinkAktivierungsratePortletTableRowOTO> createPortletTableRows(BCiBluelinkAktivierungsrateItemOTO aSumItem) {
		var rows = new ArrayList<BCiBluelinkAktivierungsratePortletTableRowOTO>();

		BCcgdBluelinkAktivierungsratePortletTableRowOTO zulassung = new BCcgdBluelinkAktivierungsratePortletTableRowOTO();
		zulassung.setBold(false);
		zulassung.setIsTransparent(false);
		zulassung.setRowName(BCsLocalizator.getText(BCrgHDSMBundle.ZULASSUNGEN));
		setItem(
				zulassung::setStufe1,
				String.valueOf(aSumItem.getStuf1ZullassungCount()),
				BCnBluelinkAktivierungsrateColumnTyp.STUFE1_ZULASSUNG);
		setItem(
				zulassung::setStufe2,
				String.valueOf(aSumItem.getStuf2ZullassungCount()),
				BCnBluelinkAktivierungsrateColumnTyp.STUFE2_ZULASSUNG);
		rows.add(zulassung);

		BCcgdBluelinkAktivierungsratePortletTableRowOTO aktivierung = new BCcgdBluelinkAktivierungsratePortletTableRowOTO();
		aktivierung.setBold(false);
		aktivierung.setIsTransparent(false);
		aktivierung.setRowName(BCsLocalizator.getText(BCrgHDSMBundle.AKTIVIERUNGEN));
		setItem(
				aktivierung::setStufe1,
				String.valueOf(aSumItem.getStuf1AktivierungCount()),
				BCnBluelinkAktivierungsrateColumnTyp.STUFE1_AKTIVIERUNG);
		setItem(
				aktivierung::setStufe2,
				String.valueOf(aSumItem.getStuf2AktivierungCount()),
				BCnBluelinkAktivierungsrateColumnTyp.STUFE2_AKTIVIERUNG);
		rows.add(aktivierung);

		BCcgdBluelinkAktivierungsratePortletTableRowOTO quote = new BCcgdBluelinkAktivierungsratePortletTableRowOTO();
		quote.setBold(true);
		quote.setIsTransparent(false);
		quote.setRowName(BCsLocalizator.getText(BCrgHDSMBundle.QUOTE));
		setItem(
				quote::setStufe1,
				String.valueOf(aSumItem.getStuf1Quote()),
				null,
				"{#$} %");
		setItem(
				quote::setStufe2,
				String.valueOf(aSumItem.getStuf2Quote()),
				null,
				"{#$} %");
		rows.add(quote);

		BCcgdBluelinkAktivierungsratePortletTableRowOTO soll = new BCcgdBluelinkAktivierungsratePortletTableRowOTO();
		soll.setBold(false);
		soll.setIsTransparent(true);
		soll.setRowName(BCsLocalizator.getText(BCrgHDSMBundle.SOLL));
		setItem(
				soll::setStufe1,
				String.valueOf(getSollStufe1Quote()),
				null,
				"{#$} %");
		setItem(
				soll::setStufe2,
				String.valueOf(getSollStufe2Quote()),
				null,
				"{#$} %");
		rows.add(soll);

		return rows;
	}

	/**
	 * Get list of regions sorted alphabetically
	 *
	 * @return List of regions which user can use for filtering
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public List<BCiDistriktOTO> getDistriktList() {
		List<BCiDistriktOTO> distriktList = new ArrayList<>();
		List<BCcDistriktEO> availableDistriktList = regionDistrictCore.getAvailableDistriktList();
		availableDistriktList.forEach(distrikt -> distriktList.add(adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), distrikt)));
		distriktList.sort(Comparator.comparing(BCiDistriktTO::getCode));
		return distriktList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(
			String aSearchedHaendler,
			BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity) {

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
			if (BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER == aFilteringEntity) {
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.BLUELINK_AKTIVIERUNGSRATE_SECURITY_ACTION.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST)
	public BCnBluelinkAktivierungsrateFahrzeugeGridViewType modifyViewType(BCnBluelinkAktivierungsrateFahrzeugeGridViewType aViewType) {
		if (getSessionBenutzer().getCurrentIdHaendler() != null) {
			return BCnBluelinkAktivierungsrateFahrzeugeGridViewType.DEALER;
		}

		return aViewType;
	}

	private Object[] getBluelinkAktivierungsrateFahrzeugBrowseExportObjectArray(
			BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO aReportItem) {
		Object[] rptObjArr = new Object[13];
		int index = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		rptObjArr[index++] = aReportItem.getDistrictCode();
		rptObjArr[index++] = aReportItem.getHauptHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerNummer();
		rptObjArr[index++] = aReportItem.getHaendlerName();
		rptObjArr[index++] = aReportItem.getFgn();
		rptObjArr[index++] = aReportItem.getBluelinkStatus();
		rptObjArr[index++] = aReportItem.getModellName();
		rptObjArr[index++] = aReportItem.getVerkaufstypCode();
		rptObjArr[index++] = aReportItem.getVerkaufstypName();
		rptObjArr[index++] = (aReportItem.getZulassungErfassungDatum() == null)
				? null
				: sdf.format(aReportItem.getZulassungErfassungDatum());
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypCode();
		rptObjArr[index++] = aReportItem.getEndkundeVerkaufstypName();
		rptObjArr[index++] = (aReportItem.getEndkundenVerkaufserfassDatum() == null)
				? null
				: sdf.format(aReportItem.getEndkundenVerkaufserfassDatum());

		return rptObjArr;
	}

	private BCcgdBluelinkAktivierungsrateReportOTO getDataForBluelinkAktivierungsrateReport(Date aDate, BCnShowDelivered aShowDelivered) {
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		var dataForExport = bluelinkAktivierungsrateCore.getDataForExport(aDate, sessionBenutzer, aShowDelivered);

		BCcgdBluelinkAktivierungsrateReportOTO reportData = new BCcgdBluelinkAktivierungsrateReportOTO();
		reportData.setReportErstellt(aDate);
		reportData.setIdHaendler(sessionBenutzer.getCurrentIdHaendler());
		List<Object[]> reportObjectList = new ArrayList<>();

		for (var item : dataForExport) {
			var itemObj = getBluelinkAktivierungsrateReportObjectArray(item);
			reportObjectList.add(itemObj);
		}

		reportData.setBluelinkAktivierungsrateReportData(reportObjectList);

		return reportData;
	}

	String getSpaceForName(BCnBluelinkAktivierungsrateNodeTyp aNodeType) {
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

	private Object[] getBluelinkAktivierungsrateReportObjectArray(BCiBluelinkAktivierungsrateItemTO aReportItem) {
		Object[] rptObjArr = new Object[10];
		int index = 0;
		rptObjArr[index++] = getSpaceForName(aReportItem.getNodeTyp()) + aReportItem.getName();
		rptObjArr[index++] = aReportItem.getStuf1ZullassungCount();
		rptObjArr[index++] = aReportItem.getStuf1AktivierungCount();
		rptObjArr[index++] = aReportItem.getStuf1NichtAktivierungCount();
		rptObjArr[index++] = aReportItem.getStuf1Quote() / 100;

		rptObjArr[index++] = aReportItem.getStuf2ZullassungCount();
		rptObjArr[index++] = aReportItem.getStuf2AktivierungCount();
		rptObjArr[index++] = aReportItem.getStuf2NichtAktivierungCount();
		rptObjArr[index++] = aReportItem.getStuf2Quote() / 100;

		// row type for color
		rptObjArr[index++] = aReportItem.getNodeTyp().getItemCode();
		return rptObjArr;
	}

	private Long createBluelinkAktivierungsrateReportAsync(
			BCcgdBluelinkAktivierungsrateReportOTO aDataForReport,
			BCcProcessTask<Long> aProcessTask) {

		Long docId = getDataReportExecutor().generateReport(
				bluelinkAktivierungsrateService,
				aProcessTask,
				() -> aDataForReport);
		return docId;

	}
}
