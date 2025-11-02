package com.bcpraha.prj.psafs.bl.facade.finance;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCigdFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalCoreService;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalData;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalFieldSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalNotificationService;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalRequestSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinancialApprovalTypeAssignmentResult;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCcFinancialApprovalStateResolver;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCcFinancialApprovalTOHelper;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTOResolver;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.report.BCiFinancialApprovalReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdAvailableFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCcgdFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiAvailableFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiChangedFinancialApprovalBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCcgdFinancialApprovalReportAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCcgdFinancialApprovalReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCcgdFinancialApprovalReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCigdFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalPropertyEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTooltipEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalFacade}
 * </p>
 * <p>
 * Description: Financial Approval Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 15:36
 */
@Service
public class BCcFinancialApprovalFacade extends BCcCommonFacade implements BCiFinancialApprovalFacade {

	private static final String FINANCIAL_APPROVAL_ID_PARAM_NAME = "aFinancialApprovalId";
	private static final String FINANCIAL_APPROVAL_REQUEST_ID_PARAM_NAME = "aFinancialApprovalRequestId";
	private static final String PROFITABILITY_STUDY_DOCUMENT_DOWNLOAD_SUCCESSFUL_MESSAGE_CODE = "DSDSMC";
	private static final String PROFITABILITY_STUDY_DOCUMENT_DOWNLOAD_NOT_COMPLETED_MESSAGE_CODE = "DSDNCMC";

	private static final List<BCnUserRole> SUPPORTED_RESPONSIBLE_USER_ROLE_LIST = List.of(
			BCnUserRole.SUPERVISOR,
			BCnUserRole.SUPERVISOR_FA,
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			BCnUserRole.INTERNATIONAL_POA,
			BCnUserRole.INTERNATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.INTERNATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.INTERNATIONAL_BACK_OFFICE,
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_BACK_OFFICE,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			BCnUserRole.NATIONAL_F2M_LEASER,
			BCnUserRole.NATIONAL_FA_POA);

	@Autowired
	private BCcFinancialApprovalTOHelper financialApprovalTOHelper;

	@Autowired
	private BCiFinancialApprovalTOResolver financialApprovalTOResolver;

	@Autowired
	private BCcFinancialApprovalStateResolver financialApprovalStateResolver;

	@Autowired
	private BCiFinancialApprovalCoreService financialApprovalCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiFinancialApprovalReportService financialApprovalReportService;

	@Autowired
	private BCiFinancialApprovalNotificationService financialApprovalNotificationService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_LIST)
	public BCiFinancialApprovalBrowseViewOTO getFinancialApprovalBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				null,
				false);

		List<BCiFinancialApprovalItemOTO> financialApprovalItemList = financeDAO.getFinancialApprovalItemList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				financialApprovalSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				aDataFilter);
		Long financialApprovalItemCount = financeDAO.getFinancialApprovalItemCount(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				financialApprovalSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				aDataFilter);

		financialApprovalItemList.forEach(e -> normalizeFinancialApprovalItemOTO((BCigdFinancialApprovalItemOTO) e));

		BCnPermissionLevel financialApprovalListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalCreationForCustomerPermissionLevel = financeSecurityResolver.resolveFinancialApprovalCreationForCustomerPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel financialApprovalReportGenerationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalReportGenerationPermissionLevel(
				sessionUser);

		BCiFinancialApprovalBrowseViewOTO financialApprovalBrowseViewOTO = financialApprovalTOHelper.fillFinancialApprovalBrowseViewOTO(
				new BCcgdFinancialApprovalBrowseViewOTO(),
				financialApprovalItemList,
				financialApprovalItemCount,
				financialApprovalCreationForCustomerPermissionLevel,
				financialApprovalListExportPermissionLevel,
				financialApprovalReportGenerationPermissionLevel);

		return financialApprovalBrowseViewOTO;
	}

	private void normalizeFinancialApprovalItemOTO(BCigdFinancialApprovalItemOTO aFinancialApprovalItemOTO) {
		aFinancialApprovalItemOTO.setMandant(resolveMandantName(aFinancialApprovalItemOTO.getMandant()));
	}

	private String resolveMandantName(String aMandantCode) {
		if (StringUtils.isEmpty(aMandantCode)) {
			return null;
		}

		BCnMandant mandant = BCnMandant.findItem(aMandantCode);
		if (mandant != null) {
			return BCsLocalizator.getText(mandant.getLocalizationKey());
		}
		return aMandantCode;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalGridConfiguration(
			BCnFinancialApprovalGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			BCcDataId aProtocolId,
			BCcDataId aFinancialApprovalAuthorizationGroupId) {

		BCiSessionUser sessionUser = getSessionUser();

		modifyFinancialApprovalFilter(
				aViewType,
				aGridConfigurationOTO.getSimpleCriteria(),
				aProtocolId,
				aFinancialApprovalAuthorizationGroupId);

		Set<String> hiddenFieldNameSet = createFinancialApprovalGridHiddenFieldNameSet(sessionUser, aViewType);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);

		return aGridConfigurationOTO;
	}

	private void modifyFinancialApprovalFilter(
			BCnFinancialApprovalGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			BCcDataId aProtocolId,
			BCcDataId aFinancialApprovalAuthorizationGroupId) {

		if (BCnFinancialApprovalGridViewType.PENDING_AUTHORIZATIONS_OVERVIEW.equals(aViewType)) {
			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

			BCcFilterBinaryCondition<BCnFinancialApprovalState> stateCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_STATE,
					BCnComparisonOperator.EQUALS,
					BCnFinancialApprovalState.RUNNING);
			logicalNode.getChildList().add(stateCondition);

			if (aFinancialApprovalAuthorizationGroupId != null) {
				BCcFilterBinaryCondition<BCcDataId> condition = BCsFilterUtils.createCondition(
						BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES,
						BCnComparisonOperator.EQUALS,
						aFinancialApprovalAuthorizationGroupId);
				logicalNode.getChildList().add(condition);
			}
		}

		if (BCnFinancialApprovalGridViewType.PROTOCOL_HISTORY.equals(aViewType)) {
			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

			if (aProtocolId != null) {
				BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
				BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

				BCcFilterBinaryCondition<String> condition = BCsFilterUtils.createCondition(
						BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_CODE,
						BCnComparisonOperator.EQUALS,
						protocolEO.getProtocolCode());
				logicalNode.getChildList().add(condition);
			}
		}

	}

	private Set<String> createFinancialApprovalGridHiddenFieldNameSet(
			BCiSessionUser aSessionUser, BCnFinancialApprovalGridViewType aViewType) {

		Set<String> fields = new HashSet<>();

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT);

		if (!BCnFinancialApprovalGridViewType.PENDING_AUTHORIZATIONS_OVERVIEW.equals(aViewType)) {
			fields.add(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES);
		}

		fields.add(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.OPPORTUNITY_ID_PROPERTY);
		fields.add(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.REFERENCE_PROPERTY);
		fields.add(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NAME_PROPERTY);

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_LIST)
	public String getFinancialApprovalBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createFinanceApprovalBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createFinanceApprovalBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				null,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> {
					List<BCiFinancialApprovalItemOTO> financialApprovalItemList = financeDAO.getFinancialApprovalItemList(
							financialApprovalSecurityCondition.getMarketMandantCondition(),
							financialApprovalSecurityCondition.getIsConfidential(),
							financialApprovalSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
							dataFilter);
					financialApprovalItemList.forEach(e -> normalizeFinancialApprovalItemOTO((BCigdFinancialApprovalItemOTO) e));
					return financialApprovalItemList;
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_OVERVIEW)
	public BCiFinancialApprovalOverviewOTO getFinancialApprovalAuthorizationOverview(
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = null;
		if (aUseDefault) {
			if (aFinancialApprovalAuthorizationGroupId != null) {
				throw new IllegalArgumentException("Financial approval authorization group id must be null!");
			}

			List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
					null,
					null,
					BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
					null,
					sessionUser.getCurrentUserRole(),
					null,
					null);
			if (!financialApprovalAuthorizationGroupList.isEmpty()) {
				financialApprovalAuthorizationGroupEO = financialApprovalAuthorizationGroupList.get(0);
			}
		}
		else if (aFinancialApprovalAuthorizationGroupId != null) {
			financialApprovalAuthorizationGroupEO = financeDAO.getFinancialApprovalAuthorizationGroup(
					aFinancialApprovalAuthorizationGroupId,
					LockMode.NONE);
		}

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				null,
				false);

		Long financialApprovalAuthorizationCount = financeDAO.getFinancialApprovalAuthorizationCount(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				financialApprovalAuthorizationGroupEO != null
						? financialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId()
						: null,
				null,
				Collections.singletonList(BCnFinancialApprovalState.RUNNING),
				Collections.singletonList(BCnFinancialApprovalAuthorizationState.PENDING));

		BCiFinancialApprovalOverviewItemOTO financialApprovalOverviewItemOTO = financialApprovalTOHelper.fillFinancialApprovalOverviewItemOTO(
				new BCcgdFinancialApprovalOverviewItemOTO(),
				financialApprovalAuthorizationCount,
				BCnFinancialApprovalGridViewType.PENDING_AUTHORIZATIONS_OVERVIEW);

		BCiKeyValueOTO<BCcDataId, String> groupKeyValueOTO;
		if (financialApprovalAuthorizationGroupEO != null) {
			groupKeyValueOTO = financialApprovalTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					financialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId(),
					financialApprovalAuthorizationGroupEO.getAuthorizationGroupName());
		}
		else {
			groupKeyValueOTO = financialApprovalTOHelper.createAllItemKeyValueOTO();
		}

		BCnPermissionLevel financialApprovalListViewingPermissionLevel = financeSecurityResolver.resolveFinancialApprovalListViewingPermissionLevel(
				sessionUser);

		BCigdFinancialApprovalOverviewOTO financialApprovalOverviewOTO = financialApprovalTOHelper.fillFinancialApprovalOverviewOTO(
				new BCcgdFinancialApprovalOverviewOTO(),
				groupKeyValueOTO,
				financialApprovalOverviewItemOTO,
				financialApprovalListViewingPermissionLevel);
		return financialApprovalOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findFinancialApprovalAuthorizationGroups(String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
				null,
				null,
				BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
				null,
				null,
				null,
				aSearchPattern);

		BCiKeyValueOTO<BCcDataId, String> allItemKeyValueOTO = financialApprovalTOHelper.createAllItemKeyValueOTO();

		Stream<BCigdKeyValueOTO<BCcDataId, String>> stream = financialApprovalAuthorizationGroupList.stream().map(a -> financialApprovalTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				a.getFinancialApprovalAuthorizationGroupId(),
				a.getAuthorizationGroupName()));
		List<BCiKeyValueOTO<BCcDataId, String>> result = Stream.concat(Stream.of(allItemKeyValueOTO), stream).collect(Collectors.toList());

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.GENERATE_FINANCIAL_APPROVAL_REPORT)
	public String getFinancialApprovalReportAsyncProcess(BCiDataFilterITO<?> aDataFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalReport(
						aDataFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createFinancialApprovalReport(
			BCiDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				null,
				false);

		List<BCcDataId> financialApprovalIdList = financeDAO.getFinancialApprovalIdList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				financialApprovalSecurityCondition.getIsConfidential(),
				aFilter);

		List<BCiFinancialApprovalReportItemOTO> reportItemList = new ArrayList<>();
		for (BCcDataId financialApprovalId : financialApprovalIdList) {

			BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(
					financialApprovalId,
					LockMode.NONE);

			BCcProtocolEO protocolEO = financialApprovalEO.getProtocol();
			BCcUserEO ownerUserEO;
			if (protocolEO != null) {
				BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
				ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;
			}
			else {
				ownerUserEO = null;
			}

			List<String> financialApprovalCarSegmentNameList = financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
					.map(BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment)
					.filter(Objects::nonNull)
					.map(BCcFinancialApprovalCarSegmentEO::getCarSegmentName)
					.filter(Objects::nonNull)
					.collect(Collectors.toList());

			List<BCiFinancialApprovalReportAuthorizationItemOTO> authorizationItemList = financialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection().stream()
					.flatMap(aFinancialApprovalAuthorizationRankingGroupEO -> aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream())
					.map(aFinancialApprovalAuthorizationEO -> financialApprovalTOHelper.fillFinancialApprovalReportAuthorizationItemOTO(
							new BCcgdFinancialApprovalReportAuthorizationItemOTO(),
							aFinancialApprovalAuthorizationEO
					))
					.collect(Collectors.toList());

			String financialApprovalUrl = applicationLinkProvider.getFinancialApprovalUrl(financialApprovalId, false);

			BCiFinancialApprovalReportItemOTO reportItemOTO = financialApprovalTOHelper.fillFinancialApprovalReportItemOTO(
					new BCcgdFinancialApprovalReportItemOTO(),
					financialApprovalEO,
					ownerUserEO,
					financialApprovalUrl,
					financialApprovalCarSegmentNameList,
					authorizationItemList);
			reportItemList.add(reportItemOTO);
		}

		BCiFinancialApprovalReportDataOTO reportDataOTO = financialApprovalTOHelper.fillFinancialApprovalReportDataOTO(
				new BCcgdFinancialApprovalReportDataOTO(),
				reportItemList);

		BCcDataId documentId = getDataReportExecutor().generateReport(
				financialApprovalReportService,
				aProcessTask,
				() -> reportDataOTO);

		return documentId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalDetailOTO getFinancialApprovalDetail(BCcDataId aFinancialApprovalId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);
		BCcProtocolEO protocolEO = financialApprovalEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = financialApprovalEO.getProtocolRequest();
		BCcProfitabilityStudyEO profitabilityStudyEO = financialApprovalEO.getProfitabilityStudy();
		BCcCustomerEO customerEO = financialApprovalEO.getCustomer();

		BCnPermissionLevel protocolViewingPermissionLevel;
		if (protocolEO != null) {
			protocolViewingPermissionLevel = protocolSecurityResolver.resolveProtocolViewingPermissionLevel(
					sessionUser,
					protocolEO.getProtocolId());
		}
		else {
			protocolViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel protocolRequestViewingPermissionLevel;
		if (protocolRequestEO != null) {
			protocolRequestViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(
					sessionUser,
					protocolRequestEO.getProtocolRequestId());
		}
		else {
			protocolRequestViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		String externalProfitabilityStudyUrl;
		BCnPermissionLevel externalProfitabilityStudyViewingPermissionLevel;
		if (profitabilityStudyEO != null) {
			externalProfitabilityStudyUrl = contribProvider.getExternalProfitabilityStudyUrl(profitabilityStudyEO.getProfitabilityStudyId());
			externalProfitabilityStudyViewingPermissionLevel = protocolSecurityResolver.resolveExternalProfitabilityStudyViewingPermissionLevel(
					sessionUser,
					profitabilityStudyEO.getProfitabilityStudyId());
		}
		else {
			externalProfitabilityStudyUrl = null;
			externalProfitabilityStudyViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel marketFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMarketFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCnPermissionLevel mandantFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMandantFieldPermissionLevel(
				sessionUser,
				null,
				null,
				null,
				null,
				aFinancialApprovalId);
		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());
		BCnPermissionLevel financialApprovalDeletionPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCnPermissionLevel financialApprovalStateModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalStateModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCnPermissionLevel financialApprovalBaseDataViewingPermissionLevel =
				financeSecurityResolver.resolveFinancialApprovalBaseDataViewingPermissionLevel(sessionUser, aFinancialApprovalId);
		BCnPermissionLevel financialApprovalAuthorizationListViewingPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationListViewingPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCnPermissionLevel financialApprovalRequestListViewingPermissionLevel =
				financeSecurityResolver.resolveFinancialApprovalRequestListViewingPermissionLevel(sessionUser, aFinancialApprovalId);

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = financialApprovalTOHelper.fillFinancialApprovalDetailOTO(
				new BCcgdFinancialApprovalDetailOTO(),
				financialApprovalEO,
				externalProfitabilityStudyUrl,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				customerViewingPermissionLevel,
				protocolViewingPermissionLevel,
				protocolRequestViewingPermissionLevel,
				externalProfitabilityStudyViewingPermissionLevel,
				financialApprovalDeletionPermissionLevel,
				financialApprovalStateModificationPermissionLevel,
				financialApprovalBaseDataViewingPermissionLevel,
				financialApprovalAuthorizationListViewingPermissionLevel,
				financialApprovalRequestListViewingPermissionLevel);

		return financialApprovalDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalDetailOTO getFinancialApprovalDetailForNew(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCiSessionUser sessionUser = getSessionUser();

		boolean profitabilityStudyValid = validateProfitabilityStudy(aProfitabilityStudyId);
		BCcDataId profitabilityStudyId = profitabilityStudyValid ? aProfitabilityStudyId : null;

		validateFinancialApprovalCreationAccess(sessionUser, aCustomerId, aProtocolId, aProtocolRequestId, profitabilityStudyId);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();

		BCcProfitabilityStudyEO profitabilityStudyEO = null;
		String externalProfitabilityStudyUrl = null;
		BCnPermissionLevel externalProfitabilityStudyViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		if (profitabilityStudyId != null) {
			profitabilityStudyEO = protocolDAO.getProfitabilityStudy(profitabilityStudyId, LockMode.NONE);

			externalProfitabilityStudyUrl = contribProvider.getExternalProfitabilityStudyUrl(profitabilityStudyEO.getProfitabilityStudyId());
			externalProfitabilityStudyViewingPermissionLevel = protocolSecurityResolver.resolveExternalProfitabilityStudyViewingPermissionLevel(
					sessionUser,
					profitabilityStudyEO.getProfitabilityStudyId());
		}

		BCcCustomerEO customerEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> aCustomerEO,
				BCcProtocolEO::getCustomer,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getCustomer(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getCustomer(),
				null);
		BCcProtocolEO protocolEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				profitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> aProtocolEO,
				BCcProtocolRequestEO::getProtocol,
				BCcProfitabilityStudyEO::getProtocol,
				null);
		BCcProtocolRequestEO protocolRequestEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				profitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> null,
				aProtocolRequestEO -> aProtocolRequestEO,
				BCcProfitabilityStudyEO::getProtocolRequest,
				null);

		BCnPermissionLevel marketFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalStateModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());
		BCnPermissionLevel protocolViewingPermissionLevel = protocolEO != null
				? protocolSecurityResolver.resolveProtocolViewingPermissionLevel(sessionUser, protocolEO.getProtocolId())
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolRequestViewingPermissionLevel = protocolRequestEO != null
				? protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(sessionUser, protocolRequestEO.getProtocolRequestId())
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel financialApprovalAuthorizationListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalRequestListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = financialApprovalTOHelper.fillFinancialApprovalDetailOTOForNew(
				new BCcgdFinancialApprovalDetailOTO(),
				customerEO,
				protocolEO,
				protocolRequestEO,
				BCnDataOriginType.APPLICATION,
				profitabilityStudyEO,
				externalProfitabilityStudyUrl,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				customerViewingPermissionLevel,
				protocolViewingPermissionLevel,
				protocolRequestViewingPermissionLevel,
				externalProfitabilityStudyViewingPermissionLevel,
				financialApprovalDeletionPermissionLevel,
				financialApprovalStateModificationPermissionLevel,
				financialApprovalBaseDataViewingPermissionLevel,
				financialApprovalAuthorizationListViewingPermissionLevel,
				financialApprovalRequestListViewingPermissionLevel);

		return financialApprovalDetailOTO;
	}

	private boolean validateProfitabilityStudy(BCcDataId aProfitabilityStudyId) {
		if (aProfitabilityStudyId == null) {
			return true;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
		return BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalCreationResultOTO createFinancialApproval(
			BCiNewFinancialApprovalITO aNewFinancialApprovalITO,
			List<String> aConfirmedMessageCodeList) {

		BCiSessionUser sessionUser = getSessionUser();

		boolean profitabilityStudyValid = validateProfitabilityStudy(aNewFinancialApprovalITO.getProfitabilityStudyId());
		if (!profitabilityStudyValid) {
			throw new IllegalArgumentException("Profitability study in not valid!");
		}

		validateFinancialApprovalCreationAccess(
				sessionUser,
				aNewFinancialApprovalITO.getCustomerId(),
				aNewFinancialApprovalITO.getProtocolId(),
				aNewFinancialApprovalITO.getProtocolRequestId(),
				aNewFinancialApprovalITO.getProfitabilityStudyId());

		BCiFinancialApprovalData financialApprovalData = financialApprovalCoreService.resolveFinancialApprovalDefaultData(
				aNewFinancialApprovalITO.getCustomerId(),
				aNewFinancialApprovalITO.getMandantId(),
				aNewFinancialApprovalITO.getProtocolId(),
				aNewFinancialApprovalITO.getProtocolRequestId(),
				aNewFinancialApprovalITO.getProfitabilityStudyId());
		BCcFinancialApprovalEO financialApprovalEO = createDefaultFinancialApproval(financialApprovalData);

		if (aNewFinancialApprovalITO.getProfitabilityStudyId() != null) {
			BCcFinancialApprovalDocumentEO profitabilityStudyDocumentEO = financialApprovalEO.getFinancialApprovalDocumentCollection().stream()
					.filter(financialApprovalDocumentEO -> financialApprovalDocumentEO.getFinancialApprovalDocumentType().isDealSheet()
							&& BCnFinancialApprovalDocumentOriginType.PROFITABILITY_STUDY.equals(financialApprovalDocumentEO.getOriginType()))
					.findAny().orElse(null);
			if (profitabilityStudyDocumentEO != null) {

				if (!resolveIsMessageConfirmed(aConfirmedMessageCodeList, PROFITABILITY_STUDY_DOCUMENT_DOWNLOAD_SUCCESSFUL_MESSAGE_CODE)) {

					BCcDataId defaultDocumentId = profitabilityStudyDocumentEO.getDocument().getDocumentId();
					boolean isDefaultDocument = aNewFinancialApprovalITO.getDocumentList().stream()
							.anyMatch(financialApprovalDocumentITO -> financialApprovalDocumentITO.getDocumentId().equals(defaultDocumentId));

					if (!isDefaultDocument) {
						String msg = BCsLocalizator.getText(BCrgPSAFSBundle.FINANCIALAPPROVAL_FACADE_PROFITABILITYSTUDYDOCUMENTSUCCESSF);

						BCigdSkippableMessageOTO skippableMessageOTO = financialApprovalTOHelper.fillSkippableMessageOTO(
								new BCcgdSkippableMessageOTO(),
								BCnMessageType.WARNING,
								msg,
								true,
								PROFITABILITY_STUDY_DOCUMENT_DOWNLOAD_SUCCESSFUL_MESSAGE_CODE);

						BCnPermissionLevel financialApprovalDocumentModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentModificationPermissionLevel(
								sessionUser,
								aNewFinancialApprovalITO.getCustomerId(),
								aNewFinancialApprovalITO.getProtocolId(),
								aNewFinancialApprovalITO.getProtocolRequestId(),
								aNewFinancialApprovalITO.getProfitabilityStudyId(),
								null,
								profitabilityStudyDocumentEO.getFinancialApprovalDocumentId(),
								defaultDocumentId);

						BCiFinancialApprovalDocumentOTO financialApprovalDocumentOTO = financialApprovalTOHelper.fillFinancialApprovalDocumentOTO(
								new BCcgdFinancialApprovalDocumentOTO(),
								profitabilityStudyDocumentEO,
								financialApprovalDocumentModificationPermissionLevel);

						BCigdFinancialApprovalCreationResultOTO financialApprovalCreationResultOTO = financialApprovalTOHelper.fillFinancialApprovalCreationResultOTO(
								new BCcgdFinancialApprovalCreationResultOTO(),
								false,
								null,
								financialApprovalDocumentOTO,
								List.of(skippableMessageOTO));
						return financialApprovalCreationResultOTO;
					}
				}
			}
			else {
				String msg = BCsLocalizator.getText(BCrgPSAFSBundle.FINANCIALAPPROVAL_FACADE_PROFITABILITYSTUDYDOCUMENTNOTCOMPL);

				BCigdSkippableMessageOTO skippableMessageOTO = financialApprovalTOHelper.fillSkippableMessageOTO(
						new BCcgdSkippableMessageOTO(),
						BCnMessageType.WARNING,
						msg,
						false,
						PROFITABILITY_STUDY_DOCUMENT_DOWNLOAD_NOT_COMPLETED_MESSAGE_CODE);

				BCigdFinancialApprovalCreationResultOTO financialApprovalCreationResultOTO = financialApprovalTOHelper.fillFinancialApprovalCreationResultOTO(
						new BCcgdFinancialApprovalCreationResultOTO(),
						false,
						null,
						null,
						List.of(skippableMessageOTO));
				return financialApprovalCreationResultOTO;
			}
		}

		financialApprovalEO.setFinancialApprovalState(BCnFinancialApprovalState.IN_PROCESS);
		financialApprovalEO.setCancellationReason(null);

		updateFinancialApprovalData(
				sessionUser,
				financialApprovalEO,
				aNewFinancialApprovalITO);

		BCiFinancialApprovalCreationResultOTO financialApprovalCreationResultOTO = financialApprovalTOHelper.fillFinancialApprovalCreationResultOTO(
				new BCcgdFinancialApprovalCreationResultOTO(),
				true,
				financialApprovalEO.getFinancialApprovalId(),
				null,
				null);

		return financialApprovalCreationResultOTO;
	}

	private void validateFinancialApprovalCreationAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCnPermissionLevel financialApprovalCreationPermission;
		if (aCustomerId != null) {
			if (aProfitabilityStudyId != null) {
				throw new IllegalArgumentException("Only one parameter (customerId/profitabilityStudyId) can be not null!");
			}

			financialApprovalCreationPermission = financeSecurityResolver.resolveFinancialApprovalCreationForCustomerPermissionLevel(
					aSessionUser,
					aCustomerId);
		}
		else if (aProfitabilityStudyId != null || aProtocolId != null || aProtocolRequestId != null) {
			financialApprovalCreationPermission = financeSecurityResolver.resolveFinancialApprovalCreationPermissionLevel(
					aSessionUser,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId);
		}
		else {
			throw new IllegalArgumentException("Missing creation context (customerId/profitabilityStudyId)");
		}

		if (!BCnPermissionLevel.ENABLED.equals(financialApprovalCreationPermission)) {
			throw new AccessDeniedException("User can not create financial approval!");
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_FOR_CUSTOMER)
	public BCiFinancialApprovalCustomerSelectionOTO getFinancialApprovalCustomerSelection() {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel simplifiedCustomerCreationPermissionLevel = customerSecurityResolver.resolveSimplifiedCustomerCreationPermissionLevel(
				sessionUser);

		BCiFinancialApprovalCustomerSelectionOTO financialApprovalCustomerSelectionOTO = financialApprovalTOHelper.fillFinancialApprovalCustomerSelectionOTO(
				new BCcgdFinancialApprovalCustomerSelectionOTO(),
				simplifiedCustomerCreationPermissionLevel);

		return financialApprovalCustomerSelectionOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_FOR_CUSTOMER)
	public List<BCiCustomerKeyValueOTO> findCustomers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				false,
				true);

		List<BCiCustomerKeyValueOTO> customerList = customerTOResolver.findCustomers(
				sessionUser,
				null,
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				false);
		return customerList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalEO.class, idParamName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public void deleteFinancialApproval(BCcDataId aFinancialApprovalId, Long aChangeTimestamp) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.PESSIMISTIC_WRITE);

		financialApprovalEO.setChangeTimestamp(aChangeTimestamp);
		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolRequestEO protocolRequestEO = financialApprovalEO.getProtocolRequest();
		BCcProtocolEO protocolEO = financialApprovalEO.getProtocol();
		BCcProfitabilityStudyEO profitabilityStudyEO = financialApprovalEO.getProfitabilityStudy();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		if (protocolRequestEO != null) {
			if (BCsObjectUtils.objectsEqual(protocolRequestEO.getCurrentFinancialApproval(), financialApprovalEO)) {
				protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
						modificationContext,
						protocolRequestEO.getProtocolRequestId(),
						BCnFinancialApprovalCancellationReason.USER);
			}
		}
		else if (protocolEO != null) {
			if (BCsObjectUtils.objectsEqual(protocolEO.getCurrentFinancialApproval(), financialApprovalEO)) {
				protocolCoreService.invalidateCurrentProtocolFinancialApproval(
						modificationContext,
						protocolEO.getProtocolId(),
						BCnFinancialApprovalCancellationReason.USER);
			}
		}

		financeDAO.deleteFinancialApproval(financialApprovalEO);

		if (profitabilityStudyEO != null) {
			if (protocolRequestEO != null) {
				protocolCoreService.updateProtocolRequestState(modificationContext, protocolRequestEO.getProtocolRequestId());
			}
			else if (protocolEO != null) {
				protocolCoreService.updateProtocolState(modificationContext, protocolEO.getProtocolId());
			}
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_BASE_DATA, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalBaseDataOTO getFinancialApprovalBaseData(BCcDataId aFinancialApprovalId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);
		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream().map(
				BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment).collect(
				Collectors.toList());

		BCnPermissionLevel marketFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMarketFieldPermissionLevel(
				sessionUser,
				aFinancialApprovalId);

		BCnPermissionLevel financialApprovalBaseDataModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalBaseDataModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = resolveFinancialApprovalBaseDataOTO(
				sessionUser,
				null,
				null,
				null,
				null,
				financialApprovalEO.getFinancialApprovalId(),
				financialApprovalEO.getMarket(),
				financialApprovalEO.getMandant(),
				financialApprovalEO,
				null,
				null,
				financialApprovalCarSegmentList,
				marketFieldPermissionLevel,
				financialApprovalBaseDataModificationPermissionLevel);

		return financialApprovalBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiFinancialApprovalBaseDataOTO getFinancialApprovalBaseDataForNew(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aSourceFinancialApprovalId,
			Boolean aCopySourceFinancialApprovalDocuments) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		validateFinancialApprovalCreationAccess(sessionUser, aCustomerId, aProtocolId, aProtocolRequestId, aProfitabilityStudyId);

		boolean profitabilityStudyValid = validateProfitabilityStudy(aProfitabilityStudyId);
		BCcDataId profitabilityStudyId = profitabilityStudyValid ? aProfitabilityStudyId : null;

		boolean isProtocolManagementRequired = resolveIsProtocolContextEnabled(aProtocolId, aProtocolRequestId, profitabilityStudyId);

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				sessionUser,
				isProtocolManagementRequired,
				true);

		BCcFinancialApprovalEO sourceFinancialApprovalEO = null;
		if (aSourceFinancialApprovalId != null) {
			sourceFinancialApprovalEO = financeDAO.getFinancialApproval(aSourceFinancialApprovalId, LockMode.NONE);
		}

		validateSourceFinancialApproval(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				sourceFinancialApprovalEO,
				aCopySourceFinancialApprovalDocuments,
				financialApprovalSecurityCondition);

		BCcMarketEO marketEO = null;
		BCcMandantEO mandantEO = null;
		if (!isProtocolManagementRequired) {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			marketEO = customerEO.getMarket();
			mandantEO = sourceFinancialApprovalEO != null
					? sourceFinancialApprovalEO.getMandant()
					: resolveDefaultMandant(sessionUser, financialApprovalSecurityCondition.getMarketMandantCondition(), marketEO);
		}

		BCiFinancialApprovalData financialApprovalData = financialApprovalCoreService.resolveFinancialApprovalDefaultData(
				aCustomerId,
				mandantEO != null ? mandantEO.getMandantId() : null,
				aProtocolId,
				aProtocolRequestId,
				profitabilityStudyId);
		BCcFinancialApprovalEO defaultFinancialApprovalEO = createDefaultFinancialApproval(financialApprovalData);

		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financialApprovalData.getCarSegmentIdList().stream()
				.map(e -> financeDAO.getFinancialApprovalCarSegment(e, LockMode.NONE))
				.collect(Collectors.toList());

		BCnPermissionLevel marketFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalBaseDataModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = resolveFinancialApprovalBaseDataOTO(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				profitabilityStudyId,
				null,
				defaultFinancialApprovalEO.getMarket() != null ? defaultFinancialApprovalEO.getMarket() : marketEO,
				defaultFinancialApprovalEO.getMandant() != null ? defaultFinancialApprovalEO.getMandant() : mandantEO,
				defaultFinancialApprovalEO,
				sourceFinancialApprovalEO,
				aCopySourceFinancialApprovalDocuments,
				financialApprovalCarSegmentList,
				marketFieldPermissionLevel,
				financialApprovalBaseDataModificationPermissionLevel);

		return financialApprovalBaseDataOTO;

	}

	private void validateSourceFinancialApproval(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcFinancialApprovalEO aSourceFinancialApprovalEO,
			Boolean aCopySourceFinancialApprovalDocuments,
			BCiGeneralMarketMandantSecurityCondition aMarketMandantSecurityCondition) {

		if (aCopySourceFinancialApprovalDocuments != null && aSourceFinancialApprovalEO == null) {
			throw new IllegalArgumentException("copying documents is allowed only when source financial approval is defined!");
		}

		if (aSourceFinancialApprovalEO == null) {
			return;
		}

		BCnPermissionLevel sourceFinancialApprovalViewingPermissionLevel =
				financeSecurityResolver.resolveFinancialApprovalViewingPermissionLevel(
						aSessionUser,
						aSourceFinancialApprovalEO.getFinancialApprovalId());
		if (!BCnPermissionLevel.ENABLED.equals(sourceFinancialApprovalViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not view the source Financial Approval!");
		}

		BCcProtocolEO sourceProtocolEO = aSourceFinancialApprovalEO.getProtocol();
		BCcCustomerEO sourceCustomerEO = aSourceFinancialApprovalEO.getCustomer();

		BCcCustomerEO customerEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> aCustomerEO,
				BCcProtocolEO::getCustomer,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getCustomer(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getCustomer(),
				null);
		BCcProtocolEO protocolEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> aProtocolEO,
				BCcProtocolRequestEO::getProtocol,
				BCcProfitabilityStudyEO::getProtocol,
				null);

		if (!BCsObjectUtils.objectsEqual(customerEO, sourceCustomerEO)) {
			throw new IllegalArgumentException("Invalid customer context!");
		}
		if (!BCsObjectUtils.objectsEqual(protocolEO, sourceProtocolEO, true)) {
			throw new IllegalArgumentException("Invalid customer context!");
		}
		BCsFacadeValidationUtils.validateMarketContext(customerEO.getMarket(), aSourceFinancialApprovalEO);

		if (protocolEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(protocolEO.getMarketMandant(), aSourceFinancialApprovalEO);
		}

		BCsFacadeValidationUtils.validateMarketMandantContext(
				aMarketMandantSecurityCondition.getMarketMandantCondition(),
				aSourceFinancialApprovalEO.getMarketMandant());

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiAvailableFinancialApprovalBrowseViewOTO getAvailableFinancialApprovalBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		validateFinancialApprovalCreationAccess(sessionUser, aCustomerId, aProtocolId, aProtocolRequestId, aProfitabilityStudyId);

		BCcCustomerEO customerEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> aCustomerEO,
				BCcProtocolEO::getCustomer,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getCustomer(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getCustomer(),
				null);
		BCcProtocolEO protocolEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> aProtocolEO,
				BCcProtocolRequestEO::getProtocol,
				BCcProfitabilityStudyEO::getProtocol,
				null);

		if (protocolEO == null) {
			if (customerEO == null || aMandantId == null) {
				throw new IllegalStateException("Either protocol must be resolvable, or customer and mandant must not be null.");
			}
		}

		BCcDataId resolvedCustomerId = customerEO == null ? null : customerEO.getCustomerId();
		BCcDataId resolvedProtocolId = protocolEO == null ? null : protocolEO.getProtocolId();

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition =
				financeSecurityResolver.resolveFinancialApprovalSecurityCondition(sessionUser, null, false);

		List<BCiAvailableFinancialApprovalItemOTO> itemList = financeDAO.getAvailableFinancialApprovalItemList(
				resolvedCustomerId,
				resolvedProtocolId,
				aMandantId,
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				aDataFilter);

		Long itemCount = financeDAO.getAvailableFinancialApprovalItemCount(
				resolvedCustomerId,
				resolvedProtocolId,
				aMandantId,
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				financialApprovalSecurityCondition.getIsConfidential(),
				aDataFilter);

		BCiAvailableFinancialApprovalBrowseViewOTO resultOTO = financialApprovalTOHelper.fillAvailableFinancialApprovalBrowseViewOTO(
				new BCcgdAvailableFinancialApprovalBrowseViewOTO(),
				itemList,
				itemCount);

		return resultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiGridConfigurationOTO modifyAvailableFinancialApprovalGridConfiguration(
			BCnAvailableFinancialApprovalGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getAvailableFinancialApprovalBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aMandantId,
			BCiExportDataFilterITO<?> aFilter) {
		/* HPTASK simon.kohout 23.08.2024 12:57 missing permission check */
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createAvailableFinanceApprovalBrowseExport(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aMandantId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * Creates available finance approval browse export
	 *
	 * @param aCustomerId id
	 * @param aProtocolId id
	 * @param aProtocolRequestId id
	 * @param aProfitabilityStudyId id
	 * @param aMandantId id
	 * @param aFilter filter
	 * @param aProcessTask process task
	 * @return available finance approval browse export
	 */
	private BCcDataId createAvailableFinanceApprovalBrowseExport(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aMandantId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		/* HPTASK simon.kohout 23.08.2024 12:56 Can we share this part with the browse view method? Maybe private method that would return Tripe<CustomerId,ProtocolId,MarketMandantId> ? It could also handle permission + input validation*/

		BCcCustomerEO customerEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> aCustomerEO,
				BCcProtocolEO::getCustomer,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getCustomer(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getCustomer(),
				null);
		BCcProtocolEO protocolEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> aProtocolEO,
				BCcProtocolRequestEO::getProtocol,
				BCcProfitabilityStudyEO::getProtocol,
				null);
		BCcProtocolRequestEO protocolRequestEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				null,
				aCustomerEO -> null,
				aProtocolEO -> null,
				aProtocolRequestEO -> aProtocolRequestEO,
				BCcProfitabilityStudyEO::getProtocolRequest,
				null);

		if (protocolEO == null) {
			if (customerEO == null || aMandantId == null) {
				throw new IllegalStateException("Either protocol must be resolvable, or customer and mandant must not be null.");
			}
		}

		BCcDataId resolvedCustomerId = customerEO == null ? null : customerEO.getCustomerId();
		BCcDataId resolvedProtocolId;
		if (protocolEO == null) {
			if (protocolRequestEO == null) {
				resolvedProtocolId = null;
			}
			else {
				resolvedProtocolId = protocolRequestEO.getProtocol().getProtocolId();
			}
		}
		else {
			resolvedProtocolId = protocolEO.getProtocolId();
		}

		BCiFinancialApprovalSecurityCondition financialApprovalSecurityCondition =
				financeSecurityResolver.resolveFinancialApprovalSecurityCondition(sessionUser, null, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> {
					List<BCiAvailableFinancialApprovalItemOTO> financialApprovalItemList = financeDAO.getAvailableFinancialApprovalItemList(
							resolvedCustomerId,
							resolvedProtocolId,
							aMandantId,
							financialApprovalSecurityCondition.getMarketMandantCondition(),
							financialApprovalSecurityCondition.getIsConfidential(),
							dataFilter);
					return financialApprovalItemList;
				}));

		return exportDocId;
	}

	private boolean resolveIsProtocolContextEnabled(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {
		return aProtocolId != null || aProtocolRequestId != null || aProfitabilityStudyId != null;
	}

	private BCiFinancialApprovalBaseDataOTO resolveFinancialApprovalBaseDataOTO(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcFinancialApprovalEO aSourceFinancialApprovalEO,
			Boolean aCopySourceFinancialApprovalDocuments,
			List<BCcFinancialApprovalCarSegmentEO> aFinancialApprovalCarSegmentList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalBaseDataModificationPermissionLevel) {

		BCnPermissionLevel mandantFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMandantFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel profitabilityStudyCodeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalProfitabilityStudyCodeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel financialApprovalPropertiesFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPropertiesFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel totalCarCountFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTotalCarCountFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel requestedTotalCarCountFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalRequestedTotalCarCountFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel isConfidentialFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalIsConfidentialFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel bevFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalBevFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel phevFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPhevFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel grossProfitPerCarFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalGrossProfitPerCarFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel grossProfitRatioFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalGrossProfitRatioFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel grossProfitGapFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalGrossProfitGapFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel exchangeRateFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalExchangeRateFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel customerCategoryFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalCustomerCategoryFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel salesTypeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalSalesTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel financingTypeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalFinancingTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel f2mMarginFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAdditionalF2mMarginFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel buybackTypeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalBuybackTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel averageMonthlyHoldingCostFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAverageMonthlyHoldingCostFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel envisagedReturnFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel maximalMileageFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMaximalMileageFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel minimalRetentionInMonthsFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMinimalRetentionInMonthsFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel isPaymentTermsFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalIsPaymentTermsFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel paymentTermLeadTimeTypeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel paymentTermLeadTimeFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel paymentTermLeadTimeTypeNameFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeTypeNameFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel paymentTermLeadTimeInDaysFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeInDaysFieldPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = aFinancialApprovalCarSegmentList;
		if (aSourceFinancialApprovalEO != null) {
			copyFinancialApprovalDataForNewFinancialApproval(
					aSessionUser,
					aFinancialApprovalEO,
					aSourceFinancialApprovalEO,
					aCopySourceFinancialApprovalDocuments,
					aCustomerId,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId,
					mandantFieldPermissionLevel,
					profitabilityStudyCodeFieldPermissionLevel,
					isConfidentialFieldPermissionLevel,
					totalCarCountFieldPermissionLevel,
					requestedTotalCarCountFieldPermissionLevel,
					bevFieldPermissionLevel,
					phevFieldPermissionLevel,
					grossProfitPerCarFieldPermissionLevel,
					grossProfitRatioFieldPermissionLevel,
					grossProfitGapFieldPermissionLevel,
					exchangeRateFieldPermissionLevel,
					customerCategoryFieldPermissionLevel,
					salesTypeFieldPermissionLevel,
					financingTypeFieldPermissionLevel,
					f2mMarginFieldPermissionLevel,
					buybackTypeFieldPermissionLevel,
					averageMonthlyHoldingCostFieldPermissionLevel,
					envisagedReturnFieldPermissionLevel,
					maximalMileageFieldPermissionLevel,
					minimalRetentionInMonthsFieldPermissionLevel,
					isPaymentTermsFieldPermissionLevel,
					paymentTermLeadTimeTypeFieldPermissionLevel,
					paymentTermLeadTimeFieldPermissionLevel,
					paymentTermLeadTimeTypeNameFieldPermissionLevel, paymentTermLeadTimeInDaysFieldPermissionLevel);
			financialApprovalCarSegmentList = aSourceFinancialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
					.map(BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment)
					.collect(Collectors.toList());
		}

		boolean areF2mValuesSupported = resolveAreF2mValuesSupported(aFinancialApprovalEO.getFinancingType());
		boolean areBuybackValuesSupported = resolveAreBuybackValuesSupported(aFinancialApprovalEO.getBuybackType());

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcCurrencyEO exchangeCurrencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);

		boolean isProfitabilityStudyDocument = false;
		List<BCiFinancialApprovalDocumentOTO> financialApprovalDocumentList = new ArrayList<>();
		for (BCcFinancialApprovalDocumentEO financialApprovalDocumentEO : aFinancialApprovalEO.getFinancialApprovalDocumentCollection()) {

			BCnPermissionLevel financialApprovalDocumentModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentModificationPermissionLevel(
					aSessionUser,
					aCustomerId,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId,
					aFinancialApprovalId,
					financialApprovalDocumentEO.getFinancialApprovalDocumentId(),
					financialApprovalDocumentEO.getDocument().getDocumentId());

			BCiFinancialApprovalDocumentOTO financialApprovalDocumentOTO = financialApprovalTOHelper.fillFinancialApprovalDocumentOTO(
					new BCcgdFinancialApprovalDocumentOTO(),
					financialApprovalDocumentEO,
					financialApprovalDocumentModificationPermissionLevel);

			financialApprovalDocumentList.add(financialApprovalDocumentOTO);
			isProfitabilityStudyDocument =
					isProfitabilityStudyDocument || (financialApprovalDocumentEO.getFinancialApprovalDocumentType().isDealSheet()
							&& BCnFinancialApprovalDocumentOriginType.PROFITABILITY_STUDY.equals(financialApprovalDocumentEO.getOriginType()));
		}

		Map<String, String> tooltipMap = resolveTooltipMap();
		BCiFinancialApprovalFieldSecurityCondition financialApprovalFieldSecurityCondition = financeSecurityResolver.resolveFinancialApprovalFieldSecurityCondition(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveFinancialApprovalBaseDataFieldDescriptionList(
				financialApprovalFieldSecurityCondition);
		String financialApprovalProperties = resolveFinancialApprovalProperties(aFinancialApprovalEO);

		boolean isDelayedProfitabilityStudyDocumentWarning =
				aFinancialApprovalId == null && aProfitabilityStudyId != null && !isProfitabilityStudyDocument;

		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = financialApprovalTOHelper.fillFinancialApprovalBaseDataOTO(
				new BCcgdFinancialApprovalBaseDataOTO(),
				aFinancialApprovalEO.getFinancialApprovalId() == null && aSourceFinancialApprovalEO == null,
				aMarketEO,
				aMandantEO,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalEO,
				financialApprovalProperties,
				exchangeCurrencyEO,
				isDelayedProfitabilityStudyDocumentWarning,
				tooltipMap,
				fieldDescriptorList,
				financialApprovalCarSegmentList,
				financialApprovalDocumentList,
				aMarketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				profitabilityStudyCodeFieldPermissionLevel,
				isConfidentialFieldPermissionLevel,
				totalCarCountFieldPermissionLevel,
				requestedTotalCarCountFieldPermissionLevel,
				bevFieldPermissionLevel,
				phevFieldPermissionLevel,
				grossProfitPerCarFieldPermissionLevel,
				grossProfitRatioFieldPermissionLevel,
				grossProfitGapFieldPermissionLevel,
				exchangeRateFieldPermissionLevel,
				customerCategoryFieldPermissionLevel,
				salesTypeFieldPermissionLevel,
				financingTypeFieldPermissionLevel,
				resolveEffectiveFieldPermissionLevel(f2mMarginFieldPermissionLevel, areF2mValuesSupported),
				buybackTypeFieldPermissionLevel,
				resolveEffectiveFieldPermissionLevel(averageMonthlyHoldingCostFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(envisagedReturnFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(maximalMileageFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(minimalRetentionInMonthsFieldPermissionLevel, areBuybackValuesSupported),
				financialApprovalPropertiesFieldPermissionLevel,
				isPaymentTermsFieldPermissionLevel,
				paymentTermLeadTimeTypeFieldPermissionLevel,
				paymentTermLeadTimeFieldPermissionLevel,
				paymentTermLeadTimeTypeNameFieldPermissionLevel,
				paymentTermLeadTimeInDaysFieldPermissionLevel,
				aFinancialApprovalBaseDataModificationPermissionLevel);
		return financialApprovalBaseDataOTO;

	}

	private void copyFinancialApprovalDataForNewFinancialApproval(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aTargetFinancialApprovalEO,
			BCcFinancialApprovalEO aSourceFinancialApprovalEO,
			Boolean aCopySourceFinancialApprovalDocuments,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyCodeFieldPermissionLevel,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aTotalCarCountFieldPermissionLevel,
			BCnPermissionLevel aRequestedTotalCarCountFieldPermissionLevel,
			BCnPermissionLevel aBevFieldPermissionLevel,
			BCnPermissionLevel aPhevFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitPerCarFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitRatioFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitGapFieldPermissionLevel,
			BCnPermissionLevel aExchangeRateFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aSalesTypeFieldPermissionLevel,
			BCnPermissionLevel aFinancingTypeFieldPermissionLevel,
			BCnPermissionLevel aF2mMarginFieldPermissionLevel,
			BCnPermissionLevel aBuybackTypeFieldPermissionLevel,
			BCnPermissionLevel aAverageMonthlyHoldingCostFieldPermissionLevel,
			BCnPermissionLevel aEnvisagedReturnFieldPermissionLevel,
			BCnPermissionLevel aMaximalMileageFieldPermissionLevel,
			BCnPermissionLevel aMinimalRetentionInMonthsFieldPermissionLevel,
			BCnPermissionLevel aIsPaymentTermsFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeNameFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeInDaysFieldPermissionLevel) {

		if (aTargetFinancialApprovalEO.getFinancialApprovalId() != null) {
			throw new IllegalStateException("Copy can be used only to prefill dummy FAW!");
		}

		//marketMandant
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getMarketMandant,
				aTargetFinancialApprovalEO::setMarketMandant,
				aMandantFieldPermissionLevel);
		// profitabilityStudyCode
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getProfitabilityStudyCode,
				aTargetFinancialApprovalEO::setProfitabilityStudyCode,
				aProfitabilityStudyCodeFieldPermissionLevel);
		// isConfidential
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isConfidential,
				aTargetFinancialApprovalEO::setConfidential,
				aIsConfidentialFieldPermissionLevel);

		Integer originalTotalCarCount = aTargetFinancialApprovalEO.getTotalCarCount();
		Integer originalBevCarCount = aTargetFinancialApprovalEO.getBevCarCount();
		BigDecimal originalBevPercentage = aTargetFinancialApprovalEO.getBevPercentage();
		Integer originalPhevCarCount = aTargetFinancialApprovalEO.getPhevCarCount();
		BigDecimal originalPhevPercentage = aTargetFinancialApprovalEO.getPhevPercentage();

		// totalCarCount
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getTotalCarCount,
				aTargetFinancialApprovalEO::setTotalCarCount,
				aTotalCarCountFieldPermissionLevel);
		// requestedTotalCarCount
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getRequestedTotalCarCount,
				aTargetFinancialApprovalEO::setRequestedTotalCarCount,
				aRequestedTotalCarCountFieldPermissionLevel);
		// bevPercentage
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getBevPercentage,
				aTargetFinancialApprovalEO::setBevPercentage,
				aBevFieldPermissionLevel);
		// phevPercentage
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPhevPercentage,
				aTargetFinancialApprovalEO::setPhevPercentage,
				aPhevFieldPermissionLevel);

		Pair<BigDecimal, Integer> bev = calculateCarCountPercentage(
				aTargetFinancialApprovalEO.getTotalCarCount(),
				originalTotalCarCount,
				aTargetFinancialApprovalEO.getBevPercentage(),
				originalBevPercentage,
				originalBevCarCount);
		Pair<BigDecimal, Integer> phev = calculateCarCountPercentage(
				aTargetFinancialApprovalEO.getTotalCarCount(),
				aSourceFinancialApprovalEO.getTotalCarCount(),
				aTargetFinancialApprovalEO.getPhevPercentage(),
				originalPhevPercentage,
				originalPhevCarCount);
		Integer iceCarCount = resolveIceCarCount(aTargetFinancialApprovalEO.getTotalCarCount(), bev, phev);

		aTargetFinancialApprovalEO.setBevPercentage(bev.getLeft());
		aTargetFinancialApprovalEO.setBevCarCount(bev.getRight());
		aTargetFinancialApprovalEO.setPhevPercentage(phev.getLeft());
		aTargetFinancialApprovalEO.setPhevCarCount(phev.getRight());
		aTargetFinancialApprovalEO.setIceCarCount(iceCarCount);

		// grossProfitPerCar
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getGrossProfitPerCar,
				aTargetFinancialApprovalEO::setGrossProfitPerCar,
				aGrossProfitPerCarFieldPermissionLevel);
		// grossProfitRatio
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getGrossProfitRatio,
				aTargetFinancialApprovalEO::setGrossProfitRatio,
				aGrossProfitRatioFieldPermissionLevel);
		// grossProfitGap
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getGrossProfitGap,
				aTargetFinancialApprovalEO::setGrossProfitGap,
				aGrossProfitGapFieldPermissionLevel);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getCo2Ice,
				aTargetFinancialApprovalEO::setCo2Ice,
				BCnPermissionLevel.ENABLED);
		// exchangeRate
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getExchangeRate,
				aTargetFinancialApprovalEO::setExchangeRate,
				aExchangeRateFieldPermissionLevel);
		// financialApprovalCustomerCategory
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getFinancialApprovalCustomerCategory,
				aTargetFinancialApprovalEO::setFinancialApprovalCustomerCategory,
				aCustomerCategoryFieldPermissionLevel);
		// salesType
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getSalesType,
				aTargetFinancialApprovalEO::setSalesType,
				aSalesTypeFieldPermissionLevel);

		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getFinancingType,
				aTargetFinancialApprovalEO::setFinancingType,
				aFinancingTypeFieldPermissionLevel);

		boolean areF2mValuesSupported = resolveAreF2mValuesSupported(aTargetFinancialApprovalEO.getFinancingType());
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getAdditionalF2mMargin,
				aTargetFinancialApprovalEO::setAdditionalF2mMargin,
				resolveEffectiveFieldPermissionLevel(aF2mMarginFieldPermissionLevel, areF2mValuesSupported));

		// paymentTermLeadTimeType
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPaymentTermLeadTimeType,
				aTargetFinancialApprovalEO::setPaymentTermLeadTimeType,
				aPaymentTermLeadTimeTypeFieldPermissionLevel);
		// paymentTermLeadTime
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPaymentTermLeadTime,
				aTargetFinancialApprovalEO::setPaymentTermLeadTime,
				aPaymentTermLeadTimeFieldPermissionLevel);
		// paymentTermLeadTimeTypeName
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPaymentTermLeadTimeTypeName,
				aTargetFinancialApprovalEO::setPaymentTermLeadTimeTypeName,
				aPaymentTermLeadTimeTypeNameFieldPermissionLevel);
		// paymentTermLeadTimeInDays
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPaymentTermLeadTimeInDays,
				aTargetFinancialApprovalEO::setPaymentTermLeadTimeInDays,
				aPaymentTermLeadTimeInDaysFieldPermissionLevel);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getPriceGuaranteeInMonths,
				aTargetFinancialApprovalEO::setPriceGuaranteeInMonths,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getDiscountGuaranteeInMonths,
				aTargetFinancialApprovalEO::setDiscountGuaranteeInMonths,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getScheduledDeliverySince,
				aTargetFinancialApprovalEO::setScheduledDeliverySince,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getScheduledDeliveryUntil,
				aTargetFinancialApprovalEO::setScheduledDeliveryUntil,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isInternationalCorporateCustomer,
				aTargetFinancialApprovalEO::setInternationalCorporateCustomer,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isInternationalLongTermLeaser,
				aTargetFinancialApprovalEO::setInternationalLongTermLeaser,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getMarketType,
				aTargetFinancialApprovalEO::setMarketType,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isDeliveredFromInventory,
				aTargetFinancialApprovalEO::setDeliveredFromInventory,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isDecreaseOfCars,
				aTargetFinancialApprovalEO::setDecreaseOfCars,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getTotalCustomerInventory,
				aTargetFinancialApprovalEO::setTotalCustomerInventory,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getSharePerBrandInPercentage,
				aTargetFinancialApprovalEO::setSharePerBrandInPercentage,
				BCnPermissionLevel.ENABLED);
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getComment,
				aTargetFinancialApprovalEO::setComment,
				BCnPermissionLevel.ENABLED);

		/* Buyback fields */
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getBuybackType,
				aTargetFinancialApprovalEO::setBuybackType,
				aBuybackTypeFieldPermissionLevel);
		boolean areBuybackValuesSupported = resolveAreBuybackValuesSupported(aTargetFinancialApprovalEO.getBuybackType());
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getAverageMonthlyHoldingCost,
				aTargetFinancialApprovalEO::setAverageMonthlyHoldingCost,
				resolveEffectiveFieldPermissionLevel(aAverageMonthlyHoldingCostFieldPermissionLevel, areBuybackValuesSupported));
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getEnvisagedReturnSince,
				aTargetFinancialApprovalEO::setEnvisagedReturnSince,
				resolveEffectiveFieldPermissionLevel(aEnvisagedReturnFieldPermissionLevel, areBuybackValuesSupported));
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getEnvisagedReturnUntil,
				aTargetFinancialApprovalEO::setEnvisagedReturnUntil,
				resolveEffectiveFieldPermissionLevel(aEnvisagedReturnFieldPermissionLevel, areBuybackValuesSupported));
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getMaximalMileage,
				aTargetFinancialApprovalEO::setMaximalMileage,
				resolveEffectiveFieldPermissionLevel(aMaximalMileageFieldPermissionLevel, areBuybackValuesSupported));
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::getMinimalRetentionInMonths,
				aTargetFinancialApprovalEO::setMinimalRetentionInMonths,
				resolveEffectiveFieldPermissionLevel(aMinimalRetentionInMonthsFieldPermissionLevel, areBuybackValuesSupported));

		// isPaymentTerms
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isLatePaymentPenalty,
				aTargetFinancialApprovalEO::setLatePaymentPenalty,
				BCnPermissionLevel.ENABLED);
		// isPaymentTerms
		copyFinancialApprovalValueForNewFinancialApproval(
				aSourceFinancialApprovalEO::isPaymentTerms,
				aTargetFinancialApprovalEO::setPaymentTerms,
				aIsPaymentTermsFieldPermissionLevel);

		// financialApprovalDocumentCollection
		if (aCopySourceFinancialApprovalDocuments) {

			//remove unwanted documents
			Collection<BCcFinancialApprovalDocumentEO> documentsToRemove = aTargetFinancialApprovalEO.getFinancialApprovalDocumentCollection().stream()
					.filter(
							(aElem) -> {
								BCnPermissionLevel currentDocumentPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentModificationPermissionLevel(
										aSessionUser,
										aCustomerId,
										aProtocolId,
										aProtocolRequestId,
										aProfitabilityStudyId,
										aTargetFinancialApprovalEO.getFinancialApprovalId(),
										aElem.getFinancialApprovalDocumentId(),
										aElem.getDocument().getDocumentId());

								return (BCnPermissionLevel.ENABLED.equals(currentDocumentPermissionLevel));
							}).collect(Collectors.toList());
			aTargetFinancialApprovalEO.getFinancialApprovalDocumentCollection().removeAll(documentsToRemove);

			//copy documents from source
			aSourceFinancialApprovalEO.getFinancialApprovalDocumentCollection().forEach((aElem) -> {

				BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = new BCcFinancialApprovalDocumentEO();
				financialApprovalDocumentEO.setFinancialApproval(aTargetFinancialApprovalEO);
				financialApprovalDocumentEO.setFinancialApprovalDocumentType(aElem.getFinancialApprovalDocumentType());
				financialApprovalDocumentEO.setDocument(aElem.getDocument());
				financialApprovalDocumentEO.setOriginType(BCnFinancialApprovalDocumentOriginType.USER);
				financialApprovalDocumentEO.setCreatedBy(aElem.getCreatedBy());
				financialApprovalDocumentEO.setCreatedAt(aElem.getCreatedAt());
				aTargetFinancialApprovalEO.getFinancialApprovalDocumentCollection().add(financialApprovalDocumentEO);
			});
		}
	}

	private <T> void copyFinancialApprovalValueForNewFinancialApproval(
			Supplier<T> aFieldSupplier,
			Consumer<T> aFieldSetter,
			BCnPermissionLevel aFieldPermissionLevel
	) {
		if (BCnPermissionLevel.ENABLED.equals(aFieldPermissionLevel)) {
			aFieldSetter.accept(aFieldSupplier.get());
		}
	}

	private Map<String, String> resolveTooltipMap() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalTooltipEO> financialApprovalTooltipList = financeDAO.getFinancialApprovalTooltipList(null);
		Map<String, String> tooltipMap = financialApprovalTooltipList.stream().collect(Collectors.toMap(
				aFinancialApprovalTooltipEO -> resolveFinancialApprovalFieldMetadataName(
						aFinancialApprovalTooltipEO.getFinancialApprovalFieldType(),
						true),
				BCcFinancialApprovalTooltipEO::getTooltip));

		return tooltipMap;
	}

	private String resolveFinancialApprovalProperties(BCcFinancialApprovalEO aFinancialApprovalEO) {

		Map<BCnFinancialApprovalPropertyType, BCcFinancialApprovalPropertyEO> propertyMap = aFinancialApprovalEO.getFinancialApprovalPropertyCollection().stream()
				.collect(Collectors.toMap(BCcFinancialApprovalPropertyEO::getPropertyCode, financialApprovalProperty -> financialApprovalProperty));

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(BCsLocaleContextHolder.getFormattingLocale());
		decimalFormatSymbols.setDecimalSeparator('.');
		NumberFormat decimalFormat = new DecimalFormat("##0.###", decimalFormatSymbols);
		String financialApprovalProperties = Arrays.stream(BCnFinancialApprovalPropertyType.values())
				.map(aFinancialApprovalPropertyType -> {
					String result = aFinancialApprovalPropertyType.getPropertyName() + ": ";
					BCcFinancialApprovalPropertyEO financialApprovalPropertyEO = propertyMap.get(aFinancialApprovalPropertyType);
					if (financialApprovalPropertyEO == null) {
						return result + "null";
					}

					String effectiveValue;
					if (financialApprovalPropertyEO.getIntegerValue() != null) {
						effectiveValue = financialApprovalPropertyEO.getIntegerValue().toString();
					}
					else if (financialApprovalPropertyEO.getDecimalValue() != null) {
						effectiveValue = decimalFormat.format(financialApprovalPropertyEO.getDecimalValue());
					}
					else if (financialApprovalPropertyEO.getStringValue() != null) {
						effectiveValue = financialApprovalPropertyEO.getStringValue();
					}
					else if (financialApprovalPropertyEO.getLogicalValue() != null) {
						effectiveValue = financialApprovalPropertyEO.getLogicalValue() ? "1" : "0";
					}
					else {
						throw new IllegalArgumentException("All values are null!");
					}
					return result + effectiveValue;
				}).collect(Collectors.joining(StringUtils.LF));
		return financialApprovalProperties;
	}

	private List<BCiFieldDescriptorOTO> resolveFinancialApprovalBaseDataFieldDescriptionList(
			BCiFinancialApprovalFieldSecurityCondition aFinancialApprovalFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveFinancialApprovalDataFieldNameList(
				aFinancialApprovalFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveFinancialApprovalDataFieldNameList(
				aFinancialApprovalFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveFinancialApprovalDataFieldNameList(
				aFinancialApprovalFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = financialApprovalTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	private List<String> resolveFinancialApprovalDataFieldNameList(
			List<BCnFinancialApprovalFieldType> aFinancialApprovalFieldTypeList,
			boolean aOutputFields) {

		List<String> fieldNameList = new ArrayList<>();
		for (BCnFinancialApprovalFieldType financialApprovalFieldType : aFinancialApprovalFieldTypeList) {
			String fieldMetadataName = resolveFinancialApprovalFieldMetadataName(financialApprovalFieldType, aOutputFields);
			if (fieldMetadataName != null) {
				fieldNameList.add(fieldMetadataName);
			}
		}
		return fieldNameList;
	}

	private String resolveFinancialApprovalFieldMetadataName(
			BCnFinancialApprovalFieldType aFinancialApprovalFieldType,
			boolean aOutputFields) {
		if (aOutputFields) {
			if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_STATE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCIAL_APPROVAL_STATE;
			}
			else if (BCnFinancialApprovalFieldType.RESPONSIBLE_USER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.RESPONSIBLE_USER;
			}
			else if (BCnFinancialApprovalFieldType.PROFITABILITY_STUDY_CODE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PROFITABILITY_STUDY_CODE;
			}
			else if (BCnFinancialApprovalFieldType.IS_CONFIDENTIAL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.CONFIDENTIAL;
			}
			else if (BCnFinancialApprovalFieldType.TOTAL_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.TOTAL_CAR_COUNT;
			}
			else if (BCnFinancialApprovalFieldType.REQUESTED_TOTAL_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.REQUESTED_TOTAL_CAR_COUNT;
			}
			else if (BCnFinancialApprovalFieldType.ICE_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ICE_CAR_COUNT;
			}
			else if (BCnFinancialApprovalFieldType.BEV_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.BEV_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.PHEV_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PHEV_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_PER_CAR.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_PER_CAR;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_RATIO.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_RATIO;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_GAP.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_GAP;
			}
			else if (BCnFinancialApprovalFieldType.CO2_ICE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.CO2_ICE;
			}
			else if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY;
			}
			else if (BCnFinancialApprovalFieldType.SALES_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.SALES_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.FINANCING_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCING_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.ADDITIONAL_F2M_MARGIN.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ADDITIONAL_F2M_MARGIN;
			}
			else if (BCnFinancialApprovalFieldType.IS_FORCED_INTERNATIONAL_VALIDATION.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_FORCED_INTERNATIONAL_VALIDATION;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE_NAME.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERMS_IN_DAYS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS;
			}
			else if (BCnFinancialApprovalFieldType.PRICE_GUARANTEE_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PRICE_GUARANTEE_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.DISCOUNT_GUARANTEE_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.DISCOUNT_GUARANTEE_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_SINCE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.SCHEDULED_DELIVERY_SINCE;
			}
			else if (BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_UNTIL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.SCHEDULED_DELIVERY_UNTIL;
			}
			else if (BCnFinancialApprovalFieldType.IS_INTERNATIONAL_CORPORATE_CUSTOMER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_INTERNATIONAL_CORPORATE_CUSTOMER;
			}
			else if (BCnFinancialApprovalFieldType.IS_INTERNATIONAL_LONG_TERM_LEASER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_INTERNATIONAL_LONG_TERM_LEASER;
			}
			else if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CAR_SEGMENT_LIST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCIAL_APPROVAL_CAR_SEGMENT_LIST;
			}
			else if (BCnFinancialApprovalFieldType.EXCHANGE_RATE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.EXCHANGE_RATE;
			}
			else if (BCnFinancialApprovalFieldType.BUYBACK_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.BUYBACK_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.AVERAGE_MONTHLY_HOLDING_COST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.AVERAGE_MONTHLY_HOLDING_COST;
			}
			else if (BCnFinancialApprovalFieldType.ENVISAGED_RETURN_SINCE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ENVISAGED_RETURN_SINCE;
			}
			else if (BCnFinancialApprovalFieldType.ENVISAGED_RETURN_UNTIL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ENVISAGED_RETURN_UNTIL;
			}
			else if (BCnFinancialApprovalFieldType.MAXIMAL_MILEAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MAXIMAL_MILEAGE;
			}
			else if (BCnFinancialApprovalFieldType.MINIMAL_RETENTION_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MINIMAL_RETENTION_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.IS_LATE_PAYMENT_PENALTY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_LATE_PAYMENT_PENALTY;
			}
			else if (BCnFinancialApprovalFieldType.IS_PAYMENT_TERMS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_PAYMENT_TERMS;
			}
			else if (BCnFinancialApprovalFieldType.MARKET_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MARKET_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.IS_DELIVERED_FROM_INVENTORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_DELIVERED_FROM_INVENTORY;
			}
			else if (BCnFinancialApprovalFieldType.IS_DECREASE_OF_CARS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.IS_DECREASE_OF_CARS;
			}
			else if (BCnFinancialApprovalFieldType.TOTAL_CUSTOMER_INVENTORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.TOTAL_CUSTOMER_INVENTORY;
			}
			else if (BCnFinancialApprovalFieldType.SHARE_PER_BRAND_IN_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.SHARE_PER_BRAND_IN_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.COMMENT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.COMMENT;
			}
			else if (BCnFinancialApprovalFieldType.DOCUMENT_LIST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.DOCUMENT_LIST;
			}
		}
		else {
			if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_STATE.equals(aFinancialApprovalFieldType)) {
				/* read only field */
				return null;
			}
			else if (BCnFinancialApprovalFieldType.RESPONSIBLE_USER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.RESPONSIBLE_USER_ID;
			}
			else if (BCnFinancialApprovalFieldType.PROFITABILITY_STUDY_CODE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.PROFITABILITY_STUDY_CODE;
			}
			else if (BCnFinancialApprovalFieldType.IS_CONFIDENTIAL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.CONFIDENTIAL;
			}
			else if (BCnFinancialApprovalFieldType.TOTAL_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.TOTAL_CAR_COUNT;
			}
			else if (BCnFinancialApprovalFieldType.REQUESTED_TOTAL_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.REQUESTED_TOTAL_CAR_COUNT;
			}
			else if (BCnFinancialApprovalFieldType.ICE_CAR_COUNT.equals(aFinancialApprovalFieldType)) {
				/* read only field */
				return null;
			}
			else if (BCnFinancialApprovalFieldType.BEV_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.BEV_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.PHEV_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.PHEV_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_PER_CAR.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.GROSS_PROFIT_PER_CAR;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_RATIO.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.GROSS_PROFIT_RATIO;
			}
			else if (BCnFinancialApprovalFieldType.GROSS_PROFIT_GAP.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.GROSS_PROFIT_GAP;
			}
			else if (BCnFinancialApprovalFieldType.CO2_ICE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.CO2_ICE;
			}
			else if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID;
			}
			else if (BCnFinancialApprovalFieldType.SALES_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.SALES_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.FINANCING_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.FINANCING_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.ADDITIONAL_F2M_MARGIN.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.ADDITIONAL_F2M_MARGIN;
			}
			else if (BCnFinancialApprovalFieldType.IS_FORCED_INTERNATIONAL_VALIDATION.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_FORCED_INTERNATIONAL_VALIDATION;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE.equals(aFinancialApprovalFieldType)) {
				/* read only field */
				return null;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME.equals(aFinancialApprovalFieldType)) {
				/* read only field */
				return null;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERM_LEAD_TIME_TYPE_NAME.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME;
			}
			else if (BCnFinancialApprovalFieldType.PAYMENT_TERMS_IN_DAYS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.PAYMENT_TERM_LEAD_TIME_IN_DAYS;
			}
			else if (BCnFinancialApprovalFieldType.PRICE_GUARANTEE_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.PRICE_GUARANTEE_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.DISCOUNT_GUARANTEE_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.DISCOUNT_GUARANTEE_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_SINCE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.SCHEDULED_DELIVERY_SINCE;
			}
			else if (BCnFinancialApprovalFieldType.SCHEDULED_DELIVERY_UNTIL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.SCHEDULED_DELIVERY_UNTIL;
			}
			else if (BCnFinancialApprovalFieldType.IS_INTERNATIONAL_CORPORATE_CUSTOMER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_INTERNATIONAL_CORPORATE_CUSTOMER;
			}
			else if (BCnFinancialApprovalFieldType.IS_INTERNATIONAL_LONG_TERM_LEASER.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_INTERNATIONAL_LONG_TERM_LEASER;
			}
			else if (BCnFinancialApprovalFieldType.FINANCIAL_APPROVAL_CAR_SEGMENT_LIST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_LIST;
			}
			else if (BCnFinancialApprovalFieldType.EXCHANGE_RATE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.EXCHANGE_RATE;
			}
			else if (BCnFinancialApprovalFieldType.BUYBACK_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.BUYBACK_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.AVERAGE_MONTHLY_HOLDING_COST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.AVERAGE_MONTHLY_HOLDING_COST;
			}
			else if (BCnFinancialApprovalFieldType.ENVISAGED_RETURN_SINCE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.ENVISAGED_RETURN_SINCE;
			}
			else if (BCnFinancialApprovalFieldType.ENVISAGED_RETURN_UNTIL.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.ENVISAGED_RETURN_UNTIL;
			}
			else if (BCnFinancialApprovalFieldType.MAXIMAL_MILEAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.MAXIMAL_MILEAGE;
			}
			else if (BCnFinancialApprovalFieldType.MINIMAL_RETENTION_IN_MONTHS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.MINIMAL_RETENTION_IN_MONTHS;
			}
			else if (BCnFinancialApprovalFieldType.IS_LATE_PAYMENT_PENALTY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_LATE_PAYMENT_PENALTY;
			}
			else if (BCnFinancialApprovalFieldType.IS_PAYMENT_TERMS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_PAYMENT_TERMS;
			}
			else if (BCnFinancialApprovalFieldType.MARKET_TYPE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.MARKET_TYPE;
			}
			else if (BCnFinancialApprovalFieldType.IS_DELIVERED_FROM_INVENTORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_DELIVERED_FROM_INVENTORY;
			}
			else if (BCnFinancialApprovalFieldType.IS_DECREASE_OF_CARS.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.IS_DECREASE_OF_CARS;
			}
			else if (BCnFinancialApprovalFieldType.TOTAL_CUSTOMER_INVENTORY.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.TOTAL_CUSTOMER_INVENTORY;
			}
			else if (BCnFinancialApprovalFieldType.SHARE_PER_BRAND_IN_PERCENTAGE.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.SHARE_PER_BRAND_IN_PERCENTAGE;
			}
			else if (BCnFinancialApprovalFieldType.COMMENT.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.COMMENT;
			}
			else if (BCnFinancialApprovalFieldType.DOCUMENT_LIST.equals(aFinancialApprovalFieldType)) {
				return BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_ITO.DOCUMENT_LIST;
			}
		}
		throw new IllegalArgumentException("Unsupported financial approval field type [" + aFinancialApprovalFieldType + ")");
	}

	private BCcFinancialApprovalEO createDefaultFinancialApproval(BCiFinancialApprovalData aFinancialApprovalData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO =
				aFinancialApprovalData.getCustomerCategoryId() != null ? financeDAO.getFinancialApprovalCustomerCategory(
						aFinancialApprovalData.getCustomerCategoryId(),
						LockMode.NONE) : null;

		final BCcCustomerEO customerEO;
		final BCcMarketMandantEO marketMandantEO;
		final BCcProtocolEO protocolEO;
		final BCcProtocolRequestEO protocolRequestEO;
		final BCcProfitabilityStudyEO profitabilityStudyEO;
		final String profitabilityStudyCode;
		final Boolean isConfidential;

		if (aFinancialApprovalData.getProfitabilityStudyId() != null) {
			customerEO = null;
			marketMandantEO = null;
			protocolEO = null;
			protocolRequestEO = null;
			profitabilityStudyCode = null;
			profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aFinancialApprovalData.getProfitabilityStudyId(), LockMode.NONE);
			isConfidential = null;
		}
		else if (aFinancialApprovalData.getProtocolRequestId() != null) {
			customerEO = null;
			marketMandantEO = null;
			protocolEO = null;
			protocolRequestEO = protocolDAO.getProtocolRequest(aFinancialApprovalData.getProtocolRequestId(), LockMode.NONE);
			profitabilityStudyEO = null;
			profitabilityStudyCode = aFinancialApprovalData.getProfitabilityStudyCode();
			isConfidential = null;
		}
		else if (aFinancialApprovalData.getProtocolId() != null) {
			customerEO = null;
			marketMandantEO = null;
			protocolEO = protocolDAO.getProtocol(aFinancialApprovalData.getProtocolId(), LockMode.NONE);
			protocolRequestEO = null;
			profitabilityStudyEO = null;
			profitabilityStudyCode = aFinancialApprovalData.getProfitabilityStudyCode();
			isConfidential = null;
		}
		else if (aFinancialApprovalData.getCustomerId() != null) {
			customerEO = customerDAO.getCustomer(aFinancialApprovalData.getCustomerId(), LockMode.NONE);
			marketMandantEO = aFinancialApprovalData.getMarketMandantId() != null
					? systemDAO.getMarketMandant(aFinancialApprovalData.getMarketMandantId())
					: null;
			protocolEO = null;
			protocolRequestEO = null;
			profitabilityStudyEO = null;
			profitabilityStudyCode = aFinancialApprovalData.getProfitabilityStudyCode();
			isConfidential = aFinancialApprovalData.isConfidential();
		}
		else {
			throw new IllegalArgumentException("Invalid default context!");
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = null;
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = null;
		if (aFinancialApprovalData.getPaymentTermLeadTimeTypeId() != null) {
			paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
					aFinancialApprovalData.getPaymentTermLeadTimeTypeId(),
					LockMode.NONE);
		}
		if (aFinancialApprovalData.getPaymentTermLeadTimeId() != null) {
			paymentTermLeadTimeEO = systemDAO.getPaymentTermLeadTime(aFinancialApprovalData.getPaymentTermLeadTimeId(), LockMode.NONE);
		}

		BCcCurrencyEO currencyEO = systemDAO.getCurrency(aFinancialApprovalData.getCurrencyId());

		BCcFinancialApprovalEO defaultFinancialApprovalEO = new BCcFinancialApprovalEO();
		defaultFinancialApprovalEO.setCustomer(customerEO);
		defaultFinancialApprovalEO.setMarketMandant(marketMandantEO);
		defaultFinancialApprovalEO.setExternalMarketMandantCode(null);
		defaultFinancialApprovalEO.setProtocol(protocolEO);
		defaultFinancialApprovalEO.setProtocolRequest(protocolRequestEO);
		defaultFinancialApprovalEO.setProfitabilityStudy(profitabilityStudyEO);
		defaultFinancialApprovalEO.setProfitabilityStudyCode(profitabilityStudyCode);
		defaultFinancialApprovalEO.setOriginType(BCnDataOriginType.APPLICATION);
		defaultFinancialApprovalEO.setConfidential(isConfidential);

		defaultFinancialApprovalEO.setCurrency(currencyEO);
		defaultFinancialApprovalEO.setTotalCarCount(aFinancialApprovalData.getTotalCarCount());
		defaultFinancialApprovalEO.setRequestedTotalCarCount(aFinancialApprovalData.getTotalCarCount());
		defaultFinancialApprovalEO.setIceCarCount(aFinancialApprovalData.getIceCarCount());
		defaultFinancialApprovalEO.setBevCarCount(aFinancialApprovalData.getBevCarCount());
		defaultFinancialApprovalEO.setBevPercentage(aFinancialApprovalData.getBevPercentage());
		defaultFinancialApprovalEO.setPhevPercentage(aFinancialApprovalData.getPhevPercentage());
		defaultFinancialApprovalEO.setPhevCarCount(aFinancialApprovalData.getPhevCarCount());
		defaultFinancialApprovalEO.setGrossProfitPerCar(aFinancialApprovalData.getGrossProfitPerCar());
		defaultFinancialApprovalEO.setGrossProfitRatio(aFinancialApprovalData.getGrossProfitRatio());
		defaultFinancialApprovalEO.setGrossProfitGap(aFinancialApprovalData.getGrossProfitGap());
		defaultFinancialApprovalEO.setExchangeRate(aFinancialApprovalData.getExchangeRate());
		defaultFinancialApprovalEO.setSalesType(aFinancialApprovalData.getSalesType());
		defaultFinancialApprovalEO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryEO);
		defaultFinancialApprovalEO.setFinancingType(aFinancialApprovalData.getFinancingType());
		defaultFinancialApprovalEO.setBuybackType(aFinancialApprovalData.getBuybackType());
		defaultFinancialApprovalEO.setCarUtilizationType(aFinancialApprovalData.getCarUtilizationType());
		defaultFinancialApprovalEO.setPaymentTermLeadTimeType(paymentTermLeadTimeTypeEO);
		defaultFinancialApprovalEO.setPaymentTermLeadTime(paymentTermLeadTimeEO);
		defaultFinancialApprovalEO.setPaymentTermLeadTimeInDays(aFinancialApprovalData.getPaymentTermsInDays());

		defaultFinancialApprovalEO.setInternationalValidation(false);

		if (aFinancialApprovalData.getDealSheetDocumentId() != null) {
			BCcDocumentEO dealSheetDocumentEO = resourceDAO.getDocument(aFinancialApprovalData.getDealSheetDocumentId());

			BCcFinancialApprovalDocumentTypeEO dealSheetFinancialApprovalDocumentTypeEO = financeDAO.getDealSheetFinancialApprovalDocumentType();
			BCcUserEO userEO = systemDAO.getUser(dealSheetDocumentEO.getCreateUserId(), LockMode.NONE);

			BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = new BCcFinancialApprovalDocumentEO();
			financialApprovalDocumentEO.setFinancialApproval(defaultFinancialApprovalEO);
			financialApprovalDocumentEO.setFinancialApprovalDocumentType(dealSheetFinancialApprovalDocumentTypeEO);
			financialApprovalDocumentEO.setDocument(dealSheetDocumentEO);
			financialApprovalDocumentEO.setOriginType(BCnFinancialApprovalDocumentOriginType.PROFITABILITY_STUDY);
			financialApprovalDocumentEO.setCreatedBy(userEO);
			financialApprovalDocumentEO.setCreatedAt(dealSheetDocumentEO.getCreateDate());

			defaultFinancialApprovalEO.getFinancialApprovalDocumentCollection().add(financialApprovalDocumentEO);
		}

		return defaultFinancialApprovalEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_BASE_DATA, paramName = "aChangedFinancialApprovalBaseDataITO.financialApprovalId")
	@EntityLock(entityClass = BCcFinancialApprovalEO.class, idParamName = "aChangedFinancialApprovalBaseDataITO.financialApprovalId")
	public void modifyFinancialApprovalBaseData(
			BCiChangedFinancialApprovalBaseDataITO aChangedFinancialApprovalBaseDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(
				aChangedFinancialApprovalBaseDataITO.getFinancialApprovalId(),
				LockMode.PESSIMISTIC_WRITE);
		financialApprovalEO.setChangeTimestamp(aChangedFinancialApprovalBaseDataITO.getChangeTimestamp());

		updateFinancialApprovalData(sessionUser, financialApprovalEO, aChangedFinancialApprovalBaseDataITO);

	}

	private void updateFinancialApprovalData(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCiFinancialApprovalITO aFinancialApprovalITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataId responsibleUserId = aFinancialApprovalITO.getResponsibleUserId();
		BCcUserEO responsibleUserEO = responsibleUserId != null ? systemDAO.getUser(responsibleUserId, LockMode.NONE) : null;

		BCcDataId financialApprovalCustomerCategoryId = aFinancialApprovalITO.getFinancialApprovalCustomerCategoryId();
		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO =
				financialApprovalCustomerCategoryId != null ? financeDAO.getFinancialApprovalCustomerCategory(
						financialApprovalCustomerCategoryId,
						LockMode.NONE) : null;

		BCcDataId customerId = aFinancialApprovalEO.getCustomer().getCustomerId();
		BCcDataId protocolId = aFinancialApprovalEO.getProtocol() != null ? aFinancialApprovalEO.getProtocol().getProtocolId() : null;
		BCcDataId protocolRequestId =
				aFinancialApprovalEO.getProtocolRequest() != null ? aFinancialApprovalEO.getProtocolRequest().getProtocolRequestId() : null;
		BCcDataId profitabilityStudyId = aFinancialApprovalEO.getProfitabilityStudy() != null
				? aFinancialApprovalEO.getProfitabilityStudy().getProfitabilityStudyId()
				: null;
		BCcDataId financialApprovalId = aFinancialApprovalEO.getFinancialApprovalId();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(
				aFinancialApprovalEO.getMarketId(),
				aFinancialApprovalITO.getMandantId());

		Pair<BigDecimal, Integer> bev = calculateCarCountPercentage(
				aFinancialApprovalITO.getTotalCarCount(),
				aFinancialApprovalEO.getTotalCarCount(),
				aFinancialApprovalITO.getBevPercentage(),
				aFinancialApprovalEO.getBevPercentage(),
				aFinancialApprovalEO.getBevCarCount());
		Pair<BigDecimal, Integer> phev = calculateCarCountPercentage(
				aFinancialApprovalITO.getTotalCarCount(),
				aFinancialApprovalEO.getTotalCarCount(),
				aFinancialApprovalITO.getPhevPercentage(),
				aFinancialApprovalEO.getPhevPercentage(),
				aFinancialApprovalEO.getPhevCarCount());
		Integer iceCarCount = resolveIceCarCount(aFinancialApprovalITO.getTotalCarCount(), bev, phev);

		Set<BCnCarUtilizationType> carUtilizationTypeSet = resolveAvailableCarUtilizationTypeSet(
				protocolId,
				protocolRequestId,
				profitabilityStudyId);

		BCnFinancialApprovalTypeCarUtilizationType financialCarUtilizationType = null;
		List<BCcFinancialApprovalCarSegmentEO> carSegmentList = new ArrayList<>();
		for (BCcDataId carSegmentId : aFinancialApprovalITO.getFinancialApprovalCarSegmentIdList()) {
			BCcFinancialApprovalCarSegmentEO financialApprovalCarSegmentEO = financeDAO.getFinancialApprovalCarSegment(
					carSegmentId,
					LockMode.NONE);
			carSegmentList.add(financialApprovalCarSegmentEO);

			if (!carUtilizationTypeSet.contains(financialApprovalCarSegmentEO.getCarUtilizationType())) {
				throw new IllegalArgumentException("Invalid segment [" + financialApprovalCarSegmentEO.getCarUtilizationType() + "]!");
			}

			BCnFinancialApprovalTypeCarUtilizationType carUtilizationType = BCnFinancialApprovalTypeCarUtilizationType.resolveFinancialApprovalTypeCarUtilizationType(
					financialApprovalCarSegmentEO.getCarUtilizationType());
			if (financialCarUtilizationType == null) {
				financialCarUtilizationType = carUtilizationType;
			}
			if (!BCsObjectUtils.objectsEqual(financialCarUtilizationType, carUtilizationType)) {
				financialCarUtilizationType = BCnFinancialApprovalTypeCarUtilizationType.ALL;
			}
		}

		boolean isProtocolContextEnabled = resolveIsProtocolContextEnabled(protocolId, protocolRequestId, profitabilityStudyId);

		/* Validations */
		BCiFinancialApprovalFieldSecurityCondition financialApprovalFieldSecurityCondition = financeSecurityResolver.resolveFinancialApprovalFieldSecurityCondition(
				aSessionUser,
				customerId,
				protocolId,
				protocolRequestId,
				profitabilityStudyId,
				financialApprovalId);
		validateFinancialApprovalMandatoryFields(aFinancialApprovalITO, financialApprovalFieldSecurityCondition);

		BCiGeneralMarketMandantSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				aSessionUser,
				isProtocolContextEnabled,
				true);
		validateMarketMandant(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				marketMandantEO);
		validateCarCountValues(
				aFinancialApprovalITO.getTotalCarCount(),
				iceCarCount,
				bev.getRight(),
				phev.getRight());
		validateResponsibleUser(aFinancialApprovalEO.getMarket(), responsibleUserEO, aFinancialApprovalITO.isConfidential());
		validateF2mValues(aFinancialApprovalITO.getFinancingType(), aFinancialApprovalITO.getAdditionalF2mMargin());
		validateBuyBackValues(
				aFinancialApprovalEO,
				aFinancialApprovalITO.getBuybackType(),
				aFinancialApprovalITO.getAverageMonthlyHoldingCost(),
				aFinancialApprovalITO.getEnvisagedReturnSince(),
				aFinancialApprovalITO.getEnvisagedReturnUntil(),
				aFinancialApprovalITO.getMaximalMileage(),
				aFinancialApprovalITO.getMinimalRetentionInMonths());
		validateSalesTypeValues(aFinancialApprovalEO.getProtocol(), aFinancialApprovalITO.getSalesType());
		validateFinancialApprovalCustomerCategoryValues(
				customerId,
				protocolId,
				protocolRequestId,
				profitabilityStudyId,
				financialApprovalId,
				financialApprovalCustomerCategoryId,
				financialApprovalCustomerCategoryEO);

		boolean isChanged = validateAndUpdateValue(
				marketMandantEO,
				aFinancialApprovalEO.getMarketMandant(),
				true,
				() -> financeSecurityResolver.resolveFinancialApprovalMandantFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MANDANT,
				aFinancialApprovalEO::setMarketMandant,
				false);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getProfitabilityStudyCode(),
				aFinancialApprovalEO.getProfitabilityStudyCode(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PROFITABILITY_STUDY_CODE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalProfitabilityStudyCodeFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PROFITABILITY_STUDY_CODE,
				aFinancialApprovalEO::setProfitabilityStudyCode,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.isConfidential(),
				aFinancialApprovalEO.isConfidential(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.IS_CONFIDENTIAL_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalIsConfidentialFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.CONFIDENTIAL,
				aFinancialApprovalEO::setConfidential,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getTotalCarCount(),
				aFinancialApprovalEO.getTotalCarCount(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.TOTAL_CAR_COUNT_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalTotalCarCountFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.TOTAL_CAR_COUNT,
				aFinancialApprovalEO::setTotalCarCount,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getRequestedTotalCarCount(),
				aFinancialApprovalEO.getRequestedTotalCarCount(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.REQUESTED_TOTAL_CAR_COUNT_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalRequestedTotalCarCountFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.REQUESTED_TOTAL_CAR_COUNT,
				aFinancialApprovalEO::setRequestedTotalCarCount,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getGrossProfitPerCar(),
				aFinancialApprovalEO.getGrossProfitPerCar(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_PER_CAR_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalGrossProfitPerCarFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_PER_CAR,
				aFinancialApprovalEO::setGrossProfitPerCar,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getGrossProfitRatio(),
				aFinancialApprovalEO.getGrossProfitRatio(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_RATIO_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalGrossProfitRatioFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_RATIO,
				aFinancialApprovalEO::setGrossProfitRatio,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getGrossProfitGap(),
				aFinancialApprovalEO.getGrossProfitGap(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.GROSS_PROFIT_GAP_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalGrossProfitGapFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.GROSS_PROFIT_GAP,
				aFinancialApprovalEO::setGrossProfitGap,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getExchangeRate(),
				aFinancialApprovalEO.getExchangeRate(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.EXCHANGE_RATE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalExchangeRateFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.EXCHANGE_RATE,
				aFinancialApprovalEO::setExchangeRate,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getFinancingType(),
				aFinancialApprovalEO.getFinancingType(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCING_TYPE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalFinancingTypeFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCING_TYPE,
				aFinancialApprovalEO::setFinancingType,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getBuybackType(),
				aFinancialApprovalEO.getBuybackType(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BUYBACK_TYPE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalBuybackTypeFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.BUYBACK_TYPE,
				aFinancialApprovalEO::setBuybackType,
				isChanged);
		isChanged = updateValue(
				responsibleUserEO,
				aFinancialApprovalEO.getResponsibleUser(),
				aFinancialApprovalEO::setResponsibleUser,
				isChanged);
		isChanged = validateAndUpdateValue(
				iceCarCount,
				aFinancialApprovalEO.getIceCarCount(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ICE_CAR_COUNT_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalIceCarCountFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ICE_CAR_COUNT,
				aFinancialApprovalEO::setIceCarCount,
				isChanged);
		isChanged = validateAndUpdateValue(
				bev.getLeft(),
				aFinancialApprovalEO.getBevPercentage(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_PERCENTAGE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalBevFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.BEV_PERCENTAGE,
				aFinancialApprovalEO::setBevPercentage,
				isChanged);
		isChanged = validateAndUpdateValue(
				bev.getRight(),
				aFinancialApprovalEO.getBevCarCount(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.BEV_CAR_COUNT_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalBevFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.BEV_CAR_COUNT,
				aFinancialApprovalEO::setBevCarCount,
				isChanged);
		isChanged = validateAndUpdateValue(
				phev.getLeft(),
				aFinancialApprovalEO.getPhevPercentage(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_PERCENTAGE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalPhevFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PHEV_PERCENTAGE,
				aFinancialApprovalEO::setPhevPercentage,
				isChanged);
		isChanged = validateAndUpdateValue(
				phev.getRight(),
				aFinancialApprovalEO.getPhevCarCount(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PHEV_CAR_COUNT_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalPhevFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PHEV_CAR_COUNT,
				aFinancialApprovalEO::setPhevCarCount,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getCo2Ice(),
				aFinancialApprovalEO.getCo2Ice(),
				aFinancialApprovalEO::setCo2Ice,
				isChanged);
		isChanged = validateAndUpdateValue(
				financialApprovalCustomerCategoryEO,
				aFinancialApprovalEO.getFinancialApprovalCustomerCategory(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalCustomerCategoryFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY,
				aFinancialApprovalEO::setFinancialApprovalCustomerCategory,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getSalesType(),
				aFinancialApprovalEO.getSalesType(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.SALES_TYPE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalSalesTypeFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.SALES_TYPE,
				aFinancialApprovalEO::setSalesType,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getAdditionalF2mMargin(),
				aFinancialApprovalEO.getAdditionalF2mMargin(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ADDITIONAL_F2M_MARGIN_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalAdditionalF2mMarginFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ADDITIONAL_F2M_MARGIN,
				aFinancialApprovalEO::setAdditionalF2mMargin,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsForcedInternationalValidation(),
				aFinancialApprovalEO.isForcedInternationalValidation(),
				aFinancialApprovalEO::setForcedInternationalValidation,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getPaymentTermLeadTimeInDays(),
				aFinancialApprovalEO.getPaymentTermLeadTimeInDays(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeInDaysFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS,
				aFinancialApprovalEO::setPaymentTermLeadTimeInDays,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getPaymentTermLeadTimeTypeName(),
				aFinancialApprovalEO.getPaymentTermLeadTimeTypeName(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalPaymentTermLeadTimeTypeNameFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
				aFinancialApprovalEO::setPaymentTermLeadTimeTypeName,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getPriceGuaranteeInMonths(),
				aFinancialApprovalEO.getPriceGuaranteeInMonths(),
				aFinancialApprovalEO::setPriceGuaranteeInMonths,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getDiscountGuaranteeInMonths(),
				aFinancialApprovalEO.getDiscountGuaranteeInMonths(),
				aFinancialApprovalEO::setDiscountGuaranteeInMonths,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getScheduledDeliverySince(),
				aFinancialApprovalEO.getScheduledDeliverySince(),
				aFinancialApprovalEO::setScheduledDeliverySince,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getScheduledDeliveryUntil(),
				aFinancialApprovalEO.getScheduledDeliveryUntil(),
				aFinancialApprovalEO::setScheduledDeliveryUntil,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsInternationalCorporateCustomer(),
				aFinancialApprovalEO.isInternationalCorporateCustomer(),
				aFinancialApprovalEO::setInternationalCorporateCustomer,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsInternationalLongTermLeaser(),
				aFinancialApprovalEO.isInternationalLongTermLeaser(),
				aFinancialApprovalEO::setInternationalLongTermLeaser,
				isChanged);
		isChanged = updateValue(
				financialCarUtilizationType,
				aFinancialApprovalEO.getCarUtilizationType(),
				aFinancialApprovalEO::setCarUtilizationType,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getAverageMonthlyHoldingCost(),
				aFinancialApprovalEO.getAverageMonthlyHoldingCost(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.AVERAGE_MONTHLY_HOLDING_COST_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalAverageMonthlyHoldingCostFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.AVERAGE_MONTHLY_HOLDING_COST,
				aFinancialApprovalEO::setAverageMonthlyHoldingCost,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getEnvisagedReturnSince(),
				aFinancialApprovalEO.getEnvisagedReturnSince(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_SINCE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ENVISAGED_RETURN_SINCE,
				aFinancialApprovalEO::setEnvisagedReturnSince,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getEnvisagedReturnUntil(),
				aFinancialApprovalEO.getEnvisagedReturnUntil(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.ENVISAGED_RETURN_UNTIL_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.ENVISAGED_RETURN_UNTIL,
				aFinancialApprovalEO::setEnvisagedReturnUntil,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getMaximalMileage(),
				aFinancialApprovalEO.getMaximalMileage(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MAXIMAL_MILEAGE_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalMaximalMileageFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MAXIMAL_MILEAGE,
				aFinancialApprovalEO::setMaximalMileage,
				isChanged);
		isChanged = validateAndUpdateValue(
				aFinancialApprovalITO.getMinimalRetentionInMonths(),
				aFinancialApprovalEO.getMinimalRetentionInMonths(),
				!BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.MINIMAL_RETENTION_IN_MONTHS_NULLABLE,
				() -> financeSecurityResolver.resolveFinancialApprovalMinimalRetentionInMonthsFieldPermissionLevel(
						aSessionUser,
						customerId,
						protocolId,
						protocolRequestId,
						profitabilityStudyId,
						financialApprovalId),
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_BASE_FINANCIAL_APPROVAL_BASE_DATA_OTO.MINIMAL_RETENTION_IN_MONTHS,
				aFinancialApprovalEO::setMinimalRetentionInMonths,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsLatePaymentPenalty(),
				aFinancialApprovalEO.isLatePaymentPenalty(),
				aFinancialApprovalEO::setLatePaymentPenalty,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsPaymentTerms(),
				aFinancialApprovalEO.isPaymentTerms(),
				aFinancialApprovalEO::setPaymentTerms,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getMarketType(),
				aFinancialApprovalEO.getMarketType(),
				aFinancialApprovalEO::setMarketType,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsDeliveredFromInventory(),
				aFinancialApprovalEO.isDeliveredFromInventory(),
				aFinancialApprovalEO::setDeliveredFromInventory,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getIsDecreaseOfCars(),
				aFinancialApprovalEO.isDecreaseOfCars(),
				aFinancialApprovalEO::setDecreaseOfCars,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getTotalCustomerInventory(),
				aFinancialApprovalEO.getTotalCustomerInventory(),
				aFinancialApprovalEO::setTotalCustomerInventory,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getSharePerBrandInPercentage(),
				aFinancialApprovalEO.getSharePerBrandInPercentage(),
				aFinancialApprovalEO::setSharePerBrandInPercentage,
				isChanged);
		isChanged = updateValue(
				aFinancialApprovalITO.getComment(),
				aFinancialApprovalEO.getComment(),
				aFinancialApprovalEO::setComment,
				isChanged);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		if (financialApprovalId == null) {
			String financialApprovalCode = getBusinessCodeGeneratorProvider().generateFinancialApprovalCode(
					aFinancialApprovalEO.getMarketMandant().getMarketMandantId(),
					BCsDateTimeUtils.createYearOfDate(
							modificationContext.getModificationDate(),
							BCsLocaleContextHolder.getTimeZone(),
							BCsLocaleContextHolder.getLocale()));

			aFinancialApprovalEO.setFinancialApprovalCode(financialApprovalCode);
			aFinancialApprovalEO.setCreatedAt(modificationContext.getModificationDate());
			aFinancialApprovalEO.setCreatedBy(modificationContext.getModificationUser());
			aFinancialApprovalEO.setChangedAt(modificationContext.getModificationDate());
			aFinancialApprovalEO.setChangedBy(modificationContext.getModificationUser());

			financeDAO.insertFinancialApproval(aFinancialApprovalEO);

			financialApprovalCoreService.generateFinancialApprovalStateHistory(
					modificationContext,
					aFinancialApprovalEO.getFinancialApprovalId());

			if (aFinancialApprovalEO.getProfitabilityStudy() == null) {
				if (aFinancialApprovalEO.getProtocolRequest() != null) {
					protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
							modificationContext,
							aFinancialApprovalEO.getProtocolRequest().getProtocolRequestId(),
							null);
					protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
							aSessionUser,
							modificationContext,
							aFinancialApprovalEO.getProtocolRequest().getProtocolRequestId());

					financeDAO.flush();

					aFinancialApprovalEO.getProtocolRequest().setCurrentFinancialApproval(aFinancialApprovalEO);
				}
				else if (aFinancialApprovalEO.getProtocol() != null) {
					protocolCoreService.invalidateCurrentProtocolFinancialApproval(
							modificationContext,
							aFinancialApprovalEO.getProtocol().getProtocolId(),
							null);
					protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(
							aSessionUser,
							modificationContext,
							aFinancialApprovalEO.getProtocol().getProtocolId());

					financeDAO.flush();

					aFinancialApprovalEO.getProtocol().setCurrentFinancialApproval(aFinancialApprovalEO);
				}
			}
		}

		isChanged = updateFinancialApprovalCarSegments(
				aFinancialApprovalEO,
				carSegmentList) || isChanged;
		isChanged = updateFinancialApprovalDocuments(
				aFinancialApprovalEO,
				modificationContext,
				aFinancialApprovalITO.getDocumentList()) || isChanged;

		if (isChanged) {
			aFinancialApprovalEO.setChangedAt(modificationContext.getModificationDate());
			aFinancialApprovalEO.setChangedBy(modificationContext.getModificationUser());

			if (aFinancialApprovalEO.getProtocolRequest() != null) {
				protocolCoreService.updateProtocolRequestState(
						modificationContext,
						aFinancialApprovalEO.getProtocolRequest().getProtocolRequestId());
			}
			else if (aFinancialApprovalEO.getProtocol() != null) {
				protocolCoreService.updateProtocolState(modificationContext, aFinancialApprovalEO.getProtocol().getProtocolId());
			}

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE,
					aFinancialApprovalEO.getFinancialApprovalId());
		}

	}

	private boolean updateFinancialApprovalAuthorizationRules(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			Collection<BCcDataId> aFinancialApprovalAuthorizationRuleVersionIdCollection) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		Map<BCcDataId, BCcFinancialApprovalAuthorizationRuleRelationEO> financialApprovalAuthorizationRuleMap = aFinancialApprovalEO.getFinancialApprovalAuthorizationRuleRelationCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleVersionId(),
						e -> e));

		boolean changed = false;
		for (BCcDataId financialApprovalAuthorizationRuleVersionId : aFinancialApprovalAuthorizationRuleVersionIdCollection) {
			BCcFinancialApprovalAuthorizationRuleRelationEO financialApprovalAuthorizationRuleRelationEO = financialApprovalAuthorizationRuleMap.remove(
					financialApprovalAuthorizationRuleVersionId);
			if (financialApprovalAuthorizationRuleRelationEO == null) {
				BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersionEO = financeDAO.getFinancialApprovalAuthorizationRuleVersion(
						financialApprovalAuthorizationRuleVersionId,
						LockMode.NONE);

				BCcFinancialApprovalAuthorizationRuleRelationEO newFinancialApprovalAuthorizationRuleRelationEO = new BCcFinancialApprovalAuthorizationRuleRelationEO();
				newFinancialApprovalAuthorizationRuleRelationEO.setFinancialApproval(aFinancialApprovalEO);
				newFinancialApprovalAuthorizationRuleRelationEO.setFinancialApprovalAuthorizationRuleVersion(
						financialApprovalAuthorizationRuleVersionEO);

				financeDAO.insertFinancialApprovalAuthorizationRuleRelation(newFinancialApprovalAuthorizationRuleRelationEO);
				changed = true;
			}
		}

		if (!financialApprovalAuthorizationRuleMap.isEmpty()) {
			for (BCcFinancialApprovalAuthorizationRuleRelationEO financialApprovalAuthorizationRuleRelationEO : financialApprovalAuthorizationRuleMap.values()) {
				financeDAO.deleteFinancialApprovalAuthorizationRuleRelation(financialApprovalAuthorizationRuleRelationEO);
			}
			changed = true;
		}

		return changed;
	}

	private boolean updateFinancialApprovalCarSegments(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			List<BCcFinancialApprovalCarSegmentEO> aFinancialApprovalCarSegmentList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		Map<BCcDataId, BCcFinancialApprovalCarSegmentRelationEO> financialApprovalCarSegmentMap = aFinancialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getFinancialApprovalCarSegment().getFinancialApprovalCarSegmentId(),
						e -> e));

		if (aFinancialApprovalCarSegmentList == null) {
			throw new IllegalArgumentException("Car segment list can not be empty!");
		}

		boolean changed = false;
		for (BCcFinancialApprovalCarSegmentEO financialApprovalCarSegmentEO : aFinancialApprovalCarSegmentList) {

			BCcDataId financialApprovalCarSegmentId = financialApprovalCarSegmentEO.getFinancialApprovalCarSegmentId();

			BCcFinancialApprovalCarSegmentRelationEO financialApprovalCarSegmentRelationEO = financialApprovalCarSegmentMap.remove(
					financialApprovalCarSegmentId);
			if (financialApprovalCarSegmentRelationEO == null) {

				BCcFinancialApprovalCarSegmentRelationEO newFinancialApprovalCarSegmentRelationEO = new BCcFinancialApprovalCarSegmentRelationEO();
				newFinancialApprovalCarSegmentRelationEO.setFinancialApproval(aFinancialApprovalEO);
				newFinancialApprovalCarSegmentRelationEO.setFinancialApprovalCarSegment(financialApprovalCarSegmentEO);

				financeDAO.insertFinancialApprovalCarSegmentRelation(newFinancialApprovalCarSegmentRelationEO);
				changed = true;
			}
		}

		if (!financialApprovalCarSegmentMap.isEmpty()) {
			for (BCcFinancialApprovalCarSegmentRelationEO financialApprovalCarSegmentRelationEO : financialApprovalCarSegmentMap.values()) {
				financeDAO.deleteFinancialApprovalCarSegmentRelation(financialApprovalCarSegmentRelationEO);
			}
			changed = true;
		}

		return changed;
	}

	private boolean updateFinancialApprovalDocuments(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcDataModificationContext aDataModificationContext,
			List<BCiFinancialApprovalDocumentITO> aFinancialApprovalDocumentList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		Map<BCcDataId, BCcFinancialApprovalDocumentEO> financialApprovalDocumentMap = aFinancialApprovalEO.getFinancialApprovalDocumentCollection().stream()
				.collect(Collectors.toMap(
						aFinancialApprovalDocumentEO -> aFinancialApprovalDocumentEO.getDocument().getDocumentId(),
						aFinancialApprovalDocumentEO -> aFinancialApprovalDocumentEO));

		boolean changed = false;
		for (BCiFinancialApprovalDocumentITO financialApprovalDocumentITO : aFinancialApprovalDocumentList) {

			BCcDataId documentId = financialApprovalDocumentITO.getDocumentId();

			BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = financialApprovalDocumentMap.remove(documentId);
			if (financialApprovalDocumentEO == null) {
				BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
						financialApprovalDocumentITO.getFinancialApprovalDocumentTypeId(), LockMode.NONE);

				BCcDocumentEO documentEO = resourceDAO.getDocument(financialApprovalDocumentITO.getDocumentId());

				BCcFinancialApprovalDocumentEO newFinancialApprovalDocumentEO = new BCcFinancialApprovalDocumentEO();
				newFinancialApprovalDocumentEO.setFinancialApproval(aFinancialApprovalEO);
				newFinancialApprovalDocumentEO.setFinancialApprovalDocumentType(financialApprovalDocumentTypeEO);
				newFinancialApprovalDocumentEO.setOriginType(BCnFinancialApprovalDocumentOriginType.USER);
				newFinancialApprovalDocumentEO.setDocument(documentEO);
				newFinancialApprovalDocumentEO.setCreatedBy(aDataModificationContext.getModificationUser());
				newFinancialApprovalDocumentEO.setCreatedAt(aDataModificationContext.getModificationDate());

				financeDAO.insertFinancialApprovalDocument(newFinancialApprovalDocumentEO);
				changed = true;

				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_DOCUMENT_UPDATE,
						newFinancialApprovalDocumentEO.getFinancialApprovalDocumentId());
			}
			else {
				BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financialApprovalDocumentEO.getFinancialApprovalDocumentType();
				if (!Objects.equals(
						financialApprovalDocumentTypeEO.getFinancialApprovalDocumentTypeId(),
						financialApprovalDocumentITO.getFinancialApprovalDocumentTypeId())) {

					BCnPermissionLevel documentModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentModificationPermissionLevel(
							getSessionUser(),
							null,
							null,
							null,
							null,
							aFinancialApprovalEO.getFinancialApprovalId(),
							financialApprovalDocumentEO.getFinancialApprovalDocumentId(),
							null);
					if (!BCnPermissionLevel.ENABLED.equals(documentModificationPermissionLevel)) {
						throw new AccessDeniedException("The document cannot be modified!");
					}

					BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentType = financeDAO.getFinancialApprovalDocumentType(
							financialApprovalDocumentITO.getFinancialApprovalDocumentTypeId(), LockMode.NONE);
					financialApprovalDocumentEO.setFinancialApprovalDocumentType(financialApprovalDocumentType);
					changed = true;

					getExternalSystemNotifier().notifyExternalSystem(
							BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_DOCUMENT_UPDATE,
							financialApprovalDocumentEO.getFinancialApprovalDocumentId());
				}
			}
		}

		if (!financialApprovalDocumentMap.isEmpty()) {
			for (BCcFinancialApprovalDocumentEO financialApprovalDocumentEO : financialApprovalDocumentMap.values()) {

				BCnPermissionLevel documentModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalDocumentModificationPermissionLevel(
						getSessionUser(),
						null,
						null,
						null,
						null,
						aFinancialApprovalEO.getFinancialApprovalId(),
						financialApprovalDocumentEO.getFinancialApprovalDocumentId(),
						null);

				if (!BCnPermissionLevel.ENABLED.equals(documentModificationPermissionLevel)) {
					throw new AccessDeniedException("The document cannot be deleted");
				}
				financeDAO.deleteFinancialApprovalDocument(financialApprovalDocumentEO);
			}
			changed = true;
		}

		return changed;
	}

	private void validateFinancialApprovalMandatoryFields(
			BCiFinancialApprovalITO aFinancialApprovalITO,
			BCiFinancialApprovalFieldSecurityCondition aFinancialApprovalFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveFinancialApprovalDataFieldNameList(
				aFinancialApprovalFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aFinancialApprovalITO, mandatoryFieldNameList);
	}

	private void validateCarCountValues(Integer aTotalCarCount, Integer aIceCarCount, Integer aBevCarCount, Integer aPhevCarCount) {
		Integer totalCarCount = BCsCommonUtils.sumIntegers(aIceCarCount, aBevCarCount, aPhevCarCount);

		if (!BCsObjectUtils.objectsEqual(aTotalCarCount, totalCarCount)) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCEAPPROVAL_INVALIDCARCOUNTSUM),
					BCnMessageType.WARNING);
		}
	}

	private void validateBuyBackValues(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnFinancialApprovalBuybackType aBuybackType,
			BigDecimal aAverageMonthlyHoldingCost,
			Date aEnvisagedReturnSince,
			Date aEnvisagedReturnUntil,
			Integer aMaximalMileage,
			Integer aMinimalRetentionInMonths) {

		List<BCnFinancialApprovalBuybackType> financialApprovalBuybackTypeList = resolveAvailableFinancialApprovalBuybackList(
				aFinancialApprovalEO.getCustomer() != null ? aFinancialApprovalEO.getCustomer().getCustomerId() : null,
				aFinancialApprovalEO.getProtocol() != null ? aFinancialApprovalEO.getProtocol().getProtocolId() : null,
				aFinancialApprovalEO.getProtocolRequest() != null ? aFinancialApprovalEO.getProtocolRequest().getProtocolRequestId() : null,
				aFinancialApprovalEO.getProfitabilityStudy() != null
						? aFinancialApprovalEO.getProfitabilityStudy().getProfitabilityStudyId()
						: null,
				aFinancialApprovalEO.getFinancialApprovalId());

		if (!financialApprovalBuybackTypeList.contains(aBuybackType)) {
			throw new IllegalArgumentException("Invalid approval buyback type [" + aBuybackType + "!");
		}

		boolean buybackValuesSupported = resolveAreBuybackValuesSupported(aBuybackType);
		if (!buybackValuesSupported) {
			if (aAverageMonthlyHoldingCost != null) {
				throw new IllegalArgumentException("Average monthly holding cost must be null!");
			}
			if (aEnvisagedReturnSince != null) {
				throw new IllegalArgumentException("Envisaged return since must be null!");
			}
			if (aEnvisagedReturnUntil != null) {
				throw new IllegalArgumentException("Envisaged return until must be null!");
			}
			if (aMaximalMileage != null) {
				throw new IllegalArgumentException("Maximal mileage must be null!");
			}
			if (aMinimalRetentionInMonths != null) {
				throw new IllegalArgumentException("Minimal retention must be null!");
			}
		}
		else {
			if (aAverageMonthlyHoldingCost == null) {
				throw new IllegalArgumentException("Average monthly holding cost cannot be null!");
			}
			if (aEnvisagedReturnSince == null) {
				throw new IllegalArgumentException("Envisaged return since cannot bee null!");
			}
			if (aEnvisagedReturnUntil == null) {
				throw new IllegalArgumentException("Envisaged return until cannot be null!");
			}
			if (aMaximalMileage == null) {
				throw new IllegalArgumentException("Maximal mileage can not be null!");
			}
			if (aMinimalRetentionInMonths == null) {
				throw new IllegalArgumentException("Minimal retention can not be null!");
			}
		}
	}

	private void validateSalesTypeValues(
			BCcProtocolEO aProtocolEO,
			BCnFinancialApprovalSalesType aSalesType) {

		List<BCnFinancialApprovalSalesType> financialApprovalSalesTypeList = resolveAvailableSalesTypeList(aProtocolEO);
		if (aSalesType != null && !financialApprovalSalesTypeList.contains(aSalesType)) {
			throw new IllegalArgumentException("Invalid sales type [" + aSalesType + "]!");
		}
	}

	private void validateF2mValues(
			BCnProtocolFinancingType aProtocolFinancingType,
			BigDecimal aAdditionalF2mMargin) {

		if (BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(aProtocolFinancingType)) {
			/* HPTASK simon.kohout 17.06.2022 15:54 reuse available data */
			throw new IllegalArgumentException("Invalid financing type");
		}

		boolean f2mValuesSupported = resolveAreF2mValuesSupported(aProtocolFinancingType);
		if (!f2mValuesSupported && aAdditionalF2mMargin != null) {
			throw new IllegalArgumentException("Additional F2m margin must be null!");
		}
	}

	private void validateFinancialApprovalCustomerCategoryValues(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategoryEO) {

		List<BCcFinancialApprovalCustomerCategoryEO> availableFinancialApprovalCustomerCategoryList = resolveAvailableFinancialApprovalCustomerCategoryList(
				aCustomerId, aProtocolId, aProtocolRequestId, aProfitabilityStudyId, aFinancialApprovalId);
		if (aFinancialApprovalCustomerCategoryEO != null && !availableFinancialApprovalCustomerCategoryList.contains(
				aFinancialApprovalCustomerCategoryEO)) {
			throw new IllegalArgumentException("Invalid customer category [" + aFinancialApprovalCustomerCategoryId + "]!");
		}
	}

	private void validateResponsibleUser(BCcMarketEO aMarketEO, BCcUserEO aUserEO, boolean aIsConfidential) {

		if (aUserEO == null) {
			return;
		}

		boolean userRoleExists = systemCoreService.resolveUserRoleExists(
				aMarketEO.getMarketId(),
				aUserEO.getUserId(),
				aIsConfidential ? true : null,
				SUPPORTED_RESPONSIBLE_USER_ROLE_LIST);

		if (!userRoleExists) {
			throw new IllegalArgumentException("Invalid user role!");
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiFinancialApprovalValidationResultOTO validateFinancialApprovalAttributes(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			Integer aTotalCarCount,
			Integer aRequestedTotalCarCount,
			BigDecimal aBevPercentage,
			BigDecimal aPhevPercentage,
			BCnProtocolFinancingType aProtocolFinancingType,
			BigDecimal aAdditionalF2mMargin,
			BCnFinancialApprovalBuybackType aFinancialApprovalBuybackType,
			BigDecimal aAverageMonthlyHoldingCost,
			Date aEnvisagedReturnSince,
			Date aEnvisagedReturnUntil,
			Integer aMaximalMileage,
			Integer aMinimalRetentionInMonths) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalEO financialApprovalEO;
		if (aFinancialApprovalId != null) {
			financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);
		}
		else {
			if (aCustomerId == null && aProtocolId == null && aProtocolRequestId == null && aProfitabilityStudyId == null) {
				throw new IllegalArgumentException("FAW context can not be null!");
			}

			BCiFinancialApprovalData financialApprovalData = financialApprovalCoreService.resolveFinancialApprovalDefaultData(
					aCustomerId,
					aMandantId,
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId);
			financialApprovalEO = createDefaultFinancialApproval(financialApprovalData);
		}

		Pair<BigDecimal, Integer> bev = calculateCarCountPercentage(
				aTotalCarCount,
				financialApprovalEO.getTotalCarCount(),
				aBevPercentage,
				financialApprovalEO.getBevPercentage(),
				financialApprovalEO.getBevCarCount());
		Pair<BigDecimal, Integer> phev = calculateCarCountPercentage(
				aTotalCarCount,
				financialApprovalEO.getTotalCarCount(),
				aPhevPercentage,
				financialApprovalEO.getPhevPercentage(),
				financialApprovalEO.getPhevCarCount());

		Integer requestedTotalCarCount = aRequestedTotalCarCount == null ? aTotalCarCount : aRequestedTotalCarCount;
		Integer iceCarCount = resolveIceCarCount(aTotalCarCount, bev, phev);

		boolean areF2mValuesSupported = resolveAreF2mValuesSupported(aProtocolFinancingType);
		boolean areBuybackValuesSupported = resolveAreBuybackValuesSupported(aFinancialApprovalBuybackType);

		BCnPermissionLevel f2mMarginFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAdditionalF2mMarginFieldPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel averageMonthlyHoldingCostFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAverageMonthlyHoldingCostFieldPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel envisagedReturnFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel maximalMileageFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMaximalMileageFieldPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		BCnPermissionLevel minimalRetentionInMonthsFieldPermissionLevel = financeSecurityResolver.resolveFinancialApprovalMinimalRetentionInMonthsFieldPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		BCigdFinancialApprovalValidationResultOTO financialApprovalValidationResultOTO = financialApprovalTOHelper.fillFinancialApprovalValidationResultOTO(
				new BCcgdFinancialApprovalValidationResultOTO(),
				requestedTotalCarCount,
				iceCarCount,
				bev.getLeft(),
				bev.getRight(),
				phev.getLeft(),
				phev.getRight(),
				areF2mValuesSupported ? aAdditionalF2mMargin : null,
				areBuybackValuesSupported ? aAverageMonthlyHoldingCost : null,
				areBuybackValuesSupported ? aEnvisagedReturnSince : null,
				areBuybackValuesSupported ? aEnvisagedReturnUntil : null,
				areBuybackValuesSupported ? aMaximalMileage : null,
				areBuybackValuesSupported ? aMinimalRetentionInMonths : null,
				resolveEffectiveFieldPermissionLevel(f2mMarginFieldPermissionLevel, areF2mValuesSupported),
				resolveEffectiveFieldPermissionLevel(averageMonthlyHoldingCostFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(envisagedReturnFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(maximalMileageFieldPermissionLevel, areBuybackValuesSupported),
				resolveEffectiveFieldPermissionLevel(minimalRetentionInMonthsFieldPermissionLevel, areBuybackValuesSupported));

		return financialApprovalValidationResultOTO;
	}

	private Integer resolveIceCarCount(Integer aTotalCarCount, Pair<BigDecimal, Integer> aBev, Pair<BigDecimal, Integer> aPhev) {
		int iceCarCount = BCsCommonUtils.coalesce(aTotalCarCount, 0);
		if (aBev.getRight() != null) {
			iceCarCount = iceCarCount - aBev.getRight();
		}
		if (aPhev.getRight() != null) {
			iceCarCount = iceCarCount - aPhev.getRight();
		}
		return Math.max(iceCarCount, 0);
	}

	private boolean resolveAreBuybackValuesSupported(BCnFinancialApprovalBuybackType aBuybackType) {
		return !BCnFinancialApprovalBuybackType.NONE.equals(aBuybackType) && aBuybackType != null;
	}

	private boolean resolveAreF2mValuesSupported(BCnProtocolFinancingType aProtocolFinancingType) {
		return BCnProtocolFinancingType.F2M_PROTOCOL.equals(aProtocolFinancingType);
	}

	private BCnPermissionLevel resolveEffectiveFieldPermissionLevel(BCnPermissionLevel aPermissionLevel, boolean aIsFieldSupported) {
		if (BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}
		if (!aIsFieldSupported) {
			return BCnPermissionLevel.DISABLED;
		}
		return aPermissionLevel;
	}

	private Pair<BigDecimal, Integer> calculateCarCountPercentage(
			Integer aTotalCarCount,
			Integer aOriginalTotalCarCount,
			BigDecimal aPercentage,
			BigDecimal aOriginalPercentage,
			Integer aOriginalCarCount) {

		if (BCsCommonUtils.bigDecimalsEqual(aOriginalPercentage, aPercentage)
				&& BCsObjectUtils.objectsEqual(aTotalCarCount, aOriginalTotalCarCount)) {
			return Pair.of(aPercentage, aOriginalCarCount);
		}

		if (aTotalCarCount == null || aPercentage == null) {
			return Pair.of(null, null);
		}

		BigDecimal value = BCsCommonUtils.multiplyBigDecimals(new BigDecimal(aTotalCarCount), aPercentage, 2, true);
		int intValue = value.toBigInteger().intValueExact();

		return Pair.of(aPercentage, intValue);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiFinancialApprovalDocumentOTO getFinancialApprovalDocumentForNewDocument(
			BCcDataId aDocumentId,
			BCcDataId aFinancialApprovalDocumentTypeId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
				aFinancialApprovalDocumentTypeId, LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCiFinancialApprovalDocumentOTO financialApprovalDocumentOTO = financialApprovalTOHelper.fillFinancialApprovalDocumentOTO(
				new BCcgdFinancialApprovalDocumentOTO(),
				documentEO,
				financialApprovalDocumentTypeEO,
				userEO,
				BCsDateTimeUtils.createCurrentDate(),
				BCnPermissionLevel.ENABLED);
		return financialApprovalDocumentOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_STATE, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalEO.class, idParamName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalStateModificationResultOTO modifyFinancialApprovalState(
			BCcDataId aFinancialApprovalId,
			BCnFinancialApprovalState aFinancialApprovalState,
			Boolean aIsInternational,
			Long aChangeTimeStamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.PESSIMISTIC_WRITE);

		if (aIsInternational != null && !BCnFinancialApprovalState.RUNNING.equals(aFinancialApprovalState)) {
			throw new IllegalStateException("The isInternational flag is allowed only when the new financialApprovalState is RUNNING");
		}

		validateFinancialApprovalState(financialApprovalEO, aFinancialApprovalState);

		if (BCnFinancialApprovalState.RUNNING.equals(aFinancialApprovalState)) {
			BCiFinancialApprovalTypeAssignmentResult financialApprovalTypeAssignmentResult = financialApprovalCoreService.resolveFinancialApprovalTypeAssignment(
					aFinancialApprovalId,
					aIsInternational);

			if (financialApprovalTypeAssignmentResult.getUnresolvableFinancialApprovalAuthorizationRuleList() != null) {
				String msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCEAPPROVAL_POSSIBLEINTERNATIONALRULEFOUND);
				msg +=
						"<br><br>" + String.join("<br>", financialApprovalTypeAssignmentResult.getUnresolvableFinancialApprovalAuthorizationRuleList());
				msg += "<br><br>" + BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCEAPPROVAL_MANUALINTERNATIONALFLAGNEEDED);
				BCiMessageOTO messageOTO = financialApprovalTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.INFO,
						msg);

				return financialApprovalTOHelper.fillFinancialApprovalStateModificationResultOTO(
						new BCcgdFinancialApprovalStateModificationResultOTO(),
						false,
						messageOTO,
						true);
			}

			if (financialApprovalTypeAssignmentResult.getFinancialApprovalTypeVersionId() == null) {
				BCiMessageOTO messageOTO = financialApprovalTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCEAPPROVAL_NOFINANCEAPPROVALTYPEFOUND));
				return financialApprovalTOHelper.fillFinancialApprovalStateModificationResultOTO(
						new BCcgdFinancialApprovalStateModificationResultOTO(),
						false,
						messageOTO,
						false);
			}

			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financeDAO.getFinancialApprovalTypeVersion(
					financialApprovalTypeAssignmentResult.getFinancialApprovalTypeVersionId(),
					LockMode.NONE);
			financialApprovalEO.setInternationalValidation(Boolean.TRUE.equals(financialApprovalTypeAssignmentResult.getInternational()));
			financialApprovalEO.setFinancialApprovalTypeVersion(financialApprovalTypeVersionEO);
			updateFinancialApprovalAuthorizationRules(
					financialApprovalEO,
					financialApprovalTypeAssignmentResult.getFinancialApprovalAuthorizationRuleIdSet());
		}

		boolean stateChanged = !BCsObjectUtils.objectsEqual(aFinancialApprovalState, financialApprovalEO.getFinancialApprovalState());
		financialApprovalEO.setChangeTimestamp(aChangeTimeStamp);

		if (stateChanged) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			financialApprovalEO.setChangedBy(modificationContext.getModificationUser());
			financialApprovalEO.setChangedAt(modificationContext.getModificationDate());

			BCnFinancialApprovalCancellationReason financialApprovalCancellationReason = BCnFinancialApprovalState.CANCELED.equals(
					aFinancialApprovalState) ? BCnFinancialApprovalCancellationReason.USER : null;

			/* Invalidation must be executed before state change */
			if (BCnFinancialApprovalState.CANCELED.equals(aFinancialApprovalState)) {
				if (financialApprovalEO.getProtocolRequest() != null) {
					protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
							modificationContext,
							financialApprovalEO.getProtocolRequest().getProtocolRequestId(),
							financialApprovalCancellationReason);
				}
				else if (financialApprovalEO.getProtocol() != null) {
					protocolCoreService.invalidateCurrentProtocolFinancialApproval(
							modificationContext,
							financialApprovalEO.getProtocol().getProtocolId(),
							financialApprovalCancellationReason);
				}
			}

			stateChanged = updateValue(
					aFinancialApprovalState,
					financialApprovalEO.getFinancialApprovalState(),
					financialApprovalEO::setFinancialApprovalState,
					false);
			if (stateChanged) {
				financialApprovalEO.setCancellationReason(financialApprovalCancellationReason);
			}

			if (BCnFinancialApprovalState.RUNNING.equals(aFinancialApprovalState)) {
				financialApprovalCoreService.generateFinancialApprovalAuthorizations(financialApprovalEO.getFinancialApprovalId());
				financialApprovalCoreService.updateFinancialApprovalAuthorizations(
						modificationContext,
						financialApprovalEO.getFinancialApprovalId());
			}
			else if (BCnFinancialApprovalState.CANCELED.equals(aFinancialApprovalState)) {
				/* Notifications might have been already sent as part of the "invalidation process" */
				if (stateChanged) {
					financialApprovalNotificationService.notifyFinancialApprovalCancellation(financialApprovalEO.getFinancialApprovalId());
				}
			}

			if (stateChanged) {
				/* History for cancelled state was already generated as part of the "invalidation process" */
				financialApprovalCoreService.generateFinancialApprovalStateHistory(
						modificationContext,
						financialApprovalEO.getFinancialApprovalId());
			}

			if (financialApprovalEO.getProtocolRequest() != null) {
				protocolCoreService.updateProtocolRequestState(
						modificationContext,
						financialApprovalEO.getProtocolRequest().getProtocolRequestId());
			}
			else if (financialApprovalEO.getProtocol() != null) {
				protocolCoreService.updateProtocolState(modificationContext, financialApprovalEO.getProtocol().getProtocolId());
			}

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_UPDATE,
					financialApprovalEO.getFinancialApprovalId());
		}

		BCiFinancialApprovalStateModificationResultOTO modificationResultOTO = financialApprovalTOHelper.fillFinancialApprovalStateModificationResultOTO(
				new BCcgdFinancialApprovalStateModificationResultOTO(),
				true,
				null,
				false);
		return modificationResultOTO;
	}

	private void validateFinancialApprovalState(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnFinancialApprovalState aFinancialApprovalState) {

		List<BCnFinancialApprovalState> availableFinancialApprovalStateList = resolveAvailableFinancialApprovalStateList(aFinancialApprovalEO);

		if (!availableFinancialApprovalStateList.contains(aFinancialApprovalState)) {
			throw new BCxInvalidDataException(
					"The finacial approval state [" + aFinancialApprovalState + "] is not among the available financial approval states!");
		}
	}

	/* Financial approval authorization */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalAuthorizationBrowseViewOTO getFinancialApprovalAuthorizationBrowseView(
			BCcDataId aFinancialApprovalId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCiFinancialApprovalAuthorizationFlatItemOTO> financialApprovalAuthorizationIFlatItemList = financeDAO.getFinancialApprovalAuthorizationItemList(
				aFinancialApprovalId,
				aDataFilter);
		Long financialApprovalAuthorizationItemCount = financeDAO.getFinancialApprovalAuthorizationItemCount(
				aFinancialApprovalId,
				aDataFilter);

		List<BCiFinancialApprovalAuthorizationItemOTO> financialApprovalAuthorizationItemList = financialApprovalAuthorizationIFlatItemList.stream()
				.map(e -> convertFinancialApprovalAuthorizationItem(sessionUser, e))
				.collect(Collectors.toList());

		BCnPermissionLevel financialApprovalAuthorizationListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationListExportPermissionLevel(
				sessionUser,
				aFinancialApprovalId);

		BCiFinancialApprovalAuthorizationBrowseViewOTO financialApprovalAuthorizationBrowseViewOTO = financialApprovalTOHelper.fillFinancialApprovalAuthorizationBrowseViewOTO(
				new BCcgdFinancialApprovalAuthorizationBrowseViewOTO(),
				financialApprovalAuthorizationItemList,
				financialApprovalAuthorizationItemCount,
				financialApprovalAuthorizationListExportPermissionLevel);

		return financialApprovalAuthorizationBrowseViewOTO;
	}

	private BCiFinancialApprovalAuthorizationItemOTO convertFinancialApprovalAuthorizationItem(
			BCiSessionUser aSessionUser,
			BCiFinancialApprovalAuthorizationFlatItemOTO aFinancialApprovalAuthorizationFlatItemOTO) {

		BCnPermissionLevel financialApprovalAuthorizationStateModificationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationModificationPermissionLevel(
				aSessionUser,
				aFinancialApprovalAuthorizationFlatItemOTO.getFinancialApprovalAuthorizationId());

		BCiFinancialApprovalAuthorizationItemOTO financialApprovalAuthorizationItemOTO = financialApprovalTOHelper.fillFinancialApprovalAuthorizationItemOTO(
				new BCcgdFinancialApprovalAuthorizationItemOTO(),
				aFinancialApprovalAuthorizationFlatItemOTO,
				financialApprovalAuthorizationStateModificationPermissionLevel);

		return financialApprovalAuthorizationItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyFinancialApprovalAuthorizationGridConfiguration(
			BCcDataId aFinancialApprovalId,
			BCnFinancialApprovalAuthorizationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public String getFinancialApprovalAuthorizationBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createFinancialApprovalAuthorizationBrowseExport(
				aFinancialApprovalId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createFinancialApprovalAuthorizationBrowseExport(
			BCcDataId aFinancialApprovalId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> financeDAO.getFinancialApprovalAuthorizationItemList(
						aFinancialApprovalId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION, paramName = "aFinancialApprovalAuthorizationITO.financialApprovalAuthorizationId")
	@EntityLock(entityClass = BCcFinancialApprovalAuthorizationEO.class, idParamName = "aFinancialApprovalAuthorizationITO.financialApprovalAuthorizationId")
	public void modifyFinancialApprovalAuthorization(BCiFinancialApprovalAuthorizationITO aFinancialApprovalAuthorizationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = financeDAO.getFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationITO.getFinancialApprovalAuthorizationId(),
				LockMode.PESSIMISTIC_WRITE);

		boolean changed = updateValue(
				aFinancialApprovalAuthorizationITO.getComment(),
				financialApprovalAuthorizationEO.getComment(),
				financialApprovalAuthorizationEO::setComment,
				false);

		BCnFinancialApprovalAuthorizationState newAuthorizationState = aFinancialApprovalAuthorizationITO.isApproved()
				? BCnFinancialApprovalAuthorizationState.ACCEPTED
				: BCnFinancialApprovalAuthorizationState.REFUSED;

		changed = updateValue(
				newAuthorizationState,
				financialApprovalAuthorizationEO.getAuthorizationState(),
				financialApprovalAuthorizationEO::setAuthorizationState,
				changed);

		if (changed) {

			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			financialApprovalAuthorizationEO.setChangedBy(modificationContext.getModificationUser());
			financialApprovalAuthorizationEO.setChangedAt(modificationContext.getModificationDate());

			financialApprovalCoreService.updateFinancialApprovalAuthorizations(
					modificationContext,
					financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup().getFinancialApproval().getFinancialApprovalId());
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.FINANCIAL_APPROVAL_AUTHORIZATION_UPDATE,
					financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationId());
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.UPDATE_FINANCIAL_APPROVAL_AUTHORIZATIONS)
	public void updateFinancialApprovalAuthorizations() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				null, null, null, null, null, null);

		Map<Integer, Set<BCcDataId>> systemConfigurationMap = systemConfigurationList.stream()
				.collect(Collectors.groupingBy(
						BCcSystemConfigurationEO::getFinancialApprovalOpinionAuthorizationExpirationInHours,
						Collectors.mapping(e -> e.getMarketMandant().getMarketMandantId(), Collectors.toSet())));

		Set<BCcFinancialApprovalEO> financialApprovalSet = new HashSet<>();
		for (Integer financialApprovalOpinionAuthorizationExpirationInHours : systemConfigurationMap.keySet()) {
			Set<BCcDataId> marketMandantIdSet = systemConfigurationMap.get(financialApprovalOpinionAuthorizationExpirationInHours);

			financialApprovalSet.addAll(financeDAO.getFinancialApprovalList(
					marketMandantIdSet,
					null,
					null,
					null,
					Set.of(BCnFinancialApprovalState.RUNNING),
					BCnFinancialApprovalAuthorizationState.PENDING,
					BCcDateRange.of(
							null,
							Date.from(Instant.now().minus(Duration.ofHours(financialApprovalOpinionAuthorizationExpirationInHours)))),
					true,
					null));
		}

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		for (BCcFinancialApprovalEO financialApprovalEO : financialApprovalSet) {
			financialApprovalCoreService.updateFinancialApprovalAuthorizations(modificationContext, financialApprovalEO.getFinancialApprovalId());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.NOTIFY_FINANCIAL_APPROVAL_PENDING_AUTHORIZATIONS)
	public void notifyPendingFinancialApprovalAuthorizations() {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		notifyPendingFinancialApprovalAuthorizations(financeDAO.getFinancialApprovalAuthorizationRankingGroupIdList(
				BCnFinancialApprovalState.RUNNING,
				BCnFinancialApprovalAuthorizationState.PENDING,
				BCcDateRange.of(
						null,
						Date.from(Instant.now().minus(Duration.ofHours(24)))),
				null,
				true));

		notifyPendingFinancialApprovalAuthorizations(financeDAO.getFinancialApprovalAuthorizationRankingGroupIdList(
				BCnFinancialApprovalState.RUNNING,
				BCnFinancialApprovalAuthorizationState.PENDING,
				null,
				BCcDateRange.of(
						null,
						Date.from(Instant.now().minus(Duration.ofHours(24)))),
				false));
	}

	void notifyPendingFinancialApprovalAuthorizations(List<BCcDataId> aRankingGroupIdList) {

		for (BCcDataId dataId : aRankingGroupIdList) {
			getTransactionalConcurrencyMediator().execute(() -> financialApprovalNotificationService.notifyPendingFinancialApprovalAuthorization(
					dataId), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Pending authorization notification");
		}
	}

	/* Financial approval request */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalRequestBrowseViewOTO getFinancialApprovalRequestBrowseView(
			BCcDataId aFinancialApprovalId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiFinancialApprovalRequestSecurityCondition financialApprovalRequestSecurityCondition = financeSecurityResolver.resolveFinancialApprovalRequestSecurityCondition(
				sessionUser, aFinancialApprovalId, false);

		List<BCiFinancialApprovalRequestItemOTO> financialApprovalRequestItemList = financeDAO.getFinancialApprovalRequestItemList(
				aFinancialApprovalId,
				financialApprovalRequestSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				aDataFilter);
		Long financialApprovalRequestItemCount = financeDAO.getFinancialApprovalRequestItemCount(
				aFinancialApprovalId,
				financialApprovalRequestSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
				aDataFilter);

		BCnPermissionLevel financialApprovalRequestListExportPermissionLevel = financeSecurityResolver.resolveFinancialApprovalRequestListExportPermissionLevel(
				sessionUser,
				aFinancialApprovalId);
		BCnPermissionLevel financialApprovalRequestCreationPermissionLevel = financeSecurityResolver.resolveFinancialApprovalRequestCreationPermissionLevel(
				sessionUser,
				aFinancialApprovalId);

		BCiFinancialApprovalRequestBrowseViewOTO financialApprovalRequestBrowseViewOTO = financialApprovalTOHelper.fillFinancialApprovalRequestBrowseViewOTO(
				new BCcgdFinancialApprovalRequestBrowseViewOTO(),
				financialApprovalRequestItemList,
				financialApprovalRequestItemCount,
				financialApprovalRequestListExportPermissionLevel,
				financialApprovalRequestCreationPermissionLevel);

		return financialApprovalRequestBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyFinancialApprovalRequestGridConfiguration(
			BCcDataId aFinancialApprovalId,
			BCnFinancialApprovalRequestGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_REQUEST_LIST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public String getFinancialApprovalRequestBrowseExportAsyncProcess(
			BCcDataId aFinancialApprovalId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createFinancialApprovalRequestBrowseExport(
				aFinancialApprovalId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createFinancialApprovalRequestBrowseExport(
			BCcDataId aFinancialApprovalId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		final BCiSessionUser sessionUser = getSessionUser();

		BCiFinancialApprovalRequestSecurityCondition financialApprovalRequestSecurityCondition = financeSecurityResolver.resolveFinancialApprovalRequestSecurityCondition(
				sessionUser, aFinancialApprovalId, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> financeDAO.getFinancialApprovalRequestItemList(
						aFinancialApprovalId,
						financialApprovalRequestSecurityCondition.getFinancialApprovalAuthorizationGroupIdCollection(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST, paramName = FINANCIAL_APPROVAL_REQUEST_ID_PARAM_NAME)
	public BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(
			BCcDataId aFinancialApprovalRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aFinancialApprovalRequestId,
				LockMode.NONE);

		BCiFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = financialApprovalTOResolver.getFinancialApprovalRequestDetail(
				getSessionUser(),
				financialApprovalRequestEO);

		return financialApprovalRequestDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST, paramName = FINANCIAL_APPROVAL_ID_PARAM_NAME)
	public BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetailForNew(BCcDataId aFinancialApprovalId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTOResolver.resolveCurrentUserFinancialApprovalAuthorizationGroup(
				sessionUser,
				financialApprovalEO,
				true);

		BCigdFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = financialApprovalTOHelper.fillFinancialApprovalRequestDetailForNew(
				new BCcgdFinancialApprovalRequestDetailOTO(),
				financialApprovalEO,
				financialApprovalAuthorizationGroupEO,
				currentUserEO,
				BCsDateTimeUtils.createCurrentDate(),
				BCnPermissionLevel.ENABLED);

		return financialApprovalRequestDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST, paramName = "aNewFinancialApprovalRequestITO.financialApprovalId")
	@EntityLock(entityClass = BCcFinancialApprovalEO.class, idParamName = "aNewFinancialApprovalRequestITO.financialApprovalId")
	public BCcDataId createFinancialApprovalRequest(BCiNewFinancialApprovalRequestITO aNewFinancialApprovalRequestITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataId financialApprovalId = aNewFinancialApprovalRequestITO.getFinancialApprovalId();
		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(financialApprovalId, LockMode.PESSIMISTIC_WRITE);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTOResolver.resolveCurrentUserFinancialApprovalAuthorizationGroup(
				sessionUser,
				financialApprovalEO,
				true);

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = resolveAvailableFinancialApprovalAuthorizationGroupList(
				financialApprovalEO);
		Map<BCcDataId, BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupMap = financialApprovalAuthorizationGroupList.stream().collect(
				Collectors.toMap(
						BCcFinancialApprovalAuthorizationGroupEO::getFinancialApprovalAuthorizationGroupId,
						e -> e));

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = createFinancialApprovalRequest(
				aNewFinancialApprovalRequestITO,
				financialApprovalEO,
				modificationContext);

		createFinancialApprovalRequestAuthorizationGroup(
				financialApprovalAuthorizationGroupEO,
				financialApprovalRequestEO,
				true);

		aNewFinancialApprovalRequestITO.getFinancialApprovalAuthorizationGroupIdList().forEach(e -> {

			BCcFinancialApprovalAuthorizationGroupEO currentFinancialApprovalAuthorizationGroupEO = financialApprovalAuthorizationGroupMap.get(e);
			if (currentFinancialApprovalAuthorizationGroupEO == null) {
				throw new IllegalArgumentException(
						"Invalid authorization group! [" + e + "]!");
			}

			createFinancialApprovalRequestAuthorizationGroup(
					currentFinancialApprovalAuthorizationGroupEO,
					financialApprovalRequestEO,
					false);
		});

		financialApprovalTOResolver.createFinancialApprovalRequestMessage(
				aNewFinancialApprovalRequestITO.getFinancialApprovalRequestMessage(),
				financialApprovalRequestEO,
				financialApprovalAuthorizationGroupEO,
				modificationContext);

		financialApprovalNotificationService.notifyFinancialApprovalRequestCreation(financialApprovalRequestEO.getFinancialApprovalRequestId());

		return financialApprovalRequestEO.getFinancialApprovalRequestId();
	}

	private BCcFinancialApprovalRequestEO createFinancialApprovalRequest(
			BCiNewFinancialApprovalRequestITO aNewFinancialApprovalRequestITO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcDataModificationContext aModificationContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataId financialApprovalRequestTypeId = aNewFinancialApprovalRequestITO.getFinancialApprovalRequestTypeId();
		BCcFinancialApprovalRequestTypeEO financialApprovalRequestType = financeDAO.getFinancialApprovalRequestType(
				financialApprovalRequestTypeId,
				LockMode.NONE);

		BCcFinancialApprovalRequestEO financialApprovalRequestEO = new BCcFinancialApprovalRequestEO();
		financialApprovalRequestEO.setFinancialApproval(aFinancialApprovalEO);
		financialApprovalRequestEO.setFinancialApprovalRequestType(financialApprovalRequestType);
		financialApprovalRequestEO.setSubject(aNewFinancialApprovalRequestITO.getSubject());
		financialApprovalRequestEO.setCreatedBy(aModificationContext.getModificationUser());
		financialApprovalRequestEO.setCreatedAt(aModificationContext.getModificationDate());
		financialApprovalRequestEO.setChangedBy(aModificationContext.getModificationUser());
		financialApprovalRequestEO.setChangedAt(aModificationContext.getModificationDate());

		return financeDAO.insertFinancialApprovalRequest(financialApprovalRequestEO);
	}

	private void createFinancialApprovalRequestAuthorizationGroup(
			BCcFinancialApprovalAuthorizationGroupEO aCreatorFinancialApprovalAuthorizationGroupEO,
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO,
			boolean aIsCreator) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestAuthorizationGroupEO financialApprovalRequestAuthorizationGroupEO = new BCcFinancialApprovalRequestAuthorizationGroupEO();
		financialApprovalRequestAuthorizationGroupEO.setCreator(aIsCreator);
		financialApprovalRequestAuthorizationGroupEO.setFinancialApprovalAuthorizationGroup(aCreatorFinancialApprovalAuthorizationGroupEO);
		financialApprovalRequestAuthorizationGroupEO.setFinancialApprovalRequest(aFinancialApprovalRequestEO);

		financeDAO.insertFinancialApprovalRequestAuthorizationGroup(financialApprovalRequestAuthorizationGroupEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FINANCE_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST_MESSAGE, paramName = "aNewFinancialApprovalRequestMessageITO.financialApprovalRequestId")
	@EntityLock(entityClass = BCcFinancialApprovalRequestEO.class, idParamName = "aNewFinancialApprovalRequestMessageITO.financialApprovalRequestId")
	public BCcDataId createFinancialApprovalRequestMessage(BCiNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCcFinancialApprovalRequestEO financialApprovalRequestEO = financeDAO.getFinancialApprovalRequest(
				aNewFinancialApprovalRequestMessageITO.getFinancialApprovalRequestId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTOResolver.resolveCurrentUserFinancialApprovalAuthorizationGroup(
				sessionUser,
				financialApprovalRequestEO.getFinancialApproval(),
				true);
		BCcFinancialApprovalRequestMessageEO financialApprovalRequestMessageEO = financialApprovalTOResolver.createFinancialApprovalRequestMessage(
				aNewFinancialApprovalRequestMessageITO,
				financialApprovalRequestEO,
				financialApprovalAuthorizationGroupEO,
				modificationContext);
		return financialApprovalRequestMessageEO.getFinancialApprovalRequestMessageId();
	}



	/* Support */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		boolean isProtocolContextEnabled = resolveIsProtocolContextEnabled(aProtocolId, aProtocolRequestId, aProfitabilityStudyId);
		BCcMarketEO marketEO = resolveFinancialApprovalMarket(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		BCiGeneralMarketMandantSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				getSessionUser(),
				isProtocolContextEnabled,
				true);

		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				marketEO.getMarketId());

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnFinancialApprovalState> getAvailableFinancialApprovalStateList(BCcDataId aFinancialApprovalId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalId == null
				? null
				: financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		return resolveAvailableFinancialApprovalStateList(financialApprovalEO);
	}

	private List<BCnFinancialApprovalState> resolveAvailableFinancialApprovalStateList(BCcFinancialApprovalEO aFinancialApprovalEO) {

		List<BCnFinancialApprovalState> availableFinancialApprovalStateList = financialApprovalStateResolver.resolveAvailableFinancialApprovalStateList(
				aFinancialApprovalEO);

		return availableFinancialApprovalStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			boolean aIsConfidential,
			String aSearchPattern) {

		BCcMarketEO marketEO = resolveFinancialApprovalMarket(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				marketEO.getMarketId(),
				null,
				null,
				aIsConfidential ? true : null,
				SUPPORTED_RESPONSIBLE_USER_ROLE_LIST,
				true,
				null,
				null,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnFinancialApprovalSalesType> getAvailableFinancialApprovalSalesTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = null;
		if (aFinancialApprovalId != null) {
			BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);
			protocolEO = financialApprovalEO.getProtocol();
		}
		else if (aProtocolId != null) {
			protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		}
		else if (aProtocolRequestId != null) {
			BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
			protocolEO = protocolRequestEO.getProtocol();
		}
		else if (aProfitabilityStudyId != null) {
			BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
			protocolEO = profitabilityStudyEO.getProtocol();
		}
		List<BCnFinancialApprovalSalesType> salesTypeList = resolveAvailableSalesTypeList(protocolEO);
		return salesTypeList;
	}

	private List<BCnFinancialApprovalSalesType> resolveAvailableSalesTypeList(BCcProtocolEO aProtocolEO) {
		if (aProtocolEO == null) {
			return Stream.of(BCnFinancialApprovalSalesType.values()).collect(Collectors.toList());
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolSalesType protocolSalesType = protocolTypeEO.getProtocolSalesType();

		if (BCnProtocolSalesType.DIRECT.equals(protocolSalesType)) {
			return List.of(BCnFinancialApprovalSalesType.DIRECT);
		}
		if (BCnProtocolSalesType.CENTRALIZED.equals(protocolSalesType)) {
			return List.of(BCnFinancialApprovalSalesType.CENTRALIZED);
		}
		return List.of(BCnFinancialApprovalSalesType.NETWORK, BCnFinancialApprovalSalesType.OWN_NETWORK);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getFinancialApprovalDocumentTypeList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalDocumentTypeEO> financialApprovalDocumentTypeList = financeDAO.getFinancialApprovalDocumentTypeList(null);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = financialApprovalDocumentTypeList.stream().map(e -> financialApprovalTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				e.getFinancialApprovalDocumentTypeId(),
				e.getDocumentTypeName())).collect(
				Collectors.toList());

		return keyValueList;
	}

	private BCcMarketEO resolveFinancialApprovalMarket(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCcMarketEO marketEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				BCcCustomerEO::getMarket,
				BCiMarketMandantDependentEO::getMarket,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getMarket(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getMarket(),
				BCiMarketMandantDependentEO::getMarket);
		return marketEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalRequestTypeList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		List<BCcFinancialApprovalRequestTypeEO> financialApprovalRequestTypeList = financeDAO.getFinancialApprovalRequestTypeList(null);

		List<BCiKeyValueOTO<BCcDataId, String>> result = financialApprovalRequestTypeList.stream()
				.map(financialApprovalRequestTypeEO -> financialApprovalTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalRequestTypeEO.getFinancialApprovalRequestTypeId(),
						financialApprovalRequestTypeEO.getRequestTypeName()))
				.collect(Collectors.toList());

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalGroupList(BCcDataId aFinancialApprovalId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = resolveAvailableFinancialApprovalAuthorizationGroupList(
				financialApprovalEO);
		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = financialApprovalTOResolver.resolveCurrentUserFinancialApprovalAuthorizationGroup(
				sessionUser,
				financialApprovalEO,
				false);

		List<BCiKeyValueOTO<BCcDataId, String>> result = financialApprovalAuthorizationGroupList.stream()
				.filter(e -> financialApprovalAuthorizationGroupEO == null || !BCsObjectUtils.objectsEqual(
						e,
						financialApprovalAuthorizationGroupEO))
				.map(aFinancialApprovalAuthorizationGroupEO -> financialApprovalTOHelper.fillFinancialApprovalAuthorizationGroupKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aFinancialApprovalAuthorizationGroupEO,
						financialApprovalEO))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return result;
	}

	private List<BCcFinancialApprovalAuthorizationGroupEO> resolveAvailableFinancialApprovalAuthorizationGroupList(
			BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
				null,
				null,
				BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
				null,
				null,
				aFinancialApprovalEO.getFinancialApprovalId(),
				null);

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalCreatorAuthorizationGroupEO = financeDAO.findFinancialApprovalCreatorAuthorizationGroup();
		if (financialApprovalCreatorAuthorizationGroupEO != null) {
			financialApprovalAuthorizationGroupList.add(financialApprovalCreatorAuthorizationGroupEO);
		}
		return financialApprovalAuthorizationGroupList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {
		return Arrays.asList(BCnProtocolFinancingType.CASH_PROTOCOL, BCnProtocolFinancingType.F2M_PROTOCOL);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList = resolveAvailableFinancialApprovalCustomerCategoryList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		return financialApprovalCustomerCategoryList.stream()
				.map(financialApprovalCustomerCategoryEO -> financialApprovalTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
						financialApprovalCustomerCategoryEO.getCustomerCategoryName()))
				.collect(Collectors.toList());
	}

	private List<BCcFinancialApprovalCustomerCategoryEO> resolveAvailableFinancialApprovalCustomerCategoryList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcCustomerEO customerEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				aCustomerEO -> aCustomerEO,
				BCcProtocolEO::getCustomer,
				aProtocolRequestEO -> aProtocolRequestEO.getProtocol().getCustomer(),
				aProfitabilityStudyEO -> aProfitabilityStudyEO.getProtocol().getCustomer(),
				BCcFinancialApprovalEO::getCustomer);

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = customerEO.getCustomerBusinessType();
		List<BCcFinancialApprovalCustomerCategoryEO> financialApprovalCustomerCategoryList;
		if (customerBusinessTypeEO != null) {
			financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
					customerBusinessTypeEO.getCustomerBusinessTypeId(), null);
		}
		else {
			BCcMarketEO marketEO = customerEO.getMarket();
			boolean isInternational = marketEO.isInternationalMarket();

			List<BCcCustomerBusinessTypeEO> customerBusinessTypeList = customerDAO.getCustomerBusinessTypeList(
					isInternational,
					customerEO.getCustomerCareType());

			Set<BCcDataId> customerBusinessTypeIdSet = customerBusinessTypeList.stream().map(BCcCustomerBusinessTypeEO::getCustomerBusinessTypeId).collect(
					Collectors.toSet());
			if (customerBusinessTypeIdSet.isEmpty()) {
				financialApprovalCustomerCategoryList = Collections.emptyList();
			}
			else {
				financialApprovalCustomerCategoryList = financeDAO.getFinancialApprovalCustomerCategoryList(
						null, customerBusinessTypeIdSet);
			}
		}

		return financialApprovalCustomerCategoryList;
	}

	private <T> T resolveFinancialApprovalRelevantData(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			Function<BCcCustomerEO, T> aCustomerValueResolver,
			Function<BCcProtocolEO, T> aProtocolValueResolver,
			Function<BCcProtocolRequestEO, T> aProtocolRequestValueResolver,
			Function<BCcProfitabilityStudyEO, T> aProfitabilityStudyValueResolver,
			Function<BCcFinancialApprovalEO, T> aFinancialApprovalValueResolver) {

		if (aFinancialApprovalId != null) {
			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
			BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

			return aFinancialApprovalValueResolver.apply(financialApprovalEO);
		}
		if (aProfitabilityStudyId != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

			return aProfitabilityStudyValueResolver.apply(profitabilityStudyEO);
		}
		if (aProtocolRequestId != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

			return aProtocolRequestValueResolver.apply(protocolRequestEO);
		}
		if (aProtocolId != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

			return aProtocolValueResolver.apply(protocolEO);
		}
		if (aCustomerId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			return aCustomerValueResolver.apply(customerEO);
		}

		throw new IllegalArgumentException("Invalid context!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCarSegmentList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = resolveAvailableFinancialApprovalCarSegmentList(
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		return financialApprovalCarSegmentList.stream()
				.map(financialApprovalCarSegmentEO -> financialApprovalTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						financialApprovalCarSegmentEO.getFinancialApprovalCarSegmentId(),
						financialApprovalCarSegmentEO.getCarSegmentName()))
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAvailableFinancialApprovalCarSegmentOTO> getAvailableFinancialApprovalCarSegmentList2(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		List<BCcFinancialApprovalCarSegmentEO> carSegmentList = resolveAvailableFinancialApprovalCarSegmentList(
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		Map<BCnCarUtilizationType, List<BCcFinancialApprovalCarSegmentEO>> carSegmentMap = carSegmentList.stream()
				.collect(Collectors.groupingBy(BCcFinancialApprovalCarSegmentEO::getCarUtilizationType));

		List<BCiAvailableFinancialApprovalCarSegmentOTO> resultList = carSegmentMap.entrySet().stream().map(aEntry -> {

			List<BCiAvailableFinancialApprovalCarSegmentOTO> childrenList = aEntry.getValue().stream().sorted(
					Comparator.comparing(BCcFinancialApprovalCarSegmentEO::getCarSegmentName)).map(e -> financialApprovalTOHelper.fillAvailableFinancialApprovalCarSegmentOTO(
					new BCcgdAvailableFinancialApprovalCarSegmentOTO(),
					e)).collect(Collectors.toList());

			return financialApprovalTOHelper.fillAvailableFinancialApprovalCarSegmentOTO(
					new BCcgdAvailableFinancialApprovalCarSegmentOTO(),
					aEntry.getKey(),
					childrenList);

		}).collect(Collectors.toList());

		return resultList;
	}

	private List<BCcFinancialApprovalCarSegmentEO> resolveAvailableFinancialApprovalCarSegmentList(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		Set<BCnCarUtilizationType> carUtilizationTypeSet;
		if (aFinancialApprovalId != null) {
			BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);
			carUtilizationTypeSet = resolveAvailableCarUtilizationTypeSet(
					financialApprovalEO.getProtocol() != null ? financialApprovalEO.getProtocol().getProtocolId() : null,
					financialApprovalEO.getProtocolRequest() != null ? financialApprovalEO.getProtocolRequest().getProtocolRequestId() : null,
					financialApprovalEO.getProfitabilityStudy() != null
							? financialApprovalEO.getProfitabilityStudy().getProfitabilityStudyId()
							: null);
		}
		else {
			carUtilizationTypeSet = resolveAvailableCarUtilizationTypeSet(
					aProtocolId,
					aProtocolRequestId,
					aProfitabilityStudyId);
		}

		List<BCcFinancialApprovalCarSegmentEO> financialApprovalCarSegmentList = financeDAO.getFinancialApprovalCarSegmentList(
				carUtilizationTypeSet,
				null);

		return financialApprovalCarSegmentList;
	}

	private Set<BCnCarUtilizationType> resolveAvailableCarUtilizationTypeSet(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId) {

		BCnFinancialApprovalTypeCarUtilizationType carUtilizationType = financialApprovalCoreService.resolveDefaultFinancialApprovalTypeCarUtilizationType(
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId);

		return carUtilizationType.getCarUtilizationTypeSet();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnFinancialApprovalBuybackType> getAvailableFinancialApprovalBuybackTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		List<BCnFinancialApprovalBuybackType> financialApprovalBuybackTypeList = resolveAvailableFinancialApprovalBuybackList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);

		return financialApprovalBuybackTypeList;
	}

	private List<BCnFinancialApprovalBuybackType> resolveAvailableFinancialApprovalBuybackList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId) {

		BCcProtocolEO protocolEO = resolveFinancialApprovalRelevantData(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				aCustomerEO -> null,
				aProtocolEO -> aProtocolEO,
				BCcProtocolRequestEO::getProtocol,
				BCcProfitabilityStudyEO::getProtocol,
				BCcFinancialApprovalEO::getProtocol);

		if (protocolEO == null) {
			return Arrays.asList(BCnFinancialApprovalBuybackType.values());
		}

		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		if (BCnProtocolBuybackType.NO_BUYBACK.equals(protocolTypeEO.getProtocolBuybackType())) {
			return List.of(BCnFinancialApprovalBuybackType.NONE);
		}
		return List.of(BCnFinancialApprovalBuybackType.BRAND, BCnFinancialApprovalBuybackType.NETWORK);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				getSessionUser(),
				null,
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public @NotNull List<BCiKeyValueOTO<String, String>> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition financialApprovalSecurityCondition = financeSecurityResolver.resolveFinancialApprovalSecurityCondition(
				getSessionUser(),
				null,
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				financialApprovalSecurityCondition.getMarketMandantCondition(),
				null);

		List<BCiKeyValueOTO<String, String>> list = availableMandantList.stream()
				.map(e -> financialApprovalTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getItemCode(),
						BCsLocalizator.getText(e.getLocalizationKey())))
				.collect(Collectors.toList());
		list.add(financialApprovalTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				BCsCommonConsts.FINANCIAL_APPROVAL_FCA_EXTERNAL_MANDANT_CODE,
				BCsCommonConsts.FINANCIAL_APPROVAL_FCA_EXTERNAL_MANDANT_CODE));
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterFinancialApprovalGroupList() {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
				null,
				null,
				BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
				null,
				null,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> availableList = financialApprovalAuthorizationGroupList.stream()
				.map(a -> financialApprovalTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						a.getFinancialApprovalAuthorizationGroupId(),
						a.getAuthorizationGroupName()))
				.collect(Collectors.toList());

		return availableList;
	}
}