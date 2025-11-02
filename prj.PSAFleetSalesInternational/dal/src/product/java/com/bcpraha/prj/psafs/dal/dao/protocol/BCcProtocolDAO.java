package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolAuthorizationPromoCodeFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiScoringGroupCarModelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationStatisticsType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCiProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCigdProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCcgdProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCcgdProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCigdProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCigdProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCigdScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCiProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisSourceDataItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisTreeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisSourceDataItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisTreeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.dal.dao.car.BCsCarModelDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcTransactionalQueryMerger;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgBonusProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolAccountingDefinitionLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAddLeaserMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCustomerSubsidiaryAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolForGridEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorForGridEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestForGridEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolValidityUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolAccountingDefinitionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolCarModelLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolDealerAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolDealerAccessLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolLeaserLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolPromoCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolPromoCodeLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolRequestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgOpportunityEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgOpportunityProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProfitabilityStudyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgPromoCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgPromoCodeGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgPromoCodeSubSubChannelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAccountingDefinitionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationInconsistencyForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionPromoCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionPromoCodeHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCreationDescriptorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCustomerSubsidiaryAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolDealerAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassOperationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolPromoCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolPromoCodeHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestSolicitationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisDataEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisKpiEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupChangeRequestCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupChangeRequestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringKpiEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringKpiValueEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgSubSubChannelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgSubSubChannelSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaRelationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.DateExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolDAO}
 * </p>
 * <p>
 * Description: protocol DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2020 9:46 AM
 */
@Repository
public class BCcProtocolDAO extends BCcCommonDAO implements BCiProtocolDAO {

	@Override
	public BCcPromoCodeGroupEO getPromoCodeGroup(BCcDataId aPromoCodeGroupId, LockMode aLockMode) {
		BCcPromoCodeGroupEO promoCodeGroupEO = resolveData(BCcPromoCodeGroupEO.class, aPromoCodeGroupId, aLockMode);
		return promoCodeGroupEO;
	}

	@Override
	public BCcPromoCodeGroupEO findPromoCodeGroup(String aPromoCodeGroupName) {

		BCcgPromoCodeGroupEOMetadata metadata = BCcgPromoCodeGroupEOMetadata.promoCodeGroup;
		HibernateQuery<BCcPromoCodeGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.promoCodeGroupName.eq(aPromoCodeGroupName));

		BCcPromoCodeGroupEO promoCodeGroupEO = findUniqueByQuery(query, false);
		return promoCodeGroupEO;
	}

	@Override
	public boolean resolveIsPromoCodeGroupReferenced(BCcDataId aPromoCodeGroupId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgPromoCodeEOMetadata.bCcPromoCodeEO1)),
				new ArrayList<>(Collections.singletonList(
						BCcgPromoCodeEOMetadata.bCcPromoCodeEO1.promoCodeGroup.promoCodeGroupId)),
				aPromoCodeGroupId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcPromoCodeGroupEO insertPromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroupEO) {
		BCcPromoCodeGroupEO promoCodeGroupEO = insertData(aPromoCodeGroupEO, true);
		return promoCodeGroupEO;
	}

	@Override
	public void deletePromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroupEO) {
		deleteData(aPromoCodeGroupEO);
	}

	@Override
	public List<BCcPromoCodeGroupEO> getPromoCodeGroupList(Boolean aIsActive, BCcDataId aIncludePromoCodeGroupId, String aSearchPattern) {
		BCcgPromoCodeGroupEOMetadata metadata = BCcgPromoCodeGroupEOMetadata.promoCodeGroup;
		HibernateQuery<BCcPromoCodeGroupEO> query = createDetachedQueryFrom(metadata);

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		if (aIncludePromoCodeGroupId != null) {
			booleanBuilder.or(metadata.promoCodeGroupId.eq(aIncludePromoCodeGroupId));
		}

		if (aIsActive != null) {
			booleanBuilder.or(metadata.active.eq(aIsActive));
		}

		if (booleanBuilder.hasValue()) {
			query.where(booleanBuilder.getValue());
		}

		if (aSearchPattern != null) {
			query.where(metadata.promoCodeGroupName.containsIgnoreCase(aSearchPattern));
		}

		query.orderBy(metadata.promoCodeGroupName.asc());
		return findAll(query);
	}

	@Override
	public List<BCiPromoCodeGroupItemOTO> getPromoCodeGroupItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcPromoCodeGroupForGridQueryBuilder queryBuilder = createPromoCodeGroupForGridQueryBuilder();

		HibernateQuery<BCiPromoCodeGroupItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiPromoCodeGroupItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getPromoCodeGroupItemCount(BCiDataFilterITO<?> aDataFilter) {

		BCcPromoCodeGroupForGridQueryBuilder queryBuilder = createPromoCodeGroupForGridQueryBuilder();

		HibernateQuery<BCiPromoCodeGroupItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcPromoCodeGroupForGridQueryBuilder createPromoCodeGroupForGridQueryBuilder() {
		BCcPromoCodeGroupForGridQueryBuilder queryBuilder = new BCcPromoCodeGroupForGridQueryBuilder();
		return queryBuilder;
	}

	@Override
	public BCcPromoCodeEO findPromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aPromoCodeReferenceDate) {

		BCcgPromoCodeEOMetadata metadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;
		HibernateQuery<BCcPromoCodeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.promoCode.eq(aPromoCode));

		query.where(metadata.validSince.loe(aPromoCodeReferenceDate));
		query.where(metadata.validUntil.goe(aPromoCodeReferenceDate));

		BCcPromoCodeEO promoCodeEO = findUniqueByQuery(query, false);
		return promoCodeEO;
	}

	@Override
	public BCcPromoCodeEO getPromoCode(BCcDataId aPromoCodeId, LockMode aLockMode) {
		BCcPromoCodeEO promoCodeEO = resolveData(BCcPromoCodeEO.class, aPromoCodeId, aLockMode);
		return promoCodeEO;
	}

	@Override
	public boolean resolveIsPromoCodeReferenced(BCcDataId aPromoCodeId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode,
						BCcgProtocolBaseConditionPromoCodeHistoryEOMetadata.protocolBaseConditionPromoCodeHistory,
						BCcgProtocolPromoCodeEOMetadata.protocolPromoCode,
						BCcgProtocolPromoCodeHistoryEOMetadata.protocolPromoCodeHistory,
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode.promoCode.promoCodeId,
						BCcgProtocolBaseConditionPromoCodeHistoryEOMetadata.protocolBaseConditionPromoCodeHistory.promoCode.promoCodeId,
						BCcgProtocolPromoCodeEOMetadata.protocolPromoCode.promoCode.promoCodeId,
						BCcgProtocolPromoCodeHistoryEOMetadata.protocolPromoCodeHistory.promoCode.promoCodeId,
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition.promoCode.promoCodeId)),
				aPromoCodeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public boolean resolveIsPromoCodeReferencedInProtocol(BCcDataId aProtocolBaseConditionId, BCcDataId aPromoCodeId) {

		BCcgProtocolPromoCodeEOMetadata metadata = BCcgProtocolPromoCodeEOMetadata.protocolPromoCode;
		HibernateQuery<BCcProtocolPromoCodeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));

		boolean exist = getExist(query);
		return exist;
	}

	@Override
	public BCcPromoCodeEO insertPromoCode(BCcPromoCodeEO aPromoCodeEO) {
		BCcPromoCodeEO promoCodeEO = insertData(aPromoCodeEO, true);
		return promoCodeEO;
	}

	@Override
	public void deletePromoCode(BCcPromoCodeEO aPromoCodeEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction,
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition),
				List.of(
						BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction.promoCode.promoCodeId,
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition.promoCode.promoCodeId),
				aPromoCodeEO.getPromoCodeId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aPromoCodeEO);
	}

	@Override
	public List<BCcPromoCodeEO> getPromoCodeList(
			BCcDataId aMarketMandantId,
			String aPromoCode,
			String aPromoCodeName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange) {

		HibernateQuery<BCcPromoCodeEO> query = createPromoCodeQuery(
				aMarketMandantId,
				aPromoCode,
				aPromoCodeName,
				aValidSinceDateRange,
				aValidUntilDateRange);

		List<BCcPromoCodeEO> promoCodeList = findAll(query);
		return promoCodeList;
	}

	@Override
	public List<BCcPromoCodeEO> getPromoCodeList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolLevel> aProtocolLevelCollection,
			BCnDataLifecycleState aState) {

		BCcgPromoCodeEOMetadata metadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;
		HibernateQuery<BCcPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aProtocolLevelCollection != null) {

			BCcgProtocolBaseConditionPromoCodeEOMetadata protocolBaseConditionPromoCodeMetadata = BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode;
			BCcgProtocolTypeEOMetadata protocolTypeEOMetadata = BCcgProtocolTypeEOMetadata.protocolType;

			HibernateQuery<BCcProtocolBaseConditionEO> protocolBaseConditionPromoCodeQuery = createDetachedQueryFrom(
					protocolBaseConditionPromoCodeMetadata);

			protocolBaseConditionPromoCodeQuery.join(
					protocolBaseConditionPromoCodeMetadata.protocolBaseCondition.protocolType,
					protocolTypeEOMetadata);

			protocolBaseConditionPromoCodeQuery.where(protocolBaseConditionPromoCodeMetadata.promoCode.eq(metadata));
			protocolBaseConditionPromoCodeQuery.where(BCsQueryPredicateUtils.createInPredicate(
					protocolTypeEOMetadata.protocolLevel,
					aProtocolLevelCollection,
					false));

			protocolBaseConditionPromoCodeQuery.select(protocolBaseConditionPromoCodeMetadata.protocolBaseConditionPromoCodeId);
			query.where(protocolBaseConditionPromoCodeQuery.exists());
		}

		if (aState != null) {
			query.where(metadata.state.eq(aState));
		}

		query.orderBy(metadata.promoCode.asc());
		query.orderBy(metadata.validSince.asc());

		List<BCcPromoCodeEO> promoCodeList = findAll(query);
		return promoCodeList;
	}

	@Override
	public long getPromoCodeCount(
			BCcDataId aMarketMandantId,
			String aPromoCode,
			String aPromoCodeName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange) {

		HibernateQuery<BCcPromoCodeEO> query = createPromoCodeQuery(
				aMarketMandantId,
				aPromoCode,
				aPromoCodeName,
				aValidSinceDateRange,
				aValidUntilDateRange);

		long promoCodeCount = getCount(query);
		return promoCodeCount;
	}

	private HibernateQuery<BCcPromoCodeEO> createPromoCodeQuery(
			BCcDataId aMarketMandantId,
			String aPromoCode,
			String aPromoCodeName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange) {

		BCcgPromoCodeEOMetadata metadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;
		HibernateQuery<BCcPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aPromoCode != null) {
			query.where(metadata.promoCode.eq(aPromoCode));
		}

		if (aPromoCodeName != null) {
			query.where(metadata.promoCodeName.eq(aPromoCodeName));
		}

		if (aValidSinceDateRange != null) {
			query.where(metadata.validSince.between(aValidSinceDateRange));
		}

		if (aValidUntilDateRange != null) {
			query.where(metadata.validUntil.between(aValidUntilDateRange));
		}

		query.orderBy(metadata.promoCodeName.asc());

		return query;
	}

	@Override
	public List<BCiPromoCodeItemOTO> getPromoCodeItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcPromoCodeForGridQueryBuilder queryBuilder = createPromoCodeForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiPromoCodeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiPromoCodeItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getPromoCodeItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcPromoCodeForGridQueryBuilder queryBuilder = createPromoCodeForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiPromoCodeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcPromoCodeForGridQueryBuilder createPromoCodeForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		BCcPromoCodeForGridQueryBuilder queryBuilder = new BCcPromoCodeForGridQueryBuilder(aMarketMandantCondition);
		return queryBuilder;
	}

	@Override
	public BCcPromoCodeHistoryEO insertPromoCodeHistory(BCcPromoCodeHistoryEO aPromoCodeHistoryEO) {
		BCcPromoCodeHistoryEO promoCodeHistoryEO = insertData(aPromoCodeHistoryEO, true);
		promoCodeHistoryEO.getPromoCodeEO().getPromoCodeHistoryCollection().add(promoCodeHistoryEO);
		return promoCodeHistoryEO;
	}

	/* Promo code - sub sub channel */

	@Override
	public BCcPromoCodeSubSubChannelEO findPromoCodeSubSubChannel(BCcDataId aPromoCodeId, BCcDataId aSubSubChannelId) {
		BCcgPromoCodeSubSubChannelEOMetadata metadata = BCcgPromoCodeSubSubChannelEOMetadata.promoCodeSubSubChannel;
		HibernateQuery<BCcPromoCodeSubSubChannelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		query.where(metadata.subSubChannel.subSubChannelId.eq(aSubSubChannelId));

		BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO = findUniqueByQuery(query, false);
		return promoCodeSubSubChannelEO;
	}

	@Override
	public BCcPromoCodeSubSubChannelEO insertPromoCodeSubSubChannel(BCcPromoCodeSubSubChannelEO aPromoCodeSubSubChannelEO) {
		BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO = insertData(aPromoCodeSubSubChannelEO, true);
		promoCodeSubSubChannelEO.getPromoCode().getPromoCodeSubSubChannelCollection().add(promoCodeSubSubChannelEO);
		return promoCodeSubSubChannelEO;
	}

	@Override
	public void deletePromoCodeSubSubChannel(BCcPromoCodeSubSubChannelEO aPromoCodeSubSubChannelEO) {
		aPromoCodeSubSubChannelEO.getPromoCode().getPromoCodeSubSubChannelCollection().remove(aPromoCodeSubSubChannelEO);
		deleteData(aPromoCodeSubSubChannelEO);
	}

	/* Sub sub channel */

	@Override
	public BCcSubSubChannelEO getSubSubChannel(BCcDataId aSubSubChannelId, LockMode aLockMode) {
		BCcSubSubChannelEO subSubChannelEO = resolveData(BCcSubSubChannelEO.class, aSubSubChannelId, aLockMode);
		return subSubChannelEO;
	}

	@Override
	public boolean resolveIsSubSubChannelReferenced(BCcDataId aSubSubChannelId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgPromoCodeSubSubChannelEOMetadata.promoCodeSubSubChannel,
						BCcgExternalProtocolAccountingDefinitionEOMetadata.externalProtocolAccountingDefinition)),
				new ArrayList<>(Arrays.asList(
						BCcgPromoCodeSubSubChannelEOMetadata.promoCodeSubSubChannel.subSubChannel.subSubChannelId,
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition.subSubChannel.subSubChannelId)),
				aSubSubChannelId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcSubSubChannelEO insertSubSubChannel(BCcSubSubChannelEO aSubSubChannelEO) {
		BCcSubSubChannelEO subSubChannelEO = insertData(aSubSubChannelEO, true);
		return subSubChannelEO;
	}

	@Override
	public void deleteSubSubChannel(BCcSubSubChannelEO aSubSubChannelEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition),
				List.of(
						BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition.subSubChannel.subSubChannelId),
				aSubSubChannelEO.getSubSubChannelId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aSubSubChannelEO);
	}

	@Override
	public List<BCcSubSubChannelEO> getSubSubChannelList(
			BCcDataId aMarketId,
			String aSubSubChannelName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			List<BCcDataId> aSubSubChannelIdList) {

		BCcgSubSubChannelEOMetadata metadata = BCcgSubSubChannelEOMetadata.subSubChannel;
		HibernateQuery<BCcSubSubChannelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (aSubSubChannelName != null) {
			query.where(metadata.subSubChannelName.eq(aSubSubChannelName));
		}

		if (aValidSinceDateRange != null) {
			query.where(metadata.validSince.between(aValidSinceDateRange));
		}

		if (aValidUntilDateRange != null) {
			query.where(metadata.validUntil.between(aValidUntilDateRange));
		}

		if (aSubSubChannelIdList != null) {
			query.where(metadata.subSubChannelId.in(aSubSubChannelIdList, false));
		}

		query.orderBy(metadata.subSubChannelName.asc());

		List<BCcSubSubChannelEO> promoCodeList = findAll(query);
		return promoCodeList;
	}

	@Override
	public List<BCiSubSubChannelItemOTO> getSubSubChannelItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSubSubChannelForGridQueryBuilder queryBuilder = createSubSubChannelForGridQueryBuilder(aMarketCondition);

		HibernateQuery<BCiSubSubChannelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiSubSubChannelItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getSubSubChannelItemCount(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSubSubChannelForGridQueryBuilder queryBuilder = createSubSubChannelForGridQueryBuilder(aMarketCondition);

		HibernateQuery<BCiSubSubChannelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcSubSubChannelForGridQueryBuilder createSubSubChannelForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		BCcSubSubChannelForGridQueryBuilder queryBuilder = new BCcSubSubChannelForGridQueryBuilder(aMarketCondition);
		return queryBuilder;
	}

	@Override
	public BCcSubSubChannelSequenceEO findOrCreateSubSubChannelNumberSequence(BCcDataId aMarketId) {
		BCcSubSubChannelSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgSubSubChannelSequenceEOMetadata.subSubChannelSequence,
				(HibernateQuery<BCcSubSubChannelSequenceEO> aQuery, BCcgSubSubChannelSequenceEOMetadata aMetadata) -> aQuery.where(aMetadata.market.marketId.eq(
						aMarketId)),
				() -> {
					Integer initialNumber = 1;
					BCcMarketEO marketEO = resolveData(BCcMarketEO.class, aMarketId, LockMode.NONE);

					BCcSubSubChannelSequenceEO subSubChannelSequenceEO = new BCcSubSubChannelSequenceEO();
					subSubChannelSequenceEO.setMarket(marketEO);
					subSubChannelSequenceEO.setNextSubSubChannelNumber(initialNumber);
					subSubChannelSequenceEO = insertData(subSubChannelSequenceEO, true);

					return subSubChannelSequenceEO;
				});

		return resultEO;
	}

	/* Protocol accounting definition */

	@Override
	public BCcProtocolAccountingDefinitionEO getProtocolAccountingDefinition(BCcDataId aProtocolAccountingDefinitionId, LockMode aLockMode) {
		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = resolveData(
				BCcProtocolAccountingDefinitionEO.class,
				aProtocolAccountingDefinitionId,
				aLockMode);
		return protocolAccountingDefinitionEO;
	}

	@Override
	public BCcProtocolAccountingDefinitionEO insertProtocolAccountingDefinition(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO) {
		BCcProtocolAccountingDefinitionEO protocolAccountingDefinitionEO = insertData(aProtocolAccountingDefinitionEO, true);
		return protocolAccountingDefinitionEO;
	}

	@Override
	public void deleteProtocolAccountingDefinition(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO) {
		deleteData(aProtocolAccountingDefinitionEO);
	}

	@Override
	public List<BCcProtocolAccountingDefinitionEO> getProtocolAccountingDefinitionList(
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange) {

		BCcgProtocolAccountingDefinitionEOMetadata metadata = BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition;
		HibernateQuery<BCcProtocolAccountingDefinitionEO> query = createProtocolAccountingDefinitionQuery(
				metadata,
				aPromoCodeId,
				aSubSubChannelId,
				aValidSinceDateRange,
				aValidUntilDateRange);

		List<BCcProtocolAccountingDefinitionEO> list = findAll(query);
		return list;
	}

	@Override
	public Date getMinimalProtocolAccountingDefinitionValidSince(
			BCcDataId aPromoCodeId, BCcDataId aSubSubChannelId, BCcDateRange aValidSinceDateRange, BCcDateRange aValidUntilDateRange) {

		BCcgProtocolAccountingDefinitionEOMetadata metadata = BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition;
		HibernateQuery<BCcProtocolAccountingDefinitionEO> query = createProtocolAccountingDefinitionQuery(
				metadata,
				aPromoCodeId,
				aSubSubChannelId,
				aValidSinceDateRange,
				aValidUntilDateRange);

		Date minimalValidSince = findUniqueByQuery(query.select(metadata.validSince.min()), false);

		return minimalValidSince;
	}

	@Override
	public Date getMaximalProtocolAccountingDefinitionValidUntil(
			BCcDataId aPromoCodeId, BCcDataId aSubSubChannelId, BCcDateRange aValidSinceDateRange, BCcDateRange aValidUntilDateRange) {
		BCcgProtocolAccountingDefinitionEOMetadata metadata = BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition;
		HibernateQuery<BCcProtocolAccountingDefinitionEO> query = createProtocolAccountingDefinitionQuery(
				metadata,
				aPromoCodeId,
				aSubSubChannelId,
				aValidSinceDateRange,
				aValidUntilDateRange);

		Date maximalValidUntil = findUniqueByQuery(query.select(metadata.validUntil.max()), false);

		return maximalValidUntil;
	}

	private HibernateQuery<BCcProtocolAccountingDefinitionEO> createProtocolAccountingDefinitionQuery(
			BCcgProtocolAccountingDefinitionEOMetadata aMetadata,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDateRange aValidSinceDateRage,
			BCcDateRange aValidUntilDateRage) {

		HibernateQuery<BCcProtocolAccountingDefinitionEO> query = createDetachedQueryFrom(aMetadata);

		if (aPromoCodeId != null) {
			query.where(aMetadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		if (aSubSubChannelId != null) {
			query.where(aMetadata.subSubChannel.subSubChannelId.eq(aSubSubChannelId));
		}

		if (aValidSinceDateRage != null) {
			query.where(aMetadata.validSince.between(aValidSinceDateRage));
		}
		if (aValidUntilDateRage != null) {
			query.where(aMetadata.validUntil.between(aValidUntilDateRage));
		}

		return query;
	}

	@Override
	public List<BCcDataId> getProtocolAccountingDefinitionIdList(BCcDataId aMarketMandantId) {
		BCcgProtocolAccountingDefinitionEOMetadata metadata = BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition;
		HibernateQuery<BCcProtocolAccountingDefinitionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgPromoCodeEOMetadata promoCodeMetadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;
			query.join(metadata.promoCode, promoCodeMetadata);

			query.where(promoCodeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		List<BCcDataId> list = findAll(query.select(metadata.protocolAccountingDefinitionId));
		return list;
	}

	@Override
	public BCcExternalProtocolAccountingDefinitionEO getExternalProtocolAccountingDefinition(
			BCcDataId aExternalProtocolAccountingDefinitionId,
			LockMode aLockMode) {
		BCcExternalProtocolAccountingDefinitionEO externalProtocolAccountingDefinitionEO = resolveData(
				BCcExternalProtocolAccountingDefinitionEO.class,
				aExternalProtocolAccountingDefinitionId,
				aLockMode);
		return externalProtocolAccountingDefinitionEO;
	}

	@Override
	public List<BCiProtocolAccountingDefinitionFlatItemOTO> getProtocolAccountingDefinitionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolAccountingDefinitionForGridQueryBuilder queryBuilder = createProtocolAccountingDefinitionForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolAccountingDefinitionFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolAccountingDefinitionItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolAccountingDefinitionForGridQueryBuilder queryBuilder = createProtocolAccountingDefinitionForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		/* Replacement of the default getProjectionId - the unique id is protocolAccountingDefinitionIdent (String) */
		query.select(queryBuilder.getMetadata().protocolAccountingDefinitionIdent);

		Long count = this.getCount(query);
		return count;
	}

	private BCcProtocolAccountingDefinitionForGridQueryBuilder createProtocolAccountingDefinitionForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcProtocolAccountingDefinitionForGridQueryBuilder(aMarketMandantCondition);
	}

	@Override
	public Map<BCcPromoCodeSubSubChannelEO, BCcProtocolAccountingDefinitionEO> getProtocolAccountingDefinitionMap(
			BCcDataId aMarketId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Date aReferenceDate) {

		BCcgPromoCodeSubSubChannelEOMetadata metadata = BCcgPromoCodeSubSubChannelEOMetadata.promoCodeSubSubChannel;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aReferenceDate == null) {
			throw new IllegalArgumentException("Reference date can not be null!");
		}

		BCcgPromoCodeEOMetadata promoCodeMetadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;
		query.join(metadata.promoCode, promoCodeMetadata);

		if (aMarketId != null || aMarketMandantCondition != null) {

			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.join(promoCodeMetadata.marketMandant, marketMandantMetadata);

			if (aMarketId != null) {
				query.where(marketMandantMetadata.market.marketId.eq(aMarketId));
			}
			if (aMarketMandantCondition != null) {
				BCsCommonDaoUtils.appendMarketMandantCondition(
						query,
						aMarketMandantCondition,
						marketMandantMetadata.market.marketId,
						marketMandantMetadata.mandant.mandantId,
						marketMandantMetadata.marketMandantId);
			}
		}

		BCcgSubSubChannelEOMetadata subSubChannelMetadata = BCcgSubSubChannelEOMetadata.subSubChannel;
		query.join(metadata.subSubChannel, subSubChannelMetadata);

		query.where(promoCodeMetadata.validSince.loe(aReferenceDate));
		query.where(promoCodeMetadata.validUntil.goe(aReferenceDate));

		query.where(subSubChannelMetadata.validSince.loe(aReferenceDate));
		query.where(subSubChannelMetadata.validUntil.goe(aReferenceDate));

		BCcgProtocolAccountingDefinitionEOMetadata protocolAccountingDefinitionMetadata = BCcgProtocolAccountingDefinitionEOMetadata.protocolAccountingDefinition;
		query.leftJoin(protocolAccountingDefinitionMetadata).on(Expressions.allOf(
				protocolAccountingDefinitionMetadata.subSubChannel.eq(subSubChannelMetadata),
				protocolAccountingDefinitionMetadata.promoCode.eq(promoCodeMetadata),
				protocolAccountingDefinitionMetadata.validSince.loe(aReferenceDate),
				protocolAccountingDefinitionMetadata.validUntil.goe(aReferenceDate)));

		List<Tuple> tupleList = findAll(query.select(Projections.tuple(metadata, protocolAccountingDefinitionMetadata)));

		Map<BCcPromoCodeSubSubChannelEO, BCcProtocolAccountingDefinitionEO> map = tupleList.stream()
				.collect(HashMap::new, (m, v) -> m.put(v.get(metadata), v.get(protocolAccountingDefinitionMetadata)), HashMap::putAll);
		return map;
	}

	@Override
	public BCcExternalProtocolAccountingDefinitionEO insertExternalProtocolAccountingDefinition(BCcExternalProtocolAccountingDefinitionEO aExternalProtocolAccountingDefinitionEO) {
		BCcExternalProtocolAccountingDefinitionEO externalProtocolAccountingDefinitionEO = insertData(
				aExternalProtocolAccountingDefinitionEO,
				true);
		externalProtocolAccountingDefinitionEO.getProtocolAccountingDefinition().getExternalProtocolAccountingDefinitionCollection().add(
				externalProtocolAccountingDefinitionEO);
		return externalProtocolAccountingDefinitionEO;
	}

	@Override
	public List<BCcDataId> getExternalProtocolAccountingDefinitionIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolAccountingDefinitionEOMetadata metadata = BCcgExternalProtocolAccountingDefinitionEOMetadata.externalProtocolAccountingDefinition;
		HibernateQuery<BCcExternalProtocolAccountingDefinitionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgPromoCodeEOMetadata promoCodeMetadata = BCcgPromoCodeEOMetadata.bCcPromoCodeEO1;

			query.innerJoin(metadata.protocolAccountingDefinition.promoCode, promoCodeMetadata);
			query.where(promoCodeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolAccountingDefinitionId));
		return result;
	}

	@Override
	public BCcExternalProtocolAccountingDefinitionLogEO insertExternalProtocolAccountingDefinitionLog(
			BCcExternalProtocolAccountingDefinitionLogEO aExternalProtocolAccountingDefinitionLogEO) {
		BCcExternalProtocolAccountingDefinitionLogEO externalProtocolAccountingDefinitionLogEO = insertData(
				aExternalProtocolAccountingDefinitionLogEO,
				true);
		externalProtocolAccountingDefinitionLogEO.getExternalProtocolAccountingDefinition().getExternalLogCollection().add(
				externalProtocolAccountingDefinitionLogEO);

		return externalProtocolAccountingDefinitionLogEO;
	}

	@Override
	public void deleteExternalProtocolAccountingDefinitionLog(BCcExternalProtocolAccountingDefinitionLogEO aExternalProtocolAccountingDefinitionLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolAccountingDefinitionLogEO.getExternalProtocolAccountingDefinition(),
				aExternalProtocolAccountingDefinitionLogEO);
		deleteData(aExternalProtocolAccountingDefinitionLogEO);
	}

	@Override
	public BCcProtocolTypeEO getProtocolType(BCcDataId aProtocolTypeId, LockMode aLockMode) {
		BCcProtocolTypeEO protocolTypeEO = resolveData(BCcProtocolTypeEO.class, aProtocolTypeId, aLockMode);
		return protocolTypeEO;
	}

	@Override
	public BCcProtocolTypeEO findProtocolType(BCcDataId aMarketMandantId, String aProtocolTypeCode) {

		BCcgProtocolTypeEOMetadata metadata = BCcgProtocolTypeEOMetadata.protocolType;
		HibernateQuery<BCcProtocolTypeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.protocolTypeCode.eq(aProtocolTypeCode));

		BCcProtocolTypeEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public boolean resolveIsProtocolTypeReferenced(BCcDataId aProtocolTypeId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition)),
				new ArrayList<>(Collections.singletonList(
						BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition.protocolType.protocolTypeId)),
				aProtocolTypeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcProtocolTypeEO insertProtocolType(BCcProtocolTypeEO aProtocolTypeEO) {
		BCcProtocolTypeEO protocolTypeEO = insertData(aProtocolTypeEO, true);
		return protocolTypeEO;
	}

	@Override
	public void deleteProtocolType(BCcProtocolTypeEO aProtocolTypeEO) {
		deleteData(aProtocolTypeEO);
	}

	@Override
	public List<BCcProtocolTypeEO> getProtocolTypeList(BCcDataId aMarketMandantId, String aProtocolTypeName) {

		HibernateQuery<BCcProtocolTypeEO> query = createProtocolTypeQuery(aMarketMandantId, aProtocolTypeName);
		List<BCcProtocolTypeEO> protocolTypeList = findAll(query);
		return protocolTypeList;
	}

	@Override
	public long getProtocolTypeCount(BCcDataId aMarketMandantId, String aProtocolTypeName) {

		HibernateQuery<BCcProtocolTypeEO> query = createProtocolTypeQuery(aMarketMandantId, aProtocolTypeName);
		long protocolTypeCount = getCount(query);
		return protocolTypeCount;
	}

	private HibernateQuery<BCcProtocolTypeEO> createProtocolTypeQuery(BCcDataId aMarketMandantId, String aProtocolTypeName) {

		BCcgProtocolTypeEOMetadata metadata = BCcgProtocolTypeEOMetadata.protocolType;
		HibernateQuery<BCcProtocolTypeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aProtocolTypeName != null) {
			query.where(metadata.protocolTypeName.eq(aProtocolTypeName));
		}

		return query;
	}

	@Override
	public List<BCcProtocolTypeEO> getProtocolTypeList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			String aSearchPattern) {

		BCcgProtocolTypeEOMetadata metadata = BCcgProtocolTypeEOMetadata.protocolType;
		HibernateQuery<BCcProtocolTypeEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(query, aMarketMandantCondition, metadata.marketMandant, null);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.originType, aOriginTypeCollection, false));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			query.where(metadata.protocolTypeName.containsIgnoreCase(aSearchPattern));
		}

		List<BCcProtocolTypeEO> protocolTypeList = findAll(query);
		return protocolTypeList;
	}

	@Override
	public List<BCcProtocolTypeEO> getProtocolTypeList(
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCnProtocolCarModelSetType aCarModelSetType,
			Boolean aActive,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection) {

		BCcgProtocolTypeEOMetadata metadata = BCcgProtocolTypeEOMetadata.protocolType;
		HibernateQuery<BCcProtocolTypeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.originType, aOriginTypeCollection, false));
		}

		if (aProtocolLevel != null) {
			query.where(metadata.protocolLevel.eq(aProtocolLevel));
		}
		if (aProtocolSalesType != null) {
			query.where(metadata.protocolSalesType.eq(aProtocolSalesType));
		}
		if (aCarModelSetType != null) {
			query.where(metadata.carModelSetType.eq(aCarModelSetType));
		}

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		if (aProtocolBaseConditionReferenceDate != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			HibernateQuery<BCcProtocolBaseConditionEO> protocolBaseConditionQuery = createDetachedQueryFrom(protocolBaseConditionMetadata);

			protocolBaseConditionQuery.where(protocolBaseConditionMetadata.protocolType.protocolTypeId.eq(metadata.protocolTypeId));
			protocolBaseConditionQuery.where(protocolBaseConditionMetadata.validSince.loe(aProtocolBaseConditionReferenceDate));
			protocolBaseConditionQuery.where(protocolBaseConditionMetadata.validUntil.goe(aProtocolBaseConditionReferenceDate));

			if (aProtocolBaseConditionStateCollection != null) {
				protocolBaseConditionQuery.where(BCsQueryPredicateUtils.createInPredicate(
						protocolBaseConditionMetadata.state,
						aProtocolBaseConditionStateCollection,
						false));
			}

			protocolBaseConditionQuery.select(protocolBaseConditionMetadata.protocolBaseConditionId);
			query.where(protocolBaseConditionQuery.exists());
		}

		query.orderBy(metadata.protocolTypeName.asc());

		List<BCcProtocolTypeEO> protocolTypeList = findAll(query);
		return protocolTypeList;
	}

	@Override
	public List<BCiProtocolTypeItemOTO> getProtocolTypeItemList(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolTypeForGridQueryBuilder queryBuilder = createProtocolTypeForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiProtocolTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolTypeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolTypeItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolTypeForGridQueryBuilder queryBuilder = createProtocolTypeForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiProtocolTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcProtocolTypeForGridQueryBuilder createProtocolTypeForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcProtocolTypeForGridQueryBuilder(aMarketMandantCondition);
	}

	@Override
	public BCcProtocolBaseConditionEO getProtocolBaseCondition(
			BCcDataId aProtocolBaseConditionId,
			LockMode aLockMode) {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveData(BCcProtocolBaseConditionEO.class, aProtocolBaseConditionId, aLockMode);
		return protocolBaseConditionEO;
	}

	@Override
	public boolean resolveIsProtocolBaseConditionReferenced(BCcDataId aProtocolBaseConditionId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolEOMetadata.protocol,
						BCcgProtocolCarModelEOMetadata.protocolCarModel,
						BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel,
						BCcgScoringGroupProtocolBaseConditionEOMetadata.scoringGroupProtocolBaseCondition)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolEOMetadata.protocol.protocolBaseCondition.protocolBaseConditionId,
						BCcgProtocolCarModelEOMetadata.protocolCarModel.protocolBaseConditionCarModel.protocolBaseCondition.protocolBaseConditionId,
						BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel.protocolBaseConditionCarModel.protocolBaseCondition.protocolBaseConditionId,
						BCcgScoringGroupProtocolBaseConditionEOMetadata.scoringGroupProtocolBaseCondition.protocolBaseCondition.protocolBaseConditionId)),
				aProtocolBaseConditionId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcProtocolBaseConditionEO findProtocolBaseCondition(BCcDataId aProtocolTypeId, Date aProtocolBaseConditionReferenceDate) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolType.protocolTypeId.eq(aProtocolTypeId));
		query.where(metadata.validSince.loe(aProtocolBaseConditionReferenceDate));
		query.where(metadata.validUntil.goe(aProtocolBaseConditionReferenceDate));
		query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, BCnProtocolBaseConditionState.getReleasedStateSet(), false));

		BCcProtocolBaseConditionEO protocolBaseConditionEO = findUniqueByQuery(query, false);
		return protocolBaseConditionEO;
	}

	@Override
	public BCcProtocolBaseConditionEO findProtocolBaseCondition(
			BCcDataId aMarketMandantId,
			String aProtocolBaseConditionCode) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.protocolBaseConditionCode.eq(aProtocolBaseConditionCode));

		BCcProtocolBaseConditionEO protocolBaseConditionEO = findUniqueByQuery(query, false);
		return protocolBaseConditionEO;
	}

	@Override
	public List<BCcProtocolBaseConditionEO> getProtocolBaseConditionList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeList,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection) {

		HibernateQuery<BCcProtocolBaseConditionEO> query = createProtocolBaseConditionQuery(
				aMarketMandantId,
				null,
				aProtocolTypeId,
				aProtocolLevel,
				aProtocolSalesType,
				aPromoCodeList,
				aProtocolBaseConditionReferenceDate,
				aProtocolBaseConditionStateCollection);

		List<BCcProtocolBaseConditionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public long getProtocolBaseConditionCount(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeList,
			Date aProtocolBaseConditionReferenceDate) {

		HibernateQuery<BCcProtocolBaseConditionEO> query = createProtocolBaseConditionQuery(
				aMarketMandantId,
				null,
				aProtocolTypeId,
				aProtocolLevel,
				aProtocolSalesType,
				aPromoCodeList,
				aProtocolBaseConditionReferenceDate,
				null);

		long resultCount = getCount(query);
		return resultCount;
	}

	private HibernateQuery<BCcProtocolBaseConditionEO> createProtocolBaseConditionQuery(
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aDataOriginTypeCollection,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeList,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aDataOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.originType, aDataOriginTypeCollection, false));
		}
		if (aProtocolTypeId != null) {
			query.where(metadata.protocolType.protocolTypeId.eq(aProtocolTypeId));
		}
		if (aProtocolLevel != null) {
			query.where(metadata.protocolType.protocolLevel.eq(aProtocolLevel));
		}
		if (aProtocolSalesType != null) {
			query.where(metadata.protocolType.protocolSalesType.eq(aProtocolSalesType));
		}
		if (aProtocolBaseConditionReferenceDate != null) {
			query.where(metadata.validSince.loe(aProtocolBaseConditionReferenceDate));
			query.where(metadata.validUntil.goe(aProtocolBaseConditionReferenceDate));
		}
		if (aPromoCodeList != null) {
			BCcgProtocolBaseConditionPromoCodeEOMetadata promoCodeMetadata = BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(promoCodeMetadata);

			subQuery.where(promoCodeMetadata.promoCode.promoCodeId.in(aPromoCodeList, false));
			subQuery.where(promoCodeMetadata.protocolBaseCondition.eq(metadata));

			query.where(subQuery.select(promoCodeMetadata.protocolBaseConditionPromoCodeId).exists());
		}
		if (aProtocolBaseConditionStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, aProtocolBaseConditionStateCollection, false));
		}

		return query;
	}

	@Override
	public BCcProtocolBaseConditionEO findLastReleasedProtocolBaseCondition(BCcDataId aProtocolTypeId, Date aMaximalValidUntil) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolType.protocolTypeId.eq(aProtocolTypeId));
		query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, BCnProtocolBaseConditionState.getReleasedStateSet(), false));

		if (aMaximalValidUntil != null) {
			query.where(metadata.validUntil.loe(aMaximalValidUntil));
		}

		query.orderBy(metadata.validSince.desc());

		query.limit(1);

		BCcProtocolBaseConditionEO result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCcProtocolBaseConditionEO> getProtocolBaseConditionList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCcDateRange aValidSinceRange,
			BCcDateRange aValidUntilRange,
			BCcDataId aCarModelSetId,
			Collection<BCcDataId> aCarModelIdCollection,
			Boolean aProtocolSpecificCarModels,
			Boolean aAssignedToScoringGroup,
			BCcDataId aScoringGroupId,
			Boolean aIsLastProtocolBaseCondition,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection,
			Collection<BCcDataId> aExcludedProtocolTypeIdCollection) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aProtocolTypeId != null) {
			query.where(metadata.protocolType.protocolTypeId.eq(aProtocolTypeId));
		}
		if (aProtocolLevel != null) {
			query.where(metadata.protocolType.protocolLevel.eq(aProtocolLevel));
		}
		if (aProtocolSalesType != null) {
			query.where(metadata.protocolType.protocolSalesType.eq(aProtocolSalesType));
		}
		if (aValidSinceRange != null) {
			query.where(metadata.validSince.between(aValidSinceRange));
		}
		if (aValidUntilRange != null) {
			query.where(metadata.validUntil.between(aValidUntilRange));
		}

		if (aCarModelSetId != null) {
			query.where(metadata.carModelSet.carModelSetId.eq(aCarModelSetId));
		}

		if (aIsLastProtocolBaseCondition != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = new BCcgProtocolBaseConditionEOMetadata("pbc");
			HibernateQuery<BCcProtocolBaseConditionEO> subQuery = createDetachedQueryFrom(protocolBaseConditionMetadata);

			subQuery.where(protocolBaseConditionMetadata.protocolType.eq(metadata.protocolType));
			subQuery.where(protocolBaseConditionMetadata.protocolBaseConditionId.eq(metadata.protocolBaseConditionId).not());
			subQuery.where(protocolBaseConditionMetadata.validUntil.goe(metadata.validUntil));

			if (aIsLastProtocolBaseCondition) {
				query.where(subQuery.notExists());
			}
			else {
				query.where(subQuery.exists());
			}
		}

		if (aScoringGroupId != null) {
			BCcgScoringGroupProtocolBaseConditionEOMetadata scoringGroupProtocolBaseConditionMetadata = new BCcgScoringGroupProtocolBaseConditionEOMetadata(
					"sgpbc1");
			HibernateQuery<?> subQuery = createDetachedQueryFrom(scoringGroupProtocolBaseConditionMetadata);
			subQuery.where(scoringGroupProtocolBaseConditionMetadata.protocolBaseCondition.eq(metadata));
			subQuery.where(scoringGroupProtocolBaseConditionMetadata.scoringGroupProtocolType.scoringGroup.scoringGroupId.eq(aScoringGroupId));

			query.where(subQuery.exists());
		}

		if (aAssignedToScoringGroup != null) {
			BCcgScoringGroupProtocolBaseConditionEOMetadata scoringGroupProtocolBaseConditionMetadata = new BCcgScoringGroupProtocolBaseConditionEOMetadata(
					"sgpbc2");
			HibernateQuery<?> subQuery = createDetachedQueryFrom(scoringGroupProtocolBaseConditionMetadata);
			subQuery.where(scoringGroupProtocolBaseConditionMetadata.protocolBaseCondition.eq(metadata));

			if (aAssignedToScoringGroup) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		if (aCarModelIdCollection != null) {

			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			HibernateQuery<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelQuery = createDetachedQueryFrom(
					protocolBaseConditionCarModelMetadata);
			protocolBaseConditionCarModelQuery.where(protocolBaseConditionCarModelMetadata.carModel.carModelId.in(aCarModelIdCollection, false));
			protocolBaseConditionCarModelQuery.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.eq(metadata));

			if (aProtocolSpecificCarModels != null) {
				if (aProtocolSpecificCarModels) {
					protocolBaseConditionCarModelQuery.where(protocolBaseConditionCarModelMetadata.protocol.isNotNull());
				}
				else {
					protocolBaseConditionCarModelQuery.where(protocolBaseConditionCarModelMetadata.protocol.isNull());
				}
			}

			query.where(protocolBaseConditionCarModelQuery.exists());
		}
		else if (aProtocolSpecificCarModels != null) {
			throw new IllegalArgumentException("aProtocolSpecificCarModels must be null");
		}
		if (aProtocolBaseConditionStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, aProtocolBaseConditionStateCollection, false));
		}

		if (aExcludedProtocolTypeIdCollection != null && !aExcludedProtocolTypeIdCollection.isEmpty()) {
			query.where(metadata.protocolType.protocolTypeId.notIn(aExcludedProtocolTypeIdCollection));
		}

		query.orderBy(metadata.validSince.asc());

		List<BCcProtocolBaseConditionEO> protocolBaseConditionList = findAll(query);
		return protocolBaseConditionList;
	}

	@Override
	public Long getProtocolBaseConditionCount(BCcDataId aCarModelId) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelId != null) {
			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			query.innerJoin(metadata.protocolBaseConditionCarModelCollection, protocolBaseConditionCarModelMetadata);
			query.where(protocolBaseConditionCarModelMetadata.carModel.carModelId.eq(aCarModelId));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcProtocolBaseConditionEO insertProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCcProtocolBaseConditionEO insertedRecord = insertData(aProtocolBaseConditionEO, true);

		return insertedRecord;
	}

	@Override
	public void deleteProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolBaseConditionEO.getNextProtocolBaseCondition() != null) {
			aProtocolBaseConditionEO.getNextProtocolBaseCondition().setPreviousProtocolBaseCondition(null);
		}
		if (aProtocolBaseConditionEO.getPreviousProtocolBaseCondition() != null) {
			aProtocolBaseConditionEO.getPreviousProtocolBaseCondition().setNextProtocolBaseCondition(null);
		}
		deleteData(aProtocolBaseConditionEO);
	}

	@Override
	public List<BCcDataId> getProtocolBaseConditionIdList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aMinimalProtocolBaseConditionId,
			Integer aRecordCount) {

		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantIdCollection != null) {
			query.where(metadata.protocolType.marketMandant.marketMandantId.in(aMarketMandantIdCollection, false));
		}

		if (aMinimalProtocolBaseConditionId != null) {
			query.where(metadata.protocolBaseConditionId.gt(aMinimalProtocolBaseConditionId));
		}
		query.orderBy(metadata.protocolBaseConditionId.asc());

		List<BCcDataId> list = findAll(query.select(metadata.protocolBaseConditionId), null, aRecordCount);
		return list;
	}

	@Override
	public Long getProtocolBaseConditionCount(Collection<BCcDataId> aMarketMandantIdCollection) {
		BCcgProtocolBaseConditionEOMetadata metadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		HibernateQuery<BCcProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantIdCollection != null) {
			query.where(metadata.protocolType.marketMandant.marketMandantId.in(aMarketMandantIdCollection, false));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCiProtocolBaseConditionItemOTO> getProtocolBaseConditionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionForGridQueryBuilder queryBuilder = createProtocolBaseConditionForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiProtocolBaseConditionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolBaseConditionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolBaseConditionItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionForGridQueryBuilder queryBuilder = createProtocolBaseConditionForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiProtocolBaseConditionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolBaseConditionForGridQueryBuilder createProtocolBaseConditionForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		BCcProtocolBaseConditionForGridQueryBuilder queryBuilder = new BCcProtocolBaseConditionForGridQueryBuilder(aMarketMandantCondition);

		return queryBuilder;
	}

	@Override
	public Date getMinimalProtocolBaseConditionValidSince(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId) {

		BCcgProtocolBaseConditionPromoCodeEOMetadata metadata = BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode;
		HibernateQuery<BCcProtocolBaseConditionPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.promoCode.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aPromoCodeId != null) {
			query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		Date minimalValidSince = findUniqueByQuery(
				query.select(metadata.protocolBaseCondition.validSince.min()),
				false);

		return minimalValidSince;
	}

	@Override
	public Date getMaximalProtocolBaseConditionValidUntil(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId) {

		BCcgProtocolBaseConditionPromoCodeEOMetadata metadata = BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode;
		HibernateQuery<BCcProtocolBaseConditionPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.promoCode.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aPromoCodeId != null) {
			query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		Date maximalValidUntil = findUniqueByQuery(
				query.select(metadata.protocolBaseCondition.validUntil.max()),
				false);

		return maximalValidUntil;
	}

	@Override
	public BCcProtocolBaseConditionPromoCodeEO insertProtocolBaseConditionPromoCode(
			BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO) {

		BCcProtocolBaseConditionPromoCodeEO result = insertData(aProtocolBaseConditionPromoCodeEO, true);
		result.getProtocolBaseCondition().getProtocolBaseConditionPromoCodeCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolBaseConditionPromoCode(BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO) {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionPromoCodeEO.getProtocolBaseCondition();

		protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().remove(aProtocolBaseConditionPromoCodeEO);

		deleteData(aProtocolBaseConditionPromoCodeEO);
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionCarModelId,
			LockMode aLockMode) {
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = resolveData(
				BCcProtocolBaseConditionCarModelEO.class,
				aProtocolBaseConditionCarModelId,
				aLockMode);
		return protocolBaseConditionCarModelEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aMarketMandantId,
			String aProtocolBaseConditionCode,
			String aCarModelCode) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
		query.innerJoin(metadata.protocolBaseCondition.protocolType, protocolTypeMetadata);

		query.where(protocolTypeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.protocolBaseCondition.protocolBaseConditionCode.eq(aProtocolBaseConditionCode));
		query.where(metadata.carModel.carModelCode.eq(aCarModelCode));

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findUniqueByQuery(query, false);
		return protocolBaseConditionCarModelEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId, BCcDataId aCarModelId) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		query.where(metadata.carModel.carModelId.eq(aCarModelId));

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = findUniqueByQuery(query, false);
		return protocolBaseConditionCarModelEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aProtocolTypeId,
			Date aProtocolCarModelValidSince,
			BCcDataId aCarModelId,
			BCcDataId aProtocolId) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.protocolType.protocolTypeId.eq(aProtocolTypeId));
		query.where(metadata.protocolBaseCondition.validSince.loe(aProtocolCarModelValidSince));
		query.where(metadata.protocolBaseCondition.validUntil.goe(aProtocolCarModelValidSince));
		query.where(metadata.carModel.carModelId.eq(aCarModelId));

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}
		else {
			query.where(metadata.protocol.isNull());
		}

		BCcProtocolBaseConditionCarModelEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolBaseConditionCarModelEO insertProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO) {

		BCcProtocolBaseConditionCarModelEO result = insertData(aProtocolBaseConditionCarModelEO, true);
		result.getProtocolBaseCondition().getProtocolBaseConditionCarModelCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction),
				List.of(
						BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction.protocolBaseConditionCarModel.protocolBaseConditionCarModelId),
				aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionCarModelEO.getProtocolBaseCondition();
		protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().remove(aProtocolBaseConditionCarModelEO);

		deleteData(aProtocolBaseConditionCarModelEO);
	}

	@Override
	public boolean resolveIsProtocolBaseConditionCarModelUsed(BCcDataId aCarModelSetId, BCcDataId aCarModelId) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.carModelSet.carModelSetId.eq(aCarModelSetId));
		query.where(metadata.carModel.carModelId.eq(aCarModelId));

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		HibernateQuery<BCcProtocolCarModelEO> protocolCarModelSubQuery = createDetachedQueryFrom(protocolCarModelMetadata);

		protocolCarModelSubQuery.where(protocolCarModelMetadata.protocolBaseConditionCarModel.eq(metadata));
		booleanBuilder.or(protocolCarModelSubQuery.exists());

		BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		HibernateQuery<BCcProtocolRequestCarModelEO> protocolRequestCarModelSubQuery = createDetachedQueryFrom(protocolRequestCarModelMetadata);

		protocolRequestCarModelSubQuery.where(protocolRequestCarModelMetadata.protocolBaseConditionCarModel.eq(metadata));
		booleanBuilder.or(protocolRequestCarModelSubQuery.exists());

		BCcgProtocolCarModelHistoryEOMetadata protocolCarModelHistoryMetadata = BCcgProtocolCarModelHistoryEOMetadata.protocolCarModelHistory;
		HibernateQuery<BCcProtocolCarModelHistoryEO> protocolCarModelHistorySubQuery = createDetachedQueryFrom(protocolCarModelHistoryMetadata);

		protocolCarModelHistorySubQuery.where(protocolCarModelHistoryMetadata.protocolBaseConditionCarModel.eq(metadata));
		booleanBuilder.or(protocolCarModelHistorySubQuery.exists());

		BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;
		HibernateQuery<BCcProtocolCarModelTransactionEO> protocolCarModelTransactionSubQuery = createDetachedQueryFrom(
				protocolCarModelTransactionMetadata);

		protocolCarModelTransactionSubQuery.where(protocolCarModelTransactionMetadata.protocolBaseConditionCarModel.eq(metadata));
		booleanBuilder.or(protocolCarModelTransactionSubQuery.exists());

		BCcgProtocolSolicitationCarModelEOMetadata protocolSolicitationCarModelMetadata = BCcgProtocolSolicitationCarModelEOMetadata.protocolSolicitationCarModel;
		HibernateQuery<BCcProtocolSolicitationCarModelEO> protocolSolicitationCarModelSubQuery = createDetachedQueryFrom(
				protocolSolicitationCarModelMetadata);

		protocolSolicitationCarModelSubQuery.where(protocolSolicitationCarModelMetadata.protocolBaseConditionCarModel.eq(metadata));
		booleanBuilder.or(protocolSolicitationCarModelSubQuery.exists());

		query.where(booleanBuilder);

		return getExist(query);
	}

	@Override
	public boolean resolveIsProtocolBaseConditionCarModelReferenced(BCcDataId aProtocolBaseConditionCarModelId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelEOMetadata.protocolCarModel,
						BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel,
						BCcgProtocolCarModelHistoryEOMetadata.protocolCarModelHistory
				)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelEOMetadata.protocolCarModel.protocolBaseConditionCarModel.protocolBaseConditionCarModelId,
						BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel.protocolBaseConditionCarModel.protocolBaseConditionCarModelId,
						BCcgProtocolCarModelHistoryEOMetadata.protocolCarModelHistory.protocolBaseConditionCarModel.protocolBaseConditionCarModelId
				)),
				aProtocolBaseConditionCarModelId,
				getQueryDslTemplate());
		return referenced;
	}

	@Override
	public Integer resolveMaximalProtocolBaseConditionCarModelSortOrder(BCcDataId aProtocolBaseConditionId) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		Integer max = findUniqueByQuery(query.select(metadata.sortOrder.max()), false);
		return max;
	}

	@Override
	public List<BCcProtocolBaseConditionCarModelEO> getProtocolBaseConditionCarModelList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			Collection<BCcDataId> aProtocolBaseConditionIdCollection,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection,
			Collection<BCcDataId> aProtocolIdCollection,
			Collection<BCcDataId> aExcludedProtocolBaseConditionCarModelIdCollection,
			Collection<BCnCarModelType> aCarModelTypeCollection,
			BCnCarModelAttributeState aCarModelAttributeState,
			Boolean aSignificant,
			String aCarModelVersionCode,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			String aSearchPattern,
			boolean aOrderByCarModelSortOrder,
			Integer aRecordCount) {

		BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolTypeId != null) {
			query.where(metadata.protocolBaseCondition.protocolType.protocolTypeId.eq(aProtocolTypeId));
		}

		if (aProtocolBaseConditionIdCollection != null) {
			query.where(metadata.protocolBaseCondition.protocolBaseConditionId.in(aProtocolBaseConditionIdCollection, false));
		}

		if (aProtocolBaseConditionStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.protocolBaseCondition.state,
					aProtocolBaseConditionStateCollection,
					false));
		}

		if (aProtocolBaseConditionReferenceDate != null) {
			query.where(metadata.protocolBaseCondition.validSince.loe(aProtocolBaseConditionReferenceDate).and(metadata.protocolBaseCondition.validUntil.goe(
					aProtocolBaseConditionReferenceDate)));
		}

		if (aProtocolIdCollection != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			query.leftJoin(metadata.protocol, protocolMetadata);

			query.where(protocolMetadata.protocolId.isNull()
					.or(protocolMetadata.protocolId.in(aProtocolIdCollection, false)));
		}

		if (aExcludedProtocolBaseConditionCarModelIdCollection != null && !aExcludedProtocolBaseConditionCarModelIdCollection.isEmpty()) {
			query.where(metadata.protocolBaseConditionCarModelId.notIn(aExcludedProtocolBaseConditionCarModelIdCollection));
		}

		if (aMarketMandantId != null || aCarModelAttributeState != null || aSignificant != null || aCarModelVersionCode != null
				|| aCarModelAttributeConditionMap != null || aCarModelAttributeMap != null || aCarModelTypeCollection != null
				|| StringUtils.isNotEmpty(aSearchPattern)) {

			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
			query.innerJoin(metadata.carModel, carModelMetadata);

			if (aMarketMandantId != null) {
				query.where(carModelMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
			}

			if (aCarModelAttributeState != null) {
				query.where(carModelMetadata.state.eq(aCarModelAttributeState));
			}

			if (aSignificant != null) {
				query.where(carModelMetadata.significant.eq(aSignificant));
			}

			if (aCarModelVersionCode != null) {

				BCcgCarModelVersionEOMetadata carModelVersionMetadata = BCcgCarModelVersionEOMetadata.carModelVersion;
				HibernateQuery<Object> subQuery = createDetachedQueryFrom(carModelVersionMetadata);

				subQuery.where(carModelVersionMetadata.carModel.eq(carModelMetadata))
						.where(carModelVersionMetadata.externalCarModelVersion.carModelVersionCode.eq(aCarModelVersionCode));

				query.where(subQuery.exists());
			}

			if (aCarModelAttributeConditionMap != null) {
				BCsCarModelDaoUtils.appendCarModelVersionAttributeConditions(query, carModelMetadata, aCarModelAttributeConditionMap);
			}

			if (aCarModelAttributeMap != null) {
				BCsCarModelDaoUtils.appendCarModelAttributeValueConditions(query, carModelMetadata, aCarModelAttributeMap);
			}

			if (aCarModelTypeCollection != null) {
				query.where(BCsQueryPredicateUtils.createInPredicate(carModelMetadata.carModelType, aCarModelTypeCollection, false));
			}

			if (StringUtils.isNotEmpty(aSearchPattern)) {
				query.where(carModelMetadata.carModelVersionCode.startsWithIgnoreCase(aSearchPattern)
						.or(carModelMetadata.carModelName.containsIgnoreCase(aSearchPattern)));
			}
		}

		if (aOrderByCarModelSortOrder) {

			BCcgCarModelSetItemEOMetadata carModelSetItemMetadata = new BCcgCarModelSetItemEOMetadata("cmsi");

			query.leftJoin(carModelSetItemMetadata)
					.on(metadata.carModel.eq(carModelSetItemMetadata.carModel).and(metadata.protocolBaseCondition.carModelSet.eq(
							carModelSetItemMetadata.carModelSet)));

			query.orderBy(
					new CaseBuilder().when(carModelSetItemMetadata.sortOrder.isNull()).then(Integer.MAX_VALUE).otherwise(carModelSetItemMetadata.sortOrder).asc(),
					metadata.carModel.carModelName.asc(),
					metadata.protocolBaseCondition.validSince.desc());
		}

		List<BCcProtocolBaseConditionCarModelEO> list = findAll(query, null, aRecordCount);

		return list;
	}

	@Override
	public BCiProtocolBaseConditionCarModelFlatItemOTO getProtocolBaseConditionCarModelItem(
			BCcDataId aProtocolBaseConditionId, BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCcDataId aTransactionId) {

		BCcTransactionalQueryMerger<BCiProtocolBaseConditionCarModelFlatItemOTO, BCcProtocolBaseConditionCarModelForGridQueryBuilder> queryMerger = createProtocolBaseConditionCarModelForGridQueryMerger(
				aProtocolBaseConditionId);
		BCiProtocolBaseConditionCarModelFlatItemOTO protocolBaseConditionCarModelFlatItemOTO = queryMerger.executeItemQuery(
				aProtocolBaseConditionCarModelId,
				aProtocolBaseConditionCarModelTransactionId,
				aTransactionId,
				aQuery -> findUniqueByQuery(aQuery, false));
		return protocolBaseConditionCarModelFlatItemOTO;
	}

	@Override
	public List<BCiProtocolBaseConditionCarModelFlatItemOTO> getProtocolBaseConditionCarModelItemList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcTransactionalQueryMerger<BCiProtocolBaseConditionCarModelFlatItemOTO, BCcProtocolBaseConditionCarModelForGridQueryBuilder> queryMerger = createProtocolBaseConditionCarModelForGridQueryMerger(
				aProtocolBaseConditionId);

		List<BCiProtocolBaseConditionCarModelFlatItemOTO> list = queryMerger.executeListQuery(
				aTransactionId,
				this::findAll,
				aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolBaseConditionCarModelItemCount(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcTransactionalQueryMerger<BCiProtocolBaseConditionCarModelFlatItemOTO, BCcProtocolBaseConditionCarModelForGridQueryBuilder> queryMerger = createProtocolBaseConditionCarModelForGridQueryMerger(
				aProtocolBaseConditionId);
		Long count = queryMerger.executeCountQuery(aTransactionId, this::getCount, aDataFilter);
		return count;
	}

	private BCcTransactionalQueryMerger<BCiProtocolBaseConditionCarModelFlatItemOTO, BCcProtocolBaseConditionCarModelForGridQueryBuilder> createProtocolBaseConditionCarModelForGridQueryMerger(
			BCcDataId aProtocolBaseConditionId) {

		return new BCcTransactionalQueryMerger<>(
				(aBaseEntityId, aTransactionalEntityId, aQueryBuilderMode) -> new BCcProtocolBaseConditionCarModelForGridQueryBuilder(
						aProtocolBaseConditionId, aBaseEntityId, aTransactionalEntityId, aQueryBuilderMode),
				BCcProtocolBaseConditionCarModelForGridQueryBuilder.getDefaultSort(),
				BCcgdProtocolBaseConditionCarModelFlatItemOTO.class);
	}

	@Override
	public List<BCiCarModelVersionItemOTO> getProtocolBaseConditionCarModelVersionItemList(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder queryBuilder = createProtocolBaseConditionCarModelVersionForGridQueryBuilder(
				aProtocolBaseConditionCarModelId,
				aProtocolBaseConditionCarModelTransactionId);

		HibernateQuery<BCiCarModelVersionItemOTO> query = queryBuilder.buildQuery(
				null,
				aDataFilter,
				true,
				true);

		List<BCiCarModelVersionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolBaseConditionCarModelVersionItemCount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder queryBuilder = createProtocolBaseConditionCarModelVersionForGridQueryBuilder(
				aProtocolBaseConditionCarModelId,
				aProtocolBaseConditionCarModelTransactionId);

		HibernateQuery<BCiCarModelVersionItemOTO> query = queryBuilder.buildQuery(
				null,
				aDataFilter,
				false,
				false);

		Long count = getCount(query);
		return count;
	}

	private BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder createProtocolBaseConditionCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId) {

		if (aProtocolBaseConditionCarModelTransactionId != null) {
			BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = getProtocolBaseConditionCarModelTransaction(
					aProtocolBaseConditionCarModelTransactionId,
					LockMode.NONE);
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModel();
			if (protocolBaseConditionCarModelEO != null) {
				BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder queryBuilder = new BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder(
						protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
						protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModelTransactionId(),
						null);
				return queryBuilder;
			}
			else {
				BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder queryBuilder = new BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder(
						null,
						protocolBaseConditionCarModelTransactionEO.getProtocolBaseConditionCarModelTransactionId(),
						protocolBaseConditionCarModelTransactionEO.getCarModel().getCarModelId());
				return queryBuilder;
			}
		}

		BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder queryBuilder = new BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder(
				aProtocolBaseConditionCarModelId,
				null,
				null);
		return queryBuilder;
	}

	/* Protocol base condition car model transaction */

	@Override
	public BCcProtocolBaseConditionCarModelTransactionEO getProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			LockMode aLockMode) {
		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = resolveData(
				BCcProtocolBaseConditionCarModelTransactionEO.class,
				aProtocolBaseConditionCarModelTransactionId,
				aLockMode);
		return protocolBaseConditionCarModelTransactionEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelTransactionEO findProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCcgProtocolBaseConditionCarModelTransactionEOMetadata metadata = BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction;
		HibernateQuery<BCcProtocolBaseConditionCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseConditionCarModel.protocolBaseConditionCarModelId.eq(aProtocolBaseConditionCarModelId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = findUniqueByQuery(query, false);
		return protocolBaseConditionCarModelTransactionEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelTransactionEO findProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId) {

		BCcgProtocolBaseConditionCarModelTransactionEOMetadata metadata = BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction;
		HibernateQuery<BCcProtocolBaseConditionCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId).or(metadata.protocolBaseConditionCarModel.protocolBaseCondition.protocolBaseConditionId.eq(
				aProtocolBaseConditionId)));
		query.where(metadata.protocolBaseConditionCarModel.carModel.carModelId.eq(aCarModelId).or(metadata.carModel.carModelId.eq(aCarModelId)));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = findUniqueByQuery(query, false);
		return protocolBaseConditionCarModelTransactionEO;
	}

	@Override
	public BCcProtocolBaseConditionCarModelTransactionEO insertProtocolBaseConditionCarModelTransaction(
			BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO) {

		BCcProtocolBaseConditionCarModelTransactionEO protocolBaseConditionCarModelTransactionEO = insertData(
				aProtocolBaseConditionCarModelTransactionEO,
				true);
		return protocolBaseConditionCarModelTransactionEO;
	}

	@Override
	public void deleteProtocolBaseConditionCarModelTransaction(BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO) {
		deleteData(aProtocolBaseConditionCarModelTransactionEO);
	}

	@Override
	public List<BCcProtocolBaseConditionCarModelTransactionEO> getProtocolBaseConditionCarModelTransactionList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			Boolean aIsDeleted) {

		BCcgProtocolBaseConditionCarModelTransactionEOMetadata metadata = BCcgProtocolBaseConditionCarModelTransactionEOMetadata.protocolBaseConditionCarModelTransaction;
		HibernateQuery<BCcProtocolBaseConditionCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolBaseConditionId != null) {
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata1 = new BCcgProtocolBaseConditionEOMetadata("pbc1");
			query.leftJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata1);

			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = new BCcgProtocolBaseConditionCarModelEOMetadata(
					"pbm");
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata2 = new BCcgProtocolBaseConditionEOMetadata("pbc2");
			query.leftJoin(metadata.protocolBaseConditionCarModel, protocolBaseConditionCarModelMetadata);
			query.leftJoin(protocolBaseConditionCarModelMetadata.protocolBaseCondition, protocolBaseConditionMetadata2);

			query.where(protocolBaseConditionMetadata1.protocolBaseConditionId.eq(aProtocolBaseConditionId)
					.or(protocolBaseConditionMetadata2.protocolBaseConditionId.eq(aProtocolBaseConditionId)));
		}

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcProtocolBaseConditionCarModelTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcProtocolBaseConditionHistoryEO getProtocolBaseConditionHistory(
			BCcDataId aProtocolBaseConditionHistoryId, LockMode aLockMode) {
		BCcProtocolBaseConditionHistoryEO protocolBaseConditionHistoryEO = resolveData(
				BCcProtocolBaseConditionHistoryEO.class,
				aProtocolBaseConditionHistoryId,
				aLockMode);
		return protocolBaseConditionHistoryEO;
	}

	@Override
	public BCcProtocolBaseConditionHistoryEO insertProtocolBaseConditionHistory(BCcProtocolBaseConditionHistoryEO aProtocolBaseConditionHistoryEO) {
		BCcProtocolBaseConditionHistoryEO protocolBaseConditionHistoryEO = insertData(aProtocolBaseConditionHistoryEO, true);
		protocolBaseConditionHistoryEO.getProtocolBaseCondition().getProtocolBaseConditionHistoryCollection().add(protocolBaseConditionHistoryEO);
		return protocolBaseConditionHistoryEO;
	}

	@Override
	public BCcProtocolBaseConditionPromoCodeHistoryEO insertProtocolBaseConditionPromoCodeHistory(BCcProtocolBaseConditionPromoCodeHistoryEO aProtocolBaseConditionPromoCodeHistoryEO) {
		BCcProtocolBaseConditionPromoCodeHistoryEO protocolBaseConditionPromoCodeHistoryEO = insertData(
				aProtocolBaseConditionPromoCodeHistoryEO,
				true);
		protocolBaseConditionPromoCodeHistoryEO.getProtocolBaseConditionHistory().getProtocolBaseConditionPromoCodeHistoryCollection().add(
				protocolBaseConditionPromoCodeHistoryEO);
		return protocolBaseConditionPromoCodeHistoryEO;
	}

	/* Protocol base condition option */

	@Override
	public BCcProtocolBaseConditionOptionEO getProtocolBaseConditionOption(
			BCcDataId aProtocolBaseConditionOptionId,
			LockMode aLockMode) {
		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = resolveData(
				BCcProtocolBaseConditionOptionEO.class,
				aProtocolBaseConditionOptionId,
				aLockMode);
		return protocolBaseConditionOptionEO;
	}

	@Override
	public BCcProtocolBaseConditionOptionEO insertProtocolBaseConditionOption(BCcProtocolBaseConditionOptionEO aProtocolBaseConditionOptionEO) {
		BCcProtocolBaseConditionOptionEO protocolBaseConditionOptionEO = insertData(aProtocolBaseConditionOptionEO, true);

		protocolBaseConditionOptionEO.getProtocolBaseCondition().getProtocolBaseConditionOptionCollection().add(
				protocolBaseConditionOptionEO);

		return protocolBaseConditionOptionEO;
	}

	@Override
	public void deleteProtocolBaseConditionOption(BCcProtocolBaseConditionOptionEO aProtocolBaseConditionOptionEO) {
		aProtocolBaseConditionOptionEO.getProtocolBaseCondition().getProtocolBaseConditionOptionCollection().remove(
				aProtocolBaseConditionOptionEO);
		deleteData(aProtocolBaseConditionOptionEO);
	}

	@Override
	public List<BCiProtocolBaseConditionOptionItemOTO> getProtocolBaseConditionOptionItemList(
			BCcDataId aProtocolBaseConditionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionOptionForGridQueryBuilder queryBuilder = createProtocolBaseConditionOptionForGridQueryBuilder(
				aProtocolBaseConditionId);
		HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolBaseConditionOptionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolBaseConditionOptionItemCount(BCcDataId aProtocolBaseConditionId, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolBaseConditionOptionForGridQueryBuilder queryBuilder = createProtocolBaseConditionOptionForGridQueryBuilder(
				aProtocolBaseConditionId);
		HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolBaseConditionOptionForGridQueryBuilder createProtocolBaseConditionOptionForGridQueryBuilder(BCcDataId aProtocolBaseConditionId) {
		BCcProtocolBaseConditionOptionForGridQueryBuilder queryBuilder = new BCcProtocolBaseConditionOptionForGridQueryBuilder(
				aProtocolBaseConditionId);

		return queryBuilder;
	}

	/* Protocol base condition tco*/

	@Override
	public BCcProtocolBaseConditionTcoEO insertProtocolBaseConditionTco(BCcProtocolBaseConditionTcoEO aProtocolBaseConditionTcoEO) {
		BCcProtocolBaseConditionTcoEO protocolBaseConditionTcoEO = insertData(aProtocolBaseConditionTcoEO, true);

		protocolBaseConditionTcoEO.getProtocolBaseCondition().getProtocolBaseConditionTcoCollection().add(protocolBaseConditionTcoEO);

		return protocolBaseConditionTcoEO;
	}

	@Override
	public void deleteProtocolBaseConditionTco(BCcProtocolBaseConditionTcoEO aProtocolBaseConditionTcoEO) {
		aProtocolBaseConditionTcoEO.getProtocolBaseCondition().getProtocolBaseConditionTcoCollection().remove(aProtocolBaseConditionTcoEO);
		deleteData(aProtocolBaseConditionTcoEO);
	}

	/* Protocol base condition tco*/

	@Override
	public BCcProtocolBaseConditionCcbEO insertProtocolBaseConditionCcb(BCcProtocolBaseConditionCcbEO aProtocolBaseConditionCcbEO) {
		BCcProtocolBaseConditionCcbEO protocolBaseConditionCcbEO = insertData(aProtocolBaseConditionCcbEO, true);

		protocolBaseConditionCcbEO.getProtocolBaseCondition().getProtocolBaseConditionCcbCollection().add(protocolBaseConditionCcbEO);

		return protocolBaseConditionCcbEO;
	}

	@Override
	public void deleteProtocolBaseConditionCcb(BCcProtocolBaseConditionCcbEO aProtocolBaseConditionCcbEO) {
		aProtocolBaseConditionCcbEO.getProtocolBaseCondition().getProtocolBaseConditionCcbCollection().remove(aProtocolBaseConditionCcbEO);
		deleteData(aProtocolBaseConditionCcbEO);
	}

	/* Protocol base condition leaser*/

	@Override
	public BCcProtocolBaseConditionLeaserEO insertProtocolBaseConditionLeaser(BCcProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO) {
		BCcProtocolBaseConditionLeaserEO protocolBaseConditionLeaserEO = insertData(aProtocolBaseConditionLeaserEO, true);

		protocolBaseConditionLeaserEO.getProtocolBaseCondition().getProtocolBaseConditionLeaserCollection().add(protocolBaseConditionLeaserEO);

		return protocolBaseConditionLeaserEO;
	}

	@Override
	public void deleteProtocolBaseConditionLeaser(BCcProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO) {
		aProtocolBaseConditionLeaserEO.getProtocolBaseCondition().getProtocolBaseConditionLeaserCollection().remove(
				aProtocolBaseConditionLeaserEO);
		deleteData(aProtocolBaseConditionLeaserEO);
	}

	@Override
	public List<BCcProtocolBaseConditionLeaserEO> getProtocolBaseConditionLeaserList(BCcDataId aLeaserCustomerId) {
		BCcgProtocolBaseConditionLeaserEOMetadata metadata = BCcgProtocolBaseConditionLeaserEOMetadata.protocolBaseConditionLeaser;
		HibernateQuery<BCcProtocolBaseConditionLeaserEO> query = createDetachedQueryFrom(metadata);

		if (aLeaserCustomerId != null) {
			query.where(metadata.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}

		List<BCcProtocolBaseConditionLeaserEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getProtocolBaseConditionLeaserCount(BCcDataId aLeaserCustomerId) {
		BCcgProtocolBaseConditionLeaserEOMetadata metadata = BCcgProtocolBaseConditionLeaserEOMetadata.protocolBaseConditionLeaser;
		HibernateQuery<BCcProtocolBaseConditionLeaserEO> query = createDetachedQueryFrom(metadata);

		if (aLeaserCustomerId != null) {
			query.where(metadata.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}

		Long count = this.getCount(query);
		return count;
	}

	/* Scoring kpi  */

	@Override
	public BCcScoringKpiEO findScoringKpi(BCcDataId aMarketId, BCnScoringKpiType aScoringKpiType) {
		BCcgScoringKpiEOMetadata scoringKpiEOMetadata = BCcgScoringKpiEOMetadata.scoringKpi;
		HibernateQuery<BCcScoringKpiEO> query = createDetachedQueryFrom(scoringKpiEOMetadata);

		query.where(scoringKpiEOMetadata.market.marketId.eq(aMarketId));
		query.where(scoringKpiEOMetadata.scoringKpiType.eq(aScoringKpiType));

		BCcScoringKpiEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcScoringKpiEO getScoringKpi(BCcDataId aScoringKpiId, LockMode aLockMode) {
		BCcScoringKpiEO scoringKpiEO = resolveData(BCcScoringKpiEO.class, aScoringKpiId, aLockMode);
		return scoringKpiEO;
	}

	@Override
	public BCcScoringKpiEO insertScoringKpi(BCcScoringKpiEO aScoringKpiEO) {
		BCcScoringKpiEO scoringKpiEO = insertData(aScoringKpiEO, true);
		return scoringKpiEO;
	}

	/* Scoring kpi version */

	@Override
	public BCcScoringKpiVersionEO getScoringKpiVersion(BCcDataId aScoringKpiVersionId, LockMode aLockMode) {
		BCcScoringKpiVersionEO scoringKpiVersionEO = resolveData(BCcScoringKpiVersionEO.class, aScoringKpiVersionId, aLockMode);
		return scoringKpiVersionEO;
	}

	@Override
	public BCcScoringKpiVersionEO insertScoringKpiVersion(BCcScoringKpiVersionEO aScoringKpiVersionEO) {
		BCcScoringKpiVersionEO scoringKpiVersionEO = insertData(aScoringKpiVersionEO, true);
		scoringKpiVersionEO.getScoringKpi().getScoringKpiVersionCollection().add(scoringKpiVersionEO);
		return scoringKpiVersionEO;
	}

	/* Scoring kpi value */

	@Override
	public BCcScoringKpiValueEO findCurrentKpiValue(
			BCcDataId aMarketId,
			BCnScoringKpiType aScoringKpiType,
			int aVolume) {
		BCcgScoringKpiValueEOMetadata metadata = BCcgScoringKpiValueEOMetadata.scoringKpiValue;
		HibernateQuery<BCcScoringKpiValueEO> query = createDetachedQueryFrom(metadata);

		BCcgScoringKpiEOMetadata scoringKpiMetadata = BCcgScoringKpiEOMetadata.scoringKpi;

		query.join(scoringKpiMetadata).on(scoringKpiMetadata.currentScoringKpiVersion.eq(metadata.scoringKpiVersion).and(scoringKpiMetadata.scoringKpiType.eq(
				aScoringKpiType)));
		query.where(scoringKpiMetadata.market.marketId.eq(aMarketId));
		query.where(metadata.volumeTo.goe(aVolume));
		query.where(metadata.volumeFrom.loe(aVolume));

		BCcScoringKpiValueEO scoringKpiValueEO = findUniqueByQuery(query, false);
		return scoringKpiValueEO;
	}

	@Override
	public BCcScoringKpiValueEO getScoringKpiValue(BCcDataId aScoringKpiValueId, LockMode aLockMode) {
		BCcScoringKpiValueEO kpiValueEO = resolveData(BCcScoringKpiValueEO.class, aScoringKpiValueId, aLockMode);
		return kpiValueEO;
	}

	@Override
	public BCcScoringKpiValueEO insertScoringKpiValue(BCcScoringKpiValueEO aScoringKpiValueEO) {
		BCcScoringKpiValueEO scoringKpiValueEO = insertData(aScoringKpiValueEO, true);
		scoringKpiValueEO.getScoringKpiVersion().getScoringKpiValueCollection().add(scoringKpiValueEO);
		return scoringKpiValueEO;
	}

	@Override
	public List<BCiScoringKpiValueItemOTO> getScoringKpiValueItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcScoringKpiValueForGridQueryBuilder queryBuilder = new BCcScoringKpiValueForGridQueryBuilder(
				aMarketCondition);
		HibernateQuery<BCiScoringKpiValueItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		List<BCiScoringKpiValueItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getScoringKpiValueItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter) {
		BCcScoringKpiValueForGridQueryBuilder queryBuilder = new BCcScoringKpiValueForGridQueryBuilder(
				aMarketCondition);
		HibernateQuery<BCiScoringKpiValueItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);
		return count;
	}

	/* Scoring group */

	@Override
	public BCcScoringGroupEO getScoringGroup(BCcDataId aScoringGroupId, LockMode aLockMode) {
		BCcScoringGroupEO scoringGroupEO = resolveData(BCcScoringGroupEO.class, aScoringGroupId, aLockMode);
		return scoringGroupEO;
	}

	@Override
	public BCcScoringGroupEO insertScoringGroup(BCcScoringGroupEO aScoringGroupEO) {
		BCcScoringGroupEO scoringGroupEO = insertData(aScoringGroupEO, true);
		return scoringGroupEO;
	}

	@Override
	public void deleteScoringGroup(BCcScoringGroupEO aScoringGroupEO) {
		deleteData(aScoringGroupEO);
	}

	@Override
	public boolean resolveIsScoringGroupReferenced(BCcDataId aScoringGroupId) {
		return false;
	}

	@Override
	public List<BCcScoringGroupEO> getScoringGroupList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			Boolean aIsAutomaticScoringAllowed,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Integer aSolicitationOrder,
			Collection<BCnScoringGroupState> aScoringGroupStateCollection) {

		BCcgScoringGroupEOMetadata metadata = BCcgScoringGroupEOMetadata.scoringGroup;
		HibernateQuery<BCcScoringGroupEO> query = createDetachedQueryFrom(metadata);

		appendScoringGroupConditions(
				query,
				metadata,
				aMarketId,
				aMandantId,
				aMarketMandantIdCollection,
				aIsAutomaticScoringAllowed,
				aValidSinceDateRange,
				aValidUntilDateRange,
				null,
				aSolicitationOrder,
				aScoringGroupStateCollection);

		query.orderBy(metadata.solicitationOrder.asc());

		List<BCcScoringGroupEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getScoringGroupIdList(
			Boolean aIsAutomaticScoringAllowed,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Boolean aProtocolSolicitationAnalysisKpiExist,
			Collection<BCnScoringGroupState> aScoringGroupStateCollection) {

		BCcgScoringGroupEOMetadata metadata = BCcgScoringGroupEOMetadata.scoringGroup;
		HibernateQuery<BCcScoringGroupEO> query = createDetachedQueryFrom(metadata);

		appendScoringGroupConditions(
				query,
				metadata,
				null,
				null,
				null,
				aIsAutomaticScoringAllowed,
				aValidSinceDateRange,
				aValidUntilDateRange,
				aProtocolSolicitationAnalysisKpiExist,
				null,
				aScoringGroupStateCollection);

		List<BCcDataId> scoringGroupIdList = findAll(query.select(metadata.scoringGroupId));
		return scoringGroupIdList;
	}

	private void appendScoringGroupConditions(
			HibernateQuery<BCcScoringGroupEO> aQuery,
			BCcgScoringGroupEOMetadata aMetadata,
			BCcDataId aMarketId, BCcDataId aMandantId, Collection<BCcDataId> aMarketMandantIdCollection,
			Boolean aIsAutomaticScoringAllowed,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Boolean aProtocolSolicitationAnalysisKpiExist,
			Integer aSolicitationOrder,
			Collection<BCnScoringGroupState> aScoringGroupStateCollection) {

		if (aMarketId != null || aMandantId != null || aMarketMandantIdCollection != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			aQuery.join(aMetadata.marketMandant, marketMandantMetadata);

			if (aMarketId != null) {
				aQuery.where(marketMandantMetadata.market.marketId.eq(aMarketId));
			}
			if (aMandantId != null) {
				aQuery.where(marketMandantMetadata.mandant.mandantId.eq(aMandantId));
			}
			if (aMarketMandantIdCollection != null) {
				aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.marketMandant.marketMandantId, aMarketMandantIdCollection, false));
			}
		}
		if (aIsAutomaticScoringAllowed != null) {
			aQuery.where(aMetadata.isAutomaticScoringAllowed.eq(aIsAutomaticScoringAllowed));
		}
		if (aValidSinceDateRange != null) {
			aQuery.where(aMetadata.validSince.between(aValidSinceDateRange));
		}
		if (aValidUntilDateRange != null) {
			aQuery.where(aMetadata.validUntil.between(aValidUntilDateRange));
		}
		if (aProtocolSolicitationAnalysisKpiExist != null) {
			BCcgProtocolSolicitationAnalysisKpiEOMetadata protocolSolicitationAnalysisKpiMetadata = BCcgProtocolSolicitationAnalysisKpiEOMetadata.protocolSolicitationAnalysisKpi;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolSolicitationAnalysisKpiMetadata).select(
					protocolSolicitationAnalysisKpiMetadata.protocolSolicitationAnalysisKpiId);

			subQuery.where(protocolSolicitationAnalysisKpiMetadata.scoringGroup.eq(aMetadata));

			if (aProtocolSolicitationAnalysisKpiExist) {
				aQuery.where(subQuery.exists());
			}
			else {
				aQuery.where(subQuery.notExists());
			}
		}
		if (aSolicitationOrder != null) {
			aQuery.where(aMetadata.solicitationOrder.eq(aSolicitationOrder));
		}
		if (aScoringGroupStateCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.state, aScoringGroupStateCollection, false));
		}
	}

	@Override
	public List<BCiScoringGroupItemOTO> getScoringGroupItemList(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcScoringGroupForGridQueryBuilder queryBuilder = createScoringGroupForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiScoringGroupItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiScoringGroupItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getScoringGroupItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcScoringGroupForGridQueryBuilder queryBuilder = createScoringGroupForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiScoringGroupItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcScoringGroupForGridQueryBuilder createScoringGroupForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		BCcScoringGroupForGridQueryBuilder queryBuilder = new BCcScoringGroupForGridQueryBuilder(aMarketMandantCondition);
		return queryBuilder;
	}

	/* Scoring group change request */

	@Override
	public BCcScoringGroupChangeRequestEO getScoringGroupChangeRequest(BCcDataId aScoringGroupChangeRequestId, LockMode aLockMode) {
		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = resolveData(
				BCcScoringGroupChangeRequestEO.class,
				aScoringGroupChangeRequestId,
				aLockMode);
		return scoringGroupChangeRequestEO;
	}

	@Override
	public BCcScoringGroupChangeRequestEO insertScoringGroupChangeRequest(BCcScoringGroupChangeRequestEO aScoringGroupChangeRequestEO) {
		BCcScoringGroupChangeRequestEO scoringGroupChangeRequestEO = insertData(aScoringGroupChangeRequestEO, true);
		scoringGroupChangeRequestEO.getScoringGroup().getScoringGroupChangeRequestCollection().add(scoringGroupChangeRequestEO);
		return scoringGroupChangeRequestEO;
	}

	@Override
	public List<BCcScoringGroupChangeRequestEO> getScoringGroupChangeRequestList(
			BCcDataId aScoringGroupId,
			Collection<BCnScoringGroupChangeRequestState> aScoringGroupChangeRequestStateCollection) {

		BCcgScoringGroupChangeRequestEOMetadata metadata = BCcgScoringGroupChangeRequestEOMetadata.scoringGroupChangeRequest;
		HibernateQuery<BCcScoringGroupChangeRequestEO> query = createDetachedQueryFrom(metadata);

		if (aScoringGroupId != null) {
			query.where(metadata.scoringGroup.scoringGroupId.eq(aScoringGroupId));
		}
		if (aScoringGroupChangeRequestStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, aScoringGroupChangeRequestStateCollection, false));
		}

		List<BCcScoringGroupChangeRequestEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcScoringGroupChangeRequestCarModelEO getScoringGroupChangeRequestCarModel(
			BCcDataId aScoringGroupChangeRequestCarModelId,
			LockMode aLockMode) {

		BCcScoringGroupChangeRequestCarModelEO scoringGroupChangeRequestCarModelEO = resolveData(
				BCcScoringGroupChangeRequestCarModelEO.class,
				aScoringGroupChangeRequestCarModelId,
				aLockMode);

		return scoringGroupChangeRequestCarModelEO;
	}

	@Override
	public BCcScoringGroupChangeRequestCarModelEO findScoringGroupChangeRequestCarModel(
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aScoringGroupProtocolTypeId,
			BCcDataId aCarModelId) {

		BCcgScoringGroupChangeRequestCarModelEOMetadata scoringGroupChangeRequestCarModelMetadata =
				BCcgScoringGroupChangeRequestCarModelEOMetadata.scoringGroupChangeRequestCarModel;
		HibernateQuery<BCcScoringGroupChangeRequestCarModelEO> query = createDetachedQueryFrom(scoringGroupChangeRequestCarModelMetadata);

		query.where(scoringGroupChangeRequestCarModelMetadata.scoringGroupChangeRequest.scoringGroupChangeRequestId.eq(
				aScoringGroupChangeRequestId));

		query.where(scoringGroupChangeRequestCarModelMetadata.scoringGroupProtocolType.scoringGroupProtocolTypeId.eq(
				aScoringGroupProtocolTypeId));

		query.where(scoringGroupChangeRequestCarModelMetadata.carModel.carModelId.eq(aCarModelId));

		BCcScoringGroupChangeRequestCarModelEO scoringGroupChangeRequestCarModelEO = findUniqueByQuery(query, false);
		return scoringGroupChangeRequestCarModelEO;
	}

	@Override
	public BCcScoringGroupChangeRequestCarModelEO insertScoringGroupChangeRequestCarModel(
			BCcScoringGroupChangeRequestCarModelEO aScoringGroupChangeRequestCarModelEO) {

		BCcScoringGroupChangeRequestCarModelEO scoringGroupChangeRequestCarModelEO = insertData(
				aScoringGroupChangeRequestCarModelEO,
				true);
		scoringGroupChangeRequestCarModelEO.getScoringGroupChangeRequest().getScoringGroupChangeRequestCarModelCollection().add(
				scoringGroupChangeRequestCarModelEO);

		return scoringGroupChangeRequestCarModelEO;
	}

	@Override
	public void deleteScoringGroupChangeRequestCarModel(BCcScoringGroupChangeRequestCarModelEO aScoringGroupChangeRequestCarModelEO) {
		aScoringGroupChangeRequestCarModelEO.getScoringGroupChangeRequest().getScoringGroupChangeRequestCarModelCollection().remove(
				aScoringGroupChangeRequestCarModelEO);
		deleteData(aScoringGroupChangeRequestCarModelEO);
	}

	@Override
	public List<BCiScoringGroupCarModelItemOTO> getScoringGroupCarModelItemList(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcScoringGroupCarModelForGridQueryBuilder queryBuilder = new BCcScoringGroupCarModelForGridQueryBuilder(
				aScoringGroupId,
				aScoringGroupCarModelFieldDefinitionList);
		HibernateQuery<BCiScoringGroupCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		List<BCiScoringGroupCarModelItemOTO> list = findAll(query, aDataFilter);
		resolveScoringGroupCarModelItemList(list, aScoringGroupCarModelFieldDefinitionList, aScoringGroupId, aReferenceDate);
		return list;
	}

	@Override
	public Long getScoringGroupCarModelItemCount(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcScoringGroupCarModelForGridQueryBuilder queryBuilder = new BCcScoringGroupCarModelForGridQueryBuilder(
				aScoringGroupId,
				aScoringGroupCarModelFieldDefinitionList);
		HibernateQuery<BCiScoringGroupCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		Long count = this.getCount(query);
		return count;
	}

	private void resolveScoringGroupCarModelItemList(
			List<BCiScoringGroupCarModelItemOTO> aScoringGroupCarModelItemList,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCcDataId aScoringGroupId,
			Date aReferenceDate) {

		if (aScoringGroupCarModelItemList.isEmpty() || aScoringGroupCarModelFieldDefinitionList == null
				|| aScoringGroupCarModelFieldDefinitionList.isEmpty()) {
			return;
		}

		Map<BCcDataId, List<BCiProtocolBaseConditionCarModelItemOTO>> protocolBaseConditionCarModelMap;
		Map<BCcDataId, String> baseFieldDefinitionIdentMap = new HashMap<>();

		Set<BCcDataId> carModelIdSet = aScoringGroupCarModelItemList.stream().map(BCiScoringGroupCarModelItemOTO::getCarModelId).collect(
				Collectors.toSet());
		Set<BCcDataId> protocolTypeIdSet = new HashSet<>();

		aScoringGroupCarModelFieldDefinitionList.forEach(fieldDefinition -> {
			protocolTypeIdSet.add(fieldDefinition.getProtocolTypeId());
			baseFieldDefinitionIdentMap.put(fieldDefinition.getProtocolTypeId(), fieldDefinition.getFieldIndent());
		});

		BCcScoringGroupProtocolBaseConditionCarModelForGridQueryBuilder queryBuilder =
				new BCcScoringGroupProtocolBaseConditionCarModelForGridQueryBuilder(
						aScoringGroupId,
						aReferenceDate,
						carModelIdSet,
						protocolTypeIdSet);

		HibernateQuery<BCiProtocolBaseConditionCarModelItemOTO> query = queryBuilder.buildQuery(null, null, true, true);
		List<BCiProtocolBaseConditionCarModelItemOTO> list = findAll(query);

		protocolBaseConditionCarModelMap = list.stream().collect(Collectors.groupingBy(BCiProtocolBaseConditionCarModelItemOTO::getCarModelId));
		aScoringGroupCarModelItemList.forEach(scoringGroupCarModelItemOTO -> {
			BCcDataId carModelId = scoringGroupCarModelItemOTO.getCarModelId();
			List<BCiProtocolBaseConditionCarModelItemOTO> carModelItemOTOList = protocolBaseConditionCarModelMap.get(carModelId);

			Map<String, BigDecimal> discountValueMap = new HashMap<>();
			Map<BCcDataId, String> fieldDefinitionIdentMap = new HashMap<>(baseFieldDefinitionIdentMap);

			if (carModelItemOTOList != null) {
				carModelItemOTOList.stream()
						.filter(baseConditionCarModelItemOTO -> fieldDefinitionIdentMap.containsKey(baseConditionCarModelItemOTO.getProtocolTypeId()))
						.forEach(baseConditionCarModelItemOTO -> {
							String fieldIdent = fieldDefinitionIdentMap.remove(baseConditionCarModelItemOTO.getProtocolTypeId());
							discountValueMap.put(fieldIdent, baseConditionCarModelItemOTO.getDefaultDiscount());
						});
			}

			fieldDefinitionIdentMap.values().forEach(fieldIdent -> discountValueMap.put(fieldIdent, null));

			((BCigdScoringGroupCarModelItemOTO) scoringGroupCarModelItemOTO).setDefaultDiscountValueMap(discountValueMap);
		});
	}

	/* Scoring group protocol type */

	@Override
	public BCcScoringGroupProtocolTypeEO getScoringGroupProtocolType(BCcDataId aScoringGroupProtocolTypeId, LockMode aLockMode) {
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = resolveData(
				BCcScoringGroupProtocolTypeEO.class,
				aScoringGroupProtocolTypeId,
				aLockMode);

		return scoringGroupProtocolTypeEO;
	}

	@Override
	public BCcScoringGroupProtocolTypeEO insertScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO) {
		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = insertData(aScoringGroupProtocolTypeEO, true);
		scoringGroupProtocolTypeEO.getScoringGroup().getScoringGroupProtocolTypeCollection().add(scoringGroupProtocolTypeEO);
		return scoringGroupProtocolTypeEO;
	}

	@Override
	public void deleteScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO) {
		aScoringGroupProtocolTypeEO.getScoringGroup().getScoringGroupProtocolTypeCollection().remove(aScoringGroupProtocolTypeEO);
		deleteData(aScoringGroupProtocolTypeEO);
	}

	/* Scoring group protocol base condition */

	@Override
	public BCcScoringGroupProtocolBaseConditionEO getScoringGroupProtocolBaseCondition(
			BCcDataId aScoringGroupProtocolBaseConditionId, LockMode aLockMode) {
		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO =
				resolveData(BCcScoringGroupProtocolBaseConditionEO.class, aScoringGroupProtocolBaseConditionId, aLockMode);
		return scoringGroupProtocolBaseConditionEO;
	}

	@Override
	public BCcScoringGroupProtocolBaseConditionEO insertScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO) {
		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = insertData(aScoringGroupProtocolBaseConditionEO, true);
		scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroupProtocolBaseConditionCollection().add(
				scoringGroupProtocolBaseConditionEO);
		scoringGroupProtocolBaseConditionEO.getProtocolBaseCondition().setScoringGroupProtocolBaseCondition(aScoringGroupProtocolBaseConditionEO);
		return scoringGroupProtocolBaseConditionEO;
	}

	@Override
	public void deleteScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO) {
		aScoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroupProtocolBaseConditionCollection().remove(
				aScoringGroupProtocolBaseConditionEO);
		aScoringGroupProtocolBaseConditionEO.getProtocolBaseCondition().setScoringGroupProtocolBaseCondition(null);
		deleteData(aScoringGroupProtocolBaseConditionEO);
	}

	/* Protocol solicitation analysis data */

	@Override
	public List<BCcScoringGroupProtocolBaseConditionEO> getScoringGroupProtocolBaseConditionList(
			BCcDataId aScoringGroupId,
			Collection<BCcDataId> aProtocolTypeIdCollection,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil,
			Boolean aIsLastProtocolBaseConditionInRow) {

		BCcgScoringGroupProtocolBaseConditionEOMetadata metadata = new BCcgScoringGroupProtocolBaseConditionEOMetadata(
				"base_condition");
		HibernateQuery<BCcScoringGroupProtocolBaseConditionEO> query = createDetachedQueryFrom(metadata);

		if (aScoringGroupId != null) {
			query.where(metadata.scoringGroupProtocolType.scoringGroup.scoringGroupId.eq(aScoringGroupId));
		}

		if (aProtocolTypeIdCollection != null) {
			query.where(metadata.protocolBaseCondition.protocolType.protocolTypeId.in(aProtocolTypeIdCollection, false));
		}

		if (aValidSince != null) {
			query.where(metadata.protocolBaseCondition.validSince.between(aValidSince));
		}

		if (aValidUntil != null) {
			query.where(metadata.protocolBaseCondition.validUntil.between(aValidUntil));
		}

		if (aIsLastProtocolBaseConditionInRow != null) {

			BCcgScoringGroupProtocolBaseConditionEOMetadata otherBaseConditionMetadata = new BCcgScoringGroupProtocolBaseConditionEOMetadata(
					"other_base_condition");
			HibernateQuery<BCcScoringGroupProtocolBaseConditionEO> otherBaseConditionSubQuery = createDetachedQueryFrom(otherBaseConditionMetadata);

			otherBaseConditionSubQuery.where(otherBaseConditionMetadata.scoringGroupProtocolType.scoringGroupProtocolTypeId.eq(
					metadata.scoringGroupProtocolType.scoringGroupProtocolTypeId));
			otherBaseConditionSubQuery.where(otherBaseConditionMetadata.scoringGroupProtocolBaseConditionId.eq(metadata.scoringGroupProtocolBaseConditionId).not());
			otherBaseConditionSubQuery.where(otherBaseConditionMetadata.protocolBaseCondition.validUntil.goe(metadata.protocolBaseCondition.validUntil));

			if (aIsLastProtocolBaseConditionInRow) {
				query.where(otherBaseConditionSubQuery.notExists());
			}
			else {
				query.where(otherBaseConditionSubQuery.exists());
			}
		}

		List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionList = findAll(query);

		return scoringGroupProtocolBaseConditionList;
	}

	/* Scoring group history */

	@Override
	public BCcScoringGroupHistoryEO insertScoringGroupHistory(BCcScoringGroupHistoryEO aScoringGroupHistory) {
		BCcScoringGroupHistoryEO scoringGroupHistoryEO = insertData(aScoringGroupHistory, true);
		scoringGroupHistoryEO.getScoringGroup().getScoringGroupHistoryCollection().add(scoringGroupHistoryEO);

		return scoringGroupHistoryEO;
	}

	/* Scoring group protocol type history */

	@Override
	public BCcScoringGroupProtocolTypeHistoryEO insertScoringGroupProtocolTypeHistory(BCcScoringGroupProtocolTypeHistoryEO aScoringGroupProtocoltypeHistory) {
		BCcScoringGroupProtocolTypeHistoryEO scoringGroupProtocolTypeHistoryEO = insertData(aScoringGroupProtocoltypeHistory, true);
		scoringGroupProtocolTypeHistoryEO.getScoringGroupHistory().getScoringGroupProtocolTypeHistoryCollection().add(
				scoringGroupProtocolTypeHistoryEO);
		return scoringGroupProtocolTypeHistoryEO;
	}

	/* Protocol mass operation */

	@Override
	public BCcProtocolMassOperationEO findProtocolMassOperationInOpenState(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolMassOperationType aProtocolMassOperationType) {

		BCcgProtocolMassOperationEOMetadata metadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<BCcProtocolMassOperationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		query.where(metadata.operationType.eq(aProtocolMassOperationType));
		query.where(BCsQueryPredicateUtils.createInPredicate(metadata.operationState, BCnProtocolMassOperationState.getOpenStateSet(), false));

		BCcProtocolMassOperationEO protocolMassOperationEO = findUniqueByQuery(query, false);
		return protocolMassOperationEO;
	}

	@Override
	public BCcProtocolMassOperationEO findProtocolMassOperation(BCcDataId aProtocolMassOperationId) {

		BCcgProtocolMassOperationEOMetadata metadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<BCcProtocolMassOperationEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.protocolMassOperationId.eq(aProtocolMassOperationId));

		BCcProtocolMassOperationEO protocolMassOperationEO = findUniqueByQuery(query, false);
		return protocolMassOperationEO;
	}

	@Override
	public BCcProtocolMassOperationEO getProtocolMassOperation(BCcDataId aProtocolMassOperationId, LockMode aLockMode) {
		BCcProtocolMassOperationEO protocolMassOperationEO = resolveData(
				BCcProtocolMassOperationEO.class,
				aProtocolMassOperationId,
				aLockMode);
		return protocolMassOperationEO;
	}

	@Override
	public BCcProtocolMassOperationEO insertProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		BCcProtocolMassOperationEO protocolMassOperationEO = insertData(aProtocolMassOperationEO, true);
		return protocolMassOperationEO;
	}

	@Override
	public void deleteProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		deleteData(aProtocolMassOperationEO);
	}

	@Override
	public List<BCcDataId> getProtocolMassOperationIdList(
			BCcDataId aMarketId,
			Collection<BCnProtocolMassOperationState> aOperationStateCollection,
			Boolean aOutdatedModificationDescriptorExist,
			BCcDataId aMinimalProtocolMassOperationId,
			Integer aRecordCount) {

		BCcgProtocolMassOperationEOMetadata massOperationMetadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<BCcProtocolMassOperationEO> query = createDetachedQueryFrom(massOperationMetadata);

		if (aMarketId != null) {
			appendProtocolMassOperationMarketCondition(query, massOperationMetadata, aMarketId);
		}

		if (aOperationStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(massOperationMetadata.operationState, aOperationStateCollection, false));
		}

		if (aOutdatedModificationDescriptorExist != null) {
			BCcgProtocolModificationDescriptorEOMetadata protocolModificationDescriptorMetadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
			HibernateQuery<BCcProtocolModificationDescriptorEO> subQuery = createDetachedQueryFrom(protocolModificationDescriptorMetadata);

			appendProtocolModificationDescriptorConditions(
					subQuery,
					protocolModificationDescriptorMetadata,
					null,
					null,
					null,
					aOutdatedModificationDescriptorExist);
			subQuery.where(protocolModificationDescriptorMetadata.protocolMassOperation.eq(massOperationMetadata));

			subQuery.select(protocolModificationDescriptorMetadata.protocolModificationDescriptorId);
			if (aOutdatedModificationDescriptorExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		if (aMinimalProtocolMassOperationId != null) {
			query.where(massOperationMetadata.protocolMassOperationId.gt(aMinimalProtocolMassOperationId));
		}

		query.orderBy(massOperationMetadata.protocolMassOperationId.asc());
		List<BCcDataId> recordList = findAll(query.select(massOperationMetadata.protocolMassOperationId), null, aRecordCount);
		return recordList;
	}

	private void appendProtocolMassOperationMarketCondition(
			HibernateQuery<?> aQuery,
			BCcgProtocolMassOperationEOMetadata aMetadata,
			BCcDataId aMarketId) {

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
		BCcgMarketMandantEOMetadata marketMandantMandant = BCcgMarketMandantEOMetadata.marketMandant;
		BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;

		aQuery.leftJoin(aMetadata.protocolBaseCondition, protocolBaseConditionMetadata);
		aQuery.leftJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);
		aQuery.leftJoin(protocolTypeMetadata.marketMandant, marketMandantMandant);
		aQuery.leftJoin(marketMandantMandant.market, marketMetadata);

		aQuery.where(marketMetadata.marketId.eq(aMarketId).or(aMetadata.market.marketId.eq(aMarketId)));

	}

	@Override
	public List<BCcProtocolMassOperationEO> getProtocolMassOperationList(List<BCcDataId> aProtocolMassOperationIdList) {
		BCcgProtocolMassOperationEOMetadata metadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<BCcProtocolMassOperationEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationIdList != null) {
			query.where(metadata.protocolMassOperationId.in(aProtocolMassOperationIdList, false));
		}

		List<BCcProtocolMassOperationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcTransactionEO> getProtocolMassOperationTransactionList(BCcDataId aProtocolMassOperationId) {

		BCcgTransactionEOMetadata metadata = BCcgTransactionEOMetadata.transaction;
		HibernateQuery<BCcTransactionEO> query = createDetachedQueryFrom(metadata);

		/* Protocol modification descriptor transaction */
		BCcgProtocolModificationDescriptorTransactionEOMetadata protocolModificationDescriptorTransactionMetadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;
		HibernateQuery<BCcDataId> protocolModificationDescriptorTransactionSubQuery = createDetachedQueryFrom(
				protocolModificationDescriptorTransactionMetadata);

		appendProtocolMassOperationDescriptorTransactionCondition(
				protocolModificationDescriptorTransactionSubQuery,
				protocolModificationDescriptorTransactionMetadata,
				aProtocolMassOperationId);
		protocolModificationDescriptorTransactionSubQuery.where(metadata.eq(protocolModificationDescriptorTransactionMetadata.transaction));

		/* Protocol mass modification car model transaction */
		BCcgProtocolMassModificationCarModelTransactionEOMetadata protocolMassModificationCarModelTransactionMetadata = BCcgProtocolMassModificationCarModelTransactionEOMetadata.protocolMassModificationCarModelTransaction;
		HibernateQuery<BCcDataId> protocolMassModificationCarModelTransactionSubQuery = createDetachedQueryFrom(
				protocolMassModificationCarModelTransactionMetadata);

		protocolMassModificationCarModelTransactionSubQuery.where(metadata.eq(protocolMassModificationCarModelTransactionMetadata.transaction));
		protocolMassModificationCarModelTransactionSubQuery.where(protocolMassModificationCarModelTransactionMetadata.protocolMassModificationCarModel.protocolMassOperation.protocolMassOperationId.eq(
				aProtocolMassOperationId));

		/* Protocol mass modification car model discount reference transaction */
		BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata protocolMassModificationCarModelDiscountReferenceTransactionMetadata = BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction;
		HibernateQuery<Object> protocolMassModificationCarModelDiscountReferenceTransactionSubQuery = createDetachedQueryFrom(
				protocolMassModificationCarModelDiscountReferenceTransactionMetadata);

		protocolMassModificationCarModelDiscountReferenceTransactionSubQuery.where(metadata.eq(
				protocolMassModificationCarModelDiscountReferenceTransactionMetadata.transaction));
		protocolMassModificationCarModelDiscountReferenceTransactionSubQuery.where(
				protocolMassModificationCarModelDiscountReferenceTransactionMetadata.protocolMassOperationCarModel.protocolMassOperation.protocolMassOperationId.eq(
						aProtocolMassOperationId));

		query.where(Expressions.anyOf(
				protocolModificationDescriptorTransactionSubQuery.exists(),
				protocolMassModificationCarModelTransactionSubQuery.exists(),
				protocolMassModificationCarModelDiscountReferenceTransactionSubQuery.exists()));

		List<BCcTransactionEO> transactionList = findAll(query);
		return transactionList;
	}

	@Override
	public BCcProtocolMassOperationMarketMandantEO insertProtocolMassOperationMarketMandant(BCcProtocolMassOperationMarketMandantEO aProtocolMassOperationMarketMandantEO) {
		BCcProtocolMassOperationMarketMandantEO protocolMassOperationMarketMandantEO = insertData(
				aProtocolMassOperationMarketMandantEO,
				true);
		protocolMassOperationMarketMandantEO.getProtocolMassOperation().getProtocolMassOperationMarketMandantCollection().add(
				protocolMassOperationMarketMandantEO);
		return protocolMassOperationMarketMandantEO;
	}

	@Override
	public void deleteProtocolMassOperationMarketMandant(BCcProtocolMassOperationMarketMandantEO aProtocolMassOperationMarketMandantEO) {
		aProtocolMassOperationMarketMandantEO.getProtocolMassOperation().getProtocolMassOperationMarketMandantCollection().remove(
				aProtocolMassOperationMarketMandantEO);
		deleteData(aProtocolMassOperationMarketMandantEO);
	}

	@Override
	public BCcCustomerProtocolMassCreationEO getCustomerProtocolMassCreation(BCcDataId aProtocolMassOperationId, LockMode aLockMode) {
		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = resolveData(
				BCcCustomerProtocolMassCreationEO.class,
				aProtocolMassOperationId,
				aLockMode);
		return customerProtocolMassCreationEO;
	}

	@Override
	public BCcCustomerProtocolMassCreationEO insertCustomerProtocolMassCreation(BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO) {
		BCcCustomerProtocolMassCreationEO result = insertData(aCustomerProtocolMassCreationEO, true);
		return result;
	}

	@Override
	public void deleteCustomerProtocolMassCreation(BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO) {
		deleteData(aCustomerProtocolMassCreationEO);
	}

	@Override
	public BCcCustomerProtocolMassCreationMarketMandantEO getCustomerProtocolMassCreationMarketMandant(
			BCcDataId aCustomerProtocolMassCreationMarketMandantId,
			LockMode aLockMode) {
		BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandantEO = resolveData(
				BCcCustomerProtocolMassCreationMarketMandantEO.class,
				aCustomerProtocolMassCreationMarketMandantId,
				aLockMode);
		return customerProtocolMassCreationMarketMandantEO;
	}

	@Override
	public BCcCustomerProtocolMassCreationMarketMandantEO insertCustomerProtocolMassCreationMarketMandant(
			BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandantEO) {
		BCcCustomerProtocolMassCreationMarketMandantEO result = insertData(aCustomerProtocolMassCreationMarketMandantEO, true);
		result.getCustomerProtocolMassCreation().getCustomerProtocolMassCreationMarketMandantCollection().add(result);
		return result;
	}

	@Override
	public void deleteCustomerProtocolMassCreationMarketMandant(BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandantEO) {
		aCustomerProtocolMassCreationMarketMandantEO.getCustomerProtocolMassCreation().getCustomerProtocolMassCreationMarketMandantCollection().remove(
				aCustomerProtocolMassCreationMarketMandantEO);
		deleteData(aCustomerProtocolMassCreationMarketMandantEO);
	}

	@Override
	public BCcCustomerProtocolMassCreationPromoCodeEO getCustomerProtocolMassCreationPromoCode(
			BCcDataId aCustomerProtocolMassCreationPromoCodeId,
			LockMode aLockMode) {
		BCcCustomerProtocolMassCreationPromoCodeEO customerProtocolMassCreationPromoCodeEO = resolveData(
				BCcCustomerProtocolMassCreationPromoCodeEO.class,
				aCustomerProtocolMassCreationPromoCodeId,
				aLockMode);
		return customerProtocolMassCreationPromoCodeEO;
	}

	@Override
	public BCcCustomerProtocolMassCreationPromoCodeEO insertCustomerProtocolMassCreationPromoCode(BCcCustomerProtocolMassCreationPromoCodeEO aCustomerProtocolMassCreationPromoCodeEO) {
		BCcCustomerProtocolMassCreationPromoCodeEO result = insertData(aCustomerProtocolMassCreationPromoCodeEO, true);
		result.getCustomerProtocolMassCreationMarketMandant().getCustomerProtocolMassCreationPromoCodeCollection().add(result);
		return result;
	}

	@Override
	public void deleteCustomerProtocolMassCreationPromoCode(BCcCustomerProtocolMassCreationPromoCodeEO aCustomerProtocolMassCreationPromoCodeEO) {
		aCustomerProtocolMassCreationPromoCodeEO.getCustomerProtocolMassCreationMarketMandant().getCustomerProtocolMassCreationPromoCodeCollection().remove(
				aCustomerProtocolMassCreationPromoCodeEO);
		deleteData(aCustomerProtocolMassCreationPromoCodeEO);
	}

	@Override
	public BCcProtocolUpdateMassModificationEO getProtocolUpdateMassModification(BCcDataId aProtocolMassOperationId, LockMode aLockMode) {
		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = resolveData(
				BCcProtocolUpdateMassModificationEO.class,
				aProtocolMassOperationId,
				aLockMode);
		return protocolUpdateMassModificationEO;
	}

	@Override
	public BCcProtocolUpdateMassModificationEO insertProtocolUpdateMassModification(BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO) {
		BCcProtocolUpdateMassModificationEO result = insertData(aProtocolUpdateMassModificationEO, true);
		return result;
	}

	@Override
	public void deleteProtocolUpdateMassModification(BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO) {
		deleteData(aProtocolUpdateMassModificationEO);
	}

	@Override
	public BCcProtocolMassModificationCarModelEO getProtocolMassModificationCarModel(
			BCcDataId aProtocolMassModificationCarModelId,
			LockMode aLockMode) {
		return resolveData(BCcProtocolMassModificationCarModelEO.class, aProtocolMassModificationCarModelId, aLockMode);
	}

	@Override
	public BCcProtocolMassModificationCarModelEO insertProtocolMassModificationCarModel(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO) {

		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = insertData(
				aProtocolMassModificationCarModelEO,
				true);
		protocolMassModificationCarModelEO.getProtocolMassOperation().getProtocolMassModificationCarModelCollection().add(
				protocolMassModificationCarModelEO);
		return protocolMassModificationCarModelEO;
	}

	@Override
	public void deleteProtocolMassModificationCarModel(BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction,
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction
				),
				List.of(
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction.protocolMassOperationCarModel.protocolMassModificationCarModelId,
						BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction.referenceCarModel.protocolMassModificationCarModelId),
				aProtocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		aProtocolMassModificationCarModelEO.getProtocolMassOperation().getProtocolMassModificationCarModelCollection().remove(
				aProtocolMassModificationCarModelEO);
		deleteData(aProtocolMassModificationCarModelEO);
	}

	@Override
	public BCiProtocolMassModificationCarModelFlatItemOTO getProtocolMassModificationCarModelFlatItem(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCcProtocolMassModificationCarModelForGridQueryBuilder queryBuilder = createProtocolMassModificationCarModelForGridQueryBuilder(null);
		HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aProtocolMassModificationCarModelId);

		BCiProtocolMassModificationCarModelFlatItemOTO result = findUniqueByQuery(query, true);

		return result;
	}

	@Override
	public List<BCiProtocolMassModificationCarModelFlatItemOTO> getProtocolMassModificationCarModelFlatItemList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolMassModificationCarModelForGridQueryBuilder queryBuilder = createProtocolMassModificationCarModelForGridQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiProtocolMassModificationCarModelFlatItemOTO> itemList = findAll(query);
		return itemList;
	}

	@Override
	public Long getProtocolMassModificationCarModelFlatItemCount(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolMassModificationCarModelForGridQueryBuilder queryBuilder = createProtocolMassModificationCarModelForGridQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> query = queryBuilder.buildQuery(
				aTransactionId,
				aDataFilter,
				false,
				false);

		Long itemCount = getCount(query);
		return itemCount;
	}

	@Override
	public BCcProtocolMassModificationCarModelTransactionEO findProtocolMassModificationCarModelTransaction(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCcgProtocolMassModificationCarModelTransactionEOMetadata metadata = BCcgProtocolMassModificationCarModelTransactionEOMetadata.protocolMassModificationCarModelTransaction;
		HibernateQuery<BCcProtocolMassModificationCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		//	query.where(metadata.protocolMassModificationCarModel.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		query.where(metadata.protocolMassModificationCarModel.protocolMassModificationCarModelId.eq(aProtocolMassModificationCarModelId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolMassModificationCarModelTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolMassModificationCarModelTransactionEO insertProtocolMassModificationCarModelTransaction(
			BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO) {
		return insertData(aProtocolMassModificationCarModelTransactionEO, true);
	}

	@Override
	public void deleteProtocolMassModificationCarModelTransaction(BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO) {
		deleteData(aProtocolMassModificationCarModelTransactionEO);
	}

	@Override
	public BCcProtocolMassModificationCarModelDiscountReferenceEO insertProtocolMassModificationCarModelDiscountReference(
			BCcProtocolMassModificationCarModelDiscountReferenceEO aProtocolMassModificationCarModelDiscountReferenceEO) {
		BCcProtocolMassModificationCarModelDiscountReferenceEO protocolMassModificationCarModelDiscountReferenceEO = insertData(
				aProtocolMassModificationCarModelDiscountReferenceEO,
				true);
		protocolMassModificationCarModelDiscountReferenceEO.getProtocolMassOperationCarModel().getProtocolMassModificationCarModelDiscountReferenceCollection().add(
				protocolMassModificationCarModelDiscountReferenceEO);
		protocolMassModificationCarModelDiscountReferenceEO.getReferenceCarModel().getProtocolMassModificationCarModelDiscountReferenceCollection().add(
				protocolMassModificationCarModelDiscountReferenceEO);
		return protocolMassModificationCarModelDiscountReferenceEO;
	}

	@Override
	public void deleteProtocolMassModificationCarModelDiscountReference(BCcProtocolMassModificationCarModelDiscountReferenceEO aProtocolMassModificationCarModelDiscountReferenceEO) {
		aProtocolMassModificationCarModelDiscountReferenceEO.getProtocolMassOperationCarModel().getProtocolMassModificationCarModelDiscountReferenceCollection().remove(
				aProtocolMassModificationCarModelDiscountReferenceEO);
		aProtocolMassModificationCarModelDiscountReferenceEO.getReferenceCarModel().getProtocolMassModificationCarModelDiscountReferenceCollection().remove(
				aProtocolMassModificationCarModelDiscountReferenceEO);

		deleteData(aProtocolMassModificationCarModelDiscountReferenceEO);
	}

	@Override
	public List<BCcProtocolMassModificationCarModelTransactionEO> getProtocolMassModificationCarModelTransactionList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId) {

		BCcgProtocolMassModificationCarModelTransactionEOMetadata metadata = BCcgProtocolMassModificationCarModelTransactionEOMetadata.protocolMassModificationCarModelTransaction;
		HibernateQuery<BCcProtocolMassModificationCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassModificationCarModel.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}
		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcProtocolMassModificationCarModelTransactionEO> result = findAll(query);
		return result;
	}

	private BCcProtocolMassModificationCarModelForGridQueryBuilder createProtocolMassModificationCarModelForGridQueryBuilder(
			BCcDataId aProtocolMassOperationId) {

		BCcProtocolMassModificationCarModelForGridQueryBuilder queryBuilder = new BCcProtocolMassModificationCarModelForGridQueryBuilder(
				aProtocolMassOperationId);
		return queryBuilder;
	}

	@Override
	public BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO insertProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO aProtocolMassModificationCarModelDiscountReferenceTransactionEO) {
		BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO protocolMassModificationCarModelDiscountReferenceTransactionEO = insertData(
				aProtocolMassModificationCarModelDiscountReferenceTransactionEO,
				true);

		return protocolMassModificationCarModelDiscountReferenceTransactionEO;
	}

	@Override
	public void deleteProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO aProtocolMassModificationCarModelDiscountReferenceTransactionEO) {
		deleteData(aProtocolMassModificationCarModelDiscountReferenceTransactionEO);
	}

	@Override
	public List<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> getProtocolMassModificationCarModelDiscountReferenceTransactionList(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata metadata = BCcgProtocolMassModificationCarModelDiscountReferenceTransactionEOMetadata.protocolMassModificationCarModelDiscountReferenceTransaction;
		HibernateQuery<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassModificationCarModelId != null) {
			query.where(metadata.protocolMassOperationCarModel.protocolMassModificationCarModelId.eq(aProtocolMassModificationCarModelId));
		}
		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcProtocolModificationDescriptorCarModelEO getProtocolModificationDescriptorCarModel(
			BCcDataId aProtocolModificationDescriptorCarModelId,
			LockMode aLockMode) {
		BCcgProtocolModificationDescriptorCarModelEOMetadata metadata = BCcgProtocolModificationDescriptorCarModelEOMetadata.protocolModificationDescriptorCarModel;
		HibernateQuery<BCcProtocolModificationDescriptorCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolModificationDescriptorCarModelId.eq(aProtocolModificationDescriptorCarModelId));

		BCcProtocolModificationDescriptorCarModelEO result = findUniqueByQuery(query, true);
		return result;
	}

	@Override
	public BCcProtocolModificationDescriptorCarModelEO insertProtocolModificationDescriptorCarModel(
			BCcProtocolModificationDescriptorCarModelEO aProtocolModificationDescriptorCarModel) {
		BCcProtocolModificationDescriptorCarModelEO protocolModificationDescriptorCarModelEO = insertData(
				aProtocolModificationDescriptorCarModel,
				true);
		protocolModificationDescriptorCarModelEO.getProtocolModificationDescriptor().getProtocolModificationDescriptorCarModelCollection().add(
				protocolModificationDescriptorCarModelEO);
		return protocolModificationDescriptorCarModelEO;
	}

	@Override
	public void deleteProtocolModificationDescriptorCarModel(BCcProtocolModificationDescriptorCarModelEO aProtocolModificationDescriptorCarModel) {
		aProtocolModificationDescriptorCarModel.getProtocolModificationDescriptor().getProtocolModificationDescriptorCarModelCollection().remove(
				aProtocolModificationDescriptorCarModel);
		deleteData(aProtocolModificationDescriptorCarModel);
	}

	@Override
	public BCcProtocolAddLeaserMassModificationEO getProtocolAddLeaserMassModification(
			BCcDataId aProtocolMassOperationId, LockMode aLockMode) {
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = resolveData(
				BCcProtocolAddLeaserMassModificationEO.class,
				aProtocolMassOperationId,
				aLockMode);
		return protocolAddLeaserMassModificationEO;
	}

	@Override
	public BCcProtocolAddLeaserMassModificationEO insertProtocolAddLeaserMassModification(BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO) {
		BCcProtocolAddLeaserMassModificationEO result = insertData(aProtocolAddLeaserMassModificationEO, true);
		return result;
	}

	@Override
	public void deleteProtocolAddLeaserMassModification(BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO) {
		deleteData(aProtocolAddLeaserMassModificationEO);
	}

	@Override
	public BCcProtocolMassModificationLeaserEO insertProtocolMassModificationLeaser(BCcProtocolMassModificationLeaserEO aProtocolMassModificationLeaserEO) {
		BCcProtocolMassModificationLeaserEO protocolMassModificationLeaserEO = insertData(aProtocolMassModificationLeaserEO, true);
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = (BCcProtocolAddLeaserMassModificationEO) protocolMassModificationLeaserEO.getProtocolMassOperation();
		protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().add(protocolMassModificationLeaserEO);
		return protocolMassModificationLeaserEO;
	}

	@Override
	public void deleteProtocolMassModificationLeaser(BCcProtocolMassModificationLeaserEO aProtocolMassModificationLeaserEO) {
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = (BCcProtocolAddLeaserMassModificationEO) aProtocolMassModificationLeaserEO.getProtocolMassOperation();
		protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().remove(aProtocolMassModificationLeaserEO);
		deleteData(aProtocolMassModificationLeaserEO);
	}

	@Override
	public BCcProtocolValidityUpdateMassModificationEO getProtocolValidityUpdateMassModification(
			BCcDataId aProtocolMassOperationId, LockMode aLockMode) {
		BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO = resolveData(
				BCcProtocolValidityUpdateMassModificationEO.class,
				aProtocolMassOperationId,
				aLockMode);
		return protocolValidityUpdateMassModificationEO;
	}

	@Override
	public BCcProtocolValidityUpdateMassModificationEO insertProtocolValidityUpdateMassModification(
			BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO) {
		BCcProtocolValidityUpdateMassModificationEO result = insertData(aProtocolValidityUpdateMassModificationEO, true);
		return result;
	}

	@Override
	public void deleteProtocolValidityUpdateMassModification(BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO) {
		deleteData(aProtocolValidityUpdateMassModificationEO);
	}

	@Override
	public List<BCiProtocolMassOperationItemOTO> getProtocolMassOperationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolMassOperationForGridQueryBuilder queryBuilder = createProtocolMassOperationForGridQueryBuilder(
				aMarketMandantCondition,
				aProtocolBaseConditionId,
				aProtocolMassOperationStateCollection,
				aProtocolMassOperationTypeCollection);

		HibernateQuery<BCiProtocolMassOperationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolMassOperationItemOTO> list = findAll(query, aDataFilter);

		resolveProtocolMassOperationItemList(list);

		return list;
	}

	private void resolveProtocolMassOperationItemList(List<BCiProtocolMassOperationItemOTO> aProtocolMassOperationItemList) {

		String delimiter = ",";

		Map<BCcDataId, String> mandantsMap = new HashMap<>();
		Map<BCcDataId, String> promoCodeMap = new HashMap<>();
		for (BCiProtocolMassOperationItemOTO protocolMassOperationItemOTO : aProtocolMassOperationItemList) {

			String mandants;
			String promoCodes;

			BCcDataId protocolBaseConditionId = protocolMassOperationItemOTO.getProtocolBaseConditionId();
			if (protocolBaseConditionId != null) {

				mandants = mandantsMap.get(protocolBaseConditionId);
				promoCodes = promoCodeMap.get(protocolBaseConditionId);

				if (mandants == null || promoCodes == null) {

					BCcProtocolBaseConditionEO protocolBaseConditionEO = getProtocolBaseCondition(protocolBaseConditionId, LockMode.NONE);

					if (mandants == null) {

						mandants = BCsLocalizator.getText(protocolBaseConditionEO.getMandant().getMandant().getLocalizationKey());
						mandantsMap.put(protocolBaseConditionId, mandants);
					}

					if (promoCodes == null) {

						promoCodes = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
								.map(e -> e.getPromoCode().getPromoCode())
								.distinct()
								.sorted()
								.collect(Collectors.joining(delimiter));
						promoCodeMap.put(protocolBaseConditionId, promoCodes);
					}
				}
			}
			else {
				BCcProtocolMassOperationEO protocolMassOperationEO = getProtocolMassOperation(
						protocolMassOperationItemOTO.getProtocolMassOperationId(),
						LockMode.NONE);

				promoCodes = null;
				mandants = protocolMassOperationEO.getProtocolMassOperationMarketMandantCollection().stream()
						.map(BCcProtocolMassOperationMarketMandantEO::getMarketMandant)
						.map(BCcMarketMandantEO::getMandant)
						.map(BCcMandantEO::getMandant)
						.distinct()
						.sorted(Comparator.naturalOrder())
						.map(e -> BCsLocalizator.getText(e.getLocalizationKey()))
						.collect(Collectors.joining(delimiter));
			}

			BCigdProtocolMassOperationItemOTO editableProtocolMassOperationItemOTO = (BCigdProtocolMassOperationItemOTO) protocolMassOperationItemOTO;
			editableProtocolMassOperationItemOTO.setMandants(mandants);
			editableProtocolMassOperationItemOTO.setOperationGroupType(protocolMassOperationItemOTO.getOperationType().getOperationGroupType());
			editableProtocolMassOperationItemOTO.setPromoCodes(promoCodes);
		}
	}

	@Override
	public Long getProtocolMassOperationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolMassOperationForGridQueryBuilder queryBuilder = createProtocolMassOperationForGridQueryBuilder(
				aMarketMandantCondition,
				aProtocolBaseConditionId,
				aProtocolMassOperationStateCollection,
				aProtocolMassOperationTypeCollection
		);
		HibernateQuery<BCiProtocolMassOperationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcProtocolMassOperationForGridQueryBuilder createProtocolMassOperationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection) {

		BCcProtocolMassOperationForGridQueryBuilder queryBuilder = new BCcProtocolMassOperationForGridQueryBuilder(
				aMarketMandantCondition,
				aProtocolBaseConditionId,
				aProtocolMassOperationStateCollection,
				aProtocolMassOperationTypeCollection);

		return queryBuilder;
	}

	@Override
	public Map<BCnProtocolOperationDataConsistencyState, Long> getProtocolDescriptorDataConsistencyStateMap(BCcDataId aProtocolMassOperationId) {

		BCcgProtocolMassOperationEOMetadata metadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<?> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		BCcgProtocolCreationDescriptorEOMetadata protocolCreationDescriptorMetadata = BCcgProtocolCreationDescriptorEOMetadata.protocolCreationDescriptor;
		query.leftJoin(metadata.protocolCreationDescriptorCollection, protocolCreationDescriptorMetadata);

		BCcgProtocolModificationDescriptorEOMetadata protocolModificationDescriptorMetadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		query.leftJoin(metadata.protocolModificationDescriptorCollection, protocolModificationDescriptorMetadata);

		ComparableExpression<BCnProtocolOperationDataConsistencyState> stateField = new Coalesce<BCnProtocolOperationDataConsistencyState>(
				protocolCreationDescriptorMetadata.dataConsistencyState,
				protocolModificationDescriptorMetadata.dataConsistencyState).getValue();
		ComparableExpression<BCcDataId> idField = new Coalesce<BCcDataId>(
				protocolCreationDescriptorMetadata.protocolCreationDescriptorId,
				protocolModificationDescriptorMetadata.protocolModificationDescriptorId).getValue();

		query.groupBy(stateField);
		Map<BCnProtocolOperationDataConsistencyState, Long> map = findTransformedByQuery(
				query,
				GroupBy.groupBy(stateField).as(idField.count()));
		return map;
	}

	@Override
	public Map<BCnProtocolOperationExecutionState, Long> getProtocolDescriptorExecutionStateMap(BCcDataId aProtocolMassOperationId) {
		BCcgProtocolMassOperationEOMetadata metadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<?> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		BCcgProtocolCreationDescriptorEOMetadata protocolCreationDescriptorMetadata = BCcgProtocolCreationDescriptorEOMetadata.protocolCreationDescriptor;
		query.leftJoin(metadata.protocolCreationDescriptorCollection, protocolCreationDescriptorMetadata);

		BCcgProtocolModificationDescriptorEOMetadata protocolModificationDescriptorMetadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		query.leftJoin(metadata.protocolModificationDescriptorCollection, protocolModificationDescriptorMetadata);

		ComparableExpression<BCnProtocolOperationExecutionState> stateField = new Coalesce<BCnProtocolOperationExecutionState>(
				protocolCreationDescriptorMetadata.executionState,
				protocolModificationDescriptorMetadata.executionState).getValue();
		ComparableExpression<BCcDataId> idField = new Coalesce<BCcDataId>(
				protocolCreationDescriptorMetadata.protocolCreationDescriptorId,
				protocolModificationDescriptorMetadata.protocolModificationDescriptorId).getValue();

		query.groupBy(stateField);
		Map<BCnProtocolOperationExecutionState, Long> map = findTransformedByQuery(
				query,
				GroupBy.groupBy(stateField).as(idField.count()));
		return map;
	}

	@Override
	public BCcProtocolCreationDescriptorEO getProtocolCreationDescriptor(BCcDataId aProtocolCreationDescriptorId, LockMode aLockMode) {
		BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = resolveData(
				BCcProtocolCreationDescriptorEO.class,
				aProtocolCreationDescriptorId,
				aLockMode);
		return protocolCreationDescriptorEO;
	}

	@Override
	public List<BCiProtocolOperationDescriptorItemOTO> getProtocolOperationDescriptorItemList(
			BCcDataId aProtocolMassOperationId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolOperationDescriptorForGridQueryBuilder queryBuilder = createProtocolOperationDescriptorForGridQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolOperationDescriptorItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolOperationDescriptorItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public BCcProtocolCreationDescriptorEO insertProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = insertData(aProtocolCreationDescriptorEO, true);
		protocolCreationDescriptorEO.getProtocolMassOperation().getProtocolCreationDescriptorCollection().add(protocolCreationDescriptorEO);
		return protocolCreationDescriptorEO;
	}

	@Override
	public void deleteProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolCreationDescriptorCollection().remove(
				aProtocolCreationDescriptorEO);
		deleteData(aProtocolCreationDescriptorEO);
	}

	@Override
	public List<BCcProtocolCreationDescriptorEO> getProtocolCreationDescriptorList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aMarketMandantId,
			String aCustomerNationalIdent,
			Collection<BCcDataId> aProtocolCreationDescriptorIdCollection,
			LockMode aLockMode) {

		BCcgProtocolCreationDescriptorEOMetadata metadata = BCcgProtocolCreationDescriptorEOMetadata.protocolCreationDescriptor;
		HibernateQuery<BCcProtocolCreationDescriptorEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}
		if (aMarketMandantId != null) {
			query.where(metadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aCustomerNationalIdent != null) {
			BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
			query.leftJoin(metadata.customer, customerMetadata);
			query.where(metadata.customerNationalIdent.eq(aCustomerNationalIdent).or(customerMetadata.customerNationalIdent.eq(
					aCustomerNationalIdent)));
		}
		if (aProtocolCreationDescriptorIdCollection != null) {
			query.where(metadata.protocolCreationDescriptorId.in(aProtocolCreationDescriptorIdCollection, false));
		}

		if (aLockMode != null) {
			query.setLockMode(metadata, aLockMode);
		}

		List<BCcProtocolCreationDescriptorEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getProtocolCreationDescriptorCount(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			Collection<BCnProtocolOperationDataConsistencyState> aExcludedProtocolOperationDataConsistencyStateCollection) {

		BCcgProtocolCreationDescriptorEOMetadata metadata = BCcgProtocolCreationDescriptorEOMetadata.protocolCreationDescriptor;
		HibernateQuery<BCcProtocolCreationDescriptorEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		if (aExcludedProtocolOperationDataConsistencyStateCollection != null) {
			query.where(metadata.dataConsistencyState.notIn(aExcludedProtocolOperationDataConsistencyStateCollection));
		}

		if (aIsOutdated) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(metadata.customer.isNotNull().and(metadata.customerChangeDate.isNull()));
			booleanBuilder.or(metadata.customerChangeDate.ne(metadata.customer.changeDate));

			booleanBuilder.or(metadata.protocolMassOperation.definitionChangeDate.isNotNull().and(metadata.protocolMassOperationDefinitionChangeDate.isNull()));
			booleanBuilder.or(metadata.protocolMassOperationDefinitionChangeDate.ne(metadata.protocolMassOperation.definitionChangeDate));

			query.where(booleanBuilder);
		}
		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCiProtocolCreationDescriptorItemOTO> getProtocolCreationDescriptorItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiProtocolCreationDescriptorItemOTO> queryBuilder = createProtocolCreationDescriptorQueryBuilder(
				aMarketMandantCondition,
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolCreationDescriptorItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolCreationDescriptorItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolCreationDescriptorItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiProtocolCreationDescriptorItemOTO> queryBuilder = createProtocolCreationDescriptorQueryBuilder(
				aMarketMandantCondition,
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolCreationDescriptorItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiProtocolCreationDescriptorItemOTO> createProtocolCreationDescriptorQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aProtocolMassOperationId) {
		return new BCcProtocolCreationDescriptorForGridQueryBuilder(aMarketMandantCondition, aProtocolMassOperationId);
	}

	@Override
	public Long getProtocolOperationDescriptorItemCount(
			BCcDataId aProtocolMassOperationId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolOperationDescriptorForGridQueryBuilder queryBuilder = createProtocolOperationDescriptorForGridQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolOperationDescriptorItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcProtocolOperationDescriptorForGridQueryBuilder createProtocolOperationDescriptorForGridQueryBuilder(BCcDataId aProtocolMassOperationId) {
		BCcProtocolOperationDescriptorForGridQueryBuilder queryBuilder = new BCcProtocolOperationDescriptorForGridQueryBuilder(
				aProtocolMassOperationId);

		return queryBuilder;
	}

	@Override
	public BCcProtocolCreationDescriptorPromoCodeEO insertProtocolCreationDescriptorPromoCode(BCcProtocolCreationDescriptorPromoCodeEO aProtocolCreationDescriptorPromoCodeEO) {
		BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO = insertData(
				aProtocolCreationDescriptorPromoCodeEO,
				true);
		protocolCreationDescriptorPromoCodeEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorPromoCodeCollection().add(
				protocolCreationDescriptorPromoCodeEO);
		return protocolCreationDescriptorPromoCodeEO;
	}

	@Override
	public void deleteProtocolCreationDescriptorPromoCode(BCcProtocolCreationDescriptorPromoCodeEO aProtocolCreationDescriptorPromoCodeEO) {
		aProtocolCreationDescriptorPromoCodeEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorPromoCodeCollection().remove(
				aProtocolCreationDescriptorPromoCodeEO);
		deleteData(aProtocolCreationDescriptorPromoCodeEO);
	}

	@Override
	public BCcProtocolCreationDescriptorDealerEO insertProtocolCreationDescriptorDealer(BCcProtocolCreationDescriptorDealerEO aProtocolCreationDescriptorDealerEO) {
		BCcProtocolCreationDescriptorDealerEO protocolCreationDescriptorDealerEO = insertData(aProtocolCreationDescriptorDealerEO, true);
		protocolCreationDescriptorDealerEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorDealerCollection().add(
				protocolCreationDescriptorDealerEO);
		return protocolCreationDescriptorDealerEO;
	}

	@Override
	public void deleteProtocolCreationDescriptorDealer(BCcProtocolCreationDescriptorDealerEO aProtocolCreationDescriptorDealerEO) {
		aProtocolCreationDescriptorDealerEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorDealerCollection().remove(
				aProtocolCreationDescriptorDealerEO);
		deleteData(aProtocolCreationDescriptorDealerEO);
	}

	@Override
	public BCcProtocolCreationDescriptorLeaserEO insertProtocolCreationDescriptorLeaser(BCcProtocolCreationDescriptorLeaserEO aProtocolCreationDescriptorLeaserEO) {
		BCcProtocolCreationDescriptorLeaserEO protocolCreationDescriptorLeaserEO = insertData(aProtocolCreationDescriptorLeaserEO, true);
		protocolCreationDescriptorLeaserEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorLeaserCollection().add(
				protocolCreationDescriptorLeaserEO);
		return protocolCreationDescriptorLeaserEO;
	}

	@Override
	public void deleteProtocolCreationDescriptorLeaser(BCcProtocolCreationDescriptorLeaserEO aProtocolCreationDescriptorLeaserEO) {
		aProtocolCreationDescriptorLeaserEO.getProtocolCreationDescriptor().getProtocolCreationDescriptorLeaserCollection().remove(
				aProtocolCreationDescriptorLeaserEO);
		deleteData(aProtocolCreationDescriptorLeaserEO);
	}

	@Override
	public BCcProtocolOperationDescriptorMessageEO insertProtocolOperationDescriptorMessage(BCcProtocolOperationDescriptorMessageEO aProtocolOperationDescriptorMessageEO) {
		BCcProtocolOperationDescriptorMessageEO protocolOperationDescriptorMessageEO = insertData(aProtocolOperationDescriptorMessageEO, true);
		BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = protocolOperationDescriptorMessageEO.getProtocolCreationDescriptor();
		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolOperationDescriptorMessageEO.getProtocolModificationDescriptor();

		if (protocolCreationDescriptorEO != null) {
			protocolCreationDescriptorEO.getProtocolOperationDescriptorMessageCollection().add(
					protocolOperationDescriptorMessageEO);
		}
		else if (protocolModificationDescriptorEO != null) {
			protocolModificationDescriptorEO.getProtocolOperationDescriptorMessageCollection().add(
					protocolOperationDescriptorMessageEO);
		}

		return protocolOperationDescriptorMessageEO;
	}

	@Override
	public void deleteProtocolOperationDescriptorMessage(BCcProtocolOperationDescriptorMessageEO aProtocolOperationDescriptorMessageEO) {
		BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = aProtocolOperationDescriptorMessageEO.getProtocolCreationDescriptor();
		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = aProtocolOperationDescriptorMessageEO.getProtocolModificationDescriptor();

		if (protocolCreationDescriptorEO != null) {
			protocolCreationDescriptorEO.getProtocolOperationDescriptorMessageCollection().remove(
					aProtocolOperationDescriptorMessageEO);
		}
		else if (protocolModificationDescriptorEO != null) {
			protocolModificationDescriptorEO.getProtocolOperationDescriptorMessageCollection().remove(
					aProtocolOperationDescriptorMessageEO);
		}

		deleteData(aProtocolOperationDescriptorMessageEO);
	}

	@Override
	public BCcProtocolOperationDescriptorMessageParameterEO insertProtocolOperationDescriptorMessageParameter(
			BCcProtocolOperationDescriptorMessageParameterEO aProtocolOperationDescriptorMessageParameterEO) {
		BCcProtocolOperationDescriptorMessageParameterEO protocolOperationDescriptorMessageParameterEO = insertData(
				aProtocolOperationDescriptorMessageParameterEO,
				true);
		protocolOperationDescriptorMessageParameterEO.getProtocolOperationDescriptorMessage().getProtocolOperationDescriptorMessageParameterCollection().add(
				protocolOperationDescriptorMessageParameterEO);
		return protocolOperationDescriptorMessageParameterEO;
	}

	@Override
	public void deleteProtocolOperationDescriptorMessageParameter(BCcProtocolOperationDescriptorMessageParameterEO aProtocolOperationDescriptorMessageParameterEO) {
		aProtocolOperationDescriptorMessageParameterEO.getProtocolOperationDescriptorMessage().getProtocolOperationDescriptorMessageParameterCollection().remove(
				aProtocolOperationDescriptorMessageParameterEO);
		deleteData(aProtocolOperationDescriptorMessageParameterEO);
	}

	/* Protocol modification descriptor */

	@Override
	public BCcProtocolModificationDescriptorEO getProtocolModificationDescriptor(
			BCcDataId aProtocolModificationDescriptorId,
			LockMode aLockMode) {
		return resolveData(BCcProtocolModificationDescriptorEO.class, aProtocolModificationDescriptorId, aLockMode);
	}

	@Override
	public BCcProtocolModificationDescriptorEO findProtocolModificationDescriptor(
			BCcDataId aProtocolModificationDescriptorId,
			LockMode aLockMode) {

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolModificationDescriptorId.eq(aProtocolModificationDescriptorId));
		if (aLockMode != null) {
			query.setLockMode(metadata, aLockMode);
		}
		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = findUniqueByQuery(query, false);
		return protocolModificationDescriptorEO;

	}

	@Override
	public BCcProtocolModificationDescriptorEO insertProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {
		return insertData(aProtocolModificationDescriptorEO, true);
	}

	@Override
	public void deleteProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction),
				List.of(
						BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction.protocolModificationDescriptor.protocolModificationDescriptorId),
				aProtocolModificationDescriptorEO.getProtocolModificationDescriptorId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aProtocolModificationDescriptorEO);
	}

	@Override
	public List<BCcProtocolModificationDescriptorEO> getProtocolModificationDescriptorList(Collection<BCcDataId> aProtocolModificationDescriptorIdCollection) {
		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolModificationDescriptorIdCollection != null) {
			query.where(metadata.protocolModificationDescriptorId.in(aProtocolModificationDescriptorIdCollection, false));
		}

		List<BCcProtocolModificationDescriptorEO> protocolModificationDescriptorList = findAll(query.distinct());
		return protocolModificationDescriptorList;
	}

	@Override
	public List<BCcDataId> getProtocolModificationDescriptorIdList(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			BCcDataId aMinimalProtocolModificationDescriptorId,
			Integer aRecordCount) {

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		appendProtocolModificationDescriptorConditions(
				query,
				metadata,
				aProtocolMassOperationId,
				aMinimalProtocolModificationDescriptorId,
				null,
				aIsOutdated);

		query.orderBy(metadata.protocolModificationDescriptorId.asc());
		List<BCcDataId> recordList = findAll(query.select(metadata.protocolModificationDescriptorId), null, aRecordCount);

		return recordList;
	}

	@Override
	public Long getProtocolModificationDescriptorCount(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			Collection<BCnProtocolOperationDataConsistencyState> aExcludedProtocolOperationDataConsistencyStateCollection) {

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		appendProtocolModificationDescriptorConditions(
				query,
				metadata,
				aProtocolMassOperationId,
				null,
				aExcludedProtocolOperationDataConsistencyStateCollection,
				aIsOutdated);

		Long count = getCount(query);
		return count;
	}

	private void appendProtocolModificationDescriptorConditions(
			HibernateQuery<?> aQuery,
			BCcgProtocolModificationDescriptorEOMetadata aMetadata,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aMinimalProtocolModificationDescriptorId,
			Collection<BCnProtocolOperationDataConsistencyState> aExcludedProtocolOperationDataConsistencyStateCollection,
			Boolean aIsOutdated) {

		if (aProtocolMassOperationId != null) {
			aQuery.where(aMetadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		if (aMinimalProtocolModificationDescriptorId != null) {
			aQuery.where(aMetadata.protocolModificationDescriptorId.gt(aMinimalProtocolModificationDescriptorId));
		}

		if (aExcludedProtocolOperationDataConsistencyStateCollection != null) {
			aQuery.where(aMetadata.dataConsistencyState.notIn(aExcludedProtocolOperationDataConsistencyStateCollection));
		}

		if (aIsOutdated) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(aMetadata.protocol.changeDate.isNotNull().and(aMetadata.protocolChangeDate.isNull()));
			booleanBuilder.or(aMetadata.protocolChangeDate.ne(aMetadata.protocol.changeDate));

			booleanBuilder.or(aMetadata.protocolMassOperation.definitionChangeDate.isNotNull().and(aMetadata.protocolMassOperationDefinitionChangeDate.isNull()));
			booleanBuilder.or(aMetadata.protocolMassOperationDefinitionChangeDate.ne(aMetadata.protocolMassOperation.definitionChangeDate));

			aQuery.where(booleanBuilder);
		}
	}

	@Override
	public List<BCiProtocolModificationDescriptorItemOTO> getProtocolModificationDescriptorItemList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolModificationDescriptorForGridQueryBuilder queryBuilder = createProtocolModificationDescriptorQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolModificationDescriptorItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiProtocolModificationDescriptorItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public List<BCcDataId> getProtocolModificationDescriptorIdList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolModificationDescriptorForGridQueryBuilder queryBuilder = createProtocolModificationDescriptorQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolModificationDescriptorItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		BCcgProtocolModificationDescriptorForGridEOMetadata metadata = queryBuilder.getMetadata();

		List<BCcDataId> list = findAll(query.select(metadata.protocolModificationDescriptorId), aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolModificationDescriptorItemCount(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolModificationDescriptorForGridQueryBuilder queryBuilder = createProtocolModificationDescriptorQueryBuilder(
				aProtocolMassOperationId);
		HibernateQuery<BCiProtocolModificationDescriptorItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcProtocolModificationDescriptorForGridQueryBuilder createProtocolModificationDescriptorQueryBuilder(
			BCcDataId aProtocolMassOperationId) {
		return new BCcProtocolModificationDescriptorForGridQueryBuilder(aProtocolMassOperationId);
	}

	@Override
	public BCcProtocolModificationDescriptorTransactionEO findProtocolModificationDescriptorTransaction(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId) {
		BCcgProtocolModificationDescriptorTransactionEOMetadata metadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;

		return findUniqueByPredicates(
				metadata,
				false,
				metadata.protocol.protocolId.eq(aProtocolId),
				metadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId),
				metadata.transaction.transactionId.eq(aTransactionId));
	}

	@Override
	public BCcProtocolModificationDescriptorTransactionEO findProtocolModificationDescriptorTransaction(
			BCcDataId aProtocolModificationDescriptorId,
			BCcDataId aTransactionId) {
		BCcgProtocolModificationDescriptorTransactionEOMetadata metadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;

		return findUniqueByPredicates(
				metadata,
				false,
				metadata.protocolModificationDescriptor.protocolModificationDescriptorId.eq(aProtocolModificationDescriptorId),
				metadata.transaction.transactionId.eq(aTransactionId));
	}

	@Override
	public BCcProtocolModificationDescriptorTransactionEO insertProtocolModificationDescriptorTransaction(
			BCcProtocolModificationDescriptorTransactionEO aProtocolModificationDescriptorTransactionEO) {
		return insertData(aProtocolModificationDescriptorTransactionEO, true);
	}

	@Override
	public void deleteProtocolModificationDescriptorTransaction(BCcProtocolModificationDescriptorTransactionEO aProtocolModificationDescriptorTransactionEO) {
		deleteData(aProtocolModificationDescriptorTransactionEO);
	}

	@Override
	public List<BCcProtocolModificationDescriptorTransactionEO> getProtocolModificationDescriptorTransactionList(Collection<BCcDataId> aProtocolModificationDescriptorTransactionIdCollection) {
		BCcgProtocolModificationDescriptorTransactionEOMetadata metadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;
		HibernateQuery<BCcProtocolModificationDescriptorTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolModificationDescriptorTransactionIdCollection != null) {
			query.where(metadata.protocolModificationDescriptorTransactionId.in(aProtocolModificationDescriptorTransactionIdCollection));
		}

		List<BCcProtocolModificationDescriptorTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcProtocolModificationDescriptorTransactionEO> getProtocolModificationDescriptorTransactionList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId) {
		BCcgProtocolModificationDescriptorTransactionEOMetadata metadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;
		HibernateQuery<BCcProtocolModificationDescriptorTransactionEO> query = createDetachedQueryFrom(metadata);

		appendProtocolMassOperationDescriptorTransactionCondition(query, metadata, aProtocolMassOperationId);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcProtocolModificationDescriptorTransactionEO> list = findAll(query);
		return list;
	}

	private void appendProtocolMassOperationDescriptorTransactionCondition(
			HibernateQuery<?> aQuery,
			BCcgProtocolModificationDescriptorTransactionEOMetadata aMetadata,
			BCcDataId aProtocolMassOperationId) {

		if (aProtocolMassOperationId != null) {
			BCcgProtocolMassOperationEOMetadata protocolMassOperationMetadata1 = new BCcgProtocolMassOperationEOMetadata("pmo1");
			aQuery.leftJoin(aMetadata.protocolMassOperation, protocolMassOperationMetadata1);

			BCcgProtocolModificationDescriptorEOMetadata protocolModificationDescriptorMetadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
			aQuery.leftJoin(aMetadata.protocolModificationDescriptor, protocolModificationDescriptorMetadata);

			BCcgProtocolMassOperationEOMetadata protocolMassOperationMetadata2 = new BCcgProtocolMassOperationEOMetadata("pmo2");
			aQuery.leftJoin(protocolModificationDescriptorMetadata.protocolMassOperation, protocolMassOperationMetadata2);

			aQuery.where(protocolMassOperationMetadata1.protocolMassOperationId.eq(aProtocolMassOperationId).or(protocolMassOperationMetadata2.protocolMassOperationId.eq(
					aProtocolMassOperationId)));
		}
	}

	@Override
	public List<BCcDataId> getProtocolModificationDescriptorMarketMandantIdList(BCcDataId aProtocolMassOperationId) {

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;

		query.innerJoin(metadata.protocol.protocolBaseCondition, protocolBaseConditionMetadata);
		query.innerJoin(protocolBaseConditionMetadata.protocolType.marketMandant, marketMandantMetadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		List<BCcDataId> resultList = findAll(query.select(marketMandantMetadata.marketMandantId).distinct());
		return resultList;
	}

	@Override
	public List<BCcDataId> getProtocolModificationDescriptorCarModelIdList(
			BCcDataId aProtocolMassOperationId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange) {

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolModificationDescriptorEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;

		query.innerJoin(metadata.protocol.protocolCarModelCollection, protocolCarModelMetadata);
		query.innerJoin(protocolCarModelMetadata.protocolBaseConditionCarModel.carModel, carModelMetadata);

		if (aProtocolMassOperationId != null) {
			query.where(metadata.protocolMassOperation.protocolMassOperationId.eq(aProtocolMassOperationId));
		}

		if (aValidSinceDateRange != null) {
			query.where(protocolCarModelMetadata.validSince.between(aValidSinceDateRange));
		}

		if (aValidUntilDateRange != null) {
			query.where(protocolCarModelMetadata.validUntil.between(aValidUntilDateRange));
		}
		query.where(protocolCarModelMetadata.isDeleted.isFalse());

		List<BCcDataId> resultList = findAll(query.select(carModelMetadata.carModelId).distinct());
		return resultList;
	}

	@Override
	public List<BCiProtocolModificationDescriptorCarModelItemOTO> getProtocolModificationDescriptorCarModelItemList(
			BCcDataId aProtocolModificationDescriptorId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolModificationDescriptorCarModelForGridQueryBuilder queryBuilder = createProtocolModificationDescriptorCarModelForGridQueryBuilder(
				aProtocolModificationDescriptorId);
		HibernateQuery<BCiProtocolModificationDescriptorCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolModificationDescriptorCarModelItemOTO> list = findAll(query);
		return list;
	}

	@Override
	public Long getProtocolModificationDescriptorCarModelItemCount(
			BCcDataId aProtocolModificationDescriptorId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolModificationDescriptorCarModelForGridQueryBuilder queryBuilder = createProtocolModificationDescriptorCarModelForGridQueryBuilder(
				aProtocolModificationDescriptorId);
		HibernateQuery<BCiProtocolModificationDescriptorCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcProtocolModificationDescriptorCarModelForGridQueryBuilder createProtocolModificationDescriptorCarModelForGridQueryBuilder(
			BCcDataId aProtocolModificationDescriptorId) {
		BCcProtocolModificationDescriptorCarModelForGridQueryBuilder queryBuilder = new BCcProtocolModificationDescriptorCarModelForGridQueryBuilder(
				aProtocolModificationDescriptorId);
		return queryBuilder;
	}

	/* Available Protocol Mass Modification Protocol */

	@Override
	public List<BCcDataId> getAvailableProtocolMassModificationProtocolItemIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder queryBuilder =
				createAvailableProtocolMassModificationProtocolForGridQueryBuilder(
						aMarketMandantCondition,
						aProtocolMassOperationId);

		HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> query = queryBuilder
				.buildQuery(aTransactionId, aDataFilter, false, true);

		BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata metadata = queryBuilder.getMetadata();

		List<BCcDataId> data = findAll(query.select(metadata.protocolId), aDataFilter);

		return data;
	}

	@Override
	public BCiAvailableProtocolMassModificationProtocolFlatItemOTO getAvailableProtocolMassModificationProtocolFlatItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId) {

		BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder queryBuilder =
				createAvailableProtocolMassModificationProtocolForGridQueryBuilder(
						aMarketMandantCondition,
						aProtocolMassOperationId);

		HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> query = queryBuilder
				.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aProtocolId);

		BCiAvailableProtocolMassModificationProtocolFlatItemOTO result = findUniqueByQuery(query, false);
		if (result == null) {
			return null;
		}

		resolveAvailableProtocolMassModificationProtocolFlatItemList(List.of(result));

		return result;
	}

	@Override
	public List<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> getAvailableProtocolMassModificationProtocolFlatItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder queryBuilder =
				createAvailableProtocolMassModificationProtocolForGridQueryBuilder(
						aMarketMandantCondition,
						aProtocolMassOperationId);

		HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> query = queryBuilder
				.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> list = findAll(query, aDataFilter);
		resolveAvailableProtocolMassModificationProtocolFlatItemList(list);

		return list;
	}

	private void resolveAvailableProtocolMassModificationProtocolFlatItemList(List<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> aFlatItemList) {
		if (aFlatItemList.isEmpty()) {
			return;
		}

		Set<BCcDataId> protocolIdSet = aFlatItemList.stream().map(BCiAvailableProtocolMassModificationProtocolFlatItemOTO::getProtocolId).collect(
				Collectors.toSet());

		BCcgProtocolModificationDescriptorEOMetadata metadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
		HibernateQuery<BCcProtocolOperationDescriptorForGridEO> query = createDetachedQueryFrom(metadata);

		query.where(BCsQueryPredicateUtils.createInPredicate(
				metadata.protocolMassOperation.operationState,
				BCnProtocolMassOperationState.getOpenStateSet(),
				false));
		query.where(metadata.protocol.protocolId.in(protocolIdSet, false));

		query.groupBy(metadata.protocol.protocolId);

		Map<BCcDataId, Long> protocolMassOperationCountMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.protocol.protocolId).as(metadata.protocolMassOperation.protocolMassOperationId.count()));

		for (BCiAvailableProtocolMassModificationProtocolFlatItemOTO flatItemOTO : aFlatItemList) {
			Long massOperationCount = protocolMassOperationCountMap.getOrDefault(flatItemOTO.getProtocolId(), 0L);
			((BCcgdAvailableProtocolMassModificationProtocolFlatItemOTO) flatItemOTO).setUsedInOtherOpenMassOperation(
					massOperationCount != null && massOperationCount.compareTo(0L) > 0);
		}

	}

	@Override
	public Long getAvailableProtocolMassModificationProtocolFlatItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder queryBuilder =
				createAvailableProtocolMassModificationProtocolForGridQueryBuilder(
						aMarketMandantCondition,
						aProtocolMassOperationId);

		HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> query = queryBuilder
				.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder createAvailableProtocolMassModificationProtocolForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId) {

		BCcProtocolMassOperationEO protocolMassOperationEO = getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		BCcDataId protocolTypeId = null;

		if (protocolMassOperationEO.getProtocolBaseCondition() != null) {
			protocolTypeId = protocolMassOperationEO.getProtocolBaseCondition().getProtocolType().getProtocolTypeId();
		}

		BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder queryBuilder =
				new BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder(
						aMarketMandantCondition,
						protocolMassOperationEO.getMarketId(),
						protocolTypeId,
						aProtocolMassOperationId);

		return queryBuilder;
	}

	/* Protocol authorization */

	@Override
	public BCcProtocolAuthorizationEO findProtocolAuthorization(
			BCcDataId aMarketMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior) {

		BCcgProtocolAuthorizationEOMetadata metadata = BCcgProtocolAuthorizationEOMetadata.protocolAuthorization;
		HibernateQuery<BCcProtocolAuthorizationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.protocolAuthorizationType.eq(aProtocolAuthorizationType));
		query.where(metadata.protocolAuthorizationLevel.eq(aProtocolAuthorizationLevel));
		query.where(metadata.protocolBehavior.eq(aProtocolBehavior));

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findUniqueByQuery(query, false);
		return protocolAuthorizationEO;
	}

	@Override
	public BCcProtocolAuthorizationEO findProtocolAuthorization(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior) {

		BCcgProtocolAuthorizationEOMetadata metadata = BCcgProtocolAuthorizationEOMetadata.protocolAuthorization;
		HibernateQuery<BCcProtocolAuthorizationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		query.where(metadata.protocolAuthorizationType.eq(aProtocolAuthorizationType));
		query.where(metadata.protocolAuthorizationLevel.eq(aProtocolAuthorizationLevel));
		query.where(metadata.protocolBehavior.eq(aProtocolBehavior));

		BCcProtocolAuthorizationEO protocolAuthorizationEO = findUniqueByQuery(query, false);
		return protocolAuthorizationEO;
	}

	@Override
	public BCcProtocolAuthorizationEO getProtocolAuthorization(BCcDataId aProtocolAuthorizationId, LockMode aLockMode) {
		BCcProtocolAuthorizationEO protocolAuthorizationEO = resolveData(BCcProtocolAuthorizationEO.class, aProtocolAuthorizationId, aLockMode);
		return protocolAuthorizationEO;
	}

	@Override
	public BCcProtocolAuthorizationEO insertProtocolAuthorization(BCcProtocolAuthorizationEO aProtocolAuthorizationEO) {
		BCcProtocolAuthorizationEO protocolAuthorizationEO = insertData(aProtocolAuthorizationEO, true);

		return protocolAuthorizationEO;
	}

	@Override
	public List<BCcProtocolAuthorizationCarModelEO> getProtocolAuthorizationCarModelList(
			BCcDataId aProtocolAuthorizationId, BCnProtocolAuthorizationCarModelType aCarModelType) {

		BCcgProtocolAuthorizationCarModelEOMetadata metadata = BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel;
		HibernateQuery<BCcProtocolAuthorizationCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolAuthorizationId != null) {
			query.where(metadata.protocolAuthorization.protocolAuthorizationId.eq(aProtocolAuthorizationId));
		}
		if (aCarModelType != null) {
			query.where(metadata.carModelType.eq(aCarModelType));
		}

		return findAll(query);
	}

	@Override
	public BCcProtocolAuthorizationCarModelEO getProtocolAuthorizationCarModel(
			BCcDataId aProtocolAuthorizationCarModelId,
			LockMode aLockMode) {
		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = resolveData(
				BCcProtocolAuthorizationCarModelEO.class,
				aProtocolAuthorizationCarModelId,
				aLockMode);
		return protocolAuthorizationCarModelEO;
	}

	@Override
	public BCcProtocolAuthorizationCarModelEO insertProtocolAuthorizationCarModel(BCcProtocolAuthorizationCarModelEO aProtocolAuthorizationCarModelEO) {
		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = insertData(aProtocolAuthorizationCarModelEO, true);

		protocolAuthorizationCarModelEO.getProtocolAuthorization().getProtocolAuthorizationCarModelCollection().add(
				protocolAuthorizationCarModelEO);

		return protocolAuthorizationCarModelEO;
	}

	@Override
	public BCiProtocolAuthorizationCarModelFlatItemOTO getProtocolAuthorizationCarModelItem(
			BCcDataId aProtocolAuthorizationCarModelId,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList) {

		BCcProtocolAuthorizationCarModelForGridQueryBuilder queryBuilder = createProtocolAuthorizationCarModelForGridQueryBuilder(
				null,
				null,
				aProtocolAuthorizationPromoCodeFieldDefinitionList,
				aProtocolAuthorizationCarModelTypeList);

		HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> query = queryBuilder.buildQuery(aProtocolAuthorizationCarModelId);

		BCiProtocolAuthorizationCarModelFlatItemOTO protocolAuthorizationCarModelFlatItemOTO = findUniqueByQuery(query, true);

		resolveProtocolAuthorizationCarModelItemList(
				Collections.singletonList(protocolAuthorizationCarModelFlatItemOTO),
				aProtocolAuthorizationPromoCodeFieldDefinitionList);

		return protocolAuthorizationCarModelFlatItemOTO;
	}

	@Override
	public List<BCiProtocolAuthorizationCarModelFlatItemOTO> getProtocolAuthorizationCarModelItemList(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolAuthorizationCarModelForGridQueryBuilder queryBuilder = createProtocolAuthorizationCarModelForGridQueryBuilder(
				aProtocolAuthorizationId,
				aProtocolBaseConditionReferenceDate,
				aProtocolAuthorizationPromoCodeFieldDefinitionList,
				aProtocolAuthorizationCarModelTypeList);

		HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolAuthorizationCarModelFlatItemOTO> list = findAll(query, aDataFilter);

		resolveProtocolAuthorizationCarModelItemList(list, aProtocolAuthorizationPromoCodeFieldDefinitionList);

		return list;
	}

	@Override
	public Long getProtocolAuthorizationCarModelItemCount(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolAuthorizationCarModelForGridQueryBuilder queryBuilder = createProtocolAuthorizationCarModelForGridQueryBuilder(
				aProtocolAuthorizationId,
				aProtocolBaseConditionReferenceDate,
				aProtocolAuthorizationPromoCodeFieldDefinitionList,
				aProtocolAuthorizationCarModelTypeList);
		HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getProtocolAuthorizationCarModelPositionByFilter(
			BCcDataId aProtocolAuthorizationId,
			BCcDataId aProtocolAuthorizationCarModelId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolAuthorizationCarModelForGridQueryBuilder queryBuilder = createProtocolAuthorizationCarModelForGridQueryBuilder(
				aProtocolAuthorizationId,
				aProtocolBaseConditionReferenceDate,
				aProtocolAuthorizationPromoCodeFieldDefinitionList,
				aProtocolAuthorizationCarModelTypeList);

		HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		BCcgProtocolAuthorizationCarModelForGridEOMetadata metadata = queryBuilder.getMetadata();

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(metadata.protocolAuthorizationCarModelId),
				metadata.protocolAuthorizationCarModelId,
				aProtocolAuthorizationCarModelId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;

	}

	private void resolveProtocolAuthorizationCarModelItemList(
			List<BCiProtocolAuthorizationCarModelFlatItemOTO> aProtocolAuthorizationCarModelFlatItemList,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList) {

		if (aProtocolAuthorizationCarModelFlatItemList.isEmpty()) {
			return;
		}

		Map<BCcDataId, List<BCiProtocolAuthorizationRestrictionFlatCellValueOTO>> protocolAuthorizationRestrictionMap;
		Map<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>, String> baseFieldDefinitionIdentMap;

		if (aProtocolAuthorizationPromoCodeFieldDefinitionList == null || aProtocolAuthorizationPromoCodeFieldDefinitionList.isEmpty()) {
			protocolAuthorizationRestrictionMap = Collections.emptyMap();
			baseFieldDefinitionIdentMap = Collections.emptyMap();
		}
		else {

			Set<BCcDataId> protocolAuthorizationCarModelIdSet = aProtocolAuthorizationCarModelFlatItemList.stream()
					.map(BCiProtocolAuthorizationCarModelFlatItemOTO::getProtocolAuthorizationCarModelId)
					.collect(Collectors.toSet());

			Set<BCcDataId> promoCodeIdSet = new HashSet<>();
			Set<BCnProtocolAuthorizationRestrictionValueType> restrictionValueTypeSet = new HashSet<>();

			baseFieldDefinitionIdentMap = new HashMap<>();

			for (BCiProtocolAuthorizationPromoCodeFieldDefinition fieldDefinition : aProtocolAuthorizationPromoCodeFieldDefinitionList) {
				promoCodeIdSet.add(fieldDefinition.getPromoCodeId());
				restrictionValueTypeSet.add(fieldDefinition.getRestrictionValueType());

				baseFieldDefinitionIdentMap.put(
						Pair.of(fieldDefinition.getPromoCodeId(), fieldDefinition.getRestrictionValueType()),
						fieldDefinition.getFieldIdent());
			}

			BCcProtocolAuthorizationRestrictionForGridQueryBuilder queryBuilder = createProtocolAuthorizationRestrictionForGridQueryBuilder(
					protocolAuthorizationCarModelIdSet,
					promoCodeIdSet,
					restrictionValueTypeSet);
			HibernateQuery<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> query = queryBuilder.buildQuery(null, null, true, true);
			List<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> list = findAll(query);

			protocolAuthorizationRestrictionMap = list.stream()
					.collect(Collectors.groupingBy(BCiProtocolAuthorizationRestrictionFlatCellValueOTO::getProtocolAuthorizationCarModelId));

		}

		for (BCiProtocolAuthorizationCarModelFlatItemOTO protocolAuthorizationCarModelFlatItemOTO : aProtocolAuthorizationCarModelFlatItemList) {
			BCcDataId protocolAuthorizationCarModelId = protocolAuthorizationCarModelFlatItemOTO.getProtocolAuthorizationCarModelId();
			List<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> protocolAuthorizationRestrictionFlatCellValueList = protocolAuthorizationRestrictionMap.get(
					protocolAuthorizationCarModelId);

			Map<String, BCiProtocolAuthorizationRestrictionFlatCellValueOTO> restrictionValueMap = new HashMap<>();

			Map<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>, String> fieldDefinitionIdentMap = new HashMap<>(
					baseFieldDefinitionIdentMap);

			if (protocolAuthorizationRestrictionFlatCellValueList != null && !protocolAuthorizationRestrictionFlatCellValueList.isEmpty()) {
				for (BCiProtocolAuthorizationRestrictionFlatCellValueOTO discountFlatCellValueOTO : protocolAuthorizationRestrictionFlatCellValueList) {
					Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType> key = Pair.of(
							discountFlatCellValueOTO.getPromoCodeId(),
							discountFlatCellValueOTO.getRestrictionValueType());
					String fieldIdent = fieldDefinitionIdentMap.remove(key);
					if (fieldIdent != null) {
						restrictionValueMap.put(fieldIdent, discountFlatCellValueOTO);
					}
				}
			}

			for (String fieldIdent : fieldDefinitionIdentMap.values()) {
				restrictionValueMap.put(fieldIdent, null);
			}

			((BCigdProtocolAuthorizationCarModelFlatItemOTO) protocolAuthorizationCarModelFlatItemOTO).setRestrictionValueMap(restrictionValueMap);
		}
	}

	private BCcProtocolAuthorizationCarModelForGridQueryBuilder createProtocolAuthorizationCarModelForGridQueryBuilder(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList) {
		BCcProtocolAuthorizationCarModelForGridQueryBuilder queryBuilder = new BCcProtocolAuthorizationCarModelForGridQueryBuilder(
				aProtocolAuthorizationId,
				aProtocolBaseConditionReferenceDate,
				aProtocolAuthorizationPromoCodeFieldDefinitionList,
				aProtocolAuthorizationCarModelTypeList);

		return queryBuilder;
	}

	private BCcProtocolAuthorizationRestrictionForGridQueryBuilder createProtocolAuthorizationRestrictionForGridQueryBuilder(
			Collection<BCcDataId> aProtocolAuthorizationCarModelIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			Collection<BCnProtocolAuthorizationRestrictionValueType> aRestrictionValueTypeCollection) {

		BCcProtocolAuthorizationRestrictionForGridQueryBuilder queryBuilder = new BCcProtocolAuthorizationRestrictionForGridQueryBuilder(
				aProtocolAuthorizationCarModelIdCollection,
				aPromoCodeIdCollection,
				aRestrictionValueTypeCollection);

		return queryBuilder;
	}

	@Override
	public BCcProtocolAuthorizationRestrictionEO findProtocolAuthorizationRestriction(
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		BCcgProtocolAuthorizationRestrictionEOMetadata metadata = BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction;
		HibernateQuery<BCcProtocolAuthorizationRestrictionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolAuthorizationCarModel.protocolAuthorizationCarModelId.eq(aProtocolAuthorizationCarModelId));
		query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		query.where(metadata.restrictionValueType.eq(aRestrictionValueType));

		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = findUniqueByQuery(query, false);
		return protocolAuthorizationRestrictionEO;
	}

	@Override
	public BCcProtocolAuthorizationRestrictionEO getProtocolAuthorizationRestriction(
			BCcDataId aProtocolAuthorizationRestrictionId,
			LockMode aLockMode) {
		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = resolveData(
				BCcProtocolAuthorizationRestrictionEO.class,
				aProtocolAuthorizationRestrictionId,
				aLockMode);
		return protocolAuthorizationRestrictionEO;
	}

	@Override
	public BCcProtocolAuthorizationRestrictionEO insertProtocolAuthorizationRestriction(BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO) {
		BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = insertData(aProtocolAuthorizationRestrictionEO, true);

		protocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel().getProtocolAuthorizationRestrictionCollection().add(
				protocolAuthorizationRestrictionEO);

		return protocolAuthorizationRestrictionEO;
	}

	@Override
	public void deleteProtocolAuthorizationRestriction(BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO) {
		aProtocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel().getProtocolAuthorizationRestrictionCollection().remove(
				aProtocolAuthorizationRestrictionEO);
		deleteData(aProtocolAuthorizationRestrictionEO);
	}

	@Override
	public List<BCcProtocolAuthorizationRestrictionEO> getProtocolAuthorizationRestrictionList(
			BCcDataId aMarketMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			BCnProtocolAuthorizationCarModelType aProtocolAuthorizationCarModelType,
			BCcDataId aCarModelId,
			BCcDataId aExternalCarLineId,
			BCcDataId aExternalCarUtilizationId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		BCcgProtocolAuthorizationRestrictionEOMetadata metadata = BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction;

		HibernateQuery<BCcProtocolAuthorizationRestrictionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aProtocolAuthorizationType != null || aProtocolAuthorizationLevel != null || aProtocolBehavior != null
				|| aProtocolAuthorizationCarModelType != null || aCarModelId != null || aExternalCarLineId != null
				|| aExternalCarUtilizationId != null) {
			BCcgProtocolAuthorizationCarModelEOMetadata protocolAuthorizationCarModelMetadata = BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel;
			query.join(metadata.protocolAuthorizationCarModel, protocolAuthorizationCarModelMetadata);

			if (aMarketMandantId != null || aProtocolAuthorizationType != null || aProtocolAuthorizationLevel != null
					|| aProtocolBehavior != null) {
				BCcgProtocolAuthorizationEOMetadata protocolAuthorizationMetadata = BCcgProtocolAuthorizationEOMetadata.protocolAuthorization;
				query.join(metadata.protocolAuthorizationCarModel.protocolAuthorization, protocolAuthorizationMetadata);

				if (aMarketMandantId != null) {
					query.where(protocolAuthorizationMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
				}

				if (aProtocolAuthorizationType != null) {
					query.where(protocolAuthorizationMetadata.protocolAuthorizationType.eq(aProtocolAuthorizationType));
				}

				if (aProtocolAuthorizationLevel != null) {
					query.where(protocolAuthorizationMetadata.protocolAuthorizationLevel.eq(aProtocolAuthorizationLevel));
				}

				if (aProtocolBehavior != null) {
					query.where(protocolAuthorizationMetadata.protocolBehavior.eq(aProtocolBehavior));
				}
			}

			if (aProtocolAuthorizationCarModelType != null) {
				query.where(protocolAuthorizationCarModelMetadata.carModelType.eq(aProtocolAuthorizationCarModelType));
			}

			if (aCarModelId != null) {
				query.where(protocolAuthorizationCarModelMetadata.carModel.carModelId.eq(aCarModelId));
			}

			if (aExternalCarLineId != null) {
				query.where(protocolAuthorizationCarModelMetadata.externalCarLine.externalCarLineId.eq(aExternalCarLineId));
			}

			if (aExternalCarUtilizationId != null) {
				query.where(protocolAuthorizationCarModelMetadata.externalCarUtilization.externalCarUtilizationId.eq(aExternalCarUtilizationId));
			}
		}

		if (aPromoCodeId != null) {
			query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		if (aRestrictionValueType != null) {
			query.where(metadata.restrictionValueType.eq(aRestrictionValueType));
		}

		return findAll(query);
	}

	@Override
	public List<BCcProtocolAuthorizationRestrictionEO> getProtocolAuthorizationRestrictionList(
			BCcDataId aProtocolAuthorizationId,
			BCnProtocolAuthorizationCarModelType aProtocolAuthorizationCarModelType,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<Pair<BCcDataId, BCcDataId>> aExternalCarLineAndUtilizationIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		BCcgProtocolAuthorizationRestrictionEOMetadata metadata = BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction;
		HibernateQuery<BCcProtocolAuthorizationRestrictionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolAuthorizationId != null) {
			query.where(metadata.protocolAuthorizationCarModel.protocolAuthorization.protocolAuthorizationId.eq(aProtocolAuthorizationId));
		}
		if (aProtocolAuthorizationCarModelType != null) {
			query.where(metadata.protocolAuthorizationCarModel.carModelType.eq(aProtocolAuthorizationCarModelType));
		}
		if (aCarModelIdCollection != null) {
			query.where(metadata.protocolAuthorizationCarModel.carModel.carModelId.in(aCarModelIdCollection, false));
		}
		if (aExternalCarLineAndUtilizationIdCollection != null) {
			if (aExternalCarLineAndUtilizationIdCollection.isEmpty()) {
				return Collections.emptyList();
			}

			BooleanBuilder predicate = new BooleanBuilder();
			for (Pair<BCcDataId, BCcDataId> externalCarLineAndUtilizationIdPair : aExternalCarLineAndUtilizationIdCollection) {
				predicate.or(
						metadata.protocolAuthorizationCarModel.externalCarLine.externalCarLineId.eq(externalCarLineAndUtilizationIdPair.getLeft())
								.and(metadata.protocolAuthorizationCarModel.externalCarUtilization.externalCarUtilizationId
										.eq(externalCarLineAndUtilizationIdPair.getRight())));
			}

			query.where(predicate.getValue());
		}
		if (aPromoCodeIdCollection != null) {
			query.where(metadata.promoCode.promoCodeId.in(aPromoCodeIdCollection, false));
		}
		if (aRestrictionValueType != null) {
			query.where(metadata.restrictionValueType.eq(aRestrictionValueType));
		}

		List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = findAll(query);
		return protocolAuthorizationRestrictionList;
	}

	@Override
	public Integer getProtocolAuthorizationRestrictionCount(
			BCcDataId aProtocolAuthorizationId,
			Collection<BCnProtocolAuthorizationRestrictionValueType> aRestrictionValueTypeCollection,
			BCnProtocolAuthorizationStatisticsType aProtocolAuthorizationStatisticsType) {

		BCcgProtocolAuthorizationRestrictionEOMetadata metadata = BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction;
		BCcgProtocolAuthorizationCarModelEOMetadata carModelMetadata = BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel;

		HibernateQuery<BCcProtocolAuthorizationRestrictionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolAuthorizationId != null) {
			query.join(metadata.protocolAuthorizationCarModel, carModelMetadata);
			query.where(carModelMetadata.protocolAuthorization.protocolAuthorizationId.eq(aProtocolAuthorizationId));
		}

		if (aRestrictionValueTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.restrictionValueType, aRestrictionValueTypeCollection, false));
		}

		if (aProtocolAuthorizationStatisticsType != null) {
			if (BCnProtocolAuthorizationStatisticsType.EMPTY_DISCOUNT.equals(aProtocolAuthorizationStatisticsType)) {
				query.where(metadata.restrictionValue.isNotNull());
			}
			else if (BCnProtocolAuthorizationStatisticsType.CONFLICT.equals(aProtocolAuthorizationStatisticsType)) {
				query.where(metadata.isConflict.eq(true));
			}
			else if (BCnProtocolAuthorizationStatisticsType.IMPORT_ERROR.equals(aProtocolAuthorizationStatisticsType)) {
				query.where(metadata.isImportError.eq(true));
			}
		}

		Long count = getCount(query);
		int cnt = count == null ? 0 : count.intValue();

		if (BCnProtocolAuthorizationStatisticsType.EMPTY_DISCOUNT.equals(aProtocolAuthorizationStatisticsType)) {

			BCcDataId marketMandantId;
			if (aProtocolAuthorizationId != null) {
				BCcProtocolAuthorizationEO protocolAuthorizationEO = getProtocolAuthorization(aProtocolAuthorizationId, LockMode.NONE);
				marketMandantId = protocolAuthorizationEO.getMarketMandantId();
			}
			else {
				marketMandantId = null;
			}

			long promoCodeCount = getPromoCodeCount(marketMandantId, null, null, null, null);
			if (aRestrictionValueTypeCollection != null) {
				promoCodeCount = promoCodeCount * aRestrictionValueTypeCollection.size();
			}
			else {
				promoCodeCount = promoCodeCount * BCnProtocolAuthorizationRestrictionValueType.values().length;
			}

			BCcgProtocolAuthorizationCarModelEOMetadata protocolAuthorizationCarModelEOMetadata = BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel;
			HibernateQuery<BCcProtocolAuthorizationCarModelEO> carModelQuery = createDetachedQueryFrom(protocolAuthorizationCarModelEOMetadata);

			if (aProtocolAuthorizationId != null) {
				carModelQuery.where(protocolAuthorizationCarModelEOMetadata.protocolAuthorization.protocolAuthorizationId.eq(
						aProtocolAuthorizationId));
			}

			Long carModelCount = getCount(carModelQuery);

			return ((carModelCount == null ? 0 : carModelCount.intValue()) * (int) promoCodeCount) - cnt;
		}
		else {
			return cnt;
		}
	}

	@Override
	public BCcProtocolAuthorizationRestrictionHistoryEO insertProtocolAuthorizationRestrictionHistory(
			BCcProtocolAuthorizationRestrictionHistoryEO aProtocolAuthorizationRestrictionHistoryEO) {
		BCcProtocolAuthorizationRestrictionHistoryEO protocolAuthorizationRestrictionHistoryEO = insertData(
				aProtocolAuthorizationRestrictionHistoryEO,
				true);

		protocolAuthorizationRestrictionHistoryEO.getProtocolAuthorizationRestriction().getProtocolAuthorizationRestrictionHistoryCollection().add(
				protocolAuthorizationRestrictionHistoryEO);

		return protocolAuthorizationRestrictionHistoryEO;

	}

	@Override
	public List<BCiProtocolAuthorizationRestrictionHistoryItemOTO> getProtocolAuthorizationRestrictionHistoryItemList(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder queryBuilder = createProtocolAuthorizationRestrictionHistoryForGridQueryBuilder(
				aProtocolAuthorizationRestrictionId);
		HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolAuthorizationRestrictionHistoryItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolAuthorizationRestrictionHistoryItemCount(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder queryBuilder = createProtocolAuthorizationRestrictionHistoryForGridQueryBuilder(
				aProtocolAuthorizationRestrictionId);
		HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder createProtocolAuthorizationRestrictionHistoryForGridQueryBuilder(
			BCcDataId aProtocolAuthorizationRestrictionId) {
		BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder queryBuilder = new BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder(
				aProtocolAuthorizationRestrictionId);

		return queryBuilder;
	}

	@Override
	public Long getProtocolAuthorizationInconsistencyCount(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			BCcDataId aProtocolBaseConditionId) {

		BCcgProtocolAuthorizationInconsistencyForGridEOMetadata metadata = BCcgProtocolAuthorizationInconsistencyForGridEOMetadata.protocolAuthorizationInconsistencyForGrid;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aProtocolAuthorizationLevel != null) {
			query.where(metadata.protocolAuthorizationLevel.eq(aProtocolAuthorizationLevel));
		}
		if (aCarModelIdCollection != null) {
			query.where(metadata.carModelId.in(aCarModelIdCollection, false));
		}
		if (aPromoCodeIdCollection != null) {
			query.where(metadata.promoCodeId.in(aPromoCodeIdCollection, false));
		}
		if (aProtocolBaseConditionId != null) {
			query.where(metadata.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCiProtocolAuthorizationInconsistencyItemOTO> getProtocolAuthorizationInconsistencyItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolAuthorizationInconsistencyForGridQueryBuilder queryBuilder = createProtocolAuthorizationInconsistencyForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolAuthorizationInconsistencyItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolAuthorizationInconsistencyItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolAuthorizationInconsistencyForGridQueryBuilder queryBuilder = createProtocolAuthorizationInconsistencyForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, false);
		/* Replacement of the default getProjectionId - the unique id is protocolAuthorizationInconsistencyIdent (String) */
		query.select(queryBuilder.getMetadata().protocolAuthorizationInconsistencyIdent);
		Long count = this.getCount(query);
		return count;
	}

	private BCcProtocolAuthorizationInconsistencyForGridQueryBuilder createProtocolAuthorizationInconsistencyForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcProtocolAuthorizationInconsistencyForGridQueryBuilder(aMarketMandantCondition);
	}

	/* Protocol */

	@Override
	public BCcProtocolEO findProtocol(BCcDataId aMarketMandantId, String aProtocolCode) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);
			query.where(protocolBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		query.where(metadata.protocolCode.eq(aProtocolCode));

		BCcProtocolEO protocolEO = findUniqueByQuery(query, false);
		return protocolEO;
	}

	@Override
	public BCcProtocolEO getProtocol(BCcDataId aProtocolId, LockMode aLockMode) {
		BCcProtocolEO protocolEO = resolveData(BCcProtocolEO.class, aProtocolId, aLockMode);
		return protocolEO;
	}

	@Override
	public BCcProtocolEO insertProtocol(BCcProtocolEO aProtocolEO) {

		BCcProtocolEO protocolEO = insertData(aProtocolEO, true);

		BCcCustomerEO customerEO = protocolEO.getCustomer();
		customerEO.getProtocolCollection().add(protocolEO);
		return protocolEO;
	}

	@Override
	public void deleteProtocol(BCcProtocolEO aProtocolEO) {

		aProtocolEO.setLastProtocolHistory(null);

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		Collection<BCcProtocolEO> protocolCollection = customerEO.getProtocolCollection();
		protocolCollection.remove(aProtocolEO);

		/* Deletes the custom car models */
		Map<BCcProtocolBaseConditionCarModelEO, List<BCcProtocolCarModelEO>> protocolBaseConditionCarModelMap = aProtocolEO.getProtocolCarModelCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getProtocolBaseConditionCarModel().getProtocol(), aProtocolEO))
				.collect(Collectors.groupingBy(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel));

		for (Map.Entry<BCcProtocolBaseConditionCarModelEO, List<BCcProtocolCarModelEO>> entry : protocolBaseConditionCarModelMap.entrySet()) {
			List<BCcProtocolCarModelEO> protocolCarModelList = entry.getValue();
			protocolCarModelList.forEach(this::deleteProtocolCarModel);
			deleteProtocolBaseConditionCarModel(entry.getKey());
		}

		BCcgFinancialApprovalEOMetadata financialApprovalMetadata = BCcgFinancialApprovalEOMetadata.financialApproval;
		BCsQueryDslDaoUtils.processReferencedData(
				financialApprovalMetadata,
				financialApprovalMetadata.protocol.protocolId,
				aProtocolEO.getProtocolId(),
				this::deleteData,
				getQueryDslTemplate());

		BCcgProtocolCreationDescriptorEOMetadata protocolCreationDescriptorMetadata = BCcgProtocolCreationDescriptorEOMetadata.protocolCreationDescriptor;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolCreationDescriptorMetadata,
				protocolCreationDescriptorMetadata.protocol.protocolId,
				aProtocolEO.getProtocolId(),
				aProtocolCreationDescriptorEO -> aProtocolCreationDescriptorEO.setProtocol(null),
				getQueryDslTemplate());

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor),
				Collections.singletonList(
						BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor.protocol.protocolId),
				aProtocolEO.getProtocolId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aProtocolEO);
	}

	@Override
	public List<BCcProtocolEO> getProtocolList(Collection<BCcDataId> aProtocolIdCollection) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolIdCollection != null) {
			query.where(metadata.protocolId.in(aProtocolIdCollection, false));
		}

		List<BCcProtocolEO> protocolList = findAll(query.distinct());
		return protocolList;
	}

	@Override
	public List<BCcProtocolEO> getProtocolList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aDataOriginTypeCollection,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aCustomerIdCollection,
			Boolean aIncludeMasterProtocols,
			BCcDataId aLeaserCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			BCcDataId aDealerIdWithoutProtocolDealerAccess,
			BCnProtocolDealerAccessType aProtocolDealerAccessType,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Collection<String> aProtocolCodeCollection,
			BCcDataId aScoringGroupId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCnProtocolCarModelSetType aCarModelSetType,
			Boolean aProtocolCarModelExist,
			Boolean aOverlappingPromoCodeExist,
			Collection<BCcDataId> aPromoCodeIdCollection,
			Collection<BCcDataId> aProtocolTypeIdCollection,
			Collection<BCnProfitabilityStudyState> aCurrentProfitabilityStudyStateCollection,
			BCcDataId aBonusId,
			Collection<BCcDataId> aExcludedProtocolIdCollection,
			Boolean aExistsInvalidProtocolBaseCondition,
			BCnProtocolState... aProtocolStates) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aScoringGroupId != null || aProtocolLevel != null || aProtocolSalesType != null
				|| aCarModelSetType != null || aProtocolTypeIdCollection != null || aDealerIdCollection != null) {
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketMandantId != null) {
				query.where(protocolTypeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
			}
			if (aScoringGroupId != null) {
				BCcgScoringGroupProtocolTypeEOMetadata scoringGroupProtocolTypeMetadata = BCcgScoringGroupProtocolTypeEOMetadata.scoringGroupProtocolType;
				BCcgScoringGroupEOMetadata scoringGroupMetadata = BCcgScoringGroupEOMetadata.scoringGroup;

				query.join(scoringGroupProtocolTypeMetadata).on(protocolTypeMetadata.eq(scoringGroupProtocolTypeMetadata.protocolType));
				query.join(scoringGroupProtocolTypeMetadata.scoringGroup, scoringGroupMetadata);

				query.where(scoringGroupMetadata.scoringGroupId.eq(aScoringGroupId));
			}
			if (aProtocolLevel != null) {
				query.where(protocolTypeMetadata.protocolLevel.eq(aProtocolLevel));
			}
			if (aProtocolSalesType != null) {
				query.where(protocolTypeMetadata.protocolSalesType.eq(aProtocolSalesType));
			}
			if (aCarModelSetType != null) {
				query.where(protocolTypeMetadata.carModelSetType.eq(aCarModelSetType));
			}
			if (aProtocolTypeIdCollection != null) {
				query.where(protocolTypeMetadata.protocolTypeId.in(aProtocolTypeIdCollection, false));
			}

			BCsCommonDaoUtils.appendMarketMandantCondition(
					query,
					aMarketMandantCondition,
					protocolTypeMetadata.marketMandant.market.marketId,
					protocolTypeMetadata.marketMandant.mandant.mandantId,
					protocolTypeMetadata.marketMandant.marketMandantId);

			BCsProtocolDaoUtils.appendProtocolDealerCondition(
					query,
					aDealerIdCollection,
					protocolTypeMetadata.marketMandant.marketMandantId,
					metadata.protocolId,
					metadata.protocolDealerAccessType,
					false);
		}

		if (aDataOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.originType, aDataOriginTypeCollection, false));
		}

		appendCustomerIdCondition(query, metadata, aCustomerId, aCustomerIdCollection, aIncludeMasterProtocols);

		if (aLeaserCustomerId != null) {
			BCcgProtocolLeaserEOMetadata protocolLeaserMetadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolLeaserMetadata);

			subQuery.where(protocolLeaserMetadata.customerLeaser.leaserCustomer.customerId.eq(aLeaserCustomerId));
			subQuery.where(metadata.eq(protocolLeaserMetadata.protocol));

			query.where(subQuery.select(protocolLeaserMetadata.protocolLeaserId).exists());
		}

		if (aIsConfidential != null) {
			query.where(metadata.isConfidential.eq(aIsConfidential));
		}

		if (aProtocolDealerAccessType != null) {
			query.where(metadata.protocolDealerAccessType.eq(aProtocolDealerAccessType));
		}
		if (aDealerIdWithoutProtocolDealerAccess != null) {
			BCcgProtocolDealerAccessEOMetadata protocolDealerAccessMetadata = BCcgProtocolDealerAccessEOMetadata.protocolDealerAccess;
			HibernateQuery<BCcProtocolDealerAccessEO> subQuery = createDetachedQueryFrom(protocolDealerAccessMetadata);

			subQuery.where(protocolDealerAccessMetadata.protocol.protocolId.eq(metadata.protocolId));
			subQuery.where(protocolDealerAccessMetadata.dealer.dealerId.in(aDealerIdWithoutProtocolDealerAccess));

			query.where(subQuery.select(protocolDealerAccessMetadata.protocolDealerAccessId).notExists());
		}
		if (aProtocolFinancingTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolFinancingType, aProtocolFinancingTypeCollection, false));
		}
		if (aProtocolLeaserTypeCollection != null) {
			BCsProtocolDaoUtils.appendProtocolLeaserCondition(query, metadata.protocolId, aProtocolLeaserTypeCollection);
		}

		if (aValidSinceDateRange != null) {
			query.where(metadata.validSince.between(aValidSinceDateRange));
		}

		if (aValidUntilDateRange != null) {
			query.where(metadata.validUntil.between(aValidUntilDateRange));
		}

		if (aProtocolCodeCollection != null) {
			query.where(metadata.protocolCode.in(aProtocolCodeCollection, false));
		}

		if (aProtocolCarModelExist != null) {
			if (aProtocolCarModelExist) {
				query.where(metadata.protocolCarModelCollection.isNotEmpty());
			}
			else {
				query.where(metadata.protocolCarModelCollection.isEmpty());
			}
		}

		if (aOverlappingPromoCodeExist != null) {
			BCcgProtocolPromoCodeEOMetadata protocolPromoCodeEOMetadata = new BCcgProtocolPromoCodeEOMetadata("pc1");
			HibernateQuery<BCcProtocolPromoCodeEO> promoCodeQuery = createDetachedQueryFrom(protocolPromoCodeEOMetadata);

			BCcgProtocolEOMetadata protocolMetadata = new BCcgProtocolEOMetadata("sp1");
			promoCodeQuery.join(protocolPromoCodeEOMetadata.protocol, protocolMetadata);

			BCcgProtocolPromoCodeEOMetadata protocolPromoCodeEOMetadata2 = new BCcgProtocolPromoCodeEOMetadata("pc2");
			promoCodeQuery.join(protocolPromoCodeEOMetadata2)
					.on(protocolPromoCodeEOMetadata.promoCode.eq(protocolPromoCodeEOMetadata2.promoCode)
							.and(protocolMetadata.ne(protocolPromoCodeEOMetadata2.protocol)));

			promoCodeQuery.where(protocolPromoCodeEOMetadata.protocol.protocolId.eq(metadata.protocolId));
			promoCodeQuery.where(protocolMetadata.customer.customerId.eq(protocolPromoCodeEOMetadata2.protocol.customer.customerId));
			promoCodeQuery.where(BCsQueryPredicateUtils.createInPredicate(
					protocolPromoCodeEOMetadata2.protocol.protocolState,
					BCnProtocolState.getValidStates(),
					false));
			promoCodeQuery.where(protocolPromoCodeEOMetadata2.protocol.validSince.loe(protocolMetadata.validUntil));
			promoCodeQuery.where(protocolPromoCodeEOMetadata2.protocol.validUntil.goe(protocolMetadata.validSince));

			if (aOverlappingPromoCodeExist) {
				query.where(promoCodeQuery.exists());
			}
			else {
				query.where(promoCodeQuery.notExists());
			}

		}
		if (aPromoCodeIdCollection != null) {
			BCcgProtocolPromoCodeEOMetadata protocolPromoCodeEOMetadata = BCcgProtocolPromoCodeEOMetadata.protocolPromoCode;

			HibernateQuery<BCcProtocolPromoCodeEO> promoCodeQuery = createDetachedQueryFrom(protocolPromoCodeEOMetadata);
			promoCodeQuery.where(protocolPromoCodeEOMetadata.protocol.protocolId.eq(metadata.protocolId));
			promoCodeQuery.where(protocolPromoCodeEOMetadata.promoCode.promoCodeId.in(aPromoCodeIdCollection, false));

			query.where(promoCodeQuery.exists());
		}
		if (aCurrentProfitabilityStudyStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.currentProfitabilityStudy.state,
					aCurrentProfitabilityStudyStateCollection,
					false));
		}
		if (aBonusId != null) {
			BCcgBonusProtocolEOMetadata bonusProtocolMetadata = BCcgBonusProtocolEOMetadata.bonusProtocol;
			query.join(metadata.bonusProtocolCollection, bonusProtocolMetadata);
			query.where(bonusProtocolMetadata.bonus.bonusId.eq(aBonusId));
		}

		if (aExcludedProtocolIdCollection != null && !aExcludedProtocolIdCollection.isEmpty()) {
			query.where(metadata.protocolId.notIn(aExcludedProtocolIdCollection));
		}

		if (aExistsInvalidProtocolBaseCondition != null) {
			appendExistsInvalidProtocolBaseCondition(query, metadata, aExistsInvalidProtocolBaseCondition);
		}

		if (aProtocolStates != null && aProtocolStates.length > 0) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolState, aProtocolStates, false));
		}

		List<BCcProtocolEO> protocolList = findAll(query.distinct());
		return protocolList;
	}

	private void appendExistsInvalidProtocolBaseCondition(
			HibernateQuery<BCcProtocolEO> aProtocolQuery,
			BCcgProtocolEOMetadata aProtocolMetadata,
			Boolean aExistsInvalidProtocolBaseCondition) {

		if (aExistsInvalidProtocolBaseCondition != null) {
			BooleanExpression invalidBaseConditionExpression = aProtocolMetadata.validSince.notBetween(
					aProtocolMetadata.protocolBaseCondition.validSince,
					aProtocolMetadata.protocolBaseCondition.validUntil);

			BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
			HibernateQuery<?> protocolCarModelSubQuery = createDetachedQueryFrom(protocolCarModelMetadata);

			protocolCarModelSubQuery.where(protocolCarModelMetadata.protocol.eq(aProtocolMetadata));
			protocolCarModelSubQuery.where(protocolCarModelMetadata.protocolBaseConditionReferenceDate.notBetween(
					protocolCarModelMetadata.protocolBaseConditionCarModel.protocolBaseCondition.validSince,
					protocolCarModelMetadata.protocolBaseConditionCarModel.protocolBaseCondition.validUntil));
			protocolCarModelSubQuery.select(protocolCarModelMetadata.protocolCarModelId);

			BCcgProtocolCarModelHistoryEOMetadata protocolCarModelHistoryMetadata = BCcgProtocolCarModelHistoryEOMetadata.protocolCarModelHistory;
			HibernateQuery<?> protocolCarModelHistorySubQuery = createDetachedQueryFrom(protocolCarModelHistoryMetadata);

			protocolCarModelHistorySubQuery.where(protocolCarModelHistoryMetadata.protocolHistory.protocol.eq(aProtocolMetadata));
			protocolCarModelHistorySubQuery.where(protocolCarModelHistoryMetadata.protocolBaseConditionReferenceDate.notBetween(
					protocolCarModelHistoryMetadata.protocolBaseConditionCarModel.protocolBaseCondition.validSince,
					protocolCarModelHistoryMetadata.protocolBaseConditionCarModel.protocolBaseCondition.validUntil));
			protocolCarModelHistorySubQuery.select(protocolCarModelHistoryMetadata.protocolCarModelHistoryId);

			if (aExistsInvalidProtocolBaseCondition) {
				aProtocolQuery.where(invalidBaseConditionExpression
						.or(protocolCarModelHistorySubQuery.exists())
						.or(protocolCarModelHistorySubQuery.exists()));
			}
			else {
				aProtocolQuery.where(invalidBaseConditionExpression.not()
						.and(protocolCarModelHistorySubQuery.notExists())
						.and(protocolCarModelHistorySubQuery.notExists()));
			}
		}
	}

	private void appendCustomerIdCondition(
			HibernateQuery<?> aQuery,
			BCcgProtocolEOMetadata aMetadata,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aCustomerIdCollection,
			Boolean aIncludeMasterProtocols) {

		Collection<BCcDataId> customerIdCollection = null;
		if (aCustomerId != null && aCustomerIdCollection != null) {
			throw new BCxInvalidDataException("At most one of customer id or customer id collection can be supplied (not null).");
		}
		else if (aCustomerId != null) {
			customerIdCollection = Collections.singletonList(aCustomerId);
		}
		else if (aCustomerIdCollection != null) {
			customerIdCollection = aCustomerIdCollection;
		}
		else if (aIncludeMasterProtocols != null) {
			throw new IllegalArgumentException("Either customer id or customer id collection can not be null!");
		}

		if (customerIdCollection != null) {
			if (Boolean.TRUE.equals(aIncludeMasterProtocols)) {
				BCcgProtocolCustomerSubsidiaryAccessEOMetadata customerSubsidiaryAccessMetadata
						= BCcgProtocolCustomerSubsidiaryAccessEOMetadata.protocolCustomerSubsidiaryAccess;
				aQuery.leftJoin(customerSubsidiaryAccessMetadata).on(customerSubsidiaryAccessMetadata.protocol.protocolId.eq(aMetadata.protocolId).and(
						customerSubsidiaryAccessMetadata.customer.customerId.in(customerIdCollection, false)));

				aQuery.where(customerSubsidiaryAccessMetadata.isNotNull().or(aMetadata.customer.customerId.in(customerIdCollection, false)));
			}
			else {
				aQuery.where(aMetadata.customer.customerId.in(customerIdCollection, false));
			}
		}

	}

	@Override
	public List<BCcProtocolEO> getProtocolList(
			BCcDataId aMarketMandantId,
			BCcDataId aCustomerId,
			Boolean aIncludeMasterProtocols, BCcDataId aDealerId,
			String aExternalSystemCode,
			Date aLastExternalSystemLogStartDate,
			Date aLastExternalSystemLogEndDate,
			Boolean aIsExportRequired,
			boolean aCheckExternalProtocol,
			boolean aCheckExternalProtocolCarModel,
			boolean aCheckExternalProtocolDealerAccess,
			boolean aCheckExternalProtocolLeaser,
			boolean aCheckExternalProtocolPromoCode) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aDealerId != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketMandantId != null) {
				query.where(protocolTypeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
			}

			if (aDealerId != null) {
				BCsProtocolDaoUtils.appendProtocolDealerCondition(
						query,
						List.of(aDealerId),
						protocolTypeMetadata.marketMandant.marketMandantId,
						metadata.protocolId,
						metadata.protocolDealerAccessType,
						aMarketMandantId == null);
			}
		}

		appendCustomerIdCondition(query, metadata, aCustomerId, null, aIncludeMasterProtocols);

		if (aLastExternalSystemLogStartDate != null || aLastExternalSystemLogEndDate != null || aIsExportRequired != null) {

			BooleanBuilder externalDataSubQueriesBooleanBuilder = new BooleanBuilder();

			// External protocol exists
			BCcgExternalProtocolEOMetadata externalProtocolMetadata = BCcgExternalProtocolEOMetadata.externalProtocol;
			HibernateQuery<BCcExternalProtocolEO> externalProtocolSubQuery = createDetachedQueryFrom(externalProtocolMetadata);

			externalProtocolSubQuery.where(externalProtocolMetadata.protocol.eq(metadata))
					.where(externalProtocolMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

			if (aCheckExternalProtocol) {
				externalDataSubQueriesBooleanBuilder.or(externalProtocolSubQuery.exists());
			}

			// External protocol car model exists
			BCcgExternalProtocolCarModelEOMetadata externalProtocolCarModelMetadata = BCcgExternalProtocolCarModelEOMetadata.externalProtocolCarModel;
			HibernateQuery<BCcExternalProtocolCarModelEO> externalProtocolCarModelSubQuery = createDetachedQueryFrom(
					externalProtocolCarModelMetadata);

			externalProtocolCarModelSubQuery.where(externalProtocolCarModelMetadata.protocolCarModel.protocol.eq(metadata))
					.where(externalProtocolCarModelMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

			if (aCheckExternalProtocolCarModel) {
				externalDataSubQueriesBooleanBuilder.or(externalProtocolCarModelSubQuery.exists());
			}

			// External protocol dealer access exists
			BCcgExternalProtocolDealerAccessEOMetadata externalProtocolDealerAccessMetadata = BCcgExternalProtocolDealerAccessEOMetadata.externalProtocolDealerAccess;
			HibernateQuery<BCcExternalProtocolDealerAccessEO> externalProtocolDealerAccessSubQuery = createDetachedQueryFrom(
					externalProtocolDealerAccessMetadata);

			externalProtocolDealerAccessSubQuery.where(externalProtocolDealerAccessMetadata.protocolDealerAccess.protocol.eq(metadata))
					.where(externalProtocolDealerAccessMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

			if (aCheckExternalProtocolDealerAccess) {
				externalDataSubQueriesBooleanBuilder.or(externalProtocolDealerAccessSubQuery.exists());
			}

			// External protocol leaser exists
			BCcgExternalProtocolLeaserEOMetadata externalProtocolLeaserMetadata = BCcgExternalProtocolLeaserEOMetadata.externalProtocolLeaser;
			HibernateQuery<BCcExternalProtocolLeaserEO> externalProtocolLeaserSubQuery = createDetachedQueryFrom(externalProtocolLeaserMetadata);

			externalProtocolLeaserSubQuery.where(externalProtocolLeaserMetadata.protocolLeaser.protocol.eq(metadata))
					.where(externalProtocolLeaserMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

			if (aCheckExternalProtocolLeaser) {
				externalDataSubQueriesBooleanBuilder.or(externalProtocolLeaserSubQuery.exists());
			}

			// External protocol promo code exists
			BCcgExternalProtocolPromoCodeEOMetadata externalProtocolPromoCodeMetadata = BCcgExternalProtocolPromoCodeEOMetadata.externalProtocolPromoCode;
			HibernateQuery<BCcExternalProtocolPromoCodeEO> externalProtocolPromoCodeSubQuery = createDetachedQueryFrom(
					externalProtocolPromoCodeMetadata);

			externalProtocolPromoCodeSubQuery.where(externalProtocolPromoCodeMetadata.protocolPromoCode.protocol.eq(metadata))
					.where(externalProtocolPromoCodeMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

			if (aCheckExternalProtocolPromoCode) {
				externalDataSubQueriesBooleanBuilder.or(externalProtocolPromoCodeSubQuery.exists());
			}

			BooleanBuilder externalProtocolBooleanBuilder = new BooleanBuilder();
			BooleanBuilder externalProtocolCarModelBooleanBuilder = new BooleanBuilder();
			BooleanBuilder externalProtocolDealerAccessBooleanBuilder = new BooleanBuilder();
			BooleanBuilder externalProtocolLeaserBooleanBuilder = new BooleanBuilder();
			BooleanBuilder externalProtocolPromoCodeBooleanBuilder = new BooleanBuilder();

			if (aLastExternalSystemLogStartDate != null || aLastExternalSystemLogEndDate != null) {

				BCcgExternalProtocolLogEOMetadata externalProtocolExportLogMetadata = BCcgExternalProtocolLogEOMetadata.externalProtocolLog;
				externalProtocolSubQuery.leftJoin(externalProtocolMetadata.lastExternalExportLog, externalProtocolExportLogMetadata);

				BCcgExternalSystemLogEOMetadata externalProtocolExportSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(
						"externalProtocolExportSystemLogMetadata");
				externalProtocolSubQuery.leftJoin(externalProtocolExportLogMetadata.externalSystemLog, externalProtocolExportSystemLogMetadata);

				externalProtocolBooleanBuilder.or(externalProtocolExportSystemLogMetadata.performedAt.between(
						aLastExternalSystemLogStartDate,
						aLastExternalSystemLogEndDate));

				BCcgExternalProtocolCarModelLogEOMetadata externalProtocolCarModelExportLogMetadata = BCcgExternalProtocolCarModelLogEOMetadata.externalProtocolCarModelLog;
				externalProtocolCarModelSubQuery.leftJoin(
						externalProtocolCarModelMetadata.lastExternalExportLog,
						externalProtocolCarModelExportLogMetadata);

				BCcgExternalSystemLogEOMetadata externalProtocolCarModelExportSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(
						"externalProtocolCarModelExportSystemLogMetadata");
				externalProtocolCarModelSubQuery.leftJoin(
						externalProtocolCarModelExportLogMetadata.externalSystemLog,
						externalProtocolCarModelExportSystemLogMetadata);

				externalProtocolCarModelBooleanBuilder.or(externalProtocolCarModelExportSystemLogMetadata.performedAt.between(
						aLastExternalSystemLogStartDate,
						aLastExternalSystemLogEndDate));

				BCcgExternalProtocolDealerAccessLogEOMetadata externalProtocolDealerAccessExportLogMetadata = BCcgExternalProtocolDealerAccessLogEOMetadata.externalProtocolDealerAccessLog;
				externalProtocolDealerAccessSubQuery.leftJoin(
						externalProtocolDealerAccessMetadata.lastExternalExportLog,
						externalProtocolDealerAccessExportLogMetadata);

				BCcgExternalSystemLogEOMetadata externalProtocolDealerAccessExportSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(
						"externalProtocolDealerAccessExportSystemLogMetadata");
				externalProtocolDealerAccessSubQuery.leftJoin(
						externalProtocolDealerAccessExportLogMetadata.externalSystemLog,
						externalProtocolDealerAccessExportSystemLogMetadata);

				externalProtocolDealerAccessBooleanBuilder.or(externalProtocolDealerAccessExportSystemLogMetadata.performedAt.between(
						aLastExternalSystemLogStartDate,
						aLastExternalSystemLogEndDate));

				BCcgExternalProtocolLeaserLogEOMetadata externalProtocolLeaserLogMetadata = BCcgExternalProtocolLeaserLogEOMetadata.externalProtocolLeaserLog;
				externalProtocolLeaserSubQuery.leftJoin(externalProtocolLeaserMetadata.lastExternalExportLog, externalProtocolLeaserLogMetadata);

				BCcgExternalSystemLogEOMetadata externalProtocolLeaserExportSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(
						"externalProtocolLeaserExportSystemLogMetadata");
				externalProtocolLeaserSubQuery.leftJoin(
						externalProtocolLeaserLogMetadata.externalSystemLog,
						externalProtocolLeaserExportSystemLogMetadata);

				externalProtocolLeaserBooleanBuilder.or(externalProtocolLeaserExportSystemLogMetadata.performedAt.between(
						aLastExternalSystemLogStartDate,
						aLastExternalSystemLogEndDate));

				BCcgExternalProtocolPromoCodeLogEOMetadata externalProtocolPromoCodeExportLogMetadata = BCcgExternalProtocolPromoCodeLogEOMetadata.externalProtocolPromoCodeLog;
				externalProtocolPromoCodeSubQuery.leftJoin(
						externalProtocolPromoCodeMetadata.lastExternalExportLog,
						externalProtocolPromoCodeExportLogMetadata);

				BCcgExternalSystemLogEOMetadata externalProtocolPromoCodeExportSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(
						"externalProtocolPromoCodeExportSystemLogMetadata");
				externalProtocolPromoCodeSubQuery.leftJoin(
						externalProtocolPromoCodeExportLogMetadata.externalSystemLog,
						externalProtocolPromoCodeExportSystemLogMetadata);

				externalProtocolPromoCodeBooleanBuilder.or(externalProtocolPromoCodeExportSystemLogMetadata.performedAt.between(
						aLastExternalSystemLogStartDate,
						aLastExternalSystemLogEndDate));
			}

			if (aIsExportRequired != null) {
				externalProtocolBooleanBuilder.or(externalProtocolMetadata.isExportRequired.eq(aIsExportRequired));
				externalProtocolCarModelBooleanBuilder.or(externalProtocolCarModelMetadata.isExportRequired.eq(aIsExportRequired));
				externalProtocolDealerAccessBooleanBuilder.or(externalProtocolDealerAccessMetadata.isExportRequired.eq(aIsExportRequired));
				externalProtocolLeaserBooleanBuilder.or(externalProtocolLeaserMetadata.isExportRequired.eq(aIsExportRequired));
				externalProtocolPromoCodeBooleanBuilder.or(externalProtocolPromoCodeMetadata.isExportRequired.eq(aIsExportRequired));
			}

			externalProtocolSubQuery.where(externalProtocolBooleanBuilder);
			externalProtocolCarModelSubQuery.where(externalProtocolCarModelBooleanBuilder);
			externalProtocolDealerAccessSubQuery.where(externalProtocolDealerAccessBooleanBuilder);
			externalProtocolLeaserSubQuery.where(externalProtocolLeaserBooleanBuilder);
			externalProtocolPromoCodeSubQuery.where(externalProtocolPromoCodeBooleanBuilder);

			query.where(externalDataSubQueriesBooleanBuilder);
		}

		List<BCcProtocolEO> protocolList = findAll(query.distinct());
		return protocolList;
	}

	@Override
	public List<BCcDataId> getProtocolIdList(
			BCcDataId aMarketId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Boolean aExistProtocolCarModelWithInvalidBaseCondition,
			BCcDataId aMinimalProtocolId,
			Integer aRecordCount) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null || aMarketMandantIdCollection != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketId != null) {
				query.where(protocolTypeMetadata.marketMandant.market.marketId.eq(aMarketId));
			}
			if (aMarketMandantIdCollection != null) {
				query.where(protocolTypeMetadata.marketMandant.marketMandantId.in(aMarketMandantIdCollection, false));
			}
		}

		if (aCustomerCareType != null) {
			query.where(metadata.customer.customerCareType.eq(aCustomerCareType));
		}

		if (aProtocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolState, aProtocolStateCollection, false));
		}

		if (aExistProtocolCarModelWithInvalidBaseCondition != null) {
			appendExistsInvalidProtocolBaseCondition(query, metadata, aExistProtocolCarModelWithInvalidBaseCondition);
		}

		if (aMinimalProtocolId != null) {
			query.where(metadata.protocolId.gt(aMinimalProtocolId));
		}
		query.orderBy(metadata.protocolId.asc());

		List<BCcDataId> list = findAll(query.select(metadata.protocolId), null, aRecordCount);
		return list;
	}

	@Override
	public Long getProtocolCount(
			BCcDataId aMarketId, Collection<BCcDataId> aMarketMandantIdCollection,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			BCcDataId aCarModelId) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<BCcProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null || aMarketMandantIdCollection != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketId != null) {
				query.where(protocolTypeMetadata.marketMandant.market.marketId.eq(aMarketId));
			}
			if (aMarketMandantIdCollection != null) {
				query.where(protocolTypeMetadata.marketMandant.marketMandantId.in(aMarketMandantIdCollection, false));
			}
		}
		if (aCustomerCareType != null) {
			query.where(metadata.customer.customerCareType.eq(aCustomerCareType));
		}
		if (aProtocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolState, aProtocolStateCollection, false));
		}
		if (aCarModelId != null) {
			BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolCarModelMetadata);

			subQuery.where(protocolCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(aCarModelId));
			subQuery.where(protocolCarModelMetadata.protocol.eq(metadata));
			subQuery.where(protocolCarModelMetadata.isDeleted.eq(false));

			query.where(subQuery.select(protocolCarModelMetadata.protocolCarModelId).exists());
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public boolean resolveProtocolExist(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCcgProtocolEOMetadata metadata = BCcgProtocolEOMetadata.protocol;
		HibernateQuery<Boolean> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null || aMandantId != null) {

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(metadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketId != null) {
				query.where(protocolTypeMetadata.marketMandant.market.marketId.eq(aMarketId));
			}
			if (aMandantId != null) {
				query.where(protocolTypeMetadata.marketMandant.mandant.mandantId.eq(aMandantId));
			}
		}

		boolean exist = getExist(query);
		return exist;
	}

	@Override
	public Map<BCnProtocolResponsibleUserGroup, Integer> getProtocolResponsibleUserGroupMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			Boolean aIsOpenProtocolState,
			Collection<BCnProtocolResponsibleUserGroup> aProtocolResponsibleUserGroupCollection) {

		BCcgProtocolForGridEOMetadata metadata = BCcgProtocolForGridEOMetadata.protocolForGrid;
		HibernateQuery<BCcProtocolForGridEO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				aMarketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (aIsConfidential != null) {
			query.where(metadata.isConfidential.eq(aIsConfidential));
		}
		if (aOwnerUserId != null) {
			query.where(metadata.ownerUserId.eq(aOwnerUserId));
		}
		if (aOwnerAreaType != null) {
			query.where(metadata.ownerAreaType.eq(aOwnerAreaType));
		}
		if (aIsOpenProtocolState != null) {
			query.where(metadata.isOpenProtocolState.eq(aIsOpenProtocolState));
		}
		if (aProtocolResponsibleUserGroupCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.responsibleUserGroup, aProtocolResponsibleUserGroupCollection, false));
		}

		query.groupBy(metadata.responsibleUserGroup);
		Map<BCnProtocolResponsibleUserGroup, Integer> protocolRequestStateMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.responsibleUserGroup).as(metadata.protocolId.count().intValue()));

		return protocolRequestStateMap;

	}

	@Override
	public Map<BCnProtocolState, Integer> getProtocolStateMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Boolean aIsOpenProtocolState) {

		BCcgProtocolForGridEOMetadata metadata = BCcgProtocolForGridEOMetadata.protocolForGrid;
		HibernateQuery<BCcProtocolForGridEO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				aMarketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (aIsConfidential != null) {
			query.where(metadata.isConfidential.eq(aIsConfidential));
		}
		if (aOwnerUserId != null) {
			query.where(metadata.ownerUserId.eq(aOwnerUserId));
		}
		if (aOwnerAreaType != null) {
			query.where(metadata.ownerAreaType.eq(aOwnerAreaType));
		}
		if (aIsOpenProtocolState != null) {
			query.where(metadata.isOpenProtocolState.eq(aIsOpenProtocolState));
		}

		if (aProtocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolState, aProtocolStateCollection, false));
		}

		query.groupBy(metadata.protocolState);
		Map<BCnProtocolState, Integer> protocolRequestStateMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.protocolState).as(metadata.protocolId.count().intValue()));

		return protocolRequestStateMap;
	}

	@Override
	public List<BCiProtocolItemOTO> getProtocolItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId, Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolForGridQueryBuilder queryBuilder = createProtocolForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aIsConfidential,
				aDealerIdCollection,
				aProtocolStateCollection,
				aProtocolFinancingTypeCollection,
				aProtocolLeaserTypeCollection);
		HibernateQuery<BCiProtocolItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId, Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolForGridQueryBuilder queryBuilder = createProtocolForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aIsConfidential,
				aDealerIdCollection,
				aProtocolStateCollection,
				aProtocolFinancingTypeCollection,
				aProtocolLeaserTypeCollection);
		HibernateQuery<BCiProtocolItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public List<BCcDataId> getProtocolItemIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolForGridQueryBuilder queryBuilder = createProtocolForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId
				, aIsConfidential,
				aDealerIdCollection,
				aProtocolStateCollection,
				aProtocolFinancingTypeCollection,
				aProtocolLeaserTypeCollection);
		HibernateQuery<BCiProtocolItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		List<BCcDataId> list = findAll(query.select(queryBuilder.getIdentProjection()));
		return list;
	}

	private BCcProtocolForGridQueryBuilder createProtocolForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection) {

		BCcProtocolForGridQueryBuilder queryBuilder = new BCcProtocolForGridQueryBuilder(
				aMarketMandantCondition,
				aCustomerId,
				aIsConfidential,
				aDealerIdCollection,
				aProtocolStateCollection,
				aProtocolFinancingTypeCollection,
				aProtocolLeaserTypeCollection);

		return queryBuilder;
	}

	@Override
	public Date getMinimalProtocolValidSince(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId) {

		BCcgProtocolPromoCodeEOMetadata metadata = BCcgProtocolPromoCodeEOMetadata.protocolPromoCode;
		HibernateQuery<BCcProtocolPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.promoCode.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aPromoCodeId != null) {
			query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		Date minimalValidSince = findUniqueByQuery(query.select(metadata.protocol.validSince.min()), false);
		return minimalValidSince;
	}

	@Override
	public Date getMaximalProtocolValidUntil(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId) {

		BCcgProtocolPromoCodeEOMetadata metadata = BCcgProtocolPromoCodeEOMetadata.protocolPromoCode;
		HibernateQuery<BCcProtocolPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.promoCode.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aPromoCodeId != null) {
			query.where(metadata.promoCode.promoCodeId.eq(aPromoCodeId));
		}

		Date maximalValidUntil = findUniqueByQuery(query.select(metadata.protocol.validUntil.max()), false);
		return maximalValidUntil;
	}

	/**
	 * Finds protocol number sequence for the market mandant.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aYear year
	 * @return protocol number sequence
	 */
	@Override
	public BCcProtocolNumberSequenceEO findOrCreateProtocolNumberSequence(
			BCcDataId aMarketMandantId,
			Integer aYear) {

		BCcProtocolNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgProtocolNumberSequenceEOMetadata.protocolNumberSequence,
				(HibernateQuery<BCcProtocolNumberSequenceEO> aQuery, BCcgProtocolNumberSequenceEOMetadata aMetadata) -> {
					aQuery.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					aQuery.where(aMetadata.year.eq(aYear));
				},
				() -> {
					Integer initialNumber = 1;
					BCcMarketMandantEO marketMandantEO = resolveData(BCcMarketMandantEO.class, aMarketMandantId, LockMode.NONE);

					BCcProtocolNumberSequenceEO protocolNumberSequenceEO = new BCcProtocolNumberSequenceEO();
					protocolNumberSequenceEO.setMarketMandant(marketMandantEO);
					protocolNumberSequenceEO.setYear(aYear);
					protocolNumberSequenceEO.setNextProtocolNumber(initialNumber);
					protocolNumberSequenceEO.setNextProtocolCarModelNumber(initialNumber);
					protocolNumberSequenceEO.setNextProtocolRequestNumber(initialNumber);
					protocolNumberSequenceEO.setNextProtocolRequestCarModelNumber(initialNumber);
					protocolNumberSequenceEO.setNextProtocolTypeNumber(initialNumber);
					protocolNumberSequenceEO.setNextProtocolBaseConditionNumber(initialNumber);
					protocolNumberSequenceEO.setNextScoringGroupNumber(initialNumber);
					protocolNumberSequenceEO = insertData(protocolNumberSequenceEO, true);

					return protocolNumberSequenceEO;
				});

		return resultEO;

	}

	@Override
	public List<BCcProtocolNumberSequenceEO> getProtocolNumberSequenceList(BCcDataId aMarketMandantId) {

		BCcgProtocolNumberSequenceEOMetadata metadata = BCcgProtocolNumberSequenceEOMetadata.protocolNumberSequence;
		HibernateQuery<BCcProtocolNumberSequenceEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));

		List<BCcProtocolNumberSequenceEO> protocolNumberSequenceList = findAll(query);
		return protocolNumberSequenceList;
	}

	@Override
	public BCcExternalProtocolEO getExternalProtocol(BCcDataId aExternalProtocolId, LockMode aLockMode) {
		BCcExternalProtocolEO externalProtocolEO = resolveData(BCcExternalProtocolEO.class, aExternalProtocolId, aLockMode);
		return externalProtocolEO;
	}

	@Override
	public BCcExternalProtocolEO findExternalProtocol(BCcDataId aProtocolId, BCcDataId aMarketMandantId, String aExternalSystemCode) {

		BCcgExternalProtocolEOMetadata metadata = BCcgExternalProtocolEOMetadata.externalProtocol;
		HibernateQuery<BCcExternalProtocolEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolId.eq(aProtocolId));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

		BCcExternalProtocolEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcExternalProtocolEO findExternalProtocol(BCcDataId aMarketMandantId, String aExternalSystemCode, String aExternalDataIdent) {
		BCcgExternalProtocolEOMetadata metadata = BCcgExternalProtocolEOMetadata.externalProtocol;
		HibernateQuery<BCcExternalProtocolEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalDataIdent.eq(aExternalDataIdent));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));

		BCcExternalProtocolEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcExternalProtocolEO insertExternalProtocol(BCcExternalProtocolEO aExternalProtocolEO) {
		BCcExternalProtocolEO externalProtocolEO = insertData(aExternalProtocolEO, true);
		externalProtocolEO.getProtocol().getExternalProtocolCollection().add(externalProtocolEO);
		return externalProtocolEO;
	}

	@Override
	public List<BCcExternalProtocolEO> getExternalProtocolList(
			BCcDataId aMarketId,
			String aExternalSystemCode,
			Boolean aIsExportRequired) {

		HibernateQuery<BCcExternalProtocolEO> query = getExternalProtocolQuery(
				BCcgExternalProtocolEOMetadata.externalProtocol,
				aMarketId,
				null,
				aExternalSystemCode,
				aIsExportRequired,
				null);

		List<BCcExternalProtocolEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getExternalProtocolIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolEOMetadata metadata = BCcgExternalProtocolEOMetadata.externalProtocol;
		HibernateQuery<BCcExternalProtocolEO> query = getExternalProtocolQuery(
				metadata,
				null,
				aMarketMandantId,
				aExternalSystemCode,
				aIsExportRequired,
				aLastExternalSystemLogId);

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolId));
		return result;
	}

	private HibernateQuery<BCcExternalProtocolEO> getExternalProtocolQuery(
			BCcgExternalProtocolEOMetadata aMetadata,
			BCcDataId aMarketId,
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		HibernateQuery<BCcExternalProtocolEO> query = createDetachedQueryFrom(aMetadata);

		if (aMarketMandantId != null || aMarketId != null) {
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(aMetadata.protocol.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			if (aMarketId != null) {
				query.where(protocolTypeMetadata.marketMandant.market.marketId.eq(aMarketId));
			}
			if (aMarketMandantId != null) {
				query.where(protocolTypeMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
			}
		}
		if (aExternalSystemCode != null) {
			query.where(aMetadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(aMetadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(aMetadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		return query;
	}

	@Override
	public BCcExternalProtocolLogEO insertExternalProtocolLog(BCcExternalProtocolLogEO aExternalProtocolLogEO) {
		BCcExternalProtocolLogEO externalProtocolLogEO = insertData(aExternalProtocolLogEO, true);
		externalProtocolLogEO.getExternalProtocol().getExternalLogCollection().add(externalProtocolLogEO);

		return externalProtocolLogEO;
	}

	@Override
	public void deleteExternalProtocolLog(BCcExternalProtocolLogEO aExternalProtocolLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(aExternalProtocolLogEO.getExternalProtocol(), aExternalProtocolLogEO);
		deleteData(aExternalProtocolLogEO);
	}

	@Override
	public BCcProtocolTransactionEO getProtocolTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId) {

		BCcgProtocolTransactionEOMetadata metadata = BCcgProtocolTransactionEOMetadata.protocolTransaction;

		HibernateQuery<BCcProtocolTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolId.eq(aProtocolId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolTransactionEO protocolTransactionEO = findUniqueByQuery(query, true);
		return protocolTransactionEO;
	}

	@Override
	public BCcProtocolTransactionEO insertProtocolTransaction(BCcProtocolTransactionEO aProtocolTransactionEO) {

		BCcProtocolTransactionEO protocolTransactionEO = insertData(aProtocolTransactionEO, true);
		return protocolTransactionEO;
	}

	@Override
	public List<BCcProtocolTransactionEO> getProtocolTransactionList(BCcDataId aProtocolId) {

		BCcgProtocolTransactionEOMetadata metadata = BCcgProtocolTransactionEOMetadata.protocolTransaction;

		HibernateQuery<BCcProtocolTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		List<BCcProtocolTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcProtocolHistoryEO insertProtocolHistory(BCcProtocolHistoryEO aProtocolHistoryEO) {
		BCcProtocolHistoryEO protocolHistoryEO = insertData(aProtocolHistoryEO, true);
		protocolHistoryEO.getProtocol().getProtocolHistoryCollection().add(protocolHistoryEO);
		return protocolHistoryEO;
	}

	@Override
	public List<BCiProtocolHistoryItemOTO> getProtocolHistoryItemList(BCcDataId aProtocolId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolHistoryForGridQueryBuilder queryBuilder = createProtocolHistoryForGridQueryBuilder(aProtocolId);
		HibernateQuery<BCiProtocolHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolHistoryItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolHistoryItemCount(BCcDataId aProtocolId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolHistoryForGridQueryBuilder queryBuilder = createProtocolHistoryForGridQueryBuilder(aProtocolId);
		HibernateQuery<BCiProtocolHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, false);
		/* Replacement of the default getProjectionId - the unique id is protocolHistoryIdent (String) */
		query.select(queryBuilder.getMetadata().protocolHistoryIdent);
		Long count = getCount(query);

		return count;
	}

	private BCcProtocolHistoryForGridQueryBuilder createProtocolHistoryForGridQueryBuilder(BCcDataId aProtocolId) {
		BCcProtocolHistoryForGridQueryBuilder queryBuilder = new BCcProtocolHistoryForGridQueryBuilder(aProtocolId);

		return queryBuilder;
	}

	@Override
	public BCcProtocolPromoCodeEO getProtocolPromoCode(BCcDataId aProtocolPromoCodeId, LockMode aLockMode) {
		BCcProtocolPromoCodeEO protocolPromoCodeEO = resolveData(BCcProtocolPromoCodeEO.class, aProtocolPromoCodeId, aLockMode);
		return protocolPromoCodeEO;
	}

	@Override
	public BCcProtocolPromoCodeEO insertProtocolPromoCode(BCcProtocolPromoCodeEO aProtocolPromoCodeEO) {

		BCcProtocolPromoCodeEO result = insertData(aProtocolPromoCodeEO, true);
		result.getProtocol().getProtocolPromoCodeCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolPromoCode(BCcProtocolPromoCodeEO aProtocolPromoCodeEO) {
		BCcProtocolEO protocolEO = aProtocolPromoCodeEO.getProtocol();

		protocolEO.getProtocolPromoCodeCollection().remove(aProtocolPromoCodeEO);

		deleteData(aProtocolPromoCodeEO);
	}

	@Override
	public BCcProtocolPromoCodeHistoryEO insertProtocolPromoCodeHistory(BCcProtocolPromoCodeHistoryEO aProtocolPromoCodeHistoryEO) {
		BCcProtocolPromoCodeHistoryEO protocolPromoCodeHistoryEO = insertData(aProtocolPromoCodeHistoryEO, true);

		protocolPromoCodeHistoryEO.getProtocolHistory().getProtocolPromoCodeHistoryCollection().add(protocolPromoCodeHistoryEO);

		return protocolPromoCodeHistoryEO;
	}

	@Override
	public BCcExternalProtocolPromoCodeEO getExternalProtocolPromoCode(BCcDataId aExternalProtocolPromoCodeId, LockMode aLockMode) {
		BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = resolveData(
				BCcExternalProtocolPromoCodeEO.class,
				aExternalProtocolPromoCodeId,
				aLockMode);
		return externalProtocolPromoCodeEO;
	}

	@Override
	public BCcExternalProtocolPromoCodeEO insertExternalProtocolPromoCode(BCcExternalProtocolPromoCodeEO aExternalProtocolPromoCodeEO) {
		BCcExternalProtocolPromoCodeEO externalProtocolPromoCodeEO = insertData(aExternalProtocolPromoCodeEO, true);
		externalProtocolPromoCodeEO.getProtocolPromoCode().getExternalProtocolPromoCodeCollection().add(externalProtocolPromoCodeEO);
		return externalProtocolPromoCodeEO;
	}

	@Override
	public List<BCcDataId> getExternalProtocolPromoCodeIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolPromoCodeEOMetadata metadata = BCcgExternalProtocolPromoCodeEOMetadata.externalProtocolPromoCode;
		HibernateQuery<BCcExternalProtocolPromoCodeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolPromoCodeBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocolPromoCode.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolPromoCodeBaseConditionMetadata);

			query.where(protocolPromoCodeBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolPromoCodeId));
		return result;
	}

	@Override
	public BCcExternalProtocolPromoCodeLogEO insertExternalProtocolPromoCodeLog(BCcExternalProtocolPromoCodeLogEO aExternalProtocolPromoCodeLogEO) {
		BCcExternalProtocolPromoCodeLogEO externalProtocolPromoCodeLogEO = insertData(aExternalProtocolPromoCodeLogEO, true);
		externalProtocolPromoCodeLogEO.getExternalProtocolPromoCode().getExternalLogCollection().add(externalProtocolPromoCodeLogEO);

		return externalProtocolPromoCodeLogEO;
	}

	@Override
	public void deleteExternalProtocolPromoCodeLog(BCcExternalProtocolPromoCodeLogEO aExternalProtocolPromoCodeLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolPromoCodeLogEO.getExternalProtocolPromoCode(),
				aExternalProtocolPromoCodeLogEO);
		deleteData(aExternalProtocolPromoCodeLogEO);
	}

	@Override
	public BCcProtocolBenefitEO getProtocolBenefit(BCcDataId aProtocolBenefitId, LockMode aLockMode) {
		BCcProtocolBenefitEO protocolBenefitEO = resolveData(BCcProtocolBenefitEO.class, aProtocolBenefitId, aLockMode);
		return protocolBenefitEO;
	}

	@Override
	public BCcProtocolBenefitEO insertProtocolBenefit(BCcProtocolBenefitEO aProtocolBenefitEO) {

		BCcProtocolBenefitEO result = insertData(aProtocolBenefitEO, true);
		result.getProtocol().getProtocolBenefitCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolBenefit(BCcProtocolBenefitEO aProtocolBenefitEO) {
		Iterator<BCcProtocolBenefitHistoryEO> iterator = aProtocolBenefitEO.getProtocolBenefitHistoryCollection().iterator();
		while (iterator.hasNext()) {
			BCcProtocolBenefitHistoryEO protocolBenefitHistoryEO = iterator.next();
			protocolBenefitHistoryEO.setProtocolBenefit(null);
			iterator.remove();
		}

		BCcProtocolEO protocolEO = aProtocolBenefitEO.getProtocol();
		protocolEO.getProtocolBenefitCollection().remove(aProtocolBenefitEO);
		deleteData(aProtocolBenefitEO);
	}

	@Override
	public BCcProtocolBenefitHistoryEO insertProtocolBenefitHistory(BCcProtocolBenefitHistoryEO aProtocolBenefitHistoryEO) {
		BCcProtocolBenefitHistoryEO result = insertData(aProtocolBenefitHistoryEO, true);
		result.getProtocolHistory().getProtocolBenefitHistoryCollection().add(result);
		result.getProtocolBenefit().getProtocolBenefitHistoryCollection().add(result);

		return result;
	}

	@Override
	public BCcProtocolCarModelEO getProtocolCarModel(BCcDataId aProtocolCarModelId, LockMode aLockMode) {
		BCcProtocolCarModelEO protocolCarModelEO = resolveData(BCcProtocolCarModelEO.class, aProtocolCarModelId, aLockMode);
		return protocolCarModelEO;
	}

	@Override
	public BCcProtocolCarModelEO insertProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCcProtocolCarModelEO result = insertData(aProtocolCarModelEO, true);
		result.getProtocol().getProtocolCarModelCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModelEO) {
		BCcProtocolEO protocolEO = aProtocolCarModelEO.getProtocol();

		protocolEO.getProtocolCarModelCollection().remove(aProtocolCarModelEO);

		deleteData(aProtocolCarModelEO);
	}

	@Override
	public List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			Boolean aIsDeleted) {

		BCcgProtocolCarModelEOMetadata metadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;

		HibernateQuery<BCcProtocolCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aProtocolBaseConditionCarModelId != null) {
			query.where(metadata.protocolBaseConditionCarModel.protocolBaseConditionCarModelId.eq(aProtocolBaseConditionCarModelId));
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcProtocolCarModelEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aProtocolId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCcDataId aCarModelId,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			String aCarModelVersionCode,
			Boolean aInvalidProtocolBaseCondition,
			Boolean aIsDeleted) {

		BCcgProtocolCarModelEOMetadata metadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		HibernateQuery<BCcProtocolCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aValidSinceStartDate != null || aValidSinceEndDate != null) {
			query.where(metadata.validSince.between(aValidSinceStartDate, aValidSinceEndDate));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(metadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		if (aCarModelId != null || aCarModelAttributeMap != null || aCarModelVersionCode != null) {
			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
			query.join(metadata.protocolBaseConditionCarModel.carModel, carModelMetadata);

			if (aCarModelId != null) {
				query.where(carModelMetadata.carModelId.eq(aCarModelId));
			}
			if (aCarModelAttributeMap != null) {
				BCsCarModelDaoUtils.appendCarModelAttributeValueConditions(
						query,
						carModelMetadata,
						aCarModelAttributeMap);
			}
			if (aCarModelVersionCode != null) {
				BCcgCarModelVersionEOMetadata carModelVersionMetadata = BCcgCarModelVersionEOMetadata.carModelVersion;
				HibernateQuery<Object> subQuery = createDetachedQueryFrom(carModelVersionMetadata);

				subQuery.where(carModelVersionMetadata.carModel.eq(carModelMetadata));
				subQuery.where(carModelVersionMetadata.externalCarModelVersion.carModelVersionCode.eq(aCarModelVersionCode));

				query.where(subQuery.select(carModelVersionMetadata.carModelVersionId).exists());
			}
		}

		if (aInvalidProtocolBaseCondition != null) {
			BooleanExpression expression = metadata.protocolBaseConditionReferenceDate.between(
					metadata.protocolBaseConditionCarModel.protocolBaseCondition.validSince,
					metadata.protocolBaseConditionCarModel.protocolBaseCondition.validUntil);
			if (aInvalidProtocolBaseCondition) {
				query.where(expression.not());
			}
			else {
				query.where(expression);
			}
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcProtocolCarModelEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolState> aProtocolStateList,
			BCcDateRange aProtocolValidSinceDateRange,
			BCcDateRange aProtocolValidUntilDateRange,
			Boolean aIsConfidential,
			Boolean aIsDeleted,
			BCcDataId aLastProtocolCarModelId,
			int aRecordCount) {

		BCcgProtocolCarModelEOMetadata metadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		HibernateQuery<BCcProtocolCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;

			query.leftJoin(metadata.protocol, protocolMetadata);
			query.leftJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);
			query.leftJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);
			query.leftJoin(protocolTypeMetadata.marketMandant, marketMandantMetadata);
			query.where(marketMandantMetadata.marketMandantId.eq(aMarketMandantId));
		}

		if (aProtocolStateList != null) {
			query.where(metadata.protocol.protocolState.in(aProtocolStateList));
		}

		if (aProtocolValidSinceDateRange != null) {
			query.where(metadata.protocol.validSince.between(aProtocolValidSinceDateRange));
		}

		if (aProtocolValidUntilDateRange != null) {
			query.where(metadata.protocol.validUntil.between(aProtocolValidUntilDateRange));
		}

		if (aIsConfidential != null) {
			query.where(metadata.protocol.isConfidential.eq(aIsConfidential));
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		if (aLastProtocolCarModelId != null) {
			query.where(metadata.protocolCarModelId.gt(aLastProtocolCarModelId));
		}

		query.orderBy(metadata.protocolCarModelId.asc());

		List<BCcProtocolCarModelEO> resultList = findAll(query, null, aRecordCount);
		return resultList;
	}

	@Override
	public BCiProtocolCarModelFlatItemOTO getProtocolCarModelItem(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aTransactionId) {

		BCiProtocolCarModelFlatItemOTO resultOTO = executeProtocolCarModelForGridQuery(
				null,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				null,
				aTransactionId,
				null,
				true,
				true,
				(aQuery, aDataFilterITO) -> {
					BCiProtocolCarModelFlatItemOTO locResultOTO = findUniqueByQuery(aQuery, false);
					return locResultOTO;
				},
				null);

		if (resultOTO == null) {
			throw createDataNotFoundException("Unique record was not found.");
		}

		if (aTransactionId != null) {
			resolveProtocolCarModelItemList(List.of(resultOTO), aTransactionId);
		}

		return resultOTO;
	}

	@Override
	public List<BCiProtocolCarModelFlatItemOTO> getProtocolCarModelItemList(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		List<BCiProtocolCarModelFlatItemOTO> list = executeProtocolCarModelForGridQuery(aProtocolId,
				null,
				null,
				aReferenceDate,
				aTransactionId,
				aDataFilter,
				true,
				true,
				(aQuery, aDataFilterITO) -> {
					List<BCiProtocolCarModelFlatItemOTO> locList = findAll(aQuery, aDataFilterITO);
					return locList;
				}, (aProtocolCarModelFlatItemList1, aProtocolCarModelFlatItemList2) -> {

					Stream<BCiProtocolCarModelFlatItemOTO> stream = Stream.of(
							aProtocolCarModelFlatItemList1.stream(),
							aProtocolCarModelFlatItemList2.stream()).flatMap(e -> e);

					if (aDataFilter != null) {
						Map<Class<?>, Comparator<Object>> comparatorMap = Map.of(String.class, createLocaleDependentStringComparator());
						Comparator<BCiProtocolCarModelFlatItemOTO> protocolCarModelFlatItemOTOComparator = createDataFilterComparator(
								aDataFilter,
								BCcProtocolCarModelForGridQueryBuilder.getDefaultSort(),
								BCcgdProtocolCarModelFlatItemOTO.class,
								comparatorMap,
								true);
						if (protocolCarModelFlatItemOTOComparator != null) {
							stream = stream.sorted(protocolCarModelFlatItemOTOComparator);
						}

						stream = stream.skip(aDataFilter.getStartIndex()).limit(aDataFilter.getRecordCount());
					}

					List<BCiProtocolCarModelFlatItemOTO> locList = stream.collect(Collectors.toList());
					return locList;
				});

		if (aTransactionId != null) {
			resolveProtocolCarModelItemList(list, aTransactionId);
		}

		return list;
	}

	@Override
	public Long getProtocolCarModelItemCount(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		Long count = executeProtocolCarModelForGridQuery(
				aProtocolId,
				null,
				null,
				aReferenceDate,
				aTransactionId,
				aDataFilter,
				false,
				false,
				(aQuery, aDataFilterITO) -> {
					Long locCount = this.getCount(aQuery);
					return locCount;
				}, (aCount1, aCount2) -> {
					if (aCount1 == null) {
						return aCount2;
					}
					if (aCount2 == null) {
						return aCount1;
					}
					return aCount1 + aCount2;
				});

		return count;
	}

	private <T> T executeProtocolCarModelForGridQuery(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter,
			boolean aAppendProjection,
			boolean aAppendOrderBy,
			BiFunction<HibernateQuery<BCiProtocolCarModelFlatItemOTO>, BCiDataFilterITO<?>, T> aQueryExecutor,
			BinaryOperator<T> aMergeFunction) {

		if (aTransactionId == null) {
			BCcProtocolCarModelForGridQueryBuilder queryBuilder = createProtocolCarModelForGridQueryBuilder(
					aProtocolId,
					aProtocolCarModelId,
					aProtocolCarModelTransactionId,
					aReferenceDate,
					BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.NO_TRANSACTION);

			HibernateQuery<BCiProtocolCarModelFlatItemOTO> query = queryBuilder.buildQuery(
					null,
					aDataFilter,
					aAppendProjection,
					aAppendOrderBy);
			T result = aQueryExecutor.apply(query, aDataFilter);
			return result;
		}
		if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null) {
			T result;
			if (aProtocolCarModelId != null) {
				HibernateQuery<BCiProtocolCarModelFlatItemOTO> query = createProtocolCarModelItemQuery(
						aProtocolId,
						aProtocolCarModelId,
						aProtocolCarModelTransactionId,
						aReferenceDate,
						aTransactionId,
						aDataFilter,
						aAppendProjection,
						aAppendOrderBy,
						BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS);
				result = aQueryExecutor.apply(query, aDataFilter);
			}
			else {
				HibernateQuery<BCiProtocolCarModelFlatItemOTO> query = createProtocolCarModelItemQuery(
						aProtocolId,
						null,
						aProtocolCarModelTransactionId,
						aReferenceDate,
						aTransactionId,
						aDataFilter,
						aAppendProjection,
						aAppendOrderBy,
						BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.NEW_PROTOCOL_CAR_MODELS);
				result = aQueryExecutor.apply(query, aDataFilter);
				if (result == null) {
					query = createProtocolCarModelItemQuery(
							aProtocolId,
							null,
							aProtocolCarModelTransactionId,
							aReferenceDate,
							aTransactionId,
							aDataFilter,
							aAppendProjection,
							aAppendOrderBy,
							BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS);
					result = aQueryExecutor.apply(query, aDataFilter);
				}
			}

			return result;
		}

		HibernateQuery<BCiProtocolCarModelFlatItemOTO> existingProtocolCarModelQuery = createProtocolCarModelItemQuery(
				aProtocolId,
				null,
				null,
				aReferenceDate,
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy,
				BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS);
		HibernateQuery<BCiProtocolCarModelFlatItemOTO> newProtocolCarModelQuery = createProtocolCarModelItemQuery(
				aProtocolId,
				null,
				null,
				aReferenceDate,
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy,
				BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode.NEW_PROTOCOL_CAR_MODELS);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter(
				aDataFilter.getSimpleCriteria(),
				aDataFilter.getAdvancedCriteria(),
				aDataFilter.getRecordCount(),
				aDataFilter.getStartIndex());

		emptyFilter.setStartIndex(null);
		emptyFilter.setRecordCount(null);

		T existingProtocolCarModelQueryResult = aQueryExecutor.apply(existingProtocolCarModelQuery, emptyFilter);
		T newProtocolCarModelQueryResult = aQueryExecutor.apply(newProtocolCarModelQuery, emptyFilter);

		T result = aMergeFunction.apply(existingProtocolCarModelQueryResult, newProtocolCarModelQueryResult);
		return result;

	}

	private HibernateQuery<BCiProtocolCarModelFlatItemOTO> createProtocolCarModelItemQuery(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter,
			boolean aAppendProjection,
			boolean aAppendOrderBy,
			BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode aQueryBuilderMode) {

		BCcProtocolCarModelForGridQueryBuilder queryBuilder = createProtocolCarModelForGridQueryBuilder(
				aProtocolId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				aReferenceDate,
				aQueryBuilderMode);
		HibernateQuery<BCiProtocolCarModelFlatItemOTO> query = queryBuilder.buildQuery(
				aTransactionId,
				aDataFilter,
				aAppendProjection,
				aAppendOrderBy);

		return query;
	}

	private void resolveProtocolCarModelItemList(List<BCiProtocolCarModelFlatItemOTO> aList, BCcDataId aTransactionId) {

		Map<BCcDataId, Integer> protocolCarModelOptionCountMap = resolveProtocolCarModelOptionCountMap(aTransactionId);
		Map<BCcDataId, Integer> protocolCarModelVersionCountMap = resolveProtocolCarModelVersionCountMap(aTransactionId);

		for (BCiProtocolCarModelFlatItemOTO protocolCarModelFlatItemOTO : aList) {

			int protocolCarModelOptionCount = 0;
			int carModelOptionCount = 0;
			int protocolCarModelVersionCount = 0;
			int carModelVersionCount = 0;
			if (protocolCarModelFlatItemOTO.getProtocolCarModelId() != null) {

				protocolCarModelOptionCount += protocolCarModelFlatItemOTO.getProtocolCarModelOptionCount();
				protocolCarModelOptionCount += protocolCarModelOptionCountMap.getOrDefault(protocolCarModelFlatItemOTO.getProtocolCarModelId(), 0);

				protocolCarModelVersionCount += protocolCarModelFlatItemOTO.getProtocolCarModelVersionCount();
				protocolCarModelVersionCount += protocolCarModelVersionCountMap.getOrDefault(
						protocolCarModelFlatItemOTO.getProtocolCarModelId(),
						0);

				if (protocolCarModelFlatItemOTO.getProtocolCarModelTransactionId() == null) {
					carModelOptionCount = BCsCommonUtils.coalesce(protocolCarModelFlatItemOTO.getCarModelOptionCount(), 0);
					carModelVersionCount = BCsCommonUtils.coalesce(protocolCarModelFlatItemOTO.getCarModelVersionCount(), 0);
				}

			}
			if (protocolCarModelFlatItemOTO.getProtocolCarModelTransactionId() != null) {

				protocolCarModelOptionCount += protocolCarModelOptionCountMap.getOrDefault(
						protocolCarModelFlatItemOTO.getProtocolCarModelTransactionId(),
						0);

				protocolCarModelVersionCount += protocolCarModelVersionCountMap.getOrDefault(
						protocolCarModelFlatItemOTO.getProtocolCarModelTransactionId(),
						0);

				BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = getProtocolCarModelTransaction(
						protocolCarModelFlatItemOTO.getProtocolCarModelTransactionId(),
						LockMode.NONE);

				BCcCarModelTransactionEO carModelTransactionEO = protocolCarModelTransactionEO.getCarModelTransaction();
				if (carModelTransactionEO != null) {
					carModelOptionCount = carModelTransactionEO.getCarModelOptionCollection().size();
					carModelVersionCount = carModelTransactionEO.getCarModelVersionCollection().size();
				}
				else if (protocolCarModelTransactionEO.getProtocolBaseConditionCarModel() != null) {
					/* HPTASK simon.kohout 16.12.2021 12:25 add this case to the filter... */
					BCcCarModelEO carModelEO = protocolCarModelTransactionEO.getProtocolBaseConditionCarModel().getCarModel();
					carModelOptionCount = carModelEO.getCarModelOptionCollection().size();
					carModelVersionCount = carModelEO.getCarModelVersionCollection().size();
				}
				else {
					carModelOptionCount = BCsCommonUtils.coalesce(protocolCarModelFlatItemOTO.getCarModelOptionCount(), 0);
					carModelVersionCount = BCsCommonUtils.coalesce(protocolCarModelFlatItemOTO.getCarModelVersionCount(), 0);
				}
			}

			((BCigdProtocolCarModelFlatItemOTO) protocolCarModelFlatItemOTO).setProtocolCarModelOptionCount(protocolCarModelOptionCount);
			((BCigdProtocolCarModelFlatItemOTO) protocolCarModelFlatItemOTO).setCarModelOptionCount(carModelOptionCount);

			((BCigdProtocolCarModelFlatItemOTO) protocolCarModelFlatItemOTO).setProtocolCarModelVersionCount(protocolCarModelVersionCount);
			((BCigdProtocolCarModelFlatItemOTO) protocolCarModelFlatItemOTO).setCarModelVersionCount(carModelVersionCount);
		}

	}

	private Map<BCcDataId, Integer> resolveProtocolCarModelOptionCountMap(BCcDataId aTransactionId) {
		List<BCcProtocolCarModelOptionTransactionEO> protocolCarModelOptionTransactionList = getProtocolCarModelOptionTransactionList(
				aTransactionId, null, null);
		Map<BCcDataId, Integer> protocolCarModelOptionCountMap = new HashMap<>();

		for (BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO : protocolCarModelOptionTransactionList) {
			if (protocolCarModelOptionTransactionEO.getProtocolCarModel() != null) {
				protocolCarModelOptionCountMap.compute(
						protocolCarModelOptionTransactionEO.getProtocolCarModel().getProtocolCarModelId(),
						(key, value) -> value == null ? 1 : value + 1);
			}
			else if (protocolCarModelOptionTransactionEO.getProtocolCarModelTransaction() != null) {
				protocolCarModelOptionCountMap.compute(
						protocolCarModelOptionTransactionEO.getProtocolCarModelTransaction().getProtocolCarModelTransactionId(),
						(key, value) -> value == null ? 1 : value + 1);
			}
			else if (protocolCarModelOptionTransactionEO.getProtocolCarModelOption() != null) {
				if (protocolCarModelOptionTransactionEO.isDeleted()) {
					protocolCarModelOptionCountMap.compute(
							protocolCarModelOptionTransactionEO.getProtocolCarModelOption().getProtocolCarModel().getProtocolCarModelId(),
							(key, value) -> value == null ? -1 : value - 1);
				}
			}
			else {
				throw new IllegalStateException(
						"Inconsistent data. Either protocolCarModel, protocolCarModelTransaction or protocolCarModelOption should be defined");
			}

		}

		return protocolCarModelOptionCountMap;
	}

	private Map<BCcDataId, Integer> resolveProtocolCarModelVersionCountMap(BCcDataId aTransactionId) {
		List<BCcProtocolCarModelVersionTransactionEO> protocolCarModelOptionTransactionList = getProtocolCarModelVersionTransactionList(
				aTransactionId, null, null);
		Map<BCcDataId, Integer> protocolCarModelVersionCountMap = new HashMap<>();

		for (BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO : protocolCarModelOptionTransactionList) {
			if (protocolCarModelVersionTransactionEO.getProtocolCarModel() != null) {
				protocolCarModelVersionCountMap.compute(
						protocolCarModelVersionTransactionEO.getProtocolCarModel().getProtocolCarModelId(),
						(key, value) -> value == null ? 1 : value + 1);
			}
			else if (protocolCarModelVersionTransactionEO.getProtocolCarModelTransaction() != null) {
				protocolCarModelVersionCountMap.compute(
						protocolCarModelVersionTransactionEO.getProtocolCarModelTransaction().getProtocolCarModelTransactionId(),
						(key, value) -> value == null ? 1 : value + 1);
			}
			else if (protocolCarModelVersionTransactionEO.getProtocolCarModelVersion() != null) {
				if (protocolCarModelVersionTransactionEO.isDeleted()) {
					protocolCarModelVersionCountMap.compute(
							protocolCarModelVersionTransactionEO.getProtocolCarModelVersion().getProtocolCarModel().getProtocolCarModelId(),
							(key, value) -> value == null ? -1 : value - 1);
				}
			}
			else {
				throw new IllegalStateException(
						"Inconsistent data. Either protocolCarModel, protocolCarModelTransaction or protocolCarModelOption should be defined");
			}

		}

		return protocolCarModelVersionCountMap;
	}

	private BCcProtocolCarModelForGridQueryBuilder createProtocolCarModelForGridQueryBuilder(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			Date aReferenceDate,
			BCcProtocolCarModelForGridQueryBuilder.BCnProtocolCarModelQueryBuilderMode aBuilderMode) {
		BCcProtocolCarModelForGridQueryBuilder queryBuilder = new BCcProtocolCarModelForGridQueryBuilder(
				aProtocolId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				aReferenceDate,
				aBuilderMode);

		return queryBuilder;
	}

	private <T> Comparator<T> createDataFilterComparator(
			BCiDataFilterITO<?> aDataFilter,
			BCiGridConfigSortITO aDefaultGridConfigSortITO,
			Class<? extends T> aClass,
			Map<Class<?>, Comparator<Object>> aComparatorMap,
			boolean aNullLast) {

		Stream<BCiGridConfigSortITO> stream;
		if (aDataFilter == null || aDataFilter.getSort() == null || aDataFilter.getSort().isEmpty()) {
			if (aDefaultGridConfigSortITO == null) {
				return null;
			}
			stream = Stream.of(aDefaultGridConfigSortITO);
		}
		else {
			if (aDefaultGridConfigSortITO == null) {
				stream = aDataFilter.getSort().stream();
			}
			else {
				stream = Stream.concat(aDataFilter.getSort().stream(), Stream.of(aDefaultGridConfigSortITO));
			}
		}

		Comparator<T> comparator = stream.map(aGridConfigSortITO -> {
			String propertyName = aGridConfigSortITO.getName();
			PropertyDescriptor propertyDescriptor = BeanUtils.getPropertyDescriptor(aClass, propertyName);
			if (propertyDescriptor == null) {
				throw new IllegalStateException("Invalid property! [" + propertyName + "]");
			}

			Class<?> propertyType = propertyDescriptor.getPropertyType();
			Comparator<T> locComparator;

			Comparator<Object> defaultComparator = aComparatorMap == null ? null : aComparatorMap.get(propertyType);
			if (defaultComparator != null) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, propertyType),
							Comparator.nullsLast(defaultComparator));
				}
				else {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, propertyType),
							Comparator.nullsFirst(defaultComparator));
				}
			}
			else if (propertyType == String.class) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, String.class),
							Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
				}
				else {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, String.class),
							Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER));
				}
			}
			else if (Comparable.class.isAssignableFrom(propertyType)) {
				if (aNullLast) {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, Comparable.class),
							Comparator.nullsLast(Comparator.naturalOrder()));
				}
				else {
					locComparator = Comparator.comparing(
							creteComparatorKeyExtractor(propertyDescriptor, Comparable.class),
							Comparator.nullsFirst(Comparator.naturalOrder()));
				}
			}
			else {
				throw new IllegalStateException("Field can not be compared! [" + propertyName + "]");
			}
			if (BCnSortType.DESC.equals(aGridConfigSortITO.getType())) {
				locComparator = locComparator.reversed();
			}

			return locComparator;
		}).reduce(Comparator::thenComparing).orElse(null);

		return comparator;
	}

	private Comparator<Object> createLocaleDependentStringComparator() {
		Collator collator = Collator.getInstance(Locale.UK);
		collator.setStrength(Collator.PRIMARY);
		return collator;
	}

	private <T, S> Function<T, S> creteComparatorKeyExtractor(
			PropertyDescriptor aPropertyDescriptor,
			Class<S> aKeyClass) {

		if (!aKeyClass.isAssignableFrom(aPropertyDescriptor.getPropertyType())) {
			throw new IllegalArgumentException(
					"Invalid property descriptor [" + aPropertyDescriptor.getName() + "]. The type [" + aKeyClass + "] is expected");
		}

		Function<T, S> extractor = e -> {
			Object value;
			try {
				value = aPropertyDescriptor.getReadMethod().invoke(e);
			}
			catch (IllegalAccessException | InvocationTargetException exception) {
				throw new IllegalStateException("Can not obtain the property [" + aPropertyDescriptor.getName() + "]", exception);
			}

			return aKeyClass.cast(value);
		};
		return extractor;
	}

	@Override
	public BCcProtocolCarModelTransactionEO getProtocolCarModelTransaction(BCcDataId aProtocolCarModelTransactionId, LockMode aLockMode) {
		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = resolveData(
				BCcProtocolCarModelTransactionEO.class,
				aProtocolCarModelTransactionId,
				aLockMode);
		return protocolCarModelTransactionEO;
	}

	@Override
	public BCcProtocolCarModelTransactionEO findProtocolCarModelTransaction(BCcDataId aProtocolCarModelId, BCcDataId aTransactionId) {

		BCcgProtocolCarModelTransactionEOMetadata metadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;

		HibernateQuery<BCcProtocolCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolCarModel.protocolCarModelId.eq(aProtocolCarModelId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = findUniqueByQuery(query, false);
		return protocolCarModelTransactionEO;
	}

	@Override
	public BCcProtocolCarModelTransactionEO findProtocolCarModelTransaction(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCcgProtocolCarModelTransactionEOMetadata metadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;

		HibernateQuery<BCcProtocolCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolId.eq(aProtocolId).or(metadata.protocolCarModel.protocol.protocolId.eq(aProtocolId)));
		query.where(metadata.protocolBaseConditionCarModel.protocolBaseConditionCarModelId.eq(aProtocolBaseConditionCarModelId)
				.or(metadata.protocolCarModel.protocolBaseConditionCarModel.protocolBaseConditionCarModelId.eq(aProtocolBaseConditionCarModelId)));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolCarModelTransactionEO protocolCarModelTransactionEO = findUniqueByQuery(query, false);
		return protocolCarModelTransactionEO;
	}

	@Override
	public BCcProtocolCarModelTransactionEO insertProtocolCarModelTransaction(BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {
		return insertData(aProtocolCarModelTransactionEO, true);
	}

	@Override
	public void deleteProtocolCarModelTransaction(BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction),
				Collections.singletonList(
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction.protocolCarModelTransaction.protocolCarModelTransactionId),
				aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());
		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction),
				Collections.singletonList(
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction.protocolCarModelTransaction.protocolCarModelTransactionId),
				aProtocolCarModelTransactionEO.getProtocolCarModelTransactionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aProtocolCarModelTransactionEO);
	}

	@Override
	public List<BCcProtocolCarModelTransactionEO> getProtocolCarModelTransactionList(BCcDataId aProtocolCarModelId) {

		BCcgProtocolCarModelTransactionEOMetadata metadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;
		HibernateQuery<BCcProtocolCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolCarModelId != null) {
			query.where(metadata.protocolCarModel.protocolCarModelId.eq(aProtocolCarModelId));
		}

		List<BCcProtocolCarModelTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcProtocolCarModelTransactionEO> getProtocolCarModelTransactionList(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate) {

		BCcgProtocolCarModelTransactionEOMetadata metadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;
		HibernateQuery<BCcProtocolCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
		query.leftJoin(metadata.protocol, protocolMetadata);

		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		query.leftJoin(metadata.protocolCarModel, protocolCarModelMetadata);

		query.where((protocolMetadata.protocolId.eq(aProtocolId).or(protocolCarModelMetadata.protocol.protocolId.eq(aProtocolId))));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		if (aValidSinceStartDate != null || aValidSinceEndDate != null) {
			query.where(metadata.validSince.between(aValidSinceStartDate, aValidSinceEndDate));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(metadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		List<BCcProtocolCarModelTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcExternalProtocolCarModelEO getExternalProtocolCarModel(BCcDataId aExternalProtocolCarModelId, LockMode aLockMode) {
		BCcExternalProtocolCarModelEO externalProtocolCarModelEO = resolveData(
				BCcExternalProtocolCarModelEO.class,
				aExternalProtocolCarModelId,
				aLockMode);
		return externalProtocolCarModelEO;
	}

	@Override
	public BCcExternalProtocolCarModelEO insertExternalProtocolCarModel(BCcExternalProtocolCarModelEO aExternalProtocolCarModelEO) {
		BCcExternalProtocolCarModelEO externalProtocolCarModelEO = insertData(aExternalProtocolCarModelEO, true);
		externalProtocolCarModelEO.getProtocolCarModel().getExternalProtocolCarModelCollection().add(externalProtocolCarModelEO);
		return externalProtocolCarModelEO;
	}

	@Override
	public List<BCcDataId> getExternalProtocolCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			BCnExternalProtocolCarModelType aExternalProtocolCarModelType,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolCarModelEOMetadata metadata = BCcgExternalProtocolCarModelEOMetadata.externalProtocolCarModel;
		HibernateQuery<BCcExternalProtocolCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolCarModelBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocolCarModel.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolCarModelBaseConditionMetadata);

			query.where(protocolCarModelBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aExternalProtocolCarModelType != null) {
			query.where(metadata.externalProtocolCarModelType.eq(aExternalProtocolCarModelType));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolCarModelId));
		return result;
	}

	@Override
	public BCcExternalProtocolCarModelLogEO insertExternalProtocolCarModelLog(BCcExternalProtocolCarModelLogEO aExternalProtocolCarModelLogEO) {
		BCcExternalProtocolCarModelLogEO externalProtocolCarModelLogEO = insertData(aExternalProtocolCarModelLogEO, true);
		externalProtocolCarModelLogEO.getExternalProtocolCarModel().getExternalLogCollection().add(externalProtocolCarModelLogEO);

		return externalProtocolCarModelLogEO;
	}

	@Override
	public void deleteExternalProtocolCarModelLog(BCcExternalProtocolCarModelLogEO aExternalProtocolCarModelLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolCarModelLogEO.getExternalProtocolCarModel(),
				aExternalProtocolCarModelLogEO);
		deleteData(aExternalProtocolCarModelLogEO);
	}

	@Override
	public BCcProtocolCarModelHistoryEO insertProtocolCarModelHistory(BCcProtocolCarModelHistoryEO aProtocolCarModelHistoryEO) {
		BCcProtocolCarModelHistoryEO protocolCarModelHistoryEO = insertData(aProtocolCarModelHistoryEO, true);
		protocolCarModelHistoryEO.getProtocolCarModel().getProtocolCarModelHistoryCollection().add(protocolCarModelHistoryEO);
		protocolCarModelHistoryEO.getProtocolHistory().getProtocolCarModelHistoryCollection().add(protocolCarModelHistoryEO);
		return protocolCarModelHistoryEO;
	}

	@Override
	public List<BCcProtocolCarModelHistoryEO> getProtocolCarModelHistoryList(BCcDataId aProtocolId, Boolean aInvalidProtocolBaseCondition) {

		BCcgProtocolCarModelHistoryEOMetadata metadata = BCcgProtocolCarModelHistoryEOMetadata.protocolCarModelHistory;
		HibernateQuery<BCcProtocolCarModelHistoryEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolId != null) {
			query.where(metadata.protocolHistory.protocol.protocolId.eq(aProtocolId));
		}

		if (aInvalidProtocolBaseCondition != null) {
			BooleanExpression expression = metadata.protocolBaseConditionReferenceDate.between(
					metadata.protocolBaseConditionCarModel.protocolBaseCondition.validSince,
					metadata.protocolBaseConditionCarModel.protocolBaseCondition.validUntil);
			if (aInvalidProtocolBaseCondition) {
				query.where(expression.not());
			}
			else {
				query.where(expression);
			}
		}

		List<BCcProtocolCarModelHistoryEO> resultList = findAll(query);
		return resultList;
	}

	/* Protocol car model option */

	@Override
	public BCcProtocolCarModelOptionEO findProtocolCarModelOption(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId) {

		BCcgProtocolCarModelOptionEOMetadata metadata = BCcgProtocolCarModelOptionEOMetadata.protocolCarModelOption;
		HibernateQuery<BCcProtocolCarModelOptionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolCarModel.protocolCarModelId.eq(aProtocolCarModelId));
		query.where(metadata.carModelOption.carModelOptionId.eq(aCarModelOptionId));

		BCcProtocolCarModelOptionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolCarModelOptionEO insertProtocolCarModelOption(BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {
		BCcProtocolCarModelOptionEO protocolCarModelOptionEO = insertData(aProtocolCarModelOptionEO, true);
		protocolCarModelOptionEO.getProtocolCarModel().getProtocolCarModelOptionCollection().add(protocolCarModelOptionEO);
		return protocolCarModelOptionEO;
	}

	@Override
	public void deleteProtocolCarModelOption(BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {

		BCcgProtocolCarModelOptionTransactionEOMetadata protocolCarModelOptionTransactionMetadata = BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolCarModelOptionTransactionMetadata,
				protocolCarModelOptionTransactionMetadata.protocolCarModelOption.protocolCarModelOptionId,
				aProtocolCarModelOptionEO.getProtocolCarModelOptionId(),
				aProtocolCarModelOptionTransactionEO -> {
					if (aProtocolCarModelOptionTransactionEO.isDeleted()) {
						deleteProtocolCarModelOptionTransaction(aProtocolCarModelOptionTransactionEO);
					}
					else {
						aProtocolCarModelOptionTransactionEO.setProtocolCarModelOption(null);
						aProtocolCarModelOptionTransactionEO.setProtocolCarModel(aProtocolCarModelOptionEO.getProtocolCarModel());
						aProtocolCarModelOptionTransactionEO.setCarModelOption(aProtocolCarModelOptionEO.getCarModelOption());
					}
				},
				getQueryDslTemplate());

		aProtocolCarModelOptionEO.getProtocolCarModel().getProtocolCarModelOptionCollection().remove(aProtocolCarModelOptionEO);
		deleteData(aProtocolCarModelOptionEO);
	}

	/* Protocol car model option transaction */

	@Override
	public BCcProtocolCarModelOptionTransactionEO findProtocolCarModelOptionTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId) {

		BCcgProtocolCarModelOptionTransactionEOMetadata metadata = BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction;
		HibernateQuery<BCcProtocolCarModelOptionTransactionEO> query = createDetachedQueryFrom(metadata);

		appendProtocolCarModelOptionTransactionConditions(
				query,
				metadata,
				aTransactionId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				aCarModelOptionId);

		BCcProtocolCarModelOptionTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	private void appendProtocolCarModelOptionTransactionConditions(
			HibernateQuery<BCcProtocolCarModelOptionTransactionEO> aQuery,
			BCcgProtocolCarModelOptionTransactionEOMetadata aMetadata,
			BCcDataId aTransactionId, BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelOptionId) {

		if (aTransactionId != null) {
			aQuery.where(aMetadata.transaction.transactionId.eq(aTransactionId));
		}

		if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null || aCarModelOptionId != null) {
			BCcgProtocolCarModelOptionEOMetadata protocolCarModelOptionMetadata = BCcgProtocolCarModelOptionEOMetadata.protocolCarModelOption;
			aQuery.leftJoin(aMetadata.protocolCarModelOption, protocolCarModelOptionMetadata);

			if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null) {
				BooleanBuilder booleanBuilder = new BooleanBuilder();

				BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
				aQuery.leftJoin(protocolCarModelMetadata).on(
						aMetadata.protocolCarModel.eq(protocolCarModelMetadata).or(
								protocolCarModelOptionMetadata.isNotNull().and(protocolCarModelOptionMetadata.protocolCarModel.eq(protocolCarModelMetadata))));

				if (aProtocolCarModelId != null) {
					booleanBuilder.or(protocolCarModelMetadata.protocolCarModelId.eq(aProtocolCarModelId));
				}
				if (aProtocolCarModelTransactionId != null) {
					BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;
					aQuery.leftJoin(protocolCarModelTransactionMetadata)
							.on(aMetadata.protocolCarModelTransaction.eq(protocolCarModelTransactionMetadata)
									.or(protocolCarModelMetadata.isNotNull()
											.and(protocolCarModelMetadata.eq(protocolCarModelTransactionMetadata.protocolCarModel))
											.and(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.eq(aProtocolCarModelTransactionId))));
					booleanBuilder.or(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.eq(aProtocolCarModelTransactionId));
				}
				aQuery.where(booleanBuilder);
			}

			if (aCarModelOptionId != null) {
				BCcgCarModelOptionEOMetadata carModelOptionMetadata = new BCcgCarModelOptionEOMetadata("cm");
				aQuery.leftJoin(aMetadata.carModelOption, carModelOptionMetadata);

				BCcgCarModelOptionEOMetadata carModelOptionMetadata2 = new BCcgCarModelOptionEOMetadata("cm2");
				aQuery.leftJoin(protocolCarModelOptionMetadata.carModelOption, carModelOptionMetadata2);

				aQuery.where(carModelOptionMetadata.carModelOptionId.eq(aCarModelOptionId).or(carModelOptionMetadata2.carModelOptionId.eq(
						aCarModelOptionId)));
			}
		}
	}

	@Override
	public List<BCcProtocolCarModelOptionTransactionEO> getProtocolCarModelOptionTransactionList(
			BCcDataId aTransactionId, BCcDataId aProtocolCarModelId, BCcDataId aProtocolCarModelTransactionId) {

		BCcgProtocolCarModelOptionTransactionEOMetadata metadata = BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction;
		HibernateQuery<BCcProtocolCarModelOptionTransactionEO> query = createDetachedQueryFrom(metadata);

		appendProtocolCarModelOptionTransactionConditions(
				query,
				metadata,
				aTransactionId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				null);

		List<BCcProtocolCarModelOptionTransactionEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcProtocolCarModelOptionTransactionEO insertProtocolCarModelOptionTransaction(BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO) {
		BCcProtocolCarModelOptionTransactionEO protocolCarModelOptionTransactionEO = insertData(aProtocolCarModelOptionTransactionEO, true);

		return protocolCarModelOptionTransactionEO;
	}

	@Override
	public void deleteProtocolCarModelOptionTransaction(BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO) {
		deleteData(aProtocolCarModelOptionTransactionEO);
	}

	@Override
	public BCiCarModelOptionAssignmentFlatItemOTO getProtocolCarModelOptionAssignmentItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionId) {

		BCcProtocolCarModelOptionForGridQueryBuilder queryBuilder = createProtocolCarModelOptionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent, aCarModelOptionValidityRange, aDefaultProtocolCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aCarModelOptionId);

		BCiCarModelOptionAssignmentFlatItemOTO result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCiCarModelOptionAssignmentFlatItemOTO> getProtocolCarModelOptionAssignmentItemList(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolCarModelOptionForGridQueryBuilder queryBuilder = createProtocolCarModelOptionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent, aCarModelOptionValidityRange, aDefaultProtocolCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiCarModelOptionAssignmentFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolCarModelOptionAssignmentItemCount(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolCarModelOptionForGridQueryBuilder queryBuilder = createProtocolCarModelOptionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent, aCarModelOptionValidityRange, aDefaultProtocolCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolCarModelOptionForGridQueryBuilder createProtocolCarModelOptionForGridQueryBuilder(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount) {

		BCcProtocolCarModelOptionForGridQueryBuilder queryBuilder = new BCcProtocolCarModelOptionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent, aCarModelOptionValidityRange, aDefaultProtocolCarModelOptionDiscount);

		return queryBuilder;
	}

	/* Protocol car model version */

	@Override
	public BCcProtocolCarModelVersionEO findProtocolCarModelVersion(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelVersionId) {

		BCcgProtocolCarModelVersionEOMetadata metadata = BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion;
		HibernateQuery<BCcProtocolCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolCarModel.protocolCarModelId.eq(aProtocolCarModelId));
		query.where(metadata.carModelVersion.carModelVersionId.eq(aCarModelVersionId));

		BCcProtocolCarModelVersionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolCarModelVersionEO insertProtocolCarModelVersion(BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO) {
		BCcProtocolCarModelVersionEO protocolCarModelVersionEO = insertData(aProtocolCarModelVersionEO, true);
		protocolCarModelVersionEO.getProtocolCarModel().getProtocolCarModelVersionCollection().add(protocolCarModelVersionEO);
		return protocolCarModelVersionEO;
	}

	@Override
	public void deleteProtocolCarModelVersion(BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO) {

		BCcgProtocolCarModelVersionTransactionEOMetadata protocolCarModelVersionTransactionMetadata = BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolCarModelVersionTransactionMetadata,
				protocolCarModelVersionTransactionMetadata.protocolCarModelVersion.protocolCarModelVersionId,
				aProtocolCarModelVersionEO.getProtocolCarModelVersionId(),
				aProtocolCarModelVersionTransactionEO -> {
					if (aProtocolCarModelVersionTransactionEO.isDeleted()) {
						deleteProtocolCarModelVersionTransaction(aProtocolCarModelVersionTransactionEO);
					}
					else {
						aProtocolCarModelVersionTransactionEO.setProtocolCarModelVersion(null);
						aProtocolCarModelVersionTransactionEO.setProtocolCarModel(aProtocolCarModelVersionEO.getProtocolCarModel());
						aProtocolCarModelVersionTransactionEO.setCarModelVersion(aProtocolCarModelVersionEO.getCarModelVersion());
					}
				},
				getQueryDslTemplate());

		aProtocolCarModelVersionEO.getProtocolCarModel().getProtocolCarModelVersionCollection().remove(aProtocolCarModelVersionEO);
		deleteData(aProtocolCarModelVersionEO);
	}

	@Override
	public List<BCcProtocolCarModelVersionEO> getProtocolCarModelVersionList(
			List<BCnProtocolState> aProtocolStateList,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aCarModelVersionCode,
			String aCarLineCode,
			Boolean aIncludeMasterProtocols,
			Boolean aDeleted) {

		BCcgProtocolCarModelVersionEOMetadata metadata = BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion;
		HibernateQuery<BCcProtocolCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolStateList != null) {
			query.where(metadata.protocolCarModel.protocol.protocolState.in(aProtocolStateList));
		}

		if (aCustomerId != null) {
			BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
			query.leftJoin(metadata.protocolCarModel, protocolCarModelMetadata);

			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			query.leftJoin(protocolCarModelMetadata.protocol, protocolMetadata);

			appendCustomerIdCondition(query, protocolMetadata, aCustomerId, null, aIncludeMasterProtocols);
		}

		if (aDealerId != null) {
			BCsProtocolDaoUtils.appendProtocolDealerCondition(
					query,
					List.of(aDealerId),
					null,
					metadata.protocolCarModel.protocol,
					null);
		}

		if (aCarModelVersionCode != null) {
			query.where(metadata.carModelVersion.externalCarModelVersion.carModelVersionCode.eq(aCarModelVersionCode));
		}

		if (aCarLineCode != null) {
			query.where(metadata.carModelVersion.externalCarModelVersion.carLineCode.eq(aCarLineCode));
		}

		if (aDeleted != null) {
			query.where(metadata.protocolCarModel.isDeleted.eq(aDeleted));
		}

		List<BCcProtocolCarModelVersionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCcProtocolCarModelVersionTransactionEO findProtocolCarModelVersionTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId) {

		BCcgProtocolCarModelVersionTransactionEOMetadata metadata = BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction;
		HibernateQuery<BCcProtocolCarModelVersionTransactionEO> query = createDetachedQueryFrom(metadata);

		appendProtocolCarModelVersionTransactionConditions(
				query,
				metadata,
				aTransactionId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				aCarModelVersionId);

		BCcProtocolCarModelVersionTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	private void appendProtocolCarModelVersionTransactionConditions(
			HibernateQuery<BCcProtocolCarModelVersionTransactionEO> aQuery,
			BCcgProtocolCarModelVersionTransactionEOMetadata aMetadata,
			BCcDataId aTransactionId, BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelVersionId) {

		if (aTransactionId != null) {
			aQuery.where(aMetadata.transaction.transactionId.eq(aTransactionId));
		}

		if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null || aCarModelVersionId != null) {
			BCcgProtocolCarModelVersionEOMetadata protocolCarModelVersionMetadata = BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion;
			aQuery.leftJoin(aMetadata.protocolCarModelVersion, protocolCarModelVersionMetadata);

			if (aProtocolCarModelId != null || aProtocolCarModelTransactionId != null) {
				BooleanBuilder booleanBuilder = new BooleanBuilder();

				BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
				aQuery.leftJoin(protocolCarModelMetadata).on(
						aMetadata.protocolCarModel.eq(protocolCarModelMetadata).or(
								protocolCarModelVersionMetadata.isNotNull().and(protocolCarModelVersionMetadata.protocolCarModel.eq(protocolCarModelMetadata))));

				if (aProtocolCarModelId != null) {
					booleanBuilder.or(protocolCarModelMetadata.protocolCarModelId.eq(aProtocolCarModelId));
				}
				if (aProtocolCarModelTransactionId != null) {
					BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;
					aQuery.leftJoin(protocolCarModelTransactionMetadata)
							.on(aMetadata.protocolCarModelTransaction.eq(protocolCarModelTransactionMetadata)
									.or(protocolCarModelMetadata.isNotNull()
											.and(protocolCarModelMetadata.eq(protocolCarModelTransactionMetadata.protocolCarModel))
											.and(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.eq(aProtocolCarModelTransactionId))));
					booleanBuilder.or(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.eq(aProtocolCarModelTransactionId));
				}
				aQuery.where(booleanBuilder);
			}

			if (aCarModelVersionId != null) {
				BCcgCarModelVersionEOMetadata carModelVersionMetadata = new BCcgCarModelVersionEOMetadata("cm");
				aQuery.leftJoin(aMetadata.carModelVersion, carModelVersionMetadata);

				BCcgCarModelVersionEOMetadata carModelVersionMetadata2 = new BCcgCarModelVersionEOMetadata("cm2");
				aQuery.leftJoin(protocolCarModelVersionMetadata.carModelVersion, carModelVersionMetadata2);

				aQuery.where(carModelVersionMetadata.carModelVersionId.eq(aCarModelVersionId).or(carModelVersionMetadata2.carModelVersionId.eq(
						aCarModelVersionId)));
			}
		}
	}

	@Override
	public List<BCcProtocolCarModelVersionTransactionEO> getProtocolCarModelVersionTransactionList(
			BCcDataId aTransactionId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId) {

		BCcgProtocolCarModelVersionTransactionEOMetadata metadata = BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction;
		HibernateQuery<BCcProtocolCarModelVersionTransactionEO> query = createDetachedQueryFrom(metadata);

		appendProtocolCarModelVersionTransactionConditions(
				query,
				metadata,
				aTransactionId,
				aProtocolCarModelId,
				aProtocolCarModelTransactionId,
				null);

		List<BCcProtocolCarModelVersionTransactionEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcProtocolCarModelVersionTransactionEO insertProtocolCarModelVersionTransaction(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO) {
		BCcProtocolCarModelVersionTransactionEO protocolCarModelVersionTransactionEO = insertData(aProtocolCarModelVersionTransactionEO, true);

		return protocolCarModelVersionTransactionEO;
	}

	@Override
	public void deleteProtocolCarModelVersionTransaction(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO) {
		deleteData(aProtocolCarModelVersionTransactionEO);
	}

	@Override
	public BCiCarModelVersionAssignmentFlatItemOTO getProtocolCarModelVersionAssignmentItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionId) {

		BCcProtocolCarModelVersionForGridQueryBuilder queryBuilder = createProtocolCarModelVersionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aCarModelVersionId);

		BCiCarModelVersionAssignmentFlatItemOTO result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCiCarModelVersionAssignmentFlatItemOTO> getProtocolCarModelVersionAssignmentItemList(
			BCcDataId aProtocolCarModelId, BCiCarModelIdent aCarModelIdent, BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolCarModelVersionForGridQueryBuilder queryBuilder = createProtocolCarModelVersionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiCarModelVersionAssignmentFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolCarModelVersionAssignmentItemCount(
			BCcDataId aProtocolCarModelId, BCiCarModelIdent aCarModelIdent, BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolCarModelVersionForGridQueryBuilder queryBuilder = createProtocolCarModelVersionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public BCiCarModelVersionAssignmentFlatItemOTO getProtocolCarModelVersionAssignmentSummaryItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolCarModelVersionForGridQueryBuilder queryBuilder = createProtocolCarModelVersionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent);
		BCiCarModelVersionAssignmentFlatItemOTO summaryItemOTO = queryBuilder.createSummaryItem(aTransactionId, aDataFilter, this::findAll);

		return summaryItemOTO;
	}

	private BCcProtocolCarModelVersionForGridQueryBuilder createProtocolCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolCarModelId, BCiCarModelIdent aCarModelIdent) {

		BCcProtocolCarModelVersionForGridQueryBuilder queryBuilder = new BCcProtocolCarModelVersionForGridQueryBuilder(
				aProtocolCarModelId, aCarModelIdent);

		return queryBuilder;
	}

	@Override
	public BCcProtocolCustomerSubsidiaryAccessEO getProtocolCustomerSubsidiaryAccess(
			BCcDataId aProtocolCustomerSubsidiaryAccessId,
			LockMode aLockMode) {
		BCcProtocolCustomerSubsidiaryAccessEO protocolCustomerSubsidiaryAccessEO = resolveData(
				BCcProtocolCustomerSubsidiaryAccessEO.class,
				aProtocolCustomerSubsidiaryAccessId,
				aLockMode);
		return protocolCustomerSubsidiaryAccessEO;
	}

	@Override
	public BCcProtocolCustomerSubsidiaryAccessEO insertProtocolCustomerSubsidiaryAccess(BCcProtocolCustomerSubsidiaryAccessEO aProtocolCustomerSubsidiaryAccessEO) {

		BCcProtocolCustomerSubsidiaryAccessEO result = insertData(aProtocolCustomerSubsidiaryAccessEO, true);
		result.getProtocol().getProtocolCustomerSubsidiaryAccessCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolCustomerSubsidiaryAccess(BCcProtocolCustomerSubsidiaryAccessEO aProtocolCustomerSubsidiaryAccessEO) {
		BCcProtocolEO protocolEO = aProtocolCustomerSubsidiaryAccessEO.getProtocol();

		protocolEO.getProtocolCustomerSubsidiaryAccessCollection().remove(aProtocolCustomerSubsidiaryAccessEO);
		deleteData(aProtocolCustomerSubsidiaryAccessEO);
	}

	@Override
	public BCcProtocolDealerAccessEO findProtocolDealerAccess(BCcDataId aProtocolId, BCcDataId aDealerId) {
		BCcgProtocolDealerAccessEOMetadata metadata = BCcgProtocolDealerAccessEOMetadata.protocolDealerAccess;

		HibernateQuery<BCcProtocolDealerAccessEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolId.eq(aProtocolId));
		query.where(metadata.dealer.dealerId.eq(aDealerId));

		BCcProtocolDealerAccessEO protocolDealerAccessEO = findUniqueByQuery(query, false);
		return protocolDealerAccessEO;
	}

	@Override
	public BCcProtocolDealerAccessEO getProtocolDealerAccess(BCcDataId aProtocolDealerAccessId, LockMode aLockMode) {
		BCcProtocolDealerAccessEO protocolDealerAccessEO = resolveData(BCcProtocolDealerAccessEO.class, aProtocolDealerAccessId, aLockMode);
		return protocolDealerAccessEO;
	}

	@Override
	public BCcProtocolDealerAccessEO insertProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {

		BCcProtocolDealerAccessEO result = insertData(aProtocolDealerAccessEO, true);
		result.getProtocol().getProtocolDealerAccessCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccessEO) {

		Iterator<BCcProtocolDealerAccessHistoryEO> iterator = aProtocolDealerAccessEO.getProtocolDealerAccessHistoryCollection().iterator();
		while (iterator.hasNext()) {
			BCcProtocolDealerAccessHistoryEO protocolDealerAccessHistoryEO = iterator.next();
			protocolDealerAccessHistoryEO.setProtocolDealerAccess(null);
			iterator.remove();
		}

		BCcProtocolEO protocolEO = aProtocolDealerAccessEO.getProtocol();
		protocolEO.getProtocolDealerAccessCollection().remove(aProtocolDealerAccessEO);

		deleteData(aProtocolDealerAccessEO);
	}

	@Override
	public List<BCcProtocolDealerAccessEO> getProtocolDealerAccessList(
			BCcDataId aDealerId,
			Boolean aIsParticularDealer,
			Boolean aIsDeleted,
			BCcDateRange aActiveAt, BCcDateRange aTerminatedAt,
			BCnProtocolDealerAccessType aProtocolDealerAccessType,
			Collection<BCnProtocolState> aProtocolStateCollection) {

		BCcgProtocolDealerAccessEOMetadata protocolDealerAccessMetadata = BCcgProtocolDealerAccessEOMetadata.protocolDealerAccess;
		HibernateQuery<BCcProtocolDealerAccessEO> query = createDetachedQueryFrom(protocolDealerAccessMetadata);

		if (aDealerId != null) {
			query.where(protocolDealerAccessMetadata.dealer.dealerId.eq(aDealerId));
		}
		if (aIsParticularDealer != null) {
			query.where(protocolDealerAccessMetadata.isParticularDealer.eq(aIsParticularDealer));
		}
		if (aIsDeleted != null) {
			query.where(protocolDealerAccessMetadata.isDeleted.eq(aIsDeleted));
		}
		if (aActiveAt != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(protocolDealerAccessMetadata.validUntil.isNull());
			booleanBuilder.or(protocolDealerAccessMetadata.validUntil.between(aActiveAt));

			query.where(protocolDealerAccessMetadata.isDeleted.eq(false).and(booleanBuilder.getValue()));
		}
		if (aTerminatedAt != null) {
			query.where(protocolDealerAccessMetadata.isDeleted.eq(true).or(protocolDealerAccessMetadata.validUntil.between(aTerminatedAt)));
		}
		if (aProtocolDealerAccessType != null) {
			query.where(protocolDealerAccessMetadata.protocol.protocolDealerAccessType.eq(aProtocolDealerAccessType));
		}
		if (aProtocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					protocolDealerAccessMetadata.protocol.protocolState,
					aProtocolStateCollection,
					false));
		}

		List<BCcProtocolDealerAccessEO> protocolDealerAccessList = findAll(query);
		return protocolDealerAccessList;
	}

	@Override
	public BCcProtocolDealerAccessHistoryEO insertProtocolDealerAccessHistory(BCcProtocolDealerAccessHistoryEO aProtocolDealerAccessHistoryEO) {
		BCcProtocolDealerAccessHistoryEO protocolDealerAccessHistoryEO = insertData(aProtocolDealerAccessHistoryEO, true);
		if (aProtocolDealerAccessHistoryEO.getProtocolDealerAccess() != null) {
			aProtocolDealerAccessHistoryEO.getProtocolDealerAccess().getProtocolDealerAccessHistoryCollection().add(protocolDealerAccessHistoryEO);
		}
		aProtocolDealerAccessHistoryEO.getProtocolHistory().getProtocolDealerAccessHistoryCollection().add(protocolDealerAccessHistoryEO);
		return protocolDealerAccessHistoryEO;
	}

	@Override
	public BCcExternalProtocolDealerAccessEO getExternalProtocolDealerAccess(BCcDataId aExternalProtocolDealerAccessId, LockMode aLockMode) {
		BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = resolveData(
				BCcExternalProtocolDealerAccessEO.class,
				aExternalProtocolDealerAccessId,
				aLockMode);
		return externalProtocolDealerAccessEO;
	}

	@Override
	public BCcExternalProtocolDealerAccessEO insertExternalProtocolDealerAccess(BCcExternalProtocolDealerAccessEO aExternalProtocolDealerAccessEO) {
		BCcExternalProtocolDealerAccessEO externalProtocolDealerAccessEO = insertData(aExternalProtocolDealerAccessEO, true);
		externalProtocolDealerAccessEO.getProtocolDealerAccess().getExternalProtocolDealerAccessCollection().add(externalProtocolDealerAccessEO);
		return externalProtocolDealerAccessEO;
	}

	@Override
	public List<BCcDataId> getExternalProtocolDealerAccessIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolDealerAccessEOMetadata metadata = BCcgExternalProtocolDealerAccessEOMetadata.externalProtocolDealerAccess;
		HibernateQuery<BCcExternalProtocolDealerAccessEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolDealerAccessBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocolDealerAccess.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolDealerAccessBaseConditionMetadata);

			query.where(protocolDealerAccessBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolDealerAccessId));
		return result;
	}

	@Override
	public BCcExternalProtocolDealerAccessLogEO insertExternalProtocolDealerAccessLog(BCcExternalProtocolDealerAccessLogEO aExternalProtocolDealerAccessLogEO) {
		BCcExternalProtocolDealerAccessLogEO externalProtocolDealerAccessLogEO = insertData(aExternalProtocolDealerAccessLogEO, true);
		externalProtocolDealerAccessLogEO.getExternalProtocolDealerAccess().getExternalLogCollection().add(externalProtocolDealerAccessLogEO);

		return externalProtocolDealerAccessLogEO;
	}

	@Override
	public void deleteExternalProtocolDealerAccessLog(BCcExternalProtocolDealerAccessLogEO aExternalProtocolDealerAccessLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolDealerAccessLogEO.getExternalProtocolDealerAccess(),
				aExternalProtocolDealerAccessLogEO);
		deleteData(aExternalProtocolDealerAccessLogEO);
	}

	@Override
	public BCcProtocolLeaserEO getProtocolLeaser(BCcDataId aProtocolLeaserId, LockMode aLockMode) {
		BCcProtocolLeaserEO protocolLeaserEO = resolveData(BCcProtocolLeaserEO.class, aProtocolLeaserId, aLockMode);
		return protocolLeaserEO;
	}

	@Override
	public BCcProtocolLeaserEO findProtocolLeaser(BCcDataId aProtocolId, BCcDataId aLeaserCustomerId) {

		BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;

		HibernateQuery<BCcProtocolLeaserEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocol.protocolId.eq(aProtocolId));
		query.where(metadata.customerLeaser.leaserCustomer.customerId.eq(aLeaserCustomerId));

		BCcProtocolLeaserEO protocolLeaserEO = findUniqueByQuery(query, false);
		return protocolLeaserEO;
	}

	@Override
	public BCcProtocolLeaserEO insertProtocolLeaser(BCcProtocolLeaserEO aProtocolLeaserEO) {

		BCcProtocolLeaserEO result = insertData(aProtocolLeaserEO, true);
		result.getProtocol().getProtocolLeaserCollection().add(result);
		result.getCustomerLeaser().getProtocolLeaserCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolLeaser(BCcProtocolLeaserEO aProtocolLeaserEO) {

		Iterator<BCcProtocolLeaserHistoryEO> iterator = aProtocolLeaserEO.getProtocolLeaserHistoryCollection().iterator();
		while (iterator.hasNext()) {
			BCcProtocolLeaserHistoryEO protocolLeaserHistoryEO = iterator.next();
			protocolLeaserHistoryEO.setProtocolLeaser(null);
			iterator.remove();
		}

		BCcProtocolEO protocolEO = aProtocolLeaserEO.getProtocol();
		BCcCustomerLeaserEO customerLeaserEO = aProtocolLeaserEO.getCustomerLeaser();

		protocolEO.getProtocolLeaserCollection().remove(aProtocolLeaserEO);
		customerLeaserEO.getProtocolLeaserCollection().remove(aProtocolLeaserEO);

		deleteData(aProtocolLeaserEO);
	}

	@Override
	public List<BCcProtocolLeaserEO> getProtocolLeaserList(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Boolean aIsDeleted) {

		BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;
		HibernateQuery<BCcProtocolLeaserEO> query = createDetachedQueryFrom(metadata);

		appendProtocolLeaserConditions(
				metadata,
				query,
				aCustomerId,
				aLeaserCustomerId,
				aValidSinceStartDate,
				aValidSinceEndDate,
				aValidUntilStartDate,
				aValidUntilEndDate,
				aIsDeleted);

		List<BCcProtocolLeaserEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getProtocolLeaserCount(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Boolean aIsDeleted) {

		BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;
		HibernateQuery<BCcProtocolLeaserEO> query = createDetachedQueryFrom(metadata);

		appendProtocolLeaserConditions(
				metadata,
				query,
				aCustomerId,
				aLeaserCustomerId,
				aValidSinceStartDate,
				aValidSinceEndDate,
				aValidUntilStartDate,
				aValidUntilEndDate,
				aIsDeleted);

		Long count = this.getCount(query);
		return count;
	}

	private void appendProtocolLeaserConditions(
			BCcgProtocolLeaserEOMetadata aMetadata,
			HibernateQuery<BCcProtocolLeaserEO> aQuery,
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Boolean aIsDeleted) {

		if (aCustomerId != null) {
			aQuery.where(aMetadata.customerLeaser.customer.customerId.eq(aCustomerId));
		}
		if (aLeaserCustomerId != null) {
			aQuery.where(aMetadata.customerLeaser.leaserCustomer.customerId.eq(aLeaserCustomerId));
		}

		if (aValidSinceStartDate != null || aValidSinceEndDate != null) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(aMetadata.validSince.isNull().and(aMetadata.protocol.validSince.between(aValidSinceStartDate, aValidSinceEndDate)));
			booleanBuilder.or(aMetadata.validSince.isNotNull().and(aMetadata.validSince.between(aValidSinceStartDate, aValidSinceEndDate)));

			aQuery.where(booleanBuilder.getValue());
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(aMetadata.validUntil.isNull().and(aMetadata.protocol.validUntil.between(aValidUntilStartDate, aValidUntilEndDate)));
			booleanBuilder.or(aMetadata.validUntil.isNotNull().and(aMetadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate)));

			aQuery.where(booleanBuilder.getValue());
		}

		if (aIsDeleted != null) {
			aQuery.where(aMetadata.isDeleted.eq(aIsDeleted));
		}
	}

	@Override
	public Date getMinimalProtocolLeaserValidSince(BCcDataId aCustomerLeaserId) {

		BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;

		HibernateQuery<Date> query = createDetachedQueryFrom(metadata);
		query.where(metadata.customerLeaser.customerLeaserId.eq(aCustomerLeaserId));
		query.where(metadata.customerLeaser.isDeleted.eq(false));

		DateExpression<Date> validSinceExpression = new Coalesce<Date>(
				metadata.validSince,
				metadata.protocol.validSince).asDate();
		return findUniqueByQuery(query.select(validSinceExpression.min()), false);
	}

	@Override
	public Date getMaximalProtocolLeaserValidUntil(BCcDataId aCustomerLeaserId) {
		BCcgProtocolLeaserEOMetadata metadata = BCcgProtocolLeaserEOMetadata.protocolLeaser;

		HibernateQuery<Date> query = createDetachedQueryFrom(metadata);
		query.where(metadata.customerLeaser.customerLeaserId.eq(aCustomerLeaserId));
		query.where(metadata.customerLeaser.isDeleted.eq(false));

		DateExpression<Date> validSinceExpression = new Coalesce<Date>(
				metadata.validUntil,
				metadata.protocol.validUntil).asDate();
		return findUniqueByQuery(query.select(validSinceExpression.max()), false);
	}

	@Override
	public BCcProtocolLeaserHistoryEO insertProtocolLeaserHistory(BCcProtocolLeaserHistoryEO aProtocolLeaserHistoryEO) {
		BCcProtocolLeaserHistoryEO protocolLeaserHistoryEO = insertData(aProtocolLeaserHistoryEO, true);
		if (protocolLeaserHistoryEO.getProtocolLeaser() != null) {
			protocolLeaserHistoryEO.getProtocolLeaser().getProtocolLeaserHistoryCollection().add(protocolLeaserHistoryEO);
		}
		protocolLeaserHistoryEO.getProtocolHistory().getProtocolLeaserHistoryCollection().add(protocolLeaserHistoryEO);
		return protocolLeaserHistoryEO;
	}

	@Override
	public BCcExternalProtocolLeaserEO getExternalProtocolLeaser(BCcDataId aExternalProtocolLeaserId, LockMode aLockMode) {
		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = resolveData(
				BCcExternalProtocolLeaserEO.class,
				aExternalProtocolLeaserId,
				aLockMode);
		return externalProtocolLeaserEO;
	}

	@Override
	public BCcExternalProtocolLeaserEO insertExternalProtocolLeaser(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO) {
		BCcExternalProtocolLeaserEO externalProtocolLeaserEO = insertData(aExternalProtocolLeaserEO, true);
		externalProtocolLeaserEO.getProtocolLeaser().getExternalProtocolLeaserCollection().add(externalProtocolLeaserEO);
		return externalProtocolLeaserEO;
	}

	@Override
	public List<BCcDataId> getExternalProtocolLeaserIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolLeaserEOMetadata metadata = BCcgExternalProtocolLeaserEOMetadata.externalProtocolLeaser;
		HibernateQuery<BCcExternalProtocolLeaserEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolLeaserBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocolLeaser.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolLeaserBaseConditionMetadata);

			query.where(protocolLeaserBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolLeaserId));
		return result;
	}

	@Override
	public BCcExternalProtocolLeaserLogEO insertExternalProtocolLeaserLog(BCcExternalProtocolLeaserLogEO aExternalProtocolLeaserLogEO) {
		BCcExternalProtocolLeaserLogEO externalProtocolLeaserLogEO = insertData(aExternalProtocolLeaserLogEO, true);
		externalProtocolLeaserLogEO.getExternalProtocolLeaser().getExternalLogCollection().add(externalProtocolLeaserLogEO);

		return externalProtocolLeaserLogEO;
	}

	@Override
	public void deleteExternalProtocolLeaserLog(BCcExternalProtocolLeaserLogEO aExternalProtocolLeaserLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolLeaserLogEO.getExternalProtocolLeaser(),
				aExternalProtocolLeaserLogEO);
		deleteData(aExternalProtocolLeaserLogEO);
	}

	@Override
	public BCcProtocolRequestEO getProtocolRequest(BCcDataId aProtocolRequestId, LockMode aLockMode) {
		BCcProtocolRequestEO protocolRequestEO = resolveData(BCcProtocolRequestEO.class, aProtocolRequestId, aLockMode);
		return protocolRequestEO;
	}

	@Override
	public BCcProtocolRequestEO insertProtocolRequest(BCcProtocolRequestEO aProtocolRequestEO) {

		BCcProtocolRequestEO result = insertData(aProtocolRequestEO, true);
		result.getProtocol().getProtocolRequestCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolRequest(BCcProtocolRequestEO aProtocolRequestEO) {

		aProtocolRequestEO.setLastProtocolRequestStateHistory(null);

		List<BCcProtocolRequestStateHistoryEO> protocolRequestStateHistoryList = new ArrayList<>(aProtocolRequestEO.getProtocolRequestStateHistoryCollection());
		for (BCcProtocolRequestStateHistoryEO protocolRequestStateHistoryEO : protocolRequestStateHistoryList) {
			deleteProtocolRequestStateHistory(protocolRequestStateHistoryEO);
		}

		BCsQueryDslDaoUtils.processReferencedData(
				BCcgCustomerEOMetadata.customer,
				BCcgCustomerEOMetadata.customer.scoringReferenceProtocolRequestSolicitation.protocolRequestId,
				aProtocolRequestEO.getProtocolRequestId(),
				aCustomerEO -> aCustomerEO.setScoringReferenceProtocolRequestSolicitation(null),
				getQueryDslTemplate());

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		protocolEO.getProtocolRequestCollection().remove(aProtocolRequestEO);

		deleteData(aProtocolRequestEO);
	}

	@Override
	public List<BCcProtocolRequestEO> getProtocolRequestList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Collection<BCnProtocolState> aProtocolStateCollection,
			BCcDateRange aProtocolValidSince,
			BCcDateRange aProtocolValidUntil,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection,
			Collection<BCnProfitabilityStudyState> aCurrentProfitabilityStudyStateCollection,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			BCcDataId aBonusId) {

		BCcgProtocolRequestEOMetadata metadata = BCcgProtocolRequestEOMetadata.protocolRequest;
		HibernateQuery<BCcProtocolRequestEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerId != null) {
			query.where(metadata.protocol.customer.customerId.eq(aCustomerId));
		}

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aProtocolStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocol.protocolState, aProtocolStateCollection, false));
		}
		if (aProtocolValidSince != null) {
			query.where(metadata.protocol.validSince.between(aProtocolValidSince));
		}
		if (aProtocolValidUntil != null) {
			query.where(metadata.protocol.validUntil.between(aProtocolValidUntil));
		}

		if (aBonusId != null) {
			BCcgBonusProtocolEOMetadata bonusProtocolMetadata = BCcgBonusProtocolEOMetadata.bonusProtocol;
			query.join(metadata.protocol.bonusProtocolCollection, bonusProtocolMetadata);
			query.where(bonusProtocolMetadata.bonus.bonusId.eq(aBonusId));
		}

		if (aProtocolRequestTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolRequestType, aProtocolRequestTypeCollection, false));
		}
		if (aCurrentProfitabilityStudyStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.currentProfitabilityStudy.state,
					aCurrentProfitabilityStudyStateCollection,
					false));
		}

		if (aCreatedAtStartDate != null || aCreatedAtEndDate != null) {
			query.where(metadata.createdAt.between(aCreatedAtStartDate, aCreatedAtEndDate));
		}

		if (aProtocolRequestStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolRequestState, aProtocolRequestStateCollection, false));
		}

		List<BCcProtocolRequestEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiProtocolRequestItemOTO> getProtocolRequestItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolRequestForGridQueryBuilder queryBuilder = createProtocolRequestForGridQueryBuilder(
				aMarketMandantCondition,
				aResponsibleUserCondition,
				aCustomerId,
				aProtocolId,
				aIsConfidential,
				aProtocolLevel,
				aDealerIdList,
				aProtocolRequestTypeList);
		HibernateQuery<BCiProtocolRequestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolRequestItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolRequestItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolRequestForGridQueryBuilder queryBuilder = createProtocolRequestForGridQueryBuilder(
				aMarketMandantCondition,
				aResponsibleUserCondition,
				aCustomerId,
				aProtocolId,
				aIsConfidential,
				aProtocolLevel,
				aDealerIdList,
				aProtocolRequestTypeList);
		HibernateQuery<BCiProtocolRequestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolRequestForGridQueryBuilder createProtocolRequestForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList) {
		BCcProtocolRequestForGridQueryBuilder queryBuilder = new BCcProtocolRequestForGridQueryBuilder(
				aMarketMandantCondition,
				aResponsibleUserCondition,
				aCustomerId,
				aProtocolId,
				aIsConfidential,
				aProtocolLevel,
				aDealerIdList,
				aProtocolRequestTypeList);

		return queryBuilder;
	}

	@Override
	public Map<BCnProtocolRequestState, Integer> getProtocolRequestStateMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			Boolean aIsProcessed,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection) {

		BCcgProtocolRequestForGridEOMetadata metadata = BCcgProtocolRequestForGridEOMetadata.protocolRequestForGrid;
		HibernateQuery<BCiProtocolRequestItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		appendProtocolRequestForGridConditions(
				metadata,
				query,
				aMarketMandantCondition,
				aIsConfidential,
				null,
				null,
				aOwnerUserId,
				null,
				aOwnerAreaType,
				aKamDistrictId,
				aSalesAreaId,
				null,
				null,
				aIsProcessed,
				aProtocolRequestStateCollection,
				aProtocolRequestTypeCollection);

		query.groupBy(metadata.protocolRequestState);
		Map<BCnProtocolRequestState, Integer> protocolRequestStateMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.protocolRequestState).as(metadata.protocolRequestId.count().intValue()));

		return protocolRequestStateMap;
	}

	@Override
	public Long getProtocolRequestCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aOwnerUserId,
			BCcDataId aResponsibleUserId,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			Boolean aIsProcessed,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection) {

		BCcgProtocolRequestForGridEOMetadata metadata = BCcgProtocolRequestForGridEOMetadata.protocolRequestForGrid;
		HibernateQuery<BCcProtocolRequestForGridEO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		appendProtocolRequestForGridConditions(
				metadata,
				query,
				aMarketMandantCondition,
				aIsConfidential,
				aResponsibleUserCondition,
				null,
				aOwnerUserId,
				aResponsibleUserId,
				aOwnerAreaType,
				aKamDistrictId,
				aSalesAreaId,
				aCreatedAtStartDate,
				aCreatedAtEndDate,
				aIsProcessed,
				null,
				aProtocolRequestTypeCollection);

		Long count = getCount(query);
		return count;
	}

	private void appendProtocolRequestForGridConditions(
			BCcgProtocolRequestForGridEOMetadata aMetadata,
			HibernateQuery<?> aQuery,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCnProtocolLevel aProtocolLevel,
			BCcDataId aOwnerUserId,
			BCcDataId aResponsibleUserId,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			Boolean aIsProcessed,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection) {

		BCsCommonDaoUtils.appendMarketMandantCondition(
				aQuery,
				aMarketMandantCondition,
				aMetadata.marketId,
				aMetadata.mandantId,
				aMetadata.marketMandantId);
		if (aResponsibleUserCondition != null) {
			BCsProtocolDaoUtils.appendProtocolRequestResponsibleUserCondition(
					aQuery,
					aResponsibleUserCondition,
					aMetadata.marketId,
					aMetadata.responsibleUserId,
					aMetadata.ownerUserId,
					aMetadata.responsibleUserGroup);
		}

		if (aIsConfidential != null) {
			aQuery.where(aMetadata.isConfidential.eq(aIsConfidential));
		}
		if (aOwnerUserId != null) {
			aQuery.where(aMetadata.ownerUserId.eq(aOwnerUserId));
		}
		if (aOwnerAreaType != null) {
			aQuery.where(aMetadata.ownerAreaType.eq(aOwnerAreaType));
		}
		if (aKamDistrictId != null) {
			aQuery.where(aMetadata.kamDistrictId.eq(aKamDistrictId));
		}
		if (aSalesAreaId != null) {
			aQuery.where(aMetadata.salesAreaId.eq(aSalesAreaId));
		}
		if (aResponsibleUserId != null) {
			aQuery.where(aMetadata.responsibleUserId.eq(aResponsibleUserId));
		}
		if (aProtocolLevel != null) {
			aQuery.where(aMetadata.protocolLevel.eq(aProtocolLevel));
		}
		if (aCreatedAtStartDate != null || aCreatedAtEndDate != null) {
			aQuery.where(aMetadata.createdAt.between(aCreatedAtStartDate, aCreatedAtEndDate));
		}
		if (aIsProcessed != null) {
			aQuery.where(aMetadata.isProcessed.eq(aIsProcessed));
		}
		if (aProtocolRequestStateCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.protocolRequestState, aProtocolRequestStateCollection, false));
		}
		if (aProtocolRequestTypeCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.protocolRequestType, aProtocolRequestTypeCollection, false));
		}

	}

	@Override
	public List<BCcUserEO> getProtocolRequestResponsibleUserList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsProcessed, String aSearchPattern) {

		BCcgProtocolRequestForGridEOMetadata metadata = BCcgProtocolRequestForGridEOMetadata.protocolRequestForGrid;
		HibernateQuery<BCcUserEO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
		query.join(userMetadata).on(userMetadata.userId.eq(metadata.responsibleUserId));

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				aMarketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (aIsProcessed != null) {
			query.where(metadata.isProcessed.eq(aIsProcessed));
		}
		if ((aSearchPattern != null) && (!aSearchPattern.isEmpty())) {
			query.where(userMetadata.firstName.startsWithIgnoreCase(aSearchPattern).or(userMetadata.lastName.startsWithIgnoreCase(aSearchPattern)));
		}

		query.orderBy(userMetadata.lastName.asc());
		query.orderBy(userMetadata.firstName.asc());

		List<BCcUserEO> userList = findAll(query.select(userMetadata).distinct());
		return userList;
	}

	@Override
	public BCcExternalProtocolRequestEO getExternalProtocolRequest(BCcDataId aExternalProtocolRequestId, LockMode aLockMode) {
		BCcExternalProtocolRequestEO externalProtocolRequestEO = resolveData(
				BCcExternalProtocolRequestEO.class,
				aExternalProtocolRequestId,
				aLockMode);
		return externalProtocolRequestEO;
	}

	@Override
	public BCcExternalProtocolRequestEO insertExternalProtocolRequest(BCcExternalProtocolRequestEO aExternalProtocolRequestEO) {
		BCcExternalProtocolRequestEO externalProtocolRequestEO = insertData(aExternalProtocolRequestEO, true);
		externalProtocolRequestEO.getProtocolRequest().getExternalProtocolRequestCollection().add(externalProtocolRequestEO);
		return externalProtocolRequestEO;
	}

	@Override
	public List<BCcExternalProtocolRequestEO> getExternalProtocolRequestList(
			BCcDataId aMarketId,
			String aExternalSystemItemCode,
			Boolean aIsExportNeeded) {

		BCcgExternalProtocolRequestEOMetadata metadata = BCcgExternalProtocolRequestEOMetadata.externalProtocolRequest;
		HibernateQuery<BCcExternalProtocolRequestEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			BCcgProtocolRequestEOMetadata protocolRequestMetadata = BCcgProtocolRequestEOMetadata.protocolRequest;
			query.innerJoin(metadata.protocolRequest, protocolRequestMetadata);

			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			query.innerJoin(protocolRequestMetadata.protocol, protocolMetadata);

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			query.where(protocolTypeMetadata.marketMandant.market.marketId.eq(aMarketId));
		}
		if (aExternalSystemItemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemItemCode));
		}
		if (aIsExportNeeded != null) {
			query.where(metadata.isExportRequired.eq(aIsExportNeeded));
		}

		List<BCcExternalProtocolRequestEO> protocolRequestList = findAll(query);
		return protocolRequestList;
	}

	@Override
	public List<BCcDataId> getExternalProtocolRequestIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalProtocolRequestEOMetadata metadata = BCcgExternalProtocolRequestEOMetadata.externalProtocolRequest;
		HibernateQuery<BCcExternalProtocolRequestEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolRequestBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocolRequest.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolRequestBaseConditionMetadata);

			query.where(protocolRequestBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalProtocolRequestId));
		return result;
	}

	@Override
	public BCcExternalProtocolRequestLogEO insertExternalProtocolRequestLog(BCcExternalProtocolRequestLogEO aExternalProtocolRequestLogEO) {
		BCcExternalProtocolRequestLogEO externalProtocolRequestLogEO = insertData(aExternalProtocolRequestLogEO, true);
		externalProtocolRequestLogEO.getExternalProtocolRequest().getExternalLogCollection().add(externalProtocolRequestLogEO);

		return externalProtocolRequestLogEO;
	}

	@Override
	public void deleteExternalProtocolRequestLog(BCcExternalProtocolRequestLogEO aExternalProtocolRequestLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalProtocolRequestLogEO.getExternalProtocolRequest(),
				aExternalProtocolRequestLogEO);
		deleteData(aExternalProtocolRequestLogEO);
	}

	@Override
	public BCcProtocolRequestSolicitationEO getProtocolRequestSolicitation(BCcDataId aProtocolRequestId, LockMode aLockMode) {
		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = resolveData(
				BCcProtocolRequestSolicitationEO.class,
				aProtocolRequestId,
				aLockMode);
		return protocolRequestSolicitationEO;
	}

	@Override
	public BCcProtocolRequestSolicitationEO insertProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {
		BCcProtocolRequestSolicitationEO result = insertData(aProtocolRequestSolicitationEO, true);
		result.getProtocol().getProtocolRequestCollection().add(result);
		if (result.getProtocolSolicitation() != null) {
			result.getProtocolSolicitation().setProtocolRequestSolicitation(result);
		}

		return result;
	}

	@Override
	public void deleteProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {
		BCcProtocolSolicitationEO protocolSolicitationEO = aProtocolRequestSolicitationEO.getProtocolSolicitation();
		aProtocolRequestSolicitationEO.setProtocolSolicitation(null);
		if (protocolSolicitationEO != null) {
			BCsQueryDslDaoUtils.deleteReferents(
					List.of(
							BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction,
							BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction),
					List.of(
							BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction.originalProtocolSolicitation.protocolSolicitationId,
							BCcgProtocolSolicitationTransactionEOMetadata.protocolSolicitationTransaction.protocolSolicitation.protocolSolicitationId),
					protocolSolicitationEO.getProtocolSolicitationId(),
					getQueryDslTemplate(),
					getHibernateTemplate());

			BCsQueryDslDaoUtils.processReferencedData(
					BCcgProtocolSolicitationEOMetadata.protocolSolicitation,
					BCcgProtocolSolicitationEOMetadata.protocolSolicitation.scoringReferenceProtocolSolicitation.protocolSolicitationId,
					protocolSolicitationEO.getProtocolSolicitationId(),
					aProtocolSolicitationEO -> aProtocolSolicitationEO.setScoringReferenceProtocolSolicitation(null),
					getQueryDslTemplate());
			BCsQueryDslDaoUtils.processReferencedData(
					BCcgCustomerEOMetadata.customer,
					BCcgCustomerEOMetadata.customer.scoringReferenceProtocolSolicitation.protocolSolicitationId,
					protocolSolicitationEO.getProtocolSolicitationId(),
					aCustomerEO -> aCustomerEO.setScoringReferenceProtocolSolicitation(null),
					getQueryDslTemplate());
			deleteData(protocolSolicitationEO);
		}
		BCsQueryDslDaoUtils.processReferencedData(
				BCcgCustomerEOMetadata.customer,
				BCcgCustomerEOMetadata.customer.scoringReferenceProtocolRequestSolicitation.protocolRequestId,
				aProtocolRequestSolicitationEO.getProtocolRequestId(),
				aCustomerEO -> aCustomerEO.setScoringReferenceProtocolRequestSolicitation(null),
				getQueryDslTemplate());

		deleteProtocolRequest(aProtocolRequestSolicitationEO);
	}

	@Override
	public List<BCcProtocolRequestSolicitationEO> getProtocolRequestSolicitationList(
			BCcDataId aMarketMandantId,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			String aCustomerNationalIdent,
			BCnProtocolRequestState aProtocolRequestState,
			Boolean aIsOriginalCarPoolSize,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			boolean aOrderByCreateDate,
			Integer aRecordCount) {

		BCcgProtocolRequestSolicitationEOMetadata metadata = BCcgProtocolRequestSolicitationEOMetadata.protocolRequestSolicitation;
		HibernateQuery<BCcProtocolRequestSolicitationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;

			query.innerJoin(metadata.protocol, protocolMetadata);
			query.innerJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			query.where(protocolBaseConditionMetadata.protocolType.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aDealerId != null) {
			query.where(metadata.dealer.dealerId.eq(aDealerId));
		}
		if (aCustomerId != null) {
			query.where(metadata.protocol.customer.customerId.eq(aCustomerId));
		}
		if (aCustomerNationalIdent != null) {
			query.where(metadata.protocol.customer.customerNationalIdent.equalsIgnoreCase(aCustomerNationalIdent));
		}
		if (aProtocolRequestState != null) {
			query.where(metadata.protocolRequestState.eq(aProtocolRequestState));
		}
		if (aIsOriginalCarPoolSize != null) {
			if (aIsOriginalCarPoolSize) {
				query.where(metadata.originalCarPoolTotalCount.eq(metadata.carPoolTotalCount));
			}
			else {
				query.where(metadata.originalCarPoolTotalCount.ne(metadata.carPoolTotalCount));
			}
		}
		if (aCreatedAtStartDate != null || aCreatedAtEndDate != null) {
			query.where(metadata.createdAt.between(aCreatedAtStartDate, aCreatedAtEndDate));
		}
		if (aOrderByCreateDate) {
			query.orderBy(metadata.createdAt.desc());
		}

		List<BCcProtocolRequestSolicitationEO> resultList = findAll(query, null, aRecordCount);
		return resultList;
	}

	@Override
	public List<BCcTransactionEO> getProtocolRequestTransactionList(BCcDataId aProtocolRequestId) {

		BCcgTransactionEOMetadata metadata = BCcgTransactionEOMetadata.transaction;
		HibernateQuery<BCcTransactionEO> query = createDetachedQueryFrom(metadata);

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		BCcgProtocolRequestCarModelOptionTransactionEOMetadata optionTransactionMetadata = BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction;
		HibernateQuery<BCcDataId> optionTransactionSubQuery = createDetachedQueryFrom(optionTransactionMetadata);

		optionTransactionSubQuery.where(optionTransactionMetadata.transaction.eq(metadata));
		booleanBuilder.or(optionTransactionSubQuery.select(optionTransactionMetadata.protocolRequestCarModelOptionTransactionId).exists());

		BCcgProtocolRequestCarModelVersionTransactionEOMetadata versionTransactionMetadata = BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction;
		HibernateQuery<BCcDataId> versionTransactionSubQuery = createDetachedQueryFrom(versionTransactionMetadata);

		versionTransactionSubQuery.where(versionTransactionMetadata.transaction.eq(metadata));
		booleanBuilder.or(versionTransactionSubQuery.select(versionTransactionMetadata.protocolRequestCarModelVersionTransactionId).exists());

		query.where(booleanBuilder);

		List<BCcTransactionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCcProtocolRequestPromoCodeEO insertProtocolRequestPromoCode(BCcProtocolRequestPromoCodeEO aProtocolRequestPromoCodeEO) {
		BCcProtocolRequestPromoCodeEO protocolRequestPromoCodeEO = insertData(aProtocolRequestPromoCodeEO, true);
		protocolRequestPromoCodeEO.getProtocolRequest().getProtocolRequestPromoCodeCollection().add(protocolRequestPromoCodeEO);
		return protocolRequestPromoCodeEO;
	}

	@Override
	public void deleteProtocolRequestPromoCode(BCcProtocolRequestPromoCodeEO aProtocolRequestPromoCodeEO) {
		aProtocolRequestPromoCodeEO.getProtocolRequest().getProtocolRequestPromoCodeCollection().remove(aProtocolRequestPromoCodeEO);
		deleteData(aProtocolRequestPromoCodeEO);
	}

	@Override
	public BCcProtocolRequestBenefitEO insertProtocolRequestBenefit(BCcProtocolRequestBenefitEO aProtocolRequestBenefitEO) {
		BCcProtocolRequestBenefitEO protocolRequestBenefitEO = insertData(aProtocolRequestBenefitEO, true);
		protocolRequestBenefitEO.getProtocolRequest().getProtocolRequestBenefitCollection().add(protocolRequestBenefitEO);
		return protocolRequestBenefitEO;
	}

	@Override
	public void deleteProtocolRequestBenefit(BCcProtocolRequestBenefitEO aProtocolRequestBenefitEO) {
		aProtocolRequestBenefitEO.getProtocolRequest().getProtocolRequestBenefitCollection().remove(aProtocolRequestBenefitEO);
		deleteData(aProtocolRequestBenefitEO);
	}

	@Override
	public BCcProtocolRequestCarModelEO getProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId, LockMode aLockMode) {
		return resolveData(BCcProtocolRequestCarModelEO.class, aProtocolRequestCarModelId, aLockMode);
	}

	@Override
	public BCcProtocolRequestCarModelEO insertProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcProtocolRequestCarModelEO result = insertData(aProtocolRequestCarModelEO, true);
		result.getProtocolRequest().getProtocolRequestCarModelCollection().add(result);

		return result;
	}

	@Override
	public void deleteProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		protocolRequestEO.getProtocolRequestCarModelCollection().remove(aProtocolRequestCarModelEO);

		deleteData(aProtocolRequestCarModelEO);
	}

	@Override
	public List<BCcProtocolRequestCarModelEO> getProtocolRequestCarModelList(
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestCarModelState aProtocolRequestCarModelState, String aCarModelVersionCode) {

		BCcgProtocolRequestCarModelEOMetadata metadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		HibernateQuery<BCcProtocolRequestCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolRequestId != null) {
			query.where(metadata.protocolRequest.protocolRequestId.eq(aProtocolRequestId));
		}
		if (aProtocolRequestCarModelState != null) {
			query.where(metadata.state.eq(aProtocolRequestCarModelState));
		}

		if (aCarModelVersionCode != null) {
			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
			query.join(metadata.protocolBaseConditionCarModel.carModel, carModelMetadata);

			BCcgCarModelVersionEOMetadata carModelVersionMetadata = BCcgCarModelVersionEOMetadata.carModelVersion;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(carModelVersionMetadata);

			subQuery.where(carModelVersionMetadata.carModel.eq(carModelMetadata));
			subQuery.where(carModelVersionMetadata.externalCarModelVersion.carModelVersionCode.eq(aCarModelVersionCode));

			query.where(subQuery.select(carModelVersionMetadata.carModelVersionId).exists());

		}

		List<BCcProtocolRequestCarModelEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCiProtocolRequestCarModelFlatItemOTO getProtocolRequestCarModelItem(BCcDataId aProtocolRequestCarModelId) {
		BCcProtocolRequestCarModelForGridQueryBuilder queryBuilder = createProtocolRequestCarModelForGridQueryBuilder(null);
		HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> query = queryBuilder.buildQuery(aProtocolRequestCarModelId);

		BCiProtocolRequestCarModelFlatItemOTO resultOTO = findUniqueByQuery(query, true);

		return resultOTO;
	}

	@Override
	public List<BCiProtocolRequestCarModelFlatItemOTO> getProtocolRequestCarModelItemList(
			BCcDataId aProtocolRequestId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolRequestCarModelForGridQueryBuilder queryBuilder = createProtocolRequestCarModelForGridQueryBuilder(aProtocolRequestId);

		HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolRequestCarModelFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolRequestCarModelItemCount(BCcDataId aProtocolRequestId, BCiDataFilterITO<?> aDataFilter) {
		BCcProtocolRequestCarModelForGridQueryBuilder queryBuilder = createProtocolRequestCarModelForGridQueryBuilder(aProtocolRequestId);

		HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolRequestCarModelForGridQueryBuilder createProtocolRequestCarModelForGridQueryBuilder(BCcDataId aProtocolRequestId) {
		BCcProtocolRequestCarModelForGridQueryBuilder queryBuilder = new BCcProtocolRequestCarModelForGridQueryBuilder(aProtocolRequestId);

		return queryBuilder;
	}


	/* Protocol request car model option */

	@Override
	public BCiCarModelOptionAssignmentFlatItemOTO getProtocolRequestCarModelOptionAssignmentItem(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount,
			BCcDataId aTransactionId) {

		BCcProtocolRequestCarModelOptionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelOptionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId, aCarModelOptionValidityRange, aDefaultProtocolRequestCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aCarModelOptionId);

		BCiCarModelOptionAssignmentFlatItemOTO result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCiCarModelOptionAssignmentFlatItemOTO> getProtocolRequestCarModelOptionAssignmentItemList(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolRequestCarModelOptionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelOptionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId, aCarModelOptionValidityRange, aDefaultProtocolRequestCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiCarModelOptionAssignmentFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolRequestCarModelOptionAssignmentItemCount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount, BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolRequestCarModelOptionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelOptionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId, aCarModelOptionValidityRange, aDefaultProtocolRequestCarModelOptionDiscount);
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcProtocolRequestCarModelOptionForGridQueryBuilder createProtocolRequestCarModelOptionForGridQueryBuilder(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount) {
		return new BCcProtocolRequestCarModelOptionForGridQueryBuilder(
				aProtocolRequestCarModelId,
				aCarModelId,
				aCarModelOptionValidityRange,
				aDefaultProtocolRequestCarModelOptionDiscount);
	}

	@Override
	public BCcProtocolRequestCarModelOptionEO findProtocolRequestCarModelOption(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId) {

		BCcgProtocolRequestCarModelOptionEOMetadata metadata = BCcgProtocolRequestCarModelOptionEOMetadata.protocolRequestCarModelOption;
		HibernateQuery<BCcProtocolRequestCarModelOptionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId));
		query.where(metadata.carModelOption.carModelOptionId.eq(aCarModelOptionId));

		BCcProtocolRequestCarModelOptionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolRequestCarModelOptionEO insertProtocolRequestCarModelOption(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO) {
		BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO = insertData(aProtocolRequestCarModelOptionEO, true);
		protocolRequestCarModelOptionEO.getProtocolRequestCarModel().getProtocolRequestCarModelOptionCollection().add(
				protocolRequestCarModelOptionEO);
		return protocolRequestCarModelOptionEO;
	}

	@Override
	public void deleteProtocolRequestCarModelOption(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO) {

		BCcgProtocolRequestCarModelOptionTransactionEOMetadata protocolRequestCarModelOptionTransactionMetadata = BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolRequestCarModelOptionTransactionMetadata,
				protocolRequestCarModelOptionTransactionMetadata.protocolRequestCarModelOption.protocolRequestCarModelOptionId,
				aProtocolRequestCarModelOptionEO.getProtocolRequestCarModelOptionId(),
				aProtocolRequestCarModelOptionTransactionEO -> {
					if (aProtocolRequestCarModelOptionTransactionEO.isDeleted()) {
						deleteProtocolRequestCarModelOptionTransaction(aProtocolRequestCarModelOptionTransactionEO);
					}
					else {
						aProtocolRequestCarModelOptionTransactionEO.setProtocolRequestCarModelOption(null);
						aProtocolRequestCarModelOptionTransactionEO.setProtocolRequestCarModel(aProtocolRequestCarModelOptionEO.getProtocolRequestCarModel());
						aProtocolRequestCarModelOptionTransactionEO.setCarModelOption(aProtocolRequestCarModelOptionEO.getCarModelOption());
					}
				},
				getQueryDslTemplate());

		aProtocolRequestCarModelOptionEO.getProtocolRequestCarModel().getProtocolRequestCarModelOptionCollection().remove(
				aProtocolRequestCarModelOptionEO);
		deleteData(aProtocolRequestCarModelOptionEO);
	}

	/* Protocol request car model option transaction */

	@Override
	public List<BCcProtocolRequestCarModelOptionTransactionEO> getProtocolRequestCarModelOptionTransactionList(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aTransactionId) {

		BCcgProtocolRequestCarModelOptionTransactionEOMetadata metadata = BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction;
		HibernateQuery<BCcProtocolRequestCarModelOptionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolRequestCarModelId != null) {
			query.where(metadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId));
		}
		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcProtocolRequestCarModelOptionTransactionEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcProtocolRequestCarModelOptionTransactionEO insertProtocolRequestCarModelOptionTransaction(
			BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO) {
		BCcProtocolRequestCarModelOptionTransactionEO protocolRequestCarModelOptionTransactionEO = insertData(
				aProtocolRequestCarModelOptionTransactionEO,
				true);
		return protocolRequestCarModelOptionTransactionEO;
	}

	@Override
	public void deleteProtocolRequestCarModelOptionTransaction(BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO) {
		deleteData(aProtocolRequestCarModelOptionTransactionEO);
	}

	@Override
	public BCcProtocolRequestCarModelOptionTransactionEO findProtocolRequestCarModelOptionTransaction(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelOptionId, BCcDataId aTransactionId) {

		BCcgProtocolRequestCarModelOptionTransactionEOMetadata metadata = BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction;
		HibernateQuery<BCcProtocolRequestCarModelOptionTransactionEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		query.leftJoin(metadata.protocolRequestCarModel, protocolRequestCarModelMetadata);

		BCcgProtocolRequestCarModelOptionEOMetadata protocolRequestCarModelOptionMetadata = BCcgProtocolRequestCarModelOptionEOMetadata.protocolRequestCarModelOption;
		query.leftJoin(metadata.protocolRequestCarModelOption, protocolRequestCarModelOptionMetadata);

		query.where(protocolRequestCarModelMetadata.protocolRequestCarModelId.eq(aProtocolRequestCarModelId)
				.or(protocolRequestCarModelOptionMetadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId)));

		BCcgCarModelOptionEOMetadata carModelOptionMetadata = new BCcgCarModelOptionEOMetadata("cm");
		query.leftJoin(metadata.carModelOption, carModelOptionMetadata);

		BCcgCarModelOptionEOMetadata carModelOptionMetadata2 = new BCcgCarModelOptionEOMetadata("cm2");
		query.leftJoin(protocolRequestCarModelOptionMetadata.carModelOption, carModelOptionMetadata2);

		query.where(carModelOptionMetadata.carModelOptionId.eq(aCarModelOptionId).or(carModelOptionMetadata2.carModelOptionId.eq(
				aCarModelOptionId)));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolRequestCarModelOptionTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	/* Protocol request car model version */

	@Override
	public BCiCarModelVersionAssignmentFlatItemOTO getProtocolRequestCarModelVersionAssignmentItem(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelVersionId) {

		BCcProtocolRequestCarModelVersionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelVersionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, null, true, true);

		queryBuilder.addSingleItemPredicate(query, aCarModelVersionId);

		BCiCarModelVersionAssignmentFlatItemOTO result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCiCarModelVersionAssignmentFlatItemOTO> getProtocolRequestCarModelVersionAssignmentItemList(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelId, BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolRequestCarModelVersionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelVersionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiCarModelVersionAssignmentFlatItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getProtocolRequestCarModelVersionAssignmentItemCount(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelId, BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolRequestCarModelVersionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelVersionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId);
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BCiCarModelVersionAssignmentFlatItemOTO getProtocolRequestCarModelVersionAssignmentSummaryItem(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelId, BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolRequestCarModelVersionForGridQueryBuilder queryBuilder = createProtocolRequestCarModelVersionForGridQueryBuilder(
				aProtocolRequestCarModelId, aCarModelId);
		BCiCarModelVersionAssignmentFlatItemOTO summaryItemOTO = queryBuilder.createSummaryItem(aTransactionId, aDataFilter, this::findAll);

		return summaryItemOTO;
	}

	private BCcProtocolRequestCarModelVersionForGridQueryBuilder createProtocolRequestCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelId) {
		return new BCcProtocolRequestCarModelVersionForGridQueryBuilder(aProtocolRequestCarModelId, aCarModelId);
	}

	@Override
	public BCcProtocolRequestCarModelVersionEO findProtocolRequestCarModelVersion(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId) {

		BCcgProtocolRequestCarModelVersionEOMetadata metadata = BCcgProtocolRequestCarModelVersionEOMetadata.protocolRequestCarModelVersion;
		HibernateQuery<BCcProtocolRequestCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId));
		query.where(metadata.carModelVersion.carModelVersionId.eq(aCarModelVersionId));

		BCcProtocolRequestCarModelVersionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcProtocolRequestCarModelVersionEO insertProtocolRequestCarModelVersion(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO) {
		BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO = insertData(aProtocolRequestCarModelVersionEO, true);
		protocolRequestCarModelVersionEO.getProtocolRequestCarModel().getProtocolRequestCarModelVersionCollection().add(
				protocolRequestCarModelVersionEO);
		return protocolRequestCarModelVersionEO;
	}

	@Override
	public void deleteProtocolRequestCarModelVersion(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO) {

		BCcgProtocolRequestCarModelVersionTransactionEOMetadata protocolRequestCarModelVersionTransactionMetadata = BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolRequestCarModelVersionTransactionMetadata,
				protocolRequestCarModelVersionTransactionMetadata.protocolRequestCarModelVersion.protocolRequestCarModelVersionId,
				aProtocolRequestCarModelVersionEO.getProtocolRequestCarModelVersionId(),
				aProtocolRequestCarModelVersionTransactionEO -> {
					if (aProtocolRequestCarModelVersionTransactionEO.isDeleted()) {
						deleteProtocolRequestCarModelVersionTransaction(aProtocolRequestCarModelVersionTransactionEO);
					}
					else {
						aProtocolRequestCarModelVersionTransactionEO.setProtocolRequestCarModelVersion(null);
						aProtocolRequestCarModelVersionTransactionEO.setProtocolRequestCarModel(aProtocolRequestCarModelVersionEO.getProtocolRequestCarModel());
						aProtocolRequestCarModelVersionTransactionEO.setCarModelVersion(aProtocolRequestCarModelVersionEO.getCarModelVersion());
					}
				},
				getQueryDslTemplate());

		aProtocolRequestCarModelVersionEO.getProtocolRequestCarModel().getProtocolRequestCarModelVersionCollection().remove(
				aProtocolRequestCarModelVersionEO);
		deleteData(aProtocolRequestCarModelVersionEO);
	}

	/* Protocol request car model version transaction */

	@Override
	public List<BCcProtocolRequestCarModelVersionTransactionEO> getProtocolRequestCarModelVersionTransactionList(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aTransactionId) {

		BCcgProtocolRequestCarModelVersionTransactionEOMetadata metadata = BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction;
		HibernateQuery<BCcProtocolRequestCarModelVersionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolRequestCarModelId != null) {
			query.where(metadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId));
		}
		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcProtocolRequestCarModelVersionTransactionEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcProtocolRequestCarModelVersionTransactionEO insertProtocolRequestCarModelVersionTransaction(
			BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO) {
		BCcProtocolRequestCarModelVersionTransactionEO protocolRequestCarModelVersionTransactionEO = insertData(
				aProtocolRequestCarModelVersionTransactionEO,
				true);
		return protocolRequestCarModelVersionTransactionEO;
	}

	@Override
	public void deleteProtocolRequestCarModelVersionTransaction(BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO) {
		deleteData(aProtocolRequestCarModelVersionTransactionEO);
	}

	@Override
	public BCcProtocolRequestCarModelVersionTransactionEO findProtocolRequestCarModelVersionTransaction(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId) {

		BCcgProtocolRequestCarModelVersionTransactionEOMetadata metadata = BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction;
		HibernateQuery<BCcProtocolRequestCarModelVersionTransactionEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		query.leftJoin(metadata.protocolRequestCarModel, protocolRequestCarModelMetadata);

		BCcgProtocolRequestCarModelVersionEOMetadata protocolRequestCarModelVersionMetadata = BCcgProtocolRequestCarModelVersionEOMetadata.protocolRequestCarModelVersion;
		query.leftJoin(metadata.protocolRequestCarModelVersion, protocolRequestCarModelVersionMetadata);

		query.where(protocolRequestCarModelMetadata.protocolRequestCarModelId.eq(aProtocolRequestCarModelId)
				.or(protocolRequestCarModelVersionMetadata.protocolRequestCarModel.protocolRequestCarModelId.eq(aProtocolRequestCarModelId)));

		BCcgCarModelVersionEOMetadata carModelVersionMetadata = new BCcgCarModelVersionEOMetadata("cmv");
		query.leftJoin(metadata.carModelVersion, carModelVersionMetadata);

		BCcgCarModelVersionEOMetadata carModelVersionMetadata2 = new BCcgCarModelVersionEOMetadata("cmv2");
		query.leftJoin(protocolRequestCarModelVersionMetadata.carModelVersion, carModelVersionMetadata2);

		query.where(carModelVersionMetadata.carModelVersionId.eq(aCarModelVersionId).or(carModelVersionMetadata2.carModelVersionId.eq(
				aCarModelVersionId)));

		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcProtocolRequestCarModelVersionTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	/* Protocol request contact person */

	@Override
	public BCcProtocolRequestContactPersonEO insertProtocolRequestContactPerson(BCcProtocolRequestContactPersonEO aProtocolRequestContactPersonEO) {
		BCcProtocolRequestContactPersonEO protocolRequestContactPersonEO = insertData(aProtocolRequestContactPersonEO, true);
		protocolRequestContactPersonEO.getProtocolRequest().getProtocolRequestContactPersonCollection().add(protocolRequestContactPersonEO);
		return protocolRequestContactPersonEO;
	}

	/* Protocol request dealer person */
	@Override
	public BCcProtocolRequestDealerPersonEO insertProtocolRequestDealerPerson(BCcProtocolRequestDealerPersonEO aProtocolRequestDealerPersonEO) {
		BCcProtocolRequestDealerPersonEO protocolRequestDealerPersonEO = insertData(aProtocolRequestDealerPersonEO, true);
		protocolRequestDealerPersonEO.getProtocolRequest().getProtocolRequestDealerPersonCollection().add(protocolRequestDealerPersonEO);
		return protocolRequestDealerPersonEO;
	}

	/* Protocol request car pool profile */
	@Override
	public BCcProtocolRequestCarPoolProfileEO insertProtocolRequestCarPoolProfile(BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfileEO) {
		BCcProtocolRequestCarPoolProfileEO protocolRequestCarPoolProfileEO = insertData(aProtocolRequestCarPoolProfileEO, true);
		protocolRequestCarPoolProfileEO.getProtocolRequest().setProtocolRequestCarPoolProfile(protocolRequestCarPoolProfileEO);
		return protocolRequestCarPoolProfileEO;
	}


	/* Protocol request car pool  */

	@Override
	public BCcProtocolRequestCarPoolEO insertProtocolRequestCarPool(BCcProtocolRequestCarPoolEO aProtocolRequestCarPoolEO) {
		BCcProtocolRequestCarPoolEO protocolRequestCarPoolEO = insertData(aProtocolRequestCarPoolEO, true);
		protocolRequestCarPoolEO.getProtocolRequestCarPoolProfile().getProtocolRequestCarPoolCollection().add(protocolRequestCarPoolEO);
		return protocolRequestCarPoolEO;
	}

	/* Protocol request state history */

	@Override
	public BCcProtocolRequestStateHistoryEO insertProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aProtocolRequestStateHistoryEO) {

		BCcProtocolRequestStateHistoryEO financialApprovalStateHistoryEO = insertData(
				aProtocolRequestStateHistoryEO,
				true);

		BCcProtocolRequestEO financialApprovalEO = aProtocolRequestStateHistoryEO.getProtocolRequest();
		financialApprovalEO.getProtocolRequestStateHistoryCollection().add(aProtocolRequestStateHistoryEO);

		return financialApprovalStateHistoryEO;
	}

	@Override
	public void deleteProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aProtocolRequestStateHistoryEO) {

		BCcgProtocolHistoryEOMetadata protocolHistoryMetadata = BCcgProtocolHistoryEOMetadata.protocolHistory;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolHistoryMetadata,
				protocolHistoryMetadata.protocolRequestStateHistory.protocolRequestStateHistoryId,
				aProtocolRequestStateHistoryEO.getProtocolRequestStateHistoryId(),
				aProtocolHistoryMetadataEO -> aProtocolHistoryMetadataEO.setProtocolRequestStateHistory(null),
				getQueryDslTemplate());

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestStateHistoryEO.getProtocolRequest();
		if (BCsObjectUtils.objectsEqual(protocolRequestEO.getLastProtocolRequestStateHistory(), aProtocolRequestStateHistoryEO)) {
			protocolRequestEO.setLastProtocolRequestStateHistory(null);
		}

		protocolRequestEO.getProtocolRequestStateHistoryCollection().remove(aProtocolRequestStateHistoryEO);

		deleteData(aProtocolRequestStateHistoryEO);
	}

	/* Protocol solicitation */

	/* Protocol request solicitation scoring kpi value */

	@Override
	public BCcProtocolRequestSolicitationScoringKpiValueEO insertProtocolRequestSolicitationScoringKpiValue(
			BCcProtocolRequestSolicitationScoringKpiValueEO aProtocolRequestSolicitationScoringKpiValueEO) {

		BCcProtocolRequestSolicitationScoringKpiValueEO protocolRequestSolicitationScoringKpiValueEO = insertData(
				aProtocolRequestSolicitationScoringKpiValueEO,
				true);
		protocolRequestSolicitationScoringKpiValueEO.getProtocolRequestSolicitation().getProtocolRequestSolicitationScoringKpiValueCollection().add(
				protocolRequestSolicitationScoringKpiValueEO);
		return protocolRequestSolicitationScoringKpiValueEO;
	}

	@Override
	public void deleteProtocolRequestSolicitationScoringKpiValue(BCcProtocolRequestSolicitationScoringKpiValueEO aProtocolRequestSolicitationScoringKpiValueEO) {
		aProtocolRequestSolicitationScoringKpiValueEO.getProtocolRequestSolicitation().getProtocolRequestSolicitationScoringKpiValueCollection().remove(
				aProtocolRequestSolicitationScoringKpiValueEO);
		deleteData(aProtocolRequestSolicitationScoringKpiValueEO);
	}

	@Override
	public BCcProtocolSolicitationEO getProtocolSolicitation(BCcDataId aProtocolSolicitationId, LockMode aLockMode) {
		BCcProtocolSolicitationEO protocolSolicitationEO = resolveData(BCcProtocolSolicitationEO.class, aProtocolSolicitationId, aLockMode);
		return protocolSolicitationEO;
	}

	@Override
	public BCcProtocolSolicitationEO insertProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		BCcProtocolSolicitationEO protocolSolicitationEO = insertData(aProtocolSolicitationEO, true);
		return protocolSolicitationEO;
	}

	@Override
	public BCcProtocolSolicitationCarModelEO findProtocolSolicitationCarModel(
			BCcDataId aProtocolSolicitationId, BCcDataId aCarModelId) {

		BCcgProtocolSolicitationCarModelEOMetadata metadata = BCcgProtocolSolicitationCarModelEOMetadata.protocolSolicitationCarModel;
		HibernateQuery<BCcProtocolSolicitationCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolSolicitation.protocolSolicitationId.eq(aProtocolSolicitationId));

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.leftJoin(metadata.carModel, carModelMetadata);

		BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		query.leftJoin(metadata.protocolBaseConditionCarModel, protocolBaseConditionCarModelMetadata);

		BCcgCarModelEOMetadata carModelMetadata2 = new BCcgCarModelEOMetadata("pbccmcm");
		query.leftJoin(protocolBaseConditionCarModelMetadata.carModel, carModelMetadata2);

		query.where(carModelMetadata.carModelId.eq(aCarModelId).or(carModelMetadata2.carModelId.eq(aCarModelId)));

		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = findUniqueByQuery(query, false);
		return protocolSolicitationCarModelEO;
	}

	@Override
	public BCcProtocolSolicitationCarModelEO findProtocolSolicitationOtherCarModels(BCcDataId aProtocolSolicitationId) {
		BCcgProtocolSolicitationCarModelEOMetadata metadata = BCcgProtocolSolicitationCarModelEOMetadata.protocolSolicitationCarModel;
		HibernateQuery<BCcProtocolSolicitationCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.protocolSolicitation.protocolSolicitationId.eq(aProtocolSolicitationId));
		query.where(metadata.isOtherCarModels.eq(true));

		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = findUniqueByQuery(query, false);
		return protocolSolicitationCarModelEO;
	}

	@Override
	public BCcProtocolSolicitationCarModelEO getProtocolSolicitationCarModel(BCcDataId aProtocolSolicitationCarModelId, LockMode aLockMode) {
		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = resolveData(
				BCcProtocolSolicitationCarModelEO.class,
				aProtocolSolicitationCarModelId,
				aLockMode);
		return protocolSolicitationCarModelEO;
	}

	@Override
	public BCcProtocolSolicitationCarModelEO insertProtocolSolicitationCarModel(BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO) {
		BCcProtocolSolicitationCarModelEO protocolSolicitationCarModelEO = insertData(aProtocolSolicitationCarModelEO, true);
		protocolSolicitationCarModelEO.getProtocolSolicitation().getProtocolSolicitationCarModelCollection().add(protocolSolicitationCarModelEO);
		return protocolSolicitationCarModelEO;
	}

	@Override
	public void deleteProtocolSolicitationCarModel(BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO) {
		aProtocolSolicitationCarModelEO.getProtocolSolicitation().getProtocolSolicitationCarModelCollection().remove(
				aProtocolSolicitationCarModelEO);
		deleteData(aProtocolSolicitationCarModelEO);
	}

	@Override
	public List<BCiProtocolSolicitationCarModelFlatItemOTO> getProtocolSolicitationCarModelItemList(
			BCcDataId aProtocolSolicitationId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolSolicitationCarModelForGridQueryBuilder queryBuilder = createProSolicitationCarModelForGridQueryBuilder(
				aProtocolSolicitationId);
		HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		List<BCiProtocolSolicitationCarModelFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getProtocolSolicitationCarModelItemCount(BCcDataId aProtocolSolicitationId, BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolSolicitationCarModelForGridQueryBuilder queryBuilder = createProSolicitationCarModelForGridQueryBuilder(
				aProtocolSolicitationId);
		HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BCiProtocolSolicitationCarModelFlatItemOTO getProtocolSolicitationCarModelItem(
			BCcDataId aProtocolSolicitationId, BCcDataId aCarModelId) {

		BCcProtocolSolicitationCarModelForGridQueryBuilder queryBuilder = createProSolicitationCarModelForGridQueryBuilder(
				aProtocolSolicitationId);
		HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> query = queryBuilder.buildQuery(
				aCarModelId);

		BCiProtocolSolicitationCarModelFlatItemOTO resultOTO = this.findUniqueByQuery(query, true);
		return resultOTO;

	}

	private BCcProtocolSolicitationCarModelForGridQueryBuilder createProSolicitationCarModelForGridQueryBuilder(BCcDataId aProtocolSolicitationId) {
		return new BCcProtocolSolicitationCarModelForGridQueryBuilder(aProtocolSolicitationId);
	}

	@Override
	public BCcProtocolSolicitationCarPoolEO getProtocolSolicitationCarPool(BCcDataId aProtocolSolicitationCarPoolId, LockMode aLockMode) {
		BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO = resolveData(
				BCcProtocolSolicitationCarPoolEO.class,
				aProtocolSolicitationCarPoolId,
				aLockMode);
		return protocolSolicitationCarPoolEO;
	}

	@Override
	public BCcProtocolSolicitationCarPoolEO insertProtocolSolicitationCarPool(BCcProtocolSolicitationCarPoolEO aProtocolSolicitationCarPoolEO) {
		BCcProtocolSolicitationCarPoolEO protocolSolicitationCarPoolEO = insertData(aProtocolSolicitationCarPoolEO, true);
		protocolSolicitationCarPoolEO.getProtocolSolicitation().getProtocolSolicitationCarPoolCollection().add(protocolSolicitationCarPoolEO);
		return protocolSolicitationCarPoolEO;
	}

	@Override
	public void deleteProtocolSolicitationCarPool(BCcProtocolSolicitationCarPoolEO aProtocolSolicitationCarPoolEO) {
		aProtocolSolicitationCarPoolEO.getProtocolSolicitation().getProtocolSolicitationCarPoolCollection().remove(
				aProtocolSolicitationCarPoolEO);
		deleteData(aProtocolSolicitationCarPoolEO);
	}

	@Override
	public BCcProtocolSolicitationDocumentEO getProtocolSolicitationDocument(BCcDataId aProtocolSolicitationDocumentId, LockMode aLockMode) {

		BCcProtocolSolicitationDocumentEO protocolSolicitationDocumentEO = resolveData(
				BCcProtocolSolicitationDocumentEO.class,
				aProtocolSolicitationDocumentId,
				aLockMode);
		return protocolSolicitationDocumentEO;
	}

	@Override
	public BCcProtocolSolicitationDocumentEO insertProtocolSolicitationDocument(BCcProtocolSolicitationDocumentEO aProtocolSolicitationDocumentEO) {
		BCcProtocolSolicitationDocumentEO protocolSolicitationDocumentEO = insertData(aProtocolSolicitationDocumentEO, true);
		protocolSolicitationDocumentEO.getProtocolSolicitation().getProtocolSolicitationDocumentCollection().add(protocolSolicitationDocumentEO);
		return protocolSolicitationDocumentEO;
	}

	@Override
	public void deleteProtocolSolicitationDocument(BCcProtocolSolicitationDocumentEO aProtocolSolicitationDocumentEO) {
		aProtocolSolicitationDocumentEO.getProtocolSolicitation().getProtocolSolicitationDocumentCollection().remove(
				aProtocolSolicitationDocumentEO);
		deleteData(aProtocolSolicitationDocumentEO);
	}

	/* Protocol solicitation scoring kpi value */

	@Override
	public BCcProtocolSolicitationScoringKpiValueEO insertProtocolSolicitationScoringKpiValue(BCcProtocolSolicitationScoringKpiValueEO aProtocolSolicitationScoringKpiValueEO) {
		BCcProtocolSolicitationScoringKpiValueEO protocolSolicitationScoringKpiValueEO = insertData(
				aProtocolSolicitationScoringKpiValueEO,
				true);
		protocolSolicitationScoringKpiValueEO.getProtocolSolicitation().getProtocolSolicitationScoringKpiValueCollection().add(
				protocolSolicitationScoringKpiValueEO);

		return protocolSolicitationScoringKpiValueEO;
	}

	@Override
	public BCcProtocolSolicitationTransactionEO getProtocolSolicitationTransaction(
			BCcDataId aProtocolSolicitationTransactionId,
			LockMode aLockMode) {
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = resolveData(
				BCcProtocolSolicitationTransactionEO.class,
				aProtocolSolicitationTransactionId,
				aLockMode);
		return protocolSolicitationTransactionEO;
	}

	@Override
	public BCcProtocolSolicitationTransactionEO insertProtocolSolicitationTransaction(BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO) {
		BCcProtocolSolicitationTransactionEO protocolSolicitationTransactionEO = insertData(aProtocolSolicitationTransactionEO, true);
		protocolSolicitationTransactionEO.getProtocolSolicitation().setProtocolSolicitationTransaction(protocolSolicitationTransactionEO);

		return protocolSolicitationTransactionEO;
	}

	/* Protocol solicitation analysis */

	@Override
	public BCcProtocolSolicitationAnalysisKpiEO insertProtocolSolicitationAnalysisKpi(BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO) {
		BCcProtocolSolicitationAnalysisKpiEO protocolSolicitationAnalysisKpiEO = insertData(aProtocolSolicitationAnalysisKpiEO, true);
		protocolSolicitationAnalysisKpiEO.getScoringGroup().getProtocolSolicitationAnalysisKpiCollection().add(protocolSolicitationAnalysisKpiEO);
		return protocolSolicitationAnalysisKpiEO;
	}

	@Override
	public void deleteProtocolSolicitationAnalysisKpi(BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgProtocolSolicitationAnalysisDataEOMetadata.protocolSolicitationAnalysisData),
				List.of(
						BCcgProtocolSolicitationAnalysisDataEOMetadata.protocolSolicitationAnalysisData.protocolSolicitationAnalysisKpi.protocolSolicitationAnalysisKpiId),
				aProtocolSolicitationAnalysisKpiEO.getProtocolSolicitationAnalysisKpiId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		aProtocolSolicitationAnalysisKpiEO.getScoringGroup().getProtocolSolicitationAnalysisKpiCollection().remove(
				aProtocolSolicitationAnalysisKpiEO);
		deleteData(aProtocolSolicitationAnalysisKpiEO);
	}

	@Override
	public BCcProtocolSolicitationAnalysisCarModelEO insertProtocolSolicitationAnalysisCarModel(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModelEO) {
		BCcProtocolSolicitationAnalysisCarModelEO protocolSolicitationAnalysisCarModelEO = insertData(
				aProtocolSolicitationAnalysisCarModelEO,
				true);
		protocolSolicitationAnalysisCarModelEO.getScoringGroupProtocolBaseCondition().getProtocolSolicitationAnalysisCarModelCollection().add(
				protocolSolicitationAnalysisCarModelEO);
		return protocolSolicitationAnalysisCarModelEO;
	}

	@Override
	public void deleteProtocolSolicitationAnalysisCarModel(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModelEO) {
		aProtocolSolicitationAnalysisCarModelEO.getScoringGroupProtocolBaseCondition().getProtocolSolicitationAnalysisCarModelCollection().remove(
				aProtocolSolicitationAnalysisCarModelEO);
		deleteData(aProtocolSolicitationAnalysisCarModelEO);
	}

	@Override
	public List<BCcProtocolSolicitationAnalysisCarModelEO> getProtocolSolicitationAnalysisCarModelList(
			BCcDataId aScoringGroupProtocolBaseConditionId, Boolean aProtocolSolicitationAnalysisDataExist) {

		BCcgProtocolSolicitationAnalysisCarModelEOMetadata metadata = BCcgProtocolSolicitationAnalysisCarModelEOMetadata.protocolSolicitationAnalysisCarModel;
		HibernateQuery<BCcProtocolSolicitationAnalysisCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aScoringGroupProtocolBaseConditionId != null) {
			query.where(metadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolBaseConditionId.eq(aScoringGroupProtocolBaseConditionId));
		}
		if (aProtocolSolicitationAnalysisDataExist != null) {
			BCcgProtocolSolicitationAnalysisDataEOMetadata protocolSolicitationAnalysisDataMetadata = BCcgProtocolSolicitationAnalysisDataEOMetadata.protocolSolicitationAnalysisData;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolSolicitationAnalysisDataMetadata);

			subQuery.where(protocolSolicitationAnalysisDataMetadata.protocolSolicitationAnalysisCarModel.eq(metadata));
			subQuery.select(protocolSolicitationAnalysisDataMetadata.protocolSolicitationAnalysisDataId);

			if (aProtocolSolicitationAnalysisDataExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		List<BCcProtocolSolicitationAnalysisCarModelEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcProtocolSolicitationAnalysisDataEO insertProtocolSolicitationAnalysisData(BCcProtocolSolicitationAnalysisDataEO aProtocolSolicitationAnalysisDataEO) {
		BCcProtocolSolicitationAnalysisDataEO protocolSolicitationAnalysisDataEO = insertData(aProtocolSolicitationAnalysisDataEO, true);
		protocolSolicitationAnalysisDataEO.getProtocolSolicitationAnalysisCarModel().getProtocolSolicitationAnalysisDataCollection().add(
				protocolSolicitationAnalysisDataEO);
		return protocolSolicitationAnalysisDataEO;
	}

	@Override
	public void deleteProtocolSolicitationAnalysisData(BCcProtocolSolicitationAnalysisDataEO aProtocolSolicitationAnalysisDataEO) {
		aProtocolSolicitationAnalysisDataEO.getProtocolSolicitationAnalysisCarModel().getProtocolSolicitationAnalysisDataCollection().remove(
				aProtocolSolicitationAnalysisDataEO);
		deleteData(aProtocolSolicitationAnalysisDataEO);
	}

	@Override
	public List<BCcProtocolSolicitationAnalysisDataEO> getProtocolSolicitationAnalysisDataList(
			BCcDataId aProtocolSolicitationAnalysisKpiId,
			BCcDataId aProtocolBaseConditionId) {
		BCcgProtocolSolicitationAnalysisDataEOMetadata metadata = BCcgProtocolSolicitationAnalysisDataEOMetadata.protocolSolicitationAnalysisData;
		HibernateQuery<BCcProtocolSolicitationAnalysisDataEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolSolicitationAnalysisKpiId != null) {
			query.where(metadata.protocolSolicitationAnalysisKpi.protocolSolicitationAnalysisKpiId.eq(aProtocolSolicitationAnalysisKpiId));
		}
		if (aProtocolBaseConditionId != null) {
			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			query.join(metadata.protocolSolicitationAnalysisCarModel.protocolBaseConditionCarModel, protocolBaseConditionCarModelMetadata);

			query.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		}

		List<BCcProtocolSolicitationAnalysisDataEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiProtocolSolicitationAnalysisSourceDataItemOTO> getProtocolSolicitationAnalysisSourceDataItem(
			BCcDataId aScouringGroupId,
			BCcDataId aProtocolBaseConditionId,
			BCcDateRange aProtocolRequestStateChangedAt,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection) {

		BCcgProtocolRequestCarModelEOMetadata metadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		HibernateQuery<BCcProtocolRequestCarModelEO> query = createDetachedQueryFrom(metadata);

		BCcgProtocolRequestEOMetadata protocolRequestMetadata = BCcgProtocolRequestEOMetadata.protocolRequest;
		query.join(metadata.protocolRequest, protocolRequestMetadata);

		BCcgProtocolRequestSolicitationEOMetadata protocolRequestSolicitationMetadata = BCcgProtocolRequestSolicitationEOMetadata.protocolRequestSolicitation;
		query.join(protocolRequestSolicitationMetadata).on(protocolRequestMetadata.protocolRequestId.eq(protocolRequestSolicitationMetadata.protocolRequestId));

		BCcgProtocolSolicitationEOMetadata protocolSolicitationMetadata = BCcgProtocolSolicitationEOMetadata.protocolSolicitation;
		query.join(protocolRequestSolicitationMetadata.protocolSolicitation, protocolSolicitationMetadata);

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		query.join(protocolRequestMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

		BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		query.leftJoin(metadata.protocolBaseConditionCarModel, protocolBaseConditionCarModelMetadata);

		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		query.leftJoin(metadata.protocolCarModel, protocolCarModelMetadata);

		BCcgProtocolBaseConditionCarModelEOMetadata originalProtocolBaseConditionCarModelMetadata = new BCcgProtocolBaseConditionCarModelEOMetadata(
				"opbccm");
		query.leftJoin(protocolCarModelMetadata.protocolBaseConditionCarModel, originalProtocolBaseConditionCarModelMetadata);

		BCcgCarModelEOMetadata originalCarModelMetadata = new BCcgCarModelEOMetadata("ocm");
		query.leftJoin(originalProtocolBaseConditionCarModelMetadata.carModel, originalCarModelMetadata);

		BCcgProtocolBaseConditionCarModelEOMetadata newProtocolBaseConditionCarModelMetadata = new BCcgProtocolBaseConditionCarModelEOMetadata(
				"npbccm");
		query.leftJoin(newProtocolBaseConditionCarModelMetadata).on(newProtocolBaseConditionCarModelMetadata.protocolBaseCondition.eq(
				protocolBaseConditionMetadata).and(newProtocolBaseConditionCarModelMetadata.carModel.eq(originalCarModelMetadata)));

		BCcgProtocolBaseConditionCarModelEOMetadata effectiveProtocolBaseConditionCarModelMetadata = new BCcgProtocolBaseConditionCarModelEOMetadata(
				"epbccm");
		query.join(effectiveProtocolBaseConditionCarModelMetadata).on(effectiveProtocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId.eq(
				new Coalesce<BCcDataId>(protocolBaseConditionCarModelMetadata, newProtocolBaseConditionCarModelMetadata).getValue()));

		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		query.join(protocolSolicitationMetadata.dealer, dealerMetadata);

		BCcgDealerPersonEOMetadata dealerPersonMetadata = BCcgDealerPersonEOMetadata.dealerPerson;
		query.join(protocolSolicitationMetadata.dealerPerson, dealerPersonMetadata);

		BCcgSalesAreaEOMetadata dealerSalesAreaMetadata = new BCcgSalesAreaEOMetadata("dsa");
		query.leftJoin(dealerMetadata.salesArea, dealerSalesAreaMetadata);

		BCcgSalesAreaEOMetadata preferredDealerSalesAreaMetadata = new BCcgSalesAreaEOMetadata("pdsa");
		query.leftJoin(dealerMetadata.preferredSalesArea, preferredDealerSalesAreaMetadata);

		ComparableExpression<BCcDataId> effectiveDealerSalesAreaId = new Coalesce<BCcDataId>(
				preferredDealerSalesAreaMetadata.salesAreaId,
				dealerSalesAreaMetadata.salesAreaId).getValue();

		BCcgSalesAreaRelationEOMetadata salesAreaRelationMetadata = BCcgSalesAreaRelationEOMetadata.salesAreaRelation;
		query.leftJoin(salesAreaRelationMetadata).on(salesAreaRelationMetadata.slaveSalesArea.salesAreaId.eq(effectiveDealerSalesAreaId).and(
				salesAreaRelationMetadata.masterSalesAreaType.eq(BCnSalesAreaType.ZONE_MANAGER)));
		BCcgSalesAreaEOMetadata zoneManagerSalesAreaMetadata = new BCcgSalesAreaEOMetadata("zmsa");
		query.leftJoin(salesAreaRelationMetadata.masterSalesArea, zoneManagerSalesAreaMetadata);

		if (aScouringGroupId != null) {
			query.where(protocolSolicitationMetadata.scoringGroup.scoringGroupId.eq(aScouringGroupId));
		}
		if (aProtocolBaseConditionId != null) {
			query.where(protocolBaseConditionMetadata.protocolBaseConditionId.eq(aProtocolBaseConditionId));
		}
		if (aProtocolRequestStateChangedAt != null) {
			query.where(protocolRequestMetadata.protocolRequestStateChangedAt.between(aProtocolRequestStateChangedAt));
		}
		if (aProtocolRequestStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					protocolRequestMetadata.protocolRequestState,
					aProtocolRequestStateCollection,
					false));
		}

		query.where(protocolSolicitationMetadata.isExcludedFromAnalysis.isFalse());
		query.where(metadata.originalRequestedDiscount.isNotNull().or(metadata.originalRequestedCarCount.isNotNull()));

		query.groupBy(
				effectiveProtocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId,
				effectiveDealerSalesAreaId,
				zoneManagerSalesAreaMetadata.salesAreaId,
				dealerMetadata.dealerId,
				dealerPersonMetadata.dealerPersonId);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		NumberExpression<BigDecimal> defaultDiscount = new CaseBuilder().when(metadata.transformType.eq(BCnProtocolRequestTransformType.NEW_CAR_MODEL)).then(
				effectiveProtocolBaseConditionCarModelMetadata.defaultDiscount).otherwise(metadata.currentDiscount);

		BooleanExpression isManualDiscount = new CaseBuilder()
				.when(protocolSolicitationMetadata.isManualSolicitation.isTrue().and(protocolSolicitationMetadata.isForcedManualSolicitation.isFalse())
						.and(metadata.originalRequestedDiscount.ne(defaultDiscount)))
				.then(true)
				.otherwise(false);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				effectiveProtocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.DEALER_SALES_AREA_ID,
				effectiveDealerSalesAreaId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.ZONE_MANAGER_SALES_AREA_ID,
				zoneManagerSalesAreaMetadata.salesAreaId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.DEALER_ID,
				dealerMetadata.dealerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.DEALER_PERSON_ID,
				dealerPersonMetadata.dealerPersonId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.PROTOCOL_SOLICITATION_COUNT,
				protocolRequestMetadata.protocolRequestId.count().intValue());
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.MANUAL_PROTOCOL_SOLICITATION_COUNT,
				new CaseBuilder().when(isManualDiscount.isTrue()).then(1).otherwise(0).sum());
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.TOTAL_REQUESTED_DISCOUNT,
				new CaseBuilder().when(isManualDiscount.isTrue()).then(metadata.originalRequestedDiscount).otherwise(BigDecimal.ZERO).sum());
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_SOURCE_DATA_ITEM_OTO.TOTAL_APPROVED_DISCOUNT,
				new CaseBuilder().when(Expressions.allOf(
								isManualDiscount.isTrue(),
								metadata.state.eq(BCnProtocolRequestCarModelState.ACCEPTED),
								protocolRequestMetadata.protocolRequestState.eq(BCnProtocolRequestState.APPROVED)))
						.then(metadata.requestedDiscount)
						.otherwise(BigDecimal.ZERO).sum());

		List<BCiProtocolSolicitationAnalysisSourceDataItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdProtocolSolicitationAnalysisSourceDataItemOTO.class,
						fieldProjectionMap)));

		return list;
	}

	@Override
	public BCiProtocolSolicitationAnalysisCarModelFlatItemOTO getProtocolSolicitationAnalysisCarModelFlatItem(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			BCcDataId aCarModelId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder queryBuilder = createProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				aScoringGroupCarModelStateCollection,
				aFieldDefinitionList);

		HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> query = queryBuilder.buildQuery(aCarModelId);
		BCiProtocolSolicitationAnalysisCarModelFlatItemOTO protocolSolicitationAnalysisCarModelFlatItemOTO = findUniqueByQuery(query, true);

		resolveProtocolSolicitationAnalysisCarModelItemList(
				aScoringGroupChangeRequestId,
				List.of(protocolSolicitationAnalysisCarModelFlatItemOTO),
				aFieldDefinitionList);

		return protocolSolicitationAnalysisCarModelFlatItemOTO;
	}

	/* Protocol solicitation analysis car model */

	@Override
	public List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> getProtocolSolicitationAnalysisCarModelFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder queryBuilder = createProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
				aScoringGroupId, aScoringGroupChangeRequestId, aScoringGroupCarModelStateCollection, aFieldDefinitionList);

		HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> list = findAll(query, aDataFilter);

		resolveProtocolSolicitationAnalysisCarModelItemList(aScoringGroupChangeRequestId, list, aFieldDefinitionList);

		return list;
	}

	@Override
	public Long getProtocolSolicitationAnalysisCarModelItemCount(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder queryBuilder = createProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
				aScoringGroupId, aScoringGroupChangeRequestId, aScoringGroupCarModelStateCollection, aFieldDefinitionList);

		HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder createProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder queryBuilder = new BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				aScoringGroupCarModelStateCollection,
				aFieldDefinitionList);

		return queryBuilder;
	}

	private void resolveProtocolSolicitationAnalysisCarModelItemList(
			BCcDataId aScoringGroupChangeRequestId,
			List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> aProtocolSolicitationAnalysisCarModelItemList,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aProtocolSolicitationAnalysisScoringLevelFieldDefinitionList) {

		if (aProtocolSolicitationAnalysisCarModelItemList.isEmpty()) {
			return;
		}

		Set<BCcDataId> carModelIdSet = aProtocolSolicitationAnalysisCarModelItemList.stream()
				.map(BCiProtocolSolicitationAnalysisCarModelFlatItemOTO::getCarModelId)
				.collect(Collectors.toSet());

		//CURRENT DISCOUNT
		Set<BCcDataId> protocolBaseConditionIdSet = aProtocolSolicitationAnalysisScoringLevelFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getProtocolBaseConditionId)
				.collect(Collectors.toSet());

		BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder currentDiscountQueryBuilder = new BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder(
				carModelIdSet, protocolBaseConditionIdSet);

		HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> currentDiscountQuery =
				currentDiscountQueryBuilder.buildQuery(null, null, true, true);
		List<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> currentDiscountList = findAll(currentDiscountQuery);

		Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO>> currentDiscountMap = currentDiscountList.stream()
				.collect(Collectors.groupingBy(
						BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO::getCarModelId,
						Collectors.collectingAndThen(
								Collectors.toList(),
								flatCellValueList -> flatCellValueList.stream()
										.collect(Collectors.toMap(
												BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO::getProtocolBaseConditionId,
												flatCellValue -> flatCellValue)))));

		//OTHER DISCOUNTS
		Set<BCcDataId> scoringGroupProtocolBaseConditionIdSet = aProtocolSolicitationAnalysisScoringLevelFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getScoringGroupProtocolBaseConditionId)
				.collect(Collectors.toSet());
		Set<BCcDataId> protocolSolicitationAnalysisKpiIdSet = aProtocolSolicitationAnalysisScoringLevelFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getProtocolSolicitationAnalysisKpiId)
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());

		BCcProtocolSolicitationAnalysisDataCarModelQueryBuilder dataQueryBuilder = new BCcProtocolSolicitationAnalysisDataCarModelQueryBuilder(
				carModelIdSet, scoringGroupProtocolBaseConditionIdSet, protocolSolicitationAnalysisKpiIdSet);

		HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> dataQuery =
				dataQueryBuilder.buildQuery(null, null, true, true);
		List<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> dataList = findAll(dataQuery);

		Map<BCcDataId, Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO>>> otherDiscountsMap = dataList.stream()
				.collect(Collectors.groupingBy(
						BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getCarModelId,
						Collectors.collectingAndThen(
								Collectors.toList(),
								flatCellValueList -> flatCellValueList.stream()
										.collect(Collectors.groupingBy(
												BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getScoringGroupProtocolBaseConditionId,
												Collectors.collectingAndThen(
														Collectors.toList(),
														list -> list.stream()
																.collect(Collectors.toMap(
																		BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getProtocolSolicitationAnalysisKpiId,
																		flatCellValue -> flatCellValue))))))));

		//NEW DISCOUNT
		Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO>> newDiscountMap;
		if (aScoringGroupChangeRequestId != null) {
			Set<BCcDataId> scoringGroupProtocolTypeIdSet = aProtocolSolicitationAnalysisScoringLevelFieldDefinitionList.stream()
					.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getScoringGroupProtocolTypeId)
					.collect(Collectors.toSet());

			BCcProtocolSolicitationAnalysisNewDiscountQueryBuilder newDiscountQueryBuilder = new BCcProtocolSolicitationAnalysisNewDiscountQueryBuilder(
					carModelIdSet, scoringGroupProtocolTypeIdSet, protocolBaseConditionIdSet, aScoringGroupChangeRequestId);

			HibernateQuery<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> newDiscountQuery =
					newDiscountQueryBuilder.buildQuery(null, null, true, true);
			List<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> newDiscountList = findAll(newDiscountQuery);

			newDiscountMap = newDiscountList.stream()
					.collect(Collectors.groupingBy(
							BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO::getCarModelId,
							Collectors.collectingAndThen(
									Collectors.toList(),
									flatCellValueList -> flatCellValueList.stream()
											.collect(Collectors.toMap(
													BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO::getScoringGroupProtocolTypeId,
													flatCellValue -> flatCellValue)))));
		}
		else {
			newDiscountMap = Collections.emptyMap();
		}

		for (BCiProtocolSolicitationAnalysisCarModelFlatItemOTO protocolSolicitationAnalysisCarModelFlatItemOTO : aProtocolSolicitationAnalysisCarModelItemList) {
			BCcDataId carModelId = protocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId();
			((BCigdProtocolSolicitationAnalysisCarModelFlatItemOTO) protocolSolicitationAnalysisCarModelFlatItemOTO).setProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap(
					currentDiscountMap.getOrDefault(carModelId, Collections.emptyMap()));
			((BCigdProtocolSolicitationAnalysisCarModelFlatItemOTO) protocolSolicitationAnalysisCarModelFlatItemOTO).setProtocolSolicitationAnalysisNewDiscountFlatCellValueMap(
					newDiscountMap.getOrDefault(carModelId, Collections.emptyMap()));
			((BCigdProtocolSolicitationAnalysisCarModelFlatItemOTO) protocolSolicitationAnalysisCarModelFlatItemOTO).setProtocolSolicitationAnalysisDataFlatCellValueOTO(
					otherDiscountsMap.getOrDefault(carModelId, Collections.emptyMap()));
		}
	}

	@Override
	public List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisZoneManagerSalesAreaTreeFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;

		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> protocolSolicitationAnalysisTreeFlatItemList = getProtocolSolicitationAnalysisTreeFlatItemList(
				aScoringGroupId,
				aCarModelId,
				metadata,
				(query, protocolSolicitationAnalysisCarModelMetadata) -> {
					query.where(protocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.salesAreaId.eq(metadata.salesAreaId));
				},
				BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getZoneManagerSalesAreaId,
				(aItemIdSet, aScoringGroupProtocolBaseConditionIdSet, aProtocolSolicitationAnalysisKpiIdSet) ->
						new BCcProtocolSolicitationAnalysisDataZoneManagerSalesAreaQueryBuilder(
								aCarModelId,
								aItemIdSet,
								aScoringGroupProtocolBaseConditionIdSet,
								aProtocolSolicitationAnalysisKpiIdSet),
				metadata.salesAreaId,
				metadata.salesAreaName,
				aFieldDefinitionList);

		return protocolSolicitationAnalysisTreeFlatItemList;
	}

	@Override
	public List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerSalesAreaTreeFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			BCcDataId aZoneManagerSalesAreaId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcgSalesAreaEOMetadata metadata = BCcgSalesAreaEOMetadata.salesArea;

		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> protocolSolicitationAnalysisTreeFlatItemList = getProtocolSolicitationAnalysisTreeFlatItemList(
				aScoringGroupId,
				aCarModelId,
				metadata,
				(query, protocolSolicitationAnalysisCarModelMetadata) -> {
					query.where(protocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.salesAreaId.eq(metadata.salesAreaId));
					query.where(protocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.salesAreaId.eq(aZoneManagerSalesAreaId));
				},
				BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getDealerSalesAreaId,
				(aItemIdSet, aScoringGroupProtocolBaseConditionIdSet, aProtocolSolicitationAnalysisKpiIdSet) ->
						new BCcProtocolSolicitationAnalysisDataDealerSalesAreaQueryBuilder(
								aCarModelId,
								aZoneManagerSalesAreaId,
								aItemIdSet,
								aScoringGroupProtocolBaseConditionIdSet,
								aProtocolSolicitationAnalysisKpiIdSet),
				metadata.salesAreaId,
				metadata.salesAreaName,
				aFieldDefinitionList);

		return protocolSolicitationAnalysisTreeFlatItemList;
	}

	@Override
	public List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerTreeFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			BCcDataId aDealerSalesAreaId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;

		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> protocolSolicitationAnalysisTreeFlatItemList = getProtocolSolicitationAnalysisTreeFlatItemList(
				aScoringGroupId,
				aCarModelId,
				metadata,
				(query, protocolSolicitationAnalysisCarModelMetadata) -> {
					query.where(protocolSolicitationAnalysisCarModelMetadata.dealer.dealerId.eq(metadata.dealerId));
					query.where(protocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.salesAreaId.eq(aDealerSalesAreaId));
				},
				BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getDealerId,
				(aItemIdSet, aScoringGroupProtocolBaseConditionIdSet, aProtocolSolicitationAnalysisKpiIdSet) ->
						new BCcProtocolSolicitationAnalysisDataDealerQueryBuilder(
								aCarModelId,
								aDealerSalesAreaId,
								aItemIdSet,
								aScoringGroupProtocolBaseConditionIdSet,
								aProtocolSolicitationAnalysisKpiIdSet),
				metadata.dealerId,
				metadata.dealerName,
				aFieldDefinitionList);

		return protocolSolicitationAnalysisTreeFlatItemList;
	}

	@Override
	public List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerPersonTreeFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			BCcDataId aDealerId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;

		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> protocolSolicitationAnalysisTreeFlatItemList = getProtocolSolicitationAnalysisTreeFlatItemList(
				aScoringGroupId,
				aCarModelId,
				metadata,
				(query, protocolSolicitationAnalysisCarModelMetadata) -> {
					query.where(protocolSolicitationAnalysisCarModelMetadata.dealerPerson.dealerPersonId.eq(metadata.dealerPersonId));
					query.where(protocolSolicitationAnalysisCarModelMetadata.dealer.dealerId.eq(aDealerId));
				},
				BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getDealerPersonId,
				(aItemIdSet, aScoringGroupProtocolBaseConditionIdSet, aProtocolSolicitationAnalysisKpiIdSet) ->
						new BCcProtocolSolicitationAnalysisDataDealerPersonQueryBuilder(
								aCarModelId,
								aDealerId,
								aItemIdSet,
								aScoringGroupProtocolBaseConditionIdSet,
								aProtocolSolicitationAnalysisKpiIdSet),
				metadata.dealerPersonId,
				BCsCommonDaoUtils.resolveDisplayName(metadata.firstName, metadata.lastName),
				aFieldDefinitionList);

		return protocolSolicitationAnalysisTreeFlatItemList;
	}

	private List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisTreeFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aCarModelId,
			EntityPathBase<?> aMetadata,
			BiConsumer<HibernateQuery<BCcProtocolSolicitationAnalysisCarModelEO>, BCcgProtocolSolicitationAnalysisCarModelEOMetadata> aAddConditionsBiConsumer,
			Function<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO, BCcDataId> aGetItemIdFunction,
			BCiProtocolSolicitationAnalysisDataQueryBuilderFunction aQueryBuilderFunction,
			BCcgDataIdMetadata aItemIdMetadata,
			StringExpression aItemNameMetadata,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {

		Set<BCcDataId> scoringGroupProtocolBaseConditionIdSet = aFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getScoringGroupProtocolBaseConditionId)
				.collect(Collectors.toSet());

		HibernateQuery<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> query = createDetachedQueryFrom(aMetadata);

		BCcgProtocolSolicitationAnalysisCarModelEOMetadata protocolSolicitationAnalysisCarModelMetadata = BCcgProtocolSolicitationAnalysisCarModelEOMetadata.protocolSolicitationAnalysisCarModel;
		HibernateQuery<BCcProtocolSolicitationAnalysisCarModelEO> subQuery = createDetachedQueryFrom(
				protocolSolicitationAnalysisCarModelMetadata);

		aAddConditionsBiConsumer.accept(subQuery, protocolSolicitationAnalysisCarModelMetadata);

		BCcgScoringGroupProtocolTypeEOMetadata scoringGroupProtocolTypeEOMetadata = BCcgScoringGroupProtocolTypeEOMetadata.scoringGroupProtocolType;
		subQuery.innerJoin(
				protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolType,
				scoringGroupProtocolTypeEOMetadata);
		subQuery.where(scoringGroupProtocolTypeEOMetadata.scoringGroup.scoringGroupId.eq(aScoringGroupId));
		subQuery.where(protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolBaseConditionId.in(
				scoringGroupProtocolBaseConditionIdSet,
				false));
		subQuery.where(protocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(aCarModelId));

		query.where(subQuery.exists());

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(2);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_TREE_FLAT_ITEM_OTO.ITEM_ID,
				aItemIdMetadata);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_TREE_FLAT_ITEM_OTO.ITEM_NAME,
				aItemNameMetadata);

		List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> flatItemList = findAll(query.select(new BCcBeanTransformer<>(
				BCcgdProtocolSolicitationAnalysisTreeFlatItemOTO.class, fieldProjectionMap)));
		//--------------------------------------------------------------------------------------------------------
		Set<BCcDataId> protocolSolicitationAnalysisKpiIdSet = aFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getProtocolSolicitationAnalysisKpiId)
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());

		Set<BCcDataId> idSet = flatItemList.stream()
				.map(BCiProtocolSolicitationAnalysisTreeFlatItemOTO::getItemId)
				.collect(Collectors.toSet());

		BCcProtocolSolicitationAnalysisDataQueryBuilder queryBuilder = aQueryBuilderFunction.createProtocolSolicitationAnalysisDataQueryBuilder(
				idSet, scoringGroupProtocolBaseConditionIdSet, protocolSolicitationAnalysisKpiIdSet);

		HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> dataQuery =
				queryBuilder.buildQuery(null, null, true, true);
		List<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> dataList = findAll(dataQuery);

		Map<BCcDataId, Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO>>> otherDiscountsMap = dataList.stream()
				.collect(Collectors.groupingBy(
						aGetItemIdFunction,
						Collectors.collectingAndThen(
								Collectors.toList(),
								flatCellValueList -> flatCellValueList.stream()
										.collect(Collectors.groupingBy(
												BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getScoringGroupProtocolBaseConditionId,
												Collectors.collectingAndThen(
														Collectors.toList(),
														list -> list.stream()
																.collect(Collectors.toMap(
																		BCiProtocolSolicitationAnalysisDataFlatCellValueOTO::getProtocolSolicitationAnalysisKpiId,
																		flatCellValue -> flatCellValue))))))));

		//--------------------------------------------------------------------------------------------------------
		Set<BCcDataId> protocolBaseConditionIdSet = aFieldDefinitionList.stream()
				.map(BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition::getProtocolBaseConditionId)
				.collect(Collectors.toSet());

		BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder currentDiscountQueryBuilder = new BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder(
				List.of(aCarModelId), protocolBaseConditionIdSet);

		HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> currentDiscountQuery =
				currentDiscountQueryBuilder.buildQuery(null, null, true, true);
		List<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> currentDiscountList = findAll(currentDiscountQuery);

		Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO>> currentDiscountMapMap = currentDiscountList.stream()
				.collect(Collectors.groupingBy(
						BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO::getCarModelId,
						Collectors.collectingAndThen(
								Collectors.toList(),
								flatCellValueList -> flatCellValueList.stream()
										.collect(Collectors.toMap(
												BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO::getProtocolBaseConditionId,
												flatCellValue -> flatCellValue)))));

		Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> currentDiscountMap = currentDiscountMapMap.getOrDefault(
				aCarModelId,
				Collections.emptyMap());

		for (BCiProtocolSolicitationAnalysisTreeFlatItemOTO flatItemOTO : flatItemList) {
			((BCigdProtocolSolicitationAnalysisTreeFlatItemOTO) flatItemOTO).setProtocolSolicitationAnalysisDataFlatCellValueOTO(
					otherDiscountsMap.getOrDefault(flatItemOTO.getItemId(), Collections.emptyMap()));
			((BCigdProtocolSolicitationAnalysisTreeFlatItemOTO) flatItemOTO).setProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap(
					currentDiscountMap);
		}

		return flatItemList;
	}

	private interface BCiProtocolSolicitationAnalysisDataQueryBuilderFunction {
		BCcProtocolSolicitationAnalysisDataQueryBuilder createProtocolSolicitationAnalysisDataQueryBuilder(
				Set<BCcDataId> aItemIdSet,
				Set<BCcDataId> aScoringGroupProtocolBaseConditionIdSet,
				Set<BCcDataId> aProtocolSolicitationAnalysisKpiIdSet);
	}

	/* Profitability study */

	@Override
	public BCcProfitabilityStudyEO getProfitabilityStudy(BCcDataId aProfitabilityStudyId, LockMode aLockMode) {
		return resolveData(BCcProfitabilityStudyEO.class, aProfitabilityStudyId, aLockMode);
	}

	@Override
	public BCcProfitabilityStudyEO insertProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		BCcProfitabilityStudyEO profitabilityStudyEO = insertData(aProfitabilityStudyEO, true);
		profitabilityStudyEO.getProtocol().getProfitabilityStudyCollection().add(profitabilityStudyEO);

		if (profitabilityStudyEO.getProtocolRequest() != null) {
			profitabilityStudyEO.getProtocolRequest().getProfitabilityStudyCollection().add(profitabilityStudyEO);
		}
		return profitabilityStudyEO;
	}

	@Override
	public void deleteProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		aProfitabilityStudyEO.getProtocol().getProfitabilityStudyCollection().remove(aProfitabilityStudyEO);

		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolCarModelMetadata,
				protocolCarModelMetadata.profitabilityStudyCarModel.profitabilityStudy.profitabilityStudyId,
				aProfitabilityStudyEO.getProfitabilityStudyId(),
				aProtocolCarModelEO -> aProtocolCarModelEO.setProfitabilityStudyCarModel(null),
				getQueryDslTemplate());

		if (aProfitabilityStudyEO.getProtocolRequest() != null) {
			aProfitabilityStudyEO.getProtocolRequest().getProfitabilityStudyCollection().remove(aProfitabilityStudyEO);

			BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
			BCsQueryDslDaoUtils.processReferencedData(
					protocolRequestCarModelMetadata,
					protocolRequestCarModelMetadata.profitabilityStudyCarModel.profitabilityStudy.profitabilityStudyId,
					aProfitabilityStudyEO.getProfitabilityStudyId(),
					aProtocolRequestCarModelEO -> aProtocolRequestCarModelEO.setProfitabilityStudyCarModel(null),
					getQueryDslTemplate());
		}
		deleteData(aProfitabilityStudyEO);
	}

	@Override
	public List<BCcProfitabilityStudyEO> getProfitabilityStudyList(
			BCcDataId aMarketMandantId,
			Collection<BCnProfitabilityStudyState> aProfitabilityStudyStateCollection,
			Date aExpiredAtStartDate,
			Date aExpiredAtEndDate) {

		BCcgProfitabilityStudyEOMetadata metadata = BCcgProfitabilityStudyEOMetadata.profitabilityStudy;
		HibernateQuery<BCcProfitabilityStudyEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgProtocolEOMetadata protocolEOMetadata = BCcgProtocolEOMetadata.protocol;
			query.innerJoin(metadata.protocol, protocolEOMetadata);

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionEOMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.innerJoin(protocolEOMetadata.protocolBaseCondition, protocolBaseConditionEOMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeEOMetadata = BCcgProtocolTypeEOMetadata.protocolType;
			query.innerJoin(protocolBaseConditionEOMetadata.protocolType, protocolTypeEOMetadata);

			query.where(protocolTypeEOMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aExpiredAtStartDate != null || aExpiredAtEndDate != null) {
			query.where(metadata.expiredAt.between(aExpiredAtStartDate, aExpiredAtEndDate));
		}

		List<BCcProfitabilityStudyEO> recordList = findAll(query);

		return recordList;
	}

	@Override
	public BCcProfitabilityStudyCarModelEO insertProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO) {
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = insertData(aProfitabilityStudyCarModelEO, true);
		profitabilityStudyCarModelEO.getProfitabilityStudy().getProfitabilityStudyCarModelCollection().add(profitabilityStudyCarModelEO);
		return profitabilityStudyCarModelEO;
	}

	@Override
	public void deleteProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO) {
		BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolCarModelMetadata,
				protocolCarModelMetadata.profitabilityStudyCarModel.profitabilityStudyCarModelId,
				aProfitabilityStudyCarModelEO.getProfitabilityStudyCarModelId(),
				aProtocolCarModelEO -> aProtocolCarModelEO.setProfitabilityStudyCarModel(null),
				getQueryDslTemplate());

		BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolRequestCarModelMetadata,
				protocolRequestCarModelMetadata.profitabilityStudyCarModel.profitabilityStudyCarModelId,
				aProfitabilityStudyCarModelEO.getProfitabilityStudyCarModelId(),
				aProtocolRequestCarModelEO -> aProtocolRequestCarModelEO.setProfitabilityStudyCarModel(null),
				getQueryDslTemplate());

		aProfitabilityStudyCarModelEO.getProfitabilityStudy().getProfitabilityStudyCarModelCollection().remove(aProfitabilityStudyCarModelEO);
		deleteData(aProfitabilityStudyCarModelEO);

	}

	@Override
	public BCcProfitabilityStudyCarModelVersionEO insertProfitabilityStudyCarModelVersion(BCcProfitabilityStudyCarModelVersionEO aProfitabilityStudyCarModelVersionEO) {
		BCcProfitabilityStudyCarModelVersionEO profitabilityStudyCarModelVersionEO = insertData(aProfitabilityStudyCarModelVersionEO, true);
		profitabilityStudyCarModelVersionEO.getProfitabilityStudyCarModel().getProfitabilityStudyCarModelVersionCollection()
				.add(profitabilityStudyCarModelVersionEO);
		return profitabilityStudyCarModelVersionEO;
	}

	@Override
	public BCcProfitabilityStudyCarModelVersionOptionEO insertProfitabilityStudyCarModelVersionOption(
			BCcProfitabilityStudyCarModelVersionOptionEO aProfitabilityStudyCarModelVersionOptionEO) {

		BCcProfitabilityStudyCarModelVersionOptionEO profitabilityStudyCarModelVersionOptionEO = insertData(
				aProfitabilityStudyCarModelVersionOptionEO,
				true);
		profitabilityStudyCarModelVersionOptionEO.getProfitabilityStudyCarModelVersion().getProfitabilityStudyCarModelVersionOptionCollection()
				.add(profitabilityStudyCarModelVersionOptionEO);
		return profitabilityStudyCarModelVersionOptionEO;
	}

	@Override
	public BCcProfitabilityStudyMessageEO insertProfitabilityStudyMessage(BCcProfitabilityStudyMessageEO aProfitabilityStudyMessageEO) {
		BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO = insertData(aProfitabilityStudyMessageEO, true);
		profitabilityStudyMessageEO.getProfitabilityStudy().getProfitabilityStudyMessageCollection().add(profitabilityStudyMessageEO);
		return profitabilityStudyMessageEO;
	}

	@Override
	public void deleteProfitabilityStudyMessage(BCcProfitabilityStudyMessageEO aProfitabilityStudyMessageEO) {
		BCcProfitabilityStudyEO profitabilityStudyEO = aProfitabilityStudyMessageEO.getProfitabilityStudy();
		profitabilityStudyEO.getProfitabilityStudyMessageCollection().remove(aProfitabilityStudyMessageEO);

		deleteData(aProfitabilityStudyMessageEO);
	}

	@Override
	public BCcProfitabilityStudyMessageParameterEO insertProfitabilityStudyMessageParameter(BCcProfitabilityStudyMessageParameterEO aProfitabilityStudyMessageParameterEO) {
		BCcProfitabilityStudyMessageParameterEO profitabilityStudyMessageParameterEO = insertData(aProfitabilityStudyMessageParameterEO, true);
		profitabilityStudyMessageParameterEO.getProfitabilityStudyMessage().getProfitabilityStudyMessageParameterCollection().add(
				profitabilityStudyMessageParameterEO);
		return profitabilityStudyMessageParameterEO;
	}

	@Override
	public void deleteProfitabilityStudyMessageParameter(BCcProfitabilityStudyMessageParameterEO aProfitabilityStudyMessageParameterEO) {
		BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO = aProfitabilityStudyMessageParameterEO.getProfitabilityStudyMessage();
		profitabilityStudyMessageEO.getProfitabilityStudyMessageParameterCollection().remove(aProfitabilityStudyMessageParameterEO);

		deleteData(aProfitabilityStudyMessageParameterEO);
	}

	/* External opportunity */

	@Override
	public BCcOpportunityEO getOpportunity(BCcDataId aExternalOpportunityId, LockMode aLockMode) {
		BCcOpportunityEO externalOpportunityEO = resolveData(BCcOpportunityEO.class, aExternalOpportunityId, aLockMode);
		return externalOpportunityEO;
	}

	@Override
	public BCcOpportunityEO findOpportunity(
			String aOpportunityCode) {

		BCcgOpportunityEOMetadata metadata = BCcgOpportunityEOMetadata.opportunity;
		BCcOpportunityEO externalOpportunityEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.opportunityCode.eq(aOpportunityCode));
		return externalOpportunityEO;
	}

	@Override
	public BCcOpportunityEO insertOpportunity(BCcOpportunityEO aOpportunityEO) {
		BCcOpportunityEO externalOpportunityEO = insertData(aOpportunityEO, true);
		return externalOpportunityEO;
	}

	@Override
	public void deleteOpportunity(BCcOpportunityEO aExternalOpportunityEO) {
		deleteData(aExternalOpportunityEO);
	}

	@Override
	public List<BCcOpportunityEO> getOpportunityList(
			BCcDataId aCustomerId,
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolId,
			Boolean aAssignedToProtocol,
			Integer aMaxProtocolCount,
			BCcDataId aProtocolRequestId,
			Boolean aProtocolRequestAssigned,
			Collection<BCnOpportunityType> aOpportunityTypeCollection,
			Collection<BCnOpportunityState> aOpportunityStateCollection) {

		BCcgOpportunityEOMetadata metadata = BCcgOpportunityEOMetadata.opportunity;
		HibernateQuery<BCcOpportunityEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerId != null) {
			query.where(metadata.customer.customerId.eq(aCustomerId));
		}
		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aProtocolId != null) {
			BCcgOpportunityProtocolEOMetadata opportunityProtocolMetadata = new BCcgOpportunityProtocolEOMetadata("p");
			HibernateQuery<?> subQuery = createOpportunityProtocolSubQuery(metadata, opportunityProtocolMetadata, aProtocolId, null, null);

			query.where(subQuery.exists());
		}
		if (aAssignedToProtocol != null) {
			BCcgOpportunityProtocolEOMetadata opportunityProtocolMetadata = new BCcgOpportunityProtocolEOMetadata("ap");
			HibernateQuery<?> subQuery = createOpportunityProtocolSubQuery(metadata, opportunityProtocolMetadata, null, null, null);
			if (aAssignedToProtocol) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		if (aMaxProtocolCount != null) {
			BCcgOpportunityProtocolEOMetadata opportunityProtocolMetadata = new BCcgOpportunityProtocolEOMetadata("pc");
			HibernateQuery<?> subQuery = createOpportunityProtocolSubQuery(metadata, opportunityProtocolMetadata, null, null, null);
			query.where(subQuery.select(opportunityProtocolMetadata.count()).loe(aMaxProtocolCount.longValue()));
		}
		if (aProtocolRequestId != null) {
			BCcgOpportunityProtocolEOMetadata opportunityProtocolMetadata = new BCcgOpportunityProtocolEOMetadata("pr");
			HibernateQuery<?> subQuery = createOpportunityProtocolSubQuery(metadata, opportunityProtocolMetadata, null, aProtocolRequestId, null);

			query.where(subQuery.exists());
		}
		if (aProtocolRequestAssigned != null) {
			BCcgOpportunityProtocolEOMetadata opportunityProtocolMetadata = new BCcgOpportunityProtocolEOMetadata("apr");
			HibernateQuery<?> subQuery = createOpportunityProtocolSubQuery(metadata, opportunityProtocolMetadata, null, null, false);
			if (aProtocolRequestAssigned) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		if (aOpportunityTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.opportunityType, aOpportunityTypeCollection, false));
		}
		if (aOpportunityStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.opportunityState, aOpportunityStateCollection, false));
		}

		List<BCcOpportunityEO> list = findAll(query);
		return list;
	}

	private HibernateQuery<?> createOpportunityProtocolSubQuery(
			BCcgOpportunityEOMetadata aMetadata,
			BCcgOpportunityProtocolEOMetadata aOpportunityProtocolMetadata,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId, Boolean aProtocolRequestIdIsNull) {

		HibernateQuery<?> query = createDetachedQueryFrom(aOpportunityProtocolMetadata);

		if (aProtocolId != null) {
			query.where(aOpportunityProtocolMetadata.protocol.protocolId.eq(aProtocolId));
		}
		if (aProtocolRequestId != null) {
			query.where(aOpportunityProtocolMetadata.protocolRequest.protocolRequestId.eq(aProtocolRequestId));
		}
		if (aProtocolRequestIdIsNull != null) {
			if (aProtocolRequestIdIsNull) {
				query.where(aOpportunityProtocolMetadata.protocolRequest.protocolRequestId.isNull());
			}
			else {
				query.where(aOpportunityProtocolMetadata.protocolRequest.protocolRequestId.isNotNull());
			}
		}
		query.where(aOpportunityProtocolMetadata.opportunity.eq(aMetadata));

		return query;
	}

	@Override
	public BCcOpportunityProtocolEO insertOpportunityProtocol(BCcOpportunityProtocolEO aOpportunityProtocolEO) {
		BCcOpportunityProtocolEO opportunityProtocolEO = insertData(aOpportunityProtocolEO, true);
		opportunityProtocolEO.getOpportunity().getOpportunityProtocolCollection().add(opportunityProtocolEO);
		return opportunityProtocolEO;
	}

	@Override
	public List<BCcOpportunityProtocolEO> getOpportunityProtocolList(
			BCcDataId aProtocolId,
			Collection<BCnOpportunityState> aOpportunityStateCollection) {

		BCcgOpportunityProtocolEOMetadata metadata = BCcgOpportunityProtocolEOMetadata.opportunityProtocol;
		HibernateQuery<BCcOpportunityProtocolEO> query = createDetachedQueryFrom(metadata);

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aOpportunityStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.opportunity.opportunityState, aOpportunityStateCollection, false));
		}

		List<BCcOpportunityProtocolEO> list = findAll(query);
		return list;
	}

	@Override
	public List<String> getCustomerOrCustomerPersonZipCodeList(
			BCcDataId aMarketId,
			String aZipCodeEquals,
			String aZipCodeBeginsWith,
			String aStartZipCode,
			String aEndZipCode) {

		BCcgCustomerEOMetadata metadata = BCcgCustomerEOMetadata.customer;
		HibernateQuery<BCcCustomerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.market.marketId.eq(aMarketId));

		query.where(metadata.zip.isNotNull());

		BooleanBuilder customerBuilder = new BooleanBuilder();

		if (aZipCodeEquals != null) {
			customerBuilder.or(metadata.zip.eq(aZipCodeEquals));
		}

		if (aZipCodeBeginsWith != null) {
			customerBuilder.or(metadata.zip.startsWithIgnoreCase(aZipCodeBeginsWith));
		}

		if ((aStartZipCode != null) && (aEndZipCode != null)) {
			customerBuilder.or(metadata.zip.between(aStartZipCode, aEndZipCode));
		}

		query.where(customerBuilder.getValue());

		List<String> customerZipCodeList = findAll(query.groupBy(metadata.zip).select(metadata.zip));

		BCcgCustomerPersonEOMetadata customerPersonMetadata = BCcgCustomerPersonEOMetadata.customerPerson;
		HibernateQuery<BCcCustomerPersonEO> customerPersonQuery = createDetachedQueryFrom(customerPersonMetadata);

		BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
		customerPersonQuery.innerJoin(customerPersonMetadata.customer, customerMetadata);

		customerPersonQuery.where(customerMetadata.market.marketId.eq(aMarketId));

		customerPersonQuery.where(customerPersonMetadata.zip.isNotNull());

		BooleanBuilder customerPersonBuilder = new BooleanBuilder();
		if (aZipCodeEquals != null) {
			customerPersonBuilder.or(customerPersonMetadata.zip.eq(aZipCodeEquals));
		}

		if (aZipCodeBeginsWith != null) {
			customerPersonBuilder.or(customerPersonMetadata.zip.startsWithIgnoreCase(aZipCodeBeginsWith));
		}

		if ((aStartZipCode != null) && (aEndZipCode != null)) {
			customerPersonBuilder.or(customerPersonMetadata.zip.between(aStartZipCode, aEndZipCode));
		}

		customerPersonQuery.where(customerPersonBuilder.getValue());

		List<String> customerPersonZipCodeList = findAll(customerPersonQuery.select(customerPersonMetadata.zip));

		Set<String> zipCodeSet = new HashSet<>();
		zipCodeSet.addAll(customerZipCodeList);
		zipCodeSet.addAll(customerPersonZipCodeList);

		List<String> zipCodeList = new ArrayList<>(zipCodeSet);

		Collections.sort(zipCodeList);

		return zipCodeList;
	}

}