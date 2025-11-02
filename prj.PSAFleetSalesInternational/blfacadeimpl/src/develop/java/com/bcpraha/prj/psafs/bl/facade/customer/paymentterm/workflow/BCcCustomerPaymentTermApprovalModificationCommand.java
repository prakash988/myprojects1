package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationITO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalModificationCommand}
 * </p>
 * <p>
 * Description: Customer payment term approval modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 15:39
 */
public class BCcCustomerPaymentTermApprovalModificationCommand
		extends BCcWorkflowStepCommand<BCcCustomerPaymentTermWorkflowContext, BCcCustomerPaymentTermWorkflowContext> {

	private final BCcDataId paymentTermApprovalAuthorizationGroupId;
	private final boolean isApproved;
	private final String comment;

	/**
	 * Constructs {@link BCcCustomerPaymentTermApprovalModificationCommand}
	 *
	 * @param aPaymentTermApprovalAuthorizationGroupId payment term approval authorization group
	 * @param aIsApproved is approved
	 * @param aComment comment
	 */
	public BCcCustomerPaymentTermApprovalModificationCommand(
			BCcDataId aPaymentTermApprovalAuthorizationGroupId,
			boolean aIsApproved,
			String aComment) {
		paymentTermApprovalAuthorizationGroupId = aPaymentTermApprovalAuthorizationGroupId;
		isApproved = aIsApproved;
		comment = aComment;
	}

	@Override
	public BCcCustomerPaymentTermWorkflowContext execute(BCcCustomerPaymentTermWorkflowContext aCustomerPaymentTermContext) {

		BCiCustomerPaymentTermFacade customerPaymentTermFacade = BCsCustomerPaymentWorkflowHelper.getCustomerPaymentTermFacade();

		BCcgdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(1L);
		gridConfigurationOTO.setName("test");
		gridConfigurationOTO.setFields(new ArrayList<>());
		gridConfigurationOTO.setSort(Collections.emptyList());
		gridConfigurationOTO.setRecordCount(20);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());
		gridConfigurationOTO.setAdvancedCriteria(BCsFilterUtils.createAnd());

		BCiCustomerPaymentTermApprovalGridConfigurationOTO customerPaymentTermApprovalGridConfigurationOTO = customerPaymentTermFacade.modifyCustomerPaymentTermApprovalGridConfiguration(
				aCustomerPaymentTermContext.getCustomerPaymentTermApprovalId(),
				BCnCustomerPaymentTermApprovalGridViewType.DEFAULT,
				gridConfigurationOTO);

		BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO groupFieldDefinitionOTO =
				customerPaymentTermApprovalGridConfigurationOTO.getAuthorizationGroupFieldDefinitionList().stream()
						.filter(a -> a.getAuthorizationGroupId().equals(paymentTermApprovalAuthorizationGroupId))
						.findFirst()
						.orElse(null);

		Assert.assertNotNull(groupFieldDefinitionOTO);

		BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO gridFieldDefinitionOTO = groupFieldDefinitionOTO.getFieldDefinitionList().stream()
				.filter(a -> BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_STATE.equals(a.getFieldType()))
				.findAny().orElse(null);

		Assert.assertNotNull(gridFieldDefinitionOTO);

		BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(BCsFilterUtils.createAnd(), new ArrayList<>());

		BCiCustomerPaymentTermApprovalBrowseViewOTO customerPaymentTermApprovalBrowseView = customerPaymentTermFacade.getCustomerPaymentTermApprovalBrowseView(
				aCustomerPaymentTermContext.getCustomerPaymentTermApprovalId(), dataFilterITO);

		BCiCustomerPaymentTermApprovalItemOTO customerPaymentTermApprovalItemOTO = customerPaymentTermApprovalBrowseView.getData().stream()
				.filter(a -> aCustomerPaymentTermContext.getCustomerId().equals(a.getCustomerId())).findFirst().orElse(null);

		Assert.assertNotNull(customerPaymentTermApprovalItemOTO);

		BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO cellValueOTO = customerPaymentTermApprovalItemOTO.getAuthorizationStateFieldMap().entrySet().stream()
				.filter(a -> a.getKey().equals(gridFieldDefinitionOTO.getSystemName()))
				.map(Map.Entry::getValue)
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(cellValueOTO);

		BCigdCustomerPaymentTermApprovalAuthorizationITO customerPaymentTermApprovalAuthorizationITO = new BCcgdCustomerPaymentTermApprovalAuthorizationITO();
		customerPaymentTermApprovalAuthorizationITO.setCustomerPaymentTermApprovalAuthorizationId(cellValueOTO.getCustomerPaymentTermApprovalAuthorizationId());
		customerPaymentTermApprovalAuthorizationITO.setApproved(isApproved);
		customerPaymentTermApprovalAuthorizationITO.setComment(comment);

		customerPaymentTermFacade.modifyCustomerPaymentTermApprovalAuthorization(customerPaymentTermApprovalAuthorizationITO);

		return aCustomerPaymentTermContext;
	}
}
