package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwFillialenPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCcgdVfwFillialenPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwfillialen.BCiVfwFillialenPlanerBrowseDAO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 16:48
 */
@Service
public class BCcVfwFillialenPlanerBrowseFacade extends BCcAbstractPlanerBrowseFacade implements BCiVfwFillialenPlanerBrowseFacade {

	@Autowired
	private BCiVfwFillialenPlanerTOHelper vfwFillialenPlanerTOHelper;

	@Autowired
	protected BCiPlanerSecurityResolver planerSecurityResolver;

	/**
	 * Gets Planer browse view for grid
	 *
	 * @param aDataFilter Data filter
	 * @return BCiLwPlanerBrowseViewOTO planer
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiVfwFillialenPlanerBrowseViewOTO getPlanerBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionBenutzer sessionUser = getSessionBenutzer();
		BCiDaoManager daoManager = getDaoManager();
		BCiVfwFillialenPlanerBrowseDAO vfwFillialenPlanerBrowseDAO = daoManager.getVfwFillialenPlanerBrowseDAO();

		List<BCiVfwFillialenPlanerBrowseViewItemOTO> browseViewItemList = vfwFillialenPlanerBrowseDAO.getVfwFillialenPlanerBrowseItemList(
				aDataFilter);
		Long browseItemsCount = vfwFillialenPlanerBrowseDAO.getVfwFillialenPlanerBrowseTotalCountOfHaendler(aDataFilter);

		BCnPermissionLevel dealerListExportPermissionLevel = planerSecurityResolver.resolvePlanerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel planerManuallyRecalculationPermissionLevel = planerSecurityResolver
				.resolvePlanerReportGenerationPermissionLevel(sessionUser);

		return vfwFillialenPlanerTOHelper.fillPlanerBrowseViewOTO(
				new BCcgdVfwFillialenPlanerBrowseViewOTO(),
				browseViewItemList,
				browseItemsCount,
				dealerListExportPermissionLevel,
				planerManuallyRecalculationPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiGridConfigurationOTO modifyPlanerGridConfiguration(
			BCnVfwFillialenPlanerGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnVfwFillialenPlanerGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> isVfwMessung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANER_VFWFILLIALENPLANER_BROWSE_VFW_FILLIALEN_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_MESSUNG,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(isVfwMessung);
		}

		return aGridConfiguration;
	}

	@Override
	protected Long createPlanerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {

		BCiVfwFillialenPlanerBrowseDAO vfwFillialenPlanerBrowseDAO = getDaoManager().getVfwFillialenPlanerBrowseDAO();
		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return vfwFillialenPlanerBrowseDAO.getVfwFillialenPlanerBrowseItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return vfwFillialenPlanerBrowseDAO.getVfwFillialenPlanerBrowseTotalCountOfHaendler(aExportDataFilter);
					}
				}
		);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> getSupportedJahreOfVfwReport() {

		/* HPTASK ladislav.nagy 26.06.2020 8:29  Implement */
		List<Integer> result = new ArrayList<>(1);
		result.add(2023);
//		result.add(2021);
//		result.add(2020);
		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> getSupportedJahreOfJahresreport() {

		/* HPTASK ladislav.nagy 26.06.2020 8:29  Implement */
		List<Integer> result = new ArrayList<>(1);
		result.add(2023);
//		result.add(2021);
//		result.add(2020);
		return result;
	}
}