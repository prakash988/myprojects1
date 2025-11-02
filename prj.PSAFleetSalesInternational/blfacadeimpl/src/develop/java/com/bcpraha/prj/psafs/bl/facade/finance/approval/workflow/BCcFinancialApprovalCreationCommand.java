package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdFinancialApprovalDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdNewFinancialApprovalITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCreationCommand}
 * </p>
 * <p>
 * Description: Financial Approval Workflow Creation Step Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.07.2022 16:52
 */
public class BCcFinancialApprovalCreationCommand extends BCcWorkflowStepCommand<Void, BCcDataId> {

	/**
	 * Constructs {@link BCcFinancialApprovalCreationCommand}
	 */
	public BCcFinancialApprovalCreationCommand() {
	}

	/**
	 * @return profitability study id
	 */
	public BCcDataId getProfitabilityStudyId() {
		return null;
	}

	/**
	 * @return mandant id
	 */
	public BCcDataId getMandantId() {
		return null;
	}

	/**
	 * @return financial approval customer category id
	 */
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return null;
	}

	@Override
	public BCcDataId execute(Void aParam) {

		BCiFinancialApprovalFacade financialApprovalFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalFacade();

		BCcDataId customerId = null;
		BCcDataId mandantId = getMandantId();
		BCcDataId profitabilityStudyId = getProfitabilityStudyId();
		String profitabilityStudyCode = null;

		if (profitabilityStudyId == null) {
			customerId = BCsFinancialApprovalWorkflowHelper.createSimplifiedCustomer();
			profitabilityStudyCode = "testCode";
		}

		/* HPTASK simon.kohout 05.08.2022 16:28 this will work only when profitabilityStudyId=null... */

		final BCigdNewFinancialApprovalITO newFinancialApprovalITO = new BCcgdNewFinancialApprovalITO();
		newFinancialApprovalITO.setCustomerId(customerId);
		newFinancialApprovalITO.setProtocolId(null);
		newFinancialApprovalITO.setProtocolRequestId(null);
		newFinancialApprovalITO.setProfitabilityStudyId(profitabilityStudyId);
		newFinancialApprovalITO.setMandantId(mandantId);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCigdFinancialApprovalDocumentITO financialApprovalDocumentITO = new BCcgdFinancialApprovalDocumentITO();
		financialApprovalDocumentITO.setFinancialApprovalDocumentTypeId(BCsFacadeTestUtils.createFinancialApprovalDocumentTypeId(1000L));
		financialApprovalDocumentITO.setDocumentId(BCsFacadeTestUtils.createDocumentId(11L));

		newFinancialApprovalITO.setResponsibleUserId(BCsFacadeTestUtils.createUserId(1L));
		newFinancialApprovalITO.setProfitabilityStudyCode(profitabilityStudyCode);
		newFinancialApprovalITO.setConfidential(false);
		newFinancialApprovalITO.setTotalCarCount(0);
		newFinancialApprovalITO.setRequestedTotalCarCount(0);
		newFinancialApprovalITO.setBevPercentage(BigDecimal.ZERO);
		newFinancialApprovalITO.setPhevPercentage(BigDecimal.ZERO);
		newFinancialApprovalITO.setGrossProfitPerCar(BigDecimal.ZERO);
		newFinancialApprovalITO.setGrossProfitRatio(BigDecimal.ZERO);
		newFinancialApprovalITO.setGrossProfitGap(BigDecimal.ZERO);
		newFinancialApprovalITO.setCo2Ice(BigDecimal.ZERO);
		newFinancialApprovalITO.setFinancialApprovalCustomerCategoryId(getFinancialApprovalCustomerCategoryId());
		newFinancialApprovalITO.setSalesType(BCnFinancialApprovalSalesType.CENTRALIZED);
		newFinancialApprovalITO.setFinancingType(BCnProtocolFinancingType.F2M_PROTOCOL);
		newFinancialApprovalITO.setAdditionalF2mMargin(BigDecimal.ZERO);
		newFinancialApprovalITO.setIsForcedInternationalValidation(false);
		newFinancialApprovalITO.setPaymentTermLeadTimeInDays(0);
		newFinancialApprovalITO.setPaymentTermLeadTimeTypeName("Test");
		newFinancialApprovalITO.setPriceGuaranteeInMonths(0);
		newFinancialApprovalITO.setDiscountGuaranteeInMonths(0);
		newFinancialApprovalITO.setEnvisagedReturnSince(null);
		newFinancialApprovalITO.setEnvisagedReturnUntil(null);
		newFinancialApprovalITO.setIsInternationalCorporateCustomer(false);
		newFinancialApprovalITO.setIsInternationalLongTermLeaser(false);
		newFinancialApprovalITO.setFinancialApprovalCarSegmentIdList(List.of(BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(12L)));
		newFinancialApprovalITO.setExchangeRate(BigDecimal.ZERO);
		newFinancialApprovalITO.setBuybackType(BCnFinancialApprovalBuybackType.NONE);
		newFinancialApprovalITO.setAverageMonthlyHoldingCost(null);
		newFinancialApprovalITO.setIsLatePaymentPenalty(false);
		newFinancialApprovalITO.setIsPaymentTerms(false);
		newFinancialApprovalITO.setScheduledDeliverySince(currentDate);
		newFinancialApprovalITO.setScheduledDeliveryUntil(currentDate);
		newFinancialApprovalITO.setMaximalMileage(null);
		newFinancialApprovalITO.setMinimalRetentionInMonths(null);
		newFinancialApprovalITO.setMarketType(BCnFinancialApprovalMarketType.CONQUEST);
		newFinancialApprovalITO.setIsDeliveredFromInventory(false);
		newFinancialApprovalITO.setIsDecreaseOfCars(false);
		newFinancialApprovalITO.setTotalCustomerInventory(0);
		newFinancialApprovalITO.setSharePerBrandInPercentage(BigDecimal.ZERO);
		newFinancialApprovalITO.setComment("Comment");

		newFinancialApprovalITO.setDocumentList(List.of(financialApprovalDocumentITO));

		BCiFinancialApprovalCreationResultOTO creationResultOTO = financialApprovalFacade.createFinancialApproval(
				newFinancialApprovalITO,
				null);
		return creationResultOTO.getFinancialApprovalId();
	}
}
