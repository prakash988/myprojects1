package com.bcpraha.prj.sdsc.bl.facade.system;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCiSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2017 10:34
 */
public interface BCiSystemTOResolver {

	/**
	 * Gets salesman list
	 *
	 * @param aSearchPattern search pattern
	 * @param aActive active filter
	 * @param aSlaveUserAccountExist Indicates whether the salesman is connected to slave user account
	 * @return salesman list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getSalesmanList(String aSearchPattern, Boolean aActive, Boolean aSlaveUserAccountExist);

	/**
	 * Resolves saleslam context selection widget configuration
	 *
	 * @param aSessionUser session user
	 * @param aCompetitionId the identifier of the competition
	 * @param aWidgetPermissionLevelMap widget permission map
	 * @param aWidgetContextMap widget context map
	 */
	void resolveSalesmanContextSelectionWidgetConfiguration(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			Map<BCnWidgetType, BCnPermissionLevel> aWidgetPermissionLevelMap,
			Map<BCnWidgetType, BCiWidgetContextDataOTO> aWidgetContextMap);

	/**
	 * Resolves the identifier of the "current" salesman
	 *
	 * @param aSessionUser the session user
	 * @param aSalesmanExpected salesman expected
	 * @return identifier of the salesman
	 */
	BCcDataId resolveSalesmanId(BCiSessionUser aSessionUser, boolean aSalesmanExpected);

	/**
	 * Resolves the "current" salesman
	 *
	 * @param aSessionUser session user
	 * @param aSalesmanExpected salesman expected
	 * @return salesman
	 */
	BCcSalesmanEO resolveSalesman(BCiSessionUser aSessionUser, boolean aSalesmanExpected);

	/**
	 * Resolves system message
	 *
	 * @param aSessionUser Session user
	 * @return system message or <code>null</code>
	 */
	BCiSystemMessageOTO resolveSystemMessage(BCiSessionUser aSessionUser);

}
