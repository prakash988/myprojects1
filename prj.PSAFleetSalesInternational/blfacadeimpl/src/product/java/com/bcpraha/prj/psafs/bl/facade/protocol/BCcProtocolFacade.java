package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcDayMonthYear;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidatorResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.opportunity.BCiOpportunityTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCiProfitabilityStudyTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.report.BCiProtocolCarModelOverlappingReportService;
import com.bcpraha.prj.psafs.bl.facade.protocol.report.BCiProtocolOverlappingFixResultReportService;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolResponsibleUserGroupResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolResponsibleUserGroups;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolStateResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolBusinessRuleMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolCarModelOverlappingReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolCarModelOverlappingReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolOverlappingFixReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBusinessRuleMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolPaymentTermOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPaymentTermOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolPaymentTermOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCnProtocolModificationStep;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCcgdProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCcgdProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCigdProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCcgdProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCcgdProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCiProtocolValidityDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRolePropertiesEO;

/**
 * <p>
 * Title: {@link BCcProtocolFacade}
 * </p>
 * <p>
 * Description: protocol facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 4:51 PM
 */
@Service
public class BCcProtocolFacade extends BCcCommonFacade implements BCiProtocolFacade {

	private static final String PROTOCOL_ID_PARAM_NAME = "aProtocolId";
	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";

	private static final List<BCnProtocolState> AVAILABLE_FILTER_PROTOCOL_STATE_LIST = List.of(
			BCnProtocolState.IN_PROCESS,
			BCnProtocolState.WAITING_FOR_FINANCE,
			BCnProtocolState.APPROVED_BY_FINANCE,
			BCnProtocolState.DENIED_BY_FINANCE,
			BCnProtocolState.RELEASED,
			BCnProtocolState.ACTIVE,
			BCnProtocolState.EXPIRED,
			BCnProtocolState.REFUSED,
			BCnProtocolState.CANCELED);

	private static final Set<BCnSalesAreaType> PROTOCOL_SALES_AREA_TYPE_SET = Set.of(
			BCnSalesAreaType.ZONE_MANAGER,
			BCnSalesAreaType.F2M);

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiBonusSecurityResolver bonusSecurityResolver;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCcProtocolTOHelper protocolTOHelper;

	@Autowired
	private BCcProtocolRequestTOHelper protocolRequestTOHelper;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiOpportunityTOResolver opportunityTOResolver;

	@Autowired
	private BCiProfitabilityStudyTOResolver profitabilityStudyTOResolver;

	@Autowired
	private BCiFinancialApprovalTOResolver financialApprovalTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiExternalSystemTOResolver externalSystemTOResolver;

	@Autowired
	private BCcProtocolStateResolver protocolStateResolver;

	@Autowired
	private BCcProtocolResponsibleUserGroupResolver responsibleUserGroupResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolOverlappingFixResultReportService protocolOverlappingFixResultReportService;

	@Autowired
	private BCiProtocolCarModelOverlappingReportService protocolCarModelOverlappingReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiProtocolBrowseViewOTO getProtocolBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null, /* we don't need to limit the mandant(s) here */
				null,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolSecurityCondition.getMarketMandantCondition();

		List<BCiProtocolItemOTO> protocolItemList = protocolDAO.getProtocolItemList(
				marketMandantCondition,
				aCustomerId,
				protocolSecurityCondition.getIsConfidential(),
				protocolSecurityCondition.getDealerIdList(),
				protocolSecurityCondition.getProtocolStateList(),
				protocolSecurityCondition.getProtocolFinancingTypeList(),
				protocolSecurityCondition.getProtocolLeaserTypeCollection(),
				aDataFilter);

		Long protocolCount = -1L;
		if (aCustomerId != null) {
			protocolCount = protocolDAO.getProtocolItemCount(
					marketMandantCondition,
					aCustomerId,
					protocolSecurityCondition.getIsConfidential(),
					protocolSecurityCondition.getDealerIdList(),
					protocolSecurityCondition.getProtocolStateList(),
					protocolSecurityCondition.getProtocolFinancingTypeList(),
					protocolSecurityCondition.getProtocolLeaserTypeCollection(),
					aDataFilter);
		}

		List<String> protocolCreationProblemList = new ArrayList<>();
		BCnPermissionLevel protocolCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				e -> {
					BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus customerMandatoryFieldsStatus = customerSecurityResolver.resolveCustomerMandatoryFieldsStatus(
							sessionUser,
							aCustomerId,
							true);

					protocolTOResolver.appendProtocolCreationProblems(customerMandatoryFieldsStatus, protocolCreationProblemList);

					return customerMandatoryFieldsStatus.isValid();
				});
		List<String> customerProtocolMassCreationProblemList = new ArrayList<>();
		BCnPermissionLevel customerProtocolMassCreationPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationForCustomerCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				e -> {
					BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus customerMandatoryFieldsStatus = customerSecurityResolver.resolveCustomerMandatoryFieldsStatus(
							sessionUser,
							aCustomerId,
							true);

					protocolTOResolver.appendProtocolCreationProblems(customerMandatoryFieldsStatus, customerProtocolMassCreationProblemList);

					return customerMandatoryFieldsStatus.isValid();
				});
		BCnPermissionLevel protocolSolicitationCreationPermissionLevel = BCsCommonConsts.IS_MANUAL_SOLICITATION_CREATION_ENABLED
				? protocolSecurityResolver.resolveProtocolSolicitationCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				null,
				null)
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolListExportPermissionLevel = protocolSecurityResolver.resolveProtocolListExportPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel protocolCarModelOverlappingReportGenerationPermissionLevel = protocolSecurityResolver.resolveProtocolCarModelOverlappingReportGenerationPermissionLevel(
				sessionUser);

		BCiProtocolBrowseViewOTO protocolBrowseViewOTO = protocolTOHelper.fillProtocolBrowseViewOTO(
				new BCcgdProtocolBrowseViewOTO(),
				protocolItemList,
				protocolCount,
				protocolCreationProblemList,
				protocolCreationPermissionLevel,
				customerProtocolMassCreationProblemList,
				customerProtocolMassCreationPermissionLevel,
				protocolSolicitationCreationPermissionLevel,
				protocolListExportPermissionLevel,
				protocolCarModelOverlappingReportGenerationPermissionLevel);

		return protocolBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public Long getProtocolBrowseTotalCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null,
				null,
				false);

		Long itemCount = protocolDAO.getProtocolItemCount(
				protocolSecurityCondition.getMarketMandantCondition(),
				aCustomerId,
				protocolSecurityCondition.getIsConfidential(),
				protocolSecurityCondition.getDealerIdList(),
				protocolSecurityCondition.getProtocolStateList(),
				protocolSecurityCondition.getProtocolFinancingTypeList(),
				protocolSecurityCondition.getProtocolLeaserTypeCollection(),
				aDataFilter);

		return itemCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolGridConfiguration(
			BCcDataId aCustomerId,
			BCnProtocolGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			BCcDataId aOwnerUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRoleGroup currentUserRoleGroup = sessionUser.getCurrentUserRoleGroup();
		if (BCnUserRoleGroup.DEALER.equals(currentUserRoleGroup)) {
			BCiGridConfigSortOTO defaultGridConfigSortOTO = protocolTOHelper.fillGridConfigSortOTO(
					new BCcgdGridConfigSortOTO(),
					BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_UNTIL,
					BCnSortType.DESC);
			modifyGridConfiguration(aGridConfigurationOTO, defaultGridConfigSortOTO);
		}

		modifyProtocolGridFilter(
				aGridConfigurationOTO.getSimpleCriteria(),
				aViewType,
				aCustomerCareUserRole,
				aProtocolState,
				aResponsibleUserGroup,
				aOwnerUserId);

		Set<String> excludedFieldNameSet = createProtocolGridExcludedFieldNameSet(sessionUser, aCustomerId, aViewType);
		Set<String> hiddenFieldNameSet = createProtocolGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, hiddenFieldNameSet);

		return aGridConfigurationOTO;
	}

	private Set<String> createProtocolGridExcludedFieldNameSet(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnProtocolGridViewType aViewType) {

		BCnPermissionLevel customerRrdiNumberFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberFieldPermissionLevel(
				aSessionUser,
				aCustomerId);
		BCnPermissionLevel profitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolAccountingFieldsViewingPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingFieldsViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolFinancingTypeFieldViewingPermissionLevel = protocolSecurityResolver.resolveProtocolFinancingTypeFieldViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolPaymentTermFieldsViewingPermissionLevel = protocolSecurityResolver.resolveProtocolPaymentTermFieldsViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolCarCountFieldsViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCarCountFieldsViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolCommentFieldViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCommentFieldViewingPermissionLevel(
				aSessionUser);

		Set<String> fields = new HashSet<>();

		if (!aSessionUser.isCurrentMarketInternational()) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PARENT_CUSTOMER_NAME);
		}
		if (!BCnProtocolGridViewType.PROTOCOL_OVERVIEW.equals(aViewType)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OPEN_PROTOCOL_STATE);
		}

		if (BCnPermissionLevel.HIDDEN.equals(customerRrdiNumberFieldPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_RRDI_NUMBER);
		}
		if (BCnPermissionLevel.HIDDEN.equals(profitabilityStudyDataViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_PROFITABILITY_STUDY_STATE);
		}
		if (BCnPermissionLevel.HIDDEN.equals(protocolAccountingFieldsViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_CODE);
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_USAGE_TYPE);
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CASH_CCB_CODE);
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.LEASER_CCB_CODE);
		}
		if (BCnPermissionLevel.HIDDEN.equals(protocolFinancingTypeFieldViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_FINANCING_TYPE);
		}
		if (BCnPermissionLevel.HIDDEN.equals(protocolPaymentTermFieldsViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME);
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS);
		}
		if (BCnPermissionLevel.HIDDEN.equals(protocolCarCountFieldsViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_CAR_COUNT);
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TARGET_CAR_COUNT);
		}
		if (BCnPermissionLevel.HIDDEN.equals(protocolCommentFieldViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.COMMENT);
		}

		return fields;
	}

	private Set<String> createProtocolGridHiddenFieldNameSet(
			BCiSessionUser aSessionUser) {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CUSTOMER_RRDI_NUMBER,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROMO_CODE_NAMES,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_CODE,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.TCO_USAGE_TYPE,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CASH_CCB_CODE,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.LEASER_CCB_CODE,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE_CHANGED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CREATED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_DEALERS,
						BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_LEASERS)
				.collect(Collectors.toSet());

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.MANDANT);

		return fields;
	}

	private void modifyProtocolGridFilter(
			BCiAbstractFilterNode aGridFilter,
			BCnProtocolGridViewType aViewType,
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			BCcDataId aOwnerUserId) {

		if (!BCnProtocolGridViewType.PROTOCOL_OVERVIEW.equals(aViewType)) {
			return;
		}

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		logicalNode.getChildList().add(BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OPEN_PROTOCOL_STATE,
				BCnComparisonOperator.EQUALS,
				Boolean.TRUE));

		if (aCustomerCareUserRole != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_AREA_TYPE,
					BCnComparisonOperator.EQUALS,
					aCustomerCareUserRole.getOwnerAreaType()));
		}
		if (aProtocolState != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.PROTOCOL_STATE,
					BCnComparisonOperator.EQUALS,
					aProtocolState));
		}
		if (aResponsibleUserGroup != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.RESPONSIBLE_USER_GROUP,
					BCnComparisonOperator.EQUALS,
					aResponsibleUserGroup));
		}
		if (aOwnerUserId != null) {
			String ownerUserName = resolveFilterUserName(aOwnerUserId);

			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.OWNER_USER_NAME,
					BCnComparisonOperator.EQUALS,
					ownerUserName));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getProtocolBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolBrowseExport(
			BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null, /* we don't need to limit the mandant(s) here */
				null,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolSecurityCondition.getMarketMandantCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolItemList(
						marketMandantCondition,
						aCustomerId,
						protocolSecurityCondition.getIsConfidential(),
						protocolSecurityCondition.getDealerIdList(),
						protocolSecurityCondition.getProtocolStateList(),
						protocolSecurityCondition.getProtocolFinancingTypeList(),
						protocolSecurityCondition.getProtocolLeaserTypeCollection(),
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_OVERVIEW)
	public BCiProtocolOverviewOTO getProtocolOverview(
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCcDataId aOwnerUserId,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole userRole = sessionUser.getCurrentUserRole();
		BCnCustomerCareUserRole defaultCustomerCareUserRole = BCnCustomerCareUserRole.resolveCustomerCareUserRole(userRole);

		BCnCustomerCareUserRole customerCareUserRole;
		BCcUserEO userEO;
		boolean isSalesAreaManager =
				BCnCustomerCareUserRole.ZM.equals(defaultCustomerCareUserRole) || BCnCustomerCareUserRole.F2M.equals(defaultCustomerCareUserRole);
		if (aUseDefault) {
			if (defaultCustomerCareUserRole != null) {
				customerCareUserRole = defaultCustomerCareUserRole;
				userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			}
			else {
				customerCareUserRole = BCnCustomerCareUserRole.KAM;
				userEO = null;
			}
		}
		else {
			if (aCustomerCareUserRole == null) {
				throw new IllegalArgumentException("Custome user roler care type is mandatory");
			}

			customerCareUserRole = aCustomerCareUserRole;
			if (isSalesAreaManager && !BCsObjectUtils.objectsEqual(defaultCustomerCareUserRole, customerCareUserRole)) {
				throw new IllegalArgumentException("Invalid user role!");
			}
			if (aOwnerUserId != null) {
				userEO = systemDAO.getUser(aOwnerUserId, LockMode.NONE);
				boolean userRoleFound = systemTOResolver.resolveUserRoleExists(
						sessionUser.getCurrentMarketId(),
						userEO,
						List.of(customerCareUserRole.getUserRole()));

				if (!userRoleFound) {
					throw new IllegalArgumentException("The select \"owner\" does not have the correct user role!");
				}
			}
			else {
				userEO = null;
			}
		}

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null,
				null,
				false);
		BCnOwnerAreaType ownerAreaType = customerCareUserRole.getOwnerAreaType();

		List<BCiProtocolOverviewItemOTO> protocolOverviewStateList = resolveProtocolOverviewStateList(
				protocolSecurityCondition.getMarketMandantCondition(),
				protocolSecurityCondition.getIsConfidential(),
				userEO,
				ownerAreaType,
				List.of(
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));
		List<BCiProtocolOverviewItemOTO> protocolOverviewResponsibleUserGroupList = resolveProtocolRequestOverviewResponsibleUserGroupList(
				protocolSecurityCondition.getMarketMandantCondition(),
				protocolSecurityCondition.getIsConfidential(),
				userEO,
				ownerAreaType,
				List.of(
						BCnProtocolResponsibleUserGroup.OWNER,
						BCnProtocolResponsibleUserGroup.MANAGER,
						BCnProtocolResponsibleUserGroup.BACK_OFFICER));

		BCiKeyValueOTO<BCcDataId, String> ownerUserOTO = protocolRequestTOHelper.createUserOTO(userEO);
		if (ownerUserOTO == null) {
			ownerUserOTO = protocolRequestTOHelper.createAllItemKeyValueOTO();
		}

		BCnPermissionLevel customerCareUserRoleFilterModificationPermissionLevel =
				isSalesAreaManager
						? BCnPermissionLevel.DISABLED
						: BCnPermissionLevel.ENABLED;
		BCnPermissionLevel protocolListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
				sessionUser,
				null);

		BCiProtocolOverviewOTO protocolOverviewOTO = protocolTOHelper.fillProtocolOverviewOTO(
				new BCcgdProtocolOverviewOTO(),
				customerCareUserRole,
				ownerUserOTO,
				protocolOverviewStateList,
				protocolOverviewResponsibleUserGroupList,
				customerCareUserRoleFilterModificationPermissionLevel,
				protocolListViewingPermissionLevel);

		return protocolOverviewOTO;
	}

	private List<BCiProtocolOverviewItemOTO> resolveProtocolOverviewStateList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcUserEO aUserEO,
			BCnOwnerAreaType aOwnerAreaType,
			List<BCnProtocolState> aProtocolStateList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Map<BCnProtocolState, Integer> protocolStateMap = protocolDAO.getProtocolStateMap(
				aMarketMandantCondition,
				aIsConfidential,
				aUserEO != null ? aUserEO.getUserId() : null,
				aOwnerAreaType,
				aProtocolStateList,
				true);

		List<BCiProtocolOverviewItemOTO> protocolOverviewList = aProtocolStateList.stream().map(e -> protocolTOHelper.fillProtocolOverviewItemOTO(
						new BCcgdProtocolOverviewItemOTO(),
						e,
						null,
						protocolStateMap.getOrDefault(e, 0)))
				.collect(Collectors.toList());

		return protocolOverviewList;
	}

	private List<BCiProtocolOverviewItemOTO> resolveProtocolRequestOverviewResponsibleUserGroupList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcUserEO aUserEO,
			BCnOwnerAreaType aOwnerAreaType,
			List<BCnProtocolResponsibleUserGroup> aProtocolResponsibleUserGroupList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Map<BCnProtocolResponsibleUserGroup, Integer> protocolResponsibleUserGroupMap = protocolDAO.getProtocolResponsibleUserGroupMap(
				aMarketMandantCondition,
				aIsConfidential,
				aUserEO != null ? aUserEO.getUserId() : null,
				aOwnerAreaType,
				true,
				aProtocolResponsibleUserGroupList);

		List<BCiProtocolOverviewItemOTO> protocolOverviewList = aProtocolResponsibleUserGroupList.stream().map(e -> protocolTOHelper.fillProtocolOverviewItemOTO(
						new BCcgdProtocolOverviewItemOTO(),
						null,
						e,
						protocolResponsibleUserGroupMap.getOrDefault(e, 0)))
				.collect(Collectors.toList());

		return protocolOverviewList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findProtocolOverviewUsers(
			BCnCustomerCareUserRole aCustomerCareUserRole,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		Boolean isResponsibleKamUser;
		Boolean isResponsibleZoneManager;
		Boolean isResponsibleF2mManager;

		if (BCnCustomerCareUserRole.KAM.equals(aCustomerCareUserRole)) {
			isResponsibleKamUser = true;
			isResponsibleZoneManager = null;
			isResponsibleF2mManager = null;
		}
		else if (BCnCustomerCareUserRole.ZM.equals(aCustomerCareUserRole)) {
			isResponsibleKamUser = null;
			isResponsibleZoneManager = true;
			isResponsibleF2mManager = null;
		}
		else if (BCnCustomerCareUserRole.F2M.equals(aCustomerCareUserRole)) {
			isResponsibleKamUser = null;
			isResponsibleZoneManager = false;
			isResponsibleF2mManager = true;
		}
		else {
			throw new IllegalStateException("Unsupported care type [" + aCustomerCareUserRole + "]");
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMarketId(),
				null,
				null,
				null,
				List.of(aCustomerCareUserRole.getUserRole()),
				true,
				isResponsibleKamUser,
				isResponsibleZoneManager,
				isResponsibleF2mManager,
				aSearchPattern);

		userList.add(0, protocolTOHelper.createAllItemKeyValueOTO());
		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDetailOTO getProtocolDetail(BCcDataId aProtocolId, BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		String mainCustomerPersonName = customerTOResolver.resolveMainCustomerPersonName(customerEO.getCustomerId());
		BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
		BCcUserEO ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMarketFieldPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMandantFieldPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel customerPhoneFieldPermissionLevel = protocolSecurityResolver.resolveCustomerPhoneFieldPermissionLevel(sessionUser);
		BCnPermissionLevel mainCustomerPersonNamePermissionLevel = protocolSecurityResolver.resolveMainCustomerPersonNamePermissionLevel(
				sessionUser);
		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());

		BCnPermissionLevel protocolStateModificationPermissionLevel = protocolSecurityResolver.resolveProtocolStateModificationPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolDeletionPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolBaseDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolBaseDataViewingPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolDiscountDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolDiscountDataViewingPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolDealerAccessDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolDealerAccessDataViewingPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolLeaserDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolLeaserDataViewingPermissionLevel(
				sessionUser,
				aProtocolId);

		BCnPermissionLevel protocolProtocolHistoryListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolHistoryListViewingPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolBonusPaymentListViewingPermissionLevel = bonusSecurityResolver.resolveBonusPaymentListViewingPermissionLevel(
				sessionUser,
				null,
				aProtocolId,
				null);

		List<BCiProtocolRequestViewDescriptorOTO> protocolRequestList = resolveProtocolRequestList(
				sessionUser,
				protocolEO,
				aProtocolRequestId);
		List<BCiMessageOTO> messageList = resolveProtocolDetailMessageList(sessionUser, protocolEO);
		BCiExternalSystemDataExportStatisticsOTO externalSystemDataExportStatisticsOTO =
				externalSystemTOResolver.resolveExternalSystemDataExportStatistics(sessionUser, protocolEO);

		BCiProtocolDetailOTO protocolDetailOTO = protocolTOHelper.fillProtocolDetailOTO(
				new BCcgdProtocolDetailOTO(),
				protocolEO,
				mainCustomerPersonName,
				ownerUserEO,
				protocolRequestList,
				messageList,
				externalSystemDataExportStatisticsOTO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				customerPhoneFieldPermissionLevel,
				mainCustomerPersonNamePermissionLevel,
				customerViewingPermissionLevel,
				protocolStateModificationPermissionLevel,
				protocolDeletionPermissionLevel,
				protocolBaseDataViewingPermissionLevel,
				protocolDiscountDataViewingPermissionLevel,
				protocolDealerAccessDataViewingPermissionLevel,
				protocolLeaserDataViewingPermissionLevel,
				protocolProtocolHistoryListViewingPermissionLevel,
				protocolBonusPaymentListViewingPermissionLevel);

		return protocolDetailOTO;
	}

	private boolean resolveIsProtocolBaseConditionInconsistent(BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO) {

		BCcProtocolBaseConditionEO protocolBaseCondition = aProtocolEO.getProtocolBaseCondition();

		BCcDateRange protocolBaseConditionValidityDateRange = BCcDateRange.of(
				protocolBaseCondition.getValidSince(),
				protocolBaseCondition.getValidUntil());

		if (aProtocolEO.getProtocolState().isOpen()
				&& !aProtocolEO.getProtocolState().isReleased()
				&& !BCsCommonUtils.resolveIsInDateRange(protocolBaseConditionValidityDateRange, aProtocolEO.getValidSince())) {

			BCnPermissionLevel protocolBaseDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseDataModificationPermissionLevel(
					aSessionUser,
					aProtocolEO.getProtocolId());

			if (BCnPermissionLevel.ENABLED.equals(protocolBaseDataModificationPermissionLevel)) {
				return true;
			}
		}

		return false;
	}

	private List<BCiMessageOTO> resolveProtocolDetailMessageList(BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO) {

		List<BCiMessageOTO> messageList = new ArrayList<>();

		boolean isProtocolBaseConditionInconsistent = resolveIsProtocolBaseConditionInconsistent(aSessionUser, aProtocolEO);

		if (isProtocolBaseConditionInconsistent) {
			BCcProtocolBaseConditionEO protocolBaseCondition = aProtocolEO.getProtocolBaseCondition();

			BCiMessageOTO messageOTO = protocolTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLBASECONDITIONINVALIDVALIDITYRANGE,
							BCsCommonUtils.formatShortDate(
									protocolBaseCondition.getValidSince(),
									aSessionUser.getCurrentTimeZone(),
									aSessionUser.getCurrentFormattingLocale()),
							BCsCommonUtils.formatShortDate(
									protocolBaseCondition.getValidUntil(),
									aSessionUser.getCurrentTimeZone(),
									aSessionUser.getCurrentFormattingLocale())));

			messageList.add(messageOTO);
		}

		return messageList;
	}

	private List<BCiProtocolRequestViewDescriptorOTO> resolveProtocolRequestList(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcDataId aIncludedProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Collection<BCcProtocolRequestEO> protocolRequestCollection = protocolDAO.getProtocolRequestList(
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				BCnProtocolRequestState.getOpenStateSet(),
				null,
				null,
				null,
				null);

		if (aIncludedProtocolRequestId != null) {
			BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aIncludedProtocolRequestId, LockMode.NONE);
			protocolRequestCollection = new HashSet<>(protocolRequestCollection);
			protocolRequestCollection.add(protocolRequestEO);
		}

		Map<BCnProtocolRequestType, Map<BCcDayMonthYear, Boolean>> protocolRequestTitleExtendedMap = protocolRequestCollection.stream()
				.filter(e -> {
					BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(
							aSessionUser,
							e.getProtocolRequestId());
					return BCnPermissionLevel.ENABLED.equals(permissionLevel);
				})
				.collect(Collectors.groupingBy(
						BCcProtocolRequestEO::getProtocolRequestType,
						Collectors.groupingBy(
								aProtocolRequestEO ->
										BCsDateTimeUtils.createDayMonthYearOfDate(
												aProtocolRequestEO.getCreatedAt(),
												BCsLocaleContextHolder.getTimeZone(),
												BCsLocaleContextHolder.getLocale()),
								Collectors.collectingAndThen(
										Collectors.toList(),
										list -> list.size() == 1))));

		List<BCiProtocolRequestViewDescriptorOTO> protocolRequestDescriptorList = protocolRequestCollection.stream()
				.filter(e -> {
					BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(
							aSessionUser,
							e.getProtocolRequestId());
					return BCnPermissionLevel.ENABLED.equals(permissionLevel);
				})
				.sorted(Comparator.comparing(BCcProtocolRequestEO::getCreatedAt))
				.map(aProtocolRequestEO -> {
					BCcDayMonthYear dayMonthYearOfDate = BCsDateTimeUtils.createDayMonthYearOfDate(
							aProtocolRequestEO.getCreatedAt(),
							BCsLocaleContextHolder.getTimeZone(),
							BCsLocaleContextHolder.getLocale());

					return protocolRequestTOHelper.fillProtocolRequestViewDescriptorOTO(
							new BCcgdProtocolRequestViewDescriptorOTO(),
							aProtocolRequestEO,
							protocolRequestTitleExtendedMap.get(aProtocolRequestEO.getProtocolRequestType()).get(dayMonthYearOfDate));
				})
				.collect(Collectors.toList());

		return protocolRequestDescriptorList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolDetailOTO getProtocolDetailForNew(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCnPermissionLevel protocolCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				e -> customerSecurityResolver.resolveAllCustomerMandatoryFieldsFilled(sessionUser, e, true));

		if (!BCnPermissionLevel.ENABLED.equals(protocolCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new protocol!");
		}

		String mainCustomerPersonName = customerTOResolver.resolveMainCustomerPersonName(customerEO.getCustomerId());
		String ownerInfo = customerTOResolver.resolveOwnerInfo(customerEO, true, true);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerPhoneFieldPermissionLevel = protocolSecurityResolver.resolveCustomerPhoneFieldPermissionLevel(sessionUser);
		BCnPermissionLevel mainCustomerPersonNamePermissionLevel = protocolSecurityResolver.resolveMainCustomerPersonNamePermissionLevel(
				sessionUser);
		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());

		BCiProtocolDetailOTO protocolDetailOTO = protocolTOHelper.fillProtocolDetailOTOForNew(
				new BCcgdProtocolDetailOTO(),
				customerEO,
				mainCustomerPersonName,
				ownerInfo,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				customerPhoneFieldPermissionLevel,
				mainCustomerPersonNamePermissionLevel,
				customerViewingPermissionLevel);

		return protocolDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCreationResultOTO createProtocol(BCiNewProtocolITO aNewProtocolITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerId = aNewProtocolITO.getCustomerId();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aNewProtocolITO.getMandantId());

		BCnPermissionLevel protocolCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCreationPermissionLevel(
				sessionUser,
				customerId,
				e -> customerSecurityResolver.resolveAllCustomerMandatoryFieldsFilled(sessionUser, e, true));

		if (!BCnPermissionLevel.ENABLED.equals(protocolCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new protocol!");
		}

		/* Data context validation */
		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				customerId,
				null,
				true);
		BCiMarketMandantCondition marketMandantCondition = protocolSecurityCondition.getMarketMandantCondition();

		validateMarket(marketMandantCondition, customerEO.getMarket());
		validateMarketMandant(marketMandantCondition, marketMandantEO);

		BCcProtocolEO newProtocolEO = new BCcProtocolEO();
		newProtocolEO.setOriginType(BCnDataOriginType.APPLICATION);
		newProtocolEO.setConfidential(false);
		newProtocolEO.setCurrentProfitabilityStudy(null);
		newProtocolEO.setCustomer(customerEO);

		updateProtocolData(sessionUser, protocolSecurityCondition, newProtocolEO, marketMandantEO, aNewProtocolITO, new ArrayList<>());

		BCcDataId protocolId = newProtocolEO.getProtocolId();

		/* Generation of the protocol car models (discount) */

		BCnPermissionLevel protocolDiscountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolDiscountDataModificationPermissionLevel(
				sessionUser,
				protocolId);

		BCcDataId transactionId;
		BCnProtocolModificationStep nextStep;

		if (BCnPermissionLevel.ENABLED.equals(protocolDiscountModificationPermissionLevel)) {
			BCcTransactionEO transactionEO = createTransaction(sessionUser, BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST, null, protocolId);

			transactionId = transactionEO.getTransactionId();
			nextStep = BCnProtocolModificationStep.PROTOCOL_DISCOUNT_MODIFICATION;

			getDaoManager().getProtocolDAO().flush();

			protocolCoreService.initializeProtocolCarModelTransaction(protocolId, transactionId, true);
		}
		else {
			transactionId = null;
			nextStep = BCnProtocolModificationStep.NONE;
		}

		BCiProtocolCreationResultOTO protocolCreationResultOTO = protocolTOHelper.fillProtocolCreationResultOTO(
				new BCcgdProtocolCreationResultOTO(),
				protocolId,
				transactionId,
				nextStep);

		return protocolCreationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL, paramName = PROTOCOL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = PROTOCOL_ID_PARAM_NAME)
	public void deleteProtocol(BCcDataId aProtocolId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		protocolCoreService.deleteProtocolPendingTransactions(aProtocolId);

		protocolEO.setChangeTimestamp(aChangeTimestamp);
		protocolDAO.deleteProtocol(protocolEO);

		protocolCoreService.updateCustomerProtocols(modificationContext, customerEO.getCustomerId(), false);
		customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT, paramName = PROTOCOL_ID_PARAM_NAME)
	public void scheduleExternalSystemProtocolDataExport(BCcDataId aProtocolId) {
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_FORCED_UPDATE,
				aProtocolId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_BASE_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolBaseDataOTO getProtocolBaseData(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCiAreaAssigmentOTO protocolOwnerAreaOTO = resolveProtocolOwnerArea(protocolEO);
		List<BCiProtocolBenefitOTO> protocolBenefitList = resolveProtocolBenefitList(protocolEO);
		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = customerTOResolver.resolveCurrentCustomerPaymentTerm(protocolEO.getCustomer());
		BCigdProtocolPaymentTermOTO protocolPaymentTermOTO = protocolTOHelper.fillProtocolPaymentTermOTO(
				new BCcgdProtocolPaymentTermOTO(),
				currentCustomerPaymentTermEO);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMarketFieldPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMandantFieldPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolOwnerAreaFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel protocolFinancingTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolFinancingTypeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidSinceFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidUntilFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel protocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolTypeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel promoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeDeletionPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel responsibleUserGroupFieldPermissionLevel = protocolSecurityResolver.resolveProtocolResponsibleUserGroupFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel tcoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTcoCodeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCcbCodeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel sentToCustomerFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsSentToCustomerFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel signedFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsSignedFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel commentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCommentFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel internalCommentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolInternalCommentFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel confidentialFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsConfidentialFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);
		BCnPermissionLevel protocolBenefitListFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBenefitListFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				null);

		BCnPermissionLevel protocolRequestCreationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCreationPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolCancellationRequestCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCancellationRequestCreationPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolBaseDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolBaseDataModificationPermissionLevel(
				sessionUser,
				aProtocolId);

		boolean forceValidationRequired = resolveIsProtocolBaseConditionInconsistent(sessionUser, protocolEO);

		Date minimalValidSince = resolveProtocolMinimalValidSince(protocolEO, protocolEO.getProtocolState());
		Date maximalValidSince = resolveProtocolMaximalValidSince(protocolEO, protocolEO.getProtocolState());

		BCcProtocolResponsibleUserGroups availableResponsibleUserRoles = resolveAvailableResponsibleUserGroups(
				protocolEO.getCustomer(),
				protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				protocolEO.getProtocolState());
		List<BCnProtocolResponsibleUserGroup> availableResponsibleUserGroupList = availableResponsibleUserRoles.getAvailableResponsibleUserGroupList();

		BCiOpportunityDataOTO opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForProtocol(protocolEO);

		BCiProtocolBaseDataOTO protocolBaseDataOTO = protocolTOHelper.fillProtocolBaseDataOTO(
				new BCcgdProtocolBaseDataOTO(),
				protocolEO,
				protocolOwnerAreaOTO,
				protocolBenefitList,
				protocolPaymentTermOTO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolOwnerAreaFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				protocolTypeFieldPermissionLevel,
				promoCodeFieldPermissionLevel,
				promoCodeDeletionPermissionLevel,
				protocolStateFieldPermissionLevel,
				responsibleUserGroupFieldPermissionLevel,
				protocolFinancingTypeFieldPermissionLevel,
				resolveEffectiveProtocolAccountingFieldPermissionLevel(tcoCodeFieldPermissionLevel, protocolEO.getMandant()),
				resolveEffectiveCcbCodeFieldPermissionLevel(
						ccbCodeFieldPermissionLevel,
						protocolEO.getProtocolBaseCondition(),
						protocolEO.getMandant(),
						BCnProtocolBaseConditionCcbType.CASH),
				resolveEffectiveCcbCodeFieldPermissionLevel(
						ccbCodeFieldPermissionLevel,
						protocolEO.getProtocolBaseCondition(),
						protocolEO.getMandant(),
						BCnProtocolBaseConditionCcbType.LEASER),
				sentToCustomerFieldPermissionLevel,
				signedFieldPermissionLevel,
				commentFieldPermissionLevel,
				internalCommentFieldPermissionLevel,
				resolveEffectiveIsConfidentialFieldPermissionLevel(confidentialFieldPermissionLevel, protocolEO.getProtocolBaseCondition()),
				protocolBenefitListFieldPermissionLevel,
				protocolRequestCreationPermissionLevel,
				protocolCancellationRequestCreationPermissionLevel,
				protocolBaseDataModificationPermissionLevel,
				forceValidationRequired,
				minimalValidSince,
				maximalValidSince,
				availableResponsibleUserGroupList,
				opportunityDataOTO);

		return protocolBaseDataOTO;
	}

	private List<BCiProtocolBenefitOTO> resolveProtocolBenefitList(BCcProtocolEO aProtocolEO) {

		List<BCiProtocolBenefitOTO> protocolBenefitList = aProtocolEO.getProtocolBenefitCollection().stream()
				.map(e -> protocolTOHelper.fillProtocolBenefitOTO(new BCcgdProtocolBenefitOTO(), e))
				.collect(Collectors.toList());

		return protocolBenefitList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolBaseDataOTO getProtocolBaseDataForNew(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnPermissionLevel protocolCreationPermissionLevel = protocolSecurityResolver.resolveProtocolCreationPermissionLevel(
				sessionUser,
				aCustomerId,
				e -> customerSecurityResolver.resolveAllCustomerMandatoryFieldsFilled(sessionUser, e, true));

		if (!BCnPermissionLevel.ENABLED.equals(protocolCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new protocol!");
		}

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				null,
				true);

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketEO marketEO = customerEO.getMarket();
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, protocolSecurityCondition.getMarketMandantCondition(), marketEO);

		BCiAreaAssigmentOTO protocolOwnerAreaOTO = resolveDefaultProtocolOwnerArea(sessionUser, customerEO, mandantEO);
		BCnProtocolFinancingType financingType = protocolCoreService.resolveProtocolFinancingType(null);

		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = customerTOResolver.resolveCurrentCustomerPaymentTerm(customerEO);
		BCiProtocolPaymentTermOTO protocolPaymentTermOTO = protocolTOHelper.fillProtocolPaymentTermOTO(
				new BCcgdProtocolPaymentTermOTO(),
				currentCustomerPaymentTermEO);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolveProtocolMandantFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel protocolOwnerAreaFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidSinceFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidUntilFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel protocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolTypeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel promoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeDeletionPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel responsibleUserGroupFieldPermissionLevel = protocolSecurityResolver.resolveProtocolResponsibleUserGroupFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel sentToCustomerFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsSentToCustomerFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel financingTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolFinancingTypeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel tcoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTcoCodeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCcbCodeFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel signedFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsSignedFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel commentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCommentFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel internalCommentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolInternalCommentFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel protocolIsConfidentialFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsConfidentialFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel protocolBenefitListFieldPermissionLevel = protocolSecurityResolver.resolveProtocolBenefitListFieldPermissionLevel(
				sessionUser,
				null,
				aCustomerId);

		BCnPermissionLevel protocolRequestCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolBaseDataModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel protocolCancellationRequestCreationPermissionLevel = BCnPermissionLevel.HIDDEN;

		Date minimalValidSince = resolveProtocolMinimalValidSince(null, null);
		Date maximalValidSince = resolveProtocolMaximalValidSince(null, null);

		BCiOpportunityDataOTO opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForNewProtocol(customerEO, null);

		BCiProtocolBaseDataOTO protocolBaseDataOTO = protocolTOHelper.fillProtocolBaseDataOTOForNew(
				new BCcgdProtocolBaseDataOTO(),
				customerEO,
				mandantEO,
				protocolOwnerAreaOTO,
				financingType,
				protocolPaymentTermOTO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				protocolOwnerAreaFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				protocolTypeFieldPermissionLevel,
				promoCodeFieldPermissionLevel,
				promoCodeDeletionPermissionLevel,
				protocolStateFieldPermissionLevel,
				responsibleUserGroupFieldPermissionLevel,
				financingTypeFieldPermissionLevel,
				resolveEffectiveProtocolAccountingFieldPermissionLevel(tcoCodeFieldPermissionLevel, mandantEO),
				resolveEffectiveCcbCodeFieldPermissionLevel(ccbCodeFieldPermissionLevel, null, mandantEO, BCnProtocolBaseConditionCcbType.CASH),
				resolveEffectiveCcbCodeFieldPermissionLevel(ccbCodeFieldPermissionLevel, null, mandantEO, BCnProtocolBaseConditionCcbType.LEASER),
				sentToCustomerFieldPermissionLevel,
				signedFieldPermissionLevel,
				commentFieldPermissionLevel,
				internalCommentFieldPermissionLevel,
				resolveEffectiveIsConfidentialFieldPermissionLevel(protocolIsConfidentialFieldPermissionLevel, null),
				protocolBenefitListFieldPermissionLevel,
				protocolRequestCreationPermissionLevel,
				protocolCancellationRequestCreationPermissionLevel,
				protocolBaseDataModificationPermissionLevel,
				minimalValidSince,
				maximalValidSince,
				Collections.emptyList(),
				opportunityDataOTO);

		return protocolBaseDataOTO;
	}

	private BCiAreaAssigmentOTO resolveProtocolOwnerArea(BCcProtocolEO aProtocolEO) {

		BCcKamDistrictEO kamDistrictEO = aProtocolEO.getKamDistrict();
		if (kamDistrictEO != null) {
			BCiAreaAssigmentOTO protocolOwnerAreaOTO = systemTOResolver.getKamDistrictAssigment(kamDistrictEO, true);
			return protocolOwnerAreaOTO;
		}

		BCcSalesAreaEO salesAreaEO = aProtocolEO.getSalesArea();
		if (salesAreaEO != null) {
			BCiAreaAssigmentOTO protocolOwnerAreaOTO = systemTOResolver.getSalesAreaAssigment(salesAreaEO, true);
			return protocolOwnerAreaOTO;
		}

		return null;
	}

	private BCiAreaAssigmentOTO resolveDefaultProtocolOwnerArea(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcMandantEO aMandantEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCcKamDistrictEO kamDistrictEO = aCustomerEO.getFinalKamDistrict();

			BCiAreaAssigmentOTO protocolOwnerAreaOTO = kamDistrictEO == null ? null : systemTOResolver.getKamDistrictAssigment(
					kamDistrictEO,
					true);
			return protocolOwnerAreaOTO;
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {

			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
			if (BCnUserRole.NATIONAL_ZONE_MANAGER.equals(currentUserRole) || BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(currentUserRole)) {

				BCcDataId userId = aSessionUser.getUserId();
				BCcUserEO currentUserEO = systemDAO.getUser(userId, LockMode.NONE);
				boolean isLkam = currentUserEO.getUserRoleCollection().stream()
						.filter(aUserRoleEO -> BCsObjectUtils.objectsEqual(aCustomerEO.getMarketId(), aUserRoleEO.getMarketId()))
						.filter(aUserRoleEO -> BCnUserRole.NATIONAL_ZONE_MANAGER.equals(aUserRoleEO.getUserRoleDefinition().getUserRole())
								|| BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(aUserRoleEO.getUserRoleDefinition().getUserRole()))
						.anyMatch(aUserRoleEO -> aUserRoleEO.getUserRolePropertiesCollection().stream()
								.filter(aUserRolePropertiesEO -> BCsObjectUtils.objectsEqual(aCustomerEO.getMarketId(), aUserRolePropertiesEO.getMarketId())
										&& BCsObjectUtils.objectsEqual(aMandantEO, aUserRolePropertiesEO.getMandant()))
								.anyMatch(BCcUserRolePropertiesEO::isLkam));

				if (isLkam) {
					List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
							null,
							null,
							aCustomerEO.getMarketId(),
							aMandantEO.getMandantId(),
							BCnSalesAreaType.ZONE_MANAGER,
							null,
							null,
							userId,
							null);

					if (salesAreaList.size() == 1) {
						BCcSalesAreaEO salesAreaEO = salesAreaList.get(0);

						BCiAreaAssigmentOTO protocolOwnerAreaOTO = systemTOResolver.getSalesAreaAssigment(salesAreaEO, true);
						return protocolOwnerAreaOTO;
					}
				}
			}

			BCcCustomerSalesAreaEO customerSalesAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant().getMandant(), aMandantEO))
					.findFirst()
					.orElse(null);

			BCcSalesAreaEO salesAreaEO = customerSalesAreaEO == null ? null : customerSalesAreaEO.getFinalSalesArea();
			BCiAreaAssigmentOTO protocolOwnerAreaOTO = salesAreaEO == null ? null : systemTOResolver.getSalesAreaAssigment(salesAreaEO, true);
			return protocolOwnerAreaOTO;
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + customerCareType + "]!");
		}
	}

	private BCnPermissionLevel resolveEffectiveCcbCodeFieldPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcMandantEO aMandantEO,
			BCnProtocolBaseConditionCcbType aCcbType) {

		BCnPermissionLevel permissionLevel = resolveEffectiveProtocolAccountingFieldPermissionLevel(aPermissionLevel, aMandantEO);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (BCnProtocolBaseConditionCcbType.LEASER.equals(aCcbType)) {
			if (aProtocolBaseConditionEO == null
					|| !BCnProtocolBaseConditionCcbUsageType.SEPARATED.equals(aProtocolBaseConditionEO.getCcbUsageType())) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	private BCnPermissionLevel resolveEffectiveProtocolAccountingFieldPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcMandantEO aMandantEO) {

		if (BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}

		boolean isFieldSupported = resolveIsProtocolAccountingFieldsSupported(aMandantEO);
		if (!isFieldSupported) {
			return BCnPermissionLevel.HIDDEN;
		}
		return aPermissionLevel;
	}

	private boolean resolveIsProtocolAccountingFieldsSupported(BCcMandantEO aMandantEO) {
		if (aMandantEO != null) {
			BCnMandantType mandantType = aMandantEO.getMandant().getMandantType();
			return BCnMandantType.FCA.equals(mandantType);
		}
		else {
			return false;
		}
	}

	private BCnPermissionLevel resolveEffectiveIsConfidentialFieldPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		if (BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}

		boolean isConfidentialFieldSupported = resolveIsConfidentialFieldSupported(aProtocolBaseConditionEO);
		return isConfidentialFieldSupported ? aPermissionLevel : BCnPermissionLevel.HIDDEN;
	}

	private boolean resolveIsConfidentialFieldSupported(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolBaseConditionEO == null) {
			return false;
		}
		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
		BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();

		return BCnProtocolLevel.NATIONAL.equals(protocolLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_BASE_DATA, paramName = "aChangedProtocolBaseDataITO.protocolId")
	public BCiProtocolModificationResultOTO modifyProtocolBaseData(
			BCiChangedProtocolBaseDataITO aChangedProtocolBaseDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolModificationResultOTO protocolModificationResultOTO = getTransactionalModificationExecutor().executeModification(
				() -> modifyProtocolBaseData(sessionUser, aChangedProtocolBaseDataITO, aSkippedProtocolBusinessRuleValidationList),
				aProtocolModificationResultOTO -> !aProtocolModificationResultOTO.isSuccess());

		return protocolModificationResultOTO;
	}

	private BCiProtocolModificationResultOTO modifyProtocolBaseData(
			BCiSessionUser aSessionUser,
			BCiChangedProtocolBaseDataITO aChangedProtocolBaseDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aChangedProtocolBaseDataITO.getProtocolId(), LockMode.PESSIMISTIC_WRITE);

		BCnProtocolState originalProtocolState = protocolEO.getProtocolState();
		BCnProtocolState newProtocolState = aChangedProtocolBaseDataITO.getProtocolState();

		BCcMarketMandantEO marketMandantEO = protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();
		protocolEO.setChangeTimestamp(aChangedProtocolBaseDataITO.getChangeTimestamp());

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				protocolEO.getCustomer().getCustomerId(),
				protocolEO.getProtocolId(),
				true);

		List<String> warningListList = new ArrayList<>();
		BCnProtocolUpdateAction protocolUpdateAction = updateProtocolData(
				aSessionUser,
				protocolSecurityCondition,
				protocolEO,
				marketMandantEO,
				aChangedProtocolBaseDataITO,
				warningListList);

		List<BCiMessageOTO> messageList = warningListList.stream()
				.map(e -> protocolTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, e))
				.collect(Collectors.toList());

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcDataId transactionId;
		BCnProtocolModificationStep nextStep = BCnProtocolModificationStep.NONE;
		if (BCnProtocolUpdateAction.REGENERATE_PROTOCOL_CAR_MODELS.equals(protocolUpdateAction)) {
			/* Delete the pending transactions */
			protocolCoreService.deleteProtocolPendingTransactions(protocolEO.getProtocolId());

			deleteOrFixInvalidProtocolCarModels(modificationContext, protocolEO);
			protocolDAO.flush();

			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLBASECONDITIONSCHANGEDCARMODELSWERED);
			BCiMessageOTO messageOTO = protocolTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.INFO, message);
			messageList.add(messageOTO);

			BCnPermissionLevel protocolDiscountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolDiscountDataModificationPermissionLevel(
					aSessionUser,
					protocolEO.getProtocolId());

			if (BCnPermissionLevel.ENABLED.equals(protocolDiscountModificationPermissionLevel)) {
				BCcTransactionEO transactionEO = createTransaction(
						aSessionUser,
						BCnTransactionContext.PROTOCOL_CAR_MODEL_LIST,
						null,
						protocolEO.getProtocolId());

				transactionId = transactionEO.getTransactionId();
				nextStep = BCnProtocolModificationStep.PROTOCOL_DISCOUNT_MODIFICATION;

				protocolDAO.flush();

				protocolCoreService.initializeProtocolCarModelTransaction(protocolEO.getProtocolId(), transactionId, true);
			}
		}

		final BCnProtocolModificationStep finalNextStep = nextStep;
		BCiProtocolModificationResultOTO protocolModificationResultOTO = resolveProtocolModificationResult(
				aSessionUser,
				modificationContext,
				protocolEO,
				originalProtocolState,
				newProtocolState,
				aSkippedProtocolBusinessRuleValidationList,
				(aSuccess, aBusinessRuleMessageList) -> protocolTOHelper.fillProtocolModificationResultOTO(
						new BCcgdProtocolModificationResultOTO(),
						null,
						aSuccess,
						Boolean.TRUE.equals(aSuccess) ? finalNextStep : null,
						messageList,
						aBusinessRuleMessageList));

		return protocolModificationResultOTO;

	}

	private void deleteOrFixInvalidProtocolCarModels(BCcDataModificationContext aModificationContext, BCcProtocolEO aProtocolEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Map<Date, BCcProtocolBaseConditionEO> cache = new HashMap<>();

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(aProtocolEO.getProtocolId(), null, false);
		for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {

			Date validSince = protocolCarModelEO.getValidSince();
			BCcProtocolBaseConditionEO protocolBaseConditionEO;

			if (cache.containsKey(validSince)) {
				protocolBaseConditionEO = cache.get(validSince);
			}
			else {
				protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
						protocolTypeEO.getProtocolTypeId(),
						validSince);
				cache.put(validSince, protocolBaseConditionEO);
			}

			if (protocolBaseConditionEO != null) {
				BCcCarModelEO carModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.findProtocolBaseConditionCarModel(
						protocolBaseConditionEO.getProtocolBaseConditionId(),
						carModelEO.getCarModelId());

				if (protocolBaseConditionCarModelEO != null) {
					protocolCarModelEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
					continue;
				}
			}

			protocolCoreService.deleteProtocolCarModel(aModificationContext, protocolCarModelEO.getProtocolCarModelId());
		}
	}

	private BCnProtocolUpdateAction updateProtocolData(
			BCiSessionUser aSessionUser,
			BCiProtocolSecurityCondition aProtocolSecurityCondition,
			BCcProtocolEO aProtocolEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCiProtocolITO aProtocolITO,
			List<String> aWarningList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId protocolId = aProtocolEO.getProtocolId();
		boolean isNewProtocol = protocolId == null;

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcDataId customerId = customerEO.getCustomerId();

		/* Data loading */
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolITO.getProtocolTypeId(), LockMode.NONE);

		BCcKamDistrictEO kamDistrictEO;
		BCcSalesAreaEO salesAreaEO;

		BCcDataId protocolOwnerAreaId = aProtocolITO.getProtocolOwnerAreaId();

		BCnCustomerCareType protocolCareType = resolveProtocolCareType(customerEO, aProtocolEO);
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(protocolCareType)) {
			kamDistrictEO = protocolOwnerAreaId == null ? null : systemDAO.getKamDistrict(protocolOwnerAreaId, LockMode.NONE);
			salesAreaEO = null;
		}
		else if (BCnCustomerCareType.DEALER.equals(protocolCareType)) {
			kamDistrictEO = null;
			salesAreaEO = protocolOwnerAreaId == null ? null : systemDAO.getSalesArea(protocolOwnerAreaId, LockMode.NONE);
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + protocolCareType + "]!");
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		Date originalValidSince = aProtocolEO.getValidSince();
		Date originalValidUntil = aProtocolEO.getValidUntil();
		BCnProtocolState originalProtocolState = aProtocolEO.getProtocolState();

		/* Date normalization */
		Date normalizedValidSince = normalizeValidSince(aProtocolITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aProtocolITO.getValidUntil());

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				aProtocolEO,
				protocolTypeEO,
				normalizedValidSince);

		BCnPermissionLevel protocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolTypeFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		validateProtocolType(
				customerEO,
				aMarketMandantEO,
				protocolBaseConditionEO,
				aProtocolEO,
				normalizedValidSince,
				protocolTypeFieldPermissionLevel);

		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidSinceFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidUntilFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		BCnPermissionLevel promoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeDeletionPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		boolean isProtocolBaseConditionChanged = !BCsObjectUtils.objectsEqual(protocolBaseConditionEO, aProtocolEO.getProtocolBaseCondition());

		protocolTOResolver.validateProtocolDatesAndPromoCodes(
				customerEO,
				aMarketMandantEO,
				protocolBaseConditionEO,
				aProtocolEO,
				normalizedValidSince,
				normalizedValidUntil,
				aProtocolITO.getPromoCodeList(),
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				promoCodeFieldPermissionLevel,
				promoCodeDeletionPermissionLevel,
				aWarningList,
				!aProtocolEO.getOriginType().isMigration(),
				!aProtocolEO.getOriginType().isMigration() && !isProtocolBaseConditionChanged);

		protocolTOResolver.validateProtocolCustomer(customerEO, aProtocolEO, normalizedValidSince, normalizedValidUntil);

		BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		validateProtocolState(
				aSessionUser,
				customerEO,
				aProtocolEO,
				normalizedValidSince,
				normalizedValidUntil,
				aProtocolITO.getPromoCodeList(),
				protocolBaseConditionEO,
				aProtocolITO.getProtocolState(),
				protocolStateFieldPermissionLevel);

		BCnPermissionLevel responsibleUserGroupFieldPermissionLevel = protocolSecurityResolver.resolveProtocolResponsibleUserGroupFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		validateResponsibleUserGroup(
				customerEO,
				aMarketMandantEO,
				aProtocolEO,
				aProtocolITO.getProtocolState(),
				aProtocolITO.getResponsibleUserGroup(),
				responsibleUserGroupFieldPermissionLevel);

		BCnPermissionLevel protocolOwnerAreaPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
				aSessionUser,
				protocolId,
				customerId);

		validateProtocolOwnerArea(
				aProtocolSecurityCondition,
				aMarketMandantEO,
				aProtocolEO,
				aProtocolITO.getProtocolState(),
				kamDistrictEO,
				salesAreaEO,
				aProtocolITO.getProtocolFinancingType(),
				protocolOwnerAreaPermissionLevel);

		validateProtocolAccountingFields(
				protocolBaseConditionEO,
				aProtocolITO.getTcoCode(),
				aProtocolITO.getCashCcbCode(),
				aProtocolITO.getLeaserCcbCode());

		boolean protocolBaseConditionChanged = updateValue(
				protocolBaseConditionEO,
				aProtocolEO.getProtocolBaseCondition(),
				aProtocolEO::setProtocolBaseCondition,
				false);

		boolean financialWorkflowRelevantDataChanged = protocolBaseConditionChanged;

		boolean changed = updateValue(kamDistrictEO, aProtocolEO.getKamDistrict(), aProtocolEO::setKamDistrict, false);
		changed = updateValue(salesAreaEO, aProtocolEO.getSalesArea(), aProtocolEO::setSalesArea, changed);
		financialWorkflowRelevantDataChanged = updateValue(
				normalizedValidSince,
				aProtocolEO.getValidSince(),
				aProtocolEO::setValidSince,
				financialWorkflowRelevantDataChanged);
		financialWorkflowRelevantDataChanged = updateValue(
				normalizedValidUntil,
				aProtocolEO.getValidUntil(),
				aProtocolEO::setValidUntil,
				financialWorkflowRelevantDataChanged);

		boolean protocolStateChanged = updateValue(
				aProtocolITO.getProtocolState(),
				originalProtocolState,
				aProtocolEO::setProtocolState,
				false);
		if (protocolStateChanged) {
			aProtocolEO.setProtocolStateChangedBy(modificationContext.getModificationUser());
			aProtocolEO.setProtocolStateChangedAt(modificationContext.getModificationDate());
			changed = true;
		}

		changed = updateValue(
				aProtocolITO.getResponsibleUserGroup(),
				aProtocolEO.getResponsibleUserGroup(),
				aProtocolEO::setResponsibleUserGroup,
				changed);

		boolean isConfidentialFieldSupported = resolveIsConfidentialFieldSupported(protocolBaseConditionEO);
		boolean isConfidentialFlagChanged = false;
		if (!isConfidentialFieldSupported) {
			isConfidentialFlagChanged = updateValue(false, aProtocolEO.isConfidential(), aProtocolEO::setConfidential, isConfidentialFlagChanged);
		}
		isConfidentialFlagChanged = validateAndUpdateValue(
				aProtocolITO.isConfidential(),
				aProtocolEO.isConfidential(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolIsConfidentialFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.CONFIDENTIAL,
				aProtocolEO::setConfidential,
				isConfidentialFlagChanged);

		financialWorkflowRelevantDataChanged = updateValue(
				aProtocolITO.getProtocolFinancingType(),
				aProtocolEO.getProtocolFinancingType(),
				aProtocolEO::setProtocolFinancingType,
				financialWorkflowRelevantDataChanged);
		changed = validateAndUpdateValue(
				aProtocolITO.getTcoCode(),
				aProtocolEO.getTcoCode(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolTcoCodeFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.TCO_CODE,
				aProtocolEO::setTcoCode,
				changed);
		changed = validateAndUpdateValue(
				aProtocolITO.getCashCcbCode(),
				aProtocolEO.getCashCcbCode(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolCcbCodeFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.CASH_CCB_CODE,
				aProtocolEO::setCashCcbCode,
				changed);
		changed = validateAndUpdateValue(
				aProtocolITO.getLeaserCcbCode(),
				aProtocolEO.getLeaserCcbCode(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolCcbCodeFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.LEASER_CCB_CODE,
				aProtocolEO::setLeaserCcbCode,
				changed);
		changed = validateAndUpdateValue(
				aProtocolITO.isSentToCustomer(),
				aProtocolEO.isSentToCustomer(),
				true,
				() -> protocolSecurityResolver.resolveProtocolIsSentToCustomerFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.SENT_TO_CUSTOMER,
				aProtocolEO::setSentToCustomer,
				changed);

		changed = validateAndUpdateValue(
				aProtocolITO.isSigned(),
				aProtocolEO.isSigned(),
				true,
				() -> protocolSecurityResolver.resolveProtocolIsSignedFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.SENT_TO_CUSTOMER,
				aProtocolEO::setSigned,
				changed);

		financialWorkflowRelevantDataChanged = validateAndUpdateValue(
				aProtocolITO.getComment(),
				aProtocolEO.getComment(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.COMMENT_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolCommentFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.COMMENT,
				aProtocolEO::setComment,
				financialWorkflowRelevantDataChanged);

		changed = validateAndUpdateValue(
				aProtocolITO.getInternalComment(),
				aProtocolEO.getInternalComment(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolInternalCommentFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.INTERNAL_COMMENT,
				aProtocolEO::setInternalComment,
				changed);

		if (isNewProtocol) {
			BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
					normalizedValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			String protocolCode = getBusinessCodeGeneratorProvider().generateProtocolCode(
					aMarketMandantEO.getMarketMandantId(),
					monthYear.getYear(),
					monthYear.getMonth());
			BCnProtocolDealerAccessType protocolDealerAccessType = protocolTOResolver.resolveDefaultProtocolDealerAccessType(protocolTypeEO);

			aProtocolEO.setProtocolCode(protocolCode);
			aProtocolEO.setProtocolDealerAccessType(protocolDealerAccessType);
			aProtocolEO.setLeaserMandatory(false);

			aProtocolEO.setCreatedBy(modificationContext.getModificationUser());
			aProtocolEO.setCreatedAt(modificationContext.getModificationDate());
			aProtocolEO.setChangedBy(modificationContext.getModificationUser());
			aProtocolEO.setChangedAt(modificationContext.getModificationDate());

			protocolDAO.insertProtocol(aProtocolEO);

			protocolCoreService.generateProtocolLeasers(modificationContext, aProtocolEO.getProtocolId());
			protocolCoreService.updateProtocolDealerAccesses(modificationContext, aProtocolEO.getProtocolId());
		}

		BCnProtocolUpdateAction protocolUpdateAction;
		if (protocolBaseConditionChanged && !aProtocolEO.getProtocolCarModelCollection().isEmpty()) {
			protocolUpdateAction = BCnProtocolUpdateAction.REGENERATE_PROTOCOL_CAR_MODELS;
		}
		else {
			protocolUpdateAction = BCnProtocolUpdateAction.NONE;
		}

		financialWorkflowRelevantDataChanged = protocolTOResolver.updateProtocolPromoCodeList(
				aProtocolEO,
				aProtocolITO.getPromoCodeList(),
				originalValidSince,
				originalValidUntil)
				|| financialWorkflowRelevantDataChanged;

		financialWorkflowRelevantDataChanged = financialWorkflowRelevantDataChanged || protocolBaseConditionChanged;
		changed = changed || financialWorkflowRelevantDataChanged || isConfidentialFlagChanged;
		if (changed) {
			updateProtocolChangeInfoFields(modificationContext, aProtocolEO, true);
		}

		boolean protocolBenefitListChanged = protocolTOResolver.updateProtocolBenefitList(
				modificationContext,
				aProtocolEO,
				aProtocolITO.getProtocolBenefitList());
		BCsFacadeValidationUtils.validateFieldModificationPermissionLevel(
				protocolBenefitListChanged,
				() -> protocolSecurityResolver.resolveProtocolBenefitListFieldPermissionLevel(
						aSessionUser,
						protocolId,
						customerId),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_BENEFIT_LIST);

		financialWorkflowRelevantDataChanged = financialWorkflowRelevantDataChanged || protocolBenefitListChanged;
		if (changed || financialWorkflowRelevantDataChanged) {
			/* we do not want to generate a new history if only the benefits are changed... */
			updateProtocolChangeInfoFields(modificationContext, aProtocolEO, false);

			protocolDAO.flush();
			protocolCoreService.updateProtocolValidityDependantData(
					modificationContext,
					aProtocolEO.getProtocolId(),
					originalProtocolState,
					originalValidSince,
					originalValidUntil);

			if (!BCsObjectUtils.objectsEqual(aProtocolEO.getValidSince(), originalValidSince)
					|| !BCsObjectUtils.objectsEqual(aProtocolEO.getValidUntil(), originalValidUntil)) {
				boolean manualProtocolDataPeriodExist = resolveManualProtocolDataPeriodExist(aProtocolEO);
				if (manualProtocolDataPeriodExist) {
					aWarningList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_MANUALPROTOCOLPERIODEXIST));
				}
			}

			if (financialWorkflowRelevantDataChanged) {
				if (aProtocolEO.getCurrentProfitabilityStudy() != null) {
					BCiMessageOTO messageOTO = profitabilityStudyTOResolver.getProfitabilityStudyInvalidationMessage(
							aProtocolEO.getCurrentProfitabilityStudy());
					aWarningList.add(messageOTO.getText());

					protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(aSessionUser, modificationContext, aProtocolEO.getProtocolId());
				}
				if (aProtocolEO.getCurrentFinancialApproval() != null) {
					BCiMessageOTO messageOTO = financialApprovalTOResolver.getFinancialApprovalCancellationMessage(
							aProtocolEO.getCurrentFinancialApproval());
					aWarningList.add(messageOTO.getText());

					protocolCoreService.invalidateCurrentProtocolFinancialApproval(modificationContext, aProtocolEO.getProtocolId(), null);
				}
			}

			opportunityTOResolver.updateOpportunityData(aSessionUser, aProtocolEO, null, aProtocolITO.getOpportunityId());

			protocolCoreService.updateCustomerProtocols(modificationContext, customerId, false);
			customerCoreService.updateCustomerType(customerId, true, true);

			if (isConfidentialFlagChanged) {
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_CONFIDENTIAL_FLAG_UPDATE,
						aProtocolEO.getProtocolId());

				if (aProtocolEO.isConfidential()) {
					protocolDAO.flush();
					boolean financialApprovalInvalidated
							= protocolCoreService.invalidateAllProtocolRelatedFinancialApprovals(modificationContext, aProtocolEO.getProtocolId());
					if (financialApprovalInvalidated) {
						aWarningList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_CONFIDENTIALFAWSINVALIDATED));
					}
				}

			}

			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, aProtocolEO.getProtocolId());
		}

		return protocolUpdateAction;
	}

	private void updateProtocolChangeInfoFields(
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			boolean aGenerateHistory) {
		aProtocolEO.setChangedBy(aModificationContext.getModificationUser());
		aProtocolEO.setChangedAt(aModificationContext.getModificationDate());

		if (aGenerateHistory) {
			protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());
		}
	}

	private boolean resolveManualProtocolDataPeriodExist(BCcProtocolEO aProtocolEO) {

		boolean manualPeriodExist = aProtocolEO.getProtocolLeaserCollection().stream()
				.filter(e -> !e.isDeleted())
				.anyMatch(e -> e.getValidSince() != null || e.getValidUntil() != null);
		if (manualPeriodExist) {
			return true;
		}

		manualPeriodExist = aProtocolEO.getProtocolDealerAccessCollection().stream()
				.filter(e -> !e.isDeleted())
				.filter(BCcProtocolDealerAccessEO::isParticularDealer)
				.anyMatch(e -> e.getValidSince() != null || e.getValidUntil() != null);

		return manualPeriodExist;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiProtocolValidationResultOTO validateProtocolAttributes(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aProtocolTypeId,
			List<BCcDataId> aPromoCodeList,
			BCnProtocolState aProtocolState,
			BCcDataId aProtocolOwnerAreaId,
			BCnProtocolFinancingType aProtocolFinancingType,
			boolean aIsConfidential,
			String aTcoCode,
			String aCashCcbCode,
			String aLeaserCcbCode,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);
		BCcProtocolEO protocolEO = aProtocolId == null ? null : protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCnDataOriginType originType = protocolEO != null ? protocolEO.getOriginType() : BCnDataOriginType.APPLICATION;

		if (protocolEO != null) {
			if (!BCsObjectUtils.objectsEqual(marketMandantEO, protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the mandant [" + aMandantId + "]!");
			}
			if (!BCsObjectUtils.objectsEqual(customerEO, protocolEO.getCustomer())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the customer [" + aCustomerId + "]!");
			}
			if (aChangeTimestamp == null) {
				throw new IllegalArgumentException("The protocol [" + aProtocolId + "] exists but the change timestamp is NULL!");
			}

			validateOptimisticLocking(protocolEO, aChangeTimestamp);
		}
		else {
			if (aChangeTimestamp != null) {
				throw new IllegalArgumentException("No protocol was specified but the change timestamp was sent!");
			}
		}

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				aProtocolId,
				true);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		Date normalizedValidUntil = normalizeValidUntil(aValidUntil);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				protocolEO,
				protocolTypeEO,
				normalizedValidSince);

		boolean success = true;
		String message;
		BCiAreaAssigmentOTO protocolOwnerArea = null;
		BCnProtocolState protocolState;
		Date minimalValidSince;
		Date maximalValidSince;
		try {
			BCnPermissionLevel protocolTypeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolTypeFieldPermissionLevel(
					sessionUser,
					aProtocolId,
					aCustomerId);
			BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidSinceFieldPermissionLevel(
					sessionUser,
					aProtocolId,
					aCustomerId);
			BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolveProtocolValidUntilFieldPermissionLevel(
					sessionUser,
					aProtocolId,
					aCustomerId);
			BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeFieldPermissionLevel(
					sessionUser,
					aProtocolId,
					aCustomerId);
			BCnPermissionLevel promoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolPromoCodeDeletionPermissionLevel(
					sessionUser,
					aProtocolId,
					aCustomerId);

			validateProtocolType(
					customerEO,
					marketMandantEO,
					protocolBaseConditionEO,
					protocolEO,
					normalizedValidSince,
					protocolTypeFieldPermissionLevel);

			boolean isProtocolBaseConditionChanged = !BCsObjectUtils.objectsEqual(
					protocolBaseConditionEO,
					protocolEO == null ? null : protocolEO.getProtocolBaseCondition());

			protocolTOResolver.validateProtocolDatesAndPromoCodes(
					customerEO,
					marketMandantEO,
					protocolBaseConditionEO,
					protocolEO,
					normalizedValidSince,
					normalizedValidUntil,
					aPromoCodeList,
					validSinceFieldPermissionLevel,
					validUntilFieldPermissionLevel,
					promoCodeFieldPermissionLevel,
					promoCodeDeletionPermissionLevel,
					null,
					true,
					!originType.isMigration() && !isProtocolBaseConditionChanged);

			protocolTOResolver.validateProtocolCustomer(customerEO, protocolEO, normalizedValidSince, normalizedValidUntil);

			BCcKamDistrictEO kamDistrictEO = null;
			BCcSalesAreaEO salesAreaEO = null;
			if (aProtocolOwnerAreaId != null) {
				BCnCustomerCareType protocolCareType = resolveProtocolCareType(customerEO, protocolEO);
				if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(protocolCareType)) {
					kamDistrictEO = systemDAO.getKamDistrict(aProtocolOwnerAreaId, LockMode.NONE);
					protocolOwnerArea = systemTOResolver.getKamDistrictAssigment(kamDistrictEO, true);
				}
				else if (BCnCustomerCareType.DEALER.equals(protocolCareType)) {
					salesAreaEO = systemDAO.getSalesArea(aProtocolOwnerAreaId, LockMode.NONE);
					protocolOwnerArea = systemTOResolver.getSalesAreaAssigment(salesAreaEO, true);
				}
				else {
					throw new IllegalStateException("Unsupported customer care type [" + protocolCareType + "]!");
				}
			}

			List<String> warningList = new ArrayList<>();
			if (aProtocolState != null) {
				BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
						sessionUser,
						aProtocolId,
						aCustomerId);

				validateProtocolState(
						sessionUser,
						customerEO,
						protocolEO,
						normalizedValidSince,
						normalizedValidUntil,
						aPromoCodeList,
						protocolBaseConditionEO,
						aProtocolState,
						protocolStateFieldPermissionLevel);

				if (kamDistrictEO != null || salesAreaEO != null) {
					BCnPermissionLevel protocolOwnerAreaPermissionLevel = protocolSecurityResolver.resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
							sessionUser,
							aProtocolId,
							aCustomerId);
					validateProtocolOwnerArea(
							protocolSecurityCondition,
							marketMandantEO,
							protocolEO,
							aProtocolState,
							kamDistrictEO,
							salesAreaEO,
							aProtocolFinancingType,
							protocolOwnerAreaPermissionLevel);
				}
				protocolState = aProtocolState;
			}
			else {
				List<BCnProtocolState> protocolStateList = resolveAvailableProtocolStateList(
						sessionUser,
						customerEO,
						protocolEO,
						aValidSince,
						aValidUntil,
						aPromoCodeList);

				if (protocolStateList.contains(BCnProtocolState.IN_PROCESS)) {
					protocolState = BCnProtocolState.IN_PROCESS;
				}
				else {
					protocolState = null;
				}
			}

			if (protocolOwnerArea == null && resolveIsProtocolOwnerMandatory(protocolState)) {
				protocolOwnerArea = resolveDefaultProtocolOwnerArea(sessionUser, customerEO, marketMandantEO.getMandant());
			}

			minimalValidSince = resolveProtocolMinimalValidSince(protocolEO, aProtocolState);
			maximalValidSince = resolveProtocolMaximalValidSince(protocolEO, aProtocolState);

			if (protocolEO != null && !BCsObjectUtils.objectsEqual(protocolEO.getProtocolBaseCondition(), protocolBaseConditionEO)) {

				if (!protocolEO.getProtocolCarModelCollection().isEmpty()) {
					warningList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLBASECONDITIONSCHANGEDCARMODELSWILLB));
				}
			}

			message = warningList.isEmpty() ? null : String.join("<br><br>", warningList);
		}
		catch (BCxLocalizableException ex) {
			success = false;
			message = ex.getLocalizedMessage();
			protocolState = null;
			minimalValidSince = resolveProtocolMinimalValidSince(protocolEO, null);
			maximalValidSince = resolveProtocolMaximalValidSince(protocolEO, null);
		}

		BCiProtocolStateOTO protocolStateOTO =
				protocolState != null ? resolveProtocolStateOTO(marketMandantEO, customerEO, protocolState) : null;

		BCnPermissionLevel isConfidentialFieldPermissionLevel = protocolSecurityResolver.resolveProtocolIsConfidentialFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				aCustomerId);
		BCnPermissionLevel tcoCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolTcoCodeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				aCustomerId);
		BCnPermissionLevel ccbCodeFieldPermissionLevel = protocolSecurityResolver.resolveProtocolCcbCodeFieldPermissionLevel(
				sessionUser,
				aProtocolId,
				aCustomerId);

		boolean isConfidentialFieldSupported = resolveIsConfidentialFieldSupported(protocolBaseConditionEO);
		boolean isConfidential = isConfidentialFieldSupported && aIsConfidential;

		boolean isProtocolAccountingSupported = resolveIsProtocolAccountingFieldsSupported(marketMandantEO.getMandant());
		String tcoCode = aTcoCode;
		String cashCcbCode = aCashCcbCode;
		String leaserCcbCode = aLeaserCcbCode;
		if (!isProtocolAccountingSupported) {
			tcoCode = null;
			cashCcbCode = null;
			leaserCcbCode = null;
		}
		else {
			BCcDataId protocolBaseConditionId = protocolBaseConditionEO != null ? protocolBaseConditionEO.getProtocolBaseConditionId() : null;
			if (!BCsObjectUtils.objectsEqual(aProtocolBaseConditionId, protocolBaseConditionId, true)) {

				tcoCode = protocolTOResolver.resolveDefaultTcoCode(protocolBaseConditionEO, tcoCode);
				cashCcbCode = protocolTOResolver.resolveDefaultCashCcbCode(customerEO, protocolBaseConditionEO, cashCcbCode);
				leaserCcbCode = protocolTOResolver.resolveDefaultLeaserCcbCode(customerEO, protocolBaseConditionEO, leaserCcbCode, cashCcbCode);
			}
			if (protocolBaseConditionEO == null
					|| BCnProtocolBaseConditionCcbUsageType.SHARED.equals(protocolBaseConditionEO.getCcbUsageType())) {
				leaserCcbCode = cashCcbCode;
			}
		}

		BCiOpportunityDataOTO opportunityDataOTO;
		if (protocolEO != null) {
			opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForProtocol(protocolEO);
		}
		else {
			opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForNewProtocol(customerEO, marketMandantEO);
		}

		BCiProtocolValidationResultOTO protocolValidationResultOTO = protocolTOHelper.fillProtocolValidationResultOTO(
				new BCcgdProtocolValidationResultOTO(),
				success,
				message,
				protocolBaseConditionEO,
				protocolOwnerArea,
				minimalValidSince,
				maximalValidSince,
				protocolStateOTO,
				isConfidential,
				tcoCode,
				cashCcbCode,
				leaserCcbCode,
				opportunityDataOTO,
				resolveEffectiveIsConfidentialFieldPermissionLevel(
						isConfidentialFieldPermissionLevel,
						protocolBaseConditionEO),
				resolveEffectiveProtocolAccountingFieldPermissionLevel(tcoCodeFieldPermissionLevel, marketMandantEO.getMandant()),
				resolveEffectiveCcbCodeFieldPermissionLevel(
						ccbCodeFieldPermissionLevel,
						protocolBaseConditionEO,
						marketMandantEO.getMandant(),
						BCnProtocolBaseConditionCcbType.CASH),
				resolveEffectiveCcbCodeFieldPermissionLevel(
						ccbCodeFieldPermissionLevel,
						protocolBaseConditionEO,
						marketMandantEO.getMandant(),
						BCnProtocolBaseConditionCcbType.LEASER));

		return protocolValidationResultOTO;
	}

	/**
	 * Validates the protocol owner area
	 *
	 * @param aProtocolSecurityCondition protocol security condition
	 * @param aMarketMandantEO Market mandant context
	 * @param aProtocolEO Protocol EO
	 * @param aProtocolState the protocol state
	 * @param aKamDistrictEO KAM district EO
	 * @param aSalesAreaEO Sales area EO
	 * @param aProtocolFinancingType protocol financing type
	 * @param aProtocolOwnerAreaPermissionLevel the permission level
	 */
	private void validateProtocolOwnerArea(
			BCiProtocolSecurityCondition aProtocolSecurityCondition,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aProtocolState,
			BCcKamDistrictEO aKamDistrictEO,
			BCcSalesAreaEO aSalesAreaEO,
			BCnProtocolFinancingType aProtocolFinancingType,
			BCnPermissionLevel aProtocolOwnerAreaPermissionLevel) {

		if (aKamDistrictEO != null && aSalesAreaEO != null) {
			throw new IllegalStateException("The protocol owner area can be either a KAM district or a sales area!");
		}

		validateValue(
				aKamDistrictEO,
				aProtocolEO == null ? null : aProtocolEO.getKamDistrict(),
				false,
				aProtocolOwnerAreaPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_OWNER_AREA);

		validateValue(
				aSalesAreaEO,
				aProtocolEO == null ? null : aProtocolEO.getSalesArea(),
				false,
				aProtocolOwnerAreaPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_OWNER_AREA);

		if (aProtocolEO != null && aProtocolEO.getProtocolId() != null) {
			if (BCsObjectUtils.objectsEqual(aKamDistrictEO, aProtocolEO.getKamDistrict())
					&& BCsObjectUtils.objectsEqual(aSalesAreaEO, aProtocolEO.getSalesArea())
					&& BCsObjectUtils.objectsEqual(aProtocolFinancingType, aProtocolEO.getProtocolFinancingType())) {
				return;
			}
		}

		boolean responsibleUserMandatory = resolveIsProtocolOwnerMandatory(aProtocolState);
		if (aKamDistrictEO != null) {
			BCsFacadeValidationUtils.validateMarketContext(aMarketMandantEO.getMarket(), aKamDistrictEO);

			if (responsibleUserMandatory) {
				BCcUserEO responsibleUserEO = aKamDistrictEO.getResponsibleUser();
				if (responsibleUserEO == null) {
					throw validationException(
							BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_OWNER_AREA,
							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGRESPONSIBLEKAM,
									aKamDistrictEO.getKamDistrictName()),
							BCnMessageType.WARNING);
				}
			}
		}
		else if (aSalesAreaEO != null) {
			BCsFacadeValidationUtils.validateMarketMandantContext(aMarketMandantEO, aSalesAreaEO);
			BCsFacadeValidationUtils.validateSalesAreaType(
					aSalesAreaEO,
					resolveSupportedSalesAreaTypeList(aProtocolSecurityCondition.getSalesAreaTypeList(), PROTOCOL_SALES_AREA_TYPE_SET));

			if (responsibleUserMandatory) {
				BCcUserEO responsibleUserEO = aSalesAreaEO.getResponsibleUser();
				if (responsibleUserEO == null) {
					throw validationException(
							BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_OWNER_AREA,
							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGRESPONSIBLEZONEMANAGER,
									aSalesAreaEO.getSalesAreaName()),
							BCnMessageType.WARNING);
				}
			}
		}
		else {
			if (responsibleUserMandatory) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_OWNER_AREA,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_MISSINGPROTOCOLOWNERAREA,
								BCsLocalizator.getText(aProtocolState.getLocalizationKey())),
						BCnMessageType.WARNING);
			}
		}

		if (aProtocolFinancingType != null) {
			BCnProtocolFinancingType protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(
					aProtocolEO != null ? aProtocolEO.getProtocolId() : null);
			if (!protocolFinancingType.equals(aProtocolFinancingType)) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_FINANCING_TYPE,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_UNSUPPORTEDFINANCINGTYPE),
						BCnMessageType.WARNING);
			}
		}

	}

	private boolean resolveIsProtocolOwnerMandatory(BCnProtocolState aProtocolState) {
		return BCnProtocolState.CREATING.equals(aProtocolState)
				|| BCnProtocolState.IN_PROCESS.equals(aProtocolState)
				|| BCnProtocolState.WAITING_FOR_FINANCE.equals(aProtocolState)
				|| BCnProtocolState.APPROVED_BY_FINANCE.equals(aProtocolState)
				|| BCnProtocolState.DENIED_BY_FINANCE.equals(aProtocolState)
				|| BCnProtocolState.RELEASED.equals(aProtocolState)
				|| BCnProtocolState.ACTIVE.equals(aProtocolState);
	}

	/**
	 * Validates the protocol type
	 *
	 * @param aCustomerEO Customer EO
	 * @param aMarketMandantEO Market mandant context
	 * @param aProtocolBaseConditionEO Protocol base condition EO
	 * @param aProtocolEO Protocol EO
	 * @param aValidSince The protocol's normalized since date
	 * @param aProtocolTypeFieldPermissionLevel Permission level
	 */
	private void validateProtocolType(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel) {

		validateProtocolBaseCondition(aProtocolBaseConditionEO);

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
		validateValue(
				protocolTypeEO,
				aProtocolEO == null || aProtocolEO.getProtocolBaseCondition() == null
						? null
						: aProtocolEO.getProtocolBaseCondition().getProtocolType(),
				true,
				aProtocolTypeFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_TYPE);

		if (aProtocolEO != null) {
			if (BCsObjectUtils.objectsEqual(aProtocolBaseConditionEO, aProtocolEO.getProtocolBaseCondition())) {
				return;
			}
		}

		/* Data validation */

		Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(aProtocolEO, true, false);

		List<BCcProtocolTypeEO> availableProtocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
				aCustomerEO,
				aMarketMandantEO,
				compatibleOriginTypeSet,
				null,
				aValidSince);
		if (!availableProtocolTypeList.contains(protocolTypeEO)) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROTOCOL_FACADE_NOPROTOCOLTYPE,
					protocolTypeEO.getProtocolTypeName());
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_TYPE,
					message,
					BCnMessageType.WARNING);
		}
	}

	private void validateProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolBaseConditionEO == null) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_NOPROTOCOLBASECONDITION);
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_TYPE,
					message,
					BCnMessageType.WARNING);
		}
	}

	/**
	 * Validates the protocol state
	 *
	 * @param aCustomerEO Customer EO
	 * @param aProtocolEO Protocol EO
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aPromoCodeList Promo code list
	 * @param aProtocolBaseConditionEO the protocol base condition EO
	 * @param aProtocolState Protocol state
	 * @param aProtocolStateFieldPermissionLevel Permission level
	 */
	private void validateProtocolState(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolState aProtocolState,
			BCnPermissionLevel aProtocolStateFieldPermissionLevel) {

		validateValue(
				aProtocolState,
				aProtocolEO == null ? null : aProtocolEO.getProtocolState(),
				true,
				aProtocolStateFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.PROTOCOL_STATE);

		if (aProtocolEO != null) {
			if (BCsObjectUtils.objectsEqual(aProtocolState, aProtocolEO.getProtocolState())
					&& BCsObjectUtils.objectsEqual(aProtocolEO.getValidSince(), aValidSince)) {
				return;
			}
		}

		List<BCnProtocolState> availableProtocolStateList = resolveAvailableProtocolStateList(
				aSessionUser,
				aCustomerEO,
				aProtocolEO,
				aValidSince,
				aValidUntil,
				aPromoCodeList);
		if (!availableProtocolStateList.contains(aProtocolState)) {
			throw new BCxInvalidDataException("The protocol state [" + aProtocolState
					+ "] is not among the available protocol states!");
		}

		if (aProtocolEO != null) {
			if (BCnProtocolState.RELEASED.equals(aProtocolState)) {
				protocolTOResolver.validateProtocolReleasedState(
						aSessionUser,
						aProtocolEO,
						aProtocolBaseConditionEO,
						!BCsObjectUtils.objectsEqual(aProtocolState, aProtocolEO.getProtocolState()),
						false);
			}
			else if (BCnProtocolState.CANCELED.equals(aProtocolState)) {
				protocolTOResolver.validateProtocolCancelledState(aSessionUser, aProtocolEO);
			}
		}

		if (aValidSince != null) {
			Date minimalValidSince = resolveProtocolMinimalValidSince(aProtocolEO, aProtocolState);
			if (minimalValidSince != null && aValidSince.before(minimalValidSince)) {

				String formattedValidSince = BCsCommonUtils.formatShortDate(
						aValidSince,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale());

				String formattedMinimalValidSince = BCsCommonUtils.formatShortDate(
						minimalValidSince,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale());

				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.VALID_SINCE,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_MINIMALPROTOCOLVALIDSINCE,
								formattedValidSince,
								formattedMinimalValidSince),
						BCnMessageType.WARNING);
			}

			Date maximalValidSince = resolveProtocolMaximalValidSince(aProtocolEO, aProtocolState);
			if (maximalValidSince != null && aValidSince.after(maximalValidSince)) {

				String formattedValidSince = BCsCommonUtils.formatShortDate(
						aValidSince,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale());

				String formattedMaximalValidSince = BCsCommonUtils.formatShortDate(
						maximalValidSince,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale());

				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.VALID_SINCE,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_MAXIMALPROTOCOLVALIDSINCE,
								formattedValidSince,
								formattedMaximalValidSince),
						BCnMessageType.WARNING);
			}

		}

	}

	/**
	 * Validates the protocol responsible user group
	 *
	 * @param aCustomerEO Customer EO
	 * @param aMarketMandantEO Market/mandant EO
	 * @param aProtocolEO Protocol EO
	 * @param aProtocolState Protocol state
	 * @param aResponsibleUserGroup Responsible user group
	 * @param aResponsibleUserGroupFieldPermissionLevel Permission level
	 */
	private void validateResponsibleUserGroup(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			BCnPermissionLevel aResponsibleUserGroupFieldPermissionLevel) {

		validateValue(
				aResponsibleUserGroup,
				aProtocolEO == null ? null : aProtocolEO.getResponsibleUserGroup(),
				false,
				aResponsibleUserGroupFieldPermissionLevel,
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.RESPONSIBLE_USER_GROUP);

		if (aProtocolEO != null) {
			if (BCsObjectUtils.objectsEqual(aResponsibleUserGroup, aProtocolEO.getResponsibleUserGroup())) {
				return;
			}
		}

		BCcProtocolResponsibleUserGroups availableResponsibleUserRoles = resolveAvailableResponsibleUserGroups(
				aCustomerEO,
				aMarketMandantEO,
				aProtocolState);

		List<BCnProtocolResponsibleUserGroup> availableResponsibleUserRoleList = availableResponsibleUserRoles.getAvailableResponsibleUserGroupList();
		if ((aResponsibleUserGroup == null) && (availableResponsibleUserRoleList.isEmpty())) {
			return;
		}

		if (!availableResponsibleUserRoleList.contains(aResponsibleUserGroup)) {
			throw new BCxInvalidDataException(
					"The responsible user group [" + aResponsibleUserGroup + "] is not among the available responsible user groups!");
		}
	}

	/**
	 * Resolves the minimal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the minimal start date for the protocol
	 */
	private Date resolveProtocolMinimalValidSince(BCcProtocolEO aProtocolEO, BCnProtocolState aNewProtocolState) {
		return resolveProtocolLimitedValidSince(aProtocolEO, aNewProtocolState, e -> e.getProtocolBaseCondition().getValidSince());
	}

	/**
	 * Resolves the maximal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the maximal start date for the protocol
	 */
	private Date resolveProtocolMaximalValidSince(BCcProtocolEO aProtocolEO, BCnProtocolState aNewProtocolState) {
		return resolveProtocolLimitedValidSince(aProtocolEO, aNewProtocolState, (e) -> {
			if (BCnProtocolState.RELEASED.equals(e.getProtocolState())
					&& e.getValidSince().compareTo(BCsDateTimeUtils.createCurrentDate()) >= 0) {
				return e.getProtocolBaseCondition().getValidUntil();
			}
			else {
				return e.getValidSince();
			}
		});
	}

	/**
	 * Resolves the minimal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the minimal start date for the protocol
	 */
	private Date resolveProtocolLimitedValidSince(
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aNewProtocolState,
			Function<BCcProtocolEO, Date> aValidSinceFunction) {

		BCnProtocolState protocolState = aProtocolEO == null ? null : aProtocolEO.getProtocolState();
		protocolState = protocolState == null ? BCnProtocolState.CREATING : protocolState;

		if (aProtocolEO == null || aProtocolEO.getValidSince() == null) {
			return null;
		}
		else if (BCnProtocolState.CREATING.equals(protocolState) || BCnProtocolState.IN_PROCESS.equals(protocolState)
				|| BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState)) {
			boolean isAlreadyReleased = aProtocolEO.getProtocolHistoryCollection().stream().anyMatch(e ->
					BCnProtocolState.RELEASED.equals(e.getProtocolState())
							|| BCnProtocolState.ACTIVE.equals(e.getProtocolState()) || BCnProtocolState.EXPIRED.equals(e.getProtocolState()));
			if (isAlreadyReleased) {
				return aValidSinceFunction.apply(aProtocolEO);
			}
			else {
				return null;
			}
		}
		else if (BCnProtocolState.CANCELED.equals(protocolState) || BCnProtocolState.REFUSED.equals(protocolState)) {
			if (BCnProtocolState.IN_PROCESS.equals(aNewProtocolState) || BCnProtocolState.WAITING_FOR_FINANCE.equals(aNewProtocolState)
					|| BCnProtocolState.APPROVED_BY_FINANCE.equals(aNewProtocolState)
					|| BCnProtocolState.DENIED_BY_FINANCE.equals(aNewProtocolState)) {
				return null;
			}
			else {
				return aValidSinceFunction.apply(aProtocolEO);
			}
		}
		else {
			return aValidSinceFunction.apply(aProtocolEO);
		}
	}

	private List<BCiProtocolStateOTO> resolveAvailableProtocolStateTOList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList) {

		List<BCnProtocolState> protocolStateList = resolveAvailableProtocolStateList(
				aSessionUser,
				aCustomerEO,
				aProtocolEO,
				aValidSince,
				aValidUntil,
				aPromoCodeList);

		List<BCiProtocolStateOTO> availableProtocolStateList = new ArrayList<>();
		for (BCnProtocolState protocolState : protocolStateList) {
			availableProtocolStateList.add(resolveProtocolStateOTO(aMarketMandantEO, aCustomerEO, protocolState));
		}

		return availableProtocolStateList;
	}

	private BCiProtocolStateOTO resolveProtocolStateOTO(
			BCcMarketMandantEO aMarketMandantEO,
			BCcCustomerEO aCustomerEO,
			BCnProtocolState aProtocolState) {

		BCcProtocolResponsibleUserGroups availableResponsibleUserRoles = resolveAvailableResponsibleUserGroups(
				aCustomerEO,
				aMarketMandantEO,
				aProtocolState);

		List<BCnProtocolResponsibleUserGroup> availableResponsibleUserGroupList = availableResponsibleUserRoles.getAvailableResponsibleUserGroupList();
		BCnProtocolResponsibleUserGroup defaultResponsibleUserGroup = availableResponsibleUserRoles.getDefaultResponsibleUserGroup();

		BCiProtocolStateOTO protocolStateOTO = protocolTOHelper.fillProtocolStateOTO(
				new BCcgdProtocolStateOTO(),
				aProtocolState,
				availableResponsibleUserGroupList,
				defaultResponsibleUserGroup);

		return protocolStateOTO;
	}

	private List<BCnProtocolState> resolveAvailableProtocolStateList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList) {

		boolean overlappingProtocolExists;
		boolean masterCustomerExists;

		if (aProtocolEO != null) {
			BCnProtocolState protocolState = aProtocolEO.getProtocolState();

			if (BCnProtocolState.REFUSED.equals(protocolState)
					|| BCnProtocolState.CANCELED.equals(protocolState)) {

				/*
				 * The analysis of the overlapping protocols is necessary only for the states refused
				 * and canceled
				 */
				List<BCcProtocolEO> overlappedProtocolList = protocolTOResolver.resolveOverlappedProtocolList(
						aProtocolEO.getCustomer(),
						aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
						aProtocolEO,
						aValidSince,
						aValidUntil,
						aPromoCodeList);
				overlappingProtocolExists = !overlappedProtocolList.isEmpty();

				BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
				List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
						null,
						null,
						null,
						aCustomerEO.getCustomerId(),
						aValidSince,
						aValidUntil,
						BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

				masterCustomerExists = !customerRelationList.isEmpty();
			}
			else {
				overlappingProtocolExists = false;
				masterCustomerExists = false;
			}
		}
		else {
			overlappingProtocolExists = false;
			masterCustomerExists = false;
		}

		return protocolStateResolver.resolveAvailableProtocolStateList(
				aSessionUser,
				aCustomerEO,
				aProtocolEO,
				overlappingProtocolExists,
				masterCustomerExists);
	}

	private BCcProtocolResponsibleUserGroups resolveAvailableResponsibleUserGroups(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCnProtocolState aProtocolState) {

		BCcUserEO customerOwnerUserEO = customerTOResolver.resolveCustomerOwner(aMarketMandantEO.getMandantId(), aCustomerEO);

		return responsibleUserGroupResolver.resolveAvailableProtocolResponsibleUserGroups(
				customerOwnerUserEO,
				aProtocolState);
	}

	private BCnCustomerCareType resolveProtocolCareType(BCcCustomerEO aCustomerEO, BCcProtocolEO aProtocolEO) {

		if (aProtocolEO != null) {
			if (aProtocolEO.getKamDistrict() != null) {
				return BCnCustomerCareType.KEY_ACCOUNT_MANAGER;
			}
			if (aProtocolEO.getSalesArea() != null) {
				return BCnCustomerCareType.DEALER;
			}

			if (!BCsObjectUtils.objectsEqual(aCustomerEO, aProtocolEO.getCustomer())) {
				throw new IllegalStateException("Invalid customer/protocol context!");
			}
		}

		return aCustomerEO.getCustomerCareType();
	}

	private void validateProtocolAccountingFields(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aTcoCode,
			String aCashCcbCode,
			String aLeaserCcbCode) {

		boolean isFieldsSupported = resolveIsProtocolAccountingFieldsSupported(
				aProtocolBaseConditionEO != null ? aProtocolBaseConditionEO.getMandant() : null);

		if (!isFieldsSupported) {
			if (aTcoCode != null) {
				throw new IllegalArgumentException("TCO code must be null");
			}
			else if (aCashCcbCode != null) {
				throw new IllegalArgumentException("CCB code must be null");
			}
		}

		if (aTcoCode != null) {
			List<String> tcoCodeList = protocolTOResolver.resolveAvailableTcoCodeList(aProtocolBaseConditionEO);
			if (!tcoCodeList.contains(aTcoCode)) {
				throw new IllegalArgumentException("Unsupported TCO code");
			}
		}

		if (aProtocolBaseConditionEO == null
				|| BCnProtocolBaseConditionCcbUsageType.SHARED.equals(aProtocolBaseConditionEO.getCcbUsageType())) {
			if (!BCsObjectUtils.objectsEqual(aCashCcbCode, aLeaserCcbCode)) {
				throw new IllegalArgumentException("Invalid CCB codes. Both codes must be same!");
			}
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_STATE, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolStateModificationDataOTO getProtocolStateModificationData(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId(),
				null);
		BCnPermissionLevel protocolResponsibleUserGroupFieldPermissionLevel = protocolSecurityResolver.resolveProtocolResponsibleUserGroupFieldPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId(),
				null);
		BCnPermissionLevel protocolInternalCommentFieldPermissionLevel = protocolSecurityResolver.resolveProtocolInternalCommentFieldPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId(),
				null);

		BCcProtocolResponsibleUserGroups availableResponsibleUserRoles = resolveAvailableResponsibleUserGroups(
				protocolEO.getCustomer(),
				protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant(),
				protocolEO.getProtocolState());
		List<BCnProtocolResponsibleUserGroup> availableResponsibleUserGroupList = availableResponsibleUserRoles.getAvailableResponsibleUserGroupList();

		BCiOpportunityDataOTO opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForProtocol(protocolEO);

		BCiProtocolStateModificationDataOTO protocolStateModificationDataOTO = protocolTOHelper.fillProtocolStateModificationDataOTO(
				new BCcgdProtocolStateModificationDataOTO(),
				protocolEO,
				protocolStateFieldPermissionLevel,
				protocolResponsibleUserGroupFieldPermissionLevel,
				protocolInternalCommentFieldPermissionLevel,
				availableResponsibleUserGroupList,
				opportunityDataOTO);

		return protocolStateModificationDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_STATE, paramName = "aProtocolStateModificationDataITO.protocolId")
	public BCiProtocolStateModificationResultOTO modifyProtocolState(
			BCiProtocolStateModificationDataITO aProtocolStateModificationDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList) {

		BCiProtocolStateModificationResultOTO protocolModificationResultOTO = getTransactionalModificationExecutor().executeModification(
				() -> updateProtocolStateData(
						getSessionUser(),
						aProtocolStateModificationDataITO,
						aSkippedProtocolBusinessRuleValidationList),
				aProtocolStateModificationResultOTO -> !aProtocolStateModificationResultOTO.isSuccess());

		return protocolModificationResultOTO;

	}

	private BCcProtocolBaseConditionEO resolveEffectiveProtocolBaseCondition(
			BCcProtocolEO aProtocolEO,
			BCcProtocolTypeEO aProtocolTypeEO,
			Date aValidSince) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		boolean findNewProtocolBaseCondition;
		if (aProtocolEO != null && aProtocolEO.getProtocolId() != null) {
			BCnProtocolState protocolState = aProtocolEO.getProtocolState();
			findNewProtocolBaseCondition = protocolState.isOpen() && !protocolState.isReleased();

		}
		else {
			findNewProtocolBaseCondition = true;
		}

		if (findNewProtocolBaseCondition) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					aProtocolTypeEO.getProtocolTypeId(),
					aValidSince);
			return protocolBaseConditionEO;

		}

		return aProtocolEO.getProtocolBaseCondition();
	}

	private BCiProtocolStateModificationResultOTO updateProtocolStateData(
			BCiSessionUser aSessionUser,
			BCiProtocolStateModificationDataITO aProtocolStateModificationDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolStateModificationDataITO.getProtocolId(), LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = protocolEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				protocolEO,
				protocolTypeEO,
				protocolEO.getValidSince());

		List<BCcDataId> promoCodeIdList = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toList());

		BCnProtocolState protocolState = aProtocolStateModificationDataITO.getProtocolState();
		BCnProtocolResponsibleUserGroup responsibleUserGroup = aProtocolStateModificationDataITO.getResponsibleUserGroup();
		String internalComment = aProtocolStateModificationDataITO.getInternalComment();

		BCnPermissionLevel protocolStateFieldPermissionLevel = protocolSecurityResolver.resolveProtocolStateFieldPermissionLevel(
				aSessionUser,
				protocolEO.getProtocolId(),
				null);
		BCnPermissionLevel protocolResponsibleUserGroupFieldPermissionLevel = protocolSecurityResolver.resolveProtocolResponsibleUserGroupFieldPermissionLevel(
				aSessionUser,
				protocolEO.getProtocolId(),
				null);

		validateProtocolState(
				aSessionUser,
				customerEO,
				protocolEO,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil(),
				promoCodeIdList,
				protocolBaseConditionEO,
				protocolState,
				protocolStateFieldPermissionLevel);
		validateResponsibleUserGroup(
				customerEO,
				protocolTypeEO.getMarketMandant(),
				protocolEO,
				protocolState,
				responsibleUserGroup,
				protocolResponsibleUserGroupFieldPermissionLevel);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		protocolEO.setChangeTimestamp(aProtocolStateModificationDataITO.getChangeTimestamp());

		BCnProtocolState originalProtocolState = protocolEO.getProtocolState();
		boolean protocolStateChanged = updateValue(protocolState, originalProtocolState, protocolEO::setProtocolState, false);
		boolean isChanged = updateValue(
				responsibleUserGroup,
				protocolEO.getResponsibleUserGroup(),
				protocolEO::setResponsibleUserGroup,
				protocolStateChanged);
		isChanged = validateAndUpdateValue(
				internalComment,
				protocolEO.getInternalComment(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolInternalCommentFieldPermissionLevel(
						aSessionUser,
						protocolEO.getProtocolId(),
						null),
				BCcgFacadeTOMetadata.PROTOCOL_BASE_PROTOCOL_BASE_DATA_OTO.INTERNAL_COMMENT,
				protocolEO::setInternalComment,
				isChanged);

		if (protocolStateChanged) {
			protocolEO.setProtocolStateChangedBy(modificationContext.getModificationUser());
			protocolEO.setProtocolStateChangedAt(modificationContext.getModificationDate());
		}

		if (isChanged) {
			updateProtocolChangeInfoFields(modificationContext, protocolEO, true);

			protocolCoreService.updateCustomerProtocols(modificationContext, customerEO.getCustomerId(), false);
			customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);

			opportunityTOResolver.updateOpportunityData(aSessionUser, protocolEO, null, aProtocolStateModificationDataITO.getOpportunityId());

			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getProtocolId());
		}

		BCiProtocolStateModificationResultOTO protocolStateModificationResultOTO = resolveProtocolModificationResult(
				aSessionUser,
				modificationContext,
				protocolEO,
				originalProtocolState,
				protocolState,
				aSkippedProtocolBusinessRuleValidationList,
				(aSuccess, aBusinessRuleMessageList) -> protocolTOHelper.fillProtocolStateModificationResultOTO(
						new BCcgdProtocolStateModificationResultOTO(),
						aSuccess,
						aBusinessRuleMessageList));

		return protocolStateModificationResultOTO;
	}

	private <T> T resolveProtocolModificationResult(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aOriginalProtocolState,
			BCnProtocolState aNewProtocolState,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList,
			BiFunction<Boolean, List<BCiProtocolBusinessRuleMessageOTO>, T> aResultResolver) {

		if (!BCsObjectUtils.objectsEqual(aOriginalProtocolState, aNewProtocolState)) {
			BCcProfitabilityStudyEO profitabilityStudyEO = aProtocolEO.getCurrentProfitabilityStudy();

			if (BCnProtocolState.ACTIVE.equals(aNewProtocolState) || BCnProtocolState.RELEASED.equals(aNewProtocolState)) {
				BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = protocolCoreService.validateProtocolBusinessRules(
						aSessionUser,
						aProtocolEO.getProtocolId(),
						aSkippedProtocolBusinessRuleValidationList);
				if (!protocolBusinessRuleValidatorResult.isValid()) {
					List<BCiProtocolBusinessRuleMessageOTO> businessRuleMessageList = protocolBusinessRuleValidatorResult.getInvalidBusinessRuleList().stream()
							.map(e -> protocolTOHelper.fillProtocolBusinessRuleMessageOTO(new BCcgdProtocolBusinessRuleMessageOTO(), e))
							.collect(Collectors.toList());

					T result = aResultResolver.apply(false, businessRuleMessageList);
					return result;
				}
				if (profitabilityStudyEO != null && BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
					getExternalSystemNotifier().notifyExternalSystem(
							BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION,
							profitabilityStudyEO.getProfitabilityStudyId());
				}
				BCcFinancialApprovalEO financialApprovalEO = aProtocolEO.getCurrentFinancialApproval();
				if (financialApprovalEO != null && financialApprovalEO.getFinancialApprovalState().isOpen()) {
					protocolCoreService.invalidateCurrentProtocolFinancialApproval(aModificationContext, aProtocolEO.getProtocolId(), null);
				}
			}
			if (BCnProtocolState.CANCELED.equals(aNewProtocolState)) {
				if (profitabilityStudyEO != null) {
					if (!BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
						protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(
								aSessionUser,
								aModificationContext,
								aProtocolEO.getProtocolId());
					}
					else {
						getExternalSystemNotifier().notifyExternalSystem(
								BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION,
								profitabilityStudyEO.getProfitabilityStudyId());
					}
				}
				protocolCoreService.invalidateCurrentProtocolFinancialApproval(aModificationContext, aProtocolEO.getProtocolId(), null);
			}

		}

		return aResultResolver.apply(true, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_DEALER_ACCESS_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDealerAccessDataOTO getProtocolDealerAccessData(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnPermissionLevel protocolDealerAccessDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolDealerAccessDataModificationPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId());

		List<BCiProtocolDealerAccessItemOTO> dealerList = protocolEO.getProtocolDealerAccessCollection().stream()
				.filter(BCcProtocolDealerAccessEO::isParticularDealer)
				.map(e -> {
					BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(
							protocolEO,
							e.getEffectiveValidSince(),
							e.getEffectiveValidUntil(),
							e.isDeleted());

					Date minimalValidSince = resolveProtocolDealerAccessMinimalValidSince(protocolEO);
					Date maximalValidUntil = resolveProtocolDealerAccessMaximalValidUntil(protocolEO);

					boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
							e,
							protocolEO,
							e.getValidSince(),
							e.getValidUntil());

					BCnPermissionLevel dealerAccessDeactivationPermissionLevel = resolveProtocolDealerAccessDeactivationPermissionLevel(
							e,
							protocolDealerAccessDataModificationPermissionLevel);
					BCnPermissionLevel dealerAccessRemovalPermissionLevel = resolveProtocolDealerAccessRemovalPermissionLevel(
							e,
							protocolDealerAccessDataModificationPermissionLevel);

					return protocolTOHelper.fillProtocolDealerAccessItemOTO(
							new BCcgdProtocolDealerAccessItemOTO(),
							aDealerInfoOTO -> dealerTOResolver.getDealerInfo(sessionUser, e.getDealer(), aDealerInfoOTO),
							e,
							minimalValidSince,
							maximalValidUntil,
							isDefaultValidityPeriod,
							state,
							dealerAccessDeactivationPermissionLevel,
							dealerAccessRemovalPermissionLevel);

				})
				.collect(Collectors.toList());

		List<BCnProtocolDealerAccessType> availableProtocolDealerAccessTypes = resolveAvailableProtocolDealerAccessTypeList(protocolEO);
		BCiOpportunityDataOTO opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForProtocol(protocolEO);

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = protocolTOHelper.fillProtocolDealerAccessDataOTO(
				new BCcgdProtocolDealerAccessDataOTO(),
				protocolEO,
				dealerList,
				availableProtocolDealerAccessTypes,
				protocolDealerAccessDataModificationPermissionLevel,
				opportunityDataOTO);
		return protocolDealerAccessDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, paramName = "aChangedProtocolDealerAccessDataITO.protocolId")
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = "aChangedProtocolDealerAccessDataITO.protocolId")
	public BCiModificationResultOTO modifyProtocolDealerAccessData(
			BCiChangedProtocolDealerAccessDataITO aChangedProtocolDealerAccessDataITO,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* Data loading */
		BCcDataId protocolId = aChangedProtocolDealerAccessDataITO.getProtocolId();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(protocolId, LockMode.PESSIMISTIC_WRITE);

		Map<BCcDataId, BCcProtocolDealerAccessEO> protocolDealerAccessMap = protocolEO.getProtocolDealerAccessCollection().stream()
				.collect(Collectors.toMap(e -> e.getDealer().getDealerId(), e -> e));

		if (!aForceUpdate) {
			boolean isValid;
			if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(aChangedProtocolDealerAccessDataITO.getProtocolDealerAccessType())) {
				isValid = validateProtocolValidityDependentDataInconsistencies(
						aChangedProtocolDealerAccessDataITO.getDealerList(),
						BCiProtocolDealerAccessItemITO::getDealerId,
						BCiProtocolDealerAccessItemITO::getValidSince,
						BCiProtocolDealerAccessItemITO::getValidUntil,
						protocolDealerAccessMap);
			}
			else {
				List<BCcProtocolDealerAccessEO> particularProtocolDealerAccessList = protocolEO.getProtocolDealerAccessCollection().stream()
						.filter(BCcProtocolDealerAccessEO::isParticularDealer)
						.collect(Collectors.toList());
				isValid = validateProtocolValidityDependentDataInconsistencies(
						particularProtocolDealerAccessList,
						e -> e.getDealer().getDealerId(),
						e -> null,
						e -> null,
						protocolDealerAccessMap);
			}

			if (!isValid) {

				BCiMessageOTO messageOTO = protocolTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLDEALERACCESSINCONSISTENIES));

				BCiModificationResultOTO modificationResultOTO = protocolTOHelper.fillModificationResultOTO(
						new BCcgdModificationResultOTO(),
						false,
						messageOTO);

				return modificationResultOTO;
			}
		}

		protocolEO.setChangeTimestamp(aChangedProtocolDealerAccessDataITO.getChangeTimestamp());

		updateProtocolDealerAccessData(sessionUser, protocolEO, aChangedProtocolDealerAccessDataITO, protocolDealerAccessMap);

		opportunityTOResolver.updateOpportunityData(sessionUser, protocolEO, null, aChangedProtocolDealerAccessDataITO.getOpportunityId());

		BCiModificationResultOTO modificationResultOTO = protocolTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);
		return modificationResultOTO;
	}

	/**
	 * Updates protocol dealer access data
	 *
	 * @param aSessionUser session user
	 * @param aProtocolEO Protocol EO
	 * @param aProtocolDealerAccessDataITO Source data
	 * @param aProtocolDealerAccessMap protocol dealer access map
	 */
	private void updateProtocolDealerAccessData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCiProtocolDealerAccessDataITO aProtocolDealerAccessDataITO,
			Map<BCcDataId, BCcProtocolDealerAccessEO> aProtocolDealerAccessMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		validateProtocolDealerAccessData(aProtocolEO, aProtocolDealerAccessDataITO);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean protocolDataChanged = updateValue(
				aProtocolDealerAccessDataITO.getProtocolDealerAccessType(),
				aProtocolEO.getProtocolDealerAccessType(),
				aProtocolEO::setProtocolDealerAccessType,
				false);
		if (protocolDataChanged) {
			updateProtocolChangeInfoFields(modificationContext, aProtocolEO, true);
		}

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();

		List<BCiProtocolDealerAccessItemITO> dealerList = aProtocolDealerAccessDataITO.getDealerList();

		Set<BCcDataId> processedDealerIdSet = new HashSet<>();
		for (BCiProtocolDealerAccessItemITO dealerAccessItemITO : dealerList) {
			BCcDataId dealerId = dealerAccessItemITO.getDealerId();
			if (!processedDealerIdSet.add(dealerId)) {
				throw new IllegalArgumentException("The dealer [" + dealerId + "] is duplicated in the list!");
			}

			boolean dealerAccessDataChanged = false;
			BCcProtocolDealerAccessEO protocolDealerAccessEO = aProtocolDealerAccessMap.remove(dealerId);

			boolean isDeleted = dealerAccessItemITO.getValidSince() == null || dealerAccessItemITO.getValidUntil() == null;
			Date validSince;
			Date validUntil;
			if (isDeleted) {
				validSince = protocolDealerAccessEO != null ? protocolDealerAccessEO.getValidSince() : null;
				validUntil = protocolDealerAccessEO != null ? protocolDealerAccessEO.getValidUntil() : null;
			}
			else {
				Date normalizeValidSince = normalizeValidSince(dealerAccessItemITO.getValidSince());
				Date normalizedValidUntil = normalizeValidUntil(dealerAccessItemITO.getValidUntil());
				boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
						protocolDealerAccessEO,
						aProtocolEO,
						normalizeValidSince,
						normalizedValidUntil);

				if (isDefaultValidityPeriod) {
					validSince = null;
					validUntil = null;
				}
				else {
					validSince = normalizeValidSince;
					validUntil = normalizedValidUntil;
				}
			}

			if (protocolDealerAccessEO == null) {

				BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);

				validateProtocolDealerAccess(marketMandantEO, dealerEO);

				if (isDeleted) {
					throw new IllegalArgumentException("Can not terminate new dealer access!");
				}

				protocolDealerAccessEO = new BCcProtocolDealerAccessEO();
				protocolDealerAccessEO.setProtocol(aProtocolEO);
				protocolDealerAccessEO.setDealer(dealerEO);
			}

			if (!BCsObjectUtils.objectsEqual(validSince, protocolDealerAccessEO.getValidSince())
					|| !BCsObjectUtils.objectsEqual(validUntil, protocolDealerAccessEO.getValidUntil())) {

				validateProtocolDealerAccessValidity(protocolDealerAccessEO.getProtocol(), validSince, validUntil);

				dealerAccessDataChanged = true;
				protocolDealerAccessEO.setValidSince(validSince);
				protocolDealerAccessEO.setValidUntil(validUntil);
			}

			if (!protocolDealerAccessEO.isParticularDealer()) {
				dealerAccessDataChanged = true;
				protocolDealerAccessEO.setParticularDealer(true);
				protocolDealerAccessEO.setValidSince(null);
				protocolDealerAccessEO.setValidUntil(null);
			}

			if (!BCsObjectUtils.objectsEqual(isDeleted, protocolDealerAccessEO.isDeleted())) {
				if (isDeleted) {
					BCnPermissionLevel permissionLevel = resolveProtocolDealerAccessDeactivationPermissionLevel(
							protocolDealerAccessEO,
							BCnPermissionLevel.ENABLED);
					if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
						throw new IllegalArgumentException(
								"Protocol dealerAccess [" + protocolDealerAccessEO.getProtocolDealerAccessId() + "] can't be removed!");
					}
				}
				dealerAccessDataChanged = true;
				protocolDealerAccessEO.setDeleted(isDeleted);
			}

			if (protocolDealerAccessEO.getProtocolDealerAccessId() == null) {
				dealerAccessDataChanged = true;
				protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);
			}

			if (dealerAccessDataChanged) {
				protocolCoreService.generateProtocolDealerAccessHistory(modificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getDataId());
			}

		}

		for (BCcProtocolDealerAccessEO protocolDealerAccessEO : aProtocolDealerAccessMap.values()) {
			if (!protocolDealerAccessEO.isParticularDealer()) {
				continue;
			}

			BCnPermissionLevel removalPermissionLevel = resolveProtocolDealerAccessRemovalPermissionLevel(
					protocolDealerAccessEO,
					BCnPermissionLevel.ENABLED);
			if (BCnPermissionLevel.ENABLED.equals(removalPermissionLevel)) {
				protocolDealerAccessEO.setDeleted(true);

				protocolCoreService.generateProtocolDealerAccessHistory(modificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
				protocolDAO.deleteProtocolDealerAccess(protocolDealerAccessEO);
			}
			else if (!protocolDealerAccessEO.isDeleted()) {
				if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(aProtocolEO.getProtocolDealerAccessType())
						&& protocolDealerAccessEO.isParticularDealer()) {
					throw new IllegalStateException("Silent deactivation is not possible for this access type!");
				}

				BCnPermissionLevel deactivationPermissionLevel = resolveProtocolDealerAccessDeactivationPermissionLevel(
						protocolDealerAccessEO,
						BCnPermissionLevel.ENABLED);
				if (!BCnPermissionLevel.ENABLED.equals(deactivationPermissionLevel)) {
					throw new IllegalArgumentException(
							"It is not possible to deactivate dealer access [" + protocolDealerAccessEO.getDealer().getDealerId() + "]!");
				}

				protocolDealerAccessEO.setDeleted(true);

				protocolCoreService.generateProtocolDealerAccessHistory(modificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
						protocolDealerAccessEO.getDataId());
			}
		}

		protocolDAO.flush();
		protocolCoreService.updateProtocolDealerAccesses(modificationContext, aProtocolEO.getProtocolId());
	}

	/**
	 * Resolves the list of available protocol dealer access types
	 *
	 * @param aProtocolEO the protocol
	 * @return the list of available protocol dealer access types
	 */
	private List<BCnProtocolDealerAccessType> resolveAvailableProtocolDealerAccessTypeList(BCcProtocolEO aProtocolEO) {
		return protocolTOResolver.resolveAvailableProtocolDealerAccessTypeList(aProtocolEO.getProtocolBaseCondition(), aProtocolEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForNewDealerAccess(BCcDataId aProtocolId, BCcDataId aDealerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = resolveProtocolDealerAccessItemForNewDealerAccess(
				getSessionUser(),
				protocolEO,
				aDealerId,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil());

		return protocolDealerAccessItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForModifiedDealerAccess(
			BCcDataId aProtocolId,
			BCcDataId aDealerId,
			Date aValidSince,
			Date aValidUntil) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (aValidSince == null && aValidUntil == null) {
			throw new IllegalArgumentException("At least one date must be not null!");
		}

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		Date normalizedValidSince = normalizeValidSince(BCsCommonUtils.coalesce(aValidSince, protocolEO.getValidSince()));
		Date normalizedValidUntil = normalizeValidSince(BCsCommonUtils.coalesce(aValidUntil, protocolEO.getValidUntil()));
		validateProtocolDealerAccessValidity(protocolEO, normalizedValidSince, normalizedValidUntil);

		BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDAO.findProtocolDealerAccess(aProtocolId, aDealerId);
		if (protocolDealerAccessEO == null) {
			BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = resolveProtocolDealerAccessItemForNewDealerAccess(
					sessionUser,
					protocolEO,
					aDealerId,
					normalizedValidSince,
					normalizedValidUntil);
			return protocolDealerAccessItemOTO;
		}

		Date minimalValidSince = resolveProtocolDealerAccessMinimalValidSince(protocolEO);
		Date maximalValidUntil = resolveProtocolDealerAccessMaximalValidUntil(protocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
				protocolDealerAccessEO,
				protocolEO,
				normalizedValidSince,
				normalizedValidUntil);
		BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(
				protocolEO,
				normalizedValidSince,
				normalizedValidUntil,
				false);

		BCnPermissionLevel dealerAccessDeactivationPermissionLevel = resolveProtocolDealerAccessDeactivationPermissionLevel(
				protocolDealerAccessEO,
				BCnPermissionLevel.ENABLED);
		BCnPermissionLevel dealerAccessRemovalPermissionLevel = resolveProtocolDealerAccessRemovalPermissionLevel(
				protocolDealerAccessEO,
				BCnPermissionLevel.ENABLED);

		BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = protocolTOHelper.fillProtocolDealerAccessItemOTO(
				new BCcgdProtocolDealerAccessItemOTO(),
				aDealerInfoOTO -> dealerTOResolver.getDealerInfo(sessionUser, protocolDealerAccessEO.getDealer(), aDealerInfoOTO),
				normalizedValidSince,
				normalizedValidUntil,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				state,
				dealerAccessDeactivationPermissionLevel,
				dealerAccessRemovalPermissionLevel);

		return protocolDealerAccessItemOTO;
	}

	private BCiProtocolDealerAccessItemOTO resolveProtocolDealerAccessItemForNewDealerAccess(
			BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO,
			BCcDataId aDealerId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();
		validateProtocolDealerAccess(marketMandantEO, dealerEO);

		Date minimalValidSince = resolveProtocolDealerAccessMinimalValidSince(aProtocolEO);
		Date maximalValidUntil = resolveProtocolDealerAccessMaximalValidUntil(aProtocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(null, aProtocolEO, aValidSince, aValidUntil);
		BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(null, aValidSince, aValidUntil, false);

		return protocolTOHelper.fillProtocolDealerAccessItemOTO(
				new BCcgdProtocolDealerAccessItemOTO(),
				aDealerInfoOTO -> dealerTOResolver.getDealerInfo(aSessionUser, dealerEO, aDealerInfoOTO),
				aValidSince,
				aValidUntil,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				state,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.ENABLED);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForDeactivatedDealerAccess(BCcDataId aProtocolId, BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDAO.findProtocolDealerAccess(aProtocolId, aDealerId);

		if (protocolDealerAccessEO == null) {
			throw new IllegalArgumentException("No dealerAccess!");
		}

		BCcProtocolEO protocolEO = protocolDealerAccessEO.getProtocol();

		Date minimalValidSince = resolveProtocolDealerAccessMinimalValidSince(protocolEO);
		Date maximalValidUntil = resolveProtocolDealerAccessMaximalValidUntil(protocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
				protocolDealerAccessEO,
				protocolDealerAccessEO.getProtocol(),
				protocolDealerAccessEO.getValidSince(),
				protocolDealerAccessEO.getValidUntil());

		BCnPermissionLevel dealerAccessDeactivationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel dealerAccessRemovalPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = protocolTOHelper.fillProtocolDealerAccessItemOTO(
				new BCcgdProtocolDealerAccessItemOTO(),
				aDealerInfoOTO -> dealerTOResolver.getDealerInfo(
						sessionUser,
						protocolDealerAccessEO.getDealer(),
						aDealerInfoOTO),
				protocolDealerAccessEO,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				BCnDataLifecycleState.DELETED,
				dealerAccessDeactivationPermissionLevel,
				dealerAccessRemovalPermissionLevel);

		return protocolDealerAccessItemOTO;
	}

	/**
	 * Validates protocol dealer access data
	 *
	 * @param aProtocolEO The protocol
	 * @param aProtocolDealerAccessDataITO The source data
	 */
	private void validateProtocolDealerAccessData(BCcProtocolEO aProtocolEO, BCiProtocolDealerAccessDataITO aProtocolDealerAccessDataITO) {

		List<BCnProtocolDealerAccessType> availableProtocolDealerAccessTypeList = resolveAvailableProtocolDealerAccessTypeList(aProtocolEO);

		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolDealerAccessDataITO.getProtocolDealerAccessType();
		if (!availableProtocolDealerAccessTypeList.contains(protocolDealerAccessType)) {
			throw new BCxInvalidDataException("The dealer access type [" + protocolDealerAccessType + "] is not among available types!");
		}

		List<BCiProtocolDealerAccessItemITO> dealerList = aProtocolDealerAccessDataITO.getDealerList();

		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {
			if (dealerList.isEmpty()) {
				if (availableProtocolDealerAccessTypeList.size() != 1) {
					throw new BCxInvalidDataException("The dealer access type is [" + protocolDealerAccessType + "] but the dealer list is empty!");
				}
			}
		}
		else {
			if (!dealerList.isEmpty()) {
				throw new BCxInvalidDataException(
						"The dealer access type is [" + protocolDealerAccessType + "] but the dealer list is not empty!");
			}
		}
	}

	/**
	 * Validates protocol dealer access
	 *
	 * @param aMarketMandantEO the protocol market mandant
	 * @param aDealerEO the dealer
	 */
	private void validateProtocolDealerAccess(
			BCcMarketMandantEO aMarketMandantEO,
			BCcDealerEO aDealerEO) {

		if (!BCsObjectUtils.objectsEqual(aDealerEO.getMarketMandant(), aMarketMandantEO)) {
			throw new IllegalArgumentException(
					"The dealer [" + aDealerEO.getDealerId() + "] doesn't belong to the same market mandant context as the protocol!");
		}

	}

	/**
	 * Validates the protocol dealer access"validity period"
	 *
	 * @param aProtocolEO the protocol dealerAccess
	 * @param aValidSince valid since
	 * @param aValidUntil the valid until
	 */
	private void validateProtocolDealerAccessValidity(BCcProtocolEO aProtocolEO, Date aValidSince, Date aValidUntil) {

		if (aValidSince == null && aValidUntil == null) {
			return;
		}

		if (aValidSince == null || aValidUntil == null) {
			throw new IllegalArgumentException("Valid dates can not be null!");
		}

		Date minimalDate = resolveProtocolDealerAccessMinimalValidSince(aProtocolEO);
		Date maximalDate = resolveProtocolDealerAccessMaximalValidUntil(aProtocolEO);

		validateDate(aValidSince, minimalDate, aValidUntil, BCcgFacadeTOMetadata.PROTOCOL_DEALER_PROTOCOL_DEALER_ACCESS_ITEM_ITO.VALID_SINCE);
		validateDate(aValidUntil, aValidSince, maximalDate, BCcgFacadeTOMetadata.PROTOCOL_DEALER_PROTOCOL_DEALER_ACCESS_ITEM_ITO.VALID_UNTIL);

	}

	/**
	 * Resolves the minimal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the minimal start date for the protocol
	 */
	private Date resolveProtocolDealerAccessMinimalValidSince(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getValidSince();
	}

	/**
	 * Resolves the maximal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the maximal start date for the protocol
	 */
	private Date resolveProtocolDealerAccessMaximalValidUntil(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getValidUntil();
	}

	private BCnPermissionLevel resolveProtocolDealerAccessRemovalPermissionLevel(
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO,
			BCnPermissionLevel aProtocolDealerAccessDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aProtocolDealerAccessDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aProtocolDealerAccessEO.isExported() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolveProtocolDealerAccessDeactivationPermissionLevel(
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO,
			BCnPermissionLevel aProtocolDealerAccessDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aProtocolDealerAccessDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aProtocolDealerAccessEO.isExported() ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			BCcDataId aProtocolId,
			String aSearchPattern,
			List<BCcDataId> aExcludedDealerIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				marketMandantEO.getMarketMandantId(),
				aExcludedDealerIdList,
				null,
				null,
				null,
				true,
				aSearchPattern,
				false);

		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_LEASER_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolLeaserDataOTO getProtocolLeaserData(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCnPermissionLevel protocolLeaserDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolLeaserDataModificationPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId());
		BCnPermissionLevel protocolLeaserAddingPermissionLevel = protocolSecurityResolver.resolveProtocolLeaserAddingPermissionLevel(
				sessionUser,
				protocolEO.getProtocolId());

		List<BCiProtocolLeaserItemOTO> protocolLeaserList = protocolEO.getProtocolLeaserCollection().stream()
				.map(e -> {
					BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(
							protocolEO,
							e.getEffectiveValidSince(),
							e.getEffectiveValidUntil(),
							e.isDeleted());

					Date minimalValidSince = resolveProtocolLeaserMinimalValidSince(protocolEO);
					Date maximalValidUntil = resolveProtocolLeaserMaximalValidUntil(protocolEO);

					boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
							e,
							protocolEO,
							e.getValidSince(),
							e.getValidUntil());

					String tcoCode = protocolCoreService.resolveProtocolLeaserTcoCode(
							protocolEO.getProtocolId(),
							e.getCustomerLeaser().getLeaserCustomer().getCustomerId());

					BCnPermissionLevel leaserDeactivationPermissionLevel = resolveProtocolLeaserDeactivationPermissionLevel(
							e,
							protocolLeaserDataModificationPermissionLevel);
					BCnPermissionLevel leaserRemovalPermissionLevel = resolveProtocolLeaserRemovalPermissionLevel(
							e,
							protocolLeaserDataModificationPermissionLevel);

					return protocolTOHelper.fillProtocolLeaserItemOTO(
							new BCcgdProtocolLeaserItemOTO(),
							e,
							minimalValidSince,
							maximalValidUntil,
							isDefaultValidityPeriod,
							state,
							tcoCode,
							leaserDeactivationPermissionLevel, leaserRemovalPermissionLevel);
				})
				.collect(Collectors.toList());

		boolean isProtocolAccountingFieldsSupported = resolveIsProtocolAccountingFieldsSupported(protocolEO.getMandant());
		BCnPermissionLevel protocolLeaserTcoCodeFieldPermissionLevel = isProtocolAccountingFieldsSupported
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = protocolTOHelper.fillProtocolLeaserDataOTO(
				new BCcgdProtocolLeaserDataOTO(),
				protocolEO,
				protocolLeaserList,
				protocolLeaserTcoCodeFieldPermissionLevel,
				protocolLeaserDataModificationPermissionLevel,
				protocolLeaserAddingPermissionLevel);
		return protocolLeaserDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_LEASER_DATA, paramName = "aChangedProtocolLeaserDataITO.protocolId")
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = "aChangedProtocolLeaserDataITO.protocolId")
	public BCiModificationResultOTO modifyProtocolLeaserData(
			BCiChangedProtocolLeaserDataITO aChangedProtocolLeaserDataITO,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* Data loading */
		BCcDataId protocolId = aChangedProtocolLeaserDataITO.getProtocolId();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(protocolId, LockMode.PESSIMISTIC_WRITE);

		Collection<BCcProtocolLeaserEO> protocolLeaserCollection = protocolEO.getProtocolLeaserCollection();
		Map<BCcDataId, BCcProtocolLeaserEO> protocolLeaserMap = protocolLeaserCollection.stream()
				.collect(Collectors.toMap(e -> e.getCustomerLeaser().getLeaserCustomer().getCustomerId(), e -> e));

		if (!aForceUpdate) {
			boolean isValid = validateProtocolValidityDependentDataInconsistencies(
					aChangedProtocolLeaserDataITO.getLeaserList(),
					BCiProtocolLeaserItemITO::getLeaserId,
					BCiProtocolLeaserItemITO::getValidSince,
					BCiProtocolLeaserItemITO::getValidUntil,
					protocolLeaserMap);
			if (!isValid) {

				BCiMessageOTO messageOTO = protocolTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FACADE_PROTOCOLLEASERINCONSISTENIES));

				BCiModificationResultOTO modificationResultOTO = protocolTOHelper.fillModificationResultOTO(
						new BCcgdModificationResultOTO(),
						false,
						messageOTO);

				return modificationResultOTO;
			}
		}

		protocolEO.setChangeTimestamp(aChangedProtocolLeaserDataITO.getChangeTimestamp());

		BCiMessageOTO messageOTO = updateProtocolLeaserData(sessionUser, protocolEO, aChangedProtocolLeaserDataITO, protocolLeaserMap);

		BCiModificationResultOTO modificationResultOTO = protocolTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				messageOTO);

		return modificationResultOTO;
	}

	/**
	 * Updates protocol leaser data
	 *
	 * @param aSessionUser session user
	 * @param aProtocolEO Protocol EO
	 * @param aProtocolLeaserDataITO Source data
	 * @param aProtocolLeaserMap protocol leaser map
	 */
	private BCiMessageOTO updateProtocolLeaserData(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCiProtocolLeaserDataITO aProtocolLeaserDataITO,
			Map<BCcDataId, BCcProtocolLeaserEO> aProtocolLeaserMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		validateProtocolLeaserData(aProtocolLeaserDataITO);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getMarketMandant();

		List<BCiProtocolLeaserItemITO> leaserList = aProtocolLeaserDataITO.getLeaserList();
		Set<BCcDataId> processedLeaserIdSet = new HashSet<>();

		BCnPermissionLevel protocolLeaserAddingPermissionLevel = null;
		Set<BCcCustomerLeaserEO> refreshCustomerLeaserSet = new HashSet<>();

		boolean captiveLeaserChanged = false;

		for (BCiProtocolLeaserItemITO leaserItemITO : leaserList) {
			BCcDataId leaserId = leaserItemITO.getLeaserId();
			if (!processedLeaserIdSet.add(leaserId)) {
				throw new IllegalArgumentException("The leaser [" + leaserId + "] is duplicated in the list!");
			}

			boolean leaserDataChanged = false;
			BCcProtocolLeaserEO protocolLeaserEO = aProtocolLeaserMap.remove(leaserId);

			boolean isDeleted = leaserItemITO.getValidSince() == null || leaserItemITO.getValidUntil() == null;
			Date validSince;
			Date validUntil;
			if (isDeleted) {
				validSince = protocolLeaserEO != null ? protocolLeaserEO.getValidSince() : null;
				validUntil = protocolLeaserEO != null ? protocolLeaserEO.getValidUntil() : null;
			}
			else {
				Date normalizeValidSince = normalizeValidSince(leaserItemITO.getValidSince());
				Date normalizedValidUntil = normalizeValidUntil(leaserItemITO.getValidUntil());
				boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
						protocolLeaserEO,
						aProtocolEO,
						normalizeValidSince,
						normalizedValidUntil);

				if (isDefaultValidityPeriod) {
					validSince = null;
					validUntil = null;
				}
				else {
					validSince = normalizeValidSince;
					validUntil = normalizedValidUntil;
				}
			}

			Date effectiveValidSince = BCsCommonUtils.coalesce(validSince, aProtocolEO.getValidSince());
			Date effectiveValidUntil = BCsCommonUtils.coalesce(validUntil, aProtocolEO.getValidUntil());

			BCcCustomerEO customerEO = customerDAO.getCustomer(leaserId, LockMode.NONE);
			BCcDataId customerLeaserId = customerCoreService.findOrCreateCustomerLeaser(
					aProtocolEO.getCustomer().getCustomerId(),
					customerEO.getCustomerId(),
					marketMandantEO.getMarketMandantId(),
					effectiveValidSince,
					effectiveValidUntil);
			BCcCustomerLeaserEO customerLeaserEO = customerDAO.getCustomerLeaser(customerLeaserId, LockMode.NONE);

			if (protocolLeaserEO == null) {

				if (protocolLeaserAddingPermissionLevel == null) {
					protocolLeaserAddingPermissionLevel = protocolSecurityResolver.resolveProtocolLeaserAddingPermissionLevel(
							aSessionUser,
							aProtocolEO.getProtocolId());
				}

				if (isDeleted) {
					throw new IllegalArgumentException("Can not terminate new leaser!");
				}

				validateProtocolLeaser(marketMandantEO.getMarket(), customerEO, protocolLeaserAddingPermissionLevel);

				protocolLeaserEO = new BCcProtocolLeaserEO();
				protocolLeaserEO.setProtocol(aProtocolEO);
				protocolLeaserEO.setCustomerLeaser(customerLeaserEO);
			}

			if (!BCsObjectUtils.objectsEqual(validSince, protocolLeaserEO.getValidSince())
					|| !BCsObjectUtils.objectsEqual(validUntil, protocolLeaserEO.getValidUntil())) {

				validateProtocolLeaserValidity(protocolLeaserEO.getProtocol(), validSince, validUntil);

				leaserDataChanged = true;
				protocolLeaserEO.setValidSince(validSince);
				protocolLeaserEO.setValidUntil(validUntil);
			}

			if (!BCsObjectUtils.objectsEqual(isDeleted, protocolLeaserEO.isDeleted())) {
				if (isDeleted) {
					BCnPermissionLevel permissionLevel = resolveProtocolLeaserDeactivationPermissionLevel(
							protocolLeaserEO,
							BCnPermissionLevel.ENABLED);
					if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
						throw new IllegalArgumentException(
								"Protocol leaser [" + protocolLeaserEO.getProtocolLeaserId() + "] can't be removed!");
					}
					refreshCustomerLeaserSet.add(protocolLeaserEO.getCustomerLeaser());
				}

				leaserDataChanged = true;
				protocolLeaserEO.setDeleted(isDeleted);
				if (BCnCustomerLeaserType.CAPTIVE.equals(protocolLeaserEO.getCustomerLeaser().getLeaserCustomer().getLeaserType())) {
					captiveLeaserChanged = true;
				}
			}

			if (!isDeleted) {

				if (customerLeaserEO.isDeleted() || effectiveValidSince.before(customerLeaserEO.getValidSince())) {
					customerLeaserEO.setValidSince(effectiveValidSince);
				}

				if (customerLeaserEO.isDeleted() || effectiveValidUntil.after(customerLeaserEO.getValidUntil())) {
					customerLeaserEO.setValidUntil(effectiveValidUntil);
				}
				customerLeaserEO.setDeleted(false);
			}

			if (protocolLeaserEO.getProtocolLeaserId() == null) {
				leaserDataChanged = true;
				protocolDAO.insertProtocolLeaser(protocolLeaserEO);

				if (BCnCustomerLeaserType.CAPTIVE.equals(protocolLeaserEO.getCustomerLeaser().getLeaserCustomer().getLeaserType())) {
					captiveLeaserChanged = true;
				}
			}

			if (leaserDataChanged) {
				protocolCoreService.generateProtocolLeaserHistory(modificationContext, protocolLeaserEO.getProtocolLeaserId());
				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE,
						protocolLeaserEO.getProtocolLeaserId());
			}
		}

		for (BCcProtocolLeaserEO protocolLeaserEO : aProtocolLeaserMap.values()) {
			BCnPermissionLevel permissionLevel = resolveProtocolLeaserRemovalPermissionLevel(
					protocolLeaserEO,
					BCnPermissionLevel.ENABLED);
			BCcCustomerLeaserEO customerLeaserEO = protocolLeaserEO.getCustomerLeaser();
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new IllegalArgumentException(
						"Leaser [" + customerLeaserEO.getLeaserCustomer().getCustomerId() + "] can't be removed!");
			}

			protocolLeaserEO.setDeleted(true);
			protocolCoreService.generateProtocolLeaserHistory(modificationContext, protocolLeaserEO.getProtocolLeaserId());

			refreshCustomerLeaserSet.add(customerLeaserEO);
			protocolDAO.deleteProtocolLeaser(protocolLeaserEO);
			if (BCnCustomerLeaserType.CAPTIVE.equals(customerLeaserEO.getLeaserCustomer().getLeaserType())) {
				captiveLeaserChanged = true;
			}
		}

		aProtocolEO.setLeaserMandatory(aProtocolLeaserDataITO.isLeaserMandatory());

		if (!refreshCustomerLeaserSet.isEmpty()) {
			protocolDAO.flush();

			for (BCcCustomerLeaserEO customerLeaserEO : refreshCustomerLeaserSet) {

				Date validSince = protocolDAO.getMinimalProtocolLeaserValidSince(customerLeaserEO.getCustomerLeaserId());
				Date validUntil = protocolDAO.getMaximalProtocolLeaserValidUntil(customerLeaserEO.getCustomerLeaserId());

				if (validSince == null || validUntil == null) {
					boolean isExported = BCsCommonDaoUtils.isDataExported(customerLeaserEO.getExternalCustomerLeaserCollection());
					if (isExported) {
						customerLeaserEO.setDeleted(true);
						getLog().warn(
								"There are no protocol leaser records for the customer leaser [" + customerLeaserEO.getCustomerLeaserId() + "]!");
					}
					else {
						customerDAO.deleteCustomerLeaser(customerLeaserEO);
					}

				}
				else {
					customerLeaserEO.setValidSince(validSince);
					customerLeaserEO.setValidUntil(validUntil);
				}
			}

		}

		BCiMessageOTO messageTO = null;
		if (captiveLeaserChanged) {

			BCnProtocolFinancingType protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(aProtocolEO.getProtocolId());

			switch (protocolFinancingType) {
			case CASH_PROTOCOL:
				messageTO = protocolTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.INFO,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_SETF2MSTATUSNOF2MLPROTOCOL,
								BCsLocalizator.getText(BCnProtocolFinancingType.CASH_PROTOCOL.getLocalizationKey())));
				break;
			case CAN_BE_F2M_PROTOCOL:
				messageTO = protocolTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.INFO,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_SETF2MSTATUSCANBEF2MLPROTOCOL,
								BCsLocalizator.getText(BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.getLocalizationKey())));
				break;
			case F2M_PROTOCOL:
				messageTO = protocolTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.INFO,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOL_FACADE_SETF2MSTATUSF2MLPROTOCOL,
								BCsLocalizator.getText(BCnProtocolFinancingType.F2M_PROTOCOL.getLocalizationKey())));
				break;
			default:
				throw new IllegalStateException("Unknown protocol financing type: " + protocolFinancingType);
			}

			boolean protocolDataChanged = updateValue(
					protocolFinancingType,
					aProtocolEO.getProtocolFinancingType(),
					aProtocolEO::setProtocolFinancingType,
					false);

			if (protocolDataChanged) {
				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
				BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
				aProtocolEO.setChangedBy(userEO);
				aProtocolEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());

				protocolCoreService.generateProtocolHistory(aProtocolEO.getProtocolId());
			}
		}

		return messageTO;
	}

	/**
	 * Validates protocol leaser data
	 *
	 * @param aProtocolLeaserDataITO The source data
	 */
	private void validateProtocolLeaserData(BCiProtocolLeaserDataITO aProtocolLeaserDataITO) {

		if (aProtocolLeaserDataITO.isLeaserMandatory()) {
			List<BCiProtocolLeaserItemITO> leaserList = aProtocolLeaserDataITO.getLeaserList();
			if (leaserList.isEmpty()) {
				throw new BCxInvalidDataException("The leaser mandantory flag is set to TRUE but the leaser list is empty!");
			}
		}
	}

	/**
	 * Validates protocol leaser
	 *
	 * @param aMarketEO the protocol market
	 * @param aCustomerEO the leaser (customer)
	 * @param aProtocolLeaserAddingPermissionLevel the permission level
	 */
	private void validateProtocolLeaser(
			BCcMarketEO aMarketEO,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aProtocolLeaserAddingPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aProtocolLeaserAddingPermissionLevel)) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOL_FASADE_PROTOCOLLEASERCANTBEADDED__),
					BCnMessageType.ERROR);
		}

		if (!BCsObjectUtils.objectsEqual(
				aCustomerEO.getMarket(),
				aMarketEO)) {
			throw new IllegalArgumentException(
					"The leaser [" + aCustomerEO.getCustomerId() + "] doesn't belong to the same market context as the protocol!");
		}

		if (!aCustomerEO.isLeaser()) {
			throw new IllegalArgumentException("The select customer [" + aCustomerEO.getCustomerId() + "] can't be added (no leaser)!");
		}
	}

	/**
	 * Validates the protocol leaser "validity period"
	 *
	 * @param aProtocolEO the protocol leaser
	 * @param aValidSince valid since
	 * @param aValidUntil the valid until
	 */
	private void validateProtocolLeaserValidity(BCcProtocolEO aProtocolEO, Date aValidSince, Date aValidUntil) {

		if (aValidSince == null && aValidUntil == null) {
			return;
		}

		if (aValidSince == null || aValidUntil == null) {
			throw new IllegalArgumentException("Valid dates can not be null!");
		}

		Date minimalDate = resolveProtocolLeaserMinimalValidSince(aProtocolEO);
		Date maximalDate = resolveProtocolLeaserMaximalValidUntil(aProtocolEO);

		validateDate(aValidSince, minimalDate, aValidUntil, BCcgFacadeTOMetadata.PROTOCOL_LEASER_PROTOCOL_LEASER_ITEM_OTO.VALID_SINCE);
		validateDate(aValidUntil, aValidSince, maximalDate, BCcgFacadeTOMetadata.PROTOCOL_LEASER_PROTOCOL_LEASER_ITEM_OTO.VALID_UNTIL);

	}

	/**
	 * Resolves the minimal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the minimal start date for the protocol
	 */
	private Date resolveProtocolLeaserMinimalValidSince(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getValidSince();
	}

	/**
	 * Resolves the maximal start date for the protocol
	 *
	 * @param aProtocolEO the protocol
	 * @return the maximal start date for the protocol
	 */
	private Date resolveProtocolLeaserMaximalValidUntil(BCcProtocolEO aProtocolEO) {
		return aProtocolEO.getValidUntil();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_LEASER, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolLeaserItemOTO getProtocolLeaserItemForNewLeaser(BCcDataId aProtocolId, BCcDataId aLeaserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCiProtocolLeaserItemOTO protocolLeaserItemOTO = resolveProtocolLeaserItemForNewLeaser(
				protocolEO,
				aLeaserId,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil());

		return protocolLeaserItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_LEASER_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolLeaserItemOTO getProtocolLeaserItemForModifiedLeaser(
			BCcDataId aProtocolId,
			BCcDataId aLeaserId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		if (aValidSince == null && aValidUntil == null) {
			throw new IllegalArgumentException("At least one date must be not null!");
		}

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		Date normalizedValidSince = normalizeValidSince(BCsCommonUtils.coalesce(aValidSince, protocolEO.getValidSince()));
		Date normalizedValidUntil = normalizeValidSince(BCsCommonUtils.coalesce(aValidUntil, protocolEO.getValidUntil()));
		validateProtocolLeaserValidity(protocolEO, normalizedValidSince, normalizedValidUntil);

		BCcProtocolLeaserEO protocolLeaserEO = protocolDAO.findProtocolLeaser(aProtocolId, aLeaserId);
		if (protocolLeaserEO == null) {
			BCiProtocolLeaserItemOTO protocolLeaserItemOTO = resolveProtocolLeaserItemForNewLeaser(
					protocolEO,
					aLeaserId,
					normalizedValidSince,
					normalizedValidUntil);

			return protocolLeaserItemOTO;
		}

		Date minimalValidSince = resolveProtocolLeaserMinimalValidSince(protocolEO);
		Date maximalValidUntil = resolveProtocolLeaserMaximalValidUntil(protocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
				protocolLeaserEO,
				protocolEO,
				normalizedValidSince,
				normalizedValidUntil);

		BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(
				protocolEO,
				normalizedValidSince,
				normalizedValidUntil,
				false);

		String tcoCode = protocolCoreService.resolveProtocolLeaserTcoCode(
				protocolEO.getProtocolId(),
				protocolLeaserEO.getCustomerLeaser().getLeaserCustomer().getCustomerId());

		BCnPermissionLevel leaserDeactivationPermissionLevel = resolveProtocolLeaserDeactivationPermissionLevel(
				protocolLeaserEO,
				BCnPermissionLevel.ENABLED);
		BCnPermissionLevel leaserRemovalPermissionLevel = resolveProtocolLeaserRemovalPermissionLevel(
				protocolLeaserEO,
				BCnPermissionLevel.ENABLED);

		return protocolTOHelper.fillProtocolLeaserItemOTO(
				new BCcgdProtocolLeaserItemOTO(),
				protocolLeaserEO.getCustomerLeaser().getLeaserCustomer(),
				normalizedValidSince,
				normalizedValidUntil,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				state,
				tcoCode,
				leaserDeactivationPermissionLevel, leaserRemovalPermissionLevel);
	}

	private BCiProtocolLeaserItemOTO resolveProtocolLeaserItemForNewLeaser(
			BCcProtocolEO aProtocolEO,
			BCcDataId aLeaserId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aLeaserId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = aProtocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();
		validateProtocolLeaser(marketMandantEO.getMarket(), customerEO, BCnPermissionLevel.ENABLED);

		Date minimalValidSince = resolveProtocolLeaserMinimalValidSince(aProtocolEO);
		Date maximalValidUntil = resolveProtocolLeaserMaximalValidUntil(aProtocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(null, aProtocolEO, aValidSince, aValidUntil);
		BCnDataLifecycleState state = resolveProtocolValidityDependentDataState(null, aValidSince, aValidUntil, false);

		String tcoCode = protocolCoreService.resolveProtocolLeaserTcoCode(aProtocolEO.getProtocolId(), customerEO.getCustomerId());

		return protocolTOHelper.fillProtocolLeaserItemOTO(
				new BCcgdProtocolLeaserItemOTO(),
				customerEO,
				aValidSince,
				aValidUntil,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				state,
				tcoCode,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.ENABLED);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_LEASER_DATA, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolLeaserItemOTO getProtocolLeaserItemForDeactivatedLeaser(BCcDataId aProtocolId, BCcDataId aLeaserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolLeaserEO protocolLeaserEO = protocolDAO.findProtocolLeaser(aProtocolId, aLeaserId);

		if (protocolLeaserEO == null) {
			throw new IllegalArgumentException("No leaser!");
		}

		BCcProtocolEO protocolEO = protocolLeaserEO.getProtocol();

		Date minimalValidSince = resolveProtocolLeaserMinimalValidSince(protocolEO);
		Date maximalValidUntil = resolveProtocolLeaserMaximalValidUntil(protocolEO);

		boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
				protocolLeaserEO,
				protocolLeaserEO.getProtocol(),
				protocolLeaserEO.getValidSince(),
				protocolLeaserEO.getValidUntil());

		String tcoCode = protocolCoreService.resolveProtocolLeaserTcoCode(
				protocolEO.getProtocolId(),
				protocolLeaserEO.getCustomerLeaser().getLeaserCustomer().getCustomerId());

		BCnPermissionLevel leaserDeactivationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel leaserRemovalPermissionLevel = BCnPermissionLevel.HIDDEN;

		return protocolTOHelper.fillProtocolLeaserItemOTO(
				new BCcgdProtocolLeaserItemOTO(),
				protocolLeaserEO,
				minimalValidSince,
				maximalValidUntil,
				isDefaultValidityPeriod,
				BCnDataLifecycleState.DELETED,
				tcoCode,
				leaserDeactivationPermissionLevel, leaserRemovalPermissionLevel);
	}

	private BCnPermissionLevel resolveProtocolLeaserRemovalPermissionLevel(
			BCcProtocolLeaserEO aProtocolLeaserEO,
			BCnPermissionLevel aProtocolLeaserDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aProtocolLeaserDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aProtocolLeaserEO.isExported() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolveProtocolLeaserDeactivationPermissionLevel(
			BCcProtocolLeaserEO aProtocolLeaserEO,
			BCnPermissionLevel aProtocolLeaserDataModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aProtocolLeaserDataModificationPermissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return aProtocolLeaserEO.isExported() ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	private <T extends BCiProtocolValidityDependentEO, S> boolean validateProtocolValidityDependentDataInconsistencies(
			Collection<S> aInputCollection,
			Function<S, BCcDataId> aDataIdResolver,
			Function<S, Date> aValidSinceResolver,
			Function<S, Date> aValidUntilResolver,
			Map<BCcDataId, T> aProtocolValidityDependentDataMap) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		for (S itemITO : aInputCollection) {

			BCiProtocolValidityDependentEO dataEO = aProtocolValidityDependentDataMap.get(aDataIdResolver.apply(itemITO));
			if (dataEO == null) {
				continue;
			}

			Date validSince = aValidSinceResolver.apply(itemITO);
			Date validUntil = aValidUntilResolver.apply(itemITO);

			if (validSince == null || validUntil == null) {
				if (dataEO.isDeleted()) {
					continue;
				}
				return false;
			}

			Date normalizedValidSince = normalizeValidSince(validSince);
			Date normalizedValidUntil = normalizeValidUntil(validUntil);

			boolean isDefaultValidityPeriod = resolveIsValidityPeriodDefault(
					dataEO,
					dataEO.getProtocol(),
					normalizedValidSince,
					normalizedValidUntil);

			if (isDefaultValidityPeriod) {
				continue;
			}

			if (BCsObjectUtils.objectsEqual(normalizedValidSince, dataEO.getValidSince())
					&& BCsObjectUtils.objectsEqual(normalizedValidUntil, dataEO.getValidUntil())) {
				continue;
			}

			Date originalValidSince = dataEO.getEffectiveValidSince();
			Date originalValidUntil = dataEO.getEffectiveValidUntil();

			if ((!originalValidSince.after(currentDate) && originalValidSince.before(normalizedValidSince))
					|| (!normalizedValidUntil.after(currentDate) && originalValidUntil.after(normalizedValidUntil))) {

				boolean exported = dataEO.isExported();
				if (exported) {
					return false;
				}
			}
		}

		return true;
	}

	private boolean resolveIsValidityPeriodDefault(
			BCiProtocolValidityDependentEO aDataEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil) {

		if (aDataEO != null) {
			if (aDataEO.getValidSince() != null || aDataEO.getValidUntil() != null) {
				return false;
			}
			if (aValidSince == null && aValidUntil == null) {
				return true;
			}
		}

		return BCsObjectUtils.objectsEqual(aProtocolEO.getValidSince(), aValidSince) && BCsObjectUtils.objectsEqual(
				aProtocolEO.getValidUntil(),
				aValidUntil);

	}

	private BCnDataLifecycleState resolveProtocolValidityDependentDataState(
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsDeleted) {

		if (aValidSince == null || aValidUntil == null || aIsDeleted) {
			return BCnDataLifecycleState.DELETED;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.before(aValidSince)) {
			return BCnDataLifecycleState.CREATED;
		}

		if (currentDate.after(aValidUntil)) {
			if (aProtocolEO != null) {
				return !aValidUntil.before(aProtocolEO.getValidUntil())
						? BCnDataLifecycleState.ACTIVE
						: BCnDataLifecycleState.INACTIVE;
			}
			return BCnDataLifecycleState.INACTIVE;
		}
		return BCnDataLifecycleState.ACTIVE;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_LEASER, paramName = PROTOCOL_ID_PARAM_NAME)
	public List<BCiCustomerKeyValueOTO> findLeasers(
			BCcDataId aProtocolId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();

		BCcDataId[] excludedCustomerIds;
		if (aExcludedCustomerIdList == null || aExcludedCustomerIdList.isEmpty()) {
			excludedCustomerIds = null;
		}
		else {
			excludedCustomerIds = aExcludedCustomerIdList.toArray(BCcDataId[]::new);
		}

		List<BCiCustomerKeyValueOTO> leaserList = customerTOResolver.findCustomers(
				sessionUser,
				marketMandantEO.getMarketId(),
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				null,
				excludedCustomerIds,
				aSearchPattern,
				false);

		return leaserList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_HISTORY_LIST, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolHistoryBrowseViewOTO getProtocolHistoryBrowseView(BCcDataId aProtocolId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCiProtocolHistoryItemOTO> protocolHistoryList = protocolDAO.getProtocolHistoryItemList(aProtocolId, aDataFilter);
		Long protocolHistoryCount = protocolDAO.getProtocolHistoryItemCount(aProtocolId, aDataFilter);

		BCnPermissionLevel protocolHistoryListExportPermissionLevel = protocolSecurityResolver.resolveProtocolHistoryListExportPermissionLevel(
				sessionUser,
				aProtocolId);
		BCnPermissionLevel protocolRequestListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel financialApprovalListViewingPermissionLevel = financeSecurityResolver.resolveFinancialApprovalListViewingPermissionLevel(
				sessionUser);

		BCiProtocolHistoryBrowseViewOTO protocolHistoryBrowseViewOTO = protocolTOHelper.fillProtocolHistoryBrowseViewOTO(
				new BCcgdProtocolHistoryBrowseViewOTO(),
				protocolHistoryList,
				protocolHistoryCount,
				protocolHistoryListExportPermissionLevel,
				protocolRequestListViewingPermissionLevel,
				financialApprovalListViewingPermissionLevel);

		return protocolHistoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_HISTORY_LIST, paramName = PROTOCOL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolHistoryGridConfiguration(
			BCcDataId aProtocolId,
			BCnProtocolHistoryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {
		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_HISTORY_LIST, paramName = PROTOCOL_ID_PARAM_NAME)
	public String getProtocolHistoryBrowseExportAsyncProcess(BCcDataId aProtocolId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolHistoryBrowseExport(
				aProtocolId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aProtocolId protocol identifier
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolHistoryBrowseExport(
			BCcDataId aProtocolId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolHistoryItemList(
						aProtocolId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.FIX_OVERLAPPING_PROTOCOLS)
	public BCiProtocolOverlappingFixConfigurationOTO getProtocolOverlappingFixConfiguration() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null,
				null,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, protocolSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, protocolSecurityCondition.getMarketMandantCondition(), marketEO);

		BCiMandantKeyValueOTO mandantKeyValueOTO =
				mandantEO != null ? protocolTOHelper.fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), mandantEO) : null;
		List<BCiMandantKeyValueOTO> availableMandantKeyValueList = systemTOResolver.getAvailableMandantKeyValueList(
				protocolSecurityCondition.getMarketMandantCondition(),
				sessionUser.getCurrentMarketId());

		BCigdProtocolOverlappingFixConfigurationOTO protocolOverlappingFixConfigurationOTO = protocolTOHelper.fillProtocolOverlappingFixConfigurationOTO(
				new BCcgdProtocolOverlappingFixConfigurationOTO(),
				marketEO,
				mandantKeyValueOTO,
				availableMandantKeyValueList);

		return protocolOverlappingFixConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.FIX_OVERLAPPING_PROTOCOLS)
	public String getFixOverlappingProtocolsPreviewAsyncProcess(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aCustomerId) {
		String pId = getAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createOverlappingProtocolsFixReport(
				getSessionUser(),
				aMarketId,
				aMandantId,
				aCustomerId,
				true,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.FIX_OVERLAPPING_PROTOCOLS)
	public String getFixOverlappingProtocolsAsyncProcess(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCustomerId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createOverlappingProtocolsFixReport(
				getSessionUser(),
				aMarketId,
				aMandantId,
				aCustomerId,
				false,
				aProcessTask
		));
		return pId;
	}

	private BCcDataId createOverlappingProtocolsFixReport(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			boolean aIsPreview, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolOverlappingFixReportOTO protocolOverlappingFixReportOTO = getTransactionalModificationExecutor().executeModification(
				() -> executeFixOverlappingProtocols(
						aSessionUser,
						aMarketId,
						aMandantId,
						aCustomerId),
				aProtocolOverlappingFixReportOTO -> aIsPreview);

		BCcDataId docId = getTransactionalConcurrencyMediator().execute(
				() -> getDataReportExecutor().generateReport(
						protocolOverlappingFixResultReportService,
						aProcessTask,
						() -> protocolOverlappingFixReportOTO),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Report generation");

		return docId;
	}

	private BCiProtocolOverlappingFixReportOTO executeFixOverlappingProtocols(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				null,
				null,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				marketMandantEO.getMarketMandantId(),
				null,
				aCustomerId,
				null,
				null,
				null,
				protocolSecurityCondition.getIsConfidential(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.getValidStates());

		Map<Pair<BCcDataId, BCcDataId>, Queue<BCcProtocolEO>> queueMap = protocolList.stream()
				.collect(Collectors.groupingBy(
						e -> Pair.of(
								e.getCustomer().getCustomerId(),
								e.getMarketMandant().getMarketMandantId()),
						Collectors.collectingAndThen(
								Collectors.toList(),
								(aList -> aList.stream().
										sorted(Comparator.comparing(BCcProtocolEO::getValidSince).reversed()
												.thenComparing(Comparator.comparing(BCcProtocolEO::getValidUntil).reversed()))
										.collect(Collectors.toCollection(LinkedList::new))))));

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		List<BCiProtocolOverlappingFixReportItemOTO> protocolOverlappingFixResultItemList = new ArrayList<>();

		for (Map.Entry<Pair<BCcDataId, BCcDataId>, Queue<BCcProtocolEO>> entry : queueMap.entrySet()) {
			Pair<BCcDataId, BCcDataId> key = entry.getKey();
			BCcDataId customerId = key.getLeft();
			Queue<BCcProtocolEO> queue = entry.getValue();
			Map<BCcDataId, BCigdProtocolOverlappingFixReportItemOTO> protocolOverlappingFixReportItemMap = new HashMap<>();
			while (!queue.isEmpty()) {
				BCcProtocolEO currentProtocolEO = queue.poll();
				BCcDateRange currentProtocolRange = BCcDateRange.of(
						currentProtocolEO.getValidSince(),
						currentProtocolEO.getValidUntil());
				Set<BCcDataId> promoCodeIdSet = currentProtocolEO.getProtocolPromoCodeCollection().stream()
						.map(e -> e.getPromoCode().getPromoCodeId())
						.collect(Collectors.toSet());
				BCnProtocolState currentProtocolState = currentProtocolEO.getProtocolState();

				if (!currentProtocolState.isReleased()) {
					protocolTOResolver.terminateProtocol(
							aSessionUser,
							currentProtocolEO,
							normalizeValidUntil(currentProtocolEO.getValidSince(), -1));

					updateProtocolOverlappingFixResult(
							currentProtocolEO,
							currentProtocolState,
							currentProtocolRange,
							protocolOverlappingFixReportItemMap);
					continue;
				}

				for (BCcProtocolEO protocolEO : queue) {
					BCcDateRange protocolDateRange = BCcDateRange.of(protocolEO.getValidSince(), protocolEO.getValidUntil());
					BCcDateRange intersection = BCsCommonUtils.resolveIntersection(
							currentProtocolRange,
							protocolDateRange);

					if (intersection == null) {
						continue;
					}

					boolean promoCodeOverlaps = protocolEO.getProtocolPromoCodeCollection().stream().anyMatch(e -> promoCodeIdSet.contains(e.getPromoCode().getPromoCodeId()));
					if (!promoCodeOverlaps) {
						continue;
					}

					BCnProtocolState protocolState = protocolEO.getProtocolState();
					Date validUntil = normalizeValidUntil(currentProtocolEO.getValidSince(), -1);
					protocolTOResolver.terminateProtocol(aSessionUser, protocolEO, validUntil);

					updateProtocolOverlappingFixResult(protocolEO, protocolState, protocolDateRange, protocolOverlappingFixReportItemMap);

				}
			}
			protocolOverlappingFixReportItemMap.values().stream()
					.sorted(Comparator.comparing(BCiProtocolOverlappingFixReportItemOTO::getOriginalValidSince))
					.forEach(protocolOverlappingFixResultItemList::add);

			protocolDAO.flush();
			protocolCoreService.updateCustomerProtocols(modificationContext, customerId, false);
		}

		BCiProtocolOverlappingFixReportOTO protocolOverlappingFixResultOTO = protocolTOHelper.fillProtocolOverlappingFixReportOTO(
				new BCcgdProtocolOverlappingFixReportOTO(),
				marketMandantEO,
				protocolOverlappingFixResultItemList);

		return protocolOverlappingFixResultOTO;
	}

	private void updateProtocolOverlappingFixResult(
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aOriginalState,
			BCcDateRange aOriginalProtocolRange,
			Map<BCcDataId, BCigdProtocolOverlappingFixReportItemOTO> aProtocolOverlappingFixResultMap) {

		BCigdProtocolOverlappingFixReportItemOTO protocolOverlappingFixReportItemOTO = aProtocolOverlappingFixResultMap.get(aProtocolEO.getProtocolId());
		if (protocolOverlappingFixReportItemOTO != null) {
			protocolOverlappingFixReportItemOTO.setValidSince(aProtocolEO.getValidSince());
			protocolOverlappingFixReportItemOTO.setValidUntil(aProtocolEO.getValidUntil());
			protocolOverlappingFixReportItemOTO.setProtocolState(aProtocolEO.getProtocolState());
		}
		else {
			protocolOverlappingFixReportItemOTO = protocolTOHelper.fillProtocolOverlappingFixReportItemOTO(
					new BCcgdProtocolOverlappingFixReportItemOTO(),
					aProtocolEO,
					aOriginalState,
					aOriginalProtocolRange.getStartDate(),
					aOriginalProtocolRange.getEndDate());

			aProtocolOverlappingFixResultMap.put(aProtocolEO.getProtocolId(), protocolOverlappingFixReportItemOTO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.GENERATE_PROTOCOL_CAR_MODEL_OVERLAPPING_REPORT)
	public String getProtocolCarModelOverlappingReportAsyncProcess(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolCarModelOverlappingReport(
						sessionUser,
						aCustomerId,
						aDataFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolCarModelOverlappingReport(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId documentId = getDataReportExecutor().generateReport(
				protocolCarModelOverlappingReportService,
				aProcessTask,
				() -> resolveProtocolCarModelOverlappingReportData(aSessionUser, aCustomerId, aFilter));
		return documentId;
	}

	private BCiProtocolCarModelOverlappingReportOTO resolveProtocolCarModelOverlappingReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				null,
				null,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolSecurityCondition.getMarketMandantCondition();

		List<BCcDataId> protocolItemList = protocolDAO.getProtocolItemIdList(
				marketMandantCondition,
				protocolSecurityCondition.getIsConfidential(),
				aCustomerId,
				protocolSecurityCondition.getDealerIdList(),
				protocolSecurityCondition.getProtocolStateList(),
				protocolSecurityCondition.getProtocolFinancingTypeList(),
				protocolSecurityCondition.getProtocolLeaserTypeCollection(),
				aDataFilter);

		List<BCiProtocolCarModelOverlappingReportItemOTO> reportItemList = new ArrayList<>();
		for (BCcDataId protocolId : protocolItemList) {
			try {
				protocolCoreService.validateProtocolCarModels(protocolId);
			}
			catch (Exception aException) {
				if (aException instanceof BCxCarModelOverlappingException) {
					BCcProtocolEO protocolEO = protocolDAO.getProtocol(protocolId, LockMode.NONE);
					List<BCxCarModelOverlappingException.BCcOverlappingPeriod> overlappingPeriodList = ((BCxCarModelOverlappingException) aException).getOverlappingPeriodList();
					for (BCxCarModelOverlappingException.BCcOverlappingPeriod overlappingPeriod : overlappingPeriodList) {
						overlappingPeriod.getCarModelList().forEach(aCarModel -> {
							BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModel.getCarModelId(), LockMode.NONE);
							reportItemList.add(
									protocolTOHelper.fillProtocolCarModelOverlappingReportItemOTO(
											new BCcgdProtocolCarModelOverlappingReportItemOTO(),
											protocolEO,
											carModelEO,
											overlappingPeriod.getStartDate(),
											overlappingPeriod.getEndDate()));
						});
					}
				}
				else {
					getLog().warn("Invalid protocol data [" + protocolId + "]", aException);
				}
			}
		}

		BCiProtocolCarModelOverlappingReportOTO protocolCarModelOverlappingReportOTO = protocolTOHelper.fillProtocolCarModelOverlappingReportOTO(
				new BCcgdProtocolCarModelOverlappingReportOTO(),
				reportItemList);

		return protocolCarModelOverlappingReportOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.FIX_INVALID_PROTOCOL_CAR_MODELS)
	public void fixInvalidProtocolCarModels() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(null, null, null, true, null, null);
		List<BCcDataId> marketMandantIdList = systemConfigurationList.stream().map(e -> e.getMarketMandant().getMarketMandantId()).collect(
				Collectors.toList());

		getParallelStreamProvider().executeParallelOperations(
				marketMandantIdList,
				aMarketMandantId -> BCsConcurrencyUtils.executeInPagedBatch(
						(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolIdList(
								null,
								Set.of(aMarketMandantId),
								null,
								BCnProtocolState.getOpenStateSet(),
								true,
								aLastId,
								aRecordCount),
						aProtocolId -> protocolCoreService.fixInvalidProtocolCarModels(aProtocolId),
						100,
						1,
						getTransactionalOptimisticConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND),
				aDataId -> "Fix invalid protocol car models for  [" + aDataId + "]!");

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.BULK_SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT)
	public String getBulkScheduleExternalSystemProtocolDataExportAsyncProcess(BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> protocolTOResolver.processProtocols(
						sessionUser,
						aDocumentId,
						aProtocolEO -> getExternalSystemNotifier().notifyExternalSystem(
								BCnExternalSystemNotificationType.PROTOCOL_FORCED_UPDATE,
								aProtocolEO.getProtocolId()),
						aProcessTask));
		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				null,
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				protocolSecurityCondition.getMarketMandantCondition(),
				customerEO.getMarketId());

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAreaAssigmentOTO> getAvailableProtocolOwnerAreaList(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);
		BCcProtocolEO protocolEO = aProtocolId == null ? null : protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (protocolEO != null) {
			if (!BCsObjectUtils.objectsEqual(customerEO, protocolEO.getCustomer())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the customer [" + aCustomerId + "]!");
			}
			if (!BCsObjectUtils.objectsEqual(marketMandantEO, protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the mandant [" + aMandantId + "]!");
			}
		}

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				aProtocolId,
				true);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCnCustomerCareType protocolCareType = resolveProtocolCareType(customerEO, protocolEO);

		List<BCiAreaAssigmentOTO> availableProtocolOwnerAreaList;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(protocolCareType)) {
			availableProtocolOwnerAreaList = systemTOResolver.getKamDistrictAssigmentList(customerEO.getMarketId(), true, aSearchPattern);
		}
		else if (BCnCustomerCareType.DEALER.equals(protocolCareType)) {
			availableProtocolOwnerAreaList = systemTOResolver.getSalesAreaAssigmentList(
					marketMandantEO.getMarketMandantId(),
					resolveSupportedSalesAreaTypeList(protocolSecurityCondition.getSalesAreaTypeList(), PROTOCOL_SALES_AREA_TYPE_SET),
					null,
					true,
					aSearchPattern);
		}
		else {
			throw new IllegalStateException("Unknown customer care type [" + protocolCareType + "]!");
		}

		return availableProtocolOwnerAreaList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			Date aProtocolValidSince) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				aProtocolId,
				true);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCnDataOriginType originType;
		if (aProtocolId != null) {
			BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
			originType = protocolEO.getOriginType();
		}
		else {
			originType = BCnDataOriginType.APPLICATION;
		}
		Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(originType, true, false);

		List<BCcProtocolTypeEO> protocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
				customerEO,
				marketMandantEO,
				compatibleOriginTypeSet,
				null,
				aProtocolValidSince);

		List<BCiProtocolTypeKeyValueOTO> availableProtocolTypeList = protocolTypeList.stream()
				.sorted(Comparator.comparing(BCcProtocolTypeEO::getProtocolTypeName))
				.map(e -> protocolTOHelper.fillProtocolTypeKeyValueOTO(new BCcgdProtocolTypeKeyValueOTO(), e))
				.collect(Collectors.toList());

		return availableProtocolTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolPromoCodeOTO> getAvailablePromoCodeList(
			BCcDataId aProtocolId,
			BCcDataId aProtocolTypeId,
			Date aProtocolValidSince,
			List<BCcDataId> aDefaultProtocolPromoCodeIdList,
			boolean aDefaultOnly) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Predicate<BCcProtocolBaseConditionPromoCodeEO> promoCodePredicate;
		if (aDefaultOnly) {
			promoCodePredicate = aProtocolBaseConditionPromoCodeEO -> {
				if (aDefaultProtocolPromoCodeIdList == null || aDefaultProtocolPromoCodeIdList.isEmpty()) {
					return aProtocolBaseConditionPromoCodeEO.isDefault();
				}
				return aDefaultProtocolPromoCodeIdList.contains(aProtocolBaseConditionPromoCodeEO.getPromoCode().getPromoCodeId());
			};
		}
		else {
			if (aDefaultProtocolPromoCodeIdList != null) {
				throw new IllegalArgumentException("Default protocol promo code id list must be null!");
			}
			promoCodePredicate = aProtocolBaseConditionPromoCodeEO -> true;
		}

		BCcProtocolEO protocolEO = aProtocolId != null ? protocolDAO.getProtocol(aProtocolId, LockMode.NONE) : null;
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);
		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				null,
				null,
				true);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), protocolTypeEO.getMarketMandant());

		Date normalizedValidSince = normalizeValidSince(aProtocolValidSince);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				protocolEO,
				protocolTypeEO,
				normalizedValidSince);

		validateProtocolBaseCondition(protocolBaseConditionEO);

		List<BCiProtocolPromoCodeOTO> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.filter(promoCodePredicate)
				.map(e -> protocolTOHelper.fillProtocolPromoCodeOTO(
						new BCcgdProtocolPromoCodeOTO(),
						null,
						e.getPromoCode(),
						BCnPermissionLevel.ENABLED))
				.collect(Collectors.toList());
		return promoCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolStateOTO> getAvailableProtocolStateList(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcProtocolEO protocolEO = aProtocolId == null ? null : protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);

		if (protocolEO != null) {
			if (!BCsObjectUtils.objectsEqual(customerEO, protocolEO.getCustomer())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the customer [" + aCustomerId + "]!");
			}
			if (!BCsObjectUtils.objectsEqual(marketMandantEO, protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the mandant [" + aMandantId + "]!");
			}
		}

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				aProtocolId,
				true);
		validateMarketMandant(protocolSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		Date normalizedValidUntil = normalizeValidUntil(aValidUntil);

		List<BCiProtocolStateOTO> availableProtocolStateList = resolveAvailableProtocolStateTOList(
				sessionUser,
				customerEO,
				marketMandantEO,
				protocolEO,
				normalizedValidSince,
				normalizedValidUntil,
				aPromoCodeList);

		return availableProtocolStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolStateOTO> getAvailableProtocolStateList(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcProtocolTypeEO protocolType = protocolEO.getProtocolBaseCondition().getProtocolType();
		List<BCcDataId> promoCodeIdList = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toList());

		List<BCiProtocolStateOTO> availableProtocolStateList = resolveAvailableProtocolStateTOList(
				sessionUser,
				protocolEO.getCustomer(),
				protocolType.getMarketMandant(),
				protocolEO,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil(),
				promoCodeIdList);

		return availableProtocolStateList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId) {

		return List.of(protocolCoreService.resolveProtocolFinancingType(aProtocolId));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableTcoCodeList(
			BCcDataId aProtocolId,
			BCcDataId aProtocolTypeId,
			Date aProtocolValidSince) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolId != null ? protocolDAO.getProtocol(aProtocolId, LockMode.NONE) : null;
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		Date normalizedValidSince = normalizeValidSince(aProtocolValidSince);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				protocolEO,
				protocolTypeEO,
				normalizedValidSince);

		List<String> tcoCodeList = protocolTOResolver.resolveAvailableTcoCodeList(protocolBaseConditionEO);
		List<BCiKeyValueOTO<String, String>> list = tcoCodeList.stream()
				.map(e -> protocolTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e))
				.collect(Collectors.toList());
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableCashCcbCodeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolTypeId,
			Date aProtocolValidSince) {

		List<BCiKeyValueOTO<String, String>> list = getAvailableCashCcbCodeList(
				aCustomerId,
				aProtocolId,
				aProtocolTypeId,
				aProtocolValidSince,
				BCnProtocolBaseConditionCcbType.CASH);
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableLeaserCcbCodeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolTypeId,
			Date aProtocolValidSince) {

		List<BCiKeyValueOTO<String, String>> list = getAvailableCashCcbCodeList(
				aCustomerId,
				aProtocolId,
				aProtocolTypeId,
				aProtocolValidSince,
				BCnProtocolBaseConditionCcbType.LEASER);
		return list;
	}

	private List<BCiKeyValueOTO<String, String>> getAvailableCashCcbCodeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolTypeId,
			Date aProtocolValidSince,
			BCnProtocolBaseConditionCcbType aCcbType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolId != null ? protocolDAO.getProtocol(aProtocolId, LockMode.NONE) : null;
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		Date normalizedValidSince = normalizeValidSince(aProtocolValidSince);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveEffectiveProtocolBaseCondition(
				protocolEO,
				protocolTypeEO,
				normalizedValidSince);

		List<String> ccbCodeList = protocolTOResolver.resolveAvailableCcbCodeList(customerEO, protocolBaseConditionEO, aCcbType);
		List<BCiKeyValueOTO<String, String>> list = ccbCodeList.stream()
				.map(e -> protocolTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e))
				.collect(Collectors.toList());
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiProtocolBenefitOTO> getAvailableProtocolBenefitList(BCcDataId aCustomerId, BCcDataId aProtocolId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcProtocolEO protocolEO = aProtocolId == null ? null : protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		if (protocolEO != null) {
			if (!BCsObjectUtils.objectsEqual(customerEO, protocolEO.getCustomer())) {
				throw new IllegalArgumentException(
						"Invalid protocol [" + aProtocolId + "] context! It doesn't belong to the customer [" + aCustomerId + "]!");
			}
		}

		List<BCcBenefitEO> benefitList = systemDAO.getBenefitList(customerEO.getMarketId(), null, null);

		List<BCiProtocolBenefitOTO> protocolBenefitList = benefitList.stream()
				.map(e -> protocolTOHelper.fillProtocolBenefitOTO(new BCcgdProtocolBenefitOTO(), e))
				.sorted(Comparator.comparing(BCiProtocolBenefitOTO::getDescription))
				.collect(Collectors.toList());

		return protocolBenefitList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				getSessionUser(),
				null,
				null,
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				getSessionUser(),
				null,
				null,
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnOwnerAreaType> getAvailableFilterOwnerAreaTypeList() {

		List<BCnOwnerAreaType> availableOwnerAreaTypeList = systemTOResolver.getAvailableOwnerAreaTypeList();
		return availableOwnerAreaTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterProtocolTypeNameList(String aSearchPattern) {

		BCiGeneralMarketMandantSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				getSessionUser(),
				null,
				null,
				false);

		List<BCiKeyValueOTO<String, String>> protocolTypeNameList = protocolTOResolver.getAvailableFilterProtocolTypeNameList(
				protocolSecurityCondition.getMarketMandantCondition(),
				aSearchPattern);

		return protocolTypeNameList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnProtocolState> getAvailableFilterProtocolStateList() {
		return AVAILABLE_FILTER_PROTOCOL_STATE_LIST;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList() {

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				getSessionUser(),
				null,
				null,
				false);

		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeList = systemTOResolver.getAvailablePaymentTermLeadTimeTypeList(
				protocolSecurityCondition.getMarketMandantCondition());
		return paymentTermLeadTimeTypeList;
	}

	private enum BCnProtocolUpdateAction {

		NONE,
		REGENERATE_PROTOCOL_CAR_MODELS
	}

}