package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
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
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.car.BCxCarModelOverlappingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCcgdProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolRequestSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCcProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCcProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCiCarModelOptionAssignmentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.carmodel.BCiCarModelVersionAssignmentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.opportunity.BCiOpportunityTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCcProfitabilityStudyTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCiProfitabilityStudyTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestAssignmentResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestCarModelResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestStateResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelDefinitionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarPoolCarBrandItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarPoolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestResponsibilityOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestSolicitationCarPoolTotalCountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestSolicitationScoringDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestSolicitationScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDefinitionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarPoolCarBrandItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationScoringDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarPoolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationScoringDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestFacade}
 * </p>
 * <p>
 * Description: Protocol request facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11 /20/2020 9:41 AM
 */
@Service
public class BCcProtocolRequestFacade extends BCcCommonFacade implements BCiProtocolRequestFacade {

	private static final String PROTOCOL_ID_PARAM_NAME = "aProtocolId";
	private static final String PROTOCOL_REQUEST_ID_PARAM_NAME = "aProtocolRequestId";
	private static final String PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME = "aProtocolRequestCarModelId";

	@Autowired
	private BCcProtocolRequestTOHelper protocolRequestTOHelper;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiOpportunityTOResolver opportunityTOResolver;

	@Autowired
	private BCcProtocolTOHelper protocolTOHelper;

	@Autowired
	private BCcProfitabilityStudyTOHelper profitabilityStudyTOHelper;

	@Autowired
	private BCiProfitabilityStudyTOResolver profitabilityStudyTOResolver;

	@Autowired
	private BCiFinancialApprovalTOResolver financialApprovalTOResolver;

	@Autowired
	private BCcProtocolBaseConditionTOHelper protocolBaseConditionTOHelper;

	@Autowired
	private BCcProtocolRequestAssignmentResolver protocolRequestAssignmentResolver;

	@Autowired
	private BCcProtocolRequestCarModelResolver protocolRequestCarModelResolver;

	@Autowired
	private BCcProtocolRequestStateResolver protocolRequestStateResolver;

	@Autowired
	private BCiCarModelTOResolver carModelTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCarModelOptionAssignmentTOResolver carModelOptionAssignmentTOResolver;

	@Autowired
	private BCiCarModelVersionAssignmentTOResolver carModelVersionAssignmentTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolRequestBrowseViewOTO getProtocolRequestBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aResponsibleUserId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnPermissionLevel protocolRequestListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolRequestListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view protocol requests!");
		}

		BCcUserEO responsibleUserEO = aResponsibleUserId != null ? systemDAO.getUser(aResponsibleUserId, LockMode.NONE) : null;

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				sessionUser,
				aResponsibleUserId,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolRequestSecurityCondition.getMarketMandantCondition();
		BCiProtocolRequestResponsibleUserCondition responsibleUserCondition = protocolRequestSecurityCondition.getResponsibleUserCondition();
		BCnProtocolLevel protocolLevel = protocolRequestSecurityCondition.getProtocolLevel();
		Boolean isConfidential = protocolRequestSecurityCondition.getIsConfidential();
		List<BCcDataId> dealerIdList = protocolRequestSecurityCondition.getDealerIdList();
		List<BCnProtocolRequestType> protocolRequestTypeList = protocolRequestSecurityCondition.getProtocolRequestTypeList();

		List<BCiProtocolRequestItemOTO> protocolRequestItemList = protocolDAO.getProtocolRequestItemList(
				marketMandantCondition,
				responsibleUserCondition,
				aCustomerId,
				aProtocolId,
				isConfidential,
				protocolLevel,
				dealerIdList,
				protocolRequestTypeList,
				aDataFilter);
		Long protocolRequestCount = protocolDAO.getProtocolRequestItemCount(
				marketMandantCondition,
				responsibleUserCondition,
				aCustomerId,
				aProtocolId,
				isConfidential,
				protocolLevel,
				dealerIdList,
				protocolRequestTypeList,
				aDataFilter);

		BCnPermissionLevel protocolRequestListExportPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListExportPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId);

		BCiProtocolRequestBrowseViewOTO protocolRequestBrowseViewOTO = protocolRequestTOHelper.fillProtocolRequestBrowseViewOTO(
				new BCcgdProtocolRequestBrowseViewOTO(),
				protocolRequestItemList,
				protocolRequestCount,
				responsibleUserEO,
				protocolRequestListExportPermissionLevel);

		return protocolRequestBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyProtocolRequestGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCnProtocolRequestGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCnProtocolRequestState aProtocolRequestState,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			BCcDataId aOwnerUserId,
			BCcDataId aOwnerAreaId,
			BCcDataId aProtocolIdFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolRequestListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolRequestListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view protocol requests!");
		}

		modifyProtocolRequestFilter(
				aGridConfigurationOTO.getSimpleCriteria(),
				aViewType,
				aProtocolRequestState,
				aOwnerAssignmentFilterType,
				aOwnerUserId,
				aOwnerAreaId,
				aProtocolIdFilter);

		Set<String> hiddenFieldNameSet = createProtocolRequestGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);

		return aGridConfigurationOTO;
	}

	private void modifyProtocolRequestFilter(
			BCiAbstractFilterNode aGridFilter,
			BCnProtocolRequestGridViewType aGridViewType,
			BCnProtocolRequestState aProtocolRequestState,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			BCcDataId aOwnerUserId,
			BCcDataId aOwnerAreaId,
			BCcDataId aProtocolId) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		if (BCnProtocolRequestGridViewType.DEFAULT.equals(aGridViewType)) {
			BCcFilterBinaryCondition<Boolean> processedCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROCESSED,
					BCnComparisonOperator.EQUALS,
					false);
			logicalNode.getChildList().add(processedCondition);
		}
		if (BCnProtocolRequestGridViewType.PROTOCOL_REQUEST_OVERVIEW.equals(aGridViewType)
				|| BCnProtocolRequestGridViewType.PROTOCOL_REQUEST_OVERVIEW.equals(aGridViewType.getRootViewType())) {

			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROCESSED,
					BCnComparisonOperator.EQUALS,
					Boolean.FALSE));

			if (aOwnerAssignmentFilterType != null) {
				BCiSystemTOResolver.BCiOwnerAreaData ownerAreaData = systemTOResolver.resolveOwnerAreaData(
						aOwnerAssignmentFilterType,
						aOwnerAreaId);

				if (ownerAreaData.getOwnerArea() != null) {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_NAME,
							BCnComparisonOperator.EQUALS,
							ownerAreaData.getOwnerArea().getItemName()));
				}
				if (ownerAreaData.getMandant() != null) {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MANDANT,
							BCnComparisonOperator.EQUALS,
							ownerAreaData.getMandant()));
				}
				if (ownerAreaData.getOwnerAreaType() != null) {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_TYPE,
							BCnComparisonOperator.EQUALS,
							ownerAreaData.getOwnerAreaType()));
				}
			}
			else if (aOwnerAreaId != null) {
				throw new IllegalArgumentException("Owner id must be null!");
			}

			if (aProtocolRequestState != null) {
				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_STATE,
						BCnComparisonOperator.EQUALS,
						aProtocolRequestState));
			}

			if (aOwnerUserId != null) {
				String ownerUserName = resolveFilterUserName(aOwnerUserId);

				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_USER_NAME,
						BCnComparisonOperator.EQUALS,
						ownerUserName));
			}

			Pair<Date, Date> protocolRequestCreatedInterval = resolveProtocolRequestCreatedInterval(aGridViewType);
			if (protocolRequestCreatedInterval.getLeft() != null && protocolRequestCreatedInterval.getRight() != null) {

				if (BCsDateTimeUtils.dateDifference(protocolRequestCreatedInterval.getLeft(), protocolRequestCreatedInterval.getRight())
						> BCsDateTimeUtils.MILLISECONDS_PER_DAY) {
					logicalNode.getChildList().add(BCsFilterUtils.createBetweenCondition(
							BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
							protocolRequestCreatedInterval.getLeft(),
							protocolRequestCreatedInterval.getRight()));
				}
				else {
					logicalNode.getChildList().add(BCsFilterUtils.createCondition(
							BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
							BCnComparisonOperator.EQUALS,
							BCsDateTimeUtils.resolveStartOfDay(
									protocolRequestCreatedInterval.getLeft(),
									BCsLocaleContextHolder.getTimeZone(),
									BCsLocaleContextHolder.getLocale())));
				}
			}
			else if (protocolRequestCreatedInterval.getLeft() != null) {
				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
						BCnComparisonOperator.GREATER_THAN_OR_EQUALS,
						protocolRequestCreatedInterval.getLeft()));
			}
			else if (protocolRequestCreatedInterval.getRight() != null) {
				logicalNode.getChildList().add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
						BCnComparisonOperator.LESS_THAN_OR_EQUALS,
						protocolRequestCreatedInterval.getRight()));
			}
		}

		if (BCnProtocolRequestGridViewType.PROTOCOL_HISTORY.equals(aGridViewType)) {

			if (aProtocolId != null) {
				BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
				BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

				BCcFilterBinaryCondition<String> protocolIdCondition = BCsFilterUtils.createCondition(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_CODE,
						BCnComparisonOperator.EQUALS,
						protocolEO.getProtocolCode());
				logicalNode.getChildList().add(protocolIdCondition);
			}
		}

	}

	private Set<String> createProtocolRequestGridHiddenFieldNameSet(
			BCiSessionUser aSessionUser) {

		Set<String> fields = new HashSet<>();
		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MANDANT);

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolRequestBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aResponsibleUserId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolRequestListExportPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListExportPermissionLevel(
				sessionUser,
				aCustomerId,
				aProtocolId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolRequestListExportPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to export protocol requests!");
		}

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolRequestBrowseExport(
				aCustomerId,
				aProtocolId,
				aResponsibleUserId,
				aFilter, aProcessTask));
		return pId;
	}

	/**
	 * @param aResponsibleUserId responsible user id
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolRequestBrowseExport(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aResponsibleUserId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				sessionUser,
				aResponsibleUserId,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolRequestSecurityCondition.getMarketMandantCondition();
		BCiProtocolRequestResponsibleUserCondition responsibleUserCondition = protocolRequestSecurityCondition.getResponsibleUserCondition();
		BCnProtocolLevel protocolLevel = protocolRequestSecurityCondition.getProtocolLevel();
		Boolean isConfidential = protocolRequestSecurityCondition.getIsConfidential();
		List<BCcDataId> dealerIdList = protocolRequestSecurityCondition.getDealerIdList();
		List<BCnProtocolRequestType> protocolRequestTypeList = protocolRequestSecurityCondition.getProtocolRequestTypeList();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolRequestItemList(
						marketMandantCondition,
						responsibleUserCondition,
						aCustomerId,
						aProtocolId,
						isConfidential,
						protocolLevel,
						dealerIdList,
						protocolRequestTypeList,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_OVERVIEW)
	public BCiProtocolRequestOverviewOTO getProtocolRequestOverview(
			BCiOwnerAssignmentFilterITO aOwnerAssignmentFilterITO,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiOwnerAssignmentFilterOTO ownerAssignmentFilterOTO = systemTOResolver.getOwnerAssignmentFilter(
				sessionUser,
				aOwnerAssignmentFilterITO,
				aUseDefault);

		BCnOwnerAssignmentFilterType filterType = ownerAssignmentFilterOTO.getFilterType();
		BCcDataId userId = ownerAssignmentFilterOTO.getOwnerUser() != null ? ownerAssignmentFilterOTO.getOwnerUser().getId() : null;
		BCcDataId ownerAreaId = ownerAssignmentFilterOTO.getOwnerArea() != null ? ownerAssignmentFilterOTO.getOwnerArea().getId() : null;
		BCiSystemTOResolver.BCiOwnerAreaData ownerAreaData = systemTOResolver.resolveOwnerAreaData(filterType, ownerAreaId);

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				sessionUser,
				null,
				false);

		/* HPTASK simon.kohout 06.01.2022 9:09 use owner area id */
		List<BCiProtocolRequestOverviewItemOTO> protocolRequestOverviewList = resolveProtocolRequestOverviewList(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				ownerAreaData.getOwnerAreaType(),
				ownerAreaData.getKamDistrictId(),
				ownerAreaData.getSalesAreaId(),
				userId,
				List.of(BCnProtocolRequestState.CREATED, BCnProtocolRequestState.INITIALIZATION, BCnProtocolRequestState.WAITING),
				protocolRequestSecurityCondition.getProtocolRequestTypeList());

		BCiProtocolRequestOverviewItemOTO oneDayOldProtocolRequestOverviewItemOTO = resolveProtocolRequestOverviewItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				ownerAreaData.getOwnerAreaType(),
				ownerAreaData.getKamDistrictId(),
				ownerAreaData.getSalesAreaId(),
				userId,
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.ONE_DAY_OLD_REQUESTS);
		BCiProtocolRequestOverviewItemOTO twoDaysOldProtocolRequestOverviewItemOTO = resolveProtocolRequestOverviewItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				ownerAreaData.getOwnerAreaType(),
				ownerAreaData.getKamDistrictId(),
				ownerAreaData.getSalesAreaId(),
				userId,
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.TWO_DAYS_OLD_REQUESTS);
		BCiProtocolRequestOverviewItemOTO threeDaysOldProtocolRequestOverviewItemOTO = resolveProtocolRequestOverviewItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				ownerAreaData.getOwnerAreaType(),
				ownerAreaData.getKamDistrictId(),
				ownerAreaData.getSalesAreaId(),
				userId,
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.THREE_DAYS_OLD_REQUESTS);
		BCiProtocolRequestOverviewItemOTO moreDaysOldProtocolRequestOverviewItemOTO = resolveProtocolRequestOverviewItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				ownerAreaData.getOwnerAreaType(),
				ownerAreaData.getKamDistrictId(),
				ownerAreaData.getSalesAreaId(),
				userId,
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.MORE_DAYS_OLD_REQUESTS);

		BCnPermissionLevel protocolRequestListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				null,
				null);

		BCiProtocolRequestOverviewOTO protocolRequestOverviewOTO = protocolRequestTOHelper.fillProtocolRequestOverviewOTO(
				new BCcgdProtocolRequestOverviewOTO(),
				ownerAssignmentFilterOTO,
				oneDayOldProtocolRequestOverviewItemOTO,
				twoDaysOldProtocolRequestOverviewItemOTO,
				threeDaysOldProtocolRequestOverviewItemOTO,
				moreDaysOldProtocolRequestOverviewItemOTO,
				protocolRequestOverviewList,
				protocolRequestListViewingPermissionLevel);

		return protocolRequestOverviewOTO;
	}

	private List<BCiProtocolRequestOverviewItemOTO> resolveProtocolRequestOverviewList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			BCcDataId aUserId,
			List<BCnProtocolRequestState> aProtocolRequestStateList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Map<BCnProtocolRequestState, Integer> protocolRequestStateMap = protocolDAO.getProtocolRequestStateMap(
				aMarketMandantCondition,
				aIsConfidential,
				aUserId,
				aOwnerAreaType,
				aKamDistrictId,
				aSalesAreaId,
				false,
				aProtocolRequestStateList,
				aProtocolRequestTypeList);

		List<BCiProtocolRequestOverviewItemOTO> protocolRequestOverviewList = aProtocolRequestStateList.stream().map(e -> protocolRequestTOHelper.fillProtocolRequestOverviewItemOTO(
				new BCcgdProtocolRequestOverviewItemOTO(),
				e,
				protocolRequestStateMap.getOrDefault(e, 0),
				BCnProtocolRequestGridViewType.PROTOCOL_REQUEST_OVERVIEW)).collect(Collectors.toList());

		return protocolRequestOverviewList;
	}

	private BCiProtocolRequestOverviewItemOTO resolveProtocolRequestOverviewItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			BCcDataId aUserId,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCnProtocolRequestGridViewType aGridViewType) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Pair<Date, Date> dateDatePair = resolveProtocolRequestCreatedInterval(aGridViewType);

		Integer protocolRequestCount = BCsCommonUtils.coalesce(protocolDAO.getProtocolRequestCount(
				aMarketMandantCondition,
				aIsConfidential,
				null,
				aUserId,
				null,
				aOwnerAreaType,
				aKamDistrictId,
				aSalesAreaId,
				dateDatePair.getLeft(),
				dateDatePair.getRight(),
				false,
				aProtocolRequestTypeList), 0L).intValue();

		BCiProtocolRequestOverviewItemOTO protocolRequestOverviewItemOTO = protocolRequestTOHelper.fillProtocolRequestOverviewItemOTO(
				new BCcgdProtocolRequestOverviewItemOTO(),
				null,
				protocolRequestCount,
				aGridViewType);
		return protocolRequestOverviewItemOTO;
	}

	private Pair<Date, Date> resolveProtocolRequestCreatedInterval(BCnProtocolRequestGridViewType aGridViewType) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		Date startDate;
		Date endDate;
		if (BCnProtocolRequestGridViewType.ONE_DAY_OLD_REQUESTS.equals(aGridViewType)) {
			calendar.add(Calendar.DATE, -1);
			startDate = normalizeValidSince(calendar.getTime());
			endDate = null;
		}
		else if (BCnProtocolRequestGridViewType.TWO_DAYS_OLD_REQUESTS.equals(aGridViewType)) {
			calendar.add(Calendar.DATE, -2);
			startDate = normalizeValidSince(calendar.getTime());
			endDate = normalizeValidUntil(calendar.getTime());
		}
		else if (BCnProtocolRequestGridViewType.THREE_DAYS_OLD_REQUESTS.equals(aGridViewType)) {
			calendar.add(Calendar.DATE, -3);
			startDate = normalizeValidSince(calendar.getTime());
			endDate = normalizeValidUntil(calendar.getTime());
		}
		else if (BCnProtocolRequestGridViewType.MORE_DAYS_OLD_REQUESTS.equals(aGridViewType)) {
			calendar.add(Calendar.DATE, -4);
			startDate = null;
			endDate = normalizeValidUntil(calendar.getTime());
		}
		else {
			startDate = null;
			endDate = null;
		}

		return Pair.of(startDate, endDate);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_OVERVIEW)
	public List<BCiOwnerAssignmentFilterOTO> getAvailableProtocolRequestOverviewFilterList() {
		List<BCiOwnerAssignmentFilterOTO> availableOwnerAssignmentFilterList = systemTOResolver.getAvailableOwnerAssignmentFilterList(
				getSessionUser());
		return availableOwnerAssignmentFilterList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestOverviewUsers(
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		Boolean isResponsibleKamUser;
		Boolean isResponsibleZoneManager;
		Boolean isResponsibleF2mManager;
		if (BCnOwnerAssignmentFilterType.KAM_USER_ROLE.equals(aOwnerAssignmentFilterType)) {
			isResponsibleKamUser = true;
			isResponsibleZoneManager = null;
			isResponsibleF2mManager = null;
		}
		else if (BCnOwnerAssignmentFilterType.ZM_USER_ROLE.equals(aOwnerAssignmentFilterType)) {
			isResponsibleKamUser = null;
			isResponsibleZoneManager = true;
			isResponsibleF2mManager = null;
		}
		else if (BCnOwnerAssignmentFilterType.F2M_USER_ROLE.equals(aOwnerAssignmentFilterType)) {
			isResponsibleKamUser = null;
			isResponsibleZoneManager = null;
			isResponsibleF2mManager = true;
		}
		else {
			throw new IllegalStateException("Unsupported care type [" + aOwnerAssignmentFilterType + "]");
		}
		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMarketId(),
				null,
				null,
				null,
				List.of(aOwnerAssignmentFilterType.getUserRole()),
				true,
				isResponsibleKamUser,
				isResponsibleZoneManager,
				isResponsibleF2mManager,
				aSearchPattern);

		userList.add(0, protocolRequestTOHelper.createAllItemKeyValueOTO());
		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestOverviewOwnerAreas(
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			String aSearchPattern) {

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				getSessionUser(),
				null, false);

		List<BCiKeyValueOTO<BCcDataId, String>> availableOwnerAreaList = systemTOResolver.getAvailableOwnerAreaList(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				aOwnerAssignmentFilterType,
				aSearchPattern);
		return availableOwnerAreaList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_RESPONSIBILITY_OVERVIEW)
	public BCiProtocolRequestResponsibilityOverviewOTO getProtocolRequestResponsibilityOverview(BCcDataId aResponsibleUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO;
		if (aResponsibleUserId == null) {
			userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		}
		else {
			userEO = systemDAO.getUser(aResponsibleUserId, LockMode.NONE);
		}

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				sessionUser,
				userEO.getUserId(),
				false);

		BCiProtocolRequestResponsibilityOverviewItemOTO oneDayOldProtocolRequestResponsibilityOverviewItemOTO = resolveProtocolRequestOverviewResponsibilityItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				protocolRequestSecurityCondition.getResponsibleUserCondition(),
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.ONE_DAY_OLD_REQUESTS);
		BCiProtocolRequestResponsibilityOverviewItemOTO twoDaysOldProtocolRequestResponsibilityOverviewItemOTO = resolveProtocolRequestOverviewResponsibilityItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				protocolRequestSecurityCondition.getResponsibleUserCondition(),
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.TWO_DAYS_OLD_REQUESTS);
		BCiProtocolRequestResponsibilityOverviewItemOTO threeDaysOldProtocolRequestResponsibilityOverviewItemOTO = resolveProtocolRequestOverviewResponsibilityItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				protocolRequestSecurityCondition.getResponsibleUserCondition(),
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.THREE_DAYS_OLD_REQUESTS);
		BCiProtocolRequestResponsibilityOverviewItemOTO moreDaysOldProtocolRequestResponsibilityOverviewItemOTO = resolveProtocolRequestOverviewResponsibilityItem(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				protocolRequestSecurityCondition.getIsConfidential(),
				protocolRequestSecurityCondition.getResponsibleUserCondition(),
				protocolRequestSecurityCondition.getProtocolRequestTypeList(),
				BCnProtocolRequestGridViewType.MORE_DAYS_OLD_REQUESTS);

		BCnPermissionLevel protocolRequestListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				null,
				null);

		BCiProtocolRequestResponsibilityOverviewOTO protocolRequestResponsibilityOverviewOTO = protocolRequestTOHelper.fillProtocolRequestResponsibilityOverviewOTO(
				new BCcgdProtocolRequestResponsibilityOverviewOTO(),
				userEO,
				oneDayOldProtocolRequestResponsibilityOverviewItemOTO,
				twoDaysOldProtocolRequestResponsibilityOverviewItemOTO,
				threeDaysOldProtocolRequestResponsibilityOverviewItemOTO,
				moreDaysOldProtocolRequestResponsibilityOverviewItemOTO,
				protocolRequestListViewingPermissionLevel);

		return protocolRequestResponsibilityOverviewOTO;
	}

	private BCiProtocolRequestResponsibilityOverviewItemOTO resolveProtocolRequestOverviewResponsibilityItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCnProtocolRequestGridViewType aGridViewType) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Pair<Date, Date> dateDatePair = resolveProtocolRequestCreatedInterval(aGridViewType);

		Integer protocolRequestCount = BCsCommonUtils.coalesce(protocolDAO.getProtocolRequestCount(
				aMarketMandantCondition,
				aIsConfidential,
				aResponsibleUserCondition,
				null,
				null,
				null,
				null,
				null,
				dateDatePair.getLeft(),
				dateDatePair.getRight(),
				false,
				aProtocolRequestTypeList), 0L).intValue();

		BCiProtocolRequestResponsibilityOverviewItemOTO protocolRequestResponsibilityOverviewItemOTO = protocolRequestTOHelper.fillProtocolRequestResponsibilityOverviewItemOTO(
				new BCcgdProtocolRequestResponsibilityOverviewItemOTO(),
				protocolRequestCount,
				aGridViewType);
		return protocolRequestResponsibilityOverviewItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_RESPONSIBILITY_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestResponsibilityOverviewUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				!sessionUser.isCurrentMarketInternational() ? sessionUser.getCurrentMarketId() : null,
				null,
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_REQUEST, paramName = PROTOCOL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolRequestCreationResultOTO createProtocolRequest(BCcDataId aProtocolId, Date aValidSince) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		Date minimalValidSince = protocolEO.getValidSince();
		Date maximalValidSince = normalizeValidSince(protocolEO.getValidUntil());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		boolean isProtocolExpired = BCnProtocolState.EXPIRED.equals(protocolEO.getProtocolState())
				|| (BCnProtocolState.CANCELED.equals(protocolEO.getProtocolState()) && currentDate.after(protocolEO.getValidUntil()));

		Date validSince;
		if (isProtocolExpired) {
			if (aValidSince == null) {
				BCiProtocolRequestCreationResultOTO protocolRequestCreationResultOTO = protocolRequestTOHelper.fillProtocolRequestCreationResultOTO(
						new BCcgdProtocolRequestCreationResultOTO(),
						true,
						minimalValidSince,
						maximalValidSince,
						null);
				return protocolRequestCreationResultOTO;
			}
			validSince = aValidSince;
		}
		else {
			if (aValidSince != null) {
				throw new IllegalArgumentException("Valid since must be null!");
			}
			Calendar calendar = Calendar.getInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
			validSince = BCsCommonUtils.resolveMaxValue(normalizeValidSince(calendar.getTime()), protocolEO.getValidSince());
			if (BCsDateTimeUtils.dateDifference(maximalValidSince, validSince) >= BCsDateTimeUtils.MILLISECONDS_PER_DAY) {
				validSince = normalizeValidSince(validSince, 1);
			}
		}

		if ((maximalValidSince != null && validSince.compareTo(maximalValidSince) > 0)
				|| (minimalValidSince != null && validSince.compareTo(minimalValidSince) < 0)) {
			throw new IllegalArgumentException(
					"Invalid valid since! [" + validSince + "] Max validsince: [" + maximalValidSince + "], Min valid since: [" + minimalValidSince
							+ "]!");
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				validSince);
		if (protocolBaseConditionEO == null) {
			if (!isProtocolExpired) {

				List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
						null,
						protocolTypeEO.getProtocolTypeId(),
						null,
						null,
						BCcDateRange.of(null, maximalValidSince),
						BCcDateRange.of(minimalValidSince, null),
						null,
						null,
						null,
						null,
						null,
						null,
						BCnProtocolBaseConditionState.getReleasedStateSet(),
						null);

				protocolBaseConditionEO = protocolBaseConditionList.stream()
						.max(Comparator.comparing(BCcProtocolBaseConditionEO::getValidUntil))
						.orElse(null);

				if (protocolBaseConditionEO != null) {
					BCcDateRange dateIntersection = BCsCommonUtils.resolveIntersection(
							BCcDateRange.of(minimalValidSince, maximalValidSince),
							BCcDateRange.of(protocolBaseConditionEO.getValidSince(), protocolBaseConditionEO.getValidUntil()));
					if (dateIntersection != null) {
						validSince = normalizeValidSince(dateIntersection.getEndDate());
					}
					else {
						protocolBaseConditionEO = null;
					}
				}
			}

			if (protocolBaseConditionEO == null) {
				String validSinceValue = BCsCommonUtils
						.formatShortDate(validSince, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_PROTOCOLREQUESTWITHOUTBASECONDITIONS,
								validSinceValue),
						BCnMessageType.WARNING);
			}
		}

		BCiProtocolRequestCreationResultOTO protocolRequestCreationResultOTO = createProtocolRequest(
				sessionUser,
				protocolEO,
				protocolBaseConditionEO,
				BCnProtocolRequestType.REQUEST_FOR_DISCOUNT,
				validSince);
		return protocolRequestCreationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_CANCELLATION_REQUEST, paramName = PROTOCOL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolEO.class, idParamName = PROTOCOL_ID_PARAM_NAME)
	public BCiProtocolRequestCreationResultOTO createProtocolCancellationRequest(BCcDataId aProtocolId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.PESSIMISTIC_WRITE);

		BCiProtocolRequestCreationResultOTO protocolRequestCreationResultOTO = createProtocolRequest(
				sessionUser,
				protocolEO,
				protocolEO.getProtocolBaseCondition(),
				BCnProtocolRequestType.REQUEST_FOR_CANCELLATION,
				protocolEO.getValidSince());
		return protocolRequestCreationResultOTO;
	}

	private BCiProtocolRequestCreationResultOTO createProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolRequestType aProtocolRequestType,
			Date aValidSince) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		Date createdAtStartDate = BCsDateTimeUtils.resolveStartOfDay(
				modificationContext.getModificationDate(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date createdAtEndDate = BCsDateTimeUtils.resolveEndOfDay(
				modificationContext.getModificationDate(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolEO.getProtocolId(),
				null,
				null,
				null,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.REQUEST_FOR_CANCELLATION),
				null,
				null,
				createdAtStartDate,
				createdAtEndDate,
				null);

		BCcProtocolRequestEO protocolRequestEO = protocolTOResolver.createProtocolRequest(
				aSessionUser,
				modificationContext,
				aProtocolEO,
				aProtocolBaseConditionEO,
				aProtocolRequestType,
				aValidSince);

		BCiProtocolRequestViewDescriptorOTO protocolRequestViewDescriptorOTO = protocolRequestTOHelper.fillProtocolRequestViewDescriptorOTO(
				new BCcgdProtocolRequestViewDescriptorOTO(),
				protocolRequestEO,
				!protocolRequestList.isEmpty());

		BCiProtocolRequestCreationResultOTO protocolRequestCreationResultOTO = protocolRequestTOHelper.fillProtocolRequestCreationResultOTO(
				new BCcgdProtocolRequestCreationResultOTO(),
				false,
				null,
				null,
				protocolRequestViewDescriptorOTO);
		return protocolRequestCreationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_REQUEST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public void deleteProtocolRequest(BCcDataId aProtocolRequestId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		protocolCoreService.deleteProtocolRequestPendingTransactions(aProtocolRequestId);

		protocolRequestEO.setChangeTimestamp(aChangeTimestamp);
		protocolDAO.deleteProtocolRequest(protocolRequestEO);

		protocolEO.setForceDirty(true);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestDataOTO getProtocolRequestData(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolRequestDataOTO protocolRequestDataOTO = resolveProtocolRequestData(sessionUser, aProtocolRequestId);

		return protocolRequestDataOTO;
	}

	private BCiProtocolRequestDataOTO resolveProtocolRequestData(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCnPermissionLevel protocolRequestFinancingTypeModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestFinancingTypeModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestId);

		BCiProtocolRequestFinancingDataOTO protocolRequestFinancingDataTO;

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO;
		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
					protocolRequestEO.getProtocolRequestId(),
					LockMode.NONE);

			protocolRequestFinancingDataTO = protocolRequestTOHelper.fillProtocolRequestFinancingDataOTO(
					new BCcgdProtocolRequestFinancingDataOTO(),
					protocolRequestSolicitationEO,
					protocolRequestFinancingTypeModificationPermissionLevel);
		}
		else {
			protocolRequestSolicitationEO = null;
			protocolRequestFinancingDataTO = protocolRequestTOHelper.fillProtocolRequestFinancingDataOTO(
					new BCcgdProtocolRequestFinancingDataOTO(),
					protocolRequestEO,
					protocolRequestFinancingTypeModificationPermissionLevel);
		}

		BCnPermissionLevel protocolRequestSolicitationScoringDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestSolicitationScoringDataViewingPermissionLevel(
				aSessionUser,
				protocolRequestEO.getProtocolRequestId());
		BCiProtocolRequestSolicitationScoringDataOTO protocolRequestScoringDataOTO;
		if (BCnPermissionLevel.ENABLED.equals(protocolRequestSolicitationScoringDataViewingPermissionLevel)) {
			protocolRequestScoringDataOTO = resolveProtocolRequestScoringData(
					aSessionUser,
					protocolRequestSolicitationEO);
		}
		else {
			protocolRequestScoringDataOTO = null;
		}

		BCnPermissionLevel protocolRequestDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolRequestDeletionPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestStateModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestStateModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestResponsibleUserGroupModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestResponsibleUserGroupModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestAssignmentModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestDealerInfoViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestDealerInfoViewingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);

		BCnPermissionLevel protocolRequestProtocolDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestProtocolDataViewingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestCarModelListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelListViewingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel profitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				null,
				aProtocolRequestId,
				true);
		BCnPermissionLevel protocolRequestSolicitationDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestSolicitationDataViewingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);

		BCiProtocolRequestDataOTO protocolRequestDataOTO = protocolRequestTOHelper.fillProtocolRequestDataOTO(
				new BCcgdProtocolRequestDataOTO(),
				protocolRequestEO,
				protocolRequestFinancingDataTO,
				protocolRequestScoringDataOTO,
				protocolRequestDeletionPermissionLevel,
				protocolRequestStateModificationPermissionLevel,
				protocolRequestEO.getResponsibleUser() != null ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN,
				protocolRequestEO.getResponsibleUser() != null
						? BCnPermissionLevel.HIDDEN
						: protocolRequestResponsibleUserGroupModificationPermissionLevel,
				protocolRequestAssignmentModificationPermissionLevel,
				protocolRequestDealerInfoViewingPermissionLevel,
				protocolRequestSolicitationScoringDataViewingPermissionLevel, protocolRequestProtocolDataViewingPermissionLevel,
				protocolRequestCarModelListViewingPermissionLevel,
				profitabilityStudyDataViewingPermissionLevel, protocolRequestSolicitationDataViewingPermissionLevel
		);

		return protocolRequestDataOTO;
	}

	private BCiProtocolRequestSolicitationScoringDataOTO resolveProtocolRequestScoringData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {

		if (aProtocolRequestSolicitationEO == null) {
			return null;
		}

		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = aProtocolRequestSolicitationEO.getProtocolBaseCondition().getScoringGroupProtocolBaseCondition();
		if (scoringGroupProtocolBaseConditionEO == null) {
			return null;
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup();

		BCcCustomerEO customerEO = aProtocolRequestSolicitationEO.getProtocol().getCustomer();
		BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitationEO =
				customerEO.getScoringReferenceProtocolRequestSolicitation() != null
						? customerEO.getScoringReferenceProtocolRequestSolicitation()
						: null;

		BCigdProtocolRequestSolicitationScoringInfoOTO customerReferenceProtocolSolicitationScoringInfoOTO = null;
		if (scoringReferenceProtocolRequestSolicitationEO != null) {
			BCnPermissionLevel protocolRequestDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(
					aSessionUser,
					scoringReferenceProtocolRequestSolicitationEO.getProtocolRequestId());

			BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = recalculateScoringGroupProtocolType(
					scoringReferenceProtocolRequestSolicitationEO,
					scoringGroupEO);
			customerReferenceProtocolSolicitationScoringInfoOTO = protocolRequestTOHelper.fillProtocolRequestSolicitationScoringInfoOTO(
					new BCcgdProtocolRequestSolicitationScoringInfoOTO(),
					scoringReferenceProtocolRequestSolicitationEO,
					scoringGroupProtocolTypeEO,
					protocolRequestDataViewingPermissionLevel);
		}

		BCnPermissionLevel protocolRequestSolicitationScoringAdoptionPermissionLevel = protocolSecurityResolver.resolveProtocolRequestSolicitationScoringAdoptionPermissionLevel(
				aSessionUser,
				aProtocolRequestSolicitationEO.getProtocolRequestId());

		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = recalculateScoringGroupProtocolType(
				aProtocolRequestSolicitationEO,
				scoringGroupEO);

		BCigdProtocolRequestSolicitationScoringInfoOTO protocolRequestSolicitationScoringInfoOTO = protocolRequestTOHelper.fillProtocolRequestSolicitationScoringInfoOTO(
				new BCcgdProtocolRequestSolicitationScoringInfoOTO(),
				aProtocolRequestSolicitationEO,
				scoringGroupProtocolTypeEO,
				BCnPermissionLevel.HIDDEN);

		BCigdProtocolRequestSolicitationScoringDataOTO protocolRequestSolicitationScoringDataOTO = protocolRequestTOHelper.fillProtocolRequestSolicitationScoringDataOTO(
				new BCcgdProtocolRequestSolicitationScoringDataOTO(),
				customerReferenceProtocolSolicitationScoringInfoOTO,
				protocolRequestSolicitationScoringInfoOTO,
				protocolRequestSolicitationScoringAdoptionPermissionLevel);

		return protocolRequestSolicitationScoringDataOTO;
	}

	private BCcScoringGroupProtocolTypeEO recalculateScoringGroupProtocolType(
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCcScoringGroupEO aScoringGroupEO) {

		if (aScoringGroupEO == null) {
			return null;
		}

		BigDecimal points = aProtocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection().stream()
				.map(e -> e.getScoringKpiValue().getPoints()).reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);

		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.filter(e -> e.getPointsFrom().compareTo(points) <= 0)
				.filter(e -> e.getPointsTo().compareTo(points) >= 0)
				.findFirst().orElse(null);

		return scoringGroupProtocolTypeEO;

	}

	private BCiProtocolRequestValidSinceDataOTO resolveProtocolRequestValidSinceData(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		Date minimalValidSince = resolveMinimalValidSince(protocolRequestEO);
		Date maximalValidSince = resolveMaximalValidSince(protocolRequestEO);

		BCnPermissionLevel protocolRequestValidSinceModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestValidSinceModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestId);

		BCigdProtocolRequestValidSinceDataOTO protocolRequestValidSinceDataOTO = protocolRequestTOHelper.fillProtocolRequestValidSinceDataOTO(
				new BCcgdProtocolRequestValidSinceDataOTO(),
				protocolRequestEO,
				minimalValidSince,
				maximalValidSince,
				protocolRequestValidSinceModificationPermissionLevel);

		return protocolRequestValidSinceDataOTO;
	}

	private Date resolveMinimalValidSince(BCcProtocolRequestEO aProtocolRequestEO) {
		if (!BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestEO.getProtocolRequestType())) {
			return normalizeValidSince(aProtocolRequestEO.getEffectiveProtocolValidSince());
		}

		boolean protocolCarModelExist = aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
				.anyMatch(e -> e.getProtocolCarModel() != null && !BCnProtocolRequestCarModelState.NONE.equals(e.getState()));

		if (!protocolCarModelExist) {
			return normalizeValidSince(aProtocolRequestEO.getEffectiveProtocolValidSince());
		}

		return BCsCommonUtils.resolveMaxValue(
				normalizeValidSince(BCsDateTimeUtils.createCurrentDate()),
				aProtocolRequestEO.getEffectiveProtocolValidSince());
	}

	private Date resolveMaximalValidSince(BCcProtocolRequestEO aProtocolRequestEO) {
		return normalizeValidSince(aProtocolRequestEO.getValidUntil());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public void initializeProtocolRequest(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCnPermissionLevel protocolRequestProtocolBaseConditionStateModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestProtocolBaseConditionValidationPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		if (BCnPermissionLevel.ENABLED.equals(protocolRequestProtocolBaseConditionStateModificationPermissionLevel)) {
			updateProtocolRequestBaseCondition(sessionUser, modificationContext, protocolRequestEO);
		}

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolRequestInitializingPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			protocolCoreService.initializeProtocolRequest(modificationContext, protocolRequestEO.getProtocolRequestId());
			protocolCoreService.updateProtocolRequestCarModels(protocolRequestEO.getProtocolRequestId());
		}
		updateProtocolRequestProtocolData(protocolRequestEO);
		updateProtocolRequestCarModelsInconsistencies(protocolRequestEO);
		updateProtocolRequestCarModelSetInconsistencies(protocolRequestEO);
	}

	private boolean updateProtocolRequestBaseCondition(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {

		BCnProtocolRequestState state = aProtocolRequestEO.getProtocolRequestState();
		if (!BCnProtocolRequestState.CREATED.equals(state) && !BCnProtocolRequestState.INITIALIZATION.equals(state)
				&& !BCnProtocolRequestState.WAITING.equals(state)) {
			return false;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionEO currentProtocolBaseConditionEO = aProtocolRequestEO.getProtocolBaseCondition();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				currentProtocolBaseConditionEO.getProtocolType().getProtocolTypeId(),
				aProtocolRequestEO.getValidSince());

		if (protocolBaseConditionEO == null) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_PROTOCOLREQUESTWITHOUTBASECONDITIONS,
							aProtocolRequestEO.getValidSince()),
					BCnMessageType.ERROR);
		}

		if (BCsObjectUtils.objectsEqual(currentProtocolBaseConditionEO, protocolBaseConditionEO)) {
			return false;
		}

		aProtocolRequestEO.setProtocolBaseCondition(protocolBaseConditionEO);

		protocolCoreService.updateProtocolRequestCarModels(aProtocolRequestEO.getProtocolRequestId());
		updateProtocolRequestData(aModificationContext, aProtocolRequestEO);
		invalidateCurrentProtocolRequestFinancialWorkflow(aSessionUser, aModificationContext, aProtocolRequestEO);

		protocolDAO.flush();
		protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestEO.getProtocolRequestId());
		return true;
	}

	private void updateProtocolRequestCarModelsInconsistencies(BCcProtocolRequestEO aProtocolRequestEO) {
		BCnProtocolRequestState state = aProtocolRequestEO.getProtocolRequestState();
		if (!BCnProtocolRequestState.CREATED.equals(state) && !BCnProtocolRequestState.INITIALIZATION.equals(state)
				&& !BCnProtocolRequestState.WAITING.equals(state)) {
			return;
		}

		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : aProtocolRequestEO.getProtocolRequestCarModelCollection()) {
			protocolCoreService.updateProtocolRequestCarModelInconsistencies(protocolRequestCarModelEO.getProtocolRequestCarModelId());
		}
	}

	private void updateProtocolRequestCarModelSetInconsistencies(BCcProtocolRequestEO aProtocolRequestEO) {

		if (aProtocolRequestEO.getCarModelSetInconsistent() != null) {
			return;
		}

		BCnProtocolCarModelSetType carModelSetType = aProtocolRequestEO.getProtocol().getProtocolBaseCondition().getProtocolType().getCarModelSetType();
		if (!BCnProtocolCarModelSetType.CUSTOM.equals(carModelSetType)) {
			return;
		}

		try {
			protocolCoreService.validateProtocolCarModels(aProtocolRequestEO.getProtocol().getProtocolId());
			aProtocolRequestEO.setCarModelSetInconsistent(false);
		}
		catch (Exception aException) {
			if (aException instanceof BCxCarModelOverlappingException) {
				aProtocolRequestEO.setCarModelSetInconsistent(true);
			}
			else {
				getLog().warn("Protocol inconsistent [" + aProtocolRequestEO.getProtocol().getProtocolId() + "]!", aException);
			}
		}

	}

	private void updateProtocolRequestProtocolData(BCcProtocolRequestEO aProtocolRequestEO) {
		BCnProtocolRequestState state = aProtocolRequestEO.getProtocolRequestState();
		if (!BCnProtocolRequestState.CREATED.equals(state) && !BCnProtocolRequestState.INITIALIZATION.equals(state)
				&& !BCnProtocolRequestState.WAITING.equals(state)) {
			return;
		}
		if (!aProtocolRequestEO.isProtocolDataSupported()) {
			protocolCoreService.updateProtocolRequest(aProtocolRequestEO.getProtocolRequestId(), false);
		}
		if (aProtocolRequestEO.getResponsibleUser() != null) {
			BCnProtocolRequestResponsibleUserGroup responsibleUserGroup = protocolCoreService.resolveProtocolRequestResponsibleUserGroup(
					aProtocolRequestEO.getProtocol().getProtocolId(),
					aProtocolRequestEO.getResponsibleUser().getUserId());

			aProtocolRequestEO.setResponsibleUser(null);
			aProtocolRequestEO.setResponsibleUserGroup(responsibleUserGroup);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_STATE, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestDetailOTO getProtocolRequestDetail(BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCiOpportunityDataOTO opportunityDataOTO = opportunityTOResolver.resolveOpportunityDataForProtocolRequest(
				protocolRequestEO.getProtocol(),
				protocolRequestEO);

		List<BCiProtocolRequestStateItemOTO> protocolRequestStateList = protocolRequestStateResolver.resolveAvailableProtocolRequestStateOTOList(
				protocolRequestEO);
		BCiProtocolRequestDetailOTO protocolRequestDetailOTO = protocolRequestTOHelper.fillProtocolRequestDetailOTO(
				new BCcgdProtocolRequestDetailOTO(),
				protocolRequestEO,
				protocolRequestStateList,
				opportunityDataOTO);

		return protocolRequestDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_VALID_SINCE, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiModificationResultOTO modifyProtocolRequestValidSince(
			BCcDataId aProtocolRequestId,
			BCcDataId aOpportunityId,
			Date aValidSince,
			Long aChangeTimestamp,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		BCcProtocolBaseConditionEO newProtocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				normalizedValidSince);

		validateProtocolRequestValidSince(protocolRequestEO, newProtocolBaseConditionEO, normalizedValidSince);

		boolean protocolBaseConditionChanged = !BCsObjectUtils.objectsEqual(
				newProtocolBaseConditionEO,
				protocolRequestEO.getProtocolBaseCondition());
		if (protocolBaseConditionChanged && !aForceUpdate) {
			Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = protocolRequestEO.getProtocolRequestCarModelCollection();
			boolean conflictExists = protocolRequestCarModelCollection.stream()
					.map(BCcProtocolRequestCarModelEO::getTransformType)
					.filter(Objects::nonNull)
					.anyMatch(e -> BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(e)
							|| BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(e));

			if (conflictExists) {
				BCiMessageOTO messageOTO = protocolRequestTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_INVALIDPROTOCOLREQUESTVALIDSINCE));

				BCiModificationResultOTO modificationResultOTO = protocolRequestTOHelper.fillModificationResultOTO(
						new BCcgdModificationResultOTO(),
						false,
						messageOTO);
				return modificationResultOTO;
			}
		}

		boolean changed = updateValue(
				normalizedValidSince,
				protocolRequestEO.getValidSince(),
				protocolRequestEO::setValidSince,
				false);
		changed = updateValue(
				newProtocolBaseConditionEO,
				protocolRequestEO.getProtocolBaseCondition(),
				protocolRequestEO::setProtocolBaseCondition,
				changed);

		protocolRequestEO.setChangeTimestamp(aChangeTimestamp);

		if (changed) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			protocolCoreService.updateProtocolRequestCarModels(protocolRequestEO.getProtocolRequestId());
			updateProtocolRequestData(modificationContext, protocolRequestEO);

			protocolDAO.flush();
			protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestId);
		}

		BCiModificationResultOTO modificationResultOTO = protocolRequestTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);
		return modificationResultOTO;
	}

	private void validateProtocolRequestValidSince(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolBaseConditionEO aNewProtocolBaseConditionEO,
			Date aValidSince) {

		Date minimalValidSince = resolveMinimalValidSince(aProtocolRequestEO);
		Date maximalValidSince = resolveMaximalValidSince(aProtocolRequestEO);

		validateDate(aValidSince, minimalValidSince, maximalValidSince, "validSince");
		if (!aValidSince.before(aProtocolRequestEO.getValidUntil())) {
			throw new IllegalArgumentException("Invalid protocol request valid since  [" + aValidSince + "]. It is after the request validity ["
					+ aProtocolRequestEO.getValidUntil() + "] ");
		}

		if (aNewProtocolBaseConditionEO == null) {
			BCcProtocolTypeEO protocolTypeEO = aProtocolRequestEO.getProtocolBaseCondition().getProtocolType();

			String formattedValidSince = BCsCommonUtils.formatShortDate(
					aValidSince,
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_VALID_SINCE_DATA_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_INVALIDPROTOCOLREQUESTVALIDSINCE1,
							protocolTypeEO.getProtocolTypeName(),
							formattedValidSince),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_STATE, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestStateModificationResultOTO modifyProtocolRequestState(
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestState aProtocolRequestState,
			BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			String aComment,
			BCcDataId aOpportunityId,
			Long aChangeTimestamp,
			List<String> aSkippedValidationList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolRequestStateModificationResultOTO protocolRequestStateModificationResultOTO = getTransactionalModificationExecutor().executeModification(
				() -> modifyProtocolRequestState(
						sessionUser,
						aProtocolRequestId,
						aProtocolRequestState,
						aResponsibleUserGroup,
						aComment,
						aOpportunityId,
						aChangeTimestamp,
						aSkippedValidationList),
				aProtocolRequestStateModificationResultOTO -> !aProtocolRequestStateModificationResultOTO.isSuccess());

		return protocolRequestStateModificationResultOTO;
	}

	private BCiProtocolRequestStateModificationResultOTO modifyProtocolRequestState(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestState aProtocolRequestState,
			BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			String aComment,
			BCcDataId aOpportunityId,
			Long aChangeTimestamp,
			List<String> aSkippedValidationList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		if (!BCsObjectUtils.objectsEqual(aProtocolRequestState, protocolRequestEO.getProtocolRequestState())
				&& BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)) {

			BCiMessageOTO messageOTO = validateApprovedProtocolRequest(aSessionUser, modificationContext, protocolRequestEO);
			if (messageOTO != null) {
				BCiProtocolRequestStateModificationResultOTO protocolRequestStateModificationResultOTO = protocolRequestTOHelper.fillProtocolRequestStateModificationResultOTO(
						new BCcgdProtocolRequestStateModificationResultOTO(),
						false,
						messageOTO,
						Collections.emptyList());

				return protocolRequestStateModificationResultOTO;
			}
		}

		boolean protocolRequestStateChangedNeeded = !BCsObjectUtils.objectsEqual(
				aProtocolRequestState,
				protocolRequestEO.getProtocolRequestState());
		boolean changed = updateValue(
				null,
				protocolRequestEO.getResponsibleUser(),
				protocolRequestEO::setResponsibleUser,
				protocolRequestStateChangedNeeded);
		changed = updateValue(
				aResponsibleUserGroup,
				protocolRequestEO.getResponsibleUserGroup(),
				protocolRequestEO::setResponsibleUserGroup,
				changed);
		changed = updateValue(aComment, protocolRequestEO.getComment(), protocolRequestEO::setComment, changed);

		protocolRequestEO.setChangeTimestamp(aChangeTimestamp);
		if (changed) {
			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}

		BCiProtocolRequestStateModificationResultOTO protocolRequestStateModificationResultOTO = protocolRequestStateResolver.modifyProtocolRequestState(
				aSessionUser,
				modificationContext,
				aProtocolRequestId,
				aProtocolRequestState,
				aOpportunityId,
				(aIsSuccess, aMessageOTO, aMessageList) -> protocolRequestTOHelper.fillProtocolRequestStateModificationResultOTO(
						new BCcgdProtocolRequestStateModificationResultOTO(),
						aIsSuccess,
						aMessageOTO,
						aMessageList),
				true,
				aSkippedValidationList);

		return protocolRequestStateModificationResultOTO;

	}

	private BCiMessageOTO validateApprovedProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {

		boolean protocolRequestBaseConditionChanged = updateProtocolRequestBaseCondition(
				aSessionUser,
				aModificationContext,
				aProtocolRequestEO);
		if (protocolRequestBaseConditionChanged) {

			BCiMessageOTO messageOTO = protocolRequestTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_BASECONDITIONHASCHANGED));
			return messageOTO;
		}

		Date validSince = aProtocolRequestEO.getValidSince();
		Date minimalValidSince = resolveMinimalValidSince(aProtocolRequestEO);
		Date maximalValidSince = resolveMaximalValidSince(aProtocolRequestEO);

		if ((minimalValidSince != null && minimalValidSince.after(validSince))
				|| (maximalValidSince != null && maximalValidSince.before(validSince))) {

			BCiMessageOTO messageOTO = protocolRequestTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.ERROR,
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_INVLIADREQUESTVALIDSINCE));

			return messageOTO;
		}

		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_RESPONSIBLE_USER_GROUP, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public void modifyProtocolRequestResponsibleUserGroup(
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);
		boolean changed = updateValue(
				aResponsibleUserGroup,
				protocolRequestEO.getResponsibleUserGroup(),
				protocolRequestEO::setResponsibleUserGroup,
				false);
		changed = updateValue(null, protocolRequestEO.getResponsibleUser(), protocolRequestEO::setResponsibleUser, changed);
		protocolRequestEO.setChangeTimestamp(aChangeTimestamp);

		if (changed) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}
	}

	/* HPTASK simon.kohout 20.09.2023 11:15 move to resolver */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_FINANCING_TYPE, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public void modifyProtocolRequestFinancingType(
			BCcDataId aProtocolRequestId,
			BCnProtocolFinancingType aProtocolFinancingType,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestSolicitationEO protocolRequestEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.PESSIMISTIC_WRITE);

		boolean changed = updateValue(
				aProtocolFinancingType,
				protocolRequestEO.getSolicitationProtocolFinancingType(),
				protocolRequestEO::setSolicitationProtocolFinancingType,
				false);
		protocolRequestEO.setChangeTimestamp(aChangeTimestamp);

		if (changed) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_FINANCING_TYPE, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(BCcDataId aProtocolRequestId) {
		return List.of(BCnProtocolFinancingType.F2M_PROTOCOL, BCnProtocolFinancingType.CASH_PROTOCOL);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestAssignmentOTO getProtocolRequestAssignment(BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCiProtocolRequestAssignmentOTO protocolRequestAssignmentOTO = protocolRequestTOHelper.fillProtocolRequestAssignmentOTO(
				new BCcgdProtocolRequestAssignmentOTO(),
				protocolRequestEO);

		return protocolRequestAssignmentOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT, paramName = "aProtocolRequestAssignmentITO.protocolRequestId")
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = "aProtocolRequestAssignmentITO.protocolRequestId")
	public BCiProtocolRequestAssignmentModificationResultOTO modifyProtocolRequestAssignment(BCiProtocolRequestAssignmentITO aProtocolRequestAssignmentITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(
				aProtocolRequestAssignmentITO.getProtocolRequestId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolRequestAssignmentITO.getProtocolTypeId(), LockMode.NONE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCiProtocolRequestAssignmentModificationResultOTO protocolRequestAssignmentModificationResultOTO = protocolRequestAssignmentResolver.modifyProtocolRequestAssignment(
				sessionUser,
				modificationContext,
				new BCcgdProtocolRequestAssignmentModificationResultOTO(),
				protocolRequestEO,
				protocolTypeEO,
				aProtocolRequestAssignmentITO.getPromoCodeList(),
				true);

		if (protocolRequestAssignmentModificationResultOTO.isSuccess()
				&& BCsObjectUtils.objectsEqual(
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestAssignmentModificationResultOTO.getProtocolRequestId())) {

			updateProtocolRequestData(modificationContext, protocolRequestEO);
			invalidateCurrentProtocolRequestFinancialWorkflow(sessionUser, modificationContext, protocolRequestEO);
		}

		return protocolRequestAssignmentModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(protocolEO, true, false);

		List<BCcProtocolTypeEO> protocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
				protocolEO.getCustomer(),
				protocolTypeEO.getMarketMandant(),
				compatibleOriginTypeSet,
				null,
				protocolRequestEO.getValidSince());

		List<BCiProtocolTypeKeyValueOTO> availableProtocolTypeList = protocolTypeList.stream()
				.sorted(Comparator.comparing(BCcProtocolTypeEO::getProtocolTypeName))
				.map(e -> protocolRequestTOHelper.fillProtocolTypeKeyValueOTO(new BCcgdProtocolTypeKeyValueOTO(), e))
				.collect(Collectors.toList());

		return availableProtocolTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolTypeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				protocolRequestEO.getValidSince());

		if (protocolBaseConditionEO == null) {
			return Collections.emptyList();
		}

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.map(e -> protocolRequestTOHelper.fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e.getPromoCode()))
				.collect(Collectors.toList());
		return promoCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_PROTOCOL_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestProtocolDataOTO getProtocolRequestProtocolData(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		List<BCiProtocolPromoCodeOTO> currentProtocolPromoCodeList = new ArrayList<>();
		List<BCiProtocolPromoCodeOTO> protocolPromoCodeList = new ArrayList<>();
		for (BCcProtocolRequestPromoCodeEO protocolRequestPromoCodeEO : protocolRequestEO.getProtocolRequestPromoCodeCollection()) {

			if (Boolean.TRUE.equals(protocolRequestPromoCodeEO.getCurrentSelected())) {
				currentProtocolPromoCodeList.add(
						protocolTOHelper.fillProtocolPromoCodeOTO(
								new BCcgdProtocolPromoCodeOTO(),
								protocolRequestEO.getCurrentProtocolValidSince(),
								protocolRequestEO.getCurrentProtocolValidUntil(),
								protocolRequestPromoCodeEO.getPromoCode(),
								BCnPermissionLevel.HIDDEN));
			}
			if (Boolean.TRUE.equals(protocolRequestPromoCodeEO.getSelected())) {
				protocolPromoCodeList.add(
						protocolTOHelper.fillProtocolPromoCodeOTO(
								new BCcgdProtocolPromoCodeOTO(),
								protocolRequestEO.getValidSince(),
								protocolRequestEO.getValidUntil(),
								protocolRequestPromoCodeEO.getPromoCode(),
								BCnPermissionLevel.HIDDEN));
			}
		}

		List<BCiProtocolBenefitOTO> currentProtocolBenefitList = new ArrayList<>();
		List<BCiProtocolBenefitOTO> protocolBenefitList = new ArrayList<>();

		for (BCcProtocolRequestBenefitEO protocolRequestBenefitEO : protocolRequestEO.getProtocolRequestBenefitCollection()) {
			if (Boolean.TRUE.equals(protocolRequestBenefitEO.getCurrentSelected())) {
				currentProtocolBenefitList.add(
						protocolTOHelper.fillProtocolBenefitOTO(
								new BCcgdProtocolBenefitOTO(),
								protocolRequestBenefitEO.getBenefit(),
								protocolRequestBenefitEO.getBenefitName(),
								protocolRequestBenefitEO.getCurrentDescription()));
			}
			if (Boolean.TRUE.equals(protocolRequestBenefitEO.getSelected())) {
				protocolBenefitList.add(
						protocolTOHelper.fillProtocolBenefitOTO(
								new BCcgdProtocolBenefitOTO(),
								protocolRequestBenefitEO));
			}
		}

		Date protocolMinimalValidSince = protocolTOResolver.resolveProtocolRequestProtocolMinimalValidSince(protocolRequestEO);
		Date protocolMaximalValidSince = protocolTOResolver.resolveProtocolRequestProtocolMaximalValidSince(protocolRequestEO);

		BCnPermissionLevel protocolRequestPromoCodeDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolRequestPromoCodeDeletionPermissionLevel(
				sessionUser,
				protocolRequestEO.getProtocolRequestId());
		BCnPermissionLevel protocolRequestProtocolDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestProtocolDataModificationPermissionLevel(
				sessionUser,
				protocolRequestEO.getProtocolRequestId());

		BCiProtocolRequestProtocolDataOTO protocolRequestProtocolDataOTO = protocolRequestTOHelper.fillProtocolRequestProtocolDataOTO(
				new BCcgdProtocolRequestProtocolDataOTO(),
				protocolRequestEO,
				currentProtocolPromoCodeList,
				protocolPromoCodeList,
				currentProtocolBenefitList,
				protocolBenefitList,
				protocolMinimalValidSince,
				protocolMaximalValidSince,
				protocolRequestPromoCodeDeletionPermissionLevel,
				protocolRequestProtocolDataModificationPermissionLevel);
		return protocolRequestProtocolDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADOPT_PROTOCOL_REQUEST_SOLICITATION_SCORING, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, useAuthorizationParameter = true)
	public BCiProtocolRequestScoringAdoptionResultOTO adoptProtocolRequestSolicitationScoring(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = protocolRequestSolicitationEO.getProtocol().getCustomer();

		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolRequestSolicitationEO.getProtocolBaseCondition().getScoringGroupProtocolBaseCondition();
		if (scoringGroupProtocolBaseConditionEO == null) {
			throw new IllegalArgumentException("Base condition is not part of scoring group!");
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup();
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = recalculateScoringGroupProtocolType(
				protocolRequestSolicitationEO,
				scoringGroupEO);
		if (scoringGroupProtocolTypeEO == null || BCsObjectUtils.objectsEqual(
				scoringGroupProtocolTypeEO.getProtocolType(),
				protocolRequestSolicitationEO.getProtocolBaseCondition().getProtocolType())) {

			customerEO.setScoringReferenceProtocolRequestSolicitation(protocolRequestSolicitationEO);

			BCigdProtocolRequestScoringAdoptionResultOTO protocolRequestScoringAdoptionResultOTO = protocolRequestTOHelper.fillProtocolRequestScoringAdoptionResultOTO(
					new BCcgdProtocolRequestScoringAdoptionResultOTO(),
					true,
					null,
					protocolRequestSolicitationEO);

			return protocolRequestScoringAdoptionResultOTO;
		}

		BCcProtocolTypeEO protocolTypeEO = scoringGroupProtocolTypeEO.getProtocolType();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				protocolRequestSolicitationEO.getValidSince());

		if (protocolBaseConditionEO == null) {
			throw new IllegalStateException(
					"No valid base condition found for [" + protocolTypeEO.getProtocolTypeId() + "/" + protocolRequestSolicitationEO.getValidSince()
							+ "]");
		}

		List<BCcDataId> promoCodeIdList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.filter(BCcProtocolBaseConditionPromoCodeEO::isDefault)
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toList());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		BCigdProtocolRequestScoringAdoptionResultOTO protocolRequestAssignmentModificationResultOTO = protocolRequestAssignmentResolver.modifyProtocolRequestAssignment(
				sessionUser,
				modificationContext,
				new BCcgdProtocolRequestScoringAdoptionResultOTO(),
				protocolRequestSolicitationEO,
				protocolTypeEO,
				promoCodeIdList,
				false);

		if (protocolRequestAssignmentModificationResultOTO.isSuccess()) {
			BCcDataId newProtocolRequestId = protocolRequestAssignmentModificationResultOTO.getProtocolRequestId();
			BCcProtocolRequestSolicitationEO newProtocolRequestSolicitationEO;
			if (BCsObjectUtils.objectsEqual(protocolRequestSolicitationEO.getProtocolRequestId(), newProtocolRequestId)) {
				newProtocolRequestSolicitationEO = protocolRequestSolicitationEO;
				customerEO.setScoringReferenceProtocolRequestSolicitation(protocolRequestSolicitationEO);

				updateProtocolRequestData(modificationContext, protocolRequestSolicitationEO);
				invalidateCurrentProtocolRequestFinancialWorkflow(sessionUser, modificationContext, protocolRequestSolicitationEO);
			}
			else {
				newProtocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
						newProtocolRequestId,
						LockMode.NONE);
				customerEO.setScoringReferenceProtocolRequestSolicitation(newProtocolRequestSolicitationEO);
			}

			for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : newProtocolRequestSolicitationEO.getProtocolRequestCarModelCollection()) {
				protocolCoreService.updateProtocolRequestCarModel(
						protocolRequestCarModelEO.getProtocolRequestCarModelId(),
						null,
						aProtocolRequestCarModelRequestedData -> {
							BCcDataId protocolBaseConditionCarModelId = aProtocolRequestCarModelRequestedData.getProtocolBaseConditionCarModelId();
							if (protocolBaseConditionCarModelId == null && aProtocolRequestCarModelRequestedData.getRequestedDiscount() != null) {
								return;
							}

							BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
									protocolBaseConditionCarModelId,
									LockMode.NONE);
							aProtocolRequestCarModelRequestedData.setRequestedDiscount(protocolBaseConditionCarModelEO.getDefaultDiscount());
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(protocolBaseConditionCarModelEO.getDefaultDealerRestMargin());
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount());
						},
						(aOriginalState, aRecalculatedState) -> BCnProtocolRequestCarModelState.NONE.equals(aRecalculatedState)
								? aRecalculatedState
								: BCnProtocolRequestCarModelState.ACCEPTED);
			}
		}

		return protocolRequestAssignmentModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_SOLICITATION_CAR_POOL_TOTAL_COUNT, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, useAuthorizationParameter = true)
	public void modifyProtocolRequestSolicitationCarPoolTotalCount(
			BCcDataId aProtocolRequestId,
			Integer aCarPoolTotalCount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.PESSIMISTIC_WRITE);

		protocolRequestSolicitationEO.setCarPoolTotalCount(aCarPoolTotalCount);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		updateProtocolRequestData(modificationContext, protocolRequestSolicitationEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA, paramName = "aProtocolRequestProtocolITO.protocolRequestId")
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = "aProtocolRequestProtocolITO.protocolRequestId")
	public void modifyProtocolRequestProtocolData(BCiProtocolRequestProtocolITO aProtocolRequestProtocolITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(
				aProtocolRequestProtocolITO.getProtocolRequestId(),
				LockMode.PESSIMISTIC_WRITE);

		Date validSince = normalizeValidSince(aProtocolRequestProtocolITO.getValidSince());
		Date validUntil = normalizeValidUntil(aProtocolRequestProtocolITO.getValidUntil());

		protocolTOResolver.validateProtocolRequestProtocolData(
				sessionUser,
				protocolRequestEO,
				validSince,
				validUntil,
				aProtocolRequestProtocolITO.getPromoCodeIdList());

		boolean validPeriodChanged = updateValue(
				validSince,
				protocolRequestEO.getProtocolValidSince(),
				protocolRequestEO::setProtocolValidSince,
				false);
		validPeriodChanged = updateValue(
				validUntil,
				protocolRequestEO.getProtocolValidUntil(),
				protocolRequestEO::setProtocolValidUntil,
				validPeriodChanged);
		boolean dataChanged = updateValue(
				aProtocolRequestProtocolITO.getComment(),
				protocolRequestEO.getProtocolComment(),
				protocolRequestEO::setProtocolComment,
				validPeriodChanged);
		dataChanged = protocolTOResolver.updateProtocolRequestBenefitList(
				sessionUser,
				protocolRequestEO,
				aProtocolRequestProtocolITO.getProtocolBenefitList()) || dataChanged;

		Map<BCcDataId, BCcProtocolRequestPromoCodeEO> protocolRequestPromoCodeMap =
				protocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
						.collect(Collectors.toMap(
								aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCodeId(),
								aProtocolRequestPromoCodeEO -> aProtocolRequestPromoCodeEO));

		boolean promoCodeChanged = false;
		for (BCcDataId promoCodeId : aProtocolRequestProtocolITO.getPromoCodeIdList()) {
			BCcProtocolRequestPromoCodeEO protocolRequestPromoCodeEO = protocolRequestPromoCodeMap.remove(promoCodeId);
			if (protocolRequestPromoCodeEO == null) {
				BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);

				protocolRequestPromoCodeEO = new BCcProtocolRequestPromoCodeEO();
				protocolRequestPromoCodeEO.setCurrentSelected(false);
				protocolRequestPromoCodeEO.setProtocolRequest(protocolRequestEO);
				protocolRequestPromoCodeEO.setPromoCode(promoCodeEO);
				promoCodeChanged = true;
			}
			protocolRequestPromoCodeEO.setSelected(true);
			protocolRequestPromoCodeEO.setDeleted(false);

			if (protocolRequestPromoCodeEO.getProtocolRequestPromoCodeId() == null) {
				protocolDAO.insertProtocolRequestPromoCode(protocolRequestPromoCodeEO);
			}
		}
		for (BCcProtocolRequestPromoCodeEO protocolRequestPromoCodeEO : protocolRequestPromoCodeMap.values()) {
			if (!Boolean.TRUE.equals(protocolRequestPromoCodeEO.getSelected())) {
				promoCodeChanged = true;
				protocolDAO.deleteProtocolRequestPromoCode(protocolRequestPromoCodeEO);
			}
			else if (!protocolRequestPromoCodeEO.isDeleted()) {
				promoCodeChanged = true;
				protocolRequestPromoCodeEO.setDeleted(true);
				protocolRequestPromoCodeEO.setCurrentSelected(null);
			}
		}

		if (dataChanged || promoCodeChanged) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			protocolRequestEO.setProtocolDataChanged(true);
			protocolCoreService.updateProtocolRequest(protocolRequestEO.getProtocolRequestId(), validPeriodChanged);
			invalidateCurrentProtocolRequestFinancialWorkflow(sessionUser, modificationContext, protocolRequestEO);
			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCiProtocolPromoCodeOTO> getAvailablePromoCodeList(BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		List<BCiProtocolPromoCodeOTO> promoCodeList = protocolEO.getProtocolBaseCondition().getProtocolBaseConditionPromoCodeCollection().stream()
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCiProtocolBenefitOTO> getAvailableProtocolBenefitList(BCcDataId aProtocolRequestId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		List<BCcBenefitEO> benefitList = systemDAO.getBenefitList(protocolEO.getMarketId(), null, null);

		List<BCiProtocolBenefitOTO> protocolBenefitList = benefitList.stream()
				.map(e -> protocolTOHelper.fillProtocolBenefitOTO(new BCcgdProtocolBenefitOTO(), e))
				.sorted(Comparator.comparing(BCiProtocolBenefitOTO::getDescription))
				.collect(Collectors.toList());

		return protocolBenefitList;
	}

	/* Protocol car model */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelBrowseViewOTO getProtocolRequestCarModelBrowseView(
			BCcDataId aProtocolRequestId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		List<BCiProtocolRequestCarModelFlatItemOTO> protocolRequestCarModelFlatItemList = protocolDAO.getProtocolRequestCarModelItemList(
				aProtocolRequestId,
				aDataFilter);

		List<BCiProtocolRequestCarModelItemOTO> protocolRequestCarModelItemList = protocolRequestCarModelFlatItemList.stream()
				.map(item -> convertProtocolRequestCarModelItem(sessionUser, protocolRequestEO, item))
				.collect(Collectors.toList());

		Long protocolRequestCarModelCount = protocolDAO.getProtocolRequestCarModelItemCount(aProtocolRequestId, aDataFilter);

		BCiProtocolRequestValidSinceDataOTO protocolRequestValidSinceDataOTO = resolveProtocolRequestValidSinceData(
				sessionUser,
				aProtocolRequestId);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		BCnProtocolCarModelSelectionType carModelSelectionType = protocolTOResolver.resolveProtocolCarModelSelectionType(
				protocolBaseConditionEO);
		BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(protocolBaseConditionEO.getMarketMandant().getMandant().getMandant());

		BCnPermissionLevel protocolRequestCarModelBulkApprovingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkApprovingPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestCarModelBulkRejectingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkRejectingPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		BCnPermissionLevel carModelAddingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelAddingPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		BCnPermissionLevel carModelListAddingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelListAddingPermissionLevel(
				sessionUser,
				aProtocolRequestId);
		BCnPermissionLevel carModelCreationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelCreationPermissionLevel(
				sessionUser,
				aProtocolRequestId);

		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestTOHelper.fillProtocolRequestCarModelBrowseViewOTO(
				new BCcgdProtocolRequestCarModelBrowseViewOTO(),
				protocolRequestCarModelItemList,
				protocolRequestCarModelCount,
				protocolRequestValidSinceDataOTO,
				carModelSelectionType,
				carModelDefinitionType,
				BCnPermissionLevel.ENABLED,
				protocolRequestCarModelBulkApprovingPermissionLevel,
				protocolRequestCarModelBulkRejectingPermissionLevel,
				carModelAddingPermissionLevel,
				carModelListAddingPermissionLevel,
				carModelCreationPermissionLevel);
		return protocolRequestCarModelBrowseViewOTO;
	}

	private BCiProtocolRequestCarModelItemOTO convertProtocolRequestCarModelItem(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCiProtocolRequestCarModelFlatItemOTO aProtocolRequestCarModelFlatItemOTO) {

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelFlatItemOTO.getProtocolRequestCarModelId();

		boolean requestedCarCountWarning = protocolRequestCarModelResolver.resolveRequestedCarCountWarning(
				aProtocolRequestEO,
				aProtocolRequestCarModelFlatItemOTO.getTransformType(),
				aProtocolRequestCarModelFlatItemOTO.getCurrentCarCount(),
				aProtocolRequestCarModelFlatItemOTO.getRequestedCarCount(),
				aProtocolRequestCarModelFlatItemOTO.getCurrentDiscount(),
				aProtocolRequestCarModelFlatItemOTO.getRequestedDiscount());

		BCnPermissionLevel carModelReplacingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelReplacingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel carModelModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelModificationPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelVersionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelOptionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelDataModificationPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelStateSwitchingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelStateSwitchingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelResettingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelResettingPermissionLevel(
				aSessionUser,
				protocolRequestCarModelId);

		BCiProtocolRequestCarModelItemOTO protocolCarModelItemOTO = protocolRequestTOHelper.fillProtocolRequestCarModelItemOTO(
				new BCcgdProtocolRequestCarModelItemOTO(),
				aProtocolRequestCarModelFlatItemOTO,
				requestedCarCountWarning,
				aProtocolRequestEO.getProtocol().getMarket().getCurrency().getCurrencySymbol(),
				carModelReplacingPermissionLevel,
				carModelModificationPermissionLevel,
				protocolRequestCarModelVersionAssignmentDataViewingPermissionLevel,
				protocolRequestCarModelVersionAssignmentModificationPermissionLevel,
				protocolRequestCarModelOptionAssignmentDataViewingPermissionLevel,
				protocolRequestCarModelOptionAssignmentModificationPermissionLevel,
				protocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel,
				protocolRequestCarModelModificationPermissionLevel,
				protocolRequestCarModelStateSwitchingPermissionLevel,
				protocolRequestCarModelResettingPermissionLevel);

		return protocolCarModelItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolRequestCarModelGridConfiguration(
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				resolveProtocolCarModelGridExcludedFieldNameSet(getSessionUser(), aProtocolRequestId),
				null);

		return aGridConfiguration;
	}

	private Set<String> resolveProtocolCarModelGridExcludedFieldNameSet(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		Set<String> fieldNameSet = new HashSet<>();
		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.REQUESTED_DISCOUNT_AMOUNT);

		BCnProtocolRequestType protocolRequestType = protocolRequestEO.getProtocolRequestType();
		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ORIGINAL_REQUESTED_CAR_COUNT);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ORIGINAL_REQUESTED_DISCOUNT);
		}

		BCnPermissionLevel profitabilityStudyDataViewingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				aSessionUser,
				null,
				protocolRequestEO.getProtocolRequestId(),
				false);
		if (BCnPermissionLevel.HIDDEN.equals(profitabilityStudyDataViewingPermissionLevel)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PER_CAR);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS);
		}

		return fieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public String getProtocolRequestCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolRequestId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolRequestCarModelBrowseExport(
				aProtocolRequestId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createProtocolRequestCarModelBrowseExport(
			BCcDataId aProtocolRequestId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolRequestCarModelItemList(aProtocolRequestId, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.BULK_APPROVAL_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiModificationResultOTO bulkApproveProtocolRequestCarModel(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		List<BCcDataId> failedProtocolRequestCarModelIds = executeBukProtocolRequestCarModelStateModification(
				sessionUser,
				protocolRequestEO,
				BCnProtocolRequestCarModelState.ACCEPTED);

		BCiMessageOTO messageOTO = null;
		if (!failedProtocolRequestCarModelIds.isEmpty()) {
			String invalidModels = failedProtocolRequestCarModelIds.stream().map(e -> {
				BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(e, LockMode.NONE);
				return protocolRequestCarModelEO.getProtocolRequestCarModelCode();
			}).collect(Collectors.joining(","));
			messageOTO = protocolRequestTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, BCsLocalizator.getText(
					BCrgPSAFSBundle.FOLLOWING_DISCOUNTS_COULD_NOT_BE_AUTOMATICLY_APPROVED__S___, invalidModels));
		}

		BCiModificationResultOTO modificationResultOTO = protocolRequestTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				messageOTO == null,
				messageOTO);

		return modificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.BULK_REJECTION_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiModificationResultOTO bulkRejectProtocolRequestCarModel(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		List<BCcDataId> failedProtocolRequestCarModelIds = executeBukProtocolRequestCarModelStateModification(
				sessionUser,
				protocolRequestEO,
				BCnProtocolRequestCarModelState.REJECTED);

		BCiMessageOTO messageOTO = null;
		if (!failedProtocolRequestCarModelIds.isEmpty()) {
			String invalidModels = failedProtocolRequestCarModelIds.stream().map(e -> {
				BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(e, LockMode.NONE);
				return protocolRequestCarModelEO.getProtocolRequestCarModelCode();
			}).collect(Collectors.joining(","));
			messageOTO = protocolRequestTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, BCsLocalizator.getText(
					BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_BULKREJECTERROR,
					invalidModels));
		}

		BCiModificationResultOTO modificationResultOTO = protocolRequestTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				messageOTO == null,
				messageOTO);

		return modificationResultOTO;
	}

	private List<BCcDataId> executeBukProtocolRequestCarModelStateModification(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnProtocolRequestCarModelState aProtocolRequestCarModelState) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolRequestCarModelEO> protocolRequestCarModelList = protocolDAO.getProtocolRequestCarModelList(
				aProtocolRequestEO.getProtocolRequestId(),
				BCnProtocolRequestCarModelState.PENDING,
				null);
		List<BCcDataId> failedProtocolRequestCarModelIds = new ArrayList<>();
		protocolRequestCarModelList.stream().map(BCcProtocolRequestCarModelEO::getProtocolRequestCarModelId).forEach(e -> {
			try {
				getTransactionalConcurrencyMediator().execute(() -> {
					BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
							e,
							LockMode.PESSIMISTIC_WRITE);
					if (!BCnProtocolRequestCarModelState.PENDING.equals(protocolRequestCarModelEO.getState())) {
						return;
					}

					boolean success = protocolRequestCarModelResolver.modifyProtocolRequestModelState(
							aSessionUser,
							protocolRequestCarModelEO,
							protocolRequestCarModelEO.getChangeTimestamp(),
							aProtocolRequestCarModelState);
					if (success) {
						BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

						boolean resetProfitabilityStudy = executeAfterProtocolRequestCarModelBaseDataModification(
								modificationContext,
								protocolRequestCarModelEO);
						if (resetProfitabilityStudy) {
							invalidateCurrentProtocolRequestFinancialWorkflow(
									aSessionUser,
									modificationContext,
									protocolRequestCarModelEO.getProtocolRequest());
						}
					}
					else {
						failedProtocolRequestCarModelIds.add(e);
					}

				}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Protocol request model approval");
			}
			catch (Throwable aThrowable) {
				failedProtocolRequestCarModelIds.add(e);
			}
		});

		return failedProtocolRequestCarModelIds;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelDetailOTO getProtocolRequestCarModelDetail(
			BCcDataId aProtocolRequestCarModelId,
			BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelResolver.getProtocolRequestCarModelDetail(
				sessionUser,
				aProtocolRequestCarModelId,
				aProtocolRequestCarModelITO);

		return protocolRequestCarModelDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_DATA, paramName = "aProtocolRequestCarModelITO.protocolRequestCarModelId")
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = "aProtocolRequestCarModelITO.protocolRequestCarModelId")
	public BCiProtocolRequestCarModelModificationResultOTO modifyProtocolRequestCarModelData(BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelITO.getProtocolRequestCarModelId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		boolean changed = protocolRequestCarModelResolver.modifyProtocolRequestCarModelData(
				sessionUser,
				protocolRequestCarModelEO,
				aProtocolRequestCarModelITO);
		boolean resetProfitabilityStudy = false;

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		if (changed) {
			resetProfitabilityStudy = executeAfterProtocolRequestCarModelBaseDataModification(modificationContext, protocolRequestCarModelEO);
		}

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestCarModelEO.getProtocolRequestCarModelId(),
				resetProfitabilityStudy);

		return protocolRequestCarModelModificationResultOTO;
	}

	private boolean executeAfterProtocolRequestCarModelBaseDataModification(
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = aProtocolRequestCarModelEO.getProfitabilityStudyCarModel();
		boolean resetProfitabilityStudy;
		if (profitabilityStudyCarModelEO != null) {
			/* HPTASK simon.kohout 28.01.2022 15:43 check margin*/
			resetProfitabilityStudy = BCnProtocolRequestCarModelState.REJECTED.equals(aProtocolRequestCarModelEO.getState())
					|| !BCsObjectUtils.objectsEqual(profitabilityStudyCarModelEO.getCarCount(), aProtocolRequestCarModelEO.getRequestedCarCount())
					|| !BCsCommonUtils.bigDecimalsEqual(
					profitabilityStudyCarModelEO.getDiscount(),
					aProtocolRequestCarModelEO.getRequestedDiscount())
					|| !BCsObjectUtils.objectsEqual(
					profitabilityStudyCarModelEO.getDiscountType(),
					aProtocolRequestCarModelEO.getRequestedDiscountType());
		}
		else {
			resetProfitabilityStudy = true;
		}

		updateProtocolRequestData(aModificationContext, protocolRequestEO);

		getDaoManager().getProtocolDAO().flush();
		protocolCoreService.validateProtocolRequestCarModels(protocolRequestEO.getProtocolRequestId());
		protocolCoreService.validateProtocolRequestCarModelInProtocol(aProtocolRequestCarModelEO.getProtocolRequestCarModelId());
		return resetProfitabilityStudy;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.SWITCH_PROTOCOL_REQUEST_CAR_MODEL_STATE, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelStateSwitchingResultOTO switchProtocolRequestCarModelState(
			BCcDataId aProtocolRequestCarModelId,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);

		BCnProtocolRequestCarModelState currentState = protocolRequestCarModelEO.getState();
		BCnProtocolRequestCarModelState newState = currentState;
		if (BCnProtocolRequestCarModelState.ACCEPTED.equals(currentState)) {
			newState = BCnProtocolRequestCarModelState.REJECTED;
		}
		else if (BCnProtocolRequestCarModelState.REJECTED.equals(currentState)) {
			newState = BCnProtocolRequestCarModelState.PENDING;
		}
		else if (BCnProtocolRequestCarModelState.NONE.equals(currentState) || BCnProtocolRequestCarModelState.PENDING.equals(currentState)) {
			newState = BCnProtocolRequestCarModelState.ACCEPTED;
		}

		boolean success = protocolRequestCarModelResolver.modifyProtocolRequestModelState(
				sessionUser,
				protocolRequestCarModelEO,
				aChangeTimestamp,
				newState);

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = null;
		if (success) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			boolean resetProfitabilityStudy = executeAfterProtocolRequestCarModelBaseDataModification(
					modificationContext,
					protocolRequestCarModelEO);
			protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
					sessionUser,
					modificationContext,
					protocolRequestCarModelEO.getProtocolRequest().getProtocolRequestId(),
					protocolRequestCarModelEO.getProtocolRequestCarModelId(),
					resetProfitabilityStudy);
		}

		BCiProtocolRequestCarModelStateSwitchingResultOTO protocolRequestCarModelStateSwitchingResultOTO = protocolRequestTOHelper.fillProtocolRequestCarModelStateSwitchingResultOTO(
				new BCcgdProtocolRequestCarModelStateSwitchingResultOTO(),
				success,
				protocolRequestCarModelModificationResultOTO);
		return protocolRequestCarModelStateSwitchingResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.RESET_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelModificationResultOTO resetProtocolRequestCarModel(
			BCcDataId aProtocolRequestCarModelId,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);
		protocolRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		boolean protocolRequestCarModelDeleted = resetProtocolRequestCarModel(protocolRequestCarModelEO);

		BCcDataId protocolRequestCarModelId = null;
		if (!protocolRequestCarModelDeleted) {
			protocolRequestCarModelId = protocolRequestCarModelEO.getProtocolRequestCarModelId();
			protocolCoreService.updateProtocolRequestCarModelInconsistencies(protocolRequestCarModelId);
		}
		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestEO);
		protocolDAO.flush();

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestCarModelId,
				true);

		return protocolRequestCarModelModificationResultOTO;
	}

	private boolean resetProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		boolean protocolRequestCarModelDeleted;
		if (aProtocolRequestCarModelEO.getProtocolCarModel() != null) {

			BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
			if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(transformType)) {
				BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel();

				aProtocolRequestCarModelEO.setProtocolBaseConditionCarModel(null);
				protocolDAO.deleteProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
			}
			else {
				aProtocolRequestCarModelEO.setProtocolBaseConditionCarModel(null);
			}

			protocolRequestCarModelDeleted = false;
		}
		else if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())
				&& aProtocolRequestCarModelEO.getOriginalRequestedDiscount() != null) {
			protocolRequestCarModelDeleted = false;
		}
		else {
			protocolDAO.deleteProtocolRequestCarModel(aProtocolRequestCarModelEO);
			protocolRequestCarModelDeleted = true;
		}

		if (!protocolRequestCarModelDeleted) {
			protocolCoreService.updateProtocolRequestCarModel(
					aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
					null,
					aProtocolRequestCarModelRequestedData -> {

						if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
							aProtocolRequestCarModelRequestedData.setRequestedCarCount(aProtocolRequestCarModelEO.getOriginalRequestedCarCount());
							aProtocolRequestCarModelRequestedData.setRequestedDiscount(aProtocolRequestCarModelEO.getOriginalRequestedDiscount());
							aProtocolRequestCarModelRequestedData.setRequestedDiscountType(aProtocolRequestCarModelEO.getOriginalRequestedDiscountType());
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(null);
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(null);
						}
						else {
							aProtocolRequestCarModelRequestedData.setRequestedCarCount(aProtocolRequestCarModelEO.getCurrentCarCount());
							aProtocolRequestCarModelRequestedData.setRequestedDiscount(aProtocolRequestCarModelEO.getCurrentDiscount());
							aProtocolRequestCarModelRequestedData.setRequestedDiscountType(aProtocolRequestCarModelEO.getCurrentDiscountType());
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(aProtocolRequestCarModelEO.getCurrentDealerRestMargin());
							aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(aProtocolRequestCarModelEO.getRequestedDealerRestMarginAmount());
						}

						aProtocolRequestCarModelRequestedData.setValidUntil(null);

						aProtocolRequestCarModelRequestedData.setRequestedProtocolRequestCarModelOptionList(Collections.emptyList());
						aProtocolRequestCarModelRequestedData.setRequestedProtocolRequestCarModelVersionList(Collections.emptyList());
					}, null);
		}
		return protocolRequestCarModelDeleted;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				protocolBaseConditionCarModelId,
				LockMode.NONE);
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

		BCcCarModelPermissions carModelPermissions = resolveCarModelPermissions(sessionUser, protocolRequestCarModelEO, carModelEO, false);

		return carModelTOResolver.getCarModelDetail(
				sessionUser,
				carModelEO,
				carModelPermissions.getMarketFieldPermissionLevel(),
				carModelPermissions.getMandantFieldPermissionLevel(),
				carModelPermissions.getCarLineFieldPermissionLevel(),
				carModelPermissions.getCarUtilizationFieldPermissionLevel(),
				carModelPermissions.getYearFieldPermissionLevel(),
				carModelPermissions.getCarModelNameFieldPermissionLevel(),
				carModelPermissions.getActiveFieldPermissionLevel(),
				carModelPermissions.getCarModelAttributeModificationPermissionLevel(),
				carModelPermissions.getCarModelCopyingPermissionLevel(),
				carModelPermissions.getCarModelModificationPermissionLevel(),
				carModelPermissions.getCarModelDeletionPermissionLevel(),
				carModelPermissions.getCarModelVersionListViewingPermissionLevel(),
				carModelPermissions.getDefaultCarModelVersionModificationPermissionLevel(),
				carModelPermissions.getAffectedCarModelVersionCodesReportGenerationPermissionLevel(),
				carModelPermissions.getCarModelHistoryListViewingPermissionLevel());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiCarModelDetailOTO getCarModelDetailForNew(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(
				aProtocolRequestId,
				LockMode.NONE);

		BCcMarketMandantEO marketMandantEO = protocolRequestEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();

		return carModelTOResolver.getCarModelDetailForNew(
				sessionUser,
				marketMandantEO.getMarket(),
				marketMandantEO.getMandant(),
				protocolRequestEO.getProtocol().getOriginType(),
				BCnCarModelType.CUSTOM,
				null,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelModificationResultOTO createCarModel(BCcDataId aProtocolRequestId, BCiCarModelITO aCarModelITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCcDataId carModelId = carModelTOResolver.createCarModel(
				sessionUser,
				marketMandantEO,
				protocolRequestEO.getProtocol().getOriginType(),
				BCnCarModelType.CUSTOM,
				aCarModelITO);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolTOResolver.createCustomProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				carModelEO,
				protocolRequestEO.getProtocol(),
				null);

		BCcDataId protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
				protocolRequestEO.getProtocolRequestId(),
				protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestEO);

		protocolDAO.flush();
		protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestId);

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestCarModelId,
				true);

		return protocolRequestCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.REPLACE_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelModificationResultOTO replaceCarModel(BCcDataId aProtocolRequestCarModelId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		protocolRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);
		replaceCarModel(sessionUser, protocolRequestCarModelEO);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestCarModelEO.getProtocolRequest());

		protocolDAO.flush();
		protocolCoreService.validateProtocolRequestCarModels(protocolRequestCarModelEO.getProtocolRequest().getProtocolRequestId());

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				aProtocolRequestCarModelId,
				true);

		return protocolRequestCarModelModificationResultOTO;
	}

	private BCcCarModelEO replaceCarModel(BCiSessionUser aSessionUser, BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(aProtocolRequestCarModelEO.getProtocolRequestCarModelId());

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				protocolBaseConditionCarModelId,
				LockMode.NONE);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition();

		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		BCcCarModelEO newCarModelEO = carModelTOResolver.createCarModel(aSessionUser, carModelEO, false);

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolBaseConditionCarModelEO newProtocolBaseConditionCarModelEO = protocolTOResolver.createCustomProtocolBaseConditionCarModel(
				protocolBaseConditionEO,
				newCarModelEO,
				protocolRequestEO.getProtocol(),
				null);

		BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();

		aProtocolRequestCarModelEO.setValidSince(protocolCarModelEO.getValidSince());
		aProtocolRequestCarModelEO.setValidUntil(protocolCarModelEO.getValidUntil());
		aProtocolRequestCarModelEO.setRequestedCarCount(null);
		aProtocolRequestCarModelEO.setRequestedDiscount(null);
		aProtocolRequestCarModelEO.setRequestedDiscountType(null);
		aProtocolRequestCarModelEO.setRequestedDealerRestMarginAmount(null);
		aProtocolRequestCarModelEO.setRequestedDealerRestMarginAmount(null);

		aProtocolRequestCarModelEO.setTransformType(BCnProtocolRequestTransformType.REPLACE_CAR_MODEL);
		aProtocolRequestCarModelEO.setState(BCnProtocolRequestCarModelState.PENDING);
		aProtocolRequestCarModelEO.setProtocolBaseConditionCarModel(newProtocolBaseConditionCarModelEO);

		return newCarModelEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelDefinitionModificationResultOTO modifyCarModel(
			BCcDataId aProtocolRequestCarModelId,
			Long aChangeTimestamp,
			BCiCarModelITO aCarModelITO,
			Long aCarModelChangeTimestamp,
			BCiDataFilterITO<?> aDataFilter,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);

		protocolRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		BCcDataId protocolRequestId = protocolRequestEO.getProtocolRequestId();
		BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				protocolBaseConditionCarModelId,
				LockMode.NONE);
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

		boolean isCarModelDefinitionReduced = false;
		if (!aForceUpdate && BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(protocolRequestCarModelEO.getTransformType())) {

			BCcProtocolCarModelEO protocolCarModelEO = protocolRequestCarModelEO.getProtocolCarModel();
			isCarModelDefinitionReduced = carModelTOResolver.resolveIsCarModelDefinitionReduced(
					protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel(),
					aCarModelITO);
		}

		if (!isCarModelDefinitionReduced) {

			int protocolCount = BCsCommonUtils.coalesce(
					protocolDAO.getProtocolCount(null, null, null, null, carModelEO.getCarModelId()),
					0L).intValue();
			if (protocolCount > 0) {
				throw new IllegalStateException("The model is already used in protocol!");
			}

			BCcCarModelPermissions carModelPermissions = resolveCarModelPermissions(sessionUser, protocolRequestCarModelEO, carModelEO, true);
			carModelTOResolver.modifyCarModel(
					sessionUser,
					carModelEO.getCarModelId(),
					aCarModelITO,
					aCarModelChangeTimestamp,
					carModelEO.getCarModelType(),
					true,
					carModelPermissions.getCarLineFieldPermissionLevel(),
					carModelPermissions.getCarUtilizationFieldPermissionLevel(),
					carModelPermissions.getYearFieldPermissionLevel(),
					carModelPermissions.getCarModelNameFieldPermissionLevel(),
					carModelPermissions.getActiveFieldPermissionLevel(),
					carModelPermissions.getCarModelAttributeModificationPermissionLevel());

			protocolCoreService.updateProtocolRequestCarModel(
					aProtocolRequestCarModelId,
					null,
					null,
					(aOriginalState, aRecalculatedState) ->
							BCnProtocolRequestCarModelState.NONE.equals(aRecalculatedState)
									? aRecalculatedState
									: BCnProtocolRequestCarModelState.PENDING);
			protocolCoreService.validateProtocolRequestCarModels(protocolRequestEO.getProtocolRequestId());
		}

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestEO);

		BCiMessageOTO messageOTO = invalidateCurrentProtocolRequestFinancialWorkflow(sessionUser, modificationContext, protocolRequestEO);
		BCiProtocolRequestDataOTO protocolRequestDataOTO = resolveProtocolRequestData(sessionUser, protocolRequestId);
		BCiProtocolRequestValidSinceDataOTO protocolRequestValidSinceDataOTO = resolveProtocolRequestValidSinceData(
				sessionUser,
				protocolRequestId);
		BCiProtocolRequestCarModelFlatItemOTO protocolRequestCarModelFlatItemOTO = protocolDAO.getProtocolRequestCarModelItem(
				aProtocolRequestCarModelId);
		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = convertProtocolRequestCarModelItem(
				sessionUser,
				protocolRequestEO,
				protocolRequestCarModelFlatItemOTO);

		BCnPermissionLevel protocolRequestCarModelBulkApprovingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkApprovingPermissionLevel(
				sessionUser,
				protocolRequestEO.getProtocolRequestId());
		BCnPermissionLevel protocolRequestCarModelBulkRejectingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkRejectingPermissionLevel(
				sessionUser,
				protocolRequestEO.getProtocolRequestId());

		BCiProtocolRequestCarModelDefinitionModificationResultOTO resultOTO = protocolRequestTOHelper.fillProtocolRequestCarModelDefinitionModificationResultOTO(
				new BCcgdProtocolRequestCarModelDefinitionModificationResultOTO(),
				!isCarModelDefinitionReduced,
				isCarModelDefinitionReduced,
				protocolRequestDataOTO,
				protocolRequestValidSinceDataOTO,
				protocolRequestCarModelItemOTO,
				messageOTO,
				protocolRequestCarModelBulkApprovingPermissionLevel,
				protocolRequestCarModelBulkRejectingPermissionLevel);

		return resultOTO;
	}

	private BCcCarModelPermissions resolveCarModelPermissions(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcCarModelEO aCarModelEO,
			boolean aForModification) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		boolean newCarModel = BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(transformType);
		boolean replacedCarModel = BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(transformType);

		BCnPermissionLevel carModelHistoryListViewingPermissionLevel = aForModification
				? BCnPermissionLevel.HIDDEN
				: adminSecurityResolver.resolveCarModelHistoryListViewingPermissionLevel(aSessionUser, aCarModelEO.getCarModelId());

		return new BCcCarModelPermissions(
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				newCarModel ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
				newCarModel ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
				newCarModel ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
				newCarModel || replacedCarModel ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
				BCnPermissionLevel.DISABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN,
				carModelHistoryListViewingPermissionLevel);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelModificationResultOTO addCarModel(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolBaseConditionCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		if (!BCsObjectUtils.objectsEqual(
				protocolBaseConditionCarModelEO.getProtocolBaseCondition(),
				protocolRequestEO.getProtocolBaseCondition())) {
			throw new IllegalArgumentException("This protocol base condition car model [" + aProtocolBaseConditionCarModelId
					+ " cannot be added. The car model doesn't belong to the underlaying protocol base condition!");
		}

		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolRequestEO);
		if (excludedProtocolBaseConditionCarModelIdSet.contains(aProtocolBaseConditionCarModelId)) {
			throw new IllegalArgumentException(
					"This protocol base condition car model [" + aProtocolBaseConditionCarModelId
							+ "] cannot be added. It has been already added!");
		}

		BCcDataId protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
				protocolRequestEO.getProtocolRequestId(),
				protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestEO);

		protocolDAO.flush();
		protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestId);

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestCarModelId,
				true);

		return protocolRequestCarModelModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_REQUEST_CAR_MODEL, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public List<BCiProtocolBaseConditionCarModelOTO> getAvailableCarModelList(
			BCcDataId aProtocolRequestId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			String aSearchPattern) {

		return resolveAvailableCarModelList(
				aProtocolRequestId,
				aOnlyOpenCarModels,
				aOnlySignificantCarModels,
				false,
				true,
				aSearchPattern);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_REQUEST_CAR_MODEL_LIST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestEO.class, idParamName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiModificationResultOTO addCarModelList(BCcDataId aProtocolRequestId, List<BCcDataId> aProtocolBaseConditionCarModelIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		for (BCcDataId protocolBaseConditionCarModelId : aProtocolBaseConditionCarModelIdList) {

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);

			if (!BCsObjectUtils.objectsEqual(
					protocolBaseConditionCarModelEO.getProtocolBaseCondition(),
					protocolRequestEO.getProtocolBaseCondition())) {
				throw new IllegalArgumentException("This protocol base condition car model [" + protocolBaseConditionCarModelId
						+ " cannot be added. The car model doesn't belong to the underlaying protocol base condition!");
			}

			Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolRequestEO);
			if (excludedProtocolBaseConditionCarModelIdSet.contains(protocolBaseConditionCarModelId)) {
				throw new IllegalArgumentException(
						"This protocol base condition car model [" + protocolBaseConditionCarModelId
								+ "] cannot be added. It has been already added!");
			}

			protocolCoreService.addProtocolRequestCarModel(
					protocolRequestEO.getProtocolRequestId(),
					protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

		}

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		updateProtocolRequestData(modificationContext, protocolRequestEO);

		protocolDAO.flush();
		protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestId);

		BCiModificationResultOTO modificationResultOTO = protocolRequestTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);

		return modificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.ADD_PROTOCOL_REQUEST_CAR_MODEL_LIST, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiAvailableProtocolBaseConditionCarModelDetailOTO getAvailableCarModelDetail(BCcDataId aProtocolRequestId) {

		List<BCiProtocolBaseConditionCarModelOTO> protocolBaseConditionCarModelList = resolveAvailableCarModelList(
				aProtocolRequestId,
				false,
				false,
				true,
				false,
				null);

		BCiAvailableProtocolBaseConditionCarModelDetailOTO availableProtocolBaseConditionCarModelDetailOTO = protocolBaseConditionTOHelper.fillAvailableProtocolBaseConditionCarModelDetailOTO(
				new BCcgdAvailableProtocolBaseConditionCarModelDetailOTO(),
				protocolBaseConditionCarModelList);

		return availableProtocolBaseConditionCarModelDetailOTO;
	}

	private List<BCiProtocolBaseConditionCarModelOTO> resolveAvailableCarModelList(
			BCcDataId aProtocolRequestId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			Boolean aOnlySelectableCarModels,
			boolean aLimitMaxCount,
			String aSearchPattern) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		boolean onlyOpenCarModels = Boolean.TRUE.equals(aOnlyOpenCarModels);
		boolean onlySignificantCarModels = Boolean.TRUE.equals(aOnlySignificantCarModels);
		boolean onlySelectableCarModels = Boolean.TRUE.equals(aOnlySelectableCarModels);

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = resolveExcludedProtocolBaseConditionCarModelIdSet(protocolRequestEO);

		List<BCiProtocolBaseConditionCarModelOTO> protocolBaseConditionCarModelList = protocolTOResolver.resolveAvailableCarModelList(
				protocolEO,
				protocolBaseConditionEO,
				onlyOpenCarModels,
				onlySignificantCarModels,
				onlySelectableCarModels,
				aLimitMaxCount,
				aSearchPattern,
				excludedProtocolBaseConditionCarModelIdSet);

		return protocolBaseConditionCarModelList;
	}

	private Set<BCcDataId> resolveExcludedProtocolBaseConditionCarModelIdSet(BCcProtocolRequestEO aProtocolRequestEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolRequestEO.getProtocolBaseCondition();

		Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = aProtocolRequestEO.getProtocolRequestCarModelCollection();
		Set<BCcDataId> excludedProtocolBaseConditionCarModelIdSet = protocolRequestCarModelCollection.stream()
				.map(aProtocolRequestCarModelEO -> {
					BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(
							aProtocolRequestCarModelEO.getProtocolRequestCarModelId());

					if (protocolBaseConditionCarModelId != null) {
						BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
								protocolBaseConditionCarModelId,
								LockMode.NONE);

						if (!BCsObjectUtils.objectsEqual(protocolBaseConditionEO, protocolBaseConditionCarModelEO.getProtocolBaseCondition())) {
							protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
									protocolBaseConditionEO.getProtocolBaseConditionId(),
									protocolBaseConditionCarModelId,
									protocolEO.getProtocolId());
						}
					}
					return protocolBaseConditionCarModelId;
				}).filter(Objects::nonNull)
				.collect(Collectors.toSet());

		return excludedProtocolBaseConditionCarModelIdSet;
	}

	/* Car model option assignment */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentDetailOTO getProtocolRequestCarModelOptionAssignmentDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
		BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

		BCiProtocolRequestCarModelFlatItemOTO protocolRequestCarModelItemOTO = protocolDAO.getProtocolRequestCarModelItem(
				aProtocolRequestCarModelId);

		BCnPermissionLevel protocolRequestCarModelOptionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcCurrencyEO currencyEO = protocolEO.getMarket().getCurrency();

		BCiCarModelOptionAssignmentDetailOTO protocolRequestCarModelOptionAssignmentDetailOTO = carModelOptionAssignmentTOResolver.getCarModelOptionAssignmentDetail(
				() -> {
					BCcTransactionEO transactionEO = createTransaction(
							sessionUser,
							BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
							null,
							aProtocolRequestCarModelId);
					return transactionEO;
				},
				carModelEO,
				externalCarLineEO,
				protocolRequestCarModelResolver.resolveEffectiveDiscountType(
						protocolRequestCarModelItemOTO.getRequestedDiscountType(),
						null,
						protocolRequestCarModelItemOTO.getCurrentDiscountType(),
						protocolBaseConditionEO.getDefaultDiscountType()),
				protocolRequestCarModelResolver.resolveEffectiveDiscount(
						protocolRequestCarModelItemOTO.getRequestedDiscount(),
						protocolRequestCarModelItemOTO.getOriginalRequestedDiscount(),
						protocolRequestCarModelItemOTO.getDefaultDiscount(),
						protocolRequestCarModelItemOTO.getCurrentDiscount()),
				/* HPTASK simon.kohout 26.11.2021 13:52  */
				protocolRequestCarModelResolver.resolveEffectiveDiscountAmount(
						protocolRequestCarModelItemOTO.getRequestedDiscountAmount(),
						null,
						null,
						null),
				currencyEO.getCurrencySymbol(),
				protocolRequestCarModelItemOTO.getCarModelOptionCount(),
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelOptionCount(),
				protocolRequestCarModelOptionAssignmentDataViewingPermissionLevel,
				protocolRequestCarModelOptionAssignmentModificationPermissionLevel);

		return protocolRequestCarModelOptionAssignmentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentBrowseViewOTO getProtocolRequestCarModelOptionBrowseView(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		if (aTransactionId != null) {
			validateTransaction(
					sessionUser,
					aTransactionId,
					BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
					null,
					aProtocolRequestCarModelId);
		}

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(aProtocolRequestCarModelId);
		BigDecimal defaultProtocolRequestModelOptionDiscount = resolveDefaultProtocolRequestModelOptionDiscount(aProtocolRequestCarModelId);
		List<BCiCarModelOptionAssignmentFlatItemOTO> carModelOptionAssignmentItemList = protocolDAO.getProtocolRequestCarModelOptionAssignmentItemList(
				aProtocolRequestCarModelId,
				carModelId,
				carModelOptionValidityRange,
				defaultProtocolRequestModelOptionDiscount,
				aTransactionId,
				aDataFilter);
		Long carModelOptionAssignmentItemCount = protocolDAO.getProtocolRequestCarModelOptionAssignmentItemCount(
				aProtocolRequestCarModelId,
				carModelId,
				carModelOptionValidityRange,
				defaultProtocolRequestModelOptionDiscount,
				aTransactionId,
				aDataFilter);

		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = carModelOptionAssignmentTOResolver.resolveCarModelOptionAssignmentBrowseView(
				carModelOptionAssignmentItemList,
				carModelOptionAssignmentItemCount,
				protocolCarModelOptionAssignmentModificationPermissionLevel,
				BCnPermissionLevel.ENABLED);

		return carModelOptionAssignmentBrowseViewOTO;
	}

	private BCcDateRange resolveCarModelOptionValidityRange(BCcDataId aProtocolRequestCarModelId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		BCcDateRange dateRange = BCcDateRange.of(
				BCsCommonUtils.coalesce(protocolRequestCarModelEO.getValidSince(), protocolRequestEO.getValidSince()),
				BCsCommonUtils.coalesce(protocolRequestCarModelEO.getValidUntil(), protocolRequestEO.getValidUntil()));

		return dateRange;
	}

	private BigDecimal resolveDefaultProtocolRequestModelOptionDiscount(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestCarModelEO.getProtocolRequest().getProtocolBaseCondition();

		BCiProtocolRequestCarModelFlatItemOTO protocolRequestCarModelItemOTO = protocolDAO.getProtocolRequestCarModelItem(
				aProtocolRequestCarModelId);
		BCnDiscountType discountType = protocolRequestCarModelResolver.resolveEffectiveDiscountType(
				protocolRequestCarModelItemOTO.getRequestedDiscountType(),
				null,
				protocolRequestCarModelItemOTO.getCurrentDiscountType(),
				protocolBaseConditionEO.getDefaultDiscountType());

		BigDecimal defaultDiscount;
		if (BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(discountType)) {
			defaultDiscount = protocolRequestCarModelResolver.resolveEffectiveDiscount(
					protocolRequestCarModelItemOTO.getRequestedDiscount(),
					protocolRequestCarModelItemOTO.getOriginalRequestedDiscount(),
					protocolRequestCarModelItemOTO.getDefaultDiscount(),
					protocolRequestCarModelItemOTO.getCurrentDiscount());
		}
		else {
			defaultDiscount = BigDecimal.ZERO;
		}

		return defaultDiscount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolRequestCarModelOptionGridConfiguration(
			BCcDataId aProtocolRequestCarModelId,
			BCnProtocolRequestCarModelOptionAssignmentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public String getProtocolRequestCarModelOptionBrowseExportAsyncProcess(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolRequestCarModelOptionBrowseExport(
				getSessionUser(),
				aProtocolRequestCarModelId,
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolRequestCarModelOptionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		if (aTransactionId != null) {
			validateTransaction(
					aSessionUser,
					aTransactionId,
					BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
					null,
					aProtocolRequestCarModelId);
		}

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(aProtocolRequestCarModelId);
		BigDecimal defaultProtocolRequestModelOptionDiscount = resolveDefaultProtocolRequestModelOptionDiscount(aProtocolRequestCarModelId);
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolRequestCarModelOptionAssignmentItemList(
						aProtocolRequestCarModelId,
						carModelId,
						carModelOptionValidityRange,
						defaultProtocolRequestModelOptionDiscount,
						aTransactionId, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionSelection(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp) {

		return modifyProtocolRequestCarModelOptionDiscount(
				aProtocolRequestCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aIsSelected,
				null,
				null,
				aChangeTimestamp);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionDiscount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BigDecimal aDiscount,
			Long aChangeTimestamp) {

		return modifyProtocolRequestCarModelOptionDiscount(
				aProtocolRequestCarModelId,
				aCarModelOptionId,
				aTransactionId,
				null,
				aDiscount,
				null,
				aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionDiscountAmount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp) {

		return modifyProtocolRequestCarModelOptionDiscount(
				aProtocolRequestCarModelId,
				aCarModelOptionId,
				aTransactionId,
				null,
				null,
				aDiscountAmount,
				aChangeTimestamp);
	}

	private BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionDiscount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			Boolean aIsSelected, BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO = protocolDAO.findProtocolRequestCarModelOption(
				aProtocolRequestCarModelId,
				aCarModelOptionId);
		BCcProtocolRequestCarModelOptionTransactionEO protocolRequestCarModelOptionTransactionEO = protocolDAO.findProtocolRequestCarModelOptionTransaction(
				aProtocolRequestCarModelId,
				aCarModelOptionId,
				aTransactionId);

		BigDecimal defaultProtocolRequestModelOptionDiscount = resolveDefaultProtocolRequestModelOptionDiscount(aProtocolRequestCarModelId);

		carModelOptionAssignmentTOResolver.modifyCarModelOptionDiscount(
				sessionUser,
				aCarModelOptionId,
				transactionEO,
				defaultProtocolRequestModelOptionDiscount,
				null,
				aIsSelected,
				aDiscount,
				aDiscountAmount,
				aChangeTimestamp,
				protocolRequestCarModelOptionEO,
				protocolRequestCarModelOptionTransactionEO,
				createCarModelOptionAssignableTransactionCreateStrategy(aProtocolRequestCarModelId),
				protocolDAO::deleteProtocolRequestCarModelOptionTransaction);

		BCcDateRange carModelOptionValidityRange = resolveCarModelOptionValidityRange(aProtocolRequestCarModelId);

		BCiCarModelOptionAssignmentFlatItemOTO protocolRequestCarModelOptionAssignmentFlatItemOTO = protocolDAO.getProtocolRequestCarModelOptionAssignmentItem(
				aProtocolRequestCarModelId,
				carModelId,
				aCarModelOptionId,
				carModelOptionValidityRange,
				defaultProtocolRequestModelOptionDiscount,
				aTransactionId);
		Integer protocolRequestCarModelOptionCount = carModelOptionAssignmentTOResolver.resolveCarModelOptionCount(
				(filter) -> protocolDAO.getProtocolRequestCarModelOptionAssignmentItemCount(
						aProtocolRequestCarModelId,
						carModelId,
						carModelOptionValidityRange,
						defaultProtocolRequestModelOptionDiscount,
						aTransactionId,
						filter));

		BCnPermissionLevel protocolCarModelOptionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		return carModelOptionAssignmentTOResolver.resolveCarModelOptionAssignmentModificationResult(
				protocolRequestCarModelOptionAssignmentFlatItemOTO,
				protocolRequestCarModelOptionCount,
				true,
				null,
				protocolCarModelOptionAssignmentModificationPermissionLevel);
	}

	private BCiCarModelOptionAssignmentTOResolver.BCiCarModelOptionAssignableTransactionCreateStrategy<BCcProtocolRequestCarModelOptionTransactionEO> createCarModelOptionAssignableTransactionCreateStrategy(
			BCcDataId aProtocolRequestCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		return new BCiCarModelOptionAssignmentTOResolver.BCiCarModelOptionAssignableTransactionCreateStrategy<>() {
			@Override
			public BCcProtocolRequestCarModelOptionTransactionEO getNewCarModelOptionAssignableTransaction() {
				return new BCcProtocolRequestCarModelOptionTransactionEO();
			}

			@Override
			public void fillContext(
					BCcProtocolRequestCarModelOptionTransactionEO aCarModelOptionAssignableTransactionEO,
					boolean aIsContextSupported) {
				if (aIsContextSupported) {
					aCarModelOptionAssignableTransactionEO.setProtocolRequestCarModel(protocolRequestCarModelEO);
				}
				else {
					aCarModelOptionAssignableTransactionEO.setProtocolRequestCarModel(null);
				}
			}

			@Override
			public BCcProtocolRequestCarModelOptionTransactionEO insertCarModelOptionAssignableTransaction(
					BCcProtocolRequestCarModelOptionTransactionEO aCarModelOptionAssignableTransactionEO) {
				return protocolDAO.insertProtocolRequestCarModelOptionTransaction(aCarModelOptionAssignableTransactionEO);
			}
		};
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelModificationResultOTO commitProtocolRequestCarModelOptionAssignmentTransaction(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);

		protocolRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);
		protocolRequestCarModelEO.setForceDirty(true);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
		BCcDataId protocolRequestId = protocolRequestEO.getProtocolRequestId();
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		List<BCcProtocolRequestCarModelOptionTransactionEO> protocolRequestCarModelOptionTransactionList = protocolDAO.getProtocolRequestCarModelOptionTransactionList(
				null,
				transactionEO.getTransactionId());

		Map<BCcDataId, BCcProtocolRequestCarModelOptionData> protocolRequestCarModelOptionDataMap = Stream.concat(
						protocolRequestCarModelOptionTransactionList.stream().map(BCcProtocolRequestCarModelOptionData::new),
						protocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection().stream().map(BCcProtocolRequestCarModelOptionData::new))
				.collect(Collectors.toMap(BCcProtocolRequestCarModelOptionData::getCarModelOptionId, e -> e, (aO, aO2) -> aO));

		boolean changed = protocolCoreService.updateProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				null,
				aProtocolRequestCarModelRequestedData -> aProtocolRequestCarModelRequestedData.setRequestedProtocolRequestCarModelOptionList(
						protocolRequestCarModelOptionDataMap.values()), (aOriginalState, aRecalculatedState) -> {
					if (BCnProtocolRequestCarModelState.PENDING.equals(aRecalculatedState)
							&& (BCnProtocolRequestCarModelState.NONE.equals(aOriginalState)
							|| BCnProtocolRequestCarModelState.ACCEPTED.equals(aOriginalState))) {
						return BCnProtocolRequestCarModelState.ACCEPTED;
					}
					return aRecalculatedState;
				});
		systemDAO.deleteTransaction(transactionEO);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		if (changed) {
			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestId,
				aProtocolRequestCarModelId,
				changed);

		return protocolRequestCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public void rollbackProtocolRequestCarModelOptionAssignmentTransaction(BCcDataId aProtocolRequestCarModelId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(
				aTransactionId,
				LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		systemDAO.deleteTransaction(transactionEO);
	}

	/* Car model version assignment */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentDetailOTO getProtocolRequestCarModelVersionAssignmentDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
		BCcExternalCarLineEO externalCarLineEO = carModelTOResolver.resolveExternalCarLine(carModelEO);

		BCiProtocolRequestCarModelFlatItemOTO protocolRequestCarModelItemOTO = protocolDAO.getProtocolRequestCarModelItem(
				aProtocolRequestCarModelId);

		Integer carCount = protocolRequestCarModelResolver.resolveEffectiveCarCount(
				protocolRequestCarModelItemOTO.getRequestedCarCount(),
				protocolRequestCarModelItemOTO.getOriginalRequestedCarCount(),
				protocolRequestCarModelItemOTO.getCurrentCarCount());

		BCnPermissionLevel protocolRequestCarModelVersionAssignmentDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);
		BCnPermissionLevel protocolRequestCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		BCiCarModelVersionAssignmentDetailOTO protocolRequestCarModelVersionAssignmentDetailOTO = carModelVersionAssignmentTOResolver.getProtocolRequestCarModelVersionAssignmentDetail(
				() -> {
					BCcTransactionEO transactionEO = createTransaction(
							sessionUser,
							BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
							null,
							aProtocolRequestCarModelId);
					return transactionEO;
				},
				carModelEO,
				externalCarLineEO,
				protocolRequestCarModelItemOTO.getCarModelVersionCount(),
				carCount,
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelVersionCount(),
				protocolRequestCarModelVersionAssignmentDataViewingPermissionLevel,
				protocolRequestCarModelVersionAssignmentModificationPermissionLevel);

		return protocolRequestCarModelVersionAssignmentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentBrowseViewOTO getProtocolRequestCarModelVersionBrowseView(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		if (aTransactionId != null) {
			validateTransaction(
					sessionUser,
					aTransactionId,
					BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
					null,
					aProtocolRequestCarModelId);
		}

		List<BCiCarModelVersionAssignmentFlatItemOTO> carModelVersionAssignmentFlatItemList = protocolDAO.getProtocolRequestCarModelVersionAssignmentItemList(
				aProtocolRequestCarModelId,
				carModelId,
				aTransactionId,
				aDataFilter);
		Long carModelVersionAssignmentFlatItemCount = protocolDAO.getProtocolRequestCarModelVersionAssignmentItemCount(
				aProtocolRequestCarModelId,
				carModelId,
				aTransactionId,
				aDataFilter);

		BCiCarModelVersionAssignmentFlatItemOTO protocolCarModelVersionAssignmentSummaryItemOTO = protocolDAO.getProtocolRequestCarModelVersionAssignmentSummaryItem(
				aProtocolRequestCarModelId,
				carModelId,
				aTransactionId,
				aDataFilter);

		BCnPermissionLevel protocolCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = carModelVersionAssignmentTOResolver.resolveCarModelVersionAssignmentBrowseView(
				carModelVersionAssignmentFlatItemList,
				carModelVersionAssignmentFlatItemCount,
				protocolCarModelVersionAssignmentSummaryItemOTO,
				protocolCarModelVersionAssignmentModificationPermissionLevel,
				BCnPermissionLevel.ENABLED);

		return carModelVersionAssignmentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolRequestCarModelVersionGridConfiguration(
			BCcDataId aProtocolRequestCarModelId,
			BCnProtocolRequestCarModelVersionAssignmentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

		carModelVersionAssignmentTOResolver.modifyDefaultCarModelVersionAssignmentFilter(aGridConfiguration);
		modifyGridConfiguration(
				aGridConfiguration,
				null,
				carModelVersionAssignmentTOResolver.createCarModelVersionAssignmentGridExcludedFieldNameSet(carModelEO),
				null);
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public String getProtocolRequestCarModelVersionBrowseExportAsyncProcess(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolRequestCarModelVersionBrowseExport(
				getSessionUser(),
				aProtocolRequestCarModelId,
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolRequestCarModelVersionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		if (aTransactionId != null) {
			validateTransaction(
					aSessionUser,
					aTransactionId,
					BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
					null,
					aProtocolRequestCarModelId);
		}

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolRequestCarModelVersionAssignmentItemList(
						aProtocolRequestCarModelId,
						carModelId,
						aTransactionId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolRequestCarModelVersionSelection(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp) {

		return modifyProtocolRequestCarModelVersion(
				aProtocolRequestCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aIsSelected,
				null,
				aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolRequestCarModelVersionCarCount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			Integer aCarCount,
			Long aChangeTimestamp) {

		return modifyProtocolRequestCarModelVersion(
				aProtocolRequestCarModelId,
				aCarModelVersionId,
				aTransactionId,
				null,
				aCarCount,
				aChangeTimestamp);
	}

	private BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolRequestCarModelVersion(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			Boolean aIsSelected,
			Integer aCarCount,
			Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);

		BCcProtocolRequestCarModelVersionTransactionEO protocolRequestCarModelVersionTransactionEO = protocolDAO.findProtocolRequestCarModelVersionTransaction(
				aProtocolRequestCarModelId,
				aCarModelVersionId,
				aTransactionId);

		BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO = protocolDAO.findProtocolRequestCarModelVersion(
				aProtocolRequestCarModelId,
				aCarModelVersionId);

		carModelVersionAssignmentTOResolver.modifyCarModelVersionCount(
				sessionUser,
				aCarModelVersionId,
				transactionEO,
				aIsSelected,
				aCarCount,
				aChangeTimestamp,
				protocolRequestCarModelVersionEO,
				protocolRequestCarModelVersionTransactionEO,
				createCarModelVersionAssignableTransactionCreateStrategy(aProtocolRequestCarModelId),
				protocolDAO::deleteProtocolRequestCarModelVersionTransaction);

		BCiCarModelVersionAssignmentFlatItemOTO carModelVersionAssignmentFlatItemOTO = protocolDAO.getProtocolRequestCarModelVersionAssignmentItem(
				aProtocolRequestCarModelId,
				carModelId,
				aTransactionId,
				aCarModelVersionId);

		Integer protocolRequestCarModelVersionCount = carModelVersionAssignmentTOResolver.resolveCarModelVersionCount(
				(filter) -> protocolDAO.getProtocolRequestCarModelVersionAssignmentItemCount(
						aProtocolRequestCarModelId,
						carModelId,
						aTransactionId,
						filter));

		BCnPermissionLevel protocolRequestCarModelVersionAssignmentModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
				sessionUser,
				aProtocolRequestCarModelId);

		BCiCarModelVersionAssignmentFlatItemOTO protocolCarModelVersionAssignmentSummaryItemOTO = protocolDAO.getProtocolRequestCarModelVersionAssignmentSummaryItem(
				aProtocolRequestCarModelId,
				carModelId,
				aTransactionId,
				null);

		return carModelVersionAssignmentTOResolver.resolveCarModelVersionAssignmentModificationResult(
				carModelVersionAssignmentFlatItemOTO,
				protocolCarModelVersionAssignmentSummaryItemOTO,
				protocolRequestCarModelVersionCount,
				true,
				null,
				protocolRequestCarModelVersionAssignmentModificationPermissionLevel);
	}

	private BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionAssignableTransactionCreateStrategy<BCcProtocolRequestCarModelVersionTransactionEO> createCarModelVersionAssignableTransactionCreateStrategy(
			BCcDataId aProtocolRequestCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		return new BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionAssignableTransactionCreateStrategy<>() {
			@Override
			public BCcProtocolRequestCarModelVersionTransactionEO getNewCarModelVersionAssignableTransaction() {
				return new BCcProtocolRequestCarModelVersionTransactionEO();
			}

			@Override
			public void fillContext(
					BCcProtocolRequestCarModelVersionTransactionEO aCarModelVersionAssignableTransactionEO,
					boolean aIsContextSupported) {
				if (aIsContextSupported) {
					aCarModelVersionAssignableTransactionEO.setProtocolRequestCarModel(protocolRequestCarModelEO);
				}
				else {
					aCarModelVersionAssignableTransactionEO.setProtocolRequestCarModel(null);
				}
			}

			@Override
			public BCcProtocolRequestCarModelVersionTransactionEO insertCarModelVersionAssignableTransaction(
					BCcProtocolRequestCarModelVersionTransactionEO aCarModelVersionAssignableTransactionEO) {
				return protocolDAO.insertProtocolRequestCarModelVersionTransaction(aCarModelVersionAssignableTransactionEO);
			}
		};
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolRequestCarModelEO.class, idParamName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO commitProtocolRequestCarModelVersionAssignmentTransaction(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			boolean aForceUpdate) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.PESSIMISTIC_WRITE);

		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		List<BCcProtocolRequestCarModelVersionTransactionEO> protocolRequestCarModelVersionTransactionList = protocolDAO.getProtocolRequestCarModelVersionTransactionList(
				null,
				transactionEO.getTransactionId());
		Collection<BCcProtocolRequestCarModelVersionEO> protocolRequestCarModelVersionCollection = protocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection();

		Map<BCcDataId, BCcProtocolRequestCarModelVersionData> effectiveDataMap = Stream.concat(
						protocolRequestCarModelVersionTransactionList.stream().map(BCcProtocolRequestCarModelVersionData::new),
						protocolRequestCarModelVersionCollection.stream().map(BCcProtocolRequestCarModelVersionData::new))
				.collect(Collectors.toMap(BCcProtocolRequestCarModelVersionData::getCarModelVersionId, e -> e, (aO, aO2) -> aO));

		Integer carCount = protocolRequestCarModelResolver.resolveEffectiveCarCount(
				protocolRequestCarModelEO.getRequestedCarCount(),
				null,
				protocolRequestCarModelEO.getCurrentCarCount());

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

		boolean requestedCarCountRequired = protocolRequestCarModelResolver.resolveIsRequestedCarCountRequired(protocolRequestEO);
		AtomicReference<Integer> totalCarCount = new AtomicReference<>(carCount);
		BCcgdProtocolRequestCarModelVersionAssignmentCommitResultOTO protocolRequestCarModelVersionAssignmentCommitResultOTO = carModelVersionAssignmentTOResolver.executeCarModelVersionAssignmentAfterCommit(
				sessionUser,
				null,
				new BCcgdProtocolRequestCarModelVersionAssignmentCommitResultOTO(),
				carModelEO,
				requestedCarCountRequired,
				totalCarCount.get(),
				effectiveDataMap.values(),
				(aProtocolRequestCarModelModificationResultOTO, aTotalCarCount) -> totalCarCount.set(aTotalCarCount),
				BCcProtocolRequestCarModelVersionData::setCarCount,
				aForceUpdate);

		if (!protocolRequestCarModelVersionAssignmentCommitResultOTO.isSuccess()) {
			return protocolRequestCarModelVersionAssignmentCommitResultOTO;
		}

		if (!BCsObjectUtils.objectsEqual(carCount, totalCarCount.get()) && BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(
				protocolRequestCarModelEO.getTransformType())) {
			protocolRequestCarModelVersionAssignmentCommitResultOTO.setSuccess(false);
			protocolRequestCarModelVersionAssignmentCommitResultOTO.setMessage(protocolRequestTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_REPLACEMODECANNOTBEMODIFIED)));
			protocolRequestCarModelVersionAssignmentCommitResultOTO.setForceUpdatePossible(false);

			return protocolRequestCarModelVersionAssignmentCommitResultOTO;
		}

		protocolRequestCarModelEO.setChangeTimestamp(aChangeTimestamp);
		protocolRequestCarModelEO.setForceDirty(true);

		boolean changed = protocolCoreService.updateProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				null,
				aProtocolRequestCarModelRequestedData -> {

					if (!BCsObjectUtils.objectsEqual(carCount, totalCarCount.get())) {
						BCcProtocolRequestCarModelResolver.BCcDefaultDiscountData defaultDiscountData = protocolRequestCarModelResolver.resolveDefaultDiscountData(
								aProtocolRequestCarModelRequestedData.getProtocolBaseConditionCarModelId());

						BigDecimal requestedDiscount = protocolRequestCarModelResolver.resolveEffectiveDiscount(
								protocolRequestCarModelEO.getRequestedDiscount(),
								protocolRequestCarModelEO.getOriginalRequestedDiscount(),
								defaultDiscountData.getDiscount(),
								protocolRequestCarModelEO.getCurrentDiscount());
						BCnDiscountType requestedDiscountType =
								requestedDiscount != null ? protocolRequestCarModelResolver.resolveEffectiveDiscountType(
										protocolRequestCarModelEO.getRequestedDiscountType(),
										protocolRequestCarModelEO.getOriginalRequestedDiscountType(),
										protocolRequestCarModelEO.getCurrentDiscountType(),
										defaultDiscountData.getDiscountType()) : null;
						BigDecimal requestedDealerRestMargin = protocolRequestCarModelResolver.resolveEffectiveDealerRestMargin(
								protocolRequestCarModelEO.getRequestedDealerRestMargin(),
								defaultDiscountData.getDealerRestMargin(),
								protocolRequestCarModelEO.getCurrentDealerRestMargin());
						BigDecimal requestedDealerRestMarginAmount = protocolRequestCarModelResolver.resolveEffectiveDealerRestMarginAmount(
								protocolRequestCarModelEO.getRequestedDealerRestMarginAmount(),
								defaultDiscountData.getDealerRestMarginAmount(),
								protocolRequestCarModelEO.getCurrentDealerRestMarginAmount());

						aProtocolRequestCarModelRequestedData.setRequestedDiscount(requestedDiscount);
						aProtocolRequestCarModelRequestedData.setRequestedDiscountType(requestedDiscountType);
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(requestedDealerRestMargin);
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(requestedDealerRestMarginAmount);
					}

					aProtocolRequestCarModelRequestedData.setRequestedCarCount(totalCarCount.get());
					aProtocolRequestCarModelRequestedData.setRequestedProtocolRequestCarModelVersionList(effectiveDataMap.values());
				}, (aOriginalState, aRecalculatedState) -> {
					if (!BCsObjectUtils.objectsEqual(carCount, totalCarCount.get())) {
						return aRecalculatedState;
					}

					if (BCnProtocolRequestCarModelState.PENDING.equals(aRecalculatedState)
							&& (BCnProtocolRequestCarModelState.NONE.equals(aOriginalState)
							|| BCnProtocolRequestCarModelState.ACCEPTED.equals(aOriginalState))) {
						return BCnProtocolRequestCarModelState.ACCEPTED;
					}
					return aRecalculatedState;
				});
		systemDAO.deleteTransaction(transactionEO);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		if (changed) {
			updateProtocolRequestData(modificationContext, protocolRequestEO);
		}

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = resolveProtocolRequestCarModelModificationResult(
				sessionUser,
				modificationContext,
				protocolRequestEO.getProtocolRequestId(),
				protocolRequestCarModelEO.getProtocolRequestCarModelId(),
				changed);
		protocolRequestCarModelVersionAssignmentCommitResultOTO.setModificationResult(protocolRequestCarModelModificationResultOTO);

		return protocolRequestCarModelVersionAssignmentCommitResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public void rollbackProtocolRequestCarModelVersionAssignmentTransaction(BCcDataId aProtocolRequestCarModelId, BCcDataId aTransactionId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST,
				null,
				aProtocolRequestCarModelId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_CAR_MODEL_PROFITABILITY_STUDY_DATA, paramName = PROTOCOL_REQUEST_CAR_MODEL_ID_PARAM_NAME)
	public BCiProfitabilityStudyCarModelDetailOTO getProfitabilityStudyCarModelDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = protocolRequestCarModelEO.getProfitabilityStudyCarModel();
		BCcProtocolEO protocolEO = protocolRequestCarModelEO.getProtocolRequest().getProtocol();

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelId);
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

		BCiProfitabilityStudyCarModelDetailOTO profitabilityStudyCarModelDetailOTO = profitabilityStudyTOHelper.fillProfitabilityStudyCarModelDetailOTO(
				new BCcgdProfitabilityStudyCarModelDetailOTO(), profitabilityStudyCarModelEO, carModelEO, protocolEO);

		return profitabilityStudyCarModelDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProfitabilityStudyDataOTO getProfitabilityStudyData(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProfitabilityStudyDataViewingPermissionLevel(
				sessionUser,
				null,
				aProtocolRequestId,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not access profitabiltiy data!");
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = profitabilityStudyTOResolver.getProfitabilityStudyData(
				sessionUser,
				protocolRequestEO);

		return profitabilityStudyDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_SOLICITATION_DATA, paramName = PROTOCOL_REQUEST_ID_PARAM_NAME)
	public BCiProtocolRequestSolicitationDataOTO getProtocolRequestSolicitationData(BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.NONE);

		BCiProtocolRequestCarPoolDataOTO carPoolDataOTO;
		BCiProtocolRequestCarPoolDataOTO externalCarPoolDataOTO;
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
		if (protocolSolicitationEO != null) {
			BCnProtocolSolicitationCarPoolType carPoolType = protocolSolicitationEO.getCarPoolType();
			if (BCnProtocolSolicitationCarPoolType.EXTERNAL.equals(carPoolType)) {
				carPoolDataOTO = null;
				externalCarPoolDataOTO = resolveProtocolRequestCarPoolData(sessionUser, protocolSolicitationEO, carPoolType);
			}
			else {
				carPoolDataOTO = resolveProtocolRequestCarPoolData(sessionUser, protocolSolicitationEO, carPoolType);
				if (protocolSolicitationEO.getExternalCarPoolTotalCount() != null) {
					externalCarPoolDataOTO = resolveProtocolRequestCarPoolData(
							sessionUser,
							protocolSolicitationEO,
							BCnProtocolSolicitationCarPoolType.EXTERNAL);
				}
				else {
					externalCarPoolDataOTO = null;
				}
			}
		}
		else {
			carPoolDataOTO = resolveProtocolRequestCarPoolData(protocolRequestSolicitationEO.getProtocolRequestCarPoolProfile());
			externalCarPoolDataOTO = null;
		}

		BCigdProtocolRequestSolicitationDataOTO protocolRequestSolicitationDataOTO = protocolRequestTOHelper.fillProtocolRequestSolicitationDataOTO(
				new BCcgdProtocolRequestSolicitationDataOTO(),
				carPoolDataOTO,
				externalCarPoolDataOTO,
				protocolRequestSolicitationEO);
		return protocolRequestSolicitationDataOTO;
	}

	private BCiProtocolRequestCarPoolDataOTO resolveProtocolRequestCarPoolData(BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfileEO) {
		if (aProtocolRequestCarPoolProfileEO == null) {
			return null;
		}

		BCigdProtocolRequestCarPoolItemOTO totalItemOTO = new BCcgdProtocolRequestCarPoolItemOTO();
		List<BCiProtocolRequestCarPoolCarBrandItemOTO> carBrandList = new ArrayList<>();

		Integer passengerCarCount = null;
		Integer commercialCarCount = null;

		Collection<BCcProtocolRequestCarPoolEO> protocolRequestCarPoolCollection = aProtocolRequestCarPoolProfileEO.getProtocolRequestCarPoolCollection();

		for (BCcProtocolRequestCarPoolEO protocolRequestCarPoolEO : protocolRequestCarPoolCollection) {

			BCiProtocolRequestCarPoolCarBrandItemOTO protocolRequestCarPoolCarBrandItemOTO = protocolRequestTOHelper.fillProtocolRequestCarPoolCarBrandItemOTO(
					new BCcgdProtocolRequestCarPoolCarBrandItemOTO(),
					protocolRequestCarPoolEO);
			carBrandList.add(protocolRequestCarPoolCarBrandItemOTO);

			passengerCarCount = BCsCommonUtils.sumIntegers(passengerCarCount, protocolRequestCarPoolEO.getPassengerCarCount());
			commercialCarCount = BCsCommonUtils.sumIntegers(commercialCarCount, protocolRequestCarPoolEO.getCommercialCarCount());
		}

		protocolRequestTOHelper.fillProtocolRequestCarPoolItemOTO(
				totalItemOTO,
				passengerCarCount,
				commercialCarCount,
				BCsCommonUtils.sumIntegers(passengerCarCount, commercialCarCount));

		BCigdProtocolRequestCarPoolDataOTO protocolRequestCarPoolDataOTO = protocolRequestTOHelper.fillProtocolRequestCarPoolDataOTO(
				new BCcgdProtocolRequestCarPoolDataOTO(),
				carBrandList,
				totalItemOTO,
				null);

		return protocolRequestCarPoolDataOTO;
	}

	private BCiProtocolRequestCarPoolDataOTO resolveProtocolRequestCarPoolData(
			BCiSessionUser aSessionUser,
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {

		BCigdProtocolRequestCarPoolItemOTO totalItemOTO = new BCcgdProtocolRequestCarPoolItemOTO();
		List<BCiProtocolRequestCarPoolCarBrandItemOTO> carBrandList = new ArrayList<>();

		BCcProtocolEO protocolEO = aProtocolSolicitationEO.getProtocolRequestSolicitation().getProtocol();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Map<Optional<BCcCarBrandEO>, Set<BCcProtocolSolicitationCarPoolEO>> carPoolMap = aProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aCarPoolType, e.getCarPoolType()))
				.collect(Collectors.groupingBy(e -> Optional.ofNullable(e.getCarBrand()), Collectors.toSet()));

		Integer year = BCsDateTimeUtils.createYearOfDate(
				aProtocolSolicitationEO.getReferenceDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		List<BCcCarBrandEO> sortedCarBrandList = carDAO.getSortedCarBrandList(protocolEO.getMarketId(), year);

		sortedCarBrandList.add(null);

		Integer passengerCarCountSum = null;
		Integer commercialCarCountSum = null;
		Integer totalCarCountSum = null;

		for (BCcCarBrandEO carBrandEO : sortedCarBrandList) {
			Set<BCcProtocolSolicitationCarPoolEO> protocolSolicitationCarPoolSet = carPoolMap.remove(Optional.ofNullable(carBrandEO));

			BCiProtocolRequestCarPoolCarBrandItemOTO protocolRequestCarPoolCarBrandItemOTO = resolveProtocolRequestCarPoolCarBrandItem(
					carBrandEO,
					protocolSolicitationCarPoolSet);
			carBrandList.add(protocolRequestCarPoolCarBrandItemOTO);

			passengerCarCountSum = BCsCommonUtils.sumIntegers(
					passengerCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getPassengerCarCount());
			commercialCarCountSum = BCsCommonUtils.sumIntegers(
					commercialCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getCommercialCarCount());
			totalCarCountSum = BCsCommonUtils.sumIntegers(
					totalCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getTotalCarCount());
		}

		for (Map.Entry<Optional<BCcCarBrandEO>, Set<BCcProtocolSolicitationCarPoolEO>> entry : carPoolMap.entrySet()) {
			Optional<BCcCarBrandEO> key = entry.getKey();
			BCcCarBrandEO carBrandEO = key.orElse(null);

			BCiProtocolRequestCarPoolCarBrandItemOTO protocolRequestCarPoolCarBrandItemOTO = resolveProtocolRequestCarPoolCarBrandItem(
					carBrandEO,
					entry.getValue());
			carBrandList.add(carBrandList.size() - 1, protocolRequestCarPoolCarBrandItemOTO);

			passengerCarCountSum = BCsCommonUtils.sumIntegers(
					passengerCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getPassengerCarCount());
			commercialCarCountSum = BCsCommonUtils.sumIntegers(
					commercialCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getCommercialCarCount());
			totalCarCountSum = BCsCommonUtils.sumIntegers(
					totalCarCountSum,
					protocolRequestCarPoolCarBrandItemOTO.getTotalCarCount());
		}

		protocolRequestTOHelper.fillProtocolRequestCarPoolItemOTO(
				totalItemOTO,
				passengerCarCountSum,
				commercialCarCountSum,
				totalCarCountSum);

		BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO carPoolTotalCountDataOTO;
		if (BCsObjectUtils.objectsEqual(aProtocolSolicitationEO.getCarPoolType(), aCarPoolType)) {
			BCnPermissionLevel protocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel(
					aSessionUser,
					aProtocolSolicitationEO.getProtocolRequestSolicitation().getProtocolRequestId());

			carPoolTotalCountDataOTO = protocolRequestTOHelper.fillProtocolRequestSolicitationCarPoolTotalCountDataOTO(
					new BCcgdProtocolRequestSolicitationCarPoolTotalCountDataOTO(),
					aProtocolSolicitationEO.getProtocolRequestSolicitation(),
					protocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel);
		}
		else {
			carPoolTotalCountDataOTO = null;
		}

		BCigdProtocolRequestCarPoolDataOTO protocolRequestCarPoolDataOTO = protocolRequestTOHelper.fillProtocolRequestCarPoolDataOTO(
				new BCcgdProtocolRequestCarPoolDataOTO(),
				carBrandList,
				totalItemOTO,
				carPoolTotalCountDataOTO);
		return protocolRequestCarPoolDataOTO;
	}

	private BCiProtocolRequestCarPoolCarBrandItemOTO resolveProtocolRequestCarPoolCarBrandItem(
			BCcCarBrandEO aCarBrandEO,
			Collection<BCcProtocolSolicitationCarPoolEO> aProtocolSolicitationCarPoolCollection) {

		Integer passengerCarCount = null;
		Integer commercialCarCount = null;
		Integer totalCarCount = null;
		for (BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO : aProtocolSolicitationCarPoolCollection) {
			BCcCarSegmentEO carSegmentEO = protocolSolicitationCarPoolEO.getCarSegment();
			if (BCnCarUtilizationType.PASSENGER_CAR.equals(carSegmentEO.getCarUtilizationType())) {
				passengerCarCount = protocolSolicitationCarPoolEO.getCarCount();
			}
			else if (BCnCarUtilizationType.COMMERCIAL_CAR.equals(carSegmentEO.getCarUtilizationType())) {
				commercialCarCount = protocolSolicitationCarPoolEO.getCarCount();
			}
			else {
				totalCarCount = protocolSolicitationCarPoolEO.getCarCount();
			}
		}

		if (totalCarCount == null) {
			totalCarCount = BCsCommonUtils.sumIntegers(passengerCarCount, commercialCarCount);
		}

		BCiProtocolRequestCarPoolCarBrandItemOTO protocolRequestCarPoolCarBrandItemOTO = protocolRequestTOHelper.fillProtocolRequestCarPoolCarBrandItemOTO(
				new BCcgdProtocolRequestCarPoolCarBrandItemOTO(),
				passengerCarCount,
				commercialCarCount,
				totalCarCount,
				aCarBrandEO);
		return protocolRequestCarPoolCarBrandItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findResponsibleUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				!sessionUser.isCurrentMarketInternational() ? sessionUser.getCurrentMarketId() : null,
				null,
				null,
				null,
				null,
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
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				getSessionUser(),
				null, false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				getSessionUser(),
				null, false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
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

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				getSessionUser(),
				null, false);

		List<BCiKeyValueOTO<String, String>> protocolTypeNameList = protocolTOResolver.getAvailableFilterProtocolTypeNameList(
				protocolRequestSecurityCondition.getMarketMandantCondition(),
				aSearchPattern);

		return protocolTypeNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList() {

		BCiProtocolRequestSecurityCondition protocolRequestSecurityCondition = protocolSecurityResolver.resolveProtocolRequestSecurityCondition(
				getSessionUser(),
				null,
				false);

		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeList = systemTOResolver.getAvailablePaymentTermLeadTimeTypeList(
				protocolRequestSecurityCondition.getMarketMandantCondition());
		return paymentTermLeadTimeTypeList;
	}

	/**
	 * Update the protocol request data (changedBy/At, ...)
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestEO the protocol request EO
	 */
	private void updateProtocolRequestData(
			BCcDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnProtocolRequestState protocolRequestState = aProtocolRequestEO.getProtocolRequestState();
		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState)) {

			boolean changeExists =
					aProtocolRequestEO.isProtocolDataChanged() || aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
							.map(BCcProtocolRequestCarModelEO::getState)
							.anyMatch(e -> !BCnProtocolRequestCarModelState.NONE.equals(e));

			if (changeExists) {
				aProtocolRequestEO.setProtocolRequestState(BCnProtocolRequestState.WAITING);
				aProtocolRequestEO.setProtocolRequestStateChangedBy(aModificationContext.getModificationUser());
				aProtocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());

				protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, aProtocolRequestEO.getProtocolRequestId());

				getExternalSystemNotifier().notifyExternalSystem(
						BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
						aProtocolRequestEO.getProtocolRequestId());
			}
		}

		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState) || BCnProtocolRequestState.WAITING.equals(protocolRequestState)) {
			protocolCoreService.updateProtocolRequestCarModelDataChangedFlag(aProtocolRequestEO.getProtocolRequestId());
			protocolCoreService.updateProtocolRequestScoring(aProtocolRequestEO.getProtocolRequestId());
		}

		aProtocolRequestEO.setChangedBy(aModificationContext.getModificationUser());
		aProtocolRequestEO.setChangedAt(aModificationContext.getModificationDate());
	}

	private BCiMessageOTO invalidateCurrentProtocolRequestFinancialWorkflow(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO) {
		BCiMessageOTO messageOTO = null;
		if (aProtocolRequestEO.getCurrentProfitabilityStudy() != null) {
			messageOTO = profitabilityStudyTOResolver.getProfitabilityStudyInvalidationMessage(aProtocolRequestEO.getCurrentProfitabilityStudy());
			protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
					aSessionUser,
					aModificationContext,
					aProtocolRequestEO.getProtocolRequestId());
		}
		else if (aProtocolRequestEO.getCurrentFinancialApproval() != null) {
			messageOTO = financialApprovalTOResolver.getFinancialApprovalCancellationMessage(aProtocolRequestEO.getCurrentFinancialApproval());
			protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
					aModificationContext,
					aProtocolRequestEO.getProtocolRequestId(),
					null);
		}

		return messageOTO;
	}

	/**
	 * Resolves the car model modification result
	 *
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestCarModelId the protocol request car model id
	 * @param aInvalidateProfitabilityStudy invalidates study
	 * @return the car model modification result
	 */
	private BCiProtocolRequestCarModelModificationResultOTO resolveProtocolRequestCarModelModificationResult(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			boolean aInvalidateProfitabilityStudy) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProtocolRequestCarModelItemOTO currentRequestCarModelItemOTO = null;
		if (aProtocolRequestCarModelId != null) {
			BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

			BCiProtocolRequestCarModelFlatItemOTO protocolRequestCarModelItemOTO = protocolDAO.getProtocolRequestCarModelItem(
					aProtocolRequestCarModelId);

			currentRequestCarModelItemOTO = convertProtocolRequestCarModelItem(aSessionUser, protocolRequestEO, protocolRequestCarModelItemOTO);
		}

		BCiMessageOTO messageOTO = null;
		if (aInvalidateProfitabilityStudy) {
			BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
			messageOTO = invalidateCurrentProtocolRequestFinancialWorkflow(aSessionUser, aModificationContext, protocolRequestEO);
		}

		BCnPermissionLevel protocolRequestCarModelBulkApprovingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkApprovingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);
		BCnPermissionLevel protocolRequestCarModelBulkRejectingPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelBulkRejectingPermissionLevel(
				aSessionUser,
				aProtocolRequestId);

		BCiProtocolRequestDataOTO protocolRequestDataOTO = resolveProtocolRequestData(aSessionUser, aProtocolRequestId);
		BCiProtocolRequestValidSinceDataOTO protocolRequestValidSinceDataOTO = resolveProtocolRequestValidSinceData(
				aSessionUser,
				aProtocolRequestId);
		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO =
				protocolRequestTOHelper.fillProtocolRequestCarModelModificationResultOTO(
						new BCcgdProtocolRequestCarModelModificationResultOTO(),
						protocolRequestDataOTO,
						protocolRequestValidSinceDataOTO,
						currentRequestCarModelItemOTO, messageOTO,
						protocolRequestCarModelBulkApprovingPermissionLevel,
						protocolRequestCarModelBulkRejectingPermissionLevel);
		return protocolRequestCarModelModificationResultOTO;
	}

	private static final class BCcCarModelPermissions {

		private final BCnPermissionLevel marketFieldPermissionLevel;
		private final BCnPermissionLevel mandantFieldPermissionLevel;
		private final BCnPermissionLevel carLineFieldPermissionLevel;
		private final BCnPermissionLevel carUtilizationFieldPermissionLevel;
		private final BCnPermissionLevel yearFieldPermissionLevel;
		private final BCnPermissionLevel carModelNameFieldPermissionLevel;
		private final BCnPermissionLevel activeFieldPermissionLevel;
		private final BCnPermissionLevel carModelAttributeModificationPermissionLevel;
		private final BCnPermissionLevel carModelCopyingPermissionLevel;
		private final BCnPermissionLevel carModelModificationPermissionLevel;
		private final BCnPermissionLevel carModelDeletionPermissionLevel;
		private final BCnPermissionLevel carModelVersionListViewingPermissionLevel;
		private final BCnPermissionLevel defaultCarModelVersionModificationPermissionLevel;
		private final BCnPermissionLevel affectedCarModelVersionCodesReportGenerationPermissionLevel;
		private final BCnPermissionLevel carModelHistoryListViewingPermissionLevel;

		private BCcCarModelPermissions(
				BCnPermissionLevel aMarketFieldPermissionLevel,
				BCnPermissionLevel aMandantFieldPermissionLevel,
				BCnPermissionLevel aCarLineFieldPermissionLevel,
				BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
				BCnPermissionLevel aYearFieldPermissionLevel,
				BCnPermissionLevel aCarModelNameFieldPermissionLevel,
				BCnPermissionLevel aActiveFieldPermissionLevel,
				BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
				BCnPermissionLevel aCarModelCopyingPermissionLevel,
				BCnPermissionLevel aCarModelModificationPermissionLevel,
				BCnPermissionLevel aCarModelDeletionPermissionLevel,
				BCnPermissionLevel aCarModelVersionListViewingPermissionLevel,
				BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel,
				BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
				BCnPermissionLevel aCarModelHistoryListViewingPermissionLevel) {
			marketFieldPermissionLevel = aMarketFieldPermissionLevel;
			mandantFieldPermissionLevel = aMandantFieldPermissionLevel;
			carLineFieldPermissionLevel = aCarLineFieldPermissionLevel;
			carUtilizationFieldPermissionLevel = aCarUtilizationFieldPermissionLevel;
			yearFieldPermissionLevel = aYearFieldPermissionLevel;
			carModelNameFieldPermissionLevel = aCarModelNameFieldPermissionLevel;
			activeFieldPermissionLevel = aActiveFieldPermissionLevel;
			carModelAttributeModificationPermissionLevel = aCarModelAttributeModificationPermissionLevel;
			carModelCopyingPermissionLevel = aCarModelCopyingPermissionLevel;
			carModelModificationPermissionLevel = aCarModelModificationPermissionLevel;
			carModelDeletionPermissionLevel = aCarModelDeletionPermissionLevel;
			carModelVersionListViewingPermissionLevel = aCarModelVersionListViewingPermissionLevel;
			defaultCarModelVersionModificationPermissionLevel = aDefaultCarModelVersionModificationPermissionLevel;
			affectedCarModelVersionCodesReportGenerationPermissionLevel = aAffectedCarModelVersionCodesReportGenerationPermissionLevel;
			carModelHistoryListViewingPermissionLevel = aCarModelHistoryListViewingPermissionLevel;
		}

		/**
		 * Gets market field permission level.
		 *
		 * @return the market field permission level
		 */
		public BCnPermissionLevel getMarketFieldPermissionLevel() {
			return marketFieldPermissionLevel;
		}

		/**
		 * Gets mandant field permission level.
		 *
		 * @return the mandant field permission level
		 */
		public BCnPermissionLevel getMandantFieldPermissionLevel() {
			return mandantFieldPermissionLevel;
		}

		/**
		 * Gets car line field permission level.
		 *
		 * @return the car line field permission level
		 */
		public BCnPermissionLevel getCarLineFieldPermissionLevel() {
			return carLineFieldPermissionLevel;
		}

		/**
		 * Gets car utilization field permission level.
		 *
		 * @return the car utilization field permission level
		 */
		public BCnPermissionLevel getCarUtilizationFieldPermissionLevel() {
			return carUtilizationFieldPermissionLevel;
		}

		/**
		 * Gets year field permission level.
		 *
		 * @return the year field permission level
		 */
		public BCnPermissionLevel getYearFieldPermissionLevel() {
			return yearFieldPermissionLevel;
		}

		/**
		 * Gets car model name field permission level.
		 *
		 * @return the car model name field permission level
		 */
		public BCnPermissionLevel getCarModelNameFieldPermissionLevel() {
			return carModelNameFieldPermissionLevel;
		}

		/**
		 * Gets active field permission level.
		 *
		 * @return the active field permission level
		 */
		public BCnPermissionLevel getActiveFieldPermissionLevel() {
			return activeFieldPermissionLevel;
		}

		/**
		 * Gets car model attribute modification permission level.
		 *
		 * @return the car model attribute modification permission level
		 */
		public BCnPermissionLevel getCarModelAttributeModificationPermissionLevel() {
			return carModelAttributeModificationPermissionLevel;
		}

		/**
		 * Gets car model copying permission level.
		 *
		 * @return the car model copying permission level
		 */
		public BCnPermissionLevel getCarModelCopyingPermissionLevel() {
			return carModelCopyingPermissionLevel;
		}

		/**
		 * Gets car model modification permission level.
		 *
		 * @return the car model modification permission level
		 */
		public BCnPermissionLevel getCarModelModificationPermissionLevel() {
			return carModelModificationPermissionLevel;
		}

		/**
		 * Gets car model deletion permission level.
		 *
		 * @return the car model deletion permission level
		 */
		public BCnPermissionLevel getCarModelDeletionPermissionLevel() {
			return carModelDeletionPermissionLevel;
		}

		/**
		 * @return car model version list viewing permission level
		 */
		public BCnPermissionLevel getCarModelVersionListViewingPermissionLevel() {
			return carModelVersionListViewingPermissionLevel;
		}

		/**
		 * @return car model default version modification permission level
		 */
		public BCnPermissionLevel getDefaultCarModelVersionModificationPermissionLevel() {
			return defaultCarModelVersionModificationPermissionLevel;
		}

		/**
		 * Gets affected lcdv codes report generation permission level.
		 *
		 * @return the affected lcdv codes report generation permission level
		 */
		public BCnPermissionLevel getAffectedCarModelVersionCodesReportGenerationPermissionLevel() {
			return affectedCarModelVersionCodesReportGenerationPermissionLevel;
		}

		/**
		 * Gets car model history list view permission level.
		 *
		 * @return the car model history list view permission level
		 */
		public BCnPermissionLevel getCarModelHistoryListViewingPermissionLevel() {
			return carModelHistoryListViewingPermissionLevel;
		}
	}
}