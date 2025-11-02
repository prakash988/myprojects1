package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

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
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiVfwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCcgdVfwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.BCiVfwPlanerBrowseDAO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 0:18
 */
@Service
public class BCcVfwPlanerBrowseFacade extends BCcAbstractPlanerBrowseFacade implements BCiVfwPlanerBrowseFacade {

	@Autowired
	private BCiVfwPlanerTOHelper vfwPlanerTOHelper;

	@Autowired
	protected BCiPlanerSecurityResolver planerSecurityResolver;

//	@Autowired
//	protected BCiVfwPlanerBrowseDAO vfwPlanerBrowseDAO;

	/**
	 * Gets Planer browse view for grid
	 *
	 * @param aDataFilter Data filter
	 * @return BCiLwPlanerBrowseViewOTO planer
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiVfwPlanerBrowseViewOTO getPlanerBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionBenutzer sessionUser = getSessionBenutzer();
		BCiDaoManager daoManager = getDaoManager();
		BCiVfwPlanerBrowseDAO vfwPlanerBrowseDAO = daoManager.getVfwPlanerBrowseDAO();

		List<BCiVfwPlanerBrowseViewItemOTO> browseViewItemList = vfwPlanerBrowseDAO.getVfwPlanerBrowseItemList(aDataFilter);
		Long browseItemsCount = vfwPlanerBrowseDAO.getVfwPlanerBrowseTotalCountOfHaendler(aDataFilter);

		BCnPermissionLevel dealerListExportPermissionLevel = planerSecurityResolver.resolvePlanerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel planerManuallyRecalculationPermissionLevel = planerSecurityResolver
				.resolvePlanerReportGenerationPermissionLevel(sessionUser);

		return vfwPlanerTOHelper.fillPlanerBrowseViewOTO(
				new BCcgdVfwPlanerBrowseViewOTO(),
				browseViewItemList,
				browseItemsCount,
				dealerListExportPermissionLevel,
				planerManuallyRecalculationPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiGridConfigurationOTO modifyPlanerGridConfiguration(
			BCnVfwPlanerGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnVfwPlanerGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> isVfwMessung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANER_VFWPLANER_BROWSE_VFW_PLANER_BROWSE_VIEW_ITEM_OTO.IST_VFW_MESSUNG,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(isVfwMessung);
		}

		return aGridConfiguration;
	}

	@Override
	protected Long createPlanerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {

		BCiVfwPlanerBrowseDAO vfwPlanerBrowseDAO = getDaoManager().getVfwPlanerBrowseDAO();
		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return vfwPlanerBrowseDAO.getVfwPlanerBrowseItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return vfwPlanerBrowseDAO.getVfwPlanerBrowseTotalCountOfHaendler(aExportDataFilter);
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
		result.add(2022);
		result.add(2021);
		//result.add(2020);
		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> getSupportedJahreOfJahresreport() {

		/* HPTASK ladislav.nagy 26.06.2020 8:29  Implement */
		List<Integer> result = new ArrayList<>(1);
		result.add(2023);
		result.add(2022);
		result.add(2021);
		//result.add(2020);
		return result;
	}
}

