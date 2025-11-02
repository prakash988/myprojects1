package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBenutzerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminTOHelper;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdAdminManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerRolleITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiChangedBenutzerITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerSessionDAO;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiRegionDistrictDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerSessionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcBenutzerRolleId;

/**
 * <p>
 * Title: {@link BCcAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 10:24
 */
@Service
public class BCcAdminFacade extends BCcCommonFacade implements BCiAdminFacade {

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Autowired
	private BCiAdminTOHelper adminTOHelper;


	/* Public interfaces */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel() {
		BCcgdAdminManagementPermissionOTO permissionOTO = new BCcgdAdminManagementPermissionOTO();
		permissionOTO.setViewBenutzerBrowsePermissionLevel(adminSecurityResolver.resolveBenutzerListViewingPermissionLevel(getSessionBenutzer()));
		return permissionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER_LIST)
	public BCiGridConfigurationOTO modifyBenutzerGridConfiguration(
			BCnBenutzerGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER)
	public List<BCiKeyValueOTO<String, String>> getAvailableBenutzerRolleList(Long aIdBenutzer) {
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		BCcBenutzerEO benutzerEO = benutzerDAO.getBenutzer(aIdBenutzer);
		List<BCiKeyValueOTO<String, String>> benutzerRollen = new ArrayList<>();

		benutzerEO.getBenutzerRolleCollection().forEach(
				role -> benutzerRollen.add(adminTOHelper.fillBenutzerRolleKeyValueOTO(new BCcgdKeyValueOTO<>(), role))
		);
		return benutzerRollen;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER)
	public List<BCiKeyValueOTO<String, String>> getVisibleBenutzerRolleList(Long aIdBenutzer) {
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		List<BCcRolleEO> benutzerRollen = benutzerDAO.getBenutzerRolleDefinition();
		List<BCiKeyValueOTO<String, String>> benutzerRollenKeyValue = new ArrayList<>();
		BCcBenutzerEO benutzerEO = benutzerDAO.getBenutzer(aIdBenutzer);

		benutzerRollen.stream().filter(rolle ->
				(benutzerEO.getIdHandler() == null && !BCnBenutzerRolle.DEALER.equals(rolle.getBenutzerRolle())) || (
						benutzerEO.getIdHandler() != null && BCnBenutzerRolle.DEALER.equals(rolle.getBenutzerRolle())))
				.forEach(rolle -> benutzerRollenKeyValue.add(adminTOHelper.fillBenutzerRolleKeyValueOTO(new BCcgdKeyValueOTO<>(), rolle)));

		return benutzerRollenKeyValue;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER_LIST)
	public BCiBenutzerBrowseViewOTO getBenutzerBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		List<BCiBenutzerBrowseViewItemOTO> benutzerRollenOTO = benutzerDAO.getBenutzerItemList(aDataFilter);
		Long benutzerItemCount = benutzerDAO.getBenutzerItemCount(aDataFilter);

		BCnPermissionLevel benutzerCreationPermissionLevel = adminSecurityResolver.resolveBenutzerCreationPermissionLevel(sessionBenutzer);
		BCnPermissionLevel benutzerListExportPermissionLevel = adminSecurityResolver.resolveBenutzerListExportPermissionLevel(sessionBenutzer);

		return adminTOHelper.fillBenutzerBrowseViewOTO(
				new BCcgdBenutzerBrowseViewOTO(),
				benutzerRollenOTO,
				benutzerItemCount,
				benutzerCreationPermissionLevel,
				benutzerListExportPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER)
	public List<BCiKeyValueOTO<Long, String>> getHaendlerArtList() {
		return haendlerCore.getHaendlerArtList();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_BENUTZER)
	public BCiBenutzerDetailOTO getBenutzerDetail(Long aIdBenutzer) {

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		BCiBenutzerSessionDAO benutzerSessionDAO = getDaoManager().getBenutzerSessionDAO();
		BCiRegionDistrictDAO regionDistrictDAO = getDaoManager().getRegionDistriktDAO();
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();

		List<BCcBenutzerVerantwortlichFuerDistriktEO> listOfDistricts = regionDistrictDAO.findAllBenutzerDistrikt(aIdBenutzer);
		List<BCcBenutzerVerantwortlichFuerRegionEO> listOfRegions = regionDistrictDAO.findAllBenutzerRegion(aIdBenutzer);

		BCcBenutzerSessionEO lastSessionBenutzerEO = benutzerSessionDAO.getLastBenutzerSession(aIdBenutzer);

		// Action permission level
		BCnPermissionLevel benutzerModificationPermissionLevel = adminSecurityResolver.resolveBenutzerModificationPermissionLevel(
				sessionBenutzer,
				aIdBenutzer);

		BCcBenutzerEO benutzerEO = benutzerDAO.getBenutzer(aIdBenutzer);

		BCcSsoBenutzerEO externalSsoEO = benutzerDAO.getExternalSsoBenutzerForBenutzer(benutzerEO.getIdBenutzer());
		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		return adminTOHelper.fillBenutzerDetailOTO(
				new BCcgdBenutzerDetailOTO(),
				jahr,
				benutzerEO,
				listOfDistricts,
				listOfRegions,
				externalSsoEO,
				lastSessionBenutzerEO,
				benutzerModificationPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_BENUTZER, paramName = "aChangedBenutzerITO.idBenutzer")
	public void modifyBenutzer(BCiChangedBenutzerITO aChangedBenutzerITO) {
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		Long idBenutzer = aChangedBenutzerITO.getIdBenutzer();
		BCcBenutzerEO benutzerEO = benutzerDAO.getBenutzer(idBenutzer);

		updateBenutzerDistrikt(aChangedBenutzerITO.getBenutzerDistriktList(), benutzerEO);
		updateBenutzerRegion(aChangedBenutzerITO.getBenutzerRegionList(), benutzerEO);
		updateBenutzerRollen(aChangedBenutzerITO.getBenutzerRolleList(), benutzerEO);

	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_BENUTZER_LIST)
	public String getBenutzerBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createUserBrowseExport(
				aFilter,
				aProcessTask));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiRegionOTO> getAvailableRegionList(Long aIdBenutzer) {

		BCiRegionDistrictDAO regionDistrictDAO = getDaoManager().getRegionDistriktDAO();

		List<BCcRegionEO> regionsEOList = regionDistrictDAO.getAvailableRegionListByBenutzer(aIdBenutzer);
		List<BCiRegionOTO> regionOTOList = new ArrayList<>(regionsEOList.size());

		for (BCcRegionEO regionEO : regionsEOList) {
			BCiRegionOTO regionOTO = adminTOHelper.fillRegionOTO(new BCcgdRegionOTO(), regionEO);
			regionOTOList.add(regionOTO);
		}

		return regionOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiDistriktOTO> getAvailableDistrictList(Long aIdBenutzer) {
		BCiRegionDistrictDAO regionDistrictDAO = getDaoManager().getRegionDistriktDAO();

		List<BCcDistriktEO> districtsEOList = regionDistrictDAO.getAvailableDistriktListByBenutzer(aIdBenutzer);
		List<BCiDistriktOTO> districtOTOList = new ArrayList<>(districtsEOList.size());

		for (BCcDistriktEO districtEO : districtsEOList) {
			BCiDistriktOTO districtOTO = adminTOHelper.fillDistrictOTO(new BCcgdDistriktOTO(), districtEO);
			districtOTOList.add(districtOTO);
		}

		return districtOTOList;
	}


	/* INTERNAL ROUTINES */

	/**
	 * Update user district
	 *
	 * @param aBenutzerDistriktITOList benutzer distrikt ITO
	 * @param aBenutzer benutzer EO
	 */
	private void updateBenutzerDistrikt(List<BCiDistriktITO> aBenutzerDistriktITOList, BCcBenutzerEO aBenutzer) {

		if (aBenutzerDistriktITOList == null) {
			return;
		}

		BCiRegionDistrictDAO regionDistrictDAO = getDaoManager().getRegionDistriktDAO();

		List<BCcBenutzerVerantwortlichFuerDistriktEO> existingBenutzerDistriktListEO = regionDistrictDAO.findAllBenutzerDistrikt(aBenutzer.getIdBenutzer());
		List<BCiDistriktITO> benutzerDistriktToInsertList = new ArrayList<>(aBenutzerDistriktITOList);

		existingBenutzerDistriktListEO.forEach(benutzerDistriktEO -> {
			if (!benutzerDistriktToInsertList.removeIf(distrikt -> distrikt.getIdDistrikt().equals(benutzerDistriktEO.getDistrikt().getIdDistrikt()))) {
				regionDistrictDAO.deleteBenutzerDistrikt(benutzerDistriktEO);
			}
		});

		regionDistrictDAO.flush();

		List<BCcDistriktEO> availableDistrictList = regionDistrictDAO.getAvailableDistriktListByBenutzer(aBenutzer.getIdBenutzer());
		benutzerDistriktToInsertList.forEach(distrikt -> {

			// Find Distrikt EO
			BCcDistriktEO distriktToInsert = availableDistrictList.stream().filter(distriktEO -> distrikt.getIdDistrikt().equals(distriktEO.getIdDistrikt())).findFirst().orElse(
					null);

			if (distriktToInsert != null) {
				BCcBenutzerVerantwortlichFuerDistriktEO benutzerDistriktEO = new BCcBenutzerVerantwortlichFuerDistriktEO();
				benutzerDistriktEO.setBenutzer(aBenutzer);
				benutzerDistriktEO.setDistrikt(distriktToInsert);
				regionDistrictDAO.insertBenutzerDistrikt(benutzerDistriktEO);
			}

		});
	}

	/**
	 * Update benutzer region
	 *
	 * @param aBenutzerRegionListITO benutzer region list
	 * @param aBenutzerEO benutzer EO
	 */
	private void updateBenutzerRegion(List<BCiRegionITO> aBenutzerRegionListITO, BCcBenutzerEO aBenutzerEO) {

		if (aBenutzerRegionListITO == null) {
			return;
		}

		BCiRegionDistrictDAO regionDistrictDAO = getDaoManager().getRegionDistriktDAO();
		List<BCcBenutzerVerantwortlichFuerRegionEO> aBenutzerRegionListEO = regionDistrictDAO.findAllBenutzerRegion(aBenutzerEO.getIdBenutzer());

		List<BCiRegionITO> benutzerRegionITOToInsertList = new ArrayList<>(aBenutzerRegionListITO);
		aBenutzerRegionListEO.forEach(benutzerRegionEO -> {
			if (!benutzerRegionITOToInsertList.removeIf(region -> region.getIdRegion().equals(benutzerRegionEO.getIdRegion()))) {
				regionDistrictDAO.deleteBenutzerRegion(benutzerRegionEO);
			}
		});

		regionDistrictDAO.flush();

		List<BCcRegionEO> availableRegionList = regionDistrictDAO.getAvailableRegionList();
		benutzerRegionITOToInsertList.forEach(region -> {

			// Find region EO
			BCcRegionEO regionToInsert = availableRegionList.stream().filter(bccRegionEO -> region.getIdRegion().equals(bccRegionEO.getIdRegion())).findFirst().orElse(
					null);

			if (regionToInsert != null) {
				BCcBenutzerVerantwortlichFuerRegionEO benutzerRegion = new BCcBenutzerVerantwortlichFuerRegionEO();
				benutzerRegion.setBenutzer(aBenutzerEO);
				benutzerRegion.setRegion(regionToInsert);
				regionDistrictDAO.insertBenutzerRegion(benutzerRegion);
			}
		});

	}

	/**
	 * Update user roles
	 *
	 * @param aBenutzerRollenList user role list
	 * @param aBenutzerEO user EO
	 */
	private void updateBenutzerRollen(List<BCiBenutzerRolleITO> aBenutzerRollenList, BCcBenutzerEO aBenutzerEO) {

		if (aBenutzerRollenList == null) {
			return;
		}

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		Collection<BCcBenutzerRolleEO> benutzerRolleCollectionEO = aBenutzerEO.getBenutzerRolleCollection();
		List<BCiBenutzerRolleITO> benutzerRollenITOListToInsert = new ArrayList<>(aBenutzerRollenList);

		if (!benutzerRolleCollectionEO.isEmpty()) {
			Iterator<BCcBenutzerRolleEO> benutzerRolleIterator = benutzerRolleCollectionEO.iterator();
			while (benutzerRolleIterator.hasNext()) {
				BCcBenutzerRolleEO benutzerRolleEO = benutzerRolleIterator.next();
				BCnBenutzerRolle rolleEO = benutzerRolleEO.getBenutzerRolle().getBenutzerRolle();
				// Check if role from db is in list which should be inserted in DB. IF yes then remove from list otherwise remove from database.
				if (!benutzerRollenITOListToInsert.removeIf(rolle -> rolleEO.getItemCode().equalsIgnoreCase(rolle.getBenutzerRolle().getItemCode()))) {
					benutzerRolleIterator.remove();
					benutzerDAO.deleteBenutzerRolle(benutzerRolleEO);
				}
			}
		}

		benutzerDAO.flush();

		// insert all new roles
		benutzerRollenITOListToInsert.forEach(rolle -> {
			BCcBenutzerRolleEO newBenutzerRolleEO = new BCcBenutzerRolleEO();
			newBenutzerRolleEO.setBenutzer(aBenutzerEO);
			BCcRolleEO rolleEO = benutzerDAO.getBenutzerRolleDefinition(rolle.getBenutzerRolle());
			newBenutzerRolleEO.setBenutzerRolle(rolleEO);
			newBenutzerRolleEO.setBenutzerRolleId(new BCcBenutzerRolleId(aBenutzerEO.getIdBenutzer(), rolleEO.getIdRolle()));
			benutzerRolleCollectionEO.add(newBenutzerRolleEO);
		});

		benutzerDAO.insertBenutzer(aBenutzerEO);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createUserBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
		final BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				//(BCiSimpleExportDataCommand) benutzerDAO::getBenutzerItemList
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return benutzerDAO.getBenutzerItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return benutzerDAO.getBenutzerItemCount(aExportDataFilter);
					}
				}
		);

	}

}
