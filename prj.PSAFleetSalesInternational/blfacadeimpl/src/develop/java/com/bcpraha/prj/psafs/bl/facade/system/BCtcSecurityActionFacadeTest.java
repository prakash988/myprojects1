package com.bcpraha.prj.psafs.bl.facade.system;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSecurityActionGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionGridConfigurationOTO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;

/**
 * <p>
 * Title: {@link BCtcSecurityActionFacadeTest}
 * </p>
 * <p>
 * Description: Security Action Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18.04.2023 09:02
 */
public class BCtcSecurityActionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSecurityActionFacade securityActionFacade;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Autowired
	private BCiSystemDAO systemDAO;

	private final BCiSecurityActionFacadeTestParameter securityActionFacadeTestParameter;

	/**
	 * Constructs {@link BCtcSecurityActionFacadeTest}
	 *
	 * @param aSecurityActionFacadeTestParameter SecurityActionFacadeTestParameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSecurityActionFacadeTestParameterProvider.class)
	public BCtcSecurityActionFacadeTest(BCiSecurityActionFacadeTestParameter aSecurityActionFacadeTestParameter) {
		super();
		securityActionFacadeTestParameter = aSecurityActionFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return securityActionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiSecurityActionFacade#getSecurityActionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSecurityActionBrowseView() {

		BCiSecurityActionTestParameter securityActionTestParameter = securityActionFacadeTestParameter.getSecurityActionTestParameter();

		// un comment for testing filter for dynamic columns
		//BCcFilterBinaryCondition<Boolean> condition = BCsFilterUtils.createCondition(
		//BCnUserRole.SUPERVISOR.getName(),
		//BCnComparisonOperator.EQUALS, true);

		securityCoreService.generateSecurityUserRoleMatrix("1.00");

		testBrowseViewMethod(
				e -> securityActionFacade.getSecurityActionBrowseView(null, e),
				null,
				null,
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_NAME,
				securityActionTestParameter.getExpectedSecurityActionCount(),
				securityActionTestParameter.getExpectedExceptions());
	}


	/**
	 * Tests {@link BCiSecurityActionFacade#getAvailableApplicationVersionList()}
	 */
	@Test
	public void testGetAvailableApplicationVersionList() {
		//TODO: these lines to  be removed once data available in DB
		securityCoreService.generateSecurityUserRoleMatrix("1.00");
		securityCoreService.generateSecurityUserRoleMatrix("1.12");
		securityCoreService.generateSecurityUserRoleMatrix("1.01");

		List<BCiKeyValueOTO<BCcDataId, String>> result = securityActionFacade.getAvailableApplicationVersionList();
		assertNotNull(result);

	}

	/**
	 * This Method is used to generate data for securityAction for the given version number.
	 * TODO: When Data is Available in DB then this code can be eliminated
	 *
	 * @return ApplicationVersionEO
	 */
	public BCcApplicationVersionEO createApplicationVersionEO() {
		securityCoreService.generateSecurityUserRoleMatrix("1");
		BCcApplicationVersionEO data = systemDAO.findApplicationVersion("1", LockMode.NONE);
		return data;
	}

	/**
	 * Tests {@link BCiSecurityActionFacade#getSecurityActionBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSecurityActionBrowseExportAsyncProcess() {

		BCcDataId applicationVersionId = createApplicationVersionEO().getApplicationVersionId();

		BCiSecurityActionTestParameter securityActionTestParameter = securityActionFacadeTestParameter.getSecurityActionTestParameter();

		List<String> fieldNameList = Arrays.asList(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_ID,
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_NAME);

		List<BCiGridConfigFieldOTO> gridConfigFieldList = fieldNameList.stream().map(e -> {
			BCigdGridConfigFieldOTO gridConfigFieldOTO = new BCcgdGridConfigFieldOTO();
			gridConfigFieldOTO.setName(e);
			gridConfigFieldOTO.setIsSelected(true);
			gridConfigFieldOTO.setWidth(100);

			return gridConfigFieldOTO;
		}).collect(Collectors.toList());

		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setName(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setFields(gridConfigFieldList);
		gridConfigurationOTO.setSort(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());

		BCiMethodCallResult<BCiSecurityActionGridConfigurationOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> securityActionFacade.modifySecurityActionGridConfiguration(BCnSecurityActionGridViewType.DEFAULT, gridConfigurationOTO),
				securityActionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSecurityActionGridConfigurationOTO securityActionGridConfigurationOTO = methodCallResult.getResult();
		List<BCiGridConfigFieldOTO> exportFieldList = securityActionGridConfigurationOTO.getFields();
		List<String> exportFieldNames = exportFieldList.stream().map(BCiGridConfigFieldOTO::getName).collect(Collectors.toList());

		testBrowseExportAsyncMethod(
				(e) -> securityActionFacade.getSecurityActionBrowseExportAsyncProcess(applicationVersionId, e),
				null,
				exportFieldNames,
				securityActionTestParameter.getExpectedExceptions());

	}

}


