package com.bcpraha.prj.psafs.bl.core.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.ListUtils;
import org.apache.commons.lang3.tuple.Triple;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolLeaserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolSecurityResolver}
 * </p>
 * <p>
 * Description: protocol security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 5:37 PM
 */
@Service
public class BCcProtocolSecurityResolver extends BCcCommonSecurityResolver<BCnProtocolSecurityAction>
		implements BCiProtocolSecurityResolver {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Override
	public Class<BCnProtocolSecurityAction> getSecurityActionClass() {
		return BCnProtocolSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnProtocolSecurityAction aSecurityAction) {

		if (BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP.equals(aSecurityAction)) {
			return resolvePromoCodeGroupViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROMO_CODE_GROUP.equals(aSecurityAction)) {
			return resolvePromoCodeGroupModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROMO_CODE_GROUP.equals(aSecurityAction)) {
			return resolvePromoCodeGroupDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROMO_CODE.equals(aSecurityAction)) {
			return resolvePromoCodeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROMO_CODE.equals(aSecurityAction)) {
			return resolvePromoCodeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROMO_CODE.equals(aSecurityAction)) {
			return resolvePromoCodeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL.equals(aSecurityAction)) {
			return resolveSubSubChannelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_SUB_SUB_CHANNEL.equals(aSecurityAction)) {
			return resolveSubSubChannelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_SUB_SUB_CHANNEL.equals(aSecurityAction)) {
			return resolveSubSubChannelDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.TERMINATE_SUB_SUB_CHANNEL.equals(aSecurityAction)) {
			return resolveSubSubChannelTerminationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_ACCOUNTING_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_ACCOUNTING_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.SPLIT_PROTOCOL_ACCOUNTING_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionSplittingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.TERMINATE_PROTOCOL_ACCOUNTING_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionTerminationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE.equals(aSecurityAction)) {
			return resolveProtocolTypeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_TYPE.equals(aSecurityAction)) {
			return resolveProtocolTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_TYPE.equals(aSecurityAction)) {
			return resolveProtocolTypeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_BASE_CONDITION.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_BASE_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_BASE_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.UPLOAD_PROTOCOL_BASE_CONDITION_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionDataUploadPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.GENERATE_PROTOCOL_BASE_CONDITION_TEMPLATE.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionDataExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_STATE.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionStateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionCarModelListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionCarModelListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionCarModelDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_BASE_CONDITION_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionCarModelAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionOptionListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_OPTION_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionOptionListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionOptionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_OPTION.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionOptionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassOperationListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_OPERATION_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassOperationListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.GENERATE_PROTOCOL_MASS_CREATION_DATA_IMPORT_TEMPLATE.equals(aSecurityAction)) {
			return resolveProtocolMassCreationDataImportTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.IMPORT_PROTOCOL_MASS_CREATION_DATA.equals(aSecurityAction)) {
			return resolveProtocolMassCreationDataImportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_CREATION_FOR_CUSTOMER.equals(aSecurityAction)) {
			return resolveProtocolMassCreationForCustomerCreationPermissionLevel(aSessionUser, aDataId, null);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolMassCreationForCustomerDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION.equals(aSecurityAction)) {
			return resolveProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_MASS_OPERATION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.REJECT_PROTOCOL_MASS_OPERATION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationRejectingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationExecutionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(aSessionUser, aDataId, true);
		}
		else if (BCnProtocolSecurityAction.UNMARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CANCEL_SCHEDULED_PROTOCOL_MASS_OPERATION_EXECUTION.equals(aSecurityAction)) {
			return resolveScheduledProtocolMassOperationExecutionCancellingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_OPERATION_DESCRIPTOR_LIST.equals(aSecurityAction)) {
			return resolveProtocolOperationDescriptorListViewingPermissionLevel(aSessionUser, null, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_OPERATION_DESCRIPTOR_LIST.equals(aSecurityAction)) {
			return resolveProtocolOperationDescriptorListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_MODIFICATION.equals(aSecurityAction)) {
			return resolveProtocolMassModificationCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_OPERATION.equals(aSecurityAction)) {
			return resolveProtocolMassOperationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT.equals(aSecurityAction)) {
			return resolveProtocolMassModificationInternalCommentViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT.equals(aSecurityAction)) {
			return resolveProtocolMassModificationInternalCommentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CALCULATE_PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE.equals(aSecurityAction)) {
			return resolveProtocolMassModificationDataConsistencyStateCalculationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorSelectionModification(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorsCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_MODIFICATION_DESCRIPTORS.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorsDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassModificationCarModelListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassModificationCarModelListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolMassModificationCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE.equals(aSecurityAction)) {
			return resolveScoringKpiValueViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_SCORING_KPI_VALUE.equals(aSecurityAction)) {
			return resolveScoringKpiValueModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_SCORING_KPI_VALUE.equals(aSecurityAction)) {
			return resolveScoringKpiValueDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_GROUP.equals(aSecurityAction)) {
			return resolveScoringGroupViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_SCORING_GROUP.equals(aSecurityAction)) {
			return resolveScoringGroupDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_GROUP_BASE_DATA.equals(aSecurityAction)) {
			return resolveScoringGroupBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_BASE_DATA.equals(aSecurityAction)) {
			return resolveScoringGroupBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_GROUP_HISTORY_DATA.equals(aSecurityAction)) {
			return resolveScoringGroupHistoryDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_GROUP_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveScoringGroupCarModelListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveScoringGroupCarModelListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_TREE_DATA.equals(aSecurityAction)) {
			return resolveProtocolSolicitationAnalysisTreeDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_SCORING_GROUP_CHANGE_REQUEST.equals(aSecurityAction)) {
			return resolveScoringGroupChangeRequestCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXECUTE_SCORING_GROUP_CHANGE_REQUEST.equals(aSecurityAction)) {
			return resolveScoringGroupChangeRequestExecutionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CANCEL_SCORING_GROUP_CHANGE_REQUEST.equals(aSecurityAction)) {
			return resolveScoringGroupChangeRequestCancellationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationCarModelListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationCarModelListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationRestrictionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_AUTHORIZATION_RESTRICTION.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationRestrictionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationRestrictionHistoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationRestrictionHistoryListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_LIST.equals(aSecurityAction)) {
			return resolveProtocolListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_LIST.equals(aSecurityAction)) {
			return resolveProtocolListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL.equals(aSecurityAction)) {
			return resolveProtocolViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL.equals(aSecurityAction)) {
			return resolveProtocolDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_DATA.equals(aSecurityAction)) {
			return resolveProtocolBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_STATE.equals(aSecurityAction)) {
			return resolveProtocolStateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalSystemProtocolDataExportSchedulingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_DISCOUNT_DATA.equals(aSecurityAction)) {
			return resolveProtocolDiscountDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_DISCOUNT_DATA.equals(aSecurityAction)) {
			return resolveProtocolDiscountDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_COUNT.equals(aSecurityAction)) {
			return resolveProtocolCarModelCarCountModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_MODEL_COMMENT.equals(aSecurityAction)) {
			return resolveProtocolCarModelCarModelCommentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_PREMIUM_COMMENT.equals(aSecurityAction)) {
			return resolveProtocolCarModelPremiumCommentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA.equals(aSecurityAction)) {
			return resolveProtocolCarModelVersionAssignmentDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT.equals(aSecurityAction)) {
			return resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA.equals(aSecurityAction)) {
			return resolveProtocolCarModelOptionAssignmentDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT.equals(aSecurityAction)) {
			return resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_PROFITABILITY_STUDY_DATA.equals(aSecurityAction)) {
			return resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolCarModelAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolCarModelListAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolCarModelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolCarModelCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.REMOVE_PROTOCOL_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolCarModelRemovingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_DEALER_ACCESS_DATA.equals(aSecurityAction)) {
			return resolveProtocolDealerAccessDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_DEALER_ACCESS_DATA.equals(aSecurityAction)) {
			return resolveProtocolDealerAccessDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_LEASER_DATA.equals(aSecurityAction)) {
			return resolveProtocolLeaserDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_LEASER_DATA.equals(aSecurityAction)) {
			return resolveProtocolLeaserDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_LEASER.equals(aSecurityAction)) {
			return resolveProtocolLeaserAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveProtocolHistoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveProtocolHistoryListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_SOLICITATION.equals(aSecurityAction)) {
			return resolveProtocolSolicitationCreationPermissionLevel(aSessionUser, null, null, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL.equals(aSecurityAction)) {
			return resolveProtocolSolicitationCarPoolModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL_CAR_COUNT.equals(aSecurityAction)) {
			return resolveProtocolSolicitationCarPoolCarCountModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_SELECTION.equals(aSecurityAction)) {
			return resolveProtocolSolicitationSelectionApplyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_POOL.equals(aSecurityAction)) {
			return resolveProtocolSolicitationCarPoolApplyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_MODEL_DATA.equals(aSecurityAction)) {
			return resolveProtocolSolicitationCarModelApplyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.SUBMIT_PROTOCOL_SOLICITATION.equals(aSecurityAction)) {
			return resolveProtocolSolicitationSubmittingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST.equals(aSecurityAction)) {
			return resolveProtocolRequestCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_CANCELLATION_REQUEST.equals(aSecurityAction)) {
			return resolveProtocolCancellationRequestCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.DELETE_PROTOCOL_REQUEST.equals(aSecurityAction)) {
			return resolveProtocolRequestDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_VALID_SINCE.equals(aSecurityAction)) {
			return resolveProtocolRequestValidSinceModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_STATE.equals(aSecurityAction)) {
			return resolveProtocolRequestStateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_RESPONSIBLE_USER_GROUP.equals(aSecurityAction)) {
			return resolveProtocolRequestResponsibleUserGroupModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_FINANCING_TYPE.equals(aSecurityAction)) {
			return resolveProtocolRequestFinancingTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_PROTOCOL_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestProtocolDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestProtocolDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.BULK_APPROVAL_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelBulkApprovingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.BULK_REJECTION_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelBulkRejectingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.SWITCH_PROTOCOL_REQUEST_CAR_MODEL_STATE.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelStateSwitchingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT.equals(aSecurityAction)) {
			return resolveProtocolRequestAssignmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADOPT_PROTOCOL_REQUEST_SOLICITATION_SCORING.equals(aSecurityAction)) {
			return resolveProtocolRequestSolicitationScoringAdoptionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_SOLICITATION_CAR_POOL_TOTAL_COUNT.equals(aSecurityAction)) {
			return resolveProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelListAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.REPLACE_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelReplacingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.RESET_PROTOCOL_REQUEST_CAR_MODEL.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelResettingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestSolicitationDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_DATA.equals(aSecurityAction)) {
			return resolveProtocolSolicitationAnalysisDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_PROFITABILITY_STUDY_DATA.equals(aSecurityAction)) {
			return resolveProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorCarModelListViewingPermissionLevel(aSessionUser, aDataId, null);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveProtocolModificationDescriptorCarModelListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.SCHEDULE_PROFITABILITY_STUDY_DATA_UPDATE.equals(aSecurityAction)) {
			return resolveProfitabilityStudyDataUpdateSchedulingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_MESSAGE_LIST.equals(aSecurityAction)) {
			return resolveProfitabilityStudyMessageListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnProtocolSecurityAction aSecurityAction) {
		if (BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP_LIST.equals(aSecurityAction)) {
			return resolvePromoCodeGroupListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROMO_CODE_GROUP_LIST.equals(aSecurityAction)) {
			return resolvePromoCodeGroupListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROMO_CODE_GROUP.equals(aSecurityAction)) {
			return resolvePromoCodeGroupCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROMO_CODE_LIST.equals(aSecurityAction)) {
			return resolvePromoCodeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROMO_CODE_LIST.equals(aSecurityAction)) {
			return resolvePromoCodeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROMO_CODE.equals(aSecurityAction)) {
			return resolvePromoCodeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL_LIST.equals(aSecurityAction)) {
			return resolveSubSubChannelListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_SUB_SUB_CHANNEL_LIST.equals(aSecurityAction)) {
			return resolveSubSubChannelListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_SUB_SUB_CHANNEL.equals(aSecurityAction)) {
			return resolveSubSubChannelCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION_LIST.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_ACCOUNTING_DEFINITION_LIST.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.GENERATE_PROTOCOL_ACCOUNTING_DEFINITION_DATA_IMPORT_TEMPLATE.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.IMPORT_PROTOCOL_ACCOUNTING_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveProtocolAccountingDefinitionDataImportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE_LIST.equals(aSecurityAction)) {
			return resolveProtocolTypeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_TYPE_LIST.equals(aSecurityAction)) {
			return resolveProtocolTypeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_TYPE.equals(aSecurityAction)) {
			return resolveProtocolTypeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_LIST.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_BASE_CONDITION.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.UPDATE_PROTOCOL_BASE_CONDITIONS.equals(aSecurityAction)) {
			return resolveProtocolBaseConditionsUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassOperationListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_OPERATION_LIST.equals(aSecurityAction)) {
			return resolveProtocolMassOperationListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATIONS.equals(aSecurityAction)) {
			return resolveProtocolMassOperationsExecutionPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.UPDATE_PROTOCOL_MASS_OPERATIONS.equals(aSecurityAction)) {
			return resolveProtocolMassOperationsUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_MODIFICATION.equals(aSecurityAction)) {
			return resolveProtocolMassModificationCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE_LIST.equals(aSecurityAction)) {
			return resolveScoringKpiValueListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_SCORING_KPI_VALUE_LIST.equals(aSecurityAction)) {
			return resolveScoringKpiValueListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_SCORING_KPI_VALUE.equals(aSecurityAction)) {
			return resolveScoringKpiValueCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_SCORING_GROUP_LIST.equals(aSecurityAction)) {
			return resolveScoringGroupListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_LIST.equals(aSecurityAction)) {
			return resolveScoringGroupListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_SCORING_GROUP.equals(aSecurityAction)) {
			return resolveScoringGroupCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.UPDATE_SCORING_GROUPS.equals(aSecurityAction)) {
			return resolveScoringGroupsUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationInconsistencyListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST.equals(aSecurityAction)) {
			return resolveProtocolAuthorizationInconsistencyListExportPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_LIST.equals(aSecurityAction)) {
			return resolveProtocolListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.EXPORT_PROTOCOL_LIST.equals(aSecurityAction)) {
			return resolveProtocolListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.VIEW_RECENTLY_CHANGED_PROTOCOL_LIST.equals(aSecurityAction)) {
			return resolveRecentlyChangedProtocolListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_OVERVIEW.equals(aSecurityAction)) {
			return resolveProtocolOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL.equals(aSecurityAction)) {
			return resolveProtocolCreationPermissionLevel(aSessionUser, null, null);
		}
		else if (BCnProtocolSecurityAction.BULK_SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalSystemProtocolDataExportBulkSchedulingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.FIX_OVERLAPPING_PROTOCOLS.equals(aSecurityAction)) {
			return resolveOverlappingProtocolsFixingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.GENERATE_PROTOCOL_CAR_MODEL_OVERLAPPING_REPORT.equals(aSecurityAction)) {
			return resolveProtocolCarModelOverlappingReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.FIX_INVALID_PROTOCOL_CAR_MODELS.equals(aSecurityAction)) {
			return resolveInvalidProtocolCarModelFixingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_LIST.equals(aSecurityAction)) {
			return resolveViewProtocolCarModelVersionList(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_LIST.equals(aSecurityAction)) {
			return resolveProtocolRequestSolicitationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_SOLICITATION.equals(aSecurityAction)) {
			return resolveProtocolRequestSolicitationCreationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_OVERVIEW.equals(aSecurityAction)) {
			return resolveProtocolRequestOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_RESPONSIBILITY_OVERVIEW.equals(aSecurityAction)) {
			return resolveProtocolRequestResponsibilityOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.UPDATE_PROTOCOL_SOLICITATION_ANALYSIS_DATA.equals(aSecurityAction)) {
			return resolveProtocolSolicitationAnalysisDataUpdatingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_EXTERNAL_PROFITABILITY_STUDY.equals(aSecurityAction)) {
			return resolveExternalProfitabilityStudyViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnProtocolSecurityAction.MODIFY_PROFITABILITY_STUDY.equals(aSecurityAction)) {
			return resolveProfitabilityStudyModificationPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_PROTOCOL_DATA.equals(aSecurityAction)) {
			return resolveProfitabilityStudyProtocolDataViewingPermissionLevel(aSessionUser);
		}
		else if (BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_CAR_MODEL_DATA.equals(aSecurityAction)) {
			return resolveProfitabilityStudyCarModelDataViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_PROMO_CODE_GROUP_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_PROMO_CODE_GROUP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.MODIFY_PROMO_CODE_GROUP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeGroupDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.DELETE_PROMO_CODE_GROUP);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isReferenced = getDaoManager().getProtocolDAO().resolveIsPromoCodeGroupReferenced(aPromoCodeGroupId);
		if (isReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROMO_CODE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_PROMO_CODE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodePermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROMO_CODE, aPromoCodeId, false, false);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_PROMO_CODE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodePermissionLevel(aSessionUser, BCnProtocolSecurityAction.MODIFY_PROMO_CODE, aPromoCodeId, false, true);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodePermissionLevel(aSessionUser, BCnProtocolSecurityAction.DELETE_PROMO_CODE, aPromoCodeId, true, true);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aPromoCodeId);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aPromoCodeId);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodeFieldsPermissionLevel(aSessionUser, aPromoCodeId, true);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodeFieldsPermissionLevel(aSessionUser, aPromoCodeId, false);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodeFieldsPermissionLevel(aSessionUser, aPromoCodeId, false);
	}

	@Override
	public BCnPermissionLevel resolvePromoCodeSubSubChannelListFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId) {
		return resolvePromoCodeFieldsPermissionLevel(aSessionUser, aPromoCodeId, false);
	}

	private BCnPermissionLevel resolvePromoCodeFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoCodeId,
			boolean aTestReference) {

		BCnPermissionLevel permissionLevel;
		if (aPromoCodeId != null) {
			permissionLevel = resolvePromoCodePermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.MODIFY_PROMO_CODE,
					aPromoCodeId,
					aTestReference,
					true);
		}
		else {
			permissionLevel = resolvePromoCodeCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePromoCodePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aPromoCodeId,
			boolean aTestReference,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoCodeEO promoCodeEO = resolvePromoCode(aPromoCodeId);
		permissionLevel = validatePromoCodeAccess(aSessionUser, promoCodeEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aTestReference) {
			boolean referenced = getDaoManager().getProtocolDAO().resolveIsPromoCodeReferenced(aPromoCodeId);
			if (referenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolvePromoCodeSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_SUB_SUB_CHANNEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveSubSubChannelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL,
				aSubSubChannelId,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_SUB_SUB_CHANNEL);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveSubSubChannelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_SUB_SUB_CHANNEL,
				aSubSubChannelId,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {

		return resolveSubSubChannelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_SUB_SUB_CHANNEL,
				aSubSubChannelId,
				true,
				true);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelTerminationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {

		BCnPermissionLevel permissionLevel = resolveSubSubChannelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.TERMINATE_SUB_SUB_CHANNEL,
				aSubSubChannelId,
				false,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSubSubChannelEO subSubChannelEO = resolveSubSubChannel(aSubSubChannelId);
		Date validSince = subSubChannelEO.getValidSince();
		Date validUntil = subSubChannelEO.getValidUntil();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (currentDate.compareTo(validSince) <= 0) {
			return BCnPermissionLevel.DISABLED;
		}

		Date tomorrowValidUntil = BCsCommonUtils.normalizeValidUntil(currentDate, 1);
		if (tomorrowValidUntil.compareTo(validUntil) > 0) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aSubSubChannelId);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveSubSubChannelFieldsPermissionLevel(aSessionUser, aSubSubChannelId, false);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelValidSinceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveSubSubChannelFieldsPermissionLevel(aSessionUser, aSubSubChannelId, true);
	}

	@Override
	public BCnPermissionLevel resolveSubSubChannelValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId) {
		return resolveSubSubChannelFieldsPermissionLevel(aSessionUser, aSubSubChannelId, false);
	}

	private BCnPermissionLevel resolveSubSubChannelFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSubSubChannelId,
			boolean aTestValidity) {

		BCnPermissionLevel permissionLevel;
		if (aSubSubChannelId != null) {
			permissionLevel = resolveSubSubChannelPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.MODIFY_SUB_SUB_CHANNEL,
					aSubSubChannelId,
					null,
					true);
		}
		else {
			permissionLevel = resolveSubSubChannelCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aTestValidity && aSubSubChannelId != null) {
			BCcSubSubChannelEO subSubChannelEO = resolveSubSubChannel(aSubSubChannelId);
			if (BCsDateTimeUtils.createCurrentDate().after(subSubChannelEO.getValidUntil())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveSubSubChannelPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aSubSubChannelId,
			Boolean aWithoutReferences,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSubSubChannelEO subSubChannelEO = resolveSubSubChannel(aSubSubChannelId);
		permissionLevel = validateSubSubChannelAccess(aSessionUser, subSubChannelEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aWithoutReferences != null) {
			boolean referenced = getDaoManager().getProtocolDAO().resolveIsSubSubChannelReferenced(aSubSubChannelId);
			if (aWithoutReferences) {
				if (referenced) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
			else {
				if (!referenced) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveSubSubChannelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				aWriteableAccess);
		return generalMarketSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_ACCOUNTING_DEFINITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolAccountingDefinitionId == null) {
			return BCnPermissionLevel.HIDDEN;
		}
		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveProtocolAccountingDefinition(aProtocolAccountingDefinitionId);

		permissionLevel = validateProtocolAccountingDefinitionAccess(aSessionUser, protocolAccountingDefinitionEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolAccountingDefinitionEO> protocolAccountingDefinitionList = protocolDAO.getProtocolAccountingDefinitionList(
				aPromoCodeId,
				aSubSubChannelId,
				BCcDateRange.of(null, currentDate),
				BCcDateRange.of(currentDate, null));

		if (!protocolAccountingDefinitionList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO = protocolDAO.findPromoCodeSubSubChannel(aPromoCodeId, aSubSubChannelId);
		if (promoCodeSubSubChannelEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveProtocolAccountingDefinition(aProtocolAccountingDefinitionId);
		permissionLevel = validateProtocolAccountingDefinitionAccess(aSessionUser, protocolAccountingDefinitionEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveProtocolAccountingDefinition(aProtocolAccountingDefinitionId);
		permissionLevel = validateProtocolAccountingDefinitionAccess(aSessionUser, protocolAccountingDefinitionEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (!protocolAccountingDefinitionEO.getValidSince().after(currentDate)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionSplittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SPLIT_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolAccountingDefinitionId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveProtocolAccountingDefinition(aProtocolAccountingDefinitionId);
		permissionLevel = validateProtocolAccountingDefinitionAccess(aSessionUser, protocolAccountingDefinitionEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Date tomorrowValidUntil = BCsCommonUtils.normalizeValidUntil(currentDate, 1);
		if (protocolAccountingDefinitionEO.getValidSince().compareTo(currentDate) > 0
				|| protocolAccountingDefinitionEO.getValidUntil().compareTo(tomorrowValidUntil) < 0) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionTerminationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.TERMINATE_PROTOCOL_ACCOUNTING_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveProtocolAccountingDefinition(aProtocolAccountingDefinitionId);
		permissionLevel = validateProtocolAccountingDefinitionAccess(aSessionUser, protocolAccountingDefinitionEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (protocolAccountingDefinitionEO.getValidSince().compareTo(currentDate) > 0
				|| protocolAccountingDefinitionEO.getValidUntil().compareTo(currentDate) < 0) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_ACCOUNTING_DEFINITION_DATA_IMPORT_TEMPLATE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.IMPORT_PROTOCOL_ACCOUNTING_DEFINITION_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionDataMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolAccountingDefinitionId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aProtocolAccountingDefinitionId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingDefinitionDataMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolAccountingDefinitionId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aProtocolAccountingDefinitionId);
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolAccountingDefinitionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_PROTOCOL_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {

		return resolveProtocolTypePermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE, aProtocolTypeId, false, false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_PROTOCOL_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypePermissionLevel(aSessionUser, BCnProtocolSecurityAction.MODIFY_PROTOCOL_TYPE, aProtocolTypeId, false, true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypePermissionLevel(aSessionUser, BCnProtocolSecurityAction.DELETE_PROTOCOL_TYPE, aProtocolTypeId, true, true);
	}

	private BCnPermissionLevel resolveProtocolTypePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolTypeId,
			boolean aTestReference,
			boolean aWriteableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolTypeEO protocolTypeEO = resolveProtocolType(aProtocolTypeId);
		permissionLevel = validateProtocolTypeAccess(aSessionUser, protocolTypeEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aTestReference) {
			boolean referenced = getDaoManager().getProtocolDAO().resolveIsProtocolTypeReferenced(aProtocolTypeId);
			if (referenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolTypeMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolLevelFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypeFieldsPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolSalesTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypeFieldsPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBuybackTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypeFieldsPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBehaviorFieldsPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {
		return resolveProtocolTypeFieldsPermissionLevel(aSessionUser, aProtocolTypeId);
	}

	private BCnPermissionLevel resolveProtocolTypeFieldsPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolTypeId != null) {
			permissionLevel = resolveProtocolTypePermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.MODIFY_PROTOCOL_TYPE,
					aProtocolTypeId,
					true,
					true);
		}
		else {
			permissionLevel = resolveProtocolTypeCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolTypeSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		return resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION,
				aProtocolBaseConditionId,
				null,
				false,
				null,
				null,
				null,
				false,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_BASE_CONDITION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		return resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL_BASE_CONDITION,
				aProtocolBaseConditionId,
				null,
				false,
				false,
				false,
				null,
				true,
				true,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		return resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_BASE_DATA,
				aProtocolBaseConditionId,
				null,
				false,
				null,
				null,
				null,
				false,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		return resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_BASE_DATA,
				aProtocolBaseConditionId,
				null,
				false,
				null,
				null,
				null,
				false,
				true,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionSplittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SPLIT_PROTOCOL_BASE_CONDITION,
				aProtocolBaseConditionId,
				null,
				true,
				false,
				true,
				null,
				false,
				true,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(aProtocolBaseConditionId);

		if (protocolBaseConditionEO.getNextProtocolBaseCondition() != null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = protocolDAO.getProtocolBaseConditionList(
				null,
				protocolBaseConditionEO.getProtocolType().getProtocolTypeId(),
				null,
				null,
				null,
				BCcDateRange.of(protocolBaseConditionEO.getValidUntil(), null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		boolean protocolBaseConditionIsNotLastInSeries = protocolBaseConditionList.stream()
				.anyMatch(aProtocolBaseConditionEO -> !BCsObjectUtils.objectsEqual(protocolBaseConditionEO, aProtocolBaseConditionEO));

		if (protocolBaseConditionIsNotLastInSeries) {
			return BCnPermissionLevel.HIDDEN;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date currentDayValidUntil = BCsCommonUtils.normalizeValidUntil(currentDate);
		// split protocolBaseCondition is possible if protocolBaseCondition is active and ends tomorrow or later
		// protocolBaseCondition is in the future |current day|----FUTURE----|valid since|
		if (currentDate.compareTo(protocolBaseConditionEO.getValidSince()) < 0
				// protocolBaseCondition ends today or is in the past |valid until|----PAST----|current day| or |valid since|=|current day|
				|| protocolBaseConditionEO.getValidUntil().compareTo(currentDayValidUntil) <= 0) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionDataUploadPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.UPLOAD_PROTOCOL_BASE_CONDITION_DATA,
				aProtocolBaseConditionId,
				BCnProtocolCarModelSetType.STANDARD,
				true,
				null,
				false,
				null,
				true,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_BASE_CONDITION_TEMPLATE,
				aProtocolBaseConditionId,
				BCnProtocolCarModelSetType.STANDARD,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_DATA,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(aProtocolBaseConditionId);

		if (!protocolBaseConditionEO.getState().isReleased()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionBaseDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_BASE_CONDITION_BASE_DOCUMENT,
				aProtocolBaseConditionId,
				null,
				false,
				null,
				null,
				null,
				false,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_STATE,
				aProtocolBaseConditionId,
				null,
				false,
				false,
				false,
				null,
				false,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionsUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.UPDATE_PROTOCOL_BASE_CONDITIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionCarModelId, BCcDataId aTransactionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DISCOUNT,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				null,
				false,
				true,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDealerRestMarginModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionCarModelId, BCcDataId aTransactionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DEALER_REST_MARGIN,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				true,
				false,
				false,
				true,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionCarModelId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DEALER_REST_MARGIN_AMOUNT,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				true,
				false,
				false,
				true,
				true);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_BASE_CONDITION_CAR_MODEL,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				true,
				null,
				false,
				true,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.REMOVE_PROTOCOL_BASE_CONDITION_CAR_MODEL,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				true,
				null,
				true,
				false,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION_LIST,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				null,
				false,
				false,
				false,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelVersionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION_LIST,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				null,
				false,
				false,
				false,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionCarModelPermission(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_DEFAULT_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION,
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				null,
				null,
				false,
				false,
				false,
				true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolBaseConditionCarModelPermission(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId,
			Boolean aIsNewCarModel,
			Boolean aDiscountExist,
			boolean aTestReference,
			boolean aTestEmptyDiscountOrReference,
			boolean aTestEmptyDealerRestMarginOrReference,
			boolean aWritableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO;
		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO;
		BCcProtocolBaseConditionEO protocolBaseConditionEO;

		if (aProtocolBaseConditionCarModelId == null) {
			throw new IllegalArgumentException("Protocol base condition car model id cannot be null!");
		}

		BCiProtocolCoreService.BCiProtocolBaseConditionCarModelDataId protocolBaseConditionCarModelDataId = protocolCoreService.decodeProtocolBaseConditionCarModelDataId(
				aProtocolBaseConditionCarModelId);

		if (protocolBaseConditionCarModelDataId.isCompositeId()) {
			protocolBaseConditionCarModelTransactionEO = protocolDAO.getProtocolBaseConditionCarModelTransaction(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelTransactionId(),
					LockMode.NONE);
			protocolBaseConditionCarModelEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel();
			protocolBaseConditionEO = protocolBaseConditionCarModelEO != null
					? protocolBaseConditionCarModelEO.getProtocolBaseCondition()
					: protocolBaseConditionCarModelTransactionEO.getProtocolBaseCondition();
		}
		else {
			protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelDataId.getProtocolBaseConditionCarModelId(),
					LockMode.NONE);
			protocolBaseConditionEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition();

			if (aTransactionId != null) {
				protocolBaseConditionCarModelTransactionEO = protocolDAO.findProtocolBaseConditionCarModelTransaction(
						protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						aTransactionId);
			}
			else {
				protocolBaseConditionCarModelTransactionEO = null;
			}
		}

		if (aTransactionId != null && protocolBaseConditionCarModelTransactionEO != null) {
			if (!BCsObjectUtils.objectsEqual(aTransactionId, protocolBaseConditionCarModelTransactionEO.getTransaction().getTransactionId())) {
				throw new IllegalArgumentException("Invalid transaction id!");
			}
		}

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				aSecurityAction,
				protocolBaseConditionEO.getProtocolBaseConditionId(),
				null,
				true,
				null,
				null,
				null,
				false,
				aWritableAccess,
				null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aIsNewCarModel != null) {
			if (aIsNewCarModel != (protocolBaseConditionCarModelEO == null)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aDiscountExist != null) {
			BigDecimal discount;
			if (protocolBaseConditionCarModelTransactionEO != null) {
				discount = protocolBaseConditionCarModelTransactionEO.getDefaultDiscount();
			}
			else {
				discount = protocolBaseConditionCarModelEO.getDefaultDiscount();
			}
			if (aDiscountExist == (discount == null)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (protocolBaseConditionCarModelEO != null && (aTestReference || aTestEmptyDiscountOrReference
				|| aTestEmptyDealerRestMarginOrReference)) {

			boolean isReferenced = protocolDAO.resolveIsProtocolBaseConditionCarModelReferenced(protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());
			if (isReferenced) {
				if (aTestReference) {
					return BCnPermissionLevel.DISABLED;
				}
				if (aTestEmptyDiscountOrReference && protocolBaseConditionCarModelEO.getDefaultDiscount() != null) {
					return BCnPermissionLevel.DISABLED;
				}
				if (aTestEmptyDealerRestMarginOrReference && (protocolBaseConditionCarModelEO.getDefaultDealerRestMargin() != null
						|| protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount() != null)) {
					return BCnPermissionLevel.DISABLED;
				}
			}

		}

		return permissionLevel;
	}

	/* Protocol base condition option */

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionOptionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION_LIST,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionOptionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_OPTION_LIST,
				aProtocolBaseConditionId,
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionOptionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionOptionId) {

		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = resolveProtocolBaseConditionOption(
				aProtocolBaseConditionOptionId);

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION,
				protocolBaseConditionOptionEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
				null,
				true,
				null,
				null,
				null,
				false,
				false,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionOptionModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionOptionId) {

		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = resolveProtocolBaseConditionOption(
				aProtocolBaseConditionOptionId);

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_OPTION,
				protocolBaseConditionOptionEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
				null,
				true,
				null,
				null,
				null,
				false,
				true,
				null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolBaseConditionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolCarModelSetType aProtocolCarModelSetType,
			boolean aCarModelSetExists,
			Boolean aScoringGroupExists,
			Boolean aIsReleasedState,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection,
			boolean aTestReference,
			boolean aWriteableAccess,
			Function<BCcProtocolBaseConditionEO, BCnPermissionLevel> aCustomPermissionLevelResolver) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(aProtocolBaseConditionId);
		permissionLevel = validateProtocolBaseConditionAccess(aSessionUser, protocolBaseConditionEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolCarModelSetType != null) {
			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
			if (!BCsObjectUtils.objectsEqual(aProtocolCarModelSetType, protocolTypeEO.getCarModelSetType())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aCarModelSetExists) {
			if (protocolBaseConditionEO.getCarModelSet() == null) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aScoringGroupExists != null) {
			if (aScoringGroupExists == (protocolBaseConditionEO.getScoringGroupProtocolBaseCondition() == null)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aIsReleasedState != null) {
			if (aIsReleasedState != protocolBaseConditionEO.getState().isReleased()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aProtocolBaseConditionStateCollection != null) {
			if (!aProtocolBaseConditionStateCollection.contains(protocolBaseConditionEO.getState())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aTestReference) {
			boolean referenced = getDaoManager().getProtocolDAO().resolveIsProtocolBaseConditionReferenced(aProtocolBaseConditionId);
			if (referenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCustomPermissionLevelResolver != null) {
			BCnPermissionLevel customPermissionLevel = aCustomPermissionLevelResolver.apply(protocolBaseConditionEO);
			if (!BCnPermissionLevel.ENABLED.equals(customPermissionLevel)) {
				return aWriteableAccess ? BCnPermissionLevel.DISABLED : customPermissionLevel;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aProtocolBaseConditionId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aProtocolBaseConditionId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				false,
				false,
				true,
				aProtocolBaseConditionEO -> aProtocolBaseConditionEO.getPreviousProtocolBaseCondition() == null
						? BCnPermissionLevel.ENABLED
						: BCnPermissionLevel.DISABLED);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				false,
				null,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				false,
				null,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				false,
				false,
				true,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionDefaultDiscountTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionPromoCodesFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionLeaserListFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionTcoFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionCcbFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolBaseConditionFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId,
			Boolean aScoringGroupExists,
			Boolean aIsReleasedState,
			boolean aTestReference,
			Function<BCcProtocolBaseConditionEO, BCnPermissionLevel> aCustomPermissionLevelResolver) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolBaseConditionId != null) {
			permissionLevel = resolveProtocolBaseConditionPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_BASE_DATA,
					aProtocolBaseConditionId,
					null,
					false,
					aScoringGroupExists,
					aIsReleasedState,
					null,
					aTestReference,
					true,
					aCustomPermissionLevelResolver);
		}
		else {
			permissionLevel = resolveProtocolBaseConditionCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionScoringLevelFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionScoringFieldsPermissionLevel(aSessionUser, aProtocolBaseConditionId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseConditionScoringGroupNameFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {
		return resolveProtocolBaseConditionScoringFieldsPermissionLevel(aSessionUser, aProtocolBaseConditionId);
	}

	private BCnPermissionLevel resolveProtocolBaseConditionScoringFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (aProtocolBaseConditionId != null) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(protocolBaseConditionEO.getMarketMandantId());

			if (!systemConfigurationEO.isScoringToolSupported()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = resolveProtocolBaseConditionSecurityCondition(
					aSessionUser, false);

			List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
					marketMandantSecurityCondition.getMarketMandantCondition(),
					null,
					null,
					null,
					null,
					true);

			if (systemConfigurationList.isEmpty()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionFieldsPermissionLevel(
				aSessionUser,
				aProtocolBaseConditionId,
				null,
				null,
				false,
				null);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolBaseConditionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	/* Protocol mass operation */

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationListPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION_LIST,
				aProtocolBaseConditionId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationListPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_OPERATION_LIST,
				aProtocolBaseConditionId);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolMassOperationListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolBaseConditionId != null) {
			permissionLevel = resolveProtocolBaseConditionPermissionLevel(
					aSessionUser,
					aSecurityAction,
					aProtocolBaseConditionId,
					BCnProtocolCarModelSetType.STANDARD,
					true,
					null,
					true,
					null,
					false,
					false,
					null);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return BCnPermissionLevel.HIDDEN;
			}

		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_OPERATION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION),
				null,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationDataImportTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_MASS_CREATION_DATA_IMPORT_TEMPLATE,
				null,
				aProtocolBaseConditionId,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationDataImportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.IMPORT_PROTOCOL_MASS_CREATION_DATA,
				null,
				aProtocolBaseConditionId,
				false,
				true);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationForCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Function<BCcDataId, Boolean> aAllCustomerMandatoryFieldsFilledResolver) {

		if (aCustomerId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		BCcMarketEO marketEO = customerEO.getMarket();
		if (!marketEO.isMultiMandantProtocolCreationSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveProtocolCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_CREATION_FOR_CUSTOMER,
				aCustomerId,
				aAllCustomerMandatoryFieldsFilledResolver);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationForCustomerDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolMassOperationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperation(aProtocolMassOperationId);
		BCnProtocolMassOperationType operationType = protocolMassOperationEO.getOperationType();
		if (!BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolMassOperationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperation(aProtocolMassOperationId);
		BCnProtocolMassOperationType operationType = protocolMassOperationEO.getOperationType();
		if (!BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolMassCreationPermissionLevelSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	private BCnPermissionLevel resolveProtocolMassCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			Boolean aInProcessMassOperationExists,
			boolean aWritableAccess) {

		if (aProtocolMassOperationId == null && aProtocolBaseConditionId == null) {
			throw new IllegalArgumentException("Protocol mass operation id or base condition id is required");
		}

		if (aProtocolBaseConditionId != null) {
			Set<BCnProtocolBaseConditionState> protocolBaseConditionStateSet = null;
			if (Boolean.FALSE.equals(aInProcessMassOperationExists)) {
				protocolBaseConditionStateSet = Set.of(BCnProtocolBaseConditionState.RELEASED, BCnProtocolBaseConditionState.ACTIVE);
			}

			BCnPermissionLevel permissionLevel = resolveProtocolBaseConditionPermissionLevel(
					aSessionUser,
					aSecurityAction,
					aProtocolBaseConditionId,
					BCnProtocolCarModelSetType.STANDARD,
					true,
					null,
					true,
					protocolBaseConditionStateSet,
					false,
					aWritableAccess,
					null);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return BCnPermissionLevel.HIDDEN;
			}

			if (aInProcessMassOperationExists != null) {
				BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
				BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.findProtocolMassOperationInOpenState(
						aProtocolBaseConditionId,
						BCnProtocolMassOperationType.PROTOCOL_CREATION);
				if (aInProcessMassOperationExists == (protocolMassOperationEO == null)) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		if (aProtocolMassOperationId != null) {
			Set<BCnProtocolMassOperationState> protocolMassOperationStateSet = null;
			if (Boolean.TRUE.equals(aInProcessMassOperationExists)) {
				protocolMassOperationStateSet = Set.of(BCnProtocolMassOperationState.EXECUTED, BCnProtocolMassOperationState.CANCELLED);
			}

			BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
					aSessionUser,
					aSecurityAction,
					aProtocolMassOperationId,
					Set.of(BCnProtocolMassOperationType.PROTOCOL_CREATION, BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER),
					protocolMassOperationStateSet,
					null,
					false,
					aWritableAccess);
			return permissionLevel;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CALCULATE_PROTOCOL_MASS_CREATION_DATA_CONSISTENCY_STATE,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_CREATION, BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassCreationExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_CREATION,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_CREATION, BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER),
				Set.of(BCnProtocolMassOperationState.IN_EXECUTION),
				null,
				true,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL_MASS_OPERATION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationRejectingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.REJECT_PROTOCOL_MASS_OPERATION,
				aProtocolMassOperationId,
				null,
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		if (aProtocolMassOperationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperation(aProtocolMassOperationId);
		BCnProtocolMassOperationType operationType = protocolMassOperationEO.getOperationType();

		Collection<BCnProtocolMassOperationState> operationStateCollection;
		if (BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(operationType)
				|| BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			operationStateCollection = Set.of(BCnProtocolMassOperationState.IN_PROCESS);
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(operationType)
				|| BCnProtocolMassOperationType.ADD_LEASERS.equals(operationType)
				|| BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(operationType)) {
			operationStateCollection = Set.of(BCnProtocolMassOperationState.READY_FOR_EXECUTION);
		}
		else {
			throw new IllegalStateException("Unsupported protocol mass operation type [" + operationType + "]");
		}

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATION,
				aProtocolMassOperationId,
				null,
				operationStateCollection,
				false,
				true,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationsExecutionPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			boolean aIncludeProcessRunningState) {
		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				aIncludeProcessRunningState ? false : null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.UNMARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
				Set.of(BCnProtocolMassOperationState.READY_FOR_EXECUTION),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScheduledProtocolMassOperationExecutionCancellingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CANCEL_SCHEDULED_PROTOCOL_MASS_OPERATION_EXECUTION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
				Set.of(BCnProtocolMassOperationState.SCHEDULED_EXECUTION),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationsUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.UPDATE_PROTOCOL_MASS_OPERATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCreationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId, BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_CREATION_DESCRIPTOR_LIST,
				aProtocolMassOperationId,
				aProtocolBaseConditionId,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCreationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_CREATION_DESCRIPTOR_LIST,
				aProtocolMassOperationId,
				aProtocolBaseConditionId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassOperationDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_MASS_OPERATION_DOCUMENT,
				aProtocolMassOperationId,
				null,
				null,
				null,
				false,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolOperationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolBaseConditionId == null && aProtocolMassOperationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aProtocolMassOperationId != null) {
			permissionLevel = resolveProtocolMassOperationPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.VIEW_PROTOCOL_OPERATION_DESCRIPTOR_LIST,
					aProtocolMassOperationId,
					null,
					null,
					null,
					false,
					false);
		}
		else {
			permissionLevel = resolveProtocolBaseConditionPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.VIEW_PROTOCOL_CREATION_DESCRIPTOR_LIST,
					aProtocolBaseConditionId,
					null,
					false,
					null,
					true,
					null,
					false,
					false,
					null);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolOperationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_OPERATION_DESCRIPTOR_LIST,
				aProtocolMassOperationId,
				null,
				null,
				null,
				false,
				false);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolMassOperationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolMassOperationId,
			Collection<BCnProtocolMassOperationType> aOperationTypeCollection,
			Collection<BCnProtocolMassOperationState> aOperationStateCollection,
			Boolean aIsProcessRunning,
			boolean aCheckMassOperationExecutionUserRole,
			boolean aWritableAccess) {

		if (aProtocolMassOperationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperation(aProtocolMassOperationId);
		permissionLevel = validateProtocolMassOperationAccess(aSessionUser, protocolMassOperationEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aOperationTypeCollection != null) {
			if (!aOperationTypeCollection.contains(protocolMassOperationEO.getOperationType())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		if (aOperationStateCollection != null) {
			if (!aOperationStateCollection.contains(protocolMassOperationEO.getOperationState())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolMassOperationEO.getProtocolBaseCondition();
		if (aWritableAccess && protocolBaseConditionEO != null && protocolMassOperationEO.getOperationState().isOpen()
				&& !BCnProtocolBaseConditionState.RELEASED.equals(protocolBaseConditionEO.getState())
				&& !BCnProtocolBaseConditionState.ACTIVE.equals(protocolBaseConditionEO.getState())) {

			return BCnPermissionLevel.DISABLED;
		}

		if (aIsProcessRunning != null) {
			BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = protocolCoreService.resolveProtocolMassOperationProcessInfo(
					aProtocolMassOperationId);
			if (!aIsProcessRunning.equals(protocolMassOperationProcessInfo.isProcessRunning())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCheckMassOperationExecutionUserRole) {

			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
			BCnProtocolMassOperationType operationType = protocolMassOperationEO.getOperationType();
			if (!BCnUserRoleGroup.ADMIN.equals(currentUserRole.getUserRoleGroup())) {

				if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
							protocolMassOperationEO.getProtocolMassOperationId(),
							LockMode.NONE);

					boolean isProtocolManagerUserRole = resolveIsValidProtocolResponsibleUserGroup(
							aSessionUser,
							null,
							customerProtocolMassCreationEO.getCustomer().getCustomerId(),
							BCnProtocolResponsibleUserGroup.MANAGER);
					if (!isProtocolManagerUserRole) {
						return BCnPermissionLevel.DISABLED;
					}

				}
				else if (!BCnUserRole.NATIONAL_FA_POA.equals(currentUserRole)) {
					return BCnPermissionLevel.DISABLED;
				}

			}
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolOperationDescriptorSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);

		return generalMarketMandantSecurityCondition;
	}

	/* Protocol Mass Modification */

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolBaseConditionId == null) {
			permissionLevel = resolveBasicPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_MODIFICATION);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
			if (aSessionUser.isCurrentMarketInternational()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}
		else {
			permissionLevel = resolveProtocolBaseConditionPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_MODIFICATION,
					aProtocolBaseConditionId,
					BCnProtocolCarModelSetType.STANDARD,
					true,
					null,
					null,
					Set.of(
							BCnProtocolBaseConditionState.RELEASED,
							BCnProtocolBaseConditionState.ACTIVE),
					false,
					false,
					null);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationProtocolUpdateValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationFieldsPermissionLevel(
				aSessionUser,
				aProtocolMassOperationId,
				null,
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION));
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationAddLeasersValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationFieldsPermissionLevel(
				aSessionUser,
				aProtocolMassOperationId,
				null,
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION));
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationAddLeasersValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationFieldsPermissionLevel(
				aSessionUser,
				aProtocolMassOperationId,
				null,
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION));
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationAddLeasersLeaserListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationFieldsPermissionLevel(
				aSessionUser,
				aProtocolMassOperationId,
				null,
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION));
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationProtocolValidityUpdateValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationFieldsPermissionLevel(
				aSessionUser,
				aProtocolMassOperationId,
				null,
				Set.of(
						BCnProtocolMassOperationState.INITIALIZATION,
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION));
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolMassModificationFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aOperationStateCollection) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolMassOperationId != null) {
			permissionLevel = resolveProtocolMassOperationPermissionLevel(
					aSessionUser,
					BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_OPERATION,
					aProtocolMassOperationId,
					null,
					aOperationStateCollection,
					null,
					false,
					true);
		}
		else if (aProtocolBaseConditionId != null) {
			permissionLevel = resolveProtocolMassModificationCreationPermissionLevel(aSessionUser, aProtocolBaseConditionId);
		}
		else {
			throw new IllegalArgumentException("Neither protocolMassOperation nor protocolBaseCondition is specified!");
		}

		/* HPTASK simon.kohout 31.05.2024 17:45 in ready for execution there might be more strict rules  */

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationInternalCommentViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationInternalCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationDataConsistencyStateCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CALCULATE_PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(
						BCnProtocolMassOperationState.IN_PROCESS,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION),
				null,
				false,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_MODIFICATION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(BCnProtocolMassOperationState.IN_EXECUTION),
				null,
				false,
				true);
		return permissionLevel;
	}

	/* Protocol Modification Descriptor */

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorSelectionModification(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorsCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorsDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL_MODIFICATION_DESCRIPTORS,
				aProtocolMassOperationId,
				Set.of(
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE,
						BCnProtocolMassOperationType.ADD_LEASERS),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);

		return permissionLevel;
	}

	/* Protocol Mass Modification Car Model */

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				aProtocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				Set.of(BCnProtocolMassOperationState.IN_PROCESS),
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelUpdateRuleModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_UPDATE_RULE,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_BASIS_TYPE,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				(aProtocolMassModificationCarModelEO, aProtocolMassModificationCarModelTransactionEO) -> {

					BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule = aProtocolMassModificationCarModelTransactionEO != null
							? aProtocolMassModificationCarModelTransactionEO.getCarModelUpdateRule()
							: aProtocolMassModificationCarModelEO.getCarModelUpdateRule();

					if (BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(carModelUpdateRule)
							|| BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(carModelUpdateRule)) {
						return BCnPermissionLevel.DISABLED;
					}

					return BCnPermissionLevel.ENABLED;
				});
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				(aProtocolMassModificationCarModelEO, aProtocolMassModificationCarModelTransactionEO) -> {

					BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelTransactionEO != null
							? aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType()
							: aProtocolMassModificationCarModelEO.getDiscountBasisType();

					return discountBasisType == null || BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(discountBasisType)
							? BCnPermissionLevel.DISABLED
							: BCnPermissionLevel.ENABLED;
				});
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		/* HPTASK simon.kohout 27.09.2024 16:35 share code for "reference data" permissions */
		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_DATA,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				(aProtocolMassModificationCarModelEO, aProtocolMassModificationCarModelTransactionEO) -> {

					BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelTransactionEO != null
							? aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType()
							: aProtocolMassModificationCarModelEO.getDiscountBasisType();

					return BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(discountBasisType)
							? BCnPermissionLevel.ENABLED
							: BCnPermissionLevel.DISABLED;
				});
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		/* HPTASK simon.kohout 27.09.2024 16:35 share code for "reference data" permissions */
		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_DATA,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				(aProtocolMassModificationCarModelEO, aProtocolMassModificationCarModelTransactionEO) -> {

					BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelTransactionEO != null
							? aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType()
							: aProtocolMassModificationCarModelEO.getDiscountBasisType();

					return BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(discountBasisType)
							? BCnPermissionLevel.ENABLED
							: BCnPermissionLevel.DISABLED;
				});
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		/* HPTASK simon.kohout 27.09.2024 16:35 share code for "reference data" permissions */
		BCnPermissionLevel permissionLevel = resolveProtocolMassModificationCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_LIST,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				(aProtocolMassModificationCarModelEO, aProtocolMassModificationCarModelTransactionEO) -> {

					BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelTransactionEO != null
							? aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType()
							: aProtocolMassModificationCarModelEO.getDiscountBasisType();

					return BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(discountBasisType)
							? BCnPermissionLevel.ENABLED
							: BCnPermissionLevel.DISABLED;
				});
		return permissionLevel;

	}

	private BCnPermissionLevel resolveProtocolMassModificationCarModelPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId,
			BiFunction<BCcProtocolMassModificationCarModelEO, BCcProtocolMassModificationCarModelTransactionEO, BCnPermissionLevel> aModifiedValuePermissionResolver) {

		if (aProtocolMassModificationCarModelId == null) {
			throw new IllegalArgumentException("Protocol mass modification car model id cannot be null!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = protocolDAO.getProtocolMassModificationCarModel(
				aProtocolMassModificationCarModelId,
				LockMode.NONE);
		BCcDataId protocolMassOperationId = protocolMassModificationCarModelEO.getProtocolMassOperation().getProtocolMassOperationId();

		BCcProtocolMassModificationCarModelTransactionEO protocolMassModificationCarModelTransactionEO;
		if (aTransactionId != null) {
			protocolMassModificationCarModelTransactionEO = protocolDAO.findProtocolMassModificationCarModelTransaction(
					protocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
					aTransactionId);
		}
		else {
			protocolMassModificationCarModelTransactionEO = null;
		}

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		permissionLevel = resolveProtocolMassModificationCarModelModificationPermissionLevel(
				aSessionUser,
				protocolMassOperationId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aModifiedValuePermissionResolver != null) {
			permissionLevel = aModifiedValuePermissionResolver.apply(
					protocolMassModificationCarModelEO,
					protocolMassModificationCarModelTransactionEO);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId,
			BCcDataId aProtocolMassOperationId) {

		BCcDataId protocolMassOperationId = aProtocolMassOperationId;
		if (aProtocolModificationDescriptorId != null) {
			BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = resolveProtocolModificationDescriptor(
					aProtocolModificationDescriptorId);
			protocolMassOperationId = protocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId();
		}

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST,
				protocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolModificationDescriptorCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId) {

		BCcDataId protocolMassOperationId = null;
		if (aProtocolModificationDescriptorId != null) {
			BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = resolveProtocolModificationDescriptor(
					aProtocolModificationDescriptorId);
			protocolMassOperationId = protocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId();
		}

		BCnPermissionLevel permissionLevel = resolveProtocolMassOperationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST,
				protocolMassOperationId,
				Set.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	/* Scoring Kpi Value */

	@Override
	public BCnPermissionLevel resolveScoringKpiValueListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE_LIST);
	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueListExportPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_SCORING_KPI_VALUE_LIST);
	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringKpiValueId) {

		BCnPermissionLevel permissionLevel = resolveScoringKpiValuePermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE,
				aScoringKpiValueId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueCreationPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_SCORING_KPI_VALUE);
	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringKpiValueId) {

		BCnPermissionLevel permissionLevel = resolveScoringKpiValuePermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_SCORING_KPI_VALUE,
				aScoringKpiValueId,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringKpiValueId) {

		BCnPermissionLevel permissionLevel = resolveScoringKpiValuePermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_SCORING_KPI_VALUE,
				aScoringKpiValueId,
				true);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveScoringKpiValuePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aScoringGroupId,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aProtocolSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringKpiValueEO scoringKpiValueEO = resolveScoringKpiValue(aScoringGroupId);
		permissionLevel = validateScoringKpiValueAccess(aSessionUser, scoringKpiValueEO, aWritableAccess);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveScoringKpiValueMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringKpiValueId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aScoringKpiValueId);
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveScoringKpiValueSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				aWriteableAccess);
		return generalMarketSecurityCondition;
	}



	/* Scoring group */

	@Override
	public BCnPermissionLevel resolveScoringGroupListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_SCORING_GROUP_LIST);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupListExportPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_LIST);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_GROUP,
				aScoringGroupId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupCreationPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_SCORING_GROUP);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_SCORING_GROUP,
				aScoringGroupId,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isReferenced = getDaoManager().getProtocolDAO().resolveIsScoringGroupReferenced(aScoringGroupId);
		if (isReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_GROUP_BASE_DATA,
				aScoringGroupId,
				false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveScoringGroupBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_BASE_DATA,
				aScoringGroupId,
				true);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveScoringGroupStateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_STATE,
				aScoringGroupId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupsUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.UPDATE_SCORING_GROUPS);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupHistoryDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_GROUP_HISTORY_DATA,
				aScoringGroupId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aScoringGroupId);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aScoringGroupId);
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		return resolveScoringGroupBaseFieldsPermissionLevel(
				aSessionUser,
				aScoringGroupId,
				Set.of(BCnScoringGroupState.IN_PROCESS, BCnScoringGroupState.RELEASED));
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		return resolveScoringGroupBaseFieldsPermissionLevel(
				aSessionUser,
				aScoringGroupId,
				Set.of(BCnScoringGroupState.IN_PROCESS, BCnScoringGroupState.RELEASED, BCnScoringGroupState.ACTIVE));
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		return resolveScoringGroupBaseFieldsPermissionLevel(
				aSessionUser,
				aScoringGroupId,
				Set.of(BCnScoringGroupState.IN_PROCESS, BCnScoringGroupState.RELEASED));
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		return resolveScoringGroupBaseFieldsPermissionLevel(
				aSessionUser,
				aScoringGroupId,
				Set.of(BCnScoringGroupState.IN_PROCESS));
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupIsAutomaticScoringAllowedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {
		return resolveScoringGroupBaseFieldsPermissionLevel(
				aSessionUser,
				aScoringGroupId,
				Set.of(BCnScoringGroupState.IN_PROCESS));
	}

	private BCnPermissionLevel resolveScoringGroupBaseFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId,
			Set<BCnScoringGroupState> aValidScoringGroupStateSet) {

		BCnPermissionLevel permissionLevel;
		if (aScoringGroupId != null) {
			permissionLevel = resolveScoringGroupBaseDataModificationPermissionLevel(aSessionUser, aScoringGroupId);
		}
		else {
			permissionLevel = resolveScoringGroupCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aValidScoringGroupStateSet != null && !aValidScoringGroupStateSet.isEmpty()) {

			BCnScoringGroupState scoringGroupState;
			if (aScoringGroupId == null) {
				scoringGroupState = BCnScoringGroupState.IN_PROCESS;
			}
			else {
				BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
				scoringGroupState = scoringGroupEO.getState();
			}

			if (!aValidScoringGroupStateSet.contains(scoringGroupState)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_GROUP_CAR_MODEL_LIST,
				aScoringGroupId,
				false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveScoringGroupCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveScoringGroupPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_CAR_MODEL_LIST,
				aScoringGroupId,
				false);
		return permissionLevel;

	}

	private BCnPermissionLevel resolveScoringGroupPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aScoringGroupId,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aProtocolSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
		permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, aWritableAccess);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveScoringGroupSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	/* Scoring group change request */

	@Override
	public BCnPermissionLevel resolveScoringGroupChangeRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_SCORING_GROUP_CHANGE_REQUEST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = resolveScoringGroupChangeRequest(aScoringGroupChangeRequestId);
		permissionLevel = validateScoringGroupChangeRequestAccess(aSessionUser, scoringGroupChangeRequestEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupChangeRequestEO.getScoringGroup();
		if (!BCnScoringGroupState.ACTIVE.equals(scoringGroupEO.getState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupChangeRequestCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_SCORING_GROUP_CHANGE_REQUEST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
		permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!BCnScoringGroupState.ACTIVE.equals(scoringGroupEO.getState())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcScoringGroupChangeRequestEO> scoringGroupChangeRequestList = protocolDAO.getScoringGroupChangeRequestList(
				aScoringGroupId,
				Set.of(BCnScoringGroupChangeRequestState.IN_PROCESS));
		if (!scoringGroupChangeRequestList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCcDataId> protocolTypeIdSet = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(e -> e.getProtocolType().getProtocolTypeId())
				.collect(Collectors.toSet());

		Date tomorrowDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				null,
				protocolTypeIdSet,
				BCcDateRange.of(tomorrowDate, null),
				null,
				null);

		if (!scoringGroupProtocolBaseConditionList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupChangeRequestExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXECUTE_SCORING_GROUP_CHANGE_REQUEST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = resolveScoringGroupChangeRequest(aScoringGroupChangeRequestId);
		permissionLevel = validateScoringGroupChangeRequestAccess(aSessionUser, scoringGroupChangeRequestEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupChangeRequestEO.getScoringGroup();
		if (!BCnScoringGroupState.ACTIVE.equals(scoringGroupEO.getState())) {
			return BCnPermissionLevel.DISABLED;
		}

		Set<BCcDataId> protocolTypeIdSet = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(e -> e.getProtocolType().getProtocolTypeId())
				.collect(Collectors.toSet());

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date tomorrowDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = protocolDAO.getScoringGroupProtocolBaseConditionList(
				null,
				protocolTypeIdSet,
				BCcDateRange.of(tomorrowDate, null),
				null,
				null);

		if (!scoringGroupProtocolBaseConditionList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Collection<BCcScoringGroupChangeRequestCarModelEO> scoringGroupChangeRequestCarModelCollection = scoringGroupChangeRequestEO.getScoringGroupChangeRequestCarModelCollection();
		if (scoringGroupChangeRequestCarModelCollection.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupChangeRequestCancellationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CANCEL_SCORING_GROUP_CHANGE_REQUEST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = resolveScoringGroupChangeRequest(aScoringGroupChangeRequestId);
		permissionLevel = validateScoringGroupChangeRequestAccess(aSessionUser, scoringGroupChangeRequestEO, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveScoringGroupChangeRequestCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_DISCOUNT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = resolveScoringGroupChangeRequest(aScoringGroupChangeRequestId);

		permissionLevel = validateScoringGroupChangeRequestAccess(aSessionUser, scoringGroupChangeRequestEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean partOfNewCarModelSet = scoringGroupChangeRequestEO.getCarModelSet().getCarModelSetItemCollection().stream()
				.anyMatch(item -> item.getCarModel().getCarModelId().equals(aCarModelId));

		if (!partOfNewCarModelSet) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolAuthorizationType aProtocolAuthorizationType) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_DATA,
				aProtocolAuthorizationId,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationDataImportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.IMPORT_PROTOCOL_AUTHORIZATION_DATA,
				aProtocolAuthorizationId,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {
		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST,
				aProtocolAuthorizationId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {
		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST,
				aProtocolAuthorizationId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationRestrictionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION,
				aProtocolAuthorizationRestrictionId,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationRestrictionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_AUTHORIZATION_RESTRICTION,
				aProtocolAuthorizationRestrictionId,
				null,
				null,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarModelCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {

		return resolveProtocolAuthorizationRestrictionFieldsPermissionLevel(
				aSessionUser,
				aProtocolAuthorizationRestrictionId,
				BCnProtocolBehavior.STANDARD);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarModelNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {

		return resolveProtocolAuthorizationRestrictionFieldsPermissionLevel(
				aSessionUser,
				aProtocolAuthorizationRestrictionId,
				BCnProtocolBehavior.STANDARD);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarLineNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {

		return resolveProtocolAuthorizationRestrictionFieldsPermissionLevel(aSessionUser, aProtocolAuthorizationRestrictionId, null);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarUtilizationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {

		return resolveProtocolAuthorizationRestrictionFieldsPermissionLevel(
				aSessionUser,
				aProtocolAuthorizationRestrictionId,
				BCnProtocolBehavior.TENDER);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionHistoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationRestrictionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST,
				aProtocolAuthorizationRestrictionId,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationRestrictionHistoryListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId) {
		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationRestrictionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST,
				aProtocolAuthorizationRestrictionId,
				true,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationInconsistencyListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationInconsistencyListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolAuthorizationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolAuthorizationId,
			boolean aWriteableAccess) {

		if (aProtocolAuthorizationId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolAuthorizationEO protocolAuthorizationEO = resolveProtocolAuthorization(aProtocolAuthorizationId);
		permissionLevel = validateProtocolAuthorizationAccess(aSessionUser, protocolAuthorizationEO, aWriteableAccess);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolAuthorizationRestrictionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolAuthorizationRestrictionId,
			Boolean aProtocolAuthorizationRestrictionExists,
			BCnProtocolBehavior aProtocolBehavior,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolCoreService.BCiProtocolAuthorizationRestrictionDataId protocolAuthorizationRestrictionDataId = protocolCoreService.decodeProtocolAuthorizationRestrictionDataId(
				aProtocolAuthorizationRestrictionId);

		if (aProtocolAuthorizationRestrictionExists != null) {
			if (aProtocolAuthorizationRestrictionExists == protocolAuthorizationRestrictionDataId.isCompositeId()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO;
		if (protocolAuthorizationRestrictionDataId.isCompositeId()) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			protocolAuthorizationCarModelEO = protocolDAO.getProtocolAuthorizationCarModel(
					protocolAuthorizationRestrictionDataId.getProtocolAuthorizationCarModelId(),
					LockMode.NONE);
		}
		else {
			BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = resolveProtocolAuthorizationRestriction(
					aProtocolAuthorizationRestrictionId);
			protocolAuthorizationCarModelEO = protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();
		}

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();

		if (aProtocolBehavior != null) {
			if (!BCsObjectUtils.objectsEqual(protocolAuthorizationEO.getProtocolBehavior(), aProtocolBehavior)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		permissionLevel = validateProtocolAuthorizationAccess(
				aSessionUser,
				protocolAuthorizationEO,
				aWriteableAccess);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolAuthorizationRestrictionFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCnProtocolBehavior aProtocolBehavior) {

		BCnPermissionLevel permissionLevel = resolveProtocolAuthorizationRestrictionPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION,
				aProtocolAuthorizationRestrictionId,
				null,
				aProtocolBehavior,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aProtocolAuthorizationId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolAuthorizationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId) {

		if (aSessionUser.getCurrentMandantId() != null) {
			return BCnPermissionLevel.DISABLED;
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolAuthorizationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveProtocolListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		return resolveProtocolListPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_LIST, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		return resolveProtocolListPermissionLevel(aSessionUser, BCnProtocolSecurityAction.EXPORT_PROTOCOL_LIST, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveRecentlyChangedProtocolListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_RECENTLY_CHANGED_PROTOCOL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		return resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL,
				aProtocolId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Function<BCcDataId, Boolean> aAllCustomerMandatoryFieldsFilledResolver) {

		return resolveProtocolCreationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL,
				aCustomerId,
				aAllCustomerMandatoryFieldsFilledResolver);
	}

	private BCnPermissionLevel resolveProtocolCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aCustomerId,
			Function<BCcDataId, Boolean> aAllCustomerMandatoryFieldsFilledResolver) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aProtocolSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			if (customerEO.getMasterCustomer() != null) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			Boolean allCustomerMandatoryFieldsFilled =
					aAllCustomerMandatoryFieldsFilledResolver == null || aAllCustomerMandatoryFieldsFilledResolver.apply(aCustomerId);
			if (!Boolean.TRUE.equals(allCustomerMandatoryFieldsFilled)) {
				return BCnPermissionLevel.DISABLED;
			}
			if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
				boolean customerSalesAreaExists = customerEO.getCustomerSalesAreaCollection().stream()
						.anyMatch(e -> e.getFinalSalesArea() != null);
				if (!customerSalesAreaExists) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL,
				aProtocolId,
				true,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);

		boolean isProtocolExported = BCsCommonDaoUtils.isDataExported(protocolEO.getExternalProtocolCollection());
		if (isProtocolExported) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolId,
				null,
				null,
				null,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				null);

		if (!protocolRequestList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		if (!protocolEO.getProfitabilityStudyCollection().isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();
		List<BCcFinancialApprovalEO> financialApprovalList = financeDAO.getFinancialApprovalList(
				null,
				protocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null);
		if (!financialApprovalList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		/* HPTASK simon.kohout 01.07.2024 10:43 check if mass operation exist */

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_DATA,
				aProtocolId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBaseDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_DATA,
				aProtocolId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_STATE,
				aProtocolId,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		permissionLevel = resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				null,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());

		return permissionLevel;
	}

	private BCcProtocolStateAndResponsibleUserGroups[] resolveProtocolSupportedStateForBaseDataModification() {
		BCcProtocolStateAndResponsibleUserGroups[] supportedStates = BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
				BCnProtocolState.CREATING,
				BCnProtocolState.IN_PROCESS,
				BCnProtocolState.WAITING_FOR_FINANCE,
				BCnProtocolState.APPROVED_BY_FINANCE,
				BCnProtocolState.DENIED_BY_FINANCE);
		return supportedStates;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPhoneFieldPermissionLevel(BCiSessionUser aSessionUser) {
		return BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveMainCustomerPersonNamePermissionLevel(BCiSessionUser aSessionUser) {
		return BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveGeneralMarketFieldPermissionLevel(aSessionUser, aProtocolId);
		return BCnPermissionLevel.ENABLED.equals(permissionLevel) ? BCnPermissionLevel.DISABLED : permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aProtocolId);
	}

	@Override
	public BCnPermissionLevel resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {

		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolId != null) {

			List<BCcProtocolRequestEO> protocolRequestList = getDaoManager().getProtocolDAO().getProtocolRequestList(
					null,
					aProtocolId,
					null,
					null,
					null,
					null,
					BCnProtocolRequestState.getOpenStateSet(),
					null,
					null,
					null,
					null
			);

			if (!protocolRequestList.isEmpty()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				BCcProtocolStateAndResponsibleUserGroups.create(BCnProtocolState.CREATING));
	}

	@Override
	public BCnPermissionLevel resolveProtocolPromoCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolPromoCodeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolStateFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolResponsibleUserGroupFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolFinancingTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {

		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolTcoCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {

		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolCcbCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolIsSentToCustomerFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolIsSignedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	@Override
	public BCnPermissionLevel resolveProtocolInternalCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolIsConfidentialFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentConfidentialDataAccessible()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolBenefitListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId) {
		return resolveProtocolBaseFieldsPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				false,
				true,
				resolveProtocolSupportedStateForBaseDataModification());
	}

	/**
	 * Resolves general permission level for any protocol field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @param aCustomerId The identifier of the customer
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @param aVisibleForDealerUsers Indicates whether a dealer user can see the field
	 * @param aValidProtocolStates Array of valid protocol states including valid
	 * 		user groups
	 * @return the general permission level for modification of any protocol field
	 */
	private BCnPermissionLevel resolveProtocolBaseFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId,
			boolean aOnlyResponsibleUsers,
			boolean aVisibleForDealerUsers,
			BCcProtocolStateAndResponsibleUserGroups... aValidProtocolStates) {

		if (!aVisibleForDealerUsers) {
			BCnUserRoleGroup userRoleGroup = aSessionUser.getCurrentUserRole().getUserRoleGroup();
			if (BCnUserRoleGroup.DEALER.equals(userRoleGroup)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel;
		if (aProtocolId != null) {
			permissionLevel = resolveProtocolBaseDataModificationPermissionLevel(aSessionUser, aProtocolId);
		}
		else if (aCustomerId != null) {
			permissionLevel = resolveProtocolCreationPermissionLevel(aSessionUser, aCustomerId, null);
		}
		else {
			throw new IllegalArgumentException("Neither protocol nor customer is specified!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return resolveProtocolStateAndResponsibilityPermissionLevel(
				aSessionUser,
				aProtocolId,
				aCustomerId,
				aOnlyResponsibleUsers,
				aValidProtocolStates);
	}

	@Override
	public BCnPermissionLevel resolveProtocolCommentFieldViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolAccountingFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolFinancingTypeFieldViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolPaymentTermFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarCountFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	/* Protocol discount data */

	@Override
	public BCnPermissionLevel resolveExternalSystemProtocolDataExportSchedulingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT,
				aProtocolId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemProtocolDataExportBulkSchedulingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.BULK_SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT);
	}

	@Override
	public BCnPermissionLevel resolveOverlappingProtocolsFixingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.FIX_OVERLAPPING_PROTOCOLS);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelOverlappingReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_CAR_MODEL_OVERLAPPING_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveInvalidProtocolCarModelFixingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.FIX_INVALID_PROTOCOL_CAR_MODELS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolDiscountDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_DISCOUNT_DATA,
				aProtocolId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolDiscountDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_DISCOUNT_DATA,
				aProtocolId,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);

		if (BCnProtocolState.CREATING.equals(protocolEO.getProtocolState())
				|| BCnProtocolState.IN_PROCESS.equals(protocolEO.getProtocolState())
				|| BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolEO.getProtocolState())
				|| BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolEO.getProtocolState())
				|| BCnProtocolState.DENIED_BY_FINANCE.equals(protocolEO.getProtocolState())) {

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
					null,
					aProtocolId,
					null,
					null,
					null,
					null,
					BCnProtocolRequestState.getOpenStateSet(),
					null,
					null,
					null,
					null);
			if (!protocolRequestList.isEmpty()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelValidityFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		/*
		PSAFSI-1999 (revert of the PSAFSI-1833)
		BCnUserRoleGroup currentUserRoleGroup = aSessionUser.getCurrentUserRoleGroup();
		if (BCnUserRoleGroup.DEALER.equals(currentUserRoleGroup)) {
			return BCnPermissionLevel.HIDDEN;
		}
		*/

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_DISCOUNT_DATA,
				aProtocolId,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_COUNT,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DISCOUNT,
				null,
				aProtocolCarModelId,
				aTransactionId,
				true,
				null,
				null,
				null,
				this::resolveProtocolCarModelDiscountModificationPermissionLevel,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolCarModelDiscountModificationPermissionLevel(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO) {
		BCcProtocolEO protocolEO;
		Integer carCount;
		if (aProtocolCarModelTransactionEO != null) {
			protocolEO = aProtocolCarModelTransactionEO.getEffectiveProtocol();
			carCount = aProtocolCarModelTransactionEO.getCarCount();
		}
		else if (aProtocolCarModelEO != null) {
			protocolEO = aProtocolCarModelEO.getProtocol();
			carCount = aProtocolCarModelEO.getCarCount();
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}

		if (protocolEO.getProtocolBaseCondition().getProtocolType().isCarCountRequired()) {
			if (carCount == null || carCount <= 0) {
				return BCnPermissionLevel.DISABLED;
			}
			else {
				return BCnPermissionLevel.ENABLED;
			}
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelDiscountTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DISCOUNT_TYPE,
				null,
				aProtocolCarModelId,
				aTransactionId,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelDealerRestMarginModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DEALER_REST_MARGIN,
				null,
				aProtocolCarModelId,
				aTransactionId,
				true,
				null,
				null,
				null,
				this::resolveProtocolCarModelDiscountDependentValueModificationPermissionLevel,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelDealerRestMarginAmountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DEALER_REST_MARGIN_AMOUNT,
				null,
				aProtocolCarModelId,
				aTransactionId,
				true,
				null,
				null,
				null,
				this::resolveProtocolCarModelDiscountDependentValueModificationPermissionLevel,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolCarModelDiscountDependentValueModificationPermissionLevel(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO) {
		BigDecimal discount;
		if (aProtocolCarModelTransactionEO != null) {
			discount = aProtocolCarModelTransactionEO.getDiscount();
		}
		else if (aProtocolCarModelEO != null) {
			discount = aProtocolCarModelEO.getDiscount();
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}

		if (discount == null || BigDecimal.ZERO.compareTo(discount) >= 0) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_MODEL_COMMENT,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelPremiumCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_PREMIUM_COMMENT,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelVersionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA,
				null,
				aProtocolCarModelId,
				null,
				false,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveViewProtocolCarModelVersionList(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_LIST);
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelOptionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA,
				null,
				aProtocolCarModelId,
				null,
				false,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_PROFITABILITY_STUDY_DATA,
				null,
				aProtocolCarModelId,
				null,
				false,
				null,
				null,
				null,
				this::resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(
			BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCcProtocolCarModelEO protocolCarModelEO;
		if (aProtocolCarModelTransactionEO != null) {
			protocolCarModelEO = aProtocolCarModelTransactionEO.getProtocolCarModel();
		}
		else {
			protocolCarModelEO = aProtocolCarModelEO;
		}

		if (protocolCarModelEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL,
				aProtocolId,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		if (!BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType()) && !protocolTypeEO.isImportedCarModelSupported()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelListAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL_LIST,
				aProtocolId,
				null,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();
		if (!BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType()) && !protocolTypeEO.isImportedCarModelSupported()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL,
				null,
				aProtocolCarModelId,
				null,
				false,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_CAR_MODEL,
				aProtocolId,
				null,
				null,
				true,
				null,
				true,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL,
				null,
				aProtocolCarModelId,
				null,
				true,
				BCnCarModelType.CUSTOM,
				true,
				true,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelRemovingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.REMOVE_PROTOCOL_CAR_MODEL,
				null,
				aProtocolCarModelId,
				null,
				true,
				null,
				null,
				null,
				null,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.CREATING,
						BCnProtocolState.IN_PROCESS,
						BCnProtocolState.WAITING_FOR_FINANCE,
						BCnProtocolState.APPROVED_BY_FINANCE,
						BCnProtocolState.DENIED_BY_FINANCE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelInconsistencyFieldPermissionLevel(BCiSessionUser aSessionUser) {
		return BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelCarModelCommentFieldPermissionLevel(BCiSessionUser aSessionUser) {
		return BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCarModelPremiumCommentFieldPermissionLevel(BCiSessionUser aSessionUser) {
		return BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves general permission level for any protocol car model field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolSecurityAction protocol security action
	 * @param aProtocolId the protocol id
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aWriteableAccess the writeable access flag
	 * @param aCarModelType car model type
	 * @param aIsCustomCarModelSupported is custom car model supported
	 * @param aIsCarModelUpdateEnabled is car model updated enabled
	 * @param aCustomPermissionLevelResolver the custom permission level resolver
	 * @param aOnlyResponsibleUsers only responsible users
	 * @param aValidProtocolStates valid protocol states
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveProtocolCarModelFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			boolean aWriteableAccess,
			BCnCarModelType aCarModelType,
			Boolean aIsCustomCarModelSupported,
			Boolean aIsCarModelUpdateEnabled,
			BiFunction<BCcProtocolCarModelTransactionEO, BCcProtocolCarModelEO,
					BCnPermissionLevel> aCustomPermissionLevelResolver,
			boolean aOnlyResponsibleUsers,
			BCcProtocolStateAndResponsibleUserGroups... aValidProtocolStates) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataId protocolId;
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO;
		BCcProtocolCarModelEO protocolCarModelEO;
		BCiCarModelEO carModelEO = null;
		if (aProtocolCarModelId != null) {
			BCiProtocolCoreService.BCiProtocolCarModelDataId protocolCarModelDataId = protocolCoreService.decodeProtocolCarModelDataId(
					aProtocolCarModelId);
			if (protocolCarModelDataId.isCompositeId()) {
				BCcDataId protocolCarModelTransactionId = protocolCarModelDataId.getProtocolCarModelTransactionId();

				protocolCarModelTransactionEO = protocolDAO.getProtocolCarModelTransaction(
						protocolCarModelTransactionId,
						LockMode.NONE);
				protocolCarModelEO = protocolCarModelTransactionEO.getProtocolCarModel();
				protocolId = protocolCarModelTransactionEO.getEffectiveProtocol().getProtocolId();
			}
			else {
				protocolCarModelTransactionEO = aTransactionId != null ? protocolDAO.findProtocolCarModelTransaction(
						protocolCarModelDataId.getProtocolCarModelId(),
						aTransactionId) : null;
				protocolCarModelEO = resolveProtocolCarModel(protocolCarModelDataId.getProtocolCarModelId());
				protocolId = protocolCarModelEO.getProtocol().getProtocolId();
			}
			if (aProtocolId != null && !BCsObjectUtils.objectsEqual(protocolId, aProtocolId)) {
				throw new IllegalArgumentException("Invalid protocol id!");
			}

			if (aTransactionId != null && protocolCarModelTransactionEO != null) {
				if (!BCsObjectUtils.objectsEqual(aTransactionId, protocolCarModelTransactionEO.getTransaction().getTransactionId())) {
					throw new IllegalArgumentException("Invalid transaction id!");
				}
			}

			BCiCarModelIdent carModelIdent = protocolCoreService.resolveRelevantCarModel(protocolCarModelDataId, null);
			carModelEO = carModelDAO.getCarModel(carModelIdent);

			if (aIsCarModelUpdateEnabled != null) {
				if (aIsCarModelUpdateEnabled != carModelEO.isUpdateEnabled()) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}
		else if (aProtocolId != null) {
			protocolCarModelTransactionEO = null;
			protocolCarModelEO = null;
			protocolId = aProtocolId;
		}
		else {
			throw new IllegalArgumentException("Protocol id or protocol car model must not be null!");
		}

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				aProtocolSecurityAction,
				protocolId,
				aWriteableAccess,
				aOnlyResponsibleUsers,
				aValidProtocolStates);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aCustomPermissionLevelResolver != null) {

			BCnPermissionLevel customPermissionLevel = aCustomPermissionLevelResolver.apply(protocolCarModelTransactionEO, protocolCarModelEO);
			if (!BCnPermissionLevel.ENABLED.equals(customPermissionLevel)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		BCcProtocolEO protocolEO = resolveProtocol(protocolId);

		if (aIsCustomCarModelSupported != null) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

			if (aIsCustomCarModelSupported != protocolTypeEO.isCustomCarModelSupported()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCarModelType != null) {
			if (carModelEO == null) {
				throw new IllegalArgumentException("Car model id can not be null!");
			}

			if (!BCsObjectUtils.objectsEqual(aCarModelType, carModelEO.getCarModelType())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolDealerAccessDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		return resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_DEALER_ACCESS_DATA,
				aProtocolId,
				false,
				this::resolveProtocolDealerAccessDataPermissionLevel);
	}

	@Override
	public BCnPermissionLevel resolveProtocolDealerAccessDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		return resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_DEALER_ACCESS_DATA,
				aProtocolId,
				true,
				this::resolveProtocolDealerAccessDataPermissionLevel);
	}

	private BCnPermissionLevel resolveProtocolDealerAccessDataPermissionLevel(BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO) {

		if (BCnUserRole.SUPERVISOR.equals(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.ENABLED;
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		if (BCnProtocolLevel.NATIONAL.equals(protocolTypeEO.getProtocolLevel())
				&& BCnProtocolSalesType.DIRECT.equals(protocolTypeEO.getProtocolSalesType())) {

			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolLeaserDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolLeaserPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_LEASER_DATA,
				aProtocolId,
				true,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolLeaserDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolLeaserPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_LEASER_DATA,
				aProtocolId,
				true,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolLeaserAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolLeaserPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_LEASER,
				aProtocolId,
				false,
				true);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolLeaserPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolId,
			boolean aIgnoreCustomerLeaserWithAlreadyAssignedLeasers,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				aSecurityAction,
				aProtocolId,
				aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		if (customerEO.isLeaser()) {
			if (protocolEO.getProtocolLeaserCollection().isEmpty()) {
				return BCnPermissionLevel.HIDDEN;
			}
			else if (!aIgnoreCustomerLeaserWithAlreadyAssignedLeasers) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolHistoryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_HISTORY_LIST,
				aProtocolId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolHistoryListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_HISTORY_LIST,
				aProtocolId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_LIST);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationCreationPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_SOLICITATION);
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_SOLICITATION,
				aCustomerId,
				aDealerId,
				aProtocolSolicitationId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationCarPoolModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId) {

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationCarPoolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL,
				aProtocolSolicitationId,
				BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType()) ? false : null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationCarPoolCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolSolicitationId) {

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationCarPoolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL_CAR_COUNT,
				aProtocolSolicitationId,
				BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType()) ? false : null,
				BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolSolicitationCarPoolPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aProtocolSolicitationId,
			Boolean aIsCommitted,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				aProtocolSecurityAction,
				null,
				null,
				aProtocolSolicitationId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		if (protocolSolicitationEO.getProtocolBaseCondition() == null && protocolSolicitationEO.getScoringGroup() == null) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aIsCommitted != null) {
			BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
			if (protocolSolicitationTransactionEO.isCarPoolCommitted() != aIsCommitted) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCarPoolType != null && !BCsObjectUtils.objectsEqual(protocolSolicitationEO.getCarPoolType(), aCarPoolType)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationRequestedCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_CAR_COUNT,
				aProtocolSolicitationId,
				aCarModelId,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationRequestedCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_DISCOUNT,
				aProtocolSolicitationId,
				aCarModelId,
				(aProtocolSolicitationCarModelEO, aProtocolSolicitationEO) -> {

					BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction();
					BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();
					if (!protocolSolicitationTransactionEO.isCarModelDataCommitted()) {
						return BCnPermissionLevel.DISABLED;
					}

					if (protocolBaseConditionEO != null && protocolBaseConditionEO.getProtocolType().isCarCountRequired()) {
						if (aProtocolSolicitationCarModelEO == null || aProtocolSolicitationCarModelEO.getRequestedCarCount() == null
								|| aProtocolSolicitationCarModelEO.getRequestedCarCount() <= 0) {
							return BCnPermissionLevel.DISABLED;
						}
						else {
							return BCnPermissionLevel.ENABLED;
						}
					}
					return BCnPermissionLevel.ENABLED;
				});
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationRequestedCarModelPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_COMMENT,
				aProtocolSolicitationId,
				aCarModelId,
				(aProtocolSolicitationCarModelEO, aProtocolBaseConditionCarModelEO) -> aProtocolSolicitationCarModelEO == null
						? BCnPermissionLevel.DISABLED
						: BCnPermissionLevel.ENABLED);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId,
			BiFunction<BCcProtocolSolicitationCarModelEO, BCcProtocolSolicitationEO, BCnPermissionLevel> aPermissionResolver) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				aSecurityAction,
				null,
				null,
				aProtocolSolicitationId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
		if (!protocolSolicitationTransactionEO.isCarPoolCommitted()) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aPermissionResolver != null) {
			BCiDaoManager daoManager = getDaoManager();
			BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

			BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = aCarModelId != null ? protocolDAO.findProtocolSolicitationCarModel(
					aProtocolSolicitationId,
					aCarModelId) : null;

			permissionLevel = aPermissionResolver.apply(protocolSolicitationCarModelEO, protocolSolicitationEO);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationSelectionApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_SELECTION,
				null,
				null,
				aProtocolSolicitationId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
		if (protocolSolicitationTransactionEO.getOriginalProtocolSolicitation() != null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationCarPoolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_POOL,
				aProtocolSolicitationId,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationCarModelApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_MODEL_DATA,
				null,
				null,
				aProtocolSolicitationId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();
		if (protocolSolicitationTransactionEO.isCarModelDataCommitted() || !protocolSolicitationTransactionEO.isCarPoolCommitted()) {
			return BCnPermissionLevel.DISABLED;
		}

		boolean noCarCountChange = protocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
				.allMatch(e -> BCsObjectUtils.objectsEqual(e.getCurrentCarCount(), e.getRequestedCarCount()));
		if (noCarCountChange) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationSubmittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveProtocolSolicitationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SUBMIT_PROTOCOL_SOLICITATION,
				null,
				null,
				aProtocolSolicitationId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = protocolSolicitationEO.getProtocolSolicitationTransaction();

		if (protocolSolicitationEO.getProtocolBaseCondition() == null) {
			return BCnPermissionLevel.DISABLED;
		}

		if (!protocolSolicitationTransactionEO.isCarModelDataCommitted() || !protocolSolicitationTransactionEO.isCarPoolCommitted()) {
			return BCnPermissionLevel.DISABLED;
		}

		boolean noDiscountChange = protocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream().allMatch(e -> BCsCommonUtils.bigDecimalsEqual(
				e.getCurrentDiscount(),
				e.getRequestedDiscount()));
		if (noDiscountChange) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcProtocolSolicitationEO originalProtocolSolicitationEO = protocolSolicitationTransactionEO.getOriginalProtocolSolicitation();
		if (originalProtocolSolicitationEO != null) {
			Map<Triple<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO, Boolean>, BCcProtocolSolicitationCarModelEO> originalCarModelMap = originalProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream()
					.collect(Collectors.toMap(e -> Triple.of(
							e.getCarModel(),
							e.getProtocolBaseConditionCarModel(),
							e.isOtherCarModels()), e -> e));

			boolean solicitationDataChange = protocolSolicitationEO.getProtocolSolicitationCarModelCollection().stream().anyMatch(
					protocolSolicitationCarModelEO -> {
						BCcProtocolSolicitationCarModelEO originalProtocolSolicitationCarModelEO = originalCarModelMap.get(Triple.of(
								protocolSolicitationCarModelEO.getCarModel(),
								protocolSolicitationCarModelEO.getProtocolBaseConditionCarModel(),
								protocolSolicitationCarModelEO.isOtherCarModels()));

						if (originalProtocolSolicitationCarModelEO == null) {
							return true;
						}
						if (!BCsCommonUtils.bigDecimalsEqual(
								protocolSolicitationCarModelEO.getRequestedDiscount(),
								originalProtocolSolicitationCarModelEO.getRequestedDiscount())) {
							return true;
						}
						if (!BCsObjectUtils.objectsEqual(
								protocolSolicitationCarModelEO.getRequestedCarCount(),
								originalProtocolSolicitationCarModelEO.getRequestedCarCount())) {
							return true;
						}

						return false;
					});
			if (!solicitationDataChange) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolSolicitationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolSolicitationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = null;
		BCcDealerEO dealerEO = null;
		if (aProtocolSolicitationId != null) {
			BCcProtocolSolicitationEO protocolSolicitationEO = resolveProtocolSolicitation(aProtocolSolicitationId);
			dealerEO = protocolSolicitationEO.getDealer();

			if (protocolSolicitationEO.getProtocolSolicitationTransaction() != null) {
				customerEO = protocolSolicitationEO.getProtocolSolicitationTransaction().getCustomer();
			}
			if (protocolSolicitationEO.getCreateUserId() != null
					&& !BCsObjectUtils.objectsEqual(protocolSolicitationEO.getCreateUserId(), aSessionUser.getUserId())) {
				return BCnPermissionLevel.HIDDEN;
			}

			if (protocolSolicitationEO.getProtocolSolicitationTransaction() == null) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			if (aCustomerId != null) {
				customerEO = resolveCustomer(aCustomerId);
			}

			BCcDataId dealerId = aDealerId != null ? aDealerId : aSessionUser.getCurrentDealerId();
			if (dealerId != null) {
				dealerEO = resolveDealer(dealerId);
			}
		}

		if (customerEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateMarketAccess(aSessionUser, customerEO.getMarket(), false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (customerEO.getMasterCustomer() != null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnCustomerCareType customerCareType = customerEO.getCustomerCareType();
		if (!BCnCustomerCareType.DEALER.equals(customerCareType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (dealerEO != null) {
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestListPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId) {
		BCnPermissionLevel permissionLevel = resolveProtocolRequestListPermissionLevel(
				aSessionUser,
				aCustomerId,
				aProtocolId,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_REQUEST_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestResponsibilityOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_RESPONSIBILITY_OVERVIEW);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolRequestListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCnProtocolSecurityAction aSecurityAction) {

		BCnPermissionLevel permissionLevel;
		if (aProtocolId == null) {
			permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (aCustomerId != null) {
				BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
				permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
			}
		}
		else {
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Either customer or protocol can be defined!");
			}

			permissionLevel = resolveProtocolPermissionLevel(
					aSessionUser,
					aSecurityAction,
					aProtocolId,
					false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST,
				aProtocolId,
				true,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.RELEASED,
						BCnProtocolState.ACTIVE,
						BCnProtocolState.EXPIRED));

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolId,
				null,
				null,
				null,
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				null,
				null);

		if (!protocolRequestList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCancellationRequestCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolId) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_CANCELLATION_REQUEST,
				aProtocolId,
				true,
				false,
				BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
						BCnProtocolState.RELEASED,
						BCnProtocolState.ACTIVE,
						BCnProtocolState.EXPIRED));

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				aProtocolId,
				null,
				null,
				null,
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				null,
				null);

		if (!protocolRequestList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DELETE_PROTOCOL_REQUEST,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.REQUEST_FOR_CANCELLATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_DATA,
				aProtocolRequestId,
				null,
				null,
				null,
				null,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestDealerInfoViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_DATA,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolRequestEO protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
		if (protocolRequestEO.getDealer() == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationScoringDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_DATA,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.NONE);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
		if (protocolSolicitationEO == null
				|| !BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestInitializingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {
		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.INITIALIZE_PROTOCOL_REQUEST,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(BCnProtocolRequestState.INITIALIZATION),
				null,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestProtocolBaseConditionValidationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.INITIALIZE_PROTOCOL_REQUEST,
				aProtocolRequestId,
				null,
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestValidSinceModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_VALID_SINCE,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_STATE,
				aProtocolRequestId,
				null,
				null,
				List.of(
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolRequestEO protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestEO.getProtocolRequestType())) {
			if (!BCnUserRoleGroup.ADMIN.equals(currentUserRole.getUserRoleGroup()) && !BCnUserRole.NATIONAL_FA_POA.equals(currentUserRole)) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		else if (BCnUserRole.NATIONAL_FA_POA.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestResponsibleUserGroupModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_RESPONSIBLE_USER_GROUP,
				aProtocolRequestId,
				null,
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestFinancingTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_FINANCING_TYPE,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestProtocolDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_PROTOCOL_DATA,
				aProtocolRequestId,
				null,
				true,
				null,
				null,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestProtocolDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				true,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestPromoCodeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				true,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolRequestEO protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
		if (!protocolRequestEO.getProtocol().getOriginType().isMigration()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelBulkApprovingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelBulkStateModificationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.BULK_APPROVAL_PROTOCOL_REQUEST_CAR_MODEL,
				aProtocolRequestId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelBulkRejectingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {
		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelBulkStateModificationPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.BULK_REJECTION_PROTOCOL_REQUEST_CAR_MODEL,
				aProtocolRequestId);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolRequestCarModelBulkStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				aSecurityAction,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.INITIALIZATION,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				false,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolRequestCarModelEO> protocolRequestCarModelList = protocolDAO.getProtocolRequestCarModelList(
				aProtocolRequestId,
				BCnProtocolRequestCarModelState.PENDING,
				null);
		if (protocolRequestCarModelList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_DATA,
				null,
				aProtocolRequestCarModelId,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelValidSinceModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VALID_SINCE,
				null,
				aProtocolRequestCarModelId,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = resolveProtocolRequestCarModel(aProtocolRequestCarModelId);
		if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(protocolRequestCarModelEO.getTransformType())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelStateSwitchingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SWITCH_PROTOCOL_REQUEST_CAR_MODEL_STATE,
				null,
				aProtocolRequestCarModelId,
				true,
				List.of(
						BCnProtocolRequestCarModelState.PENDING,
						BCnProtocolRequestCarModelState.ACCEPTED,
						BCnProtocolRequestCarModelState.REJECTED),
				null,
				null,
				null,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		return resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				true);
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationScoringAdoptionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADOPT_PROTOCOL_REQUEST_SOLICITATION_SCORING,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.NONE);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
		if (protocolSolicitationEO == null
				|| !BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolRequestSolicitationEO.getProtocolBaseCondition().getScoringGroupProtocolBaseCondition();
		if (scoringGroupProtocolBaseConditionEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup();
		if (!scoringGroupEO.isAutomaticScoringAllowed()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcCustomerEO customerEO = protocolRequestSolicitationEO.getProtocol().getCustomer();
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType();
		BigDecimal actualPoints = protocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection().stream()
				.map(e -> e.getScoringKpiValue().getPoints())
				.reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);

		boolean potentialScoringChangeExist = false;

		if (scoringGroupProtocolTypeEO.getPointsFrom().compareTo(actualPoints) > 0
				|| scoringGroupProtocolTypeEO.getPointsTo().compareTo(actualPoints) < 0) {
			potentialScoringChangeExist = true;
		}

		BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitationEO = customerEO.getScoringReferenceProtocolRequestSolicitation();
		if (!BCsObjectUtils.objectsEqual(protocolRequestSolicitationEO, customerEO.getScoringReferenceProtocolRequestSolicitation())) {
			if (scoringReferenceProtocolRequestSolicitationEO != null) {
				BigDecimal customerPoints = scoringReferenceProtocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection()
						.stream()
						.map(e -> e.getScoringKpiValue().getPoints())
						.reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);

				if (!BCsCommonUtils.bigDecimalsEqual(customerPoints, actualPoints)) {
					potentialScoringChangeExist = true;
				}
			}
			else {
				potentialScoringChangeExist = true;
			}
		}

		if (!potentialScoringChangeExist) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_SOLICITATION_CAR_POOL_TOTAL_COUNT,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aProtocolRequestId,
				LockMode.NONE);
		BCcProtocolSolicitationEO protocolSolicitationEO = protocolRequestSolicitationEO.getProtocolSolicitation();
		if (protocolSolicitationEO == null
				|| !BCnProtocolSolicitationType.SCORING_GROUP_BASED.equals(protocolSolicitationEO.getProtocolSolicitationType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION.equals(protocolSolicitationEO.getCarPoolType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL,
				aProtocolRequestId,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				(aProtocolRequestEO, aBCcProtocolRequestCarModelEO) -> {
					BCcProtocolTypeEO protocolTypeEO = aProtocolRequestEO.getProtocolBaseCondition().getProtocolType();
					return (!BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType())
							&& !protocolTypeEO.isImportedCarModelSupported()) ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
				});

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelListAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL_LIST,
				aProtocolRequestId,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				(aProtocolRequestEO, aBCcProtocolRequestCarModelEO) -> {
					BCcProtocolTypeEO protocolTypeEO = aProtocolRequestEO.getProtocolBaseCondition().getProtocolType();
					return (!BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType())
							&& !protocolTypeEO.isImportedCarModelSupported()) ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
				});

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL,
				null,
				aProtocolRequestCarModelId,
				true,
				null,
				null,
				null,
				BCnCarModelType.CUSTOM,
				null,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_CAR_MODEL,
				aProtocolRequestId,
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelReplacingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.REPLACE_PROTOCOL_REQUEST_CAR_MODEL,
				null,
				aProtocolRequestCarModelId,
				true,
				null,
				Set.of(BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS),
				true,
				BCnCarModelType.CUSTOM,
				null,
				true,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = resolveProtocolRequestCarModel(aProtocolRequestCarModelId);
		if (protocolRequestCarModelEO.isCarModelOptionDataChanged()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL,
				null,
				aProtocolRequestCarModelId,
				true,
				null,
				Set.of(BCnProtocolRequestTransformType.NEW_CAR_MODEL, BCnProtocolRequestTransformType.REPLACE_CAR_MODEL),
				null,
				BCnCarModelType.CUSTOM,
				true,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelResettingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.RESET_PROTOCOL_REQUEST_CAR_MODEL,
				null,
				aProtocolRequestCarModelId,
				true,
				List.of(
						BCnProtocolRequestCarModelState.PENDING,
						BCnProtocolRequestCarModelState.ACCEPTED,
						BCnProtocolRequestCarModelState.REJECTED),
				null,
				null,
				null,
				null,
				null,
				this::resolveProtocolRequestCarModelResettingPermissionLevel);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolRequestCarModelResettingPermissionLevel(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())
				&& aProtocolRequestCarModelEO.getOriginalRequestedDiscount() != null) {

			Integer carCount = aProtocolRequestCarModelEO.getRequestedCarCount();
			BigDecimal discount = aProtocolRequestCarModelEO.getRequestedDiscount();
			BCnDiscountType discountType = aProtocolRequestCarModelEO.getRequestedDiscountType();

			if (BCsObjectUtils.objectsEqual(carCount, aProtocolRequestCarModelEO.getOriginalRequestedCarCount())
					&& BCsCommonUtils.bigDecimalsEqual(discount, aProtocolRequestCarModelEO.getOriginalRequestedDiscount())
					&& BCsObjectUtils.objectsEqual(discountType, aProtocolRequestCarModelEO.getOriginalRequestedDiscountType())) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_DATA,
				aProtocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestSolicitationDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationDocumentId) {

		BCcProtocolSolicitationDocumentEO protocolSolicitationDocumentEO = resolveProtocolSolicitationDocument(aProtocolSolicitationDocumentId);

		BCcDataId protocolRequestId = protocolSolicitationDocumentEO.getProtocolSolicitation().getProtocolRequestSolicitation().getProtocolRequestId();

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_REQUEST_SOLICITATION_DOCUMENT,
				protocolRequestId,
				Set.of(BCnProtocolRequestType.SOLICITATION),
				null,
				null,
				null,
				null,
				false);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolRequestPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolRequestId,
			Set<BCnProtocolRequestType> aProtocolRequestTypeSet,
			Boolean aIsProtocolDataSupported,
			List<BCnProtocolRequestState> aProtocolRequestStateList,
			Boolean aIsProtocolCancelled,
			Boolean aFinancialApprovalExist,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolRequestEO protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);

		if (aProtocolRequestTypeSet != null) {
			BCnProtocolRequestType protocolRequestType = protocolRequestEO.getProtocolRequestType();
			if (!aProtocolRequestTypeSet.contains(protocolRequestType)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		if (aIsProtocolDataSupported != null && !BCsObjectUtils.objectsEqual(
				aIsProtocolDataSupported,
				protocolRequestEO.isProtocolDataSupported())) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateProtocolRequestAccess(aSessionUser, protocolRequestEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProtocolRequestStateList != null) {
			BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
			if (!aProtocolRequestStateList.contains(protocolRequestState)) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		if (aIsProtocolCancelled != null) {
			BCcProtocolEO protocol = protocolRequestEO.getProtocol();
			boolean isCancelled = BCnProtocolState.CANCELED.equals(protocol.getProtocolState());
			if (aIsProtocolCancelled != isCancelled) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		if (aFinancialApprovalExist != null) {

			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
			List<BCcFinancialApprovalEO> financialApprovalList = financeDAO.getFinancialApprovalList(
					null,
					null,
					null,
					protocolRequestEO.getProtocolRequestId(),
					null,
					null,
					null,
					null,
					null);

			if (aFinancialApprovalExist == financialApprovalList.isEmpty()) {
				return BCnPermissionLevel.DISABLED;
			}
			boolean financialApprovalExists = protocolRequestEO.getProfitabilityStudyCollection().stream().anyMatch(e -> !e.getFinancialApprovalCollection().isEmpty());
			if (aFinancialApprovalExist != financialApprovalExists) {
				return BCnPermissionLevel.DISABLED;
			}

		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA,
				null,
				aProtocolRequestCarModelId,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT,
				null,
				aProtocolRequestCarModelId,
				true,
				List.of(
						BCnProtocolRequestCarModelState.NONE,
						BCnProtocolRequestCarModelState.PENDING,
						BCnProtocolRequestCarModelState.ACCEPTED),
				null,
				null,
				null,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA,
				null,
				aProtocolRequestCarModelId,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT,
				null,
				aProtocolRequestCarModelId,
				true,
				List.of(
						BCnProtocolRequestCarModelState.NONE,
						BCnProtocolRequestCarModelState.PENDING,
						BCnProtocolRequestCarModelState.ACCEPTED),
				null,
				null,
				null,
				null,
				null,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = resolveProtocolRequestCarModel(aProtocolRequestCarModelId);
		if (BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(protocolRequestCarModelEO.getTransformType())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_DATA);

		if (aScoringGroupId != null) {
			BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
			permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser) {
		return aSessionUser.isCurrentMarketInternational() ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser) {
		return aSessionUser.getCurrentMandantId() == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId, BCcDataId aScoringGroupChangeRequestId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
		permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId, BCcDataId aScoringGroupChangeRequestId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_SOLICITATION_ANALYSIS_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
		permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisTreeDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_TREE_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcScoringGroupEO scoringGroupEO = resolveScoringGroup(aScoringGroupId);
		permissionLevel = validateScoringGroupAccess(aSessionUser, scoringGroupEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolSolicitationAnalysisDataUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.UPDATE_PROTOCOL_SOLICITATION_ANALYSIS_DATA);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolSolicitationAnalysisSecurityCondition(
			BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				true,
				aWriteableAccess);
		return marketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelFieldsPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_PROFITABILITY_STUDY_DATA,
				null,
				aProtocolRequestCarModelId,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				(aProtocolRequestEO, aProtocolRequestCarModelEO) ->
						aProtocolRequestCarModelEO != null && aProtocolRequestCarModelEO.getProfitabilityStudyCarModel() != null
								? BCnPermissionLevel.ENABLED
								: BCnPermissionLevel.DISABLED);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyDataViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_DATA);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aConsiderFinancialApprovalContext) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_DATA,
				null,
				aProtocolId,
				aProtocolRequestId,
				null,
				aConsiderFinancialApprovalContext,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_PROFITABILITY_STUDY,
				null,
				aProtocolId,
				aProtocolRequestId,
				(aProtocolEO, aProtocolRequestEO) -> {
					BCcProfitabilityStudyEO profitabilityStudyEO =
							aProtocolRequestEO != null ? aProtocolRequestEO.getCurrentProfitabilityStudy() : aProtocolEO.getCurrentProfitabilityStudy();

					/* HPTASK simon.kohout 01.02.2022 16:33 PSAFSI-1428 - temp change */
					if (profitabilityStudyEO != null && !BCnProfitabilityStudyState.CREATED.equals(profitabilityStudyEO.getState())
							&& !BCnProfitabilityStudyState.IN_PROCESS.equals(profitabilityStudyEO.getState())) {
						return BCnPermissionLevel.DISABLED;
					}

//		if (protocolRequestEO != null) {
//			boolean modifiedModelExist = protocolRequestEO.getProtocolRequestCarModelCollection().stream()
//					.anyMatch(e -> !BCnProtocolRequestCarModelState.NONE.equals(e.getState()));
//			if (!modifiedModelExist) {
//				return BCnPermissionLevel.DISABLED;
//			}
//		}

					return BCnPermissionLevel.ENABLED;
				},
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyManualCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_MANUAL_PROFITABILITY_STUDY,
				null,
				aProtocolId,
				aProtocolRequestId,
				null,
				false,
				true);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyAutomaticCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.CREATE_AUTOMATIC_PROFITABILITY_STUDY,
				null,
				aProtocolId,
				aProtocolRequestId,
				(aProtocolEO, aProtocolRequestEO) -> {
					BCcProfitabilityStudyEO profitabilityStudyEO =
							aProtocolRequestEO != null ? aProtocolRequestEO.getCurrentProfitabilityStudy() : aProtocolEO.getCurrentProfitabilityStudy();

					if (profitabilityStudyEO == null || !BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
						return BCnPermissionLevel.ENABLED;
					}
					return BCnPermissionLevel.DISABLED;
				},
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyDataUpdateSchedulingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId) {

		if (aProfitabilityStudyId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aProfitabilityStudyId);
		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.SCHEDULE_PROFITABILITY_STUDY_DATA_UPDATE,
				profitabilityStudyEO.getProfitabilityStudyId(),
				null,
				null,
				null,
				false,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnProfitabilityStudyState state = profitabilityStudyEO.getState();
		if (!BCnProfitabilityStudyState.CREATED.equals(state) && !BCnProfitabilityStudyState.IN_PROCESS.equals(state)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalProfitabilityStudyViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_EXTERNAL_PROFITABILITY_STUDY);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aProfitabilityStudyId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aProfitabilityStudyId);
		BCnProfitabilityStudyState state = profitabilityStudyEO.getState();
		if (BCnProfitabilityStudyState.CREATED.equals(state) || BCnProfitabilityStudyState.IN_PROCESS.equals(state)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyMessageListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId) {

		if (aProfitabilityStudyId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aProfitabilityStudyId);
		if (profitabilityStudyEO.getProfitabilityStudyMessageCollection().isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_MESSAGE_LIST,
				profitabilityStudyEO.getProfitabilityStudyId(),
				null,
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyDealSheetDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				BCnProtocolSecurityAction.DOWNLOAD_PROFITABILITY_STUDY_DEAL_SHEET,
				aProfitabilityStudyId,
				null,
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProfitabilityStudyPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BiFunction<BCcProtocolEO, BCcProtocolRequestEO, BCnPermissionLevel> aProfitabilityStudyContextValidator,
			boolean aConsiderFinancialApprovalContext,
			boolean aWritableAccess) {

		BCcProfitabilityStudyEO profitabilityStudyEO;
		BCcProtocolEO protocolEO;
		BCcProtocolRequestEO protocolRequestEO;
		if (aProfitabilityStudyId != null) {
			profitabilityStudyEO = resolveProfitabilityStudy(aProfitabilityStudyId);
			protocolEO = profitabilityStudyEO.getProtocol();
			protocolRequestEO = profitabilityStudyEO.getProtocolRequest();
		}
		else if (aProtocolRequestId != null) {
			profitabilityStudyEO = null;
			protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
			protocolEO = protocolRequestEO.getProtocol();
		}
		else if (aProtocolId != null) {
			profitabilityStudyEO = null;
			protocolEO = resolveProtocol(aProtocolId);
			protocolRequestEO = null;
		}
		else {
			throw new IllegalArgumentException("Profitability study id/protocol id/request id are null!");
		}

		if (profitabilityStudyEO != null) {
			if (aProtocolId != null && !BCsObjectUtils.objectsEqual(profitabilityStudyEO.getProtocol().getProtocolId(), aProtocolId)) {
				throw new IllegalArgumentException(
						"Protocol study [" + profitabilityStudyEO.getProfitabilityStudyId() + "] is not connected to the protocol [" + aProtocolId
								+ "]!");
			}
			if (aProtocolRequestId != null && !BCsObjectUtils.objectsEqual(
					profitabilityStudyEO.getProtocolRequest().getProtocolRequestId(),
					aProtocolRequestId)) {
				throw new IllegalArgumentException(
						"Protocol study [" + profitabilityStudyEO.getProfitabilityStudyId() + "] is not connected to the request ["
								+ aProtocolRequestId
								+ "]!");
			}
		}

		BCnPermissionLevel permissionLevel;
		if (protocolRequestEO != null) {
			if (aProtocolId != null && !BCsObjectUtils.objectsEqual(protocolRequestEO.getProtocol().getProtocolId(), aProtocolId)) {
				throw new IllegalArgumentException(
						"Protocol request [" + protocolRequestEO.getProtocolRequestId() + "] is not connected to the protocol [" + aProtocolId
								+ "]!");
			}

			boolean profitabilityStudySupported = resolveIsProfitabilityStudySupported(
					protocolRequestEO.getProtocol(),
					aConsiderFinancialApprovalContext);
			if (!profitabilityStudySupported) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = resolveProtocolRequestPermissionLevel(
					aSessionUser,
					aSecurityAction,
					protocolRequestEO.getProtocolRequestId(),
					Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
					null,
					List.of(
							BCnProtocolRequestState.CREATED,
							BCnProtocolRequestState.WAITING,
							BCnProtocolRequestState.WAITING_FOR_FINANCE,
							BCnProtocolRequestState.APPROVED_BY_FINANCE,
							BCnProtocolRequestState.DENIED_BY_FINANCE),
					false,
					null,
					aWritableAccess);
		}
		else if (protocolEO != null) {
			boolean profitabilityStudySupported = resolveIsProfitabilityStudySupported(protocolEO, aConsiderFinancialApprovalContext);
			if (!profitabilityStudySupported) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = resolveProtocolPermissionLevel(
					aSessionUser,
					aSecurityAction,
					protocolEO.getProtocolId(),
					/* HPTASK roman.kunovsky 24.04.2023 23:05 true or aWritableAccess ??? */
					true,
					false,
					BCcProtocolStateAndResponsibleUserGroups.createSupportedStates(
							BCnProtocolState.CREATING,
							BCnProtocolState.IN_PROCESS,
							BCnProtocolState.WAITING_FOR_FINANCE,
							BCnProtocolState.APPROVED_BY_FINANCE,
							BCnProtocolState.DENIED_BY_FINANCE));
		}
		else {
			throw new IllegalArgumentException("Protocol/request  are null!");
		}

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel) && aProfitabilityStudyContextValidator != null) {
			permissionLevel = aProfitabilityStudyContextValidator.apply(protocolEO, protocolRequestEO);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			if (aWritableAccess) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
			else {
				if (BCnPermissionLevel.DISABLED.equals(permissionLevel)) {
					permissionLevel = BCnPermissionLevel.ENABLED;
				}
			}
		}

		return permissionLevel;
	}

	private boolean resolveIsProfitabilityStudySupported(BCcProtocolEO aProtocolEO, boolean aConsiderFinancialApprovalContext) {

		BCiExternalContribProvider contribProvider = externalProviderManager.getContribProvider();
		boolean isProfitabilityStudySupported =
				!aProtocolEO.isConfidential() && contribProvider.resolveIsExternalSystemSupported(aProtocolEO.getMarketMandantId());

		if (isProfitabilityStudySupported || !aConsiderFinancialApprovalContext) {
			return isProfitabilityStudySupported;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolEO.getMarketMandantId());
		return systemConfigurationEO.isFinancialApprovalSupported()
				&& !systemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval();

	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyModificationPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.MODIFY_PROFITABILITY_STUDY);
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyProtocolDataViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_PROTOCOL_DATA);
	}

	@Override
	public BCnPermissionLevel resolveProfitabilityStudyCarModelDataViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_CAR_MODEL_DATA);
	}

	@Override
	public BCnPermissionLevel resolveProtocolFinancialApprovalDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolId, BCcDataId aProtocolRequestId) {

		BCnPermissionLevel permissionLevel = resolveProfitabilityStudyPermissionLevel(
				aSessionUser,
				/* It is part of the study data... */
				BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_DATA,
				null,
				aProtocolId,
				aProtocolRequestId,
				(aProtocolEO, aProtocolRequestEO) -> {

					BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
					BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aProtocolEO.getMarketMandantId());
					if (!systemConfigurationEO.isFinancialApprovalSupported()) {
						return BCnPermissionLevel.HIDDEN;
					}
					return BCnPermissionLevel.ENABLED;

				},
				true,
				false);

		return permissionLevel;
	}

	/**
	 * Resolves general permission level for any protocol request car model field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolSecurityAction protocol security action
	 * @param aProtocolRequestId the protocol request id
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aWriteableAccess the writeable access flag
	 * @param aProtocolRequestCarModelStateList the list of allowed protocol request car model states
	 * @param aProtocolRequestTransformTypeSet transform type set
	 * @param aIncludeNullProtocolRequestTransformType transform type is in aProtocolRequestTransformTypeSet or is null
	 * @param aCarModelType car model type
	 * @param aIsCarModelUpdateEnabled is car model update enabled
	 * @param aIsCustomCarModelSupported is customer car model supported
	 * @param aCustomPermissionLevelResolver the custom permission level resolver
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveProtocolRequestCarModelFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aProtocolSecurityAction,
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			boolean aWriteableAccess,
			List<BCnProtocolRequestCarModelState> aProtocolRequestCarModelStateList,
			Set<BCnProtocolRequestTransformType> aProtocolRequestTransformTypeSet,
			Boolean aIncludeNullProtocolRequestTransformType,
			BCnCarModelType aCarModelType,
			Boolean aIsCarModelUpdateEnabled,
			Boolean aIsCustomCarModelSupported,
			BiFunction<BCcProtocolRequestEO, BCcProtocolRequestCarModelEO, BCnPermissionLevel> aCustomPermissionLevelResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO;
		BCcDataId protocolRequestId;
		if (aProtocolRequestCarModelId != null) {

			protocolRequestCarModelEO = resolveProtocolRequestCarModel(aProtocolRequestCarModelId);

			protocolRequestId = protocolRequestCarModelEO.getProtocolRequest().getProtocolRequestId();
			if (aProtocolRequestId != null && !BCsObjectUtils.objectsEqual(protocolRequestId, aProtocolRequestId)) {
				throw new IllegalArgumentException("Invalid protocol request id!");
			}

			if (aWriteableAccess && protocolRequestCarModelEO.getCarModel() != null) {
				return BCnPermissionLevel.HIDDEN;
			}

			if (aProtocolRequestCarModelStateList != null) {
				BCnProtocolRequestCarModelState state = protocolRequestCarModelEO.getState();

				if (!aProtocolRequestCarModelStateList.contains(state)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			if (aProtocolRequestTransformTypeSet != null) {
				BCnProtocolRequestTransformType transformType = protocolRequestCarModelEO.getTransformType();
				if (transformType == null) {
					if (!Boolean.TRUE.equals(aIncludeNullProtocolRequestTransformType)) {
						return BCnPermissionLevel.HIDDEN;
					}
				}
				else if (!aProtocolRequestTransformTypeSet.contains(transformType)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
			else if (aIncludeNullProtocolRequestTransformType != null) {
				throw new IllegalArgumentException("aIncludeNullProtocolRequestTransformType must not be null!");
			}

		}
		else if (aProtocolRequestId != null) {
			protocolRequestCarModelEO = null;
			protocolRequestId = aProtocolRequestId;
		}
		else {
			throw new IllegalArgumentException("Protocol id or protocol car model must not be null!");
		}

		BCnPermissionLevel permissionLevel = resolveProtocolRequestPermissionLevel(
				aSessionUser,
				aProtocolSecurityAction,
				protocolRequestId,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_DISCOUNT, BCnProtocolRequestType.SOLICITATION),
				null,
				aWriteableAccess ? List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE) : null,
				aWriteableAccess ? false : null,
				null,
				aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return aWriteableAccess ? BCnPermissionLevel.DISABLED : permissionLevel;
		}

		if (aCustomPermissionLevelResolver != null) {
			BCcProtocolRequestEO protocolRequestEO;
			if (protocolRequestCarModelEO == null) {
				protocolRequestEO = resolveProtocolRequest(aProtocolRequestId);
			}
			else {
				protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();
			}

			BCnPermissionLevel customPermissionLevel = aCustomPermissionLevelResolver.apply(protocolRequestEO, protocolRequestCarModelEO);
			if (!BCnPermissionLevel.ENABLED.equals(customPermissionLevel)) {
				return aWriteableAccess ? BCnPermissionLevel.DISABLED : customPermissionLevel;
			}
		}

		if (aIsCustomCarModelSupported != null) {
			BCcProtocolRequestEO protocolRequestEO = resolveProtocolRequest(protocolRequestId);

			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

			if (aIsCustomCarModelSupported != protocolTypeEO.isCustomCarModelSupported()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCarModelType != null || aIsCarModelUpdateEnabled != null) {
			if (protocolRequestCarModelEO == null) {
				throw new IllegalArgumentException("Protocol request car model id can not be null!");
			}

			BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(
					protocolRequestCarModelEO.getProtocolRequestCarModelId());
			if (protocolBaseConditionCarModelId == null) {
				return BCnPermissionLevel.DISABLED;
			}
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

			if (aCarModelType != null && !BCsObjectUtils.objectsEqual(aCarModelType, carModelEO.getCarModelType())) {
				return BCnPermissionLevel.DISABLED;
			}

			if (aIsCarModelUpdateEnabled != null && aIsCarModelUpdateEnabled != carModelEO.isUpdateEnabled()) {
				return BCnPermissionLevel.DISABLED;
			}

		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aCustomerId,
			boolean aWriteableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {

			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWriteableAccess);
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolId,
			boolean aWriteableAccess) {
		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(aSessionUser, aSecurityAction, aProtocolId, aWriteableAccess, null);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolId,
			boolean aWriteableAccess,
			BiFunction<BCiSessionUser, BCcProtocolEO, BCnPermissionLevel> aCustomPermissionLevelResolver) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
		permissionLevel = validateProtocolAccess(aSessionUser, protocolEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomPermissionLevelResolver != null) {
			BCnPermissionLevel customPermissionLevel = aCustomPermissionLevelResolver.apply(aSessionUser, protocolEO);
			if (!BCnPermissionLevel.ENABLED.equals(customPermissionLevel)) {
				return aWriteableAccess ? BCnPermissionLevel.DISABLED : customPermissionLevel;
			}
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolSecurityAction aSecurityAction,
			BCcDataId aProtocolId,
			boolean aWriteableAccess,
			boolean aOnlyResponsibleUsers,
			BCcProtocolStateAndResponsibleUserGroups... aValidProtocolStates) {

		BCnPermissionLevel permissionLevel = resolveProtocolPermissionLevel(aSessionUser, aSecurityAction, aProtocolId, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		permissionLevel = resolveProtocolStateAndResponsibilityPermissionLevel(
				aSessionUser,
				aProtocolId,
				null,
				aOnlyResponsibleUsers,
				aValidProtocolStates);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveProtocolStateAndResponsibilityPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId,
			boolean aOnlyResponsibleUsers,
			BCcProtocolStateAndResponsibleUserGroups... aValidProtocolStates) {

		if (aOnlyResponsibleUsers && aProtocolId != null) {
			BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
			BCnProtocolResponsibleUserGroup responsibleUserGroup = protocolEO.getResponsibleUserGroup();
			if (responsibleUserGroup != null) {

				boolean validProtocolResponsibleUserGroup = resolveIsValidProtocolResponsibleUserGroup(
						aSessionUser,
						aProtocolId,
						aCustomerId,
						responsibleUserGroup);
				if (!validProtocolResponsibleUserGroup) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		if ((aValidProtocolStates != null) && (aValidProtocolStates.length > 0)) {

			BCnProtocolState currentProtocolState;
			if (aProtocolId == null) {
				currentProtocolState = BCnProtocolState.CREATING;
			}
			else {
				BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
				currentProtocolState = protocolEO.getProtocolState();
			}

			boolean isValidProtocolState = false;
			for (BCcProtocolStateAndResponsibleUserGroups protocolStateAndResponsibleUserGroups : aValidProtocolStates) {
				BCnProtocolState protocolState = protocolStateAndResponsibleUserGroups.getProtocolState();
				if (BCsObjectUtils.objectsEqual(currentProtocolState, protocolState)) {

					List<BCnProtocolResponsibleUserGroup> responsibleUserGroupList = protocolStateAndResponsibleUserGroups.getResponsibleUserGroupList();
					if (responsibleUserGroupList.isEmpty()) {
						isValidProtocolState = true;
						break;
					}

					for (BCnProtocolResponsibleUserGroup responsibleUserGroup : responsibleUserGroupList) {
						boolean validProtocolResponsibleUserGroup = resolveIsValidProtocolResponsibleUserGroup(
								aSessionUser,
								aProtocolId,
								aCustomerId,
								responsibleUserGroup);
						if (validProtocolResponsibleUserGroup) {
							isValidProtocolState = true;
							break;
						}
					}
				}
			}

			if (!isValidProtocolState) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	private boolean resolveIsValidProtocolResponsibleUserGroup(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId,
			BCnProtocolResponsibleUserGroup aProtocolResponsibleUserGroup) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.SUPERVISOR.equals(currentUserRole)) {
			return true;
		}

		if (BCnProtocolResponsibleUserGroup.OWNER.equals(aProtocolResponsibleUserGroup)) {

			BCcDataId ownerUserId;
			if (aProtocolId != null) {
				ownerUserId = protocolCoreService.resolveProtocolOwner(aProtocolId);
			}
			else if (aCustomerId != null) {
				ownerUserId = customerCoreService.resolveCustomerOwner(aCustomerId, null);
			}
			else {
				throw new IllegalStateException("Neither protocol nor customer is specified!");
			}
			return BCsObjectUtils.objectsEqual(ownerUserId, aSessionUser.getUserId());
		}
		else if (BCnProtocolResponsibleUserGroup.MANAGER.equals(aProtocolResponsibleUserGroup)) {

			BCiDaoManager daoManager = getDaoManager();

			BCcCustomerEO customerEO;
			if (aProtocolId != null) {
				BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

				BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
				customerEO = protocolEO.getCustomer();
			}
			else if (aCustomerId != null) {
				BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

				customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			}
			else {
				throw new IllegalStateException("Neither protocol nor customer is specified!");
			}

			BCnCustomerCareType customerCareType = customerEO.getCustomerCareType();
			if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
				return BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER.equals(currentUserRole)
						|| BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(
						currentUserRole);
			}
			else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
				return BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(currentUserRole)
						|| BCnUserRole.NATIONAL_ZONE_MANAGER.equals(currentUserRole);
			}
			else {
				throw new IllegalStateException("Unknown customer care type [" + customerCareType + "]!");
			}

		}
		else if (BCnProtocolResponsibleUserGroup.BACK_OFFICER.equals(aProtocolResponsibleUserGroup)) {
			return BCnUserRole.NATIONAL_BACK_OFFICE.equals(currentUserRole);
		}
		else {
			throw new IllegalStateException("Unknown protocol responsible user group [" + aProtocolResponsibleUserGroup + "]!");
		}
	}

	@Override
	public BCiProtocolSecurityCondition resolveProtocolSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				daoManager,
				null,
				true,
				null,
				null,
				true);

		if (aCustomerId != null || aProtocolId != null) {

			BCcCustomerEO customerEO;
			BCcProtocolEO protocolEO;

			if (aProtocolId != null) {
				protocolEO = resolveProtocol(aProtocolId);
				if (aCustomerId != null && !BCsObjectUtils.objectsEqual(protocolEO.getCustomer().getCustomerId(), aCustomerId)) {
					throw new IllegalArgumentException("The protocol [" + aProtocolId + "] doesn't belong to the customer [" + aCustomerId + "]!");
				}
				customerEO = protocolEO.getCustomer();
			}
			else {
				customerEO = resolveCustomer(aCustomerId);
				protocolEO = null;
			}

			if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
				Set<BCcDataId> availableMandantIdSet = customerEO.getCustomerSalesAreaCollection().stream()
						.map(BCcCustomerSalesAreaEO::getMarketMandant)
						.map(BCcMarketMandantEO::getMandant)
						.map(BCcMandantEO::getMandantId)
						.collect(Collectors.toSet());
				if (protocolEO != null) {
					availableMandantIdSet.add(protocolEO.getProtocolBaseCondition().getProtocolType().getMandantId());
				}

				Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = marketMandantCondition.getMarketMandantIdMap();
				Set<BCcDataId> mandantIdSet = marketMandantIdMap.get(customerEO.getMarketId());
				if (mandantIdSet == null) {
					if (!marketMandantIdMap.containsKey(customerEO.getMarketId())) {
						throw new IllegalStateException("The customer's [" + aCustomerId + "] market is not accessible for the user!");
					}
					marketMandantIdMap.put(customerEO.getMarketId(), availableMandantIdSet);
				}
				else {
					mandantIdSet.removeIf(e -> !availableMandantIdSet.contains(e));
				}
			}
		}

		List<BCcDataId> dealerIdList = BCsCommonSecurityUtils.resolveAvailableDealerIdList(aSessionUser, daoManager, aWriteableAccess);
		List<BCnProtocolState> protocolStateList = BCsCommonSecurityUtils.resolveAvailableProtocolStateList(aSessionUser, aWriteableAccess);
		List<BCnProtocolFinancingType> protocolFinancingType = BCsCommonSecurityUtils.resolveAvailableProtocolFinancingTypeList(
				aSessionUser,
				aWriteableAccess);
		BCiProtocolLeaserCondition protocolLeaserCondition = BCsCommonSecurityUtils.resolveProtocolLeaserCondition(
				aSessionUser,
				aWriteableAccess);
		List<BCnSalesAreaType> salesAreaTypeList = BCsCommonSecurityUtils.resolveAvailableSalesAreaTypeList(aSessionUser, aWriteableAccess);

		Collection<BCnCustomerLeaserType> leaserTypeCollection;
		if (protocolLeaserCondition != null) {
			leaserTypeCollection = protocolLeaserCondition.getLeaserTypeCollection();
			Collection<BCnProtocolState> protocolStateCollection = protocolLeaserCondition.getProtocolStateCollection();

			if (protocolStateCollection != null) {
				if (protocolStateList != null) {
					protocolStateList = ListUtils.retainAll(protocolStateCollection, protocolStateList);
				}
				else {
					protocolStateList = new ArrayList<>(protocolStateCollection);
				}
			}
		}
		else {
			leaserTypeCollection = null;
		}

		return new BCcProtocolSecurityCondition(
				marketMandantCondition,
				BCsCommonSecurityUtils.resolveIsConfidentialCondition(aSessionUser),
				dealerIdList,
				protocolStateList,
				protocolFinancingType,
				leaserTypeCollection,
				salesAreaTypeList);
	}

	@Override
	public BCiProtocolRequestSecurityCondition resolveProtocolRequestSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aResponsibleUserId,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();

		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				daoManager,
				null,
				true,
				null,
				null,
				true);

		BCnProtocolLevel protocolLevel = BCsCommonSecurityUtils.resolveAvailableProtocolRequestProtocolLevel(aSessionUser);
		List<BCcDataId> dealerIdList = BCsCommonSecurityUtils.resolveAvailableDealerIdList(aSessionUser, daoManager, aWriteableAccess);
		List<BCnProtocolRequestType> protocolRequestTypeList = BCsCommonSecurityUtils.resolveAvailableProtocolRequestTypeList(aSessionUser);

		BCiProtocolRequestResponsibleUserCondition responsibleUserCondition = null;
		if (aResponsibleUserId != null) {
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();
			BCcUserEO userEO = systemDAO.getUser(aResponsibleUserId, LockMode.NONE);

			Set<BCcDataId> marketIdSet = marketMandantCondition.getMarketIdSet();
			Map<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> protocolRequestResponsibleUserGroupMarketMap = new HashMap<>();
			for (BCcDataId marketId : marketIdSet) {
				boolean mangerRoleExist = systemCoreService.resolveUserRoleExists(
						marketId,
						userEO.getUserId(),
						null,
						Set.of(
								BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
								BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
								BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
								BCnUserRole.NATIONAL_ZONE_MANAGER));
				if (mangerRoleExist) {
					List<BCcDataId> marketIdList = protocolRequestResponsibleUserGroupMarketMap
							.computeIfAbsent(
									BCnProtocolRequestResponsibleUserGroup.MANAGER,
									aResponsibleUserGroup -> new ArrayList<>());
					marketIdList.add(marketId);
				}

				boolean backOfficeRoleExist = systemCoreService.resolveUserRoleExists(
						marketId,
						userEO.getUserId(),
						null,
						Set.of(BCnUserRole.NATIONAL_BACK_OFFICE));
				if (backOfficeRoleExist) {
					List<BCcDataId> marketIdList = protocolRequestResponsibleUserGroupMarketMap
							.computeIfAbsent(
									BCnProtocolRequestResponsibleUserGroup.BACK_OFFICER,
									aResponsibleUserGroup -> new ArrayList<>());
					marketIdList.add(marketId);
				}
			}
			protocolRequestResponsibleUserGroupMarketMap.put(BCnProtocolRequestResponsibleUserGroup.OWNER, null);

			responsibleUserCondition = new BCcProtocolRequestResponsibleUserCondition(
					aResponsibleUserId,
					protocolRequestResponsibleUserGroupMarketMap);
		}

		BCcProtocolRequestSecurityCondition protocolRequestSecurityCondition = new BCcProtocolRequestSecurityCondition(
				marketMandantCondition,
				BCsCommonSecurityUtils.resolveIsConfidentialCondition(aSessionUser), protocolLevel,
				dealerIdList,
				protocolRequestTypeList,
				responsibleUserCondition);

		return protocolRequestSecurityCondition;
	}

	/**
	 * Validates whether the promo code is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeEO Tested promo code
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validatePromoCodeAccess(
			BCiSessionUser aSessionUser,
			BCcPromoCodeEO aPromoCodeEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aPromoCodeEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves promo code according to the promo code identifier
	 *
	 * @param aPromoCodeId Promo code identifier
	 * @return promo code EO
	 */
	private BCcPromoCodeEO resolvePromoCode(BCcDataId aPromoCodeId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);

		return promoCodeEO;
	}

	/**
	 * Validates whether the sub sub channel is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelEO Tested sub sub channel
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateSubSubChannelAccess(
			BCiSessionUser aSessionUser,
			BCcSubSubChannelEO aSubSubChannelEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aSubSubChannelEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves sub sub channel according to the sub sub channel identifier
	 *
	 * @param aSubSubChannelId sub sub channel identifier
	 * @return sub sub channel EO
	 */
	private BCcSubSubChannelEO resolveSubSubChannel(BCcDataId aSubSubChannelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(aSubSubChannelId, LockMode.NONE);

		return subSubChannelEO;
	}

	/**
	 * Validates whether the protocol accounting definition is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionEO Tested protocol accounting definition
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolAccountingDefinitionAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aProtocolAccountingDefinitionEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol accounting definition according to the protocol accounting definition identifier
	 *
	 * @param aProtocolAccountingDefinitionId Protocol accounting definition identifier
	 * @return protocol accounting definition EO
	 */
	private BCcProtocolAccountingDefinitionEO resolveProtocolAccountingDefinition(BCcDataId aProtocolAccountingDefinitionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = protocolDAO.getProtocolAccountingDefinition(
				aProtocolAccountingDefinitionId,
				LockMode.NONE);

		return protocolAccountingDefinitionEO;
	}

	/**
	 * Validates whether the protocol type is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolTypeEO Tested protocol type
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolTypeAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolTypeEO aProtocolTypeEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aProtocolTypeEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol type according to the protocol type identifier
	 *
	 * @param aProtocolTypeId Protocol type identifier
	 * @return Protocol type EO
	 */
	private BCcProtocolTypeEO resolveProtocolType(BCcDataId aProtocolTypeId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(aProtocolTypeId, LockMode.NONE);

		return protocolTypeEO;
	}

	/**
	 * Validates whether the protocol base condition is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionEO Tested protocol base condition
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolBaseConditionAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aWritableAccess) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

		return validateProtocolTypeAccess(aSessionUser, protocolTypeEO, aWritableAccess);
	}

	/**
	 * Resolves protocol base condition according to the protocol base condition identifier
	 *
	 * @param aProtocolBaseConditionId Protocol base condition identifier
	 * @return Protocol base condition EO
	 */
	private BCcProtocolBaseConditionEO resolveProtocolBaseCondition(BCcDataId aProtocolBaseConditionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);

		return protocolBaseConditionEO;
	}

	/**
	 * Resolves protocol base condition car model according to the protocol base condition car model identifier
	 *
	 * @param aProtocolBaseConditionCarModelId Protocol base condition car model identifier
	 * @return Protocol base condition car model EO
	 */
	private BCcProtocolBaseConditionCarModelEO resolveProtocolBaseConditionCarModel(BCcDataId aProtocolBaseConditionCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		return protocolBaseConditionCarModelEO;
	}

	/**
	 * Resolves protocol base condition car model according to the protocol base condition option identifier
	 *
	 * @param aProtocolBaseConditionOptionId Protocol base condition option identifier
	 * @return Protocol base condition option EO
	 */
	private BCcProtocolBaseConditionOptionEO resolveProtocolBaseConditionOption(BCcDataId aProtocolBaseConditionOptionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = protocolDAO.getProtocolBaseConditionOption(
				aProtocolBaseConditionOptionId,
				LockMode.NONE);

		return protocolBaseConditionOptionEO;
	}

	private BCnPermissionLevel validateProtocolMassOperationAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			boolean aWritableAccess) {

		BCnProtocolMassOperationType operationType = aProtocolMassOperationEO.getOperationType();
		BCnPermissionLevel permissionLevel;
		if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
					aProtocolMassOperationEO.getProtocolMassOperationId(),
					LockMode.NONE);
			permissionLevel = validateCustomerAccess(aSessionUser, customerProtocolMassCreationEO.getCustomer(), aWritableAccess);

			if (aWritableAccess && BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				boolean invalidContextExists = customerProtocolMassCreationEO.getCustomerProtocolMassCreationMarketMandantCollection().stream()
						.map(e -> BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(aSessionUser, e))
						.anyMatch(e -> !BCnSecurityAccessType.WRITABLE.equals(e));
				if (invalidContextExists) {
					permissionLevel = BCnPermissionLevel.DISABLED;
				}
			}

		}
		else if (aProtocolMassOperationEO.getProtocolBaseCondition() != null) {
			permissionLevel = validateProtocolBaseConditionAccess(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolBaseCondition(),
					aWritableAccess);
		}
		else {
			permissionLevel = validateMarketAccess(aSessionUser, aProtocolMassOperationEO.getMarket(), aWritableAccess);
		}

		return permissionLevel;
	}

	private BCcProtocolMassOperationEO resolveProtocolMassOperation(BCcDataId aProtocolMassOperationId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		return protocolMassOperationEO;
	}

	private BCcProtocolModificationDescriptorEO resolveProtocolModificationDescriptor(BCcDataId aProtocolMassModificationDescriptorId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
				aProtocolMassModificationDescriptorId,
				LockMode.NONE);

		return protocolModificationDescriptorEO;
	}

	private BCcScoringKpiValueEO resolveScoringKpiValue(BCcDataId aScoringKpiValueId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringKpiValueEO scoringKpiValueEO = protocolDAO.getScoringKpiValue(aScoringKpiValueId, LockMode.NONE);
		return scoringKpiValueEO;
	}

	private BCnPermissionLevel validateScoringKpiValueAccess(
			BCiSessionUser aSessionUser,
			BCcScoringKpiValueEO aScoringKpiValueEO,
			boolean aWritableAccess) {

		BCcScoringKpiVersionEO scoringKpiVersion = aScoringKpiValueEO.getScoringKpiVersion();
		BCcScoringKpiEO scoringKpiEO = scoringKpiVersion.getScoringKpi();

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				scoringKpiEO);
		if (BCnSecurityAccessType.WRITABLE.equals(securityAccessType)) {
			securityAccessType = BCsObjectUtils.objectsEqual(scoringKpiVersion, scoringKpiEO.getCurrentScoringKpiVersion())
					? BCnSecurityAccessType.WRITABLE
					: BCnSecurityAccessType.READ_ONLY;
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCnPermissionLevel validateScoringGroupAccess(
			BCiSessionUser aSessionUser,
			BCcScoringGroupEO aScoringGroupEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aScoringGroupEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcScoringGroupChangeRequestEO resolveScoringGroupChangeRequest(BCcDataId aScoringGroupChangeRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = protocolDAO.getScoringGroupChangeRequest(
				aScoringGroupChangeRequestId,
				LockMode.NONE);
		return scoringGroupChangeRequestEO;
	}

	private BCnPermissionLevel validateScoringGroupChangeRequestAccess(
			BCiSessionUser aSessionUser,
			BCcScoringGroupChangeRequestEO aScoringGroupChangeRequestEO,
			boolean aWritableAccess) {

		if (!BCnScoringGroupChangeRequestState.IN_PROCESS.equals(aScoringGroupChangeRequestEO.getState())) {
			return resolvePermissionLevel(BCnSecurityAccessType.NONE, aWritableAccess);
		}

		return validateScoringGroupAccess(aSessionUser, aScoringGroupChangeRequestEO.getScoringGroup(), aWritableAccess);
	}

	private BCcScoringGroupEO resolveScoringGroup(BCcDataId aScoringGroupId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);
		return scoringGroupEO;
	}

	/**
	 * Validates whether the protocol authorization is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationEO Tested protocol authorization
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolAuthorizationAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aProtocolAuthorizationEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol authorization according to the protocol authorization identifier
	 *
	 * @param aProtocolAuthorizationId Protocol authorization identifier
	 * @return protocol authorization EO
	 */
	private BCcProtocolAuthorizationEO resolveProtocolAuthorization(BCcDataId aProtocolAuthorizationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);

		return protocolAuthorizationEO;
	}

	/**
	 * Resolves protocol authorization discount according to the protocol authorization restriction identifier
	 *
	 * @param aProtocolAuthorizationRestrictionId Protocol authorization restriction identifier
	 * @return protocol authorization restriction EO
	 */
	private BCcProtocolAuthorizationRestrictionEO resolveProtocolAuthorizationRestriction(BCcDataId aProtocolAuthorizationRestrictionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = protocolDAO.getProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				LockMode.NONE);

		return protocolAuthorizationRestrictionEO;
	}

	/**
	 * Validates whether the protocol is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolEO Tested protocol
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateProtocolAccess(
				aSessionUser,
				getDaoManager(),
				aProtocolEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol according to the protocol identifier
	 *
	 * @param aProtocolId Protocol identifier
	 * @return Protocol EO
	 */
	private BCcProtocolEO resolveProtocol(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		return protocolEO;
	}

	/**
	 * Resolves protocol according to the protocol car model identifier
	 *
	 * @param aProtocolCarModelId Protocol car model identifier
	 * @return Protocol car model EO
	 */
	private BCcProtocolCarModelEO resolveProtocolCarModel(BCcDataId aProtocolCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolCarModelEO protocolEO = protocolDAO.getProtocolCarModel(aProtocolCarModelId, LockMode.NONE);

		return protocolEO;
	}

	/**
	 * Resolves protocol according to the protocol solicitation identifier
	 *
	 * @param aProtocolSolicitationId ProtocolSolicitation identifier
	 * @return ProtocolSolicitation EO
	 */
	private BCcProtocolSolicitationEO resolveProtocolSolicitation(BCcDataId aProtocolSolicitationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationEO protocolSolicitationEO = protocolDAO.getProtocolSolicitation(aProtocolSolicitationId, LockMode.NONE);

		return protocolSolicitationEO;
	}

	/**
	 * Validates whether the protocol request is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestEO Tested protocol request
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolRequestAccess(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateProtocolRequestAccess(
				aSessionUser,
				getDaoManager(),
				aProtocolRequestEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol according to the protocol request identifier
	 *
	 * @param aProtocolRequestId ProtocolRequest identifier
	 * @return ProtocolRequest EO
	 */
	private BCcProtocolRequestEO resolveProtocolRequest(BCcDataId aProtocolRequestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		return protocolRequestEO;
	}

	/**
	 * Resolves protocol according to the protocol request car model identifier
	 *
	 * @param aProtocolRequestCarModelId Protocol request car model identifier
	 * @return ProtocolRequestCarModel EO
	 */
	private BCcProtocolRequestCarModelEO resolveProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);

		return protocolRequestCarModelEO;
	}

	/**
	 * Resolves profitability study according to the profitability study identifier
	 *
	 * @param aProfitabilityStudyId profitability study identifier
	 * @return profitability study
	 */
	private BCcProfitabilityStudyEO resolveProfitabilityStudy(BCcDataId aProfitabilityStudyId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

		return profitabilityStudyEO;
	}

	/**
	 * Resolves protocol solicitation document according to the protocol solicitation document identifier
	 *
	 * @param aProtocolSolicitationDocumentId protocol solicitation document identifier
	 * @return protocol solicitation document
	 */
	private BCcProtocolSolicitationDocumentEO resolveProtocolSolicitationDocument(BCcDataId aProtocolSolicitationDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolSolicitationDocumentEO protocolSolicitationDocumentEO = protocolDAO.getProtocolSolicitationDocument(
				aProtocolSolicitationDocumentId,
				LockMode.NONE);

		return protocolSolicitationDocumentEO;
	}

	private BCnPermissionLevel validateMarketAccess(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				() -> aMarketEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, getDaoManager(), aCustomerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customers according to the customers identifier
	 *
	 * @param aCustomerId Customer identifier
	 * @return customer eo
	 */
	private BCcCustomerEO resolveCustomer(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		return customerEO;
	}

	/**
	 * Validates whether the dealer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDealerAccess(aSessionUser, aDealerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves dealers according to the dealers identifier
	 *
	 * @param aDealerId Dealer identifier
	 * @return dealer eo
	 */
	private BCcDealerEO resolveDealer(BCcDataId aDealerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		return dealerEO;
	}

	private static final class BCcProtocolStateAndResponsibleUserGroups {

		private final BCnProtocolState protocolState;
		private final List<BCnProtocolResponsibleUserGroup> responsibleUserGroupList;

		/**
		 * Creates {@link BCcProtocolStateAndResponsibleUserGroups}
		 *
		 * @param aProtocolState The protocol state
		 * @param aResponsibleUserGroups Array of the responsible user groups
		 * @return Instance of {@link BCcProtocolStateAndResponsibleUserGroups}
		 */
		public static BCcProtocolStateAndResponsibleUserGroups create(
				BCnProtocolState aProtocolState,
				BCnProtocolResponsibleUserGroup... aResponsibleUserGroups) {
			return new BCcProtocolStateAndResponsibleUserGroups(aProtocolState, aResponsibleUserGroups);
		}

		/**
		 * Creates array of supported states - {@link BCcProtocolStateAndResponsibleUserGroups}
		 *
		 * @param aProtocolStates The protocol states
		 * @return the array of {@link BCcProtocolStateAndResponsibleUserGroups}
		 */
		public static BCcProtocolStateAndResponsibleUserGroups[] createSupportedStates(BCnProtocolState... aProtocolStates) {
			if (aProtocolStates == null || aProtocolStates.length == 0) {
				throw new IllegalArgumentException("Empty protocol states!");
			}

			return Stream.of(aProtocolStates)
					.map(BCcProtocolStateAndResponsibleUserGroups::new)
					.toArray(BCcProtocolStateAndResponsibleUserGroups[]::new);
		}

		/**
		 * Constructs {@link BCcProtocolStateAndResponsibleUserGroups}
		 *
		 * @param aProtocolState The protocol state
		 * @param aResponsibleUserGroups Array of the responsible user groups
		 */
		private BCcProtocolStateAndResponsibleUserGroups(
				BCnProtocolState aProtocolState,
				BCnProtocolResponsibleUserGroup... aResponsibleUserGroups) {
			super();
			if (aProtocolState == null) {
				throw new IllegalArgumentException("The protocol state is missing");
			}

			protocolState = aProtocolState;
			responsibleUserGroupList = aResponsibleUserGroups == null ? Collections.emptyList() : Arrays.asList(aResponsibleUserGroups);
		}

		/**
		 * @return the protocolState
		 */
		public BCnProtocolState getProtocolState() {
			return protocolState;
		}

		/**
		 * @return the responsibleUserGroups
		 */
		public List<BCnProtocolResponsibleUserGroup> getResponsibleUserGroupList() {
			return responsibleUserGroupList;
		}

	}

}
