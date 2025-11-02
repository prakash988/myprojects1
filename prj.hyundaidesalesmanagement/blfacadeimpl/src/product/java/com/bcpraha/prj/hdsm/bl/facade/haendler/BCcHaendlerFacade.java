package com.bcpraha.prj.hdsm.bl.facade.haendler;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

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
import com.bcpraha.prj.hdsm.bl.common.grid.BCnHaendlerGridViewType;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;

/**
 * <p>
 * Title: {@link BCcHaendlerFacade}
 * </p>
 * <p>
 * Description: Haendler facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 1:35 PM
 */
@Service
public class BCcHaendlerFacade extends BCcCommonFacade implements BCiHaendlerFacade {

	@Autowired
	private BCiHaendlerSecurityResolver haendlerSecurityResolver;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiHaendlerTOHelper toHelper;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(String aSearchHaendler) {

		int jahr = Calendar.getInstance().get(Calendar.YEAR);
		BCiHaendlerDAO haendlerDao = daoManager.getHaendlerDAO();
		List<BCiHaendlerShortInfoOTO> haendlerShortInfoOTOS = new ArrayList<>();
		haendlerDao.findHaendlerListByCriteria(jahr, aSearchHaendler).forEach(haendlerEO ->
				haendlerShortInfoOTOS.add(toHelper.fillHaendlerShortList(new BCcgdHaendlerShortInfoOTO(), haendlerEO))
		);
		return haendlerShortInfoOTOS;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER_LIST)
	public BCiHaendlerBrowseViewOTO getHaendlerBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCiHaendlerDAO haendlerDao = daoManager.getHaendlerDAO();

		List<BCiHaendlerBrowseViewItemOTO> items = haendlerDao.getHaendlerItemList(aDataFilter);
		Long itemCount = haendlerDao.getHaendlerItemCount(aDataFilter);

		//BCnPermissionLevel haendlerCreationPermissionLevel = haendlerSecurityResolver.resolveHaendlerCreationPermissionLevel(sessionBenutzer);
		BCnPermissionLevel haendlerListExportPermissionLevel = haendlerSecurityResolver.resolveHaendlerListExportPermissionLevel(sessionBenutzer);

		return toHelper.fillHaendlerBrowseViewOTO(
				new BCcgdHaendlerBrowseViewOTO(),
				items,
				itemCount,
				//haendlerCreationPermissionLevel,
				haendlerListExportPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER_LIST)
	public BCiGridConfigurationOTO modifyHaendlerGridConfiguration(
			BCnHaendlerGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.EXPORT_HAENDLER_LIST)
	public String getHaendlerBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createHaendlerBrowseExport(
				aFilter,
				aProcessTask));
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private Long createHaendlerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {
		final BCiHaendlerDAO haendlerDao = daoManager.getHaendlerDAO();

		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return haendlerDao.getHaendlerItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return haendlerDao.getHaendlerItemCount(aExportDataFilter);
					}
				}
		);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER_LIST)
	public List<BCiKeyValueOTO<Long, String>> getHaendlerArtList() {

		return haendlerCore.getHaendlerArtList();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER, paramName = "aIdHaendler")
	public BCiHaendlerDetailHeaderOTO getHaendlerDetailHeader(Long aIdHaendler) {

		return haendlerCore.getHaendlerDetailHeader(aIdHaendler);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER, paramName = "aIdHaendler")
	public BCiHaendlerDetailBasisdatenOTO getHaendlerDetailBasisdaten(Long aIdHaendler) {
		return haendlerCore.getHaendlerDetailBasisdaten(aIdHaendler);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER, paramName = "aIdHaendler")
	public BCiHaendlerDetailEmailBenachrichtigungOTO getHaendlerDetailEmailBenachrichtigung(Long aIdHaendler) {

		/* HPTASK ladislav.nagy 12.08.2020 18:31 The dealer is allowed only to see its own data. This mus be checked by BL. */

		return haendlerCore.getHaendlerDetailEmailBenachrichtigung(aIdHaendler);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG, paramName = "aChangedHaendlerITO.idHaendler")
	public void modifyHaendlerDetailEmailBenachrichtigung(BCiHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO) {
		haendlerCore.modifyHaendlerEmailBenachrichtigung(aChangedHaendlerITO);
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.HAENDLER_SECURITY_ACTION.VIEW_HAENDLER, paramName = "aIdHaendler")
	public List<BCiHaendlerWithNameShortInfoOTO> getHaendlerWithNameShortInfoForCombo(String aHaendlerLike, boolean aGebitRegionRestriction) {
		aGebitRegionRestriction = getSessionBenutzer().getCurrentBenutzerRole().equals(BCnBenutzerRolle.DISTRICT_DIRECTOR) || getSessionBenutzer().getCurrentBenutzerRole().equals(BCnBenutzerRolle.REGION_DIRECTOR);
		return this.haendlerCore.getHaendlerWithNameShortInfoAccLike(aHaendlerLike, aGebitRegionRestriction, getSessionBenutzer().getCurrentIdHaendler());
	}


}
