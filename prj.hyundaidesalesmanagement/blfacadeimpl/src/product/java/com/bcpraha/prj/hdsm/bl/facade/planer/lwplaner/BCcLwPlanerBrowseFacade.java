package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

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
import com.bcpraha.prj.hdsm.bl.common.grid.BCnLwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiLwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCcgdLwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.BCiLwPlanerBrowseDAO;

/**
 * <p>
 * Title: {@link BCcLwPlanerBrowseFacade}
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
 * @date 01.05.2020 23:36
 */
@Service
public class BCcLwPlanerBrowseFacade extends BCcAbstractPlanerBrowseFacade implements BCiLwPlanerBrowseFacade {

	@Autowired
	private BCiLwPlanerTOHelper lwPlanerTOHelper;

	@Autowired
	protected BCiPlanerSecurityResolver planerSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiLwPlanerBrowseViewOTO getPlanerBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionBenutzer sessionUser = getSessionBenutzer();
		BCiDaoManager daoManager = getDaoManager();
		BCiLwPlanerBrowseDAO lwPlanerBrowseDAO = daoManager.getLwPlanerBrowseDAO();

		List<BCiLwPlanerBrowseViewItemOTO> browseViewItemList = lwPlanerBrowseDAO.getLwPlanerBrowseItemList(aDataFilter);
		Long browseItemsCount = lwPlanerBrowseDAO.getLwPlanerBrowseTotalCountOfHaendler(aDataFilter);

		BCnPermissionLevel dealerListExportPermissionLevel = planerSecurityResolver.resolvePlanerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel planerManuallyRecalculationPermissionLevel = planerSecurityResolver
				.resolvePlanerReportGenerationPermissionLevel(sessionUser);

		return lwPlanerTOHelper.fillPlanerBrowseViewOTO(
				new BCcgdLwPlanerBrowseViewOTO(),
				browseViewItemList,
				browseItemsCount,
				dealerListExportPermissionLevel,
				planerManuallyRecalculationPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public BCiGridConfigurationOTO modifyPlanerGridConfiguration(
			BCnLwPlanerGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnLwPlanerGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> isLwMessung = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANER_LWPLANER_BROWSE_LW_PLANER_BROWSE_VIEW_ITEM_OTO.IS_LW_MESSUNG,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(isLwMessung);
		}

		return aGridConfiguration;
	}

	@Override
	protected Long createPlanerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask) {

		BCiLwPlanerBrowseDAO lwPlanerBrowseDAO = getDaoManager().getLwPlanerBrowseDAO();
		return getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<BCiExportDataFilterITO<?>>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilter) {
						return lwPlanerBrowseDAO.getLwPlanerBrowseItemList(aExportDataFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilter) {
						return lwPlanerBrowseDAO.getLwPlanerBrowseTotalCountOfHaendler(aExportDataFilter);
					}
				}
		);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> getLwSupportedJahre() {

		return getLwSupportedJahreBase();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> 	getSupportedJahreOfJahresreport() {

		return getLwSupportedJahreBase();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<Integer> getAsfSupportedJahre() {

		return getAsfSupportedJahreBase();
	}

	private List<Integer> getLwSupportedJahreBase()
	{
		List<Integer> result = new ArrayList<>();
		result.add(2023);
		result.add(2022);
		result.add(2021);
		//result.add(2020);
		return result;
	}

	private List<Integer> getAsfSupportedJahreBase()
	{
		List<Integer> result = new ArrayList<>();
		result.add(2024);
		return result;
	}

}
