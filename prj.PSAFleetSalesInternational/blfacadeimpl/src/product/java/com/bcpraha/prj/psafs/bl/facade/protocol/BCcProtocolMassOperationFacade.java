package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.ListUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.function.BCiProcedure;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableProtocolMassModificationProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCreationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModeDiscountReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassOperationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolOperationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelReferenceType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationGroupType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskManager;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationImportParser;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassOperationImportReportService;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCcProtocolMassCreationForCustomerStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCcProtocolMassCreationStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCcProtocolMassModificationAddLeaserStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCcProtocolMassModificationProtocolUpdateStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCcProtocolMassModificationProtocolValidityUpdateStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCiProtocolMassCreationStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCiProtocolMassModificationStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy.BCiProtocolMassOperationStrategy;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassCreationDataConsistencyStateCalculationTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassCreationExecutionTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassCreationExecutionTaskParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassModificationDataConsistencyStateCalculationTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassModificationExecutionTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task.BCcProtocolMassModificationExecutionTaskParameter;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdAvailableProtocolMassModificationProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdAvailableProtocolMassModificationTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerMandantItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelDiscountReferenceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelUpdateRuleCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdAvailableProtocolMassModificationProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassModificationCarModeDiscountReferenceFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassModificationProtocolInvalidReason;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAddLeaserMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolValidityUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationFacade}
 * </p>
 * <p>
 * Description: Protocol mass operation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 11:25
 */
@Service
public class BCcProtocolMassOperationFacade extends BCcCommonFacade implements BCiProtocolMassOperationFacade {

	private static final String PROTOCOL_BASE_CONDITION_ID_PARAM_NAME = "aProtocolBaseConditionId";
	private static final String PROTOCOL_MASS_OPERATION_ID_PARAM_NAME = "aProtocolMassOperationId";
	private static final String PROTOCOL_MODIFICATION_DESCRIPTOR_ID_PARAM_NAME = "aProtocolModificationDescriptorId";
	private static final String PROTOCOL_MODIFICATION_CAR_MODEL_ID_PARAM_NAME = "aProtocolMassModificationCarModelId";
	private static final Integer SELECTION_BUFFER_SIZE = 100;
	private static final Integer PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE = 10;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper;

	@Autowired
	private BCcProtocolMassOperationImportParser protocolMassOperationImportParser;

	@Autowired
	private BCiProtocolMassOperationImportReportService protocolMassOperationImportReportService;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcProtocolMassModificationDataConsistencyStateCalculationTaskDetail protocolMassModificationDataConsistencyStateCalculationTaskDetail;

	@Autowired
	private BCcProtocolMassCreationDataConsistencyStateCalculationTaskDetail protocolMassCreationDataConsistencyStateCalculationTaskDetail;

	@Autowired
	private BCcProtocolMassCreationExecutionTaskDetail protocolMassCreationExecutionTaskDetail;

	@Autowired
	private BCcProtocolMassCreationStrategy protocolMassCreationStrategy;

	@Autowired
	private BCcProtocolMassCreationForCustomerStrategy protocolMassCreationForCustomerStrategy;

	@Autowired
	private BCcProtocolMassModificationExecutionTaskDetail protocolMassModificationExecutionTaskDetail;

	@Autowired
	private BCcProtocolMassModificationProtocolValidityUpdateStrategy protocolValidityUpdateStrategy;

	@Autowired
	private BCcProtocolMassModificationAddLeaserStrategy addLeaserStrategy;

	@Autowired
	private BCcProtocolMassModificationProtocolUpdateStrategy protocolUpdateStrategy;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_OPERATION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolMassOperationBrowseViewOTO getProtocolMassOperationBrowseView(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			BCiDataFilterITO<?> aDataFilter) {

		validateProtocolMassOperationContext(aProtocolMassOperationContext, aProtocolBaseConditionId);

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
				sessionUser,
				false);

		List<BCnProtocolMassOperationState> protocolMassOperationStateList = resolveProtocolMassOperationStateList(
				aProtocolMassOperationContext);
		List<BCnProtocolMassOperationType> protocolMassOperationTypeList = resolveProtocolMassOperationTypeList(
				aProtocolMassOperationContext);

		List<BCiProtocolMassOperationItemOTO> protocolMassOperationItemList = protocolDAO.getProtocolMassOperationItemList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aProtocolBaseConditionId,
				protocolMassOperationStateList,
				protocolMassOperationTypeList,
				aDataFilter);
		Long protocolMassOperationItemCount = protocolDAO.getProtocolMassOperationItemCount(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aProtocolBaseConditionId,
				protocolMassOperationStateList,
				protocolMassOperationTypeList,
				aDataFilter);

		BCnPermissionLevel protocolOperationDescriptorListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolOperationDescriptorListViewingPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId,
				null);
		BCnPermissionLevel protocolMassOperationListExportPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationListExportPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);
		BCnPermissionLevel protocolMassModificationCreationPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCreationPermissionLevel(
				sessionUser,
				aProtocolBaseConditionId);

		BCiProtocolMassOperationBrowseViewOTO protocolMassOperationBrowseViewOTO = protocolMassOperationTOHelper.fillProtocolMassOperationBrowseViewOTO(
				new BCcgdProtocolMassOperationBrowseViewOTO(),
				protocolMassOperationItemList,
				protocolMassOperationItemCount,
				/* HPTASK simon.kohout 24.05.2024 9:55 review needed */
				BCnProtocolMassOperationContext.PROTOCOL_CREATION.equals(aProtocolMassOperationContext)
						? protocolOperationDescriptorListViewingPermissionLevel
						: BCnPermissionLevel.HIDDEN,
				protocolMassOperationListExportPermissionLevel,
				/* HPTASK simon.kohout 24.05.2024 9:55 review needed */
				!BCnProtocolMassOperationContext.PROTOCOL_CREATION.equals(aProtocolMassOperationContext)
						? protocolMassModificationCreationPermissionLevel
						: BCnPermissionLevel.HIDDEN);

		return protocolMassOperationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_OPERATION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolMassOperationGridConfiguration(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolMassOperationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		validateProtocolMassOperationContext(aProtocolMassOperationContext, aProtocolBaseConditionId);

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> excludedFieldNameSet = createProtocolMassOperationGridExcludedFieldNameSet(aProtocolMassOperationContext);
		Set<String> hiddenFieldNameSet = createProtocolMassOperationGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, excludedFieldNameSet, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createProtocolMassOperationGridExcludedFieldNameSet(BCnProtocolMassOperationContext aProtocolMassOperationContext) {

		if (!BCnProtocolMassOperationContext.PROTOCOL_CREATION.equals(aProtocolMassOperationContext)) {
			return null;
		}

		Set<String> fields = Stream.of(
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_TYPE,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROMO_CODES,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_AT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_BASE_CONDITION_ID,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_COUNT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_AT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_WARNINGS_COUNT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_GROUP_TYPE,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_ERRORS_COUNT,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_BY_USER_NAME)
				.collect(Collectors.toSet());

		return fields;
	}

	private Set<String> createProtocolMassOperationGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = new HashSet<>();

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MANDANTS);

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_MASS_OPERATION_LIST, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolMassOperationBrowseExportAsyncProcess(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			BCiExportDataFilterITO<?> aFilter) {

		validateProtocolMassOperationContext(aProtocolMassOperationContext, aProtocolBaseConditionId);

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolMassOperationBrowseExport(
				aProtocolMassOperationContext,
				aProtocolBaseConditionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolMassOperationBrowseExport(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> {
					BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
							getSessionUser(),
							false);
					return protocolDAO.getProtocolMassOperationItemList(
							marketMandantSecurityCondition.getMarketMandantCondition(),
							aProtocolBaseConditionId,
							resolveProtocolMassOperationStateList(aProtocolMassOperationContext),
							resolveProtocolMassOperationTypeList(aProtocolMassOperationContext),
							dataFilter);
				}));

		return exportDocId;
	}

	private void validateProtocolMassOperationContext(
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId) {

		if (BCnProtocolMassOperationContext.GLOBAL.equals(aProtocolMassOperationContext) && aProtocolBaseConditionId != null) {
			throw new IllegalStateException(String.format(
					"Protocol base condition can't be defined in the current protocol mass operation context [%s]",
					aProtocolMassOperationContext));
		}

		if (!BCnProtocolMassOperationContext.GLOBAL.equals(aProtocolMassOperationContext) && aProtocolBaseConditionId == null) {
			throw new IllegalStateException(String.format(
					"Protocol base condition must be defined in the current protocol mass operation context [%s]",
					aProtocolMassOperationContext));
		}
	}

	private List<BCnProtocolMassOperationState> resolveProtocolMassOperationStateList(BCnProtocolMassOperationContext aProtocolMassOperationContext) {

		if (BCnProtocolMassOperationContext.GLOBAL.equals(aProtocolMassOperationContext)
				|| BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION.equals(aProtocolMassOperationContext)) {
			return null;
		}
		else if (BCnProtocolMassOperationContext.PROTOCOL_CREATION.equals(aProtocolMassOperationContext)) {
			return List.of(BCnProtocolMassOperationState.EXECUTED);
		}
		else {
			throw new IllegalArgumentException(String.format(
					"Unknown protocol mass operation context value [%s]!",
					aProtocolMassOperationContext));
		}
	}

	private List<BCnProtocolMassOperationType> resolveProtocolMassOperationTypeList(BCnProtocolMassOperationContext aProtocolMassOperationContext) {

		if (BCnProtocolMassOperationContext.GLOBAL.equals(aProtocolMassOperationContext)) {
			return null;
		}
		else if (BCnProtocolMassOperationContext.PROTOCOL_CREATION.equals(aProtocolMassOperationContext)) {
			return List.of(BCnProtocolMassOperationType.PROTOCOL_CREATION);
		}
		else if (BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION.equals(aProtocolMassOperationContext)) {
			return List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE);
		}
		else {
			throw new IllegalArgumentException(String.format(
					"Unknown protocol mass operation context value [%s]!",
					aProtocolMassOperationContext));
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassOperationDetailOTO getProtocolMassOperationDetail(BCcDataId aProtocolMassOperationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		BCiProtocolMassOperationStrategy protocolMassModificationStrategy = resolveProtocolMassOperationStrategy(protocolMassOperationEO);
		protocolMassModificationStrategy.recalculateProtocolMassOperationBasicData(protocolMassOperationEO);

		BCnPermissionLevel protocolMassModificationDataConsistencyStateCalculationPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationDataConsistencyStateCalculationPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);
		BCnPermissionLevel resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);
		if (BCnPermissionLevel.ENABLED.equals(protocolMassModificationDataConsistencyStateCalculationPermissionLevel)) {
			createProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(
					sessionUser,
					protocolMassOperationEO.getProtocolMassOperationId());
		}
		if (BCnPermissionLevel.ENABLED.equals(resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel)) {
			createProtocolMassCreationDataConsistencyStateCalculationAsyncProcess(
					sessionUser,
					protocolMassOperationEO.getProtocolMassOperationId());
		}

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = resolveProtocolMassOperationDetail(
				sessionUser,
				protocolMassOperationEO);

		return protocolMassModificationDetailOTO;
	}

	private BCiProtocolMassOperationDetailOTO resolveProtocolMassOperationDetail(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = protocolCoreService.updateProtocolMassOperationState(
				aProtocolMassOperationEO.getProtocolMassOperationId());
		BCigdProtocolMassOperationProcessInfoOTO protocolMassOperationProcessInfoOTO = protocolMassOperationTOHelper.fillProtocolMassOperationProcessInfoOTO(
				new BCcgdProtocolMassOperationProcessInfoOTO(),
				protocolMassOperationProcessInfo);

		BCnProtocolMassOperationType operationType = aProtocolMassOperationEO.getOperationType();
		BCiProtocolMassCreationForCustomerDataOTO protocolMassCreationForCustomerDataOTO = null;
		BCiProtocolMassModificationProtocolValidityUpdateDataOTO protocolMassModificationProtocolValidityUpdateDataOTO = null;
		BCiProtocolMassModificationAddLeasersDataOTO protocolMassModificationAddLeasersDataOTO = null;
		BCiProtocolMassModificationProtocolUpdateDataOTO protocolMassModificationProtocolUpdateDataOTO = null;

		if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
					aProtocolMassOperationEO.getProtocolMassOperationId(),
					LockMode.NONE);
			protocolMassCreationForCustomerDataOTO = protocolMassCreationForCustomerStrategy.resolveProtocolMassCreationForCustomerData(
					aSessionUser,
					customerProtocolMassCreationEO);
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(operationType)) {
			BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO =
					protocolDAO.getProtocolUpdateMassModification(aProtocolMassOperationEO.getProtocolMassOperationId(), LockMode.NONE);

			protocolMassModificationProtocolUpdateDataOTO = protocolUpdateStrategy.resolveProtocolMassModificationProtocolUpdateData(
					aSessionUser,
					protocolUpdateMassModificationEO);
		}
		else if (BCnProtocolMassOperationType.ADD_LEASERS.equals(operationType)) {
			BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO =
					protocolDAO.getProtocolAddLeaserMassModification(aProtocolMassOperationEO.getProtocolMassOperationId(), LockMode.NONE);

			protocolMassModificationAddLeasersDataOTO = addLeaserStrategy.resolveProtocolMassModificationAddLeaserData(
					aSessionUser,
					protocolAddLeaserMassModificationEO);
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(operationType)) {
			BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO =
					protocolDAO.getProtocolValidityUpdateMassModification(aProtocolMassOperationEO.getProtocolMassOperationId(), LockMode.NONE);

			protocolMassModificationProtocolValidityUpdateDataOTO = protocolValidityUpdateStrategy.resolveProtocolMassModificationProtocolValidityUpdateData(
					aSessionUser,
					protocolValidityUpdateMassModificationEO);
		}
		else {
			throw new IllegalStateException("Unsupported protocol mass operation type [" + operationType + "]!");
		}

		BCnPermissionLevel protocolCreationDescriptorListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListViewingPermissionLevel(
				aSessionUser,
				aProtocolMassOperationEO.getProtocolMassOperationId(),
				null);
		BCnPermissionLevel protocolModificationDescriptorListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorListViewingPermissionLevel(
				aSessionUser,
				aProtocolMassOperationEO.getProtocolMassOperationId());

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = protocolMassOperationTOHelper.fillProtocolMassModificationDetailOTO(
				new BCcgdProtocolMassOperationDetailOTO(),
				aProtocolMassOperationEO,
				protocolMassCreationForCustomerDataOTO,
				protocolMassModificationProtocolUpdateDataOTO,
				protocolMassModificationAddLeasersDataOTO,
				protocolMassModificationProtocolValidityUpdateDataOTO,
				protocolMassOperationProcessInfoOTO,
				protocolCreationDescriptorListViewingPermissionLevel,
				protocolModificationDescriptorListViewingPermissionLevel);

		return protocolMassModificationDetailOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_OPERATION, paramName = "aProtocolMassOperationITO.protocolMassOperationId")
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = "aProtocolMassOperationITO.protocolMassOperationId")
	public BCiProtocolMassOperationModificationResultOTO modifyProtocolMassOperation(BCiProtocolMassOperationITO aProtocolMassOperationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId protocolMassOperationId = aProtocolMassOperationITO.getProtocolMassOperationId();
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);
		protocolMassOperationEO.setChangeTimestamp(aProtocolMassOperationITO.getChangeTimestamp());

		BCnProtocolMassOperationType operationType = protocolMassOperationEO.getOperationType();
		validateProtocolMassModificationOperationType(aProtocolMassOperationITO, operationType);

		// general update
		boolean changed = updateValue(
				aProtocolMassOperationITO.getOperationName(),
				protocolMassOperationEO.getOperationName(),
				protocolMassOperationEO::setOperationName,
				false);

		boolean definitionDataChanged;
		operationType = protocolMassOperationEO.getOperationType();
		// specific type update
		if (BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(operationType)) {
			BCiProtocolMassModificationProtocolUpdateDataITO protocolUpdateDataITO = aProtocolMassOperationITO.getProtocolUpdateData();
			BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO =
					protocolDAO.getProtocolUpdateMassModification(protocolMassOperationId, LockMode.NONE);

			definitionDataChanged = protocolUpdateStrategy.modifyProtocolUpdateMassModificationData(
					sessionUser,
					protocolUpdateMassModificationEO,
					protocolUpdateDataITO);
		}
		else if (BCnProtocolMassOperationType.ADD_LEASERS.equals(operationType)) {
			BCiProtocolMassModificationAddLeasersDataITO addLeasersDataITO = aProtocolMassOperationITO.getAddLeasersData();
			BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO =
					protocolDAO.getProtocolAddLeaserMassModification(protocolMassOperationId, LockMode.NONE);

			definitionDataChanged = addLeaserStrategy.modifyProtocolAddLeaserMassModification(
					sessionUser,
					protocolAddLeaserMassModificationEO,
					addLeasersDataITO);
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(operationType)) {
			BCiProtocolMassModificationProtocolValidityUpdateDataITO protocolValidityUpdateDataITO = aProtocolMassOperationITO.getProtocolValidityUpdateData();
			BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO =
					protocolDAO.getProtocolValidityUpdateMassModification(protocolMassOperationId, LockMode.NONE);

			definitionDataChanged = protocolValidityUpdateStrategy.modifyProtocolValidityUpdateMassModification(
					sessionUser,
					protocolValidityUpdateMassModificationEO,
					protocolValidityUpdateDataITO);
		}
		else {
			throw new IllegalArgumentException("Unsupported protocol mass operation type [" + operationType + "]!");
		}

		if (changed || definitionDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			protocolMassOperationEO.setChangedBy(userEO);
			protocolMassOperationEO.setChangedAt(currentDate);

			if (definitionDataChanged) {
				protocolMassOperationEO.setDefinitionChangeDate(currentDate);
				prepareProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(sessionUser, protocolMassOperationEO);
			}
		}

		protocolDAO.flush();

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = resolveProtocolMassOperationDetail(
				sessionUser,
				protocolMassOperationEO);
		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = resolveProtocolMassModificationActionPermissions(
				sessionUser,
				protocolMassOperationEO,
				protocolMassOperationEO.getProtocolBaseCondition());

		BCiProtocolMassOperationModificationResultOTO protocolMassOperationModificationResultOTO =
				protocolMassOperationTOHelper.fillProtocolMassOperationModificationResultOTO(
						new BCcgdProtocolMassOperationModificationResultOTO(),
						protocolMassModificationDetailOTO,
						protocolMassOperationActionPermissionsOTO);
		return protocolMassOperationModificationResultOTO;
	}

	private BCiProtocolMassOperationActionPermissionsOTO resolveProtocolMassModificationActionPermissions(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCnPermissionLevel protocolMassOperationDeletionPermissionLevel;
		BCnPermissionLevel protocolMassOperationAsReadyForExecutionMarkingPermissionLevel;
		BCnPermissionLevel protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel;
		BCnPermissionLevel protocolMassOperationRejectionPermissionLevel;
		BCnPermissionLevel protocolMassOperationExecutionPermissionLevel;

		BCnPermissionLevel scheduledProtocolMassOperationExecutionCancelingPermissionLevel;
		BCnPermissionLevel protocolMassModificationInternalCommentViewingPermissionLevel;
		BCnPermissionLevel protocolModificationDescriptorSelectionModificationPermissionLevel;
		BCnPermissionLevel protocolModificationDescriptorsCreationPermissionLevel;
		BCnPermissionLevel protocolModificationDescriptorsDeletionPermissionLevel;
		BCnPermissionLevel protocolMassModificationCarModelListViewingPermissionLevel;
		BCnPermissionLevel protocolModificationDescriptorCarModelListViewingPermissionLevel;
		if (aProtocolMassOperationEO == null) {
			protocolMassOperationDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassOperationAsReadyForExecutionMarkingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassOperationRejectionPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassOperationExecutionPermissionLevel = BCnPermissionLevel.HIDDEN;

			scheduledProtocolMassOperationExecutionCancelingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassModificationInternalCommentViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolModificationDescriptorSelectionModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolModificationDescriptorsCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolModificationDescriptorsDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassModificationCarModelListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolModificationDescriptorCarModelListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			protocolMassOperationDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationDeletionPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolMassOperationAsReadyForExecutionMarkingPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId(), true);
			protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolMassOperationExecutionPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationExecutionPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolMassOperationRejectionPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationRejectingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			scheduledProtocolMassOperationExecutionCancelingPermissionLevel = protocolSecurityResolver.resolveScheduledProtocolMassOperationExecutionCancellingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolMassModificationInternalCommentViewingPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationInternalCommentViewingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolModificationDescriptorSelectionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorSelectionModification(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolModificationDescriptorsCreationPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorsCreationPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolModificationDescriptorsDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorsDeletionPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolMassModificationCarModelListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCarModelListViewingPermissionLevel(
					aSessionUser,
					aProtocolMassOperationEO.getProtocolMassOperationId());
			protocolModificationDescriptorCarModelListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorCarModelListViewingPermissionLevel(
					aSessionUser,
					null,
					aProtocolMassOperationEO.getProtocolMassOperationId());
		}

		BCnPermissionLevel protocolMassCreationDataImportPermissionLevel;
		BCnPermissionLevel protocolMassOperationListViewingPermissionLevel;
		BCnPermissionLevel protocolMassCreationDataImportTemplateGenerationPermissionLevel;
		if (aProtocolBaseConditionEO == null) {
			protocolMassCreationDataImportPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassOperationListViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			protocolMassCreationDataImportTemplateGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;

		}
		else {
			protocolMassCreationDataImportPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationDataImportPermissionLevel(
					aSessionUser,
					aProtocolBaseConditionEO.getProtocolBaseConditionId());
			protocolMassOperationListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolMassOperationListViewingPermissionLevel(
					aSessionUser,
					aProtocolBaseConditionEO.getProtocolBaseConditionId());
			protocolMassCreationDataImportTemplateGenerationPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationDataImportTemplateGenerationPermissionLevel(
					aSessionUser,
					aProtocolBaseConditionEO.getProtocolBaseConditionId());
		}

		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = protocolMassOperationTOHelper.fillProtocolMassOperationActionPermissionsOTO(
				new BCcgdProtocolMassOperationActionPermissionsOTO(),
				protocolMassOperationDeletionPermissionLevel,
				protocolMassOperationAsReadyForExecutionMarkingPermissionLevel,
				protocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel,
				protocolMassOperationRejectionPermissionLevel,
				protocolMassOperationExecutionPermissionLevel,
				protocolMassCreationDataImportPermissionLevel,
				protocolMassCreationDataImportTemplateGenerationPermissionLevel,
				protocolMassOperationListViewingPermissionLevel,
				scheduledProtocolMassOperationExecutionCancelingPermissionLevel,
				protocolMassModificationInternalCommentViewingPermissionLevel,
				protocolModificationDescriptorSelectionModificationPermissionLevel,
				protocolModificationDescriptorsCreationPermissionLevel,
				protocolModificationDescriptorsDeletionPermissionLevel,
				protocolMassModificationCarModelListViewingPermissionLevel,
				protocolModificationDescriptorCarModelListViewingPermissionLevel);
		return protocolMassOperationActionPermissionsOTO;
	}

	private void validateProtocolMassModificationOperationType(
			BCiProtocolMassOperationITO aProtocolMassModificationITO,
			BCnProtocolMassOperationType aOperationType) {

		boolean expectedProtocolUpdateDataNotNull = BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(aOperationType);
		if ((aProtocolMassModificationITO.getProtocolUpdateData() == null) == expectedProtocolUpdateDataNotNull) {
			throw new IllegalArgumentException("ProtocolUpdateData is" + (expectedProtocolUpdateDataNotNull ? "" : "not")
					+ " null and the BCnProtocolMassOperationType is [" + aOperationType + "]!");
		}
		boolean expectedAddLeasersDataNotNull = BCnProtocolMassOperationType.ADD_LEASERS.equals(aOperationType);
		if ((aProtocolMassModificationITO.getAddLeasersData() == null) == expectedAddLeasersDataNotNull) {
			throw new IllegalArgumentException("AddLeasersData is" + (expectedAddLeasersDataNotNull ? "" : "not")
					+ " null and the BCnProtocolMassOperationType is [" + aOperationType + "]!");
		}
		boolean expectedProtocolValidityUpdateDataNotNull = BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(aOperationType);
		if ((aProtocolMassModificationITO.getProtocolValidityUpdateData() == null) == expectedProtocolValidityUpdateDataNotNull) {
			throw new IllegalArgumentException("ProtocolValidityUpdateData is" + (expectedProtocolValidityUpdateDataNotNull ? "" : "not")
					+ " null and the BCnProtocolMassOperationType is [" + aOperationType + "]!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassOperationProcessInfoOTO getProtocolMassOperationProcessInfo(BCcDataId aProtocolMassOperationId) {

		/* HPTASK simon.kohout 05.06.2024 11:07 implement test */

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.findProtocolMassOperation(aProtocolMassOperationId);
		if (protocolMassOperationEO == null) {
			return protocolMassOperationTOHelper.fillProtocolMassOperationProcessInfoOTO(
					new BCcgdProtocolMassOperationProcessInfoOTO(),
					null);
		}

		BCnPermissionLevel permissionLevel;
		if (BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(protocolMassOperationEO.getOperationType())) {
			permissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListViewingPermissionLevel(
					sessionUser,
					aProtocolMassOperationId,
					protocolMassOperationEO.getProtocolBaseCondition().getProtocolBaseConditionId());
		}
		else {
			permissionLevel = protocolSecurityResolver.resolveProtocolMassOperationViewingPermissionLevel(
					sessionUser,
					aProtocolMassOperationId);
		}
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cannot see mass operation process info");
		}

		BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = protocolCoreService.resolveProtocolMassOperationProcessInfo(
				aProtocolMassOperationId);
		BCigdProtocolMassOperationProcessInfoOTO protocolMassOperationProcessInfoOTO = protocolMassOperationTOHelper.fillProtocolMassOperationProcessInfoOTO(
				new BCcgdProtocolMassOperationProcessInfoOTO(),
				protocolMassOperationProcessInfo);
		return protocolMassOperationProcessInfoOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void deleteProtocolMassOperation(BCcDataId aProtocolMassOperationId, Long aChangeTimestamp) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);
		protocolCoreService.deleteProtocolMassOperationPendingTransactions(aProtocolMassOperationId);

		protocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);
		protocolDAO.deleteProtocolMassOperation(protocolMassOperationEO);
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void calculateProtocolMassCreationDataConsistencyState(
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolCreationDescriptorIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		executeProtocolMassOperationCallback(() -> {

			BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel(
					sessionUser,
					aProtocolMassOperationId);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("User cannot calculate data consistency");
			}

			BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
			BCiProtocolMassCreationStrategy protocolMassCreationStrategy = resolveProtocolMassCreationStrategy(protocolMassOperationEO);

			List<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorList = protocolDAO.getProtocolCreationDescriptorList(
					aProtocolMassOperationId,
					null,
					null,
					aProtocolCreationDescriptorIdList,
					LockMode.PESSIMISTIC_WRITE);

			boolean areProtocolMassCreationDescriptorsOutdated = resolveAreProtocolMassCreationDescriptorsOutdated(protocolCreationDescriptorList);
			if (!areProtocolMassCreationDescriptorsOutdated) {
				return;
			}

			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
			protocolMassCreationStrategy.recalculateMassOperationDescriptors(
					sessionUser,
					modificationContext,
					protocolCreationDescriptorList);

		}, null);

	}

	private boolean resolveAreProtocolMassCreationDescriptorsOutdated(List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {

		boolean outdatedDescriptorExists = aProtocolCreationDescriptorList.stream().anyMatch(e -> {
			BCcProtocolMassOperationEO protocolMassOperationEO = e.getProtocolMassOperation();
			if (!protocolMassOperationEO.getOperationState().isOpen()) {
				return false;
			}

			if (BCnProtocolOperationDataConsistencyState.UNKNOWN.equals(e.getDataConsistencyState())) {
				return true;
			}

			BCcCustomerEO customerEO = e.getCustomer();
			if (customerEO != null) {
				if (customerEO.getChangeDate() != null && (e.getCustomerChangeDate() == null
						|| customerEO.getChangeDate().compareTo(e.getCustomerChangeDate()) > 0)) {
					return true;
				}
			}

			if (protocolMassOperationEO.getDefinitionChangeDate() != null && (e.getProtocolMassOperationDefinitionChangeDate() == null
					|| protocolMassOperationEO.getDefinitionChangeDate().compareTo(e.getProtocolMassOperationDefinitionChangeDate()) > 0)) {
				return true;
			}

			return false;
		});

		return outdatedDescriptorExists;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void executeProtocolMassCreation(
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolCreationDescriptorIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		executeProtocolMassOperationCallback(
				() -> {

					BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolMassCreationExecutionPermissionLevel(
							sessionUser,
							aProtocolMassOperationId);
					if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
						throw new AccessDeniedException("User cannot execute operation creation");
					}

					BCiDaoManager daoManager = getDaoManager();
					BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

					BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
							aProtocolMassOperationId,
							LockMode.NONE);

					BCiProtocolMassCreationStrategy protocolMassCreationStrategy = resolveProtocolMassCreationStrategy(protocolMassOperationEO);

					List<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorList = protocolDAO.getProtocolCreationDescriptorList(
							null,
							null,
							null,
							aProtocolCreationDescriptorIdList, LockMode.PESSIMISTIC_WRITE);

					BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
					boolean dataChanged = protocolMassCreationStrategy.recalculateMassOperationDescriptors(
							sessionUser,
							modificationContext,
							protocolCreationDescriptorList);
					if (dataChanged) {
						throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_MSG_INCONSISTENTDATA));
					}

					protocolMassCreationStrategy.executeProtocolCreation(
							sessionUser,
							modificationContext,
							protocolCreationDescriptorList);
					updateProtocolMassCreationExecutionState(aProtocolCreationDescriptorIdList, BCnProtocolOperationExecutionState.DONE, null);

				},
				(Throwable aException) -> updateProtocolMassCreationExecutionState(
						aProtocolCreationDescriptorIdList,
						BCnProtocolOperationExecutionState.ERROR,
						LockMode.PESSIMISTIC_WRITE));
	}

	private void executeProtocolMassOperationCallback(BCiProcedure aOperationExecutor, Consumer<Throwable> aErrorHandler) {

		Throwable exception = null;
		try {
			getTransactionalOptimisticConcurrencyMediator().execute(
					aOperationExecutor,
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Protocol mass operation execution");

		}
		catch (Throwable aException) {
			exception = aException;
			if (aErrorHandler != null) {
				getTransactionalOptimisticConcurrencyMediator().execute(
						() -> aErrorHandler.accept(aException),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Protocol mass operation execution error");
			}
		}

		if (exception != null) {
			if (exception instanceof RuntimeException) {
				throw (RuntimeException) exception;
			}
			else {
				throw new IllegalStateException("Protocol operation execution failed!", exception);
			}
		}
	}

	private void updateProtocolMassCreationExecutionState(
			List<BCcDataId> aProtocolCreationDescriptorIdList,
			BCnProtocolOperationExecutionState aExecutionState,
			LockMode aLockMode) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorList = protocolDAO.getProtocolCreationDescriptorList(
				null,
				null,
				null,
				aProtocolCreationDescriptorIdList, aLockMode);
		protocolCreationDescriptorList.forEach(e -> {
			if (BCnProtocolOperationExecutionState.IN_PROCESS.equals(e.getExecutionState())) {
				e.setExecutionState(aExecutionState);
			}

		});
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.REJECT_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void rejectProtocolMassOperation(BCcDataId aProtocolMassOperationId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);
		protocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);

		modifyProtocolMassOperationState(sessionUser, modificationContext, protocolMassOperationEO, BCnProtocolMassOperationState.CANCELLED);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiModificationResultOTO markProtocolMassOperationAsReadyForExecution(BCcDataId aProtocolMassOperationId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The operation is not allowed for the user!");
		}

		permissionLevel = protocolSecurityResolver.resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_READYFOREXECUTIONMARKINGISNOTA),
					BCnMessageType.ERROR);
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
		protocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);

		BCiProtocolMassModificationStrategy protocolMassModificationStrategy = resolveProtocolMassModificationStrategy(protocolMassOperationEO);
		BCiMessageOTO messageOTO = protocolMassModificationStrategy.validateProtocolMassOperationForExecution(protocolMassOperationEO);

		if (messageOTO == null) {
			modifyProtocolMassOperationState(
					sessionUser,
					modificationContext,
					protocolMassOperationEO,
					BCnProtocolMassOperationState.READY_FOR_EXECUTION);
		}

		BCiModificationResultOTO modificationResultOTO = protocolMassOperationTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				messageOTO == null,
				messageOTO);

		return modificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UNMARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiModificationResultOTO unmarkProtocolMassOperationAsReadyForExecution(
			BCcDataId aProtocolMassOperationId,
			Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
		protocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);

		modifyProtocolMassOperationState(sessionUser, modificationContext, protocolMassOperationEO, BCnProtocolMassOperationState.IN_PROCESS);

		BCiModificationResultOTO modificationResultOTO = protocolMassOperationTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);

		return modificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassOperationExecutionDataOTO getProtocolMassOperationExecutionData(BCcDataId aProtocolMassOperationId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		BCiProtocolMassOperationStrategy protocolMassOperationStrategy = resolveProtocolMassOperationStrategy(protocolMassOperationEO);
		List<BCnProtocolMassOperationExecutionMode> availableExecutionModeList = protocolMassOperationStrategy.resolveAvailableExecutionModeList(
				protocolMassOperationEO);

		BCiProtocolMassOperationExecutionDataOTO protocolMassOperationExecutionDataOTO = protocolMassOperationTOHelper.fillProtocolMassOperationExecutionDataOTO(
				new BCcgdProtocolMassOperationExecutionDataOTO(),
				protocolMassOperationEO,
				availableExecutionModeList.isEmpty() ? null : availableExecutionModeList.get(0),
				availableExecutionModeList);

		return protocolMassOperationExecutionDataOTO;
	}

	private BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCnProtocolMassOperationExecutionMode aExecutionMode,
			Long aChangeTimestamp,
			List<String> aConfirmedMessageCodeList) {

		aProtocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);

		BCiProtocolMassOperationStrategy protocolMassOperationStrategy = resolveProtocolMassOperationStrategy(aProtocolMassOperationEO);

		//validation execution mode
		List<BCnProtocolMassOperationExecutionMode> protocolMassOperationExecutionModeList = protocolMassOperationStrategy.resolveAvailableExecutionModeList(
				aProtocolMassOperationEO);
		if (!protocolMassOperationExecutionModeList.contains(aExecutionMode)) {
			throw new IllegalArgumentException("The protocol mass operation execution mode is not allowed [" + aExecutionMode + "]!");
		}

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = protocolMassOperationStrategy.resolveProtocolMassOperationExecutionResult(
				aProtocolMassOperationEO,
				aExecutionMode,
				aConfirmedMessageCodeList);

		if (protocolMassOperationExecutionResultOTO.isSuccess()) {
			if (BCnProtocolMassOperationExecutionMode.DELAYED.equals(aExecutionMode)) {
				BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
				modifyProtocolMassOperationState(
						aSessionUser,
						modificationContext,
						aProtocolMassOperationEO,
						BCnProtocolMassOperationState.SCHEDULED_EXECUTION);
			}
			else if (BCnProtocolMassOperationExecutionMode.IMMEDIATE.equals(aExecutionMode)) {
				executeProtocolMassOperation(aSessionUser, aProtocolMassOperationEO);
			}
			else {
				throw new IllegalStateException("Unsupported protocol mass operation execution mode [" + aExecutionMode + "]!");
			}
		}

		return protocolMassOperationExecutionResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_PROTOCOL_MASS_OPERATION, paramName = "aProtocolMassOperationExecutionITO.protocolMassOperationId")
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, useAuthorizationParameter = true)
	public BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			BCiProtocolMassOperationExecutionITO aProtocolMassOperationExecutionITO,
			List<String> aConfirmedMessageCodeList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO =
				protocolDAO.getProtocolMassOperation(aProtocolMassOperationExecutionITO.getProtocolMassOperationId(), LockMode.PESSIMISTIC_WRITE);

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = executeProtocolMassOperation(
				getSessionUser(),
				protocolMassOperationEO,
				aProtocolMassOperationExecutionITO.getExecutionMode(),
				aProtocolMassOperationExecutionITO.getChangeTimestamp(),
				aConfirmedMessageCodeList);

		return protocolMassOperationExecutionResultOTO;
	}

	private void executeProtocolMassOperation(BCiSessionUser aSessionUser, BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		modifyProtocolMassOperationState(
				aSessionUser,
				modificationContext,
				aProtocolMassOperationEO,
				BCnProtocolMassOperationState.IN_EXECUTION);

		BCnProtocolMassOperationType operationType = aProtocolMassOperationEO.getOperationType();
		if (BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(operationType)
				|| BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {
			scheduleProtocolMassCreationExecutionTasks(aSessionUser, aProtocolMassOperationEO);
		}
		else {
			scheduleProtocolMassModificationExecutionTasks(aSessionUser, aProtocolMassOperationEO);
		}
	}

	private void scheduleProtocolMassCreationExecutionTasks(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCiProtocolMassCreationStrategy protocolMassCreationStrategy = resolveProtocolMassCreationStrategy(aProtocolMassOperationEO);

		BCcDataId protocolMassOperationId = aProtocolMassOperationEO.getProtocolMassOperationId();
		Collection<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorCollection = aProtocolMassOperationEO.getProtocolCreationDescriptorCollection();
		Map<BCiProtocolMassCreationStrategy.BCiProtocolMassCreationContext, List<BCcDataId>> protocolCreationDescriptorMap = protocolCreationDescriptorCollection.stream()
				.map(e -> Pair.of(protocolMassCreationStrategy.resolveProtocolMassCreationContext(e), e))
				.filter(e -> e.getKey().isValid())
				.peek(e -> e.getValue().setExecutionState(BCnProtocolOperationExecutionState.IN_PROCESS))
				.collect(Collectors.groupingBy(
						Pair::getKey,
						Collectors.mapping(
								e -> e.getValue().getProtocolCreationDescriptorId(),
								Collectors.toList())));

		protocolCreationDescriptorMap.forEach((key, value) -> getTaskManager().scheduleTask(
				aSessionUser,
				protocolMassCreationExecutionTaskDetail,
				new BCcProtocolMassCreationExecutionTaskParameter(
						protocolMassOperationId,
						value)));
	}

	private void scheduleProtocolMassModificationExecutionTasks(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		Collection<BCcProtocolModificationDescriptorEO> protocolModificationDescriptorCollection = aProtocolMassOperationEO.getProtocolModificationDescriptorCollection();
		for (BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO : protocolModificationDescriptorCollection) {
			protocolModificationDescriptorEO.setExecutionResult(null);

			if (BCnProtocolOperationDataConsistencyState.ERROR.equals(protocolModificationDescriptorEO.getDataConsistencyState())) {
				protocolModificationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.NONE);
				continue;
			}

			protocolModificationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.IN_PROCESS);
			getTaskManager().scheduleTask(
					aSessionUser,
					protocolMassModificationExecutionTaskDetail,
					new BCcProtocolMassModificationExecutionTaskParameter(protocolModificationDescriptorEO.getProtocolModificationDescriptorId()));
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_PROTOCOL_MASS_OPERATIONS)
	public void executeProtocolMassOperations() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, null, true, null, false);

		Set<BCcDataId> marketIdSet = marketList.stream().map(BCcMarketEO::getMarketId).collect(Collectors.toSet());

		getParallelStreamProvider().executeParallelOperations(
				marketIdSet,
				aMarketId ->
						BCsConcurrencyUtils.processedPagedBatch(
								(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolMassOperationIdList(
										aMarketId,
										List.of(BCnProtocolMassOperationState.SCHEDULED_EXECUTION),
										null,
										aLastId,
										aRecordCount),
								aProtocolMassOperationIdList -> {
									for (BCcDataId protocolMassOperationId : aProtocolMassOperationIdList) {

										BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
												protocolMassOperationId,
												LockMode.PESSIMISTIC_WRITE);

										BCiSessionUser executionSessionUser = protocolMassOperationEO.getScheduledBy() != null
												? sessionCoreService.createSessionUser(protocolMassOperationEO.getScheduledBy().getUserSessionId())
												: sessionUser;
										executeProtocolMassOperation(executionSessionUser, protocolMassOperationEO);
									}
								},
								100,
								1,
								getTransactionalConcurrencyMediator(),
								BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND),
				null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CANCEL_SCHEDULED_PROTOCOL_MASS_OPERATION_EXECUTION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiModificationResultOTO cancelScheduledProtocolMassOperationExecution(BCcDataId aProtocolMassOperationId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
		protocolMassOperationEO.setChangeTimestamp(aChangeTimestamp);

		modifyProtocolMassOperationState(
				sessionUser,
				modificationContext,
				protocolMassOperationEO,
				BCnProtocolMassOperationState.READY_FOR_EXECUTION);

		BCiModificationResultOTO cancelScheduledProtocolMassOperationExecutionResultOTO = protocolMassOperationTOHelper.fillModificationResultOTO(
				new BCcgdModificationResultOTO(),
				true,
				null);

		return cancelScheduledProtocolMassOperationExecutionResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			BCcDataId aProtocolMassOperationId,
			Long aChangeTimestamp,
			boolean aForceExecution) {
		BCiProtocolMassOperationExecutionResultOTO modificationResultOTO = executeProtocolMassOperation(
				getSessionUser(),
				aProtocolMassOperationId,
				aChangeTimestamp,
				aForceExecution);
		return modificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXECUTE_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getProtocolMassOperationExecutionAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			Long aChangeTimestamp,
			boolean aForceExecution) {
		BCiSessionUser sessionUser = getSessionUser();
		String processId = getTransactionalAsyncProcessExecutor().<BCiProtocolMassOperationExecutionResultOTO>createAsyncProcessTask(
				(aProcessTask) -> {
					BCiProtocolMassOperationExecutionResultOTO modificationResultOTO = executeProtocolMassOperation(
							sessionUser,
							aProtocolMassOperationId,
							aChangeTimestamp,
							aForceExecution
					);
					aProcessTask.setData(modificationResultOTO);
				});

		return processId;
	}

	private BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			Long aChangeTimestamp,
			boolean aForceExecution) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO =
				protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.PESSIMISTIC_WRITE);

		BCiProtocolMassOperationStrategy protocolMassOperationStrategy = resolveProtocolMassOperationStrategy(protocolMassOperationEO);
		String forceExecutionMessageCode = protocolMassOperationStrategy.getForceExecutionMessageCode();

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = executeProtocolMassOperation(
				aSessionUser,
				protocolMassOperationEO,
				BCnProtocolMassOperationExecutionMode.IMMEDIATE,
				aChangeTimestamp,
				aForceExecution && forceExecutionMessageCode != null ? List.of(forceExecutionMessageCode) : null);

		if (protocolMassOperationExecutionResultOTO.isSuccess()) {
			return protocolMassOperationExecutionResultOTO;
		}

		List<BCiSkippableMessageOTO> skippableMessageList = protocolMassOperationExecutionResultOTO.getSkippableMessageList();
		if (skippableMessageList == null || skippableMessageList.size() != 1) {
			throw new IllegalStateException("Exactly one skippable message is expected!");
		}

		BCiSkippableMessageOTO skippableMessageOTO = skippableMessageList.get(0);
		if (!BCsObjectUtils.objectsEqual(skippableMessageOTO.getMessageCode(), forceExecutionMessageCode)) {
			throw new IllegalArgumentException("Invalid message code!");
		}

		return protocolMassOperationTOHelper.fillProtocolMassOperationExecutionResultOTO(
				new BCcgdProtocolMassOperationExecutionResultOTO(),
				false,
				true,
				protocolMassOperationTOHelper.fillMessageOTO(
						new BCcgdMessageOTO(),
						skippableMessageOTO.getMessageType(),
						skippableMessageOTO.getText()),
				null);
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void executeProtocolMassModification(BCcDataId aProtocolModificationDescriptorId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		executeProtocolMassOperationCallback(
				() -> {

					BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
							aProtocolModificationDescriptorId, LockMode.PESSIMISTIC_WRITE);

					BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolMassModificationExecutionPermissionLevel(
							sessionUser,
							protocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());

					if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
						throw new AccessDeniedException("User cannot execute operation creation");
					}

					if (!BCnProtocolOperationExecutionState.IN_PROCESS.equals(protocolModificationDescriptorEO.getExecutionState())) {
						return;
					}

					BCnProtocolOperationDataConsistencyState dataConsistencyState = protocolModificationDescriptorEO.getDataConsistencyState();
					if (BCnProtocolOperationDataConsistencyState.ERROR.equals(dataConsistencyState)) {
						throw new IllegalStateException("Illegal data consistency state!");
					}

					BCcProtocolEO protocolEO = protocolDAO.getProtocol(
							protocolModificationDescriptorEO.getProtocol().getProtocolId(),
							LockMode.PESSIMISTIC_WRITE);
					validateOptimisticLocking(protocolEO, protocolModificationDescriptorEO.getProtocolChangeDate().getTime());

					BCcProtocolMassOperationEO protocolMassOperationEO = protocolModificationDescriptorEO.getProtocolMassOperation();
					BCiProtocolMassModificationStrategy protocolMassModificationStrategy = resolveProtocolMassModificationStrategy(
							protocolMassOperationEO);

					boolean inconsistentData = resolveIsProtocolMassModificationDescriptorOutdated(protocolModificationDescriptorEO)
							|| protocolMassModificationStrategy.updateProtocolMassModificationDataConsistencyState(protocolModificationDescriptorEO);
					if (inconsistentData) {
						throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_MSG_INCONSISTENTDATA));
					}

					BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
					protocolMassModificationStrategy.executeProtocolModification(
							sessionUser,
							modificationContext,
							protocolModificationDescriptorEO);

					protocolModificationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.DONE);
					protocolModificationDescriptorEO.setExecutionResult(null);
				},
				(Throwable aException) -> {
					BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
							aProtocolModificationDescriptorId,
							LockMode.PESSIMISTIC_WRITE);

					String exceptionMessage = aException != null ? ExceptionUtils.getStackTrace(aException) : null;

					protocolModificationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.ERROR);
					protocolModificationDescriptorEO.setExecutionResult(exceptionMessage);
				});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.UPDATE_PROTOCOL_MASS_OPERATIONS)
	public void updateProtocolMassOperations() {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, null, true, null, false);
		Set<BCcDataId> marketIdSet = marketList.stream().map(BCcMarketEO::getMarketId).collect(Collectors.toSet());

		getParallelStreamProvider().executeParallelOperations(
				marketIdSet,
				aMarketId -> {
					/* Update execution status */
					BCsConcurrencyUtils.processedPagedBatch(
							(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolMassOperationIdList(
									aMarketId,
									List.of(BCnProtocolMassOperationState.IN_EXECUTION),
									null,
									aLastId,
									aRecordCount),
							aProtocolMassOperationIdList -> {
								for (BCcDataId protocolMassOperationId : aProtocolMassOperationIdList) {
									protocolCoreService.updateProtocolMassOperationState(protocolMassOperationId);
								}
							},
							100,
							10,
							getTransactionalConcurrencyMediator(),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

					List<BCcDataId> protocolMassOperationIdList = getTransactionalConcurrencyMediator().execute(
							() -> protocolDAO.getProtocolMassOperationIdList(
									aMarketId,
									List.of(BCnProtocolMassOperationState.IN_PROCESS, BCnProtocolMassOperationState.READY_FOR_EXECUTION),
									true,
									null,
									null),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
							"Get protocol mass operation data");

					for (BCcDataId protocolMassOperationId : protocolMassOperationIdList) {
						BCsConcurrencyUtils.processedPagedBatch(
								(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolModificationDescriptorIdList(
										protocolMassOperationId,
										true,
										aLastId,
										aRecordCount),
								aProtocolModificationDescriptorIdList -> scheduleProtocolMassModificationDataConsistencyTask(
										sessionUser,
										protocolMassOperationId,
										aProtocolModificationDescriptorIdList),
								PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE * 2,
								PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE,
								getTransactionalConcurrencyMediator(),
								BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
					}
				},
				null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_OPERATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolOperationDescriptorBrowseViewOTO getProtocolOperationDescriptorBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		List<BCiProtocolOperationDescriptorItemOTO> protocolOperationDescriptorItemList = protocolDAO.getProtocolOperationDescriptorItemList(
				aProtocolMassOperationId,
				aDataFilter);
		Long protocolOperationDescriptorItemCount = protocolDAO.getProtocolOperationDescriptorItemCount(aProtocolMassOperationId, aDataFilter);

		BCnPermissionLevel protocolOperationDescriptorListExportPermissionLevel = protocolSecurityResolver.resolveProtocolOperationDescriptorListExportPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);

		BCiProtocolOperationDescriptorBrowseViewOTO protocolOperationDescriptorBrowseViewOTO = protocolMassOperationTOHelper.fillProtocolOperationDescriptorBrowseViewOTO(
				new BCcgdProtocolOperationDescriptorBrowseViewOTO(),
				protocolMassOperationEO,
				protocolOperationDescriptorItemList,
				protocolOperationDescriptorItemCount,
				protocolOperationDescriptorListExportPermissionLevel);

		return protocolOperationDescriptorBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_OPERATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolOperationDescriptorGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCnProtocolOperationDescriptorGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_OPERATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getProtocolOperationDescriptorBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolOperationDescriptorBrowseExport(
				aProtocolMassOperationId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolOperationDescriptorBrowseExport(
			BCcDataId aProtocolMassOperationId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolOperationDescriptorItemList(
						aProtocolMassOperationId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	/* HPTASK dagmar.kalabova 04.06.2024 12:39 create valid permission */
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMessageOTO> getProtocolOperationMessageList(BCcDataId aProtocolCreationDescriptorId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = protocolDAO.getProtocolCreationDescriptor(
				aProtocolCreationDescriptorId,
				LockMode.NONE);
		List<BCiMessageOTO> protocolOperationDescriptorMessageList = resolveProtocolOperationDescriptionMessageList(protocolCreationDescriptorEO.getProtocolOperationDescriptorMessageCollection());
		return protocolOperationDescriptorMessageList;
	}

	private List<BCiMessageOTO> resolveProtocolOperationDescriptionMessageList(Collection<BCcProtocolOperationDescriptorMessageEO> aProtocolOperationDescriptorMessageCollection) {
		List<BCiMessageOTO> protocolOperationDescriptorMessageList = aProtocolOperationDescriptorMessageCollection.stream()
				.sorted(Comparator.comparing(BCcProtocolOperationDescriptorMessageEO::getSortOrder))
				.map(aProtocolOperationDescriptorMessageEO -> {
					Object[] parameters = aProtocolOperationDescriptorMessageEO.getProtocolOperationDescriptorMessageParameterCollection().stream()
							.sorted(Comparator.comparing(BCcProtocolOperationDescriptorMessageParameterEO::getSortOrder))
							.map(aProtocolOperationDescriptorMessageParameterEO -> BCsCommonUtils.coalesce(
									aProtocolOperationDescriptorMessageParameterEO.getStringValue(),
									aProtocolOperationDescriptorMessageParameterEO.getIntegerValue(),
									aProtocolOperationDescriptorMessageParameterEO.getDateValue()))
							.filter(Objects::nonNull)
							.toArray(Object[]::new);

					String text;
					if (parameters.length > 0) {
						text = BCsLocalizator.getText(aProtocolOperationDescriptorMessageEO.getResourceKey(), parameters);
					}
					else {
						text = BCsLocalizator.getText(aProtocolOperationDescriptorMessageEO.getResourceKey());
					}

					BCiMessageOTO protocolOperationDescriptorMessageItemOTO = protocolMassOperationTOHelper.fillMessageOTO(
							new BCcgdMessageOTO(),
							aProtocolOperationDescriptorMessageEO.getMessageType(),
							text);
					return protocolOperationDescriptorMessageItemOTO;
				})
				.collect(Collectors.toList());
		return protocolOperationDescriptorMessageList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.GENERATE_PROTOCOL_MASS_CREATION_DATA_IMPORT_TEMPLATE, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getProtocolMassCreationDataImportTemplateAsyncProcess(BCcDataId aProtocolBaseConditionId) {
		String pId = this.getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolMassCreationDataImportTemplate(
				aProtocolBaseConditionId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolMassCreationDataImportTemplate(
			BCcDataId aProtocolBaseConditionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				protocolMassOperationImportReportService,
				aProcessTask,
				() -> resolveProtocolMassCreationImportReportDataOTO(aProtocolBaseConditionId));
		return docId;
	}

	private BCiProtocolMassCreationImportReportDataOTO resolveProtocolMassCreationImportReportDataOTO(
			BCcDataId aProtocolBaseConditionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		boolean isProtocolAccountingFieldsSupported = resolveIsProtocolAccountingFieldsSupported(protocolBaseConditionEO.getMarketMandant().getMandant().getMandant());

		Date currentDate = normalizeValidSince(BCsDateTimeUtils.createCurrentDate());

		Date defaultProtocolValidSince = currentDate.compareTo(protocolBaseConditionEO.getValidSince()) < 0
				? protocolBaseConditionEO.getValidSince()
				: normalizeValidSince(currentDate, 1);
		Date defaultProtocolValidUntil = protocolBaseConditionEO.getValidUntil();

		BCiProtocolMassCreationImportReportDataOTO reportDataOTO = protocolMassOperationTOHelper.fillProtocolMassCreationImportReportDataOTO(
				new BCcgdProtocolMassCreationImportReportDataOTO(),
				protocolBaseConditionEO,
				isProtocolAccountingFieldsSupported,
				protocolTOResolver.resolveAvailableProtocolDealerAccessTypeList(protocolBaseConditionEO, null),
				defaultProtocolValidSince,
				defaultProtocolValidUntil);

		return reportDataOTO;
	}

	private boolean resolveIsProtocolAccountingFieldsSupported(BCnMandant aMandant) {
		BCnMandantType mandantType = aMandant.getMandantType();
		return BCnMandantType.FCA.equals(mandantType);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.IMPORT_PROTOCOL_MASS_CREATION_DATA, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public String getImportProtocolMassCreationDataAsyncProcess(BCcDataId aProtocolBaseConditionId, BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDataId protocolMassOperationId = getTransactionalConcurrencyMediator().execute(() -> {

			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
					aProtocolBaseConditionId,
					LockMode.PESSIMISTIC_WRITE);
			BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			BCcProtocolMassOperationEO protocolMassOperationEO = new BCcProtocolMassOperationEO();
			protocolMassOperationEO.setMarket(null);
			protocolMassOperationEO.setProtocolBaseCondition(protocolBaseConditionEO);
			protocolMassOperationEO.setOperationName(protocolBaseConditionEO.getProtocolBaseConditionName());
			protocolMassOperationEO.setOperationType(BCnProtocolMassOperationType.PROTOCOL_CREATION);

			modifyProtocolMassOperationState(
					sessionUser,
					modificationContext,
					protocolMassOperationEO,
					BCnProtocolMassOperationState.INITIALIZATION);

			protocolMassOperationEO.setDocument(documentEO);
			protocolMassOperationEO.setCreatedBy(modificationContext.getModificationUser());
			protocolMassOperationEO.setCreatedAt(modificationContext.getModificationDate());
			protocolMassOperationEO.setExecutedBy(null);
			protocolMassOperationEO.setExecutedBy(null);

			protocolDAO.insertProtocolMassOperation(protocolMassOperationEO);
			return protocolMassOperationEO.getProtocolMassOperationId();

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Mass operation initializing");

		return getAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> executeProtocolMassOperationCallback(
				() -> {

					BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
							protocolMassOperationId,
							LockMode.PESSIMISTIC_WRITE);
					protocolMassOperationEO.setOperationState(BCnProtocolMassOperationState.IN_PROCESS);
					importProtocolMassCreationData(sessionUser, protocolMassOperationEO, aProcessTask);
				},
				(Throwable aException) -> {
					BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
							protocolMassOperationId,
							LockMode.PESSIMISTIC_WRITE);
					protocolDAO.deleteProtocolMassOperation(protocolMassOperationEO);
				}));
	}

	private void importProtocolMassCreationData(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcDocumentEO documentEO = aProtocolMassOperationEO.getDocument();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolMassOperationEO.getProtocolBaseCondition();

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);

		BCiProtocolMassCreationImportDataITO protocolMassCreationImportDataITO = protocolMassOperationImportParser.parse(is);
		if (!BCsObjectUtils.objectsEqual(
				protocolMassCreationImportDataITO.getProtocolBaseConditionId(),
				protocolBaseConditionEO.getProtocolBaseConditionId())) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_PARSER_INVALIDFILECONTEXT),
					BCnMessageType.ERROR);
		}
		List<BCiProtocolCreationImportItemITO> importItemList = protocolMassCreationImportDataITO.getImportItemList();
		if (importItemList.isEmpty()) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(
				protocolMassCreationImportDataITO.getProtocolBaseConditionId(),
				protocolBaseConditionEO.getProtocolBaseConditionId())) {
			throw new IllegalArgumentException("Invalid document! Inconsistent base condition definition!");
		}

		BCcProgressHolder progressHolder = null;
		if (aProcessTask != null) {
			progressHolder = new BCcProgressHolder(aProcessTask, protocolMassCreationImportDataITO.getImportItemList().size());
		}

		BCiProtocolMassCreationStrategy protocolMassCreationStrategy = resolveProtocolMassCreationStrategy(aProtocolMassOperationEO);

		Map<BCiProtocolMassCreationStrategy.BCiProtocolMassCreationContext, List<BCcDataId>> protocolCreationDescriptorMap = new HashMap<>();
		for (BCiProtocolCreationImportItemITO protocolCreationImportItemITO : protocolMassCreationImportDataITO.getImportItemList()) {

			String customerNationalIdent = protocolCreationImportItemITO.getCustomerNationalIdent();
			if (customerNationalIdent != null) {
				customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(customerNationalIdent);
			}

			Date validSince =
					protocolCreationImportItemITO.getValidSince() != null ? normalizeValidSince(protocolCreationImportItemITO.getValidSince()) : null;
			Date validUntil =
					protocolCreationImportItemITO.getValidUntil() != null ? normalizeValidUntil(protocolCreationImportItemITO.getValidUntil()) : null;

			BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = new BCcProtocolCreationDescriptorEO();
			protocolCreationDescriptorEO.setProtocolMassOperation(aProtocolMassOperationEO);
			protocolCreationDescriptorEO.setAddedBy(modificationContext.getModificationUser());
			protocolCreationDescriptorEO.setAddedAt(modificationContext.getModificationDate());
			protocolCreationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.NONE);
			protocolCreationDescriptorEO.setExecutionResult(null);
			protocolCreationDescriptorEO.setOperationType(BCnProtocolOperationType.NEW);
			protocolCreationDescriptorEO.setCustomer(null);
			protocolCreationDescriptorEO.setCustomerNationalIdent(customerNationalIdent);
			protocolCreationDescriptorEO.setCustomerName(protocolCreationImportItemITO.getCustomerName());
			protocolCreationDescriptorEO.setProtocol(null);
			protocolCreationDescriptorEO.setProtocolState(protocolCreationImportItemITO.getProtocolState());
			protocolCreationDescriptorEO.setValidSince(validSince);
			protocolCreationDescriptorEO.setValidUntil(validUntil);
			protocolCreationDescriptorEO.setKamDistrict(null);
			protocolCreationDescriptorEO.setSalesArea(null);
			protocolCreationDescriptorEO.setOwnerAreaName(protocolCreationImportItemITO.getOwnerAreaName());
			protocolCreationDescriptorEO.setProtocolType(protocolBaseConditionEO.getProtocolType());
			protocolCreationDescriptorEO.setProtocolDealerAccessType(protocolCreationImportItemITO.getDealerAccessType());
			protocolCreationDescriptorEO.setTcoCode(protocolCreationImportItemITO.getTcoCode());
			protocolCreationDescriptorEO.setCashCcbCode(protocolCreationImportItemITO.getCashCcbCode());
			protocolCreationDescriptorEO.setLeaserCcbCode(protocolCreationImportItemITO.getLeaserCcbCode());
			protocolCreationDescriptorEO.setFollowUpProtocolCreationDescriptor(null);
			/* will be calculated after complete import */
			protocolCreationDescriptorEO.setDataConsistencyState(BCnProtocolOperationDataConsistencyState.UNKNOWN);
			protocolCreationDescriptorEO.setCustomerChangeDate(null);
			protocolCreationDescriptorEO.setProtocolMassOperationDefinitionChangeDate(aProtocolMassOperationEO.getDefinitionChangeDate());

			protocolDAO.insertProtocolCreationDescriptor(protocolCreationDescriptorEO);

			for (String promoCode : protocolCreationImportItemITO.getPromoCodeList()) {
				BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO = new BCcProtocolCreationDescriptorPromoCodeEO();
				protocolCreationDescriptorPromoCodeEO.setPromoCode(null);
				protocolCreationDescriptorPromoCodeEO.setPromoCodeValue(promoCode);
				protocolCreationDescriptorPromoCodeEO.setProtocolCreationDescriptor(protocolCreationDescriptorEO);

				protocolDAO.insertProtocolCreationDescriptorPromoCode(protocolCreationDescriptorPromoCodeEO);
			}

			List<String> dealerRrdiCodeList = protocolCreationImportItemITO.getDealerRrdiCodeList();
			for (String rrdiCode : dealerRrdiCodeList) {
				BCcProtocolCreationDescriptorDealerEO protocolCreationDescriptorDealerEO = new BCcProtocolCreationDescriptorDealerEO();
				protocolCreationDescriptorDealerEO.setDealer(null);
				protocolCreationDescriptorDealerEO.setDealerNumber(rrdiCode);
				protocolCreationDescriptorDealerEO.setProtocolCreationDescriptor(protocolCreationDescriptorEO);

				protocolDAO.insertProtocolCreationDescriptorDealer(protocolCreationDescriptorDealerEO);
			}

			for (String leaserCustomerNationalIdent : protocolCreationImportItemITO.getLeaserCustomerNationalIdentList()) {
				customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(customerNationalIdent);

				BCcProtocolCreationDescriptorLeaserEO protocolCreationDescriptorLeaserEO = new BCcProtocolCreationDescriptorLeaserEO();
				protocolCreationDescriptorLeaserEO.setCustomer(null);
				protocolCreationDescriptorLeaserEO.setCustomerNationalIdent(leaserCustomerNationalIdent);
				protocolCreationDescriptorLeaserEO.setProtocolCreationDescriptor(protocolCreationDescriptorEO);

				protocolDAO.insertProtocolCreationDescriptorLeaser(protocolCreationDescriptorLeaserEO);
			}

			BCiProtocolMassCreationStrategy.BCiProtocolMassCreationContext protocolMassCreationContext = protocolMassCreationStrategy.resolveProtocolMassCreationContext(
					protocolCreationDescriptorEO);
			List<BCcDataId> protocolCreationDescriptorIdSet = protocolCreationDescriptorMap.computeIfAbsent(
					protocolMassCreationContext,
					aS -> new ArrayList<>());
			protocolCreationDescriptorIdSet.add(protocolCreationDescriptorEO.getProtocolCreationDescriptorId());

			if (progressHolder != null) {
				progressHolder.update();
			}
		}

		BCiTaskManager taskManager = getTaskManager();
		protocolCreationDescriptorMap.forEach((key, value) -> taskManager.scheduleTask(
				aSessionUser,
				protocolMassCreationDataConsistencyStateCalculationTaskDetail,
				new BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter(
						aProtocolMassOperationEO.getProtocolMassOperationId(),
						value)));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MASS_CREATION_FOR_CUSTOMER, paramName = "aCustomerId")
	public BCiProtocolMassCreationForCustomerCreationDataOTO getProtocolMassCreationForCustomerCreationData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				sessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcMarketEO marketEO = customerEO.getMarket();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				marketEO.getMarketId(),
				null,
				true,
				null,
				null);

		List<BCiProtocolMassCreationForCustomerMandantItemOTO> mandantList = systemConfigurationList.stream()
				.map(BCiMarketMandantDependentEO::getMandant)
				.map(mandantEO -> protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerMandantItemOTO(
						new BCcgdProtocolMassCreationForCustomerMandantItemOTO(),
						mandantEO.getMandantId(),
						mandantEO.getMandant(),
						null,
						Collections.emptyList()))
				.sorted(Comparator.comparing(BCiProtocolMassCreationForCustomerMandantItemOTO::getMandant))
				.collect(Collectors.toList());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date tomorrowValidSince = BCsCommonUtils.normalizeValidSince(currentDate, 1);

		BCiProtocolMassCreationForCustomerCreationDataOTO protocolMassCreationForCustomerCreationDataOTO = protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerCreationDataOTO(
				new BCcgdProtocolMassCreationForCustomerCreationDataOTO(),
				aCustomerId,
				tomorrowValidSince,
				null,
				null, /* HPTASK marketa.jarkovska 19.09.2024 14:38 what are the rules? */
				null, /* HPTASK marketa.jarkovska 19.09.2024 14:38 what are the rules? */
				mandantList);
		return protocolMassCreationForCustomerCreationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MASS_CREATION_FOR_CUSTOMER, paramName = "aProtocolMassCreationForCustomerCreationDataITO.customerId")
	public BCcDataId createProtocolMassCreationForCustomer(BCiProtocolMassCreationForCustomerCreationDataITO aProtocolMassCreationForCustomerCreationDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerId = aProtocolMassCreationForCustomerCreationDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = createOrUpdateCustomerProtocolMassCreation(
				sessionUser,
				null,
				customerEO,
				aProtocolMassCreationForCustomerCreationDataITO);

		BCcDataId protocolMassOperationId = customerProtocolMassCreationEO.getProtocolMassOperationId();
		return protocolMassOperationId;
	}

	private void prepareProtocolMassCreationDataConsistencyStateCalculationAsyncProcess(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {
				createProtocolMassCreationDataConsistencyStateCalculationAsyncProcess(aSessionUser, aProtocolMassOperationId);
			}
		});
	}

	private void createProtocolMassCreationDataConsistencyStateCalculationAsyncProcess(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> {

					BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
							aProtocolMassOperationId,
							LockMode.NONE);
					BCiProtocolMassCreationStrategy strategy = resolveProtocolMassCreationStrategy(protocolMassOperationEO);

					Map<BCiProtocolMassCreationStrategy.BCiProtocolMassCreationContext, List<BCcDataId>> map =
							protocolMassOperationEO.getProtocolCreationDescriptorCollection()
									.stream()
									.collect(Collectors.groupingBy(
											strategy::resolveProtocolMassCreationContext,
											Collectors.mapping(BCcProtocolCreationDescriptorEO::getProtocolCreationDescriptorId, Collectors.toList())));

					map.forEach((key, value) -> getTaskManager().scheduleTask(
							aSessionUser,
							protocolMassCreationDataConsistencyStateCalculationTaskDetail,
							new BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter(aProtocolMassOperationId, value)));
				});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassCreationForCustomerDefinitionDataOTO getProtocolMassCreationForCustomerDefinitionData(BCcDataId aProtocolMassOperationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
				aProtocolMassOperationId, LockMode.NONE);

		BCnPermissionLevel protocolMassCreationForCustomerDefinitionModificationPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);

		/* HPTASK simon.kohout 23.09.2024 12:26 add "empty", but supported mandants - similar to validate method */
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				sessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				customerProtocolMassCreationEO.getMarketId(),
				null,
				true,
				null,
				null);

		List<BCcMandantEO> mandantList = systemConfigurationList.stream()
				.map(BCcSystemConfigurationEO::getMandant)
				.sorted(Comparator.comparing(BCcMandantEO::getMandant))
				.collect(Collectors.toList());

		Map<BCcDataId, BCcCustomerProtocolMassCreationMarketMandantEO> map = customerProtocolMassCreationEO.getCustomerProtocolMassCreationMarketMandantCollection().stream()
				.collect(Collectors.toMap(
						BCiMandantDependentEO::getMandantId,
						customerProtocolMassCreationMarketMandantEO -> customerProtocolMassCreationMarketMandantEO));

		List<BCiProtocolMassCreationForCustomerMandantItemOTO> mandantItemList = mandantList.stream()
				.map(mandantEO -> Pair.of(mandantEO, map.get(mandantEO.getMandantId())))
				.map(pair -> protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerMandantItemOTO(
						new BCcgdProtocolMassCreationForCustomerMandantItemOTO(),
						pair.getLeft().getMandantId(),
						pair.getLeft().getMandant(),
						pair.getRight() == null
								? null
								: protocolMassOperationTOHelper.fillKeyValueOTO(
										new BCcgdKeyValueOTO<>(),
										pair.getRight().getProtocolType().getProtocolTypeId(),
										pair.getRight().getProtocolType().getProtocolTypeCode()),
						pair.getRight() == null
								? Collections.emptyList()
								: pair.getRight().getCustomerProtocolMassCreationPromoCodeCollection().stream()
										.map(aCustomerProtocolMassCreationPromoCodeEO -> protocolMassOperationTOHelper.fillPromoCodeKeyValue(
												new BCcgdKeyValueOTO<>(), aCustomerProtocolMassCreationPromoCodeEO.getPromoCode()))
										.collect(Collectors.toList())))
				.sorted(Comparator.comparing(BCiProtocolMassCreationForCustomerMandantItemOTO::getMandant))
				.collect(Collectors.toList());

		BCiProtocolMassCreationForCustomerDefinitionDataOTO protocolMassCreationForCustomerDefinitionDataOTO = protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerDefinitionDataOTO(
				new BCcgdProtocolMassCreationForCustomerDefinitionDataOTO(),
				customerProtocolMassCreationEO,
				null, /* HPTASK marketa.jarkovska 19.09.2024 14:29 what are the rules? */
				null,/* HPTASK marketa.jarkovska 19.09.2024 14:29 what are the rules? */
				mandantItemList,
				protocolMassCreationForCustomerDefinitionModificationPermissionLevel);

		return protocolMassCreationForCustomerDefinitionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@EntityLock(entityClass = BCcProtocolMassOperationEO.class, idParamName = "aProtocolMassCreationForCustomerDefinitionDataITO.protocolMassOperationId")
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION, paramName = "aProtocolMassCreationForCustomerDefinitionDataITO.protocolMassOperationId")
	public BCiProtocolMassOperationModificationResultOTO modifyProtocolMassCreationForCustomerDefinition(
			BCiProtocolMassCreationForCustomerDefinitionDataITO aProtocolMassCreationForCustomerDefinitionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId protocolMassOperationId = aProtocolMassCreationForCustomerDefinitionDataITO.getProtocolMassOperationId();

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
				protocolMassOperationId, LockMode.NONE);
		BCcCustomerEO customerEO = customerProtocolMassCreationEO.getCustomer();

		createOrUpdateCustomerProtocolMassCreation(
				sessionUser,
				customerProtocolMassCreationEO,
				customerEO,
				aProtocolMassCreationForCustomerDefinitionDataITO);

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = resolveProtocolMassOperationDetail(
				sessionUser,
				customerProtocolMassCreationEO);
		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = resolveProtocolMassModificationActionPermissions(
				sessionUser,
				customerProtocolMassCreationEO,
				customerProtocolMassCreationEO.getProtocolBaseCondition());

		BCigdProtocolMassOperationModificationResultOTO protocolMassOperationModificationResultOTO = protocolMassOperationTOHelper.fillProtocolMassOperationModificationResultOTO(
				new BCcgdProtocolMassOperationModificationResultOTO(),
				protocolMassModificationDetailOTO,
				protocolMassOperationActionPermissionsOTO);
		return protocolMassOperationModificationResultOTO;
	}

	private BCcCustomerProtocolMassCreationEO createOrUpdateCustomerProtocolMassCreation(
			BCiSessionUser aSessionUser,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO,
			BCcCustomerEO aCustomerEO,
			BCiProtocolMassCreationForCustomerDefinitionITO aProtocolMassCreationForCustomerDefinitionITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateProtocolMassCreationForCustomerCreationDataITO(aSessionUser, aProtocolMassCreationForCustomerDefinitionITO, aCustomerEO);

		BCcMarketEO marketEO = aCustomerEO.getMarket();

		boolean changed = false;

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = aCustomerProtocolMassCreationEO;
		if (customerProtocolMassCreationEO == null) {
			customerProtocolMassCreationEO = new BCcCustomerProtocolMassCreationEO();
			customerProtocolMassCreationEO.setCustomer(aCustomerEO);

			fillProtocolMassOperationEO(
					aSessionUser,
					customerProtocolMassCreationEO,
					BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER,
					null,
					marketEO);
			changed = true;
		}

		Date validSince = normalizeValidSince(aProtocolMassCreationForCustomerDefinitionITO.getValidSince());
		Date validUntil = normalizeValidUntil(aProtocolMassCreationForCustomerDefinitionITO.getValidUntil());

		changed = validateAndUpdateValue(
				validSince,
				customerProtocolMassCreationEO.getValidSince(),
				!BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_SINCE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgEntityMetadata.CUSTOMER_PROTOCOL_MASS_CREATION_EO.VALID_SINCE,
				customerProtocolMassCreationEO::setValidSince,
				changed);
		changed = validateAndUpdateValue(
				validUntil,
				customerProtocolMassCreationEO.getValidUntil(),
				!BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_UNTIL_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgEntityMetadata.CUSTOMER_PROTOCOL_MASS_CREATION_EO.VALID_UNTIL,
				customerProtocolMassCreationEO::setValidUntil,
				changed);

		if (customerProtocolMassCreationEO.getProtocolMassOperationId() == null) {
			customerProtocolMassCreationEO = protocolDAO.insertCustomerProtocolMassCreation(customerProtocolMassCreationEO);
		}

		changed = updateCustomerProtocolMassCreationMarketMandantList(
				aSessionUser,
				customerProtocolMassCreationEO,
				aCustomerEO,
				validSince,
				validUntil,
				aProtocolMassCreationForCustomerDefinitionITO.getMandantList(),
				changed);

		if (changed) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			customerProtocolMassCreationEO.setDefinitionChangeDate(currentDate);

			prepareProtocolMassCreationDataConsistencyStateCalculationAsyncProcess(
					aSessionUser,
					customerProtocolMassCreationEO.getProtocolMassOperationId());
		}

		return customerProtocolMassCreationEO;
	}

	private void validateProtocolMassCreationForCustomerCreationDataITO(
			BCiSessionUser aSessionUser,
			BCiProtocolMassCreationForCustomerDefinitionITO aProtocolMassCreationForCustomerDefinitionITO,
			BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				aSessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCcDataId marketId = marketEO.getMarketId();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				marketId,
				null,
				true,
				null,
				null);

		Map<BCcDataId, BCcMarketMandantEO> supportedMarketMandantMap = systemConfigurationList.stream()
				.collect(Collectors.toMap(BCiMandantDependentEO::getMandantId, BCcSystemConfigurationEO::getMarketMandant));

		Date validSince = normalizeValidSince(aProtocolMassCreationForCustomerDefinitionITO.getValidSince());
		Date validUntil = normalizeValidUntil(aProtocolMassCreationForCustomerDefinitionITO.getValidUntil());

		validateDate(
				validSince,
				null,
				validUntil,
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION_OTO.VALID_SINCE);
		validateDate(
				validUntil,
				validSince,
				null,
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION_OTO.VALID_UNTIL);

		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = aProtocolMassCreationForCustomerDefinitionITO.getMandantList();
		if (mandantList == null || mandantList.isEmpty()) {
			throw new IllegalArgumentException("Mandant list has to be filled!");
		}

		for (BCiProtocolMassCreationForCustomerMandantItemITO itemITO : mandantList) {

			BCcDataId mandantId = itemITO.getMandantId();
			BCcMarketMandantEO marketMandantEO = supportedMarketMandantMap.get(mandantId);

			if (marketMandantEO == null) {
				throw new IllegalStateException(
						"Mandant [" + mandantId + "] is not supported for customer [" + aCustomerEO.getCustomerId() + "]!");
			}

			BCcDataId protocolTypeId = itemITO.getProtocolTypeId();
			boolean isValidProtocolType = validateProtocolType(protocolTypeId, marketMandantEO, aCustomerEO, validSince);

			if (!isValidProtocolType) {
				throw new IllegalStateException(
						"Protocol type [" + protocolTypeId + "] is not supported for mandant [" + mandantId + "] and customer ["
								+ aCustomerEO.getCustomerId() + "]!");
			}

			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					protocolTypeId,
					validSince);/* HPTASK marketa.jarkovska 17.09.2024 13:43 only validSince is used, no validUntil!*/

			if (protocolBaseConditionEO == null) {
				throw new IllegalStateException(
						"Protocol base condition doesn't exist for protocol type [" + protocolTypeId + "] and valid since [" + validSince + "]!");
			}

			Map<BCcDataId, BCcPromoCodeEO> supportedPromoCodeMap = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
					.collect(Collectors.toMap(
							protocolBaseConditionPromoCodeEO -> protocolBaseConditionPromoCodeEO.getPromoCode().getPromoCodeId(),
							BCcProtocolBaseConditionPromoCodeEO::getPromoCode));

			List<BCcDataId> promoCodeIdList = itemITO.getPromoCodeIdList();
			if (promoCodeIdList == null || promoCodeIdList.isEmpty()) {
				throw new IllegalArgumentException("Promo code list has to be filled!");
			}

			String invalidPromoCodeList = promoCodeIdList
					.stream()
					.filter(promoCodeId -> supportedPromoCodeMap.get(promoCodeId) == null)
					.map(promoCodeId -> "[" + promoCodeId + "]")
					.reduce("", (a, b) -> a + ", " + b);

			if (!invalidPromoCodeList.isEmpty()) {
				throw new IllegalStateException(
						"Promo codes [" + invalidPromoCodeList + "] are not supported for [" + protocolTypeId + "] and valid since [" + validSince
								+ "] and customer [" + aCustomerEO.getCustomerId() + "]!");
			}
		}
	}

	private boolean validateProtocolType(
			BCcDataId aProtocolTypeId,
			BCcMarketMandantEO aMarketMandantEO,
			BCcCustomerEO aCustomerEO,
			Date aValidSince) {

		List<BCcProtocolTypeEO> protocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
				aCustomerEO,
				aMarketMandantEO,
				Collections.singletonList(BCnDataOriginType.APPLICATION),
				BCnProtocolCarModelSetType.STANDARD,
				aValidSince);/* HPTASK marketa.jarkovska 17.09.2024 13:43 only validSince is used, no validUntil!*/

		boolean isValidProtocolType = protocolTypeList.stream()
				.map(BCcProtocolTypeEO::getProtocolTypeId)
				.anyMatch(e -> BCsObjectUtils.objectsEqual(e, aProtocolTypeId));

		return isValidProtocolType;
	}

	private boolean updateCustomerProtocolMassCreationMarketMandantList(
			BCiSessionUser aSessionUser,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCiProtocolMassCreationForCustomerMandantItemITO> aMandantList,
			boolean aChanged) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = aCustomerEO.getMarket();

		boolean changed = aChanged;

		Map<BCcDataId, BCcCustomerProtocolMassCreationMarketMandantEO> marketMandantMap = aCustomerProtocolMassCreationEO.getCustomerProtocolMassCreationMarketMandantCollection().stream()
				.collect(Collectors.toMap(
						customerProtocolMassCreationMarketMandantEO -> customerProtocolMassCreationMarketMandantEO.getMarketMandant().getMandant().getMandantId(),
						customerProtocolMassCreationMarketMandantEO -> customerProtocolMassCreationMarketMandantEO));

		Map<BCcDataId, BCcProtocolCreationDescriptorEO> protocolCreationDescriptorMap = aCustomerProtocolMassCreationEO.getProtocolCreationDescriptorCollection().stream()
				.collect(Collectors.toMap(
						protocolCreationDescriptorEO -> protocolCreationDescriptorEO.getProtocolType().getProtocolTypeId(),
						protocolCreationDescriptorEO -> protocolCreationDescriptorEO));

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		for (BCiProtocolMassCreationForCustomerMandantItemITO protocolMassCreationForCustomerMandantItemITO : aMandantList) {

			BCcDataId mandantId = protocolMassCreationForCustomerMandantItemITO.getMandantId();
			BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandantEO = marketMandantMap.remove(mandantId);

			if (customerProtocolMassCreationMarketMandantEO == null) {
				BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketEO.getMarketId(), mandantId);
				customerProtocolMassCreationMarketMandantEO = new BCcCustomerProtocolMassCreationMarketMandantEO();
				customerProtocolMassCreationMarketMandantEO.setCustomerProtocolMassCreation(aCustomerProtocolMassCreationEO);
				customerProtocolMassCreationMarketMandantEO.setMarketMandant(marketMandantEO);
				changed = true;
			}

			BCcDataId protocolTypeId = protocolMassCreationForCustomerMandantItemITO.getProtocolTypeId();
			BCcProtocolTypeEO protocolTypeEO = protocolDAO.getProtocolType(protocolTypeId, LockMode.NONE);
			changed = validateAndUpdateValue(
					protocolTypeEO,
					customerProtocolMassCreationMarketMandantEO.getProtocolType(),
					!BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_TYPE_ID_NULLABLE,
					() -> BCnPermissionLevel.ENABLED,
					BCcgEntityMetadata.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_EO.PROTOCOL_TYPE,
					customerProtocolMassCreationMarketMandantEO::setProtocolType,
					changed);

			if (customerProtocolMassCreationMarketMandantEO.getCustomerProtocolMassCreationMarketMandantId() == null) {
				customerProtocolMassCreationMarketMandantEO = protocolDAO.insertCustomerProtocolMassCreationMarketMandant(
						customerProtocolMassCreationMarketMandantEO);
			}

			BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = protocolCreationDescriptorMap.remove(protocolTypeId);
			if (protocolCreationDescriptorEO == null) {
				protocolCreationDescriptorEO = new BCcProtocolCreationDescriptorEO();
			}

			changed = updateProtocolCreationDescriptorEO(
					modificationContext,
					aCustomerProtocolMassCreationEO,
					protocolCreationDescriptorEO,
					aCustomerEO,
					aValidSince,
					aValidUntil,
					protocolTypeEO,
					changed);

			changed = updateCustomerProtocolMassCreationPromoCodeList(
					customerProtocolMassCreationMarketMandantEO,
					protocolCreationDescriptorEO,
					protocolMassCreationForCustomerMandantItemITO,
					changed);
		}

		if (!marketMandantMap.isEmpty()) {
			for (BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandantEO : marketMandantMap.values()) {
				protocolDAO.deleteCustomerProtocolMassCreationMarketMandant(customerProtocolMassCreationMarketMandantEO);
			}
			changed = true;
		}

		if (!protocolCreationDescriptorMap.isEmpty()) {
			for (BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO : protocolCreationDescriptorMap.values()) {
				protocolDAO.deleteProtocolCreationDescriptor(protocolCreationDescriptorEO);
			}
			changed = true;
		}

		return changed;
	}

	private boolean updateProtocolCreationDescriptorEO(
			BCcDataModificationContext aModificationContext,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			BCcProtocolTypeEO aProtocolTypeEO,
			boolean aChanged) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean changed = aChanged;

		if (aProtocolCreationDescriptorEO.getProtocolCreationDescriptorId() == null) {
			aProtocolCreationDescriptorEO.setProtocolMassOperation(aCustomerProtocolMassCreationEO);
			aProtocolCreationDescriptorEO.setAddedBy(aModificationContext.getModificationUser());
			aProtocolCreationDescriptorEO.setAddedAt(aModificationContext.getModificationDate());
			aProtocolCreationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.NONE);
			aProtocolCreationDescriptorEO.setExecutionResult(null);
			aProtocolCreationDescriptorEO.setOperationType(BCnProtocolOperationType.NEW);
			aProtocolCreationDescriptorEO.setCustomer(null);
			aProtocolCreationDescriptorEO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
			aProtocolCreationDescriptorEO.setCustomerName(aCustomerEO.getCustomerLegalName());
			aProtocolCreationDescriptorEO.setProtocol(null);
			aProtocolCreationDescriptorEO.setProtocolState(null);
			aProtocolCreationDescriptorEO.setKamDistrict(null);
			aProtocolCreationDescriptorEO.setSalesArea(null);
			aProtocolCreationDescriptorEO.setOwnerAreaName(null);
			aProtocolCreationDescriptorEO.setProtocolDealerAccessType(null);
			aProtocolCreationDescriptorEO.setTcoCode(null);
			aProtocolCreationDescriptorEO.setCashCcbCode(null);
			aProtocolCreationDescriptorEO.setLeaserCcbCode(null);
			aProtocolCreationDescriptorEO.setFollowUpProtocolCreationDescriptor(null);
			/* will be calculated after complete import */
			aProtocolCreationDescriptorEO.setDataConsistencyState(BCnProtocolOperationDataConsistencyState.UNKNOWN);
			aProtocolCreationDescriptorEO.setCustomerChangeDate(null);
			aProtocolCreationDescriptorEO.setProtocolMassOperationDefinitionChangeDate(null);
			changed = true;
		}

		changed = validateAndUpdateValue(
				aValidSince,
				aProtocolCreationDescriptorEO.getValidSince(),
				!BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_SINCE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_EO.VALID_SINCE,
				aProtocolCreationDescriptorEO::setValidSince,
				changed);
		changed = validateAndUpdateValue(
				aValidUntil,
				aProtocolCreationDescriptorEO.getValidUntil(),
				!BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_VALID_UNTIL_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_EO.VALID_UNTIL,
				aProtocolCreationDescriptorEO::setValidUntil,
				changed);
		changed = validateAndUpdateValue(
				aProtocolTypeEO,
				aProtocolCreationDescriptorEO.getProtocolType(),
				!BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_TYPE_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_EO.PROTOCOL_TYPE,
				aProtocolCreationDescriptorEO::setProtocolType,
				changed);

		if (aProtocolCreationDescriptorEO.getProtocolCreationDescriptorId() == null) {
			protocolDAO.insertProtocolCreationDescriptor(aProtocolCreationDescriptorEO);
		}

		return changed;
	}

	private boolean updateCustomerProtocolMassCreationPromoCodeList(
			BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandantEO,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			BCiProtocolMassCreationForCustomerMandantItemITO aProtocolMassCreationForCustomerMandantItemITO,
			boolean aChanged) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean changed = aChanged;

		Map<BCcDataId, BCcCustomerProtocolMassCreationPromoCodeEO> promoCodeMap = aCustomerProtocolMassCreationMarketMandantEO.getCustomerProtocolMassCreationPromoCodeCollection().stream()
				.collect(Collectors.toMap(
						customerProtocolMassCreationPromoCodeEO -> customerProtocolMassCreationPromoCodeEO.getPromoCode().getPromoCodeId(),
						customerProtocolMassCreationPromoCodeEO -> customerProtocolMassCreationPromoCodeEO));

		Map<String, BCcProtocolCreationDescriptorPromoCodeEO> protocolCreationDescriptorPromoCodeMap = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection().stream()
				.collect(Collectors.toMap(
						BCcProtocolCreationDescriptorPromoCodeEO::getPromoCodeValue,
						protocolCreationDescriptorPromoCodeEO -> protocolCreationDescriptorPromoCodeEO));

		for (BCcDataId promoCodeId : aProtocolMassCreationForCustomerMandantItemITO.getPromoCodeIdList()) {
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(promoCodeId, LockMode.NONE);
			BCcCustomerProtocolMassCreationPromoCodeEO customerProtocolMassCreationPromoCodeEO = promoCodeMap.remove(promoCodeId);

			if (customerProtocolMassCreationPromoCodeEO == null) {
				customerProtocolMassCreationPromoCodeEO = new BCcCustomerProtocolMassCreationPromoCodeEO();
				customerProtocolMassCreationPromoCodeEO.setCustomerProtocolMassCreationMarketMandant(aCustomerProtocolMassCreationMarketMandantEO);
				customerProtocolMassCreationPromoCodeEO.setPromoCode(promoCodeEO);
				protocolDAO.insertCustomerProtocolMassCreationPromoCode(customerProtocolMassCreationPromoCodeEO);
				changed = true;
			}

			BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO = protocolCreationDescriptorPromoCodeMap.remove(
					promoCodeEO.getPromoCode());
			if (protocolCreationDescriptorPromoCodeEO == null) {
				protocolCreationDescriptorPromoCodeEO = new BCcProtocolCreationDescriptorPromoCodeEO();
				protocolCreationDescriptorPromoCodeEO.setPromoCode(promoCodeEO);
				protocolCreationDescriptorPromoCodeEO.setPromoCodeValue(promoCodeEO.getPromoCode());
				protocolCreationDescriptorPromoCodeEO.setProtocolCreationDescriptor(aProtocolCreationDescriptorEO);
				protocolDAO.insertProtocolCreationDescriptorPromoCode(protocolCreationDescriptorPromoCodeEO);
				changed = true;
			}
		}

		if (!promoCodeMap.isEmpty()) {
			for (BCcCustomerProtocolMassCreationPromoCodeEO customerProtocolMassCreationPromoCodeEO : promoCodeMap.values()) {
				protocolDAO.deleteCustomerProtocolMassCreationPromoCode(customerProtocolMassCreationPromoCodeEO);
			}
			changed = true;
		}

		if (!protocolCreationDescriptorPromoCodeMap.isEmpty()) {
			for (BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO : protocolCreationDescriptorPromoCodeMap.values()) {
				protocolDAO.deleteProtocolCreationDescriptorPromoCode(protocolCreationDescriptorPromoCodeEO);
			}
			changed = true;
		}

		return changed;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO validateProtocolMassCreationForCustomerDefinition(
			BCcDataId aCustomerId,
			BCcDataId aProtocolMassOperationId,
			BCiProtocolMassCreationForCustomerDefinitionITO aProtocolMassCreationForCustomerDefinitionITO) {

		if ((aCustomerId == null && aProtocolMassOperationId == null) || (aCustomerId != null && aProtocolMassOperationId != null)) {
			throw new IllegalArgumentException(
					"Both customerId and protocolMassOperationId are null or not null, exactly one have to be not null!");
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				sessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		BCcMarketEO marketEO;
		BCcCustomerEO customerEO;
		BCnPermissionLevel accessPermissionLevel;
		if (aCustomerId != null) {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			marketEO = customerEO.getMarket();
			accessPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationForCustomerCreationPermissionLevel(
					sessionUser,
					aCustomerId,
					null);
		}
		else {
			BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
					aProtocolMassOperationId,
					LockMode.NONE);
			customerEO = customerProtocolMassCreationEO.getCustomer();
			marketEO = customerProtocolMassCreationEO.getMarket();
			accessPermissionLevel = protocolSecurityResolver.resolveProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(
					sessionUser,
					aProtocolMassOperationId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(accessPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to validate protocol mass creation for customer definition!");
		}

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				marketEO.getMarketId(),
				null,
				true,
				null,
				null);

		List<BCcMarketMandantEO> marketMandantList = systemConfigurationList.stream()
				.map(BCcSystemConfigurationEO::getMarketMandant)
				.sorted(Comparator.comparing(marketMandantEO -> marketMandantEO.getMandant().getMandant()))
				.collect(Collectors.toList());

		Date validSince = aProtocolMassCreationForCustomerDefinitionITO.getValidSince();
		Date validUntil = aProtocolMassCreationForCustomerDefinitionITO.getValidUntil();

		Map<BCcDataId, BCiProtocolMassCreationForCustomerMandantItemITO> itemMap = aProtocolMassCreationForCustomerDefinitionITO.getMandantList()
				.stream()
				.collect(Collectors.toMap(BCiProtocolMassCreationForCustomerMandantItemITO::getMandantId, itemOTO -> itemOTO));

		List<BCiProtocolMassCreationForCustomerMandantItemOTO> mandantList = new ArrayList<>();
		for (BCcMarketMandantEO marketMandantEO : marketMandantList) {
			BCcMandantEO mandantEO = marketMandantEO.getMandant();
			BCcDataId mandantId = mandantEO.getMandantId();

			BCiProtocolMassCreationForCustomerMandantItemITO protocolMassCreationForCustomerMandantItemITO = itemMap.remove(mandantId);

			BCiKeyValueOTO<BCcDataId, String> protocolTypeKeyValue = null;
			List<BCiKeyValueOTO<BCcDataId, String>> promoCodeKeyValueList = Collections.emptyList();
			if (protocolMassCreationForCustomerMandantItemITO != null) {

				BCcDataId protocolTypeId = protocolMassCreationForCustomerMandantItemITO.getProtocolTypeId();

				boolean isValidProtocolType = validateProtocolType(protocolTypeId, marketMandantEO, customerEO, validSince);

				if (isValidProtocolType) {

					BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
							protocolTypeId,
							validSince);/* HPTASK marketa.jarkovska 17.09.2024 13:43 only validSince is used, no validUntil!*/

					if (protocolBaseConditionEO != null) {
						/* HPTASK marketa.jarkovska 17.09.2024 13:52 check validSince and validUntil? */

						BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
						protocolTypeKeyValue = protocolMassOperationTOHelper.fillKeyValueOTO(
								new BCcgdKeyValueOTO<>(),
								protocolTypeEO.getProtocolTypeId(),
								protocolTypeEO.getProtocolTypeName());

						Map<BCcDataId, BCcPromoCodeEO> promoCodeMap = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
								.collect(Collectors.toMap(
										protocolBaseConditionPromoCodeEO -> protocolBaseConditionPromoCodeEO.getPromoCode().getPromoCodeId(),
										BCcProtocolBaseConditionPromoCodeEO::getPromoCode));

						List<BCcPromoCodeEO> promoCodeList = protocolMassCreationForCustomerMandantItemITO.getPromoCodeIdList()
								.stream()
								.map(promoCodeMap::get)
								.filter(Objects::nonNull)
								.collect(Collectors.toList());

						if (promoCodeList.isEmpty()) {
							promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
									.filter(BCcProtocolBaseConditionPromoCodeEO::isDefault)
									.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
									.collect(Collectors.toList());
						}

						promoCodeKeyValueList = promoCodeList.stream()
								.map(promoCodeEO -> protocolMassOperationTOHelper.fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), promoCodeEO))
								.collect(Collectors.toList());
					}
				}
			}

			mandantList.add(protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerMandantItemOTO(
					new BCcgdProtocolMassCreationForCustomerMandantItemOTO(),
					mandantId,
					mandantEO.getMandant(),
					protocolTypeKeyValue,
					promoCodeKeyValueList));
		}

		mandantList.sort(Comparator.comparing(BCiProtocolMassCreationForCustomerMandantItemOTO::getMandant));

		BCigdProtocolMassCreationForCustomerDefinitionValidationResultOTO protocolMassCreationForCustomerDefinitionValidationResultOTO = protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerDefinitionValidationResultOTO(
				new BCcgdProtocolMassCreationForCustomerDefinitionValidationResultOTO(),
				validSince,
				validUntil,
				null, /* HPTASK marketa.jarkovska 19.09.2024 14:38 what are the rules? */
				null, /* HPTASK marketa.jarkovska 19.09.2024 14:38 what are the rules? */
				mandantList);
		return protocolMassCreationForCustomerDefinitionValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aMandantId,
			Date aValidSince) {

		if ((aCustomerId == null && aProtocolMassOperationId == null) || (aCustomerId != null && aProtocolMassOperationId != null)) {
			throw new IllegalArgumentException(
					"Both customerId and protocolMassOperationId are null or not null, exactly one have to be not null!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMarketEO marketEO;
		BCcCustomerEO customerEO;
		if (aCustomerId != null) {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			marketEO = customerEO.getMarket();
		}
		else {
			BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = protocolDAO.getCustomerProtocolMassCreation(
					aProtocolMassOperationId,
					LockMode.NONE);
			customerEO = customerProtocolMassCreationEO.getCustomer();
			marketEO = customerProtocolMassCreationEO.getMarket();
		}

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(marketEO.getMarketId(), aMandantId);

		if (!systemConfigurationEO.isProtocolManagementSupported()) {
			throw new IllegalStateException(
					"For this market[" + marketEO.getMarketId() + "] and mandant[" + aMandantId + "] is not protocol management supported!");
		}

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketEO.getMarketId(), aMandantId);

		List<BCcProtocolTypeEO> protocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
				customerEO,
				marketMandantEO,
				Collections.singletonList(BCnDataOriginType.APPLICATION),
				BCnProtocolCarModelSetType.STANDARD,
				aValidSince);

		List<BCiKeyValueOTO<BCcDataId, String>> protocolTypeKeyValueList = protocolTypeList.stream()
				.map(protocolTypeEO -> protocolMassOperationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						protocolTypeEO.getProtocolTypeId(),
						protocolTypeEO.getProtocolTypeCode()))
				.collect(Collectors.toList());

		return protocolTypeKeyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(BCcDataId aProtocolTypeId, Date aValidSince) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(aProtocolTypeId, aValidSince);

		if (protocolBaseConditionEO == null) {
			return Collections.emptyList();
		}

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
				.map(promoCodeEO -> protocolMassOperationTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						promoCodeEO.getPromoCodeId(),
						promoCodeEO.getPromoCode()))
				.collect(Collectors.toList());

		return promoCodeList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolCreationDescriptorBrowseViewOTO getProtocolCreationDescriptorBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListViewingPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				aProtocolBaseConditionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cannot accesss protocol creation descriptor list");
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperationForProtocolCreationDescriptorBrowse(
				aProtocolMassOperationId,
				aProtocolBaseConditionId);

		BCiProtocolMassOperationProcessInfoOTO protocolMassOperationProcessInfoOTO = null;
		if (protocolMassOperationEO != null) {
			BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo protocolMassOperationStateInfo = protocolCoreService.updateProtocolMassOperationState(
					protocolMassOperationEO.getProtocolMassOperationId());
			protocolMassOperationProcessInfoOTO = protocolMassOperationStateInfo.isProcessRunning()
					? protocolMassOperationTOHelper.fillProtocolMassOperationProcessInfoOTO(
					new BCcgdProtocolMassOperationProcessInfoOTO(),
					protocolMassOperationStateInfo)
					: null;

			/* This is only needed for protocol base condition detail */
			if (aProtocolBaseConditionId != null) {
				if (!protocolMassOperationEO.getOperationState().isOpen()) {
					protocolMassOperationProcessInfoOTO = null;
					protocolMassOperationEO = null;
				}
			}
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO;
		if (protocolMassOperationEO != null) {
			protocolBaseConditionEO = protocolMassOperationEO.getProtocolBaseCondition();
		}
		else {
			protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		}

		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = resolveProtocolMassModificationActionPermissions(
				sessionUser,
				protocolMassOperationEO,
				protocolBaseConditionEO);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				sessionUser,
				false);

		List<BCiProtocolCreationDescriptorItemOTO> protocolCreationDescriptorItemList = resolveProtocolCreationDescriptorItemList(
				marketMandantSecurityCondition.getMarketMandantCondition(), protocolMassOperationEO, aDataFilter);
		Long protocolCreationDescriptorItemCount = resolveProtocolCreationDescriptionItemCount(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				protocolMassOperationEO,
				aDataFilter);

		BCnPermissionLevel protocolCreationDescriptorListExportPermissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListExportPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				aProtocolBaseConditionId);

		BCiProtocolCreationDescriptorBrowseViewOTO protocolCreationDescriptorBrowseViewOTO = protocolMassOperationTOHelper.fillProtocolCreationDescriptorBrowseViewOTO(
				new BCcgdProtocolCreationDescriptorBrowseViewOTO(),
				protocolCreationDescriptorItemList,
				protocolCreationDescriptorItemCount,
				protocolMassOperationEO,
				protocolMassOperationProcessInfoOTO,
				protocolMassOperationActionPermissionsOTO,
				protocolCreationDescriptorListExportPermissionLevel);

		return protocolCreationDescriptorBrowseViewOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyProtocolCreationDescriptorGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolCreationDescriptorGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListViewingPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				aProtocolBaseConditionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cannot accesss protocol creation descriptor list");
		}

		modifyGridConfiguration(
				aGridConfiguration,
				resolveProtocolCreationDescriptorGridExcludedFieldSet(sessionUser, aProtocolMassOperationId, aProtocolBaseConditionId),

				null,
				null);

		return aGridConfiguration;
	}

	private Set<String> resolveProtocolCreationDescriptorGridExcludedFieldSet(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId) {

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperationForProtocolCreationDescriptorBrowse(
				aProtocolMassOperationId,
				aProtocolBaseConditionId);
		BCnProtocolMassOperationType operationType;
		BCcProtocolBaseConditionEO protocolBaseConditionEO;

		if (protocolMassOperationEO != null) {
			operationType = protocolMassOperationEO.getOperationType();
			protocolBaseConditionEO = protocolMassOperationEO.getProtocolBaseCondition();
		}
		else {
			operationType = BCnProtocolMassOperationType.PROTOCOL_CREATION;

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
		}

		Set<String> fieldNameSet = new HashSet<>();

		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES);
		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE);
		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE);
		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MESSAGE);
		fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.EXECUTION_STATE);

		if (BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(operationType)) {
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME);

			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_OWNER_AREA_NAME);

			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_SINCE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_UNTIL);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.OPERATION_TYPE);

			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DEALER_NUMBERS);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASERS);

			boolean isProtocolAccountingFieldsSupported = resolveIsProtocolAccountingFieldsSupported(protocolBaseConditionEO.getMandant().getMandant());
			if (isProtocolAccountingFieldsSupported) {
				fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.TCO_CODE);
				fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CASH_CCB_CODE);
				fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASER_CCB_CODE);
			}

		}
		else if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(operationType)) {

			if (!resolveIsMarketGridFieldHidden(aSessionUser)) {
				fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MARKET_NAME);
			}
			if (!resolveIsMandantGridFieldHidden(aSessionUser)) {
				fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MANDANT);
			}
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_TYPE_NAME);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_SALES_TYPE);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_LEVEL);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.ADDED_BY_USER_NAME);
			fieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.ADDED_AT);

		}
		else {
			throw new IllegalStateException("Unsupported operation type [" + operationType + "]");
		}

		return fieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolCreationDescriptorBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = protocolSecurityResolver.resolveProtocolCreationDescriptorListExportPermissionLevel(
				sessionUser,
				aProtocolMassOperationId,
				aProtocolBaseConditionId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cannot accesss protocol creation descriptor list");
		}

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolCreationDescriptorBrowseExport(
						sessionUser,
						aFilter,
						aProcessTask,
						aProtocolMassOperationId,
						aProtocolBaseConditionId));
		return pId;
	}

	private List<BCiProtocolCreationDescriptorItemOTO> resolveProtocolCreationDescriptorItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiDataFilterITO<?> aDataFilter) {

		if (aProtocolMassOperationEO == null) {
			return Collections.emptyList();
		}

		return getDaoManager().getProtocolDAO().getProtocolCreationDescriptorItemList(
				aMarketMandantCondition,
				aProtocolMassOperationEO.getProtocolMassOperationId(),
				aDataFilter);
	}

	private Long resolveProtocolCreationDescriptionItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiDataFilterITO<?> aDataFilter) {

		if (aProtocolMassOperationEO == null) {
			return 0L;
		}

		return getDaoManager().getProtocolDAO().getProtocolCreationDescriptorItemCount(
				aMarketMandantCondition,
				aProtocolMassOperationEO.getProtocolMassOperationId(),
				aDataFilter);
	}

	private BCcDataId createProtocolCreationDescriptorBrowseExport(
			BCiSessionUser aSessionUser,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId) {

		BCcProtocolMassOperationEO protocolMassOperationEO = resolveProtocolMassOperationForProtocolCreationDescriptorBrowse(
				aProtocolMassOperationId,
				aProtocolBaseConditionId);
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolMassCreationPermissionLevelSecurityCondition(
				aSessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> resolveProtocolCreationDescriptorItemList(
						marketMandantSecurityCondition.getMarketMandantCondition(),
						protocolMassOperationEO,
						filter)));

		return exportDocId;
	}

	private BCcProtocolMassOperationEO resolveProtocolMassOperationForProtocolCreationDescriptorBrowse(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		if (aProtocolMassOperationId != null) {
			BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
			return protocolMassOperationEO;
		}
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.findProtocolMassOperationInOpenState(
				aProtocolBaseConditionId,
				BCnProtocolMassOperationType.PROTOCOL_CREATION);
		return protocolMassOperationEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MASS_MODIFICATION, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCiProtocolMassModificationCreationDataOTO getProtocolMassModificationCreationData(BCcDataId aProtocolBaseConditionId) {

		List<BCnProtocolMassOperationType> protocolMassOperationTypeList = resolveAvailableProtocolMassOperationTypeList(
				aProtocolBaseConditionId);
		List<BCiAvailableProtocolMassModificationTypeOTO> availableProtocolMassModificationTypeOTOList =
				protocolMassOperationTypeList.stream()
						.map(protocolMassOperationType -> protocolMassOperationTOHelper.fillAvailableProtocolMassModificationTypeOTO(
								new BCcgdAvailableProtocolMassModificationTypeOTO(),
								protocolMassOperationType))
						.collect(Collectors.toList());

		BCiProtocolMassModificationCreationDataOTO protocolMassModificationCreationDataOTO = protocolMassOperationTOHelper.fillProtocolMassModificationCreationDataOTO(
				new BCcgdProtocolMassModificationCreationDataOTO(),
				aProtocolBaseConditionId,
				availableProtocolMassModificationTypeOTOList);

		return protocolMassModificationCreationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MASS_MODIFICATION, paramName = PROTOCOL_BASE_CONDITION_ID_PARAM_NAME)
	public BCcDataId createProtocolMassModification(BCnProtocolMassOperationType aModificationType, BCcDataId aProtocolBaseConditionId) {

		validateProtocolMassModificationType(aModificationType, aProtocolBaseConditionId);

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());

		BCcProtocolMassOperationEO protocolMassOperationEO;
		if (BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(aModificationType)) {
			BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(aProtocolBaseConditionId, LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			Date protocolBaseConditionValidSince = protocolBaseConditionEO.getValidSince();

			Date validSince = normalizeValidSince(
					protocolBaseConditionValidSince.compareTo(currentDate) > 0 ? protocolBaseConditionValidSince : currentDate);

			BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = new BCcProtocolUpdateMassModificationEO();
			protocolUpdateMassModificationEO.setValidSince(validSince);
			protocolUpdateMassModificationEO.setOriginalValidSince(validSince);
			protocolUpdateMassModificationEO.setInternalComment(null);

			fillProtocolMassOperationEO(sessionUser, protocolUpdateMassModificationEO, aModificationType, protocolBaseConditionEO, null);
			protocolMassOperationEO = protocolDAO.insertProtocolUpdateMassModification(protocolUpdateMassModificationEO);
		}
		else if (BCnProtocolMassOperationType.ADD_LEASERS.equals(aModificationType)) {
			BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO = new BCcProtocolAddLeaserMassModificationEO();
			protocolAddLeaserMassModificationEO.setValidSince(null);
			protocolAddLeaserMassModificationEO.setValidUntil(null);

			fillProtocolMassOperationEO(sessionUser, protocolAddLeaserMassModificationEO, aModificationType, null, marketEO);
			protocolMassOperationEO = protocolDAO.insertProtocolAddLeaserMassModification(protocolAddLeaserMassModificationEO);
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(aModificationType)) {
			BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO = new BCcProtocolValidityUpdateMassModificationEO();
			protocolValidityUpdateMassModificationEO.setValidUntil(null);

			fillProtocolMassOperationEO(sessionUser, protocolValidityUpdateMassModificationEO, aModificationType, null, marketEO);
			protocolMassOperationEO = protocolDAO.insertProtocolValidityUpdateMassModification(protocolValidityUpdateMassModificationEO);
		}
		else {
			throw new IllegalStateException(
					"Unsupported protocol mass operation type [" + aModificationType + "] for the protocol mass modification!");
		}

		protocolDAO.flush();
		updateProtocolMassOperationDescriptorRelevantData(sessionUser, protocolMassOperationEO);

		BCcDataId protocolMassOperationId = protocolMassOperationEO.getProtocolMassOperationId();
		return protocolMassOperationId;
	}

	private void fillProtocolMassOperationEO(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCnProtocolMassOperationType aOperationType,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcMarketEO aMarketEO) {

		BCiProtocolMassOperationStrategy protocolMassOperationStrategy = resolveProtocolMassOperationStrategy(aOperationType);

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		Date modificationDate = modificationContext.getModificationDate();
		BCcUserEO modificationUser = modificationContext.getModificationUser();

		String operationName = protocolMassOperationStrategy.generateProtocolMassOperationName(
				modificationContext,
				aMarketEO,
				aProtocolBaseConditionEO);

		aProtocolMassOperationEO.setMarket(aMarketEO);
		aProtocolMassOperationEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		aProtocolMassOperationEO.setOperationName(operationName);
		aProtocolMassOperationEO.setOperationType(aOperationType);

		modifyProtocolMassOperationState(aSessionUser, modificationContext, aProtocolMassOperationEO, BCnProtocolMassOperationState.IN_PROCESS);

		aProtocolMassOperationEO.setDocument(null);
		aProtocolMassOperationEO.setCreatedBy(modificationUser);
		aProtocolMassOperationEO.setCreatedAt(modificationDate);
		aProtocolMassOperationEO.setScheduledAt(null);
		aProtocolMassOperationEO.setScheduledBy(null);
		aProtocolMassOperationEO.setExecutedAt(null);
		aProtocolMassOperationEO.setExecutedBy(null);
		aProtocolMassOperationEO.setExecutedAt(null);
		aProtocolMassOperationEO.setDefinitionChangeDate(null);
	}

	private List<BCnProtocolMassOperationType> resolveAvailableProtocolMassOperationTypeList(BCcDataId aProtocolBaseConditionId) {
		return aProtocolBaseConditionId == null ?
				List.of(BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE, BCnProtocolMassOperationType.ADD_LEASERS)
				: List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE);
	}

	private void validateProtocolMassModificationType(BCnProtocolMassOperationType aModificationType, BCcDataId aProtocolBaseConditionId) {

		List<BCnProtocolMassOperationType> protocolMassOperationTypeList =
				resolveAvailableProtocolMassOperationTypeList(aProtocolBaseConditionId);

		if (!protocolMassOperationTypeList.contains(aModificationType)) {
			throw new IllegalArgumentException("The operation type: " + aModificationType + " is not among the available types!");
		}
	}

	private void modifyProtocolMassOperationState(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCnProtocolMassOperationState aProtocolMassOperationState) {

		boolean stateChanged = updateValue(
				aProtocolMassOperationState,
				aProtocolMassOperationEO.getOperationState(),
				aProtocolMassOperationEO::setOperationState,
				false);

		if (!stateChanged) {
			return;
		}

		aProtocolMassOperationEO.setChangedAt(aModificationContext.getModificationDate());
		aProtocolMassOperationEO.setChangedBy(aModificationContext.getModificationUser());
		aProtocolMassOperationEO.setOperationStateChangedAt(aModificationContext.getModificationDate());
		aProtocolMassOperationEO.setOperationStateChangedBy(aModificationContext.getModificationUser());

		if (BCnProtocolMassOperationState.SCHEDULED_EXECUTION.equals(aProtocolMassOperationState)) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aSessionUser.getUserSessionId(), LockMode.NONE);

			aProtocolMassOperationEO.setScheduledAt(aModificationContext.getModificationDate());
			aProtocolMassOperationEO.setScheduledBy(userSessionEO);

			aProtocolMassOperationEO.setExecutedAt(null);
			aProtocolMassOperationEO.setExecutedBy(null);
		}
		else if (BCnProtocolMassOperationState.EXECUTED.equals(aProtocolMassOperationState)) {
			aProtocolMassOperationEO.setExecutedAt(aModificationContext.getModificationDate());
			aProtocolMassOperationEO.setExecutedBy(aModificationContext.getModificationUser());
		}
		else {

			aProtocolMassOperationEO.setExecutedAt(null);
			aProtocolMassOperationEO.setExecutedBy(null);

			if (!BCnProtocolMassOperationState.IN_EXECUTION.equals(aProtocolMassOperationState)) {
				aProtocolMassOperationEO.setScheduledAt(null);
				aProtocolMassOperationEO.setScheduledBy(null);
			}
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_OPERATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public List<BCiProtocolMassModificationLeaserKeyValueOTO> getAvailableProtocolMassModificationLeaserList(BCcDataId aProtocolMassOperationId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		if (!BCnProtocolMassOperationType.ADD_LEASERS.equals(protocolMassOperationEO.getOperationType())) {
			throw new IllegalArgumentException(
					"Method getAvailableProtocolMassModificationLeaserList is only supported for ADD_LEASERS operation type! Current type is  ["
							+ protocolMassOperationEO.getOperationType() + "]!");
		}
		BCcProtocolAddLeaserMassModificationEO protocolAddLeaserMassModificationEO =
				protocolDAO.getProtocolAddLeaserMassModification(aProtocolMassOperationId, LockMode.NONE);

		List<BCcCustomerEO> usedCustomerList = protocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().stream()
				.map(BCcProtocolMassModificationLeaserEO::getLeaserCustomer)
				.collect(Collectors.toList());

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		BCnCustomerCareType customerCareType = customerSecurityCondition.getCustomerCareType();

		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(
				customerSecurityCondition.getMarketCondition(),
				protocolMassOperationEO.getMarketId(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				null,
				customerCareType,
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
				null);

		Set<BCcCustomerEO> finalCustomerSet = new LinkedHashSet<>(customerList);
		finalCustomerSet.addAll(usedCustomerList);

		List<BCiProtocolMassModificationLeaserKeyValueOTO> protocolMassModificationLeaserList = finalCustomerSet.stream()
				.map(customer -> protocolMassOperationTOHelper.fillProtocolMassModificationLeaserKeyValueOTO(
						new BCcgdProtocolMassModificationLeaserKeyValueOTO(), customer))
				.collect(Collectors.toList());

		return protocolMassModificationLeaserList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassModificationInternalCommentDataOTO getProtocolMassModificationInternalCommentData(BCcDataId aProtocolMassOperationId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolMassOperationId,
				LockMode.NONE);

		BCnPermissionLevel protocolMassModificationInternalCommentModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationInternalCommentModificationPermissionLevel(
						sessionUser,
						aProtocolMassOperationId);

		BCiProtocolMassModificationInternalCommentDataOTO protocolMassModificationInternalCommentDataOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationInternalCommentDataOTO(
						new BCcgdProtocolMassModificationInternalCommentDataOTO(),
						protocolUpdateMassModificationEO,
						protocolMassModificationInternalCommentModificationPermissionLevel);

		return protocolMassModificationInternalCommentDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@EntityLock(entityClass = BCcProtocolUpdateMassModificationEO.class, useAuthorizationParameter = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT, paramName = "aProtocolMassModificationInternalCommentITO.protocolMassOperationId")
	public void modifyProtocolMassModificationInternalComment(
			BCiProtocolMassModificationInternalCommentITO aProtocolMassModificationInternalCommentITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolMassModificationInternalCommentITO.getProtocolMassOperationId(),
				LockMode.PESSIMISTIC_WRITE);

		protocolUpdateMassModificationEO.setChangeTimestamp(aProtocolMassModificationInternalCommentITO.getChangeTimestamp());

		boolean changed = updateValue(
				aProtocolMassModificationInternalCommentITO.getInternalComment(),
				protocolUpdateMassModificationEO.getInternalComment(),
				protocolUpdateMassModificationEO::setInternalComment,
				false);

		if (changed) {
			BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

			protocolUpdateMassModificationEO.setChangedBy(modificationContext.getModificationUser());
			protocolUpdateMassModificationEO.setChangedAt(modificationContext.getModificationDate());
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CALCULATE_PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void calculateProtocolMassModificationDataConsistencyState(
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolModificationDescriptorIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		for (BCcDataId protocolModificationDescriptorId : aProtocolModificationDescriptorIdList) {
			BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.findProtocolModificationDescriptor(
					protocolModificationDescriptorId,
					LockMode.PESSIMISTIC_WRITE);
			if (protocolModificationDescriptorEO == null) {
				continue;
			}

			boolean isProtocolMassModificationOutdated = resolveIsProtocolMassModificationDescriptorOutdated(
					protocolModificationDescriptorEO);

			if (!isProtocolMassModificationOutdated) {
				continue;
			}

			if (!BCsObjectUtils.objectsEqual(protocolMassOperationEO, protocolModificationDescriptorEO.getProtocolMassOperation())) {
				throw new IllegalArgumentException(
						"Inconsistent data. Expected mass operation [" + protocolMassOperationEO.getProtocolMassOperationId() + "]. But found ["
								+ protocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId() + "]!");
			}

			BCiProtocolMassModificationStrategy protocolMassModificationStrategy = resolveProtocolMassModificationStrategy(protocolMassOperationEO);
			protocolMassModificationStrategy.updateProtocolModificationDescriptorStatisticsData(protocolModificationDescriptorEO);
			protocolMassModificationStrategy.updateProtocolMassModificationDataConsistencyState(protocolModificationDescriptorEO);
		}
	}

	private boolean resolveIsProtocolMassModificationDescriptorOutdated(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {
		BCcProtocolMassOperationEO protocolMassOperationEO = aProtocolModificationDescriptorEO.getProtocolMassOperation();
		if (!protocolMassOperationEO.getOperationState().isOpen()) {
			return false;
		}

		if (BCnProtocolOperationDataConsistencyState.UNKNOWN.equals(aProtocolModificationDescriptorEO.getDataConsistencyState())) {
			return true;
		}

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		if (protocolEO.getChangeDate() != null && (aProtocolModificationDescriptorEO.getProtocolChangeDate() == null
				|| protocolEO.getChangeDate().compareTo(aProtocolModificationDescriptorEO.getProtocolChangeDate()) > 0)) {
			return true;
		}

		if (protocolMassOperationEO.getDefinitionChangeDate() != null && (
				aProtocolModificationDescriptorEO.getProtocolMassOperationDefinitionChangeDate() == null
						||
						protocolMassOperationEO.getDefinitionChangeDate().compareTo(aProtocolModificationDescriptorEO.getProtocolMassOperationDefinitionChangeDate())
								> 0)) {
			return true;
		}

		return false;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolModificationDescriptorBrowseViewOTO getProtocolModificationDescriptorBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		List<BCiProtocolModificationDescriptorItemOTO> protocolModificationDescriptorItemList = protocolDAO.getProtocolModificationDescriptorItemList(
				protocolMassOperationEO.getProtocolMassOperationId(), aTransactionId, aDataFilter);

		Long protocolModificationDescriptorItemCount = protocolDAO.getProtocolModificationDescriptorItemCount(
				protocolMassOperationEO.getProtocolMassOperationId(), aTransactionId, aDataFilter);

		BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo protocolMassOperationProcessInfo = protocolCoreService.resolveProtocolMassOperationProcessInfo(
				protocolMassOperationEO.getProtocolMassOperationId());
		BCigdProtocolMassOperationProcessInfoOTO protocolMassOperationProcessInfoOTO = protocolMassOperationTOHelper.fillProtocolMassOperationProcessInfoOTO(
				new BCcgdProtocolMassOperationProcessInfoOTO(),
				protocolMassOperationProcessInfo);

		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = resolveProtocolMassModificationActionPermissions(
				sessionUser,
				protocolMassOperationEO,
				protocolMassOperationEO.getProtocolBaseCondition());
		BCnPermissionLevel protocolModificationDescriptorListExportPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorListExportPermissionLevel(
				sessionUser,
				protocolMassOperationEO.getProtocolMassOperationId());

		BCiProtocolModificationDescriptorBrowseViewOTO protocolModificationDescriptorBrowseViewOTO = protocolMassOperationTOHelper.fillProtocolModificationDescriptorBrowseViewOTO(
				new BCcgdProtocolModificationDescriptorBrowseViewOTO(),
				protocolModificationDescriptorItemList,
				protocolModificationDescriptorItemCount,
				protocolMassOperationProcessInfoOTO,
				protocolMassOperationActionPermissionsOTO,
				protocolModificationDescriptorListExportPermissionLevel);

		return protocolModificationDescriptorBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolModificationDescriptorGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCnProtocolModificationDescriptorGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		modifyGridConfiguration(
				aGridConfigurationOTO,
				null,
				resolveProtocolModificationDescriptorGridExcludedFieldSet(aProtocolMassOperationId),
				null);

		return aGridConfigurationOTO;
	}

	private Set<String> resolveProtocolModificationDescriptorGridExcludedFieldSet(BCcDataId aProtocolMassOperationId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);
		Set<String> excludedFieldNameSet = new HashSet<>();

		if (!BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(protocolMassOperationEO.getOperationType())) {
			Collections.addAll(
					excludedFieldNameSet,
					BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_FINANCIAL_APPROVAL,
					BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_PROFITABILITY_STUDY,
					BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE,
					BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_CAR_MODEL_OVERLAPPING
			);
		}

		if (!BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(protocolMassOperationEO.getOperationType())) {
			excludedFieldNameSet.add(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALIDITY_CHANGE_TYPE);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getProtocolModificationDescriptorBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createProtocolModificationDescriptorBrowseExport(
				aProtocolMassOperationId,
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createProtocolModificationDescriptorBrowseExport(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> protocolDAO.getProtocolModificationDescriptorItemList(
						aProtocolMassOperationId,
						aTransactionId,
						filter));

		return exportDocId;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCcDataId startProtocolModificationDescriptorTransaction(BCcDataId aProtocolMassOperationId) {

		BCcTransactionEO transactionEO = createTransaction(
				getSessionUser(),
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		return transactionEO.getTransactionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void selectProtocolModificationDescriptor(BCcDataId aProtocolModificationDescriptorId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolModificationDescriptorSelectionModificationPermissionLevel(
				getSessionUser(),
				aProtocolModificationDescriptorId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not select protocol modification descriptor");
		}

		updateProtocolModificationDescriptorSelection(
				getSessionUser(),
				aProtocolModificationDescriptorId,
				aTransactionId,
				e -> true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void deselectProtocolModificationDescriptor(BCcDataId aProtocolModificationDescriptorId, BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveProtocolModificationDescriptorSelectionModificationPermissionLevel(
				getSessionUser(),
				aProtocolModificationDescriptorId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not deselect protocol modification descriptor");
		}

		updateProtocolModificationDescriptorSelection(
				getSessionUser(),
				aProtocolModificationDescriptorId,
				aTransactionId,
				e -> false);
	}

	private BCnPermissionLevel resolveProtocolModificationDescriptorSelectionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
				aProtocolModificationDescriptorId,
				LockMode.NONE);
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolModificationDescriptorEO.getProtocolMassOperation();

		BCnPermissionLevel protocolModificationDescriptorSelectionModificationPermissionLevel = protocolSecurityResolver
				.resolveProtocolModificationDescriptorSelectionModification(
						aSessionUser,
						protocolMassOperationEO.getProtocolMassOperationId());

		return protocolModificationDescriptorSelectionModificationPermissionLevel;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getSelectAllProtocolModificationDescriptorsAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		validateTransaction(
				getSessionUser(),
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateProtocolModificationDescriptorSelections(
						aProtocolMassOperationId,
						aTransactionId,
						(a) -> true,
						aDataFilter,
						aProcessTask));

		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getDeselectAllProtocolModificationDescriptorsAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		validateTransaction(
				getSessionUser(),
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateProtocolModificationDescriptorSelections(
						aProtocolMassOperationId,
						aTransactionId,
						(a) -> false,
						aDataFilter,
						aProcessTask));

		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getInvertProtocolModificationDescriptorSelectionAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		validateTransaction(
				getSessionUser(),
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateProtocolModificationDescriptorSelections(
						aProtocolMassOperationId,
						aTransactionId,
						(a) -> a == null || !a.isSelected(),
						aDataFilter,
						aProcessTask));

		return processId;
	}

	private void updateProtocolModificationDescriptorSelections(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			Function<BCcProtocolModificationDescriptorTransactionEO, Boolean> aSelectionValueResolver,
			BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		((BCigdDataFilterITO<?>) aDataFilter).setStartIndex(null);
		((BCigdDataFilterITO<?>) aDataFilter).setRecordCount(null);

		List<BCcDataId> protocolIdList = getTransactionalConcurrencyMediator().execute(
				() -> protocolDAO.getProtocolModificationDescriptorIdList(
						aProtocolMassOperationId,
						aTransactionId,
						aDataFilter),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Getting Protocol id list for selection");

		BCiProgressHolder progressHolder = aProcessTask != null ? new BCcProgressHolder(aProcessTask, protocolIdList.size()) : null;
		BCsConcurrencyUtils.executeInBatch(
				protocolIdList,
				aBuffer -> {
					BCcTransactionEO transactionEO = systemDAO.getTransaction(
							aTransactionId,
							LockMode.NONE);

					List<BCcProtocolModificationDescriptorEO> protocolModificationDescriptorList = protocolDAO.getProtocolModificationDescriptorList(
							aBuffer);
					protocolModificationDescriptorList.forEach(e -> {

						updateProtocolModificationDescriptorSelection(e, transactionEO, aSelectionValueResolver);

						if (progressHolder != null) {
							progressHolder.update();
						}
					});
				},
				SELECTION_BUFFER_SIZE,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateProtocolModificationDescriptorSelection(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId,
			BCcDataId aTransactionId,
			Function<BCcProtocolModificationDescriptorTransactionEO, Boolean> aSelectionValueResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
				aProtocolModificationDescriptorId,
				LockMode.NONE);

		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				protocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());

		updateProtocolModificationDescriptorSelection(
				protocolModificationDescriptorEO,
				transactionEO,
				aSelectionValueResolver);
	}

	private void updateProtocolModificationDescriptorSelection(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			BCcTransactionEO aTransactionEO,
			Function<BCcProtocolModificationDescriptorTransactionEO, Boolean> aSelectionValueResolver) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolModificationDescriptorTransactionEO protocolModificationDescriptorTransactionEO = protocolDAO.findProtocolModificationDescriptorTransaction(
				aProtocolModificationDescriptorEO.getProtocolModificationDescriptorId(),
				aTransactionEO.getTransactionId());

		boolean isSelected = Boolean.TRUE.equals(aSelectionValueResolver.apply(protocolModificationDescriptorTransactionEO));

		insertOrUpdateProtocolModificationDescriptorTransaction(
				protocolModificationDescriptorTransactionEO,
				null,
				null,
				aProtocolModificationDescriptorEO,
				aTransactionEO,
				isSelected);
	}

	private void insertOrUpdateProtocolModificationDescriptorTransaction(
			BCcProtocolModificationDescriptorTransactionEO aProtocolModificationDescriptorTransactionEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			BCcTransactionEO aTransactionEO,
			boolean aIsSelected) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		if (aProtocolModificationDescriptorTransactionEO != null) {
			aProtocolModificationDescriptorTransactionEO.setSelected(aIsSelected);
		}
		else if (aIsSelected) {
			BCcProtocolModificationDescriptorTransactionEO protocolModificationDescriptorTransactionEO = new BCcProtocolModificationDescriptorTransactionEO();

			protocolModificationDescriptorTransactionEO.setProtocol(aProtocolEO);
			protocolModificationDescriptorTransactionEO.setProtocolMassOperation(aProtocolMassOperationEO);
			protocolModificationDescriptorTransactionEO.setProtocolModificationDescriptor(aProtocolModificationDescriptorEO);
			protocolModificationDescriptorTransactionEO.setTransaction(aTransactionEO);

			protocolModificationDescriptorTransactionEO.setSelected(true);

			protocolDAO.insertProtocolModificationDescriptorTransaction(protocolModificationDescriptorTransactionEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void rollbackProtocolModificationDescriptorTransaction(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	/* HPTASK dagmar.kalabova 04.06.2024 12:39 create valid permission */
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMessageOTO> getProtocolModificationDescriptorMessageList(BCcDataId aProtocolModificationDescriptorId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
				aProtocolModificationDescriptorId,
				LockMode.NONE);
		List<BCiMessageOTO> protocolOperationDescriptorMessageList = resolveProtocolOperationDescriptionMessageList(
				protocolModificationDescriptorEO.getProtocolOperationDescriptorMessageCollection());
		return protocolOperationDescriptorMessageList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiAvailableProtocolMassModificationProtocolBrowseViewOTO getAvailableProtocolMassModificationProtocolBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId transactionId;
		if (aTransactionId != null) {
			transactionId = aTransactionId;
			validateTransaction(
					sessionUser,
					transactionId,
					BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
					null,
					aProtocolMassOperationId);
		}
		else {
			BCcTransactionEO transactionEO = createTransaction(
					sessionUser,
					BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
					null,
					aProtocolMassOperationId);
			transactionId = transactionEO.getTransactionId();
		}

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
				getSessionUser(),
				false);
		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		List<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> flatData = protocolDAO.getAvailableProtocolMassModificationProtocolFlatItemList(
				marketMandantCondition, protocolMassOperationEO.getProtocolMassOperationId(),
				transactionId,
				aDataFilter);
		Long dataCount = protocolDAO.getAvailableProtocolMassModificationProtocolFlatItemCount(
				marketMandantCondition, protocolMassOperationEO.getProtocolMassOperationId(),
				transactionId,
				aDataFilter);

		List<BCiAvailableProtocolMassModificationProtocolItemOTO> data = flatData.stream()
				.map(aAvailableProtocolMassModificationProtocolFlatItemOTO -> convertAvailableProtocolMassModificationProtocolFlatItemOTO(
						protocolMassOperationEO,
						aAvailableProtocolMassModificationProtocolFlatItemOTO))
				.collect(Collectors.toList());

		BCiAvailableProtocolMassModificationProtocolBrowseViewOTO browseViewOTO =
				protocolMassOperationTOHelper.fillAvailableProtocolMassModificationProtocolBrowseViewOTO(
						new BCcgdAvailableProtocolMassModificationProtocolBrowseViewOTO(),
						transactionId,
						data,
						dataCount);

		return browseViewOTO;
	}

	private BCiAvailableProtocolMassModificationProtocolItemOTO convertAvailableProtocolMassModificationProtocolFlatItemOTO(
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiAvailableProtocolMassModificationProtocolFlatItemOTO aAvailableProtocolMassModificationProtocolFlatItemOTO) {

		List<BCnProtocolMassModificationProtocolInvalidReason> invalidReasonList = resolveProtocolMassModificationProtocolInvalidReasons(
				aProtocolMassOperationEO,
				aAvailableProtocolMassModificationProtocolFlatItemOTO);

		BCigdAvailableProtocolMassModificationProtocolItemOTO availableProtocolMassModificationProtocolItemOTO = protocolMassOperationTOHelper.fillAvailableProtocolMassModificationProtocolItemOTO(
				new BCcgdAvailableProtocolMassModificationProtocolItemOTO(),
				aAvailableProtocolMassModificationProtocolFlatItemOTO,
				invalidReasonList.isEmpty(),
				invalidReasonList);

		return availableProtocolMassModificationProtocolItemOTO;
	}

	private List<BCnProtocolMassModificationProtocolInvalidReason> resolveProtocolMassModificationProtocolInvalidReasons(
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiAvailableProtocolMassModificationProtocolFlatItemOTO aAvailableProtocolMassModificationProtocolFlatItemOTO) {

		List<BCnProtocolMassModificationProtocolInvalidReason> invalidReasonList = new ArrayList<>();
		if (aAvailableProtocolMassModificationProtocolFlatItemOTO.isConfidential()) {
			invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.CONFIDENTIAL_PROTOCOL);
		}
		BCnProtocolState protocolState = aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolState();

		if (BCnProtocolState.CANCELED.equals(protocolState)) {
			invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.CANCELED_PROTOCOL);
		}
		else if (BCnProtocolState.EXPIRED.equals(protocolState)) {
			invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.TERMINATED_PROTOCOL);
		}
		else if (!protocolState.isReleased()) {
			invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.IN_PROCESS_PROTOCOL);
		}

		if (aAvailableProtocolMassModificationProtocolFlatItemOTO.isUsedInOtherOpenMassOperation()) {
			invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.USED_IN_OTHER_OPEN_MASS_OPERATION);
		}

		BCnProtocolMassOperationType operationType = aProtocolMassOperationEO.getOperationType();
		if (BCnProtocolMassOperationType.ADD_LEASERS.equals(operationType)) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(
					aAvailableProtocolMassModificationProtocolFlatItemOTO.getCustomerId(),
					LockMode.NONE);
			if (customerEO.isLeaser()) {
				invalidReasonList.add(BCnProtocolMassModificationProtocolInvalidReason.OTHER_LEASER);
			}
		}

		return invalidReasonList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyAvailableProtocolMassModificationProtocolGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCnAvailableProtocolMassModificationProtocolGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>)
				aProcessTask -> createAvailableProtocolMassModificationProtocolBrowseExport(
						sessionUser,
						aProtocolMassOperationId,
						aTransactionId,
						aFilter,
						aProcessTask));

		return pId;
	}

	private BCcDataId createAvailableProtocolMassModificationProtocolBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
				aSessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> protocolDAO.getAvailableProtocolMassModificationProtocolFlatItemList(
						generalMarketMandantSecurityCondition.getMarketMandantCondition(), aProtocolMassOperationId,
						aTransactionId,
						filter));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void selectAvailableProtocolMassModificationProtocol(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId) {

		updateAvailableProtocolMassModificationSelection(getSessionUser(), aProtocolMassOperationId, aProtocolId, aTransactionId, true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void deselectAvailableProtocolMassModificationProtocol(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId) {

		updateAvailableProtocolMassModificationSelection(getSessionUser(), aProtocolMassOperationId, aProtocolId, aTransactionId, false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateAvailableProtocolMassModificationSelections(
						sessionUser,
						aProtocolMassOperationId, aTransactionId,
						(a) -> true,
						aDataFilter, aProcessTask));

		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateAvailableProtocolMassModificationSelections(
						sessionUser,
						aProtocolMassOperationId, aTransactionId,
						(a) -> false,
						aDataFilter,
						aProcessTask));

		return processId;
	}

	private void updateAvailableProtocolMassModificationSelections(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			Function<BCcProtocolModificationDescriptorTransactionEO, Boolean> aSelectionValueResolver,
			BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		((BCigdDataFilterITO<?>) aDataFilter).setStartIndex(null);
		((BCigdDataFilterITO<?>) aDataFilter).setRecordCount(null);

		List<BCcDataId> protocolIdList = getTransactionalConcurrencyMediator().execute(
				() -> protocolDAO.getAvailableProtocolMassModificationProtocolItemIdList(
						protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(aSessionUser, false).getMarketMandantCondition(),
						aProtocolMassOperationId,
						aTransactionId,
						aDataFilter),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Getting Protocol id list for selection");

		BCiProgressHolder progressHolder = aProcessTask != null ? new BCcProgressHolder(aProcessTask, protocolIdList.size()) : null;

		BCsConcurrencyUtils.executeInBatch(
				protocolIdList,
				aBuffer -> {
					BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
							aProtocolMassOperationId,
							LockMode.NONE);
					BCcTransactionEO transactionEO = systemDAO.getTransaction(
							aTransactionId,
							LockMode.NONE);

					List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(aBuffer);
					protocolList.forEach(e -> {
						updateAvailableProtocolMassModificationSelection(
								aSessionUser,
								protocolMassOperationEO, e,
								transactionEO,
								aSelectionValueResolver,
								false);
						if (progressHolder != null) {
							progressHolder.update();
						}
					});
				},
				SELECTION_BUFFER_SIZE,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateAvailableProtocolMassModificationSelection(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			boolean aIsSelected) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(aProtocolMassOperationId, LockMode.NONE);

		updateAvailableProtocolMassModificationSelection(
				aSessionUser,
				protocolMassOperationEO, protocolEO,
				transactionEO, aBCcProtocolModificationDescriptorTransactionEO -> aIsSelected, true);
	}

	private void updateAvailableProtocolMassModificationSelection(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCcProtocolEO aProtocolEO,
			BCcTransactionEO aTransactionEO,
			Function<BCcProtocolModificationDescriptorTransactionEO, Boolean> aSelectionValueResolver,
			boolean aValidateSelectableFlag) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolModificationDescriptorTransactionEO protocolModificationDescriptorTransactionEO = protocolDAO.findProtocolModificationDescriptorTransaction(
				aProtocolMassOperationEO.getProtocolMassOperationId(), aProtocolEO.getProtocolId(),
				aTransactionEO.getTransactionId());

		boolean isSelected = Boolean.TRUE.equals(aSelectionValueResolver.apply(protocolModificationDescriptorTransactionEO));

		if (isSelected) {
			BCiGeneralMarketMandantSecurityCondition protocolOperationDescriptorSecurityCondition = protocolSecurityResolver.resolveProtocolOperationDescriptorSecurityCondition(
					aSessionUser,
					false);
			BCiAvailableProtocolMassModificationProtocolFlatItemOTO itemOTO = protocolDAO.getAvailableProtocolMassModificationProtocolFlatItem(
					protocolOperationDescriptorSecurityCondition.getMarketMandantCondition(), aProtocolMassOperationEO.getProtocolMassOperationId(),
					aProtocolEO.getProtocolId(),
					aTransactionEO.getTransactionId());

			if (itemOTO == null) {
				if (aValidateSelectableFlag) {
					throw new IllegalArgumentException("Invalid protocol [" + aProtocolEO.getProtocolId() + "]!");
				}
				isSelected = false;
			}
			else {
				List<BCnProtocolMassModificationProtocolInvalidReason> invalidReasonList = resolveProtocolMassModificationProtocolInvalidReasons(
						aProtocolMassOperationEO,
						itemOTO);
				if (!invalidReasonList.isEmpty()) {
					if (aValidateSelectableFlag) {
						throw new IllegalArgumentException(
								"It is not possible to select protocol [" + itemOTO.getProtocolId() + "] -" + invalidReasonList);
					}
					isSelected = false;
				}
			}
		}

		insertOrUpdateProtocolModificationDescriptorTransaction(
				protocolModificationDescriptorTransactionEO,
				aProtocolEO,
				aProtocolMassOperationEO,
				null,
				aTransactionEO,
				isSelected);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		validateTransaction(
				getSessionUser(),
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> updateAvailableProtocolMassModificationSelections(
						sessionUser,
						aProtocolMassOperationId, aTransactionId,
						(a) -> a == null || !a.isSelected(),
						aDataFilter, aProcessTask));

		return processId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void rollbackAvailableProtocolMassModificationProtocolTransaction(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		validateTransaction(
				getSessionUser(),
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getCreateProtocolModificationDescriptorsAsyncProcess(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {
		BCiSessionUser sessionUser = getSessionUser();
		String processId = getTransactionalAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> createProtocolModificationDescriptorsAsyncProcess(
						sessionUser,
						aProtocolMassOperationId,
						aTransactionId,
						aProcessTask));

		return processId;
	}

	private void createProtocolModificationDescriptorsAsyncProcess(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				aTransactionId,
				BCnTransactionContext.AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL,
				null,
				aProtocolMassOperationId);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);
		List<BCcProtocolModificationDescriptorTransactionEO> newProtocolModificationDescriptorTransactionList =
				protocolDAO.getProtocolModificationDescriptorTransactionList(aProtocolMassOperationId, aTransactionId);

		BCcProgressHolder progressHolder = aProcessTask != null
				? new BCcProgressHolder(aProcessTask, newProtocolModificationDescriptorTransactionList.size())
				: null;

		BCcDataModificationContext dataModificationContext = createModificationContext(aSessionUser);
		newProtocolModificationDescriptorTransactionList
				.forEach(e -> {
					if (e.isSelected()) {
						BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = new BCcProtocolModificationDescriptorEO();

						protocolModificationDescriptorEO.setProtocol(e.getProtocol());
						protocolModificationDescriptorEO.setProtocolMassOperation(e.getProtocolMassOperation());
						protocolModificationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.NONE);
						protocolModificationDescriptorEO.setProtocolChangeDate(null);
						protocolModificationDescriptorEO.setProtocolMassOperationDefinitionChangeDate(null);
						protocolModificationDescriptorEO.setDataConsistencyState(BCnProtocolOperationDataConsistencyState.UNKNOWN);
						protocolModificationDescriptorEO.setAddedAt(dataModificationContext.getModificationDate());
						protocolModificationDescriptorEO.setAddedBy(dataModificationContext.getModificationUser());

						protocolDAO.insertProtocolModificationDescriptor(protocolModificationDescriptorEO);
					}
					if (progressHolder != null) {
						progressHolder.update();
					}
					protocolDAO.deleteProtocolModificationDescriptorTransaction(e);
				});

		protocolDAO.flush();

		updateProtocolMassOperationDescriptorRelevantData(aSessionUser, protocolMassOperationEO);

		systemDAO.deleteTransaction(transactionEO);

	}

	private void prepareProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCcDataId protocolMassOperationId = aProtocolMassOperationEO.getProtocolMassOperationId();
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {
				createProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(aSessionUser, protocolMassOperationId);
			}
		});
	}

	private void createProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> BCsConcurrencyUtils.processedPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolModificationDescriptorIdList(
						aProtocolMassOperationId,
						true,
						aLastId,
						aRecordCount),
				aProtocolModificationDescriptorIdList -> scheduleProtocolMassModificationDataConsistencyTask(
						aSessionUser, aProtocolMassOperationId, aProtocolModificationDescriptorIdList),
				PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE * 2,
				PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE,
				getTransactionalConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND));
	}

	private void scheduleProtocolMassModificationDataConsistencyTask(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolModificationDescriptorIdList) {

		if (aProtocolModificationDescriptorIdList.size() > PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE) {
			List<List<BCcDataId>> partitionList = ListUtils.partition(
					aProtocolModificationDescriptorIdList,
					PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION_BUFFER_SIZE);
			for (List<BCcDataId> protocolModificationDescriptorIdList : partitionList) {
				ArrayList<BCcDataId> dataIds = new ArrayList<>(protocolModificationDescriptorIdList);

				getTaskManager().scheduleTask(
						aSessionUser,
						protocolMassModificationDataConsistencyStateCalculationTaskDetail,
						new BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter(
								aProtocolMassOperationId,
								dataIds));
			}
		}
		else {
			getTaskManager().scheduleTask(
					aSessionUser,
					protocolMassModificationDataConsistencyStateCalculationTaskDetail,
					new BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter(
							aProtocolMassOperationId,
							aProtocolModificationDescriptorIdList));
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public void deleteProtocolModificationDescriptors(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {
		deleteProtocolModificationDescriptors(getSessionUser(), aProtocolMassOperationId, aTransactionId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROTOCOL_MODIFICATION_DESCRIPTORS, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getDeleteProtocolModificationDescriptorsAsyncProcess(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		String processId = getTransactionalAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> deleteProtocolModificationDescriptors(sessionUser, aProtocolMassOperationId, aTransactionId, aProcessTask));

		return processId;
	}

	private void deleteProtocolModificationDescriptors(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_MODIFICATION_DESCRIPTOR,
				null,
				aProtocolMassOperationId);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);

		List<BCcProtocolModificationDescriptorTransactionEO> newProtocolModificationDescriptorTransactionList = protocolDAO.getProtocolModificationDescriptorTransactionList(
				aProtocolMassOperationId,
				aTransactionId);

		BCcProgressHolder progressHolder = aProcessTask != null
				? new BCcProgressHolder(aProcessTask, newProtocolModificationDescriptorTransactionList.size())
				: null;

		newProtocolModificationDescriptorTransactionList
				.forEach(e -> {
					if (e.isSelected() && (e.getProtocolModificationDescriptor() != null)) {
						protocolDAO.deleteProtocolModificationDescriptor(e.getProtocolModificationDescriptor());
					}
					if (progressHolder != null) {
						progressHolder.update();
					}
				});

		protocolDAO.flush();

		updateProtocolMassOperationDescriptorRelevantData(aSessionUser, protocolMassOperationEO);
	}

	private void updateProtocolMassOperationDescriptorRelevantData(
			BCiSessionUser aSessionUser,
			BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		updateProtocolMassOperationMarketMandants(aProtocolMassOperationEO);
		updateProtocolMassOperationCarModels(aProtocolMassOperationEO);

		prepareProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(aSessionUser, aProtocolMassOperationEO);

	}

	private void updateProtocolMassOperationMarketMandants(BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Collection<BCcProtocolMassOperationMarketMandantEO> invalidProtocolMassOperationMarketMandantCollection;

		if (BCnProtocolMassOperationGroupType.GLOBAL.equals(aProtocolMassOperationEO.getOperationType().getOperationGroupType())) {

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			Map<BCcDataId, BCcProtocolMassOperationMarketMandantEO> marketMandantMap =
					aProtocolMassOperationEO.getProtocolMassOperationMarketMandantCollection().stream()
							.collect(Collectors.toMap(
									protocolMassOperationMarketMandantEO -> protocolMassOperationMarketMandantEO.getMarketMandant().getMarketMandantId(),
									protocolMassOperationMarketMandantEO -> protocolMassOperationMarketMandantEO));

			List<BCcDataId> marketMandantIdList = protocolDAO.getProtocolModificationDescriptorMarketMandantIdList(
					aProtocolMassOperationEO.getProtocolMassOperationId());

			for (BCcDataId marketMandantId : marketMandantIdList) {

				BCcProtocolMassOperationMarketMandantEO protocolMassOperationMarketMandantEO = marketMandantMap.remove(marketMandantId);
				if (protocolMassOperationMarketMandantEO == null) {

					BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);

					BCcProtocolMassOperationMarketMandantEO newProtocolMassOperationMarketMandantEO = new BCcProtocolMassOperationMarketMandantEO();
					newProtocolMassOperationMarketMandantEO.setProtocolMassOperation(aProtocolMassOperationEO);
					newProtocolMassOperationMarketMandantEO.setMarketMandant(marketMandantEO);

					protocolDAO.insertProtocolMassOperationMarketMandant(newProtocolMassOperationMarketMandantEO);
				}
			}

			invalidProtocolMassOperationMarketMandantCollection = marketMandantMap.values();
		}
		else {

			invalidProtocolMassOperationMarketMandantCollection = new ArrayList<>(
					aProtocolMassOperationEO.getProtocolMassOperationMarketMandantCollection());
		}

		for (BCcProtocolMassOperationMarketMandantEO protocolMassOperationMarketMandantEO : invalidProtocolMassOperationMarketMandantCollection) {
			protocolDAO.deleteProtocolMassOperationMarketMandant(protocolMassOperationMarketMandantEO);
		}
	}

	private boolean updateProtocolMassOperationCarModels(BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		if (!BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(aProtocolMassOperationEO.getOperationType())) {
			return false;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolMassOperationEO.getProtocolMassOperationId(),
				LockMode.NONE);

		Map<BCcDataId, BCcProtocolMassModificationCarModelEO> protocolMassModificationCarModelMap =
				protocolUpdateMassModificationEO.getProtocolMassModificationCarModelCollection().stream()
						.collect(Collectors.toMap(
								protocolMassModificationCarModelEO -> protocolMassModificationCarModelEO.getCarModel().getCarModelId(),
								protocolMassModificationCarModelEO -> protocolMassModificationCarModelEO));

		BCcProtocolBaseConditionEO currentProtocolBaseConditionEO = protocolUpdateMassModificationEO.getProtocolBaseCondition();
		BCcProtocolBaseConditionEO previousProtocolBaseConditionEO = resolvePreviousProtocolBaseCondition(currentProtocolBaseConditionEO);

		Map<BCcDataId, BigDecimal> previousProtocolBaseCodnitionCarModelDiscountMap = null;
		Map<BCcDataId, BigDecimal> currentProtocolBaseConditionCarModelDiscountMap = null;
		if (previousProtocolBaseConditionEO != null) {

			previousProtocolBaseCodnitionCarModelDiscountMap = previousProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
					.collect(Collectors.toMap(
							e -> e.getCarModel().getCarModelId(),
							aProtocolBaseConditionCarModelEO -> BCsCommonUtils.coalesce(
									aProtocolBaseConditionCarModelEO.getDefaultDiscount(),
									BigDecimal.ZERO)));

			currentProtocolBaseConditionCarModelDiscountMap = currentProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
					.collect(Collectors.toMap(
							e -> e.getCarModel().getCarModelId(),
							aProtocolBaseConditionCarModelEO -> BCsCommonUtils.coalesce(
									aProtocolBaseConditionCarModelEO.getDefaultDiscount(),
									BigDecimal.ZERO)));
		}

		Map<BCcDataId, Boolean> currentProtocolBaseConditionCarModelMap =
				currentProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
						.map(e -> e.getCarModel().getCarModelId())
						.collect(Collectors.toMap(carModelId -> carModelId, carModelId -> true));

		List<BCcDataId> protocolModificationDescriptorCarModelIdList = protocolDAO.getProtocolModificationDescriptorCarModelIdList(
				protocolUpdateMassModificationEO.getProtocolMassOperationId(),
				BCcDateRange.of(null, protocolUpdateMassModificationEO.getValidSince()),
				BCcDateRange.of(protocolUpdateMassModificationEO.getValidSince(), null));

		for (BCcDataId carModelId : protocolModificationDescriptorCarModelIdList) {
			currentProtocolBaseConditionCarModelMap.putIfAbsent(carModelId, false);
		}

		boolean dataChanged = false;
		for (Map.Entry<BCcDataId, Boolean> carModelEntry : currentProtocolBaseConditionCarModelMap.entrySet()) {

			BCcDataId carModelId = carModelEntry.getKey();
			boolean protocolBaseConditionExists = carModelEntry.getValue();
			boolean previousProtocolBaseConditionCarModelExists =
					previousProtocolBaseConditionEO != null && previousProtocolBaseCodnitionCarModelDiscountMap.containsKey(carModelId);
			boolean protocolBaseConditionDiscountChanged =
					previousProtocolBaseCodnitionCarModelDiscountMap != null && !BCsCommonUtils.bigDecimalsEqual(
							previousProtocolBaseCodnitionCarModelDiscountMap.get(carModelId),
							currentProtocolBaseConditionCarModelDiscountMap.get(carModelId));

			BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = protocolMassModificationCarModelMap.remove(carModelId);
			if (protocolMassModificationCarModelEO == null) {

				BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

				BCcProtocolMassModificationCarModelEO newProtocolMassModificationCarModelEO = new BCcProtocolMassModificationCarModelEO();
				newProtocolMassModificationCarModelEO.setProtocolMassOperation(protocolUpdateMassModificationEO);
				newProtocolMassModificationCarModelEO.setCarModel(carModelEO);
				/* HPTASK roman.kunovsky 25.09.2024 20:37 calculate the sort order */
				newProtocolMassModificationCarModelEO.setSortOrder(0);

				updateProtocolMassModificationCarModelDataWithDefault(
						newProtocolMassModificationCarModelEO,
						protocolBaseConditionExists,
						previousProtocolBaseConditionCarModelExists,
						protocolBaseConditionDiscountChanged);

				protocolDAO.insertProtocolMassModificationCarModel(newProtocolMassModificationCarModelEO);

				dataChanged = true;
			}
			else if (!validateProtocolMassModificationCarModel(protocolMassModificationCarModelEO, protocolBaseConditionExists)) {

				updateProtocolMassModificationCarModelDataWithDefault(
						protocolMassModificationCarModelEO,
						protocolBaseConditionExists,
						previousProtocolBaseConditionCarModelExists,
						protocolBaseConditionDiscountChanged);

				dataChanged = true;
			}
		}

		if (!protocolMassModificationCarModelMap.isEmpty()) {
			dataChanged = true;
		}

		for (BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO : protocolMassModificationCarModelMap.values()) {
			protocolDAO.deleteProtocolMassModificationCarModel(protocolMassModificationCarModelEO);
		}

		if (dataChanged) {
			aProtocolMassOperationEO.setDefinitionChangeDate(BCsDateTimeUtils.createCurrentDate());
		}

		return dataChanged;
	}

	private boolean validateProtocolMassModificationCarModel(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			boolean aProtocolBaseConditionExists) {

		boolean valid = validateProtocolMassModificationCarModelUpdateRule(
				aProtocolMassModificationCarModelEO.getCarModelUpdateRule(),
				aProtocolBaseConditionExists);

		if (!valid) {
			return false;
		}

		valid = validateProtocolMassModificationCarModelDiscountBasisType(
				aProtocolMassModificationCarModelEO.getCarModelUpdateRule(),
				aProtocolMassModificationCarModelEO.getDiscountBasisType(),
				aProtocolBaseConditionExists);

		if (!valid) {
			return false;
		}

		valid = validateProtocolMassModificationCarModelDiscount(
				aProtocolMassModificationCarModelEO.getDiscountBasisType(),
				aProtocolMassModificationCarModelEO.getDiscount());

		return valid;
	}

	private boolean validateProtocolMassModificationCarModelUpdateRule(
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule,
			boolean aProtocolBaseConditionExists) {

		List<BCnProtocolMassModificationCarModelUpdateRule> availableCarModelUpdateRuleList = resolveAvailableProtocolMassModificationCarModelUpdateRuleList(
				aProtocolBaseConditionExists);

		return availableCarModelUpdateRuleList.contains(aCarModelUpdateRule);
	}

	private boolean validateProtocolMassModificationCarModelDiscountBasisType(
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule,
			BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType,
			boolean aProtocolBaseConditionExists) {

		List<BCnProtocolMassModificationCarModelDiscountBasisType> availableDiscountBasisTypeList = resolveAvailableMassModificationDiscountBasisTypeList(
				aProtocolBaseConditionExists,
				aCarModelUpdateRule);

		return (availableDiscountBasisTypeList.isEmpty() || availableDiscountBasisTypeList.contains(aDiscountBasisType))
				&& (!availableDiscountBasisTypeList.isEmpty() || aDiscountBasisType == null);
	}

	private boolean validateProtocolMassModificationCarModelDiscount(
			BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType,
			BigDecimal aDiscount) {

		boolean validDiscount = (aDiscountBasisType != null || aDiscount == null)
				&& (!BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE.equals(aDiscountBasisType) || aDiscount != null);

		if (!validDiscount) {
			return false;
		}

		if (aDiscount != null) {
			BigDecimal minValue = resolveProtocolMassModificationCarModelMinimalDiscount(aDiscountBasisType);
			BigDecimal maxValue = BCsCommonConsts.MAXIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT;

			validDiscount = aDiscount.compareTo(minValue) >= 0 && aDiscount.compareTo(maxValue) <= 0;
		}

		return validDiscount;
	}

	private BigDecimal resolveProtocolMassModificationCarModelMinimalDiscount(
			BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType) {

		if (BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE.equals(aDiscountBasisType)) {
			return BCsCommonConsts.MINIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ABSOLUTE_DISCOUNT;
		}
		else {
			return BCsCommonConsts.MINIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT;
		}
	}

	private void updateProtocolMassModificationCarModelDataWithDefault(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			boolean aProtocolBaseConditionExist,
			boolean aPreviousProtocolBaseConditionCarModelExist,
			boolean aProtocolBaseConditionDiscountChanged) {

		updateProtocolMassModificationCarModelDataWithDefault(
				aProtocolBaseConditionExist,
				aPreviousProtocolBaseConditionCarModelExist,
				aProtocolBaseConditionDiscountChanged,
				aProtocolMassModificationCarModelEO::setCarModelUpdateRule,
				aProtocolMassModificationCarModelEO::setDiscountBasisType,
				aProtocolMassModificationCarModelEO::setDiscount);
	}

	private void updateProtocolMassModificationCarModelDataWithDefault(
			boolean aProtocolBaseConditionExist,
			boolean aPreviousProtocolBaseConditionCarModelExist,
			boolean aProtocolBaseConditionDiscountChanged,
			Consumer<BCnProtocolMassModificationCarModelUpdateRule> aCarModelUpdateRuleModifier,
			Consumer<BCnProtocolMassModificationCarModelDiscountBasisType> aDiscountBasisTypeModifier,
			Consumer<BigDecimal> aDiscountModifier) {

		BCnProtocolMassModificationCarModelUpdateRule defaultCarModelUpdateRule;
		if (aProtocolBaseConditionExist) {
			if (aPreviousProtocolBaseConditionCarModelExist) {
				defaultCarModelUpdateRule = aProtocolBaseConditionDiscountChanged
						? BCnProtocolMassModificationCarModelUpdateRule.REPLACE
						: BCnProtocolMassModificationCarModelUpdateRule.NONE;
			}
			else {
				defaultCarModelUpdateRule = BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE;
			}
		}
		else {
			defaultCarModelUpdateRule = BCnProtocolMassModificationCarModelUpdateRule.TERMINATE;
		}

		aCarModelUpdateRuleModifier.accept(defaultCarModelUpdateRule);

		updateProtocolMassModificationCarModelDiscountBasisTypeWitDefault(
				defaultCarModelUpdateRule,
				aDiscountBasisTypeModifier,
				aDiscountModifier);
	}

	private void updateProtocolMassModificationCarModelDiscountBasisTypeWitDefault(
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule,
			Consumer<BCnProtocolMassModificationCarModelDiscountBasisType> aDiscountBasisTypeModifier,
			Consumer<BigDecimal> aDiscountModifier) {

		BCnProtocolMassModificationCarModelDiscountBasisType defaultDiscountBasisType;
		if (BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(aCarModelUpdateRule)
				|| BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(aCarModelUpdateRule)) {

			defaultDiscountBasisType = null;
		}
		else {
			defaultDiscountBasisType = BCnProtocolMassModificationCarModelDiscountBasisType.PROTOCOL_BASE_CONDITION;
		}

		aDiscountBasisTypeModifier.accept(defaultDiscountBasisType);

		updateProtocolMassModificationCarModelDiscountWithDefault(defaultDiscountBasisType, aDiscountModifier);
	}

	private void updateProtocolMassModificationCarModelDiscountWithDefault(
			BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType,
			Consumer<BigDecimal> aDiscountModifier) {

		BigDecimal defaultDiscount =
				aDiscountBasisType != null && !BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(aDiscountBasisType)
						? BigDecimal.ZERO
						: null;

		aDiscountModifier.accept(defaultDiscount);
	}

	private BCcProtocolBaseConditionEO resolvePreviousProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO previousProtocolBaseCondition = protocolDAO.findLastReleasedProtocolBaseCondition(
				aProtocolBaseConditionEO.getProtocolType().getProtocolTypeId(),
				normalizeValidUntil(aProtocolBaseConditionEO.getValidSince(), -1));

		return previousProtocolBaseCondition;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassModificationCarModelBrowseViewOTO getProtocolMassModificationCarModelBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		validateTransaction(
				sessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		List<BCiProtocolMassModificationCarModelFlatItemOTO> flatDataList = protocolDAO.getProtocolMassModificationCarModelFlatItemList(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilterITO);
		List<BCiProtocolMassModificationCarModelItemOTO> dataList = flatDataList.stream()
				.map(e -> convertProtocolMassModificationCarModelItem(
						sessionUser,
						aTransactionId,
						e,
						e.getProtocolBaseConditionCarModelId() != null))
				.collect(Collectors.toList());

		Long dataCount = protocolDAO.getProtocolMassModificationCarModelFlatItemCount(aProtocolMassOperationId, aTransactionId, aDataFilterITO);

		BCnPermissionLevel protocolMassModificationCarModelListExportPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCarModelListExportPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);
		BCnPermissionLevel protocolMassModificationCarModelModificationPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCarModelModificationPermissionLevel(
				sessionUser,
				aProtocolMassOperationId);

		BCiProtocolMassModificationCarModelBrowseViewOTO browseViewOTO = protocolMassOperationTOHelper.fillProtocolMassModificationCarModelBrowseViewOTO(
				new BCcgdProtocolMassModificationCarModelBrowseViewOTO(),
				dataList,
				dataCount,
				protocolMassModificationCarModelListExportPermissionLevel,
				protocolMassModificationCarModelModificationPermissionLevel);

		return browseViewOTO;
	}

	private BCiProtocolMassModificationCarModelItemOTO convertProtocolMassModificationCarModelItem(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiProtocolMassModificationCarModelFlatItemOTO aProtocolMassModificationCarModelFlatItemOTO,
			boolean aProtocolBaseConditionExists) {

		if (aProtocolMassModificationCarModelFlatItemOTO == null) {
			return null;
		}

		List<BCnProtocolMassModificationCarModelUpdateRule> availableCarModelUpdateRuleList = resolveAvailableProtocolMassModificationCarModelUpdateRuleList(
				aProtocolBaseConditionExists);
		BCnPermissionLevel carModelUpdateRuleModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelUpdateRuleModificationPermissionLevel(
						aSessionUser,
						aProtocolMassModificationCarModelFlatItemOTO.getProtocolMassModificationCarModelId(),
						aTransactionId);
		BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO carModelUpdateRuleOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationCarModelUpdateRuleCellValueOTO(
						new BCcgdProtocolMassModificationCarModelUpdateRuleCellValueOTO(),
						aProtocolMassModificationCarModelFlatItemOTO.getCarModelUpdateRule(),
						null,
						!BCsObjectUtils.objectsEqual(
								aProtocolMassModificationCarModelFlatItemOTO.getOriginalCarModelUpdateRule(),
								aProtocolMassModificationCarModelFlatItemOTO.getModifiedCarModelUpdateRule()),
						availableCarModelUpdateRuleList,
						aProtocolMassModificationCarModelFlatItemOTO.getCarModelUpdateRuleChangeDate(),
						carModelUpdateRuleModificationPermissionLevel);

		List<BCnProtocolMassModificationCarModelDiscountBasisType> availableDiscountBasisTypeList = resolveAvailableMassModificationDiscountBasisTypeList(
				aProtocolBaseConditionExists,
				aProtocolMassModificationCarModelFlatItemOTO.getModifiedCarModelUpdateRule());
		BCnPermissionLevel discountBasisTypeModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel(
						aSessionUser,
						aProtocolMassModificationCarModelFlatItemOTO.getProtocolMassModificationCarModelId(),
						aTransactionId);
		BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO discountBasisTypeOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO(
						new BCcgdProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO(),
						aProtocolMassModificationCarModelFlatItemOTO.getDiscountBasisType(),
						null,
						!BCsObjectUtils.objectsEqual(
								aProtocolMassModificationCarModelFlatItemOTO.getOriginalDiscountBasisType(),
								aProtocolMassModificationCarModelFlatItemOTO.getModifiedDiscountBasisType()),
						availableDiscountBasisTypeList,
						aProtocolMassModificationCarModelFlatItemOTO.getDiscountBasisTypeChangeDate(),
						discountBasisTypeModificationPermissionLevel);

		/* HPTASK simon.kohout 12.06.2024 11:09 extract to private method and reuse in validation */
		boolean isDiscountMandatory = BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE.equals(
				aProtocolMassModificationCarModelFlatItemOTO.getDiscountBasisType());
		BCnPermissionLevel discountModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountModificationPermissionLevel(
						aSessionUser,
						aProtocolMassModificationCarModelFlatItemOTO.getProtocolMassModificationCarModelId(),
						aTransactionId);
		BCiProtocolMassModificationCarModelDiscountCellValueOTO discountOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationCarModelDiscountCellValueOTO(
						new BCcgdProtocolMassModificationCarModelDiscountCellValueOTO(),
						aProtocolMassModificationCarModelFlatItemOTO.getDiscount(),
						null,
						!BCsObjectUtils.objectsEqual(
								aProtocolMassModificationCarModelFlatItemOTO.getOriginalDiscount(),
								aProtocolMassModificationCarModelFlatItemOTO.getModifiedDiscount()),
						resolveProtocolMassModificationCarModelMinimalDiscount(
								aProtocolMassModificationCarModelFlatItemOTO.getModifiedDiscountBasisType()),
						BCsCommonConsts.MAXIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT,
						isDiscountMandatory,
						aProtocolMassModificationCarModelFlatItemOTO.getDiscountChangeDate(),
						discountModificationPermissionLevel);

		BCnPermissionLevel protocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel(
				aSessionUser,
				aProtocolMassModificationCarModelFlatItemOTO.getProtocolMassModificationCarModelId(),
				aTransactionId);

		BCiProtocolMassModificationCarModelItemOTO protocolMassModificationCarModelItemOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationCarModelItemOTO(
						new BCcgdProtocolMassModificationCarModelItemOTO(),
						aProtocolMassModificationCarModelFlatItemOTO,
						carModelUpdateRuleOTO,
						discountBasisTypeOTO,
						discountOTO,
						protocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel);

		return protocolMassModificationCarModelItemOTO;
	}

	private List<BCnProtocolMassModificationCarModelUpdateRule> resolveAvailableProtocolMassModificationCarModelUpdateRuleList(boolean aProtocolBaseConditionExists) {

		List<BCnProtocolMassModificationCarModelUpdateRule> availableCarModelUpdateRuleList;
		if (aProtocolBaseConditionExists) {
			availableCarModelUpdateRuleList = Arrays.asList(
					BCnProtocolMassModificationCarModelUpdateRule.REPLACE,
					BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE,
					BCnProtocolMassModificationCarModelUpdateRule.CREATE,
					BCnProtocolMassModificationCarModelUpdateRule.NONE);
		}
		else {
			availableCarModelUpdateRuleList = Arrays.asList(
					BCnProtocolMassModificationCarModelUpdateRule.TERMINATE,
					BCnProtocolMassModificationCarModelUpdateRule.NONE);
		}
		return availableCarModelUpdateRuleList;
	}

	private List<BCnProtocolMassModificationCarModelDiscountBasisType> resolveAvailableMassModificationDiscountBasisTypeList(
			boolean aProtocolBaseConditionExists,
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule) {

		List<BCnProtocolMassModificationCarModelDiscountBasisType> availableDiscountBasisTypeList;
		if (aProtocolBaseConditionExists && !BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(aCarModelUpdateRule)) {
			availableDiscountBasisTypeList = Arrays.asList(
					BCnProtocolMassModificationCarModelDiscountBasisType.PROTOCOL_BASE_CONDITION,
					BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT,
					BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE);
		}
		else {
			availableDiscountBasisTypeList = Collections.emptyList();
		}
		return availableDiscountBasisTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolMassModificationCarModelGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCnProtocolMassModificationCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public String getProtocolMassModificationCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aDataFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createProtocolMassModificationCarModelRuleBrowseExport(
				sessionUser,
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilterITO,
				aProcessTask));

		return pId;
	}

	private BCcDataId createProtocolMassModificationCarModelRuleBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask
	) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateTransaction(
				aSessionUser,
				aTransactionId,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getProtocolMassModificationCarModelFlatItemList(
						aProtocolMassOperationId,
						aTransactionId,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCcDataId startProtocolMassModificationCarModelTransaction(
			BCcDataId aProtocolMassOperationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		return transactionEO.getTransactionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelUpdateRule(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModelUpdateRule aProtocolMassModificationCarModelUpdateRule) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolMassModificationCarModelUpdateRuleModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelUpdateRuleModificationPermissionLevel(
						sessionUser,
						aProtocolMassModificationCarModelId,
						aTransactionId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolMassModificationCarModelUpdateRuleModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify an update rule of the protocol mass modification car model!");
		}

		BCiProtocolMassModificationCarModelModificationResultOTO protocolMassModificationCarModelModificationResultOTO =
				modifyProtocolMassModificationCarModelValue(
						sessionUser,
						aProtocolMassOperationId,
						aProtocolMassModificationCarModelId,
						aTransactionId,
						(aProtocolMassModificationCarModelTransactionEO, aProtocolBaseConditionExists) -> {

							boolean updateRuleValid = validateProtocolMassModificationCarModelUpdateRule(
									aProtocolMassModificationCarModelUpdateRule,
									aProtocolBaseConditionExists);
							if (!updateRuleValid) {
								throw new IllegalArgumentException(
										"An update rule of the protocol mass modification car model can't be modified to an unavailable value ["
												+ aProtocolMassModificationCarModelUpdateRule + "]!");
							}
							aProtocolMassModificationCarModelTransactionEO.setCarModelUpdateRule(aProtocolMassModificationCarModelUpdateRule);

							boolean discountBasisTypeValid = validateProtocolMassModificationCarModelDiscountBasisType(
									aProtocolMassModificationCarModelUpdateRule,
									aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType(),
									aProtocolBaseConditionExists);
							if (!discountBasisTypeValid) {
								updateProtocolMassModificationCarModelDiscountBasisTypeWitDefault(
										aProtocolMassModificationCarModelUpdateRule,
										aProtocolMassModificationCarModelTransactionEO::setDiscountBasisType,
										aProtocolMassModificationCarModelTransactionEO::setDiscount);
							}
						});

		return protocolMassModificationCarModelModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelDiscountBasisType(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModelDiscountBasisType aProtocolMassModificationCarModelDiscountBasisType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel(
						sessionUser,
						aProtocolMassModificationCarModelId,
						aTransactionId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify a discount basis type of the protocol mass modification car model!");
		}

		BCiProtocolMassModificationCarModelModificationResultOTO protocolMassModificationCarModelModificationResultOTO =
				modifyProtocolMassModificationCarModelValue(
						sessionUser,
						aProtocolMassOperationId,
						aProtocolMassModificationCarModelId,
						aTransactionId,
						(aProtocolMassModificationCarModelTransactionEO, aProtocolBaseConditionExists) -> {

							boolean discountBasisTypeValid = validateProtocolMassModificationCarModelDiscountBasisType(
									aProtocolMassModificationCarModelTransactionEO.getCarModelUpdateRule(),
									aProtocolMassModificationCarModelDiscountBasisType,
									aProtocolBaseConditionExists);
							if (!discountBasisTypeValid) {
								throw new IllegalArgumentException(
										"A discount basis type of the protocol mass modification car model can't be modified to an unavailable value ["
												+ aProtocolMassModificationCarModelDiscountBasisType + "]!");
							}
							aProtocolMassModificationCarModelTransactionEO.setDiscountBasisType(aProtocolMassModificationCarModelDiscountBasisType);

							boolean discountValid = validateProtocolMassModificationCarModelDiscount(
									aProtocolMassModificationCarModelDiscountBasisType,
									aProtocolMassModificationCarModelTransactionEO.getDiscount());
							if (!discountValid) {
								updateProtocolMassModificationCarModelDiscountWithDefault(
										aProtocolMassModificationCarModelDiscountBasisType,
										aProtocolMassModificationCarModelTransactionEO::setDiscount);
							}

							updateProtocolMassModificationCarModelDiscountReferenceTransactionData(aProtocolMassModificationCarModelTransactionEO);
						});

		return protocolMassModificationCarModelModificationResultOTO;
	}

	private void updateProtocolMassModificationCarModelDiscountReferenceTransactionData(BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO) {

		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = aProtocolMassModificationCarModelTransactionEO.getProtocolMassModificationCarModel();
		BCcTransactionEO transactionEO = aProtocolMassModificationCarModelTransactionEO.getTransaction();
		BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType();
		boolean isDiscountReferenceSupported = resolveIsProtocolMassModificationCarModelDiscountReferenceSupported(discountBasisType);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> protocolMassModificationCarModelDiscountReferenceTransactionList = protocolDAO.getProtocolMassModificationCarModelDiscountReferenceTransactionList(
				protocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
				transactionEO.getTransactionId());

		if (!isDiscountReferenceSupported) {
			if (protocolMassModificationCarModelDiscountReferenceTransactionList.isEmpty()
					&& protocolMassModificationCarModelEO.getReferencedProtocolMassModificationCarModelDiscountReferenceCollection().isEmpty()) {
				return;
			}
			if (!protocolMassModificationCarModelDiscountReferenceTransactionList.isEmpty()) {
				protocolMassModificationCarModelDiscountReferenceTransactionList.forEach(e -> {
					e.setDeleted(true);
					e.setSelected(false);
					e.setPriority(null);
					e.setDiscount(null);
				});
				return;
			}

			for (BCcProtocolMassModificationCarModelDiscountReferenceEO protocolMassModificationCarModelDiscountReferenceEO : protocolMassModificationCarModelEO.getReferencedProtocolMassModificationCarModelDiscountReferenceCollection()) {
				BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO protocolMassModificationCarModelDiscountReferenceTransactionEO = new BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO();
				fillProtocolMassModificationCarModelDiscountReferenceTransaction(
						protocolMassModificationCarModelDiscountReferenceTransactionEO,
						protocolMassModificationCarModelEO,
						protocolMassModificationCarModelDiscountReferenceEO.getReferenceCarModel(),
						transactionEO,
						protocolMassModificationCarModelDiscountReferenceEO.getReferenceType(),
						protocolMassModificationCarModelDiscountReferenceEO.getSortOrder(),
						false,
						null,
						null,
						true,
						protocolMassModificationCarModelDiscountReferenceEO.getChangeDate());

				protocolDAO.insertProtocolMassModificationCarModelDiscountReferenceTransaction(
						protocolMassModificationCarModelDiscountReferenceTransactionEO);
			}

			return;
		}

		if (protocolMassModificationCarModelDiscountReferenceTransactionList.isEmpty()
				&& !protocolMassModificationCarModelEO.getReferencedProtocolMassModificationCarModelDiscountReferenceCollection().isEmpty()) {
			return;
		}
		if (!protocolMassModificationCarModelDiscountReferenceTransactionList.isEmpty()) {
			protocolMassModificationCarModelDiscountReferenceTransactionList.forEach(e -> e.setDeleted(false));
			return;
		}

		BCcProtocolUpdateMassModificationEO protocolMassOperationEO = protocolMassModificationCarModelEO.getProtocolMassOperation();
		int overlappedCarModelSortOrder = 0;
		int notOverlappedCarModelSortOrder = 0;
		for (BCcProtocolMassModificationCarModelEO referenceCarModelEO : protocolMassOperationEO.getProtocolMassModificationCarModelCollection()) {

			boolean carModelsOverlapping = resolveCarModelsOverlapping(protocolMassModificationCarModelEO, referenceCarModelEO);
			BCnProtocolMassModificationCarModelReferenceType referenceType;
			int sortOrder;
			if (carModelsOverlapping) {
				referenceType = BCnProtocolMassModificationCarModelReferenceType.OVERLAPPED_CAR_MODEL;
				overlappedCarModelSortOrder++;
				sortOrder = overlappedCarModelSortOrder;
			}
			else {
				referenceType = BCnProtocolMassModificationCarModelReferenceType.NOT_OVERLAPPED_CAR_MODEL;
				notOverlappedCarModelSortOrder++;
				sortOrder = notOverlappedCarModelSortOrder;
			}

			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO protocolMassModificationCarModelDiscountReferenceTransactionEO = new BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO();
			fillProtocolMassModificationCarModelDiscountReferenceTransaction(
					protocolMassModificationCarModelDiscountReferenceTransactionEO,
					protocolMassModificationCarModelEO,
					referenceCarModelEO,
					transactionEO,
					referenceType,
					sortOrder,
					false,
					null,
					null,
					false,
					null);

			protocolDAO.insertProtocolMassModificationCarModelDiscountReferenceTransaction(
					protocolMassModificationCarModelDiscountReferenceTransactionEO);
		}
	}

	private boolean resolveIsProtocolMassModificationCarModelDiscountReferenceSupported(BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType) {
		return BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(aDiscountBasisType);
	}

	private boolean resolveCarModelsOverlapping(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolMassModificationCarModelEO aOtherProtocolMassModificationCarModelEO) {

		BCcCarModelEO carModelEO = aProtocolMassModificationCarModelEO.getCarModel();
		BCcCarModelEO otherCarModelEO = aOtherProtocolMassModificationCarModelEO.getCarModel();
		if (BCsObjectUtils.objectsEqual(carModelEO, otherCarModelEO)) {
			return true;
		}

		List<BCcDataId> overlappingCarModelIdList = carCoreService.validateCarModelSet(List.of(
				carModelEO.getCarModelId(),
				otherCarModelEO.getCarModelId()), false);
		return !overlappingCarModelIdList.isEmpty();
	}

	private void fillProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO aProtocolMassModificationCarModelDiscountReferenceTransactionEO,
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolMassModificationCarModelEO aReferenceCarModelEO,
			BCcTransactionEO aTransactionEO,
			BCnProtocolMassModificationCarModelReferenceType aReferenceType,
			Integer aSortOrder,
			boolean aIsSelected,
			BigDecimal aDiscount,
			Integer aPriority,
			boolean aIsDeleted,
			Date aOriginalChangeDate) {

		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setProtocolMassOperationCarModel(aProtocolMassModificationCarModelEO);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setReferenceCarModel(aReferenceCarModelEO);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setTransaction(aTransactionEO);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setReferenceType(aReferenceType);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setSortOrder(aSortOrder);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setSelected(aIsSelected);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setDiscount(aDiscount);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setPriority(aPriority);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setDeleted(aIsDeleted);
		aProtocolMassModificationCarModelDiscountReferenceTransactionEO.setOriginalChangeDate(aOriginalChangeDate);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelDiscount(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId,
			BigDecimal aDiscount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel protocolMassModificationCarModelDiscountModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountModificationPermissionLevel(
						sessionUser,
						aProtocolMassModificationCarModelId,
						aTransactionId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolMassModificationCarModelDiscountModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify a discount of the protocol mass modification car model!");
		}

		BCiProtocolMassModificationCarModelModificationResultOTO protocolMassModificationCarModelModificationResultOTO =
				modifyProtocolMassModificationCarModelValue(
						sessionUser,
						aProtocolMassOperationId,
						aProtocolMassModificationCarModelId,
						aTransactionId,
						(aProtocolMassModificationCarModelTransactionEO, aProtocolBaseConditionExists) -> {

							boolean discountValid = validateProtocolMassModificationCarModelDiscount(
									aProtocolMassModificationCarModelTransactionEO.getDiscountBasisType(),
									aDiscount);
							if (!discountValid) {
								throw new IllegalArgumentException(
										"A discount of the protocol mass modification car model can't be modified to an invalid value [" + aDiscount + "]!");
							}
							aProtocolMassModificationCarModelTransactionEO.setDiscount(aDiscount);
						});

		return protocolMassModificationCarModelModificationResultOTO;
	}

	private BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelValue(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId,
			BiConsumer<BCcProtocolMassModificationCarModelTransactionEO, Boolean> aProtocolMassModificationCarModelValueUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(
				aSessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		protocolDAO.flush();
		BCcProtocolMassModificationCarModelTransactionEO protocolMassModificationCarModelTransactionEO =
				protocolDAO.findProtocolMassModificationCarModelTransaction(
						aProtocolMassModificationCarModelId,
						aTransactionId);
		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = protocolDAO.getProtocolMassModificationCarModel(
				aProtocolMassModificationCarModelId,
				LockMode.NONE);

		BCcProtocolBaseConditionEO protocolBaseConditionEO =
				protocolMassModificationCarModelEO.getProtocolMassOperation().getProtocolBaseCondition();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel = protocolDAO.findProtocolBaseConditionCarModel(
				protocolBaseConditionEO.getProtocolBaseConditionId(),
				protocolMassModificationCarModelEO.getCarModel().getCarModelId());

		if (protocolMassModificationCarModelTransactionEO == null) {

			protocolMassModificationCarModelTransactionEO = new BCcProtocolMassModificationCarModelTransactionEO();
			protocolMassModificationCarModelTransactionEO.setTransaction(transactionEO);
			protocolMassModificationCarModelTransactionEO.setOriginalChangeDate(protocolMassModificationCarModelEO.getChangeDate());
			protocolMassModificationCarModelTransactionEO.setProtocolMassModificationCarModel(protocolMassModificationCarModelEO);

			protocolMassModificationCarModelTransactionEO.setCarModelUpdateRule(protocolMassModificationCarModelEO.getCarModelUpdateRule());
			protocolMassModificationCarModelTransactionEO.setDiscountBasisType(protocolMassModificationCarModelEO.getDiscountBasisType());
			protocolMassModificationCarModelTransactionEO.setDiscount(protocolMassModificationCarModelEO.getDiscount());

			protocolMassModificationCarModelTransactionEO = protocolDAO.insertProtocolMassModificationCarModelTransaction(
					protocolMassModificationCarModelTransactionEO);
		}

		validateTransactionOptimisticLocking(
				protocolMassModificationCarModelEO,
				protocolMassModificationCarModelTransactionEO.getOriginalChangeTimestamp());

		aProtocolMassModificationCarModelValueUpdater.accept(
				protocolMassModificationCarModelTransactionEO,
				protocolBaseConditionCarModel != null);

		protocolDAO.flush();

		BCiProtocolMassModificationCarModelModificationResultOTO protocolMassModificationCarModelModificationResultOTO =
				resolveProtocolMassModificationCarModelModificationResult(
						aSessionUser,
						protocolMassModificationCarModelEO,
						transactionEO);

		return protocolMassModificationCarModelModificationResultOTO;
	}

	private BCiProtocolMassModificationCarModelModificationResultOTO resolveProtocolMassModificationCarModelModificationResult(
			BCiSessionUser aSessionUser,
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcTransactionEO aTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiProtocolMassModificationCarModelFlatItemOTO protocolMassModificationCarModelFlatItemOTO =
				protocolDAO.getProtocolMassModificationCarModelFlatItem(
						aProtocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
						aTransactionEO.getTransactionId());

		BCiProtocolMassModificationCarModelItemOTO protocolMassModificationCarModelItemOTO = convertProtocolMassModificationCarModelItem(
				aSessionUser,
				aTransactionEO.getTransactionId(),
				protocolMassModificationCarModelFlatItemOTO,
				protocolMassModificationCarModelFlatItemOTO.getProtocolBaseConditionCarModelId() != null);

		BCiProtocolMassModificationCarModelModificationResultOTO protocolMassModificationCarModelModificationResultOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationCarModelModificationResultOTO(
						new BCcgdProtocolMassModificationCarModelModificationResultOTO(),
						protocolMassModificationCarModelItemOTO);

		return protocolMassModificationCarModelModificationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceDataOTO getProtocolMassModificationCarModelDiscountReferenceData(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId) {

		/* HPTASK simon.kohout 27.09.2024 16:37 implement test */

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel protocolMassModificationCarModelDiscountModificationPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel(
						sessionUser,
						aProtocolMassModificationCarModelId,
						aTransactionId);

		if (!BCnPermissionLevel.ENABLED.equals(protocolMassModificationCarModelDiscountModificationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to modify a discount of the protocol mass modification car model!");
		}

		if (aTransactionId != null) {
			validateTransaction(
					sessionUser,
					aTransactionId,
					BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
					null,
					aProtocolMassOperationId);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = protocolDAO.getProtocolMassModificationCarModel(
				aProtocolMassModificationCarModelId,
				LockMode.NONE);

		BCnPermissionLevel protocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel = protocolSecurityResolver.resolveProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel(
				sessionUser,
				protocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
				aTransactionId);

		BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO protocolMassModificationCarModelDiscountReferenceDataOTO = protocolMassOperationTOHelper.fillProtocolMassModificationCarModelDiscountReferenceDataOTO(
				new BCcgdProtocolMassModificationCarModelDiscountReferenceDataOTO(),
				protocolMassModificationCarModelEO,
				protocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel);
		return protocolMassModificationCarModelDiscountReferenceDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO getProtocolMassModificationCarModelDiscountReferenceBrowseView(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType) {
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyProtocolMassModificationCarModelDiscountReferenceGridConfiguration(
			BCcDataId aProtocolMassModificationCarModelId,
			BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType,
			BCnProtocolMassModificationCarModeDiscountReferenceGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getProtocolMassModificationCarModelDiscountReferenceBrowseExportAsyncProcess(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType,
			BCiExportDataFilterITO<?> aDataFilterITO) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId startProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aParentTransactionId) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO selectProtocolMassModificationCarModelDiscountReference(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aReferenceCarModelId,
			BCcDataId aPreviousReferenceId, BCcDataId aParentTransactionId,
			BCcDataId aTransactionId) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO deselectProtocolMassModificationCarModelDiscountReference(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aReferenceCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO modifyProtocolMassModificationCarModelDiscountReferenceDiscount(
			BCcDataId aProtocolMassModificationCarModelId, BCcDataId aReferenceCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId,
			BigDecimal aDiscount) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO modifyProtocolMassModificationCarModelDiscountReferenceSortOrder(
			BCcDataId aProtocolMassModificationCarModelId, BCcDataId aReferenceCarModelId,
			BCcDataId aPreviousReferenceId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_DATA, paramName = PROTOCOL_MODIFICATION_CAR_MODEL_ID_PARAM_NAME)
	public BCiProtocolMassModificationCarModelModificationResultOTO commitProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aReferenceCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId) {
		return null;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void rollbackProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aReferenceCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId) {

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL, paramName = PROTOCOL_MASS_OPERATION_ID_PARAM_NAME)
	public BCiProtocolMassOperationModificationResultOTO commitProtocolMassModificationCarModelTransaction(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassOperationId,
				LockMode.PESSIMISTIC_WRITE);
		List<BCcProtocolMassModificationCarModelTransactionEO> protocolMassModificationCarModelTransactionList = protocolDAO.getProtocolMassModificationCarModelTransactionList(
				aProtocolMassOperationId,
				aTransactionId);

		boolean definitionChanged = false;
		for (BCcProtocolMassModificationCarModelTransactionEO e : protocolMassModificationCarModelTransactionList) {

			BCcProtocolMassModificationCarModelEO originalProtocolMassModificationCarModelEO = e.getProtocolMassModificationCarModel();

			boolean changed = false;

			changed = BCsCommonUtils.updateValue(
					e.getCarModelUpdateRule(),
					originalProtocolMassModificationCarModelEO.getCarModelUpdateRule(),
					originalProtocolMassModificationCarModelEO::setCarModelUpdateRule,
					changed);

			changed = BCsCommonUtils.updateValue(
					e.getDiscountBasisType(),
					originalProtocolMassModificationCarModelEO.getDiscountBasisType(),
					originalProtocolMassModificationCarModelEO::setDiscountBasisType,
					changed);

			changed = BCsCommonUtils.updateValue(
					e.getDiscount(),
					originalProtocolMassModificationCarModelEO.getDiscount(),
					originalProtocolMassModificationCarModelEO::setDiscount,
					changed);

			changed = updateProtocolMassModificationCarModelDiscountReferenceData(e) || changed;

			if (changed) {
				originalProtocolMassModificationCarModelEO.setChangeTimestamp(e.getOriginalChangeTimestamp());
				definitionChanged = true;
			}
		}
		protocolDAO.flush();

		if (definitionChanged) {
			protocolMassOperationEO.setDefinitionChangeDate(BCsDateTimeUtils.createCurrentDate());
			prepareProtocolMassModificationDataConsistencyStateCalculationAsyncProcess(sessionUser, protocolMassOperationEO);
		}

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = resolveProtocolMassOperationDetail(
				sessionUser,
				protocolMassOperationEO);
		BCiProtocolMassOperationActionPermissionsOTO protocolMassOperationActionPermissionsOTO = resolveProtocolMassModificationActionPermissions(
				sessionUser,
				protocolMassOperationEO,
				protocolMassOperationEO.getProtocolBaseCondition());

		BCigdProtocolMassOperationModificationResultOTO protocolMassOperationModificationResultOTO = protocolMassOperationTOHelper.fillProtocolMassOperationModificationResultOTO(
				new BCcgdProtocolMassOperationModificationResultOTO(),
				protocolMassModificationDetailOTO,
				protocolMassOperationActionPermissionsOTO);
		return protocolMassOperationModificationResultOTO;
	}

	private boolean updateProtocolMassModificationCarModelDiscountReferenceData(BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = aProtocolMassModificationCarModelTransactionEO.getProtocolMassModificationCarModel();
		BCcTransactionEO transactionEO = aProtocolMassModificationCarModelTransactionEO.getTransaction();

		Map<BCcDataId, BCcProtocolMassModificationCarModelDiscountReferenceEO> protocolMassModificationCarModelDiscountReferenceMap = protocolMassModificationCarModelEO.getProtocolMassModificationCarModelDiscountReferenceCollection().stream()
				.collect(Collectors.toMap(e -> e.getReferenceCarModel().getProtocolMassModificationCarModelId(), e -> e));

		boolean isDiscountReferenceSupported = resolveIsProtocolMassModificationCarModelDiscountReferenceSupported(
				protocolMassModificationCarModelEO.getDiscountBasisType());
		if (!isDiscountReferenceSupported) {
			protocolMassModificationCarModelDiscountReferenceMap.values().forEach(protocolDAO::deleteProtocolMassModificationCarModelDiscountReference);
			return !protocolMassModificationCarModelDiscountReferenceMap.isEmpty();
		}

		List<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> protocolMassModificationCarModelDiscountReferenceTransactionList = protocolDAO.getProtocolMassModificationCarModelDiscountReferenceTransactionList(
				protocolMassModificationCarModelEO.getProtocolMassModificationCarModelId(),
				transactionEO.getTransactionId());

		AtomicBoolean dataChanged = new AtomicBoolean();
		List<BCcProtocolMassModificationCarModelDiscountReferenceEO> selectedDiscountReferenceList = new ArrayList<>();
		protocolMassModificationCarModelDiscountReferenceTransactionList.stream()
				.filter(BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO::isDeleted)
				.forEach(e -> {
					BCcProtocolMassModificationCarModelDiscountReferenceEO protocolMassModificationCarModelDiscountReferenceEO = protocolMassModificationCarModelDiscountReferenceMap.remove(
							e.getReferenceCarModel().getProtocolMassModificationCarModelId());

					boolean changed = false;
					BCcProtocolMassModificationCarModelDiscountReferenceEO finalProtocolMassModificationCarModelDiscountReferenceEO;
					if (protocolMassModificationCarModelDiscountReferenceEO == null) {
						finalProtocolMassModificationCarModelDiscountReferenceEO = new BCcProtocolMassModificationCarModelDiscountReferenceEO();
						finalProtocolMassModificationCarModelDiscountReferenceEO.setProtocolMassOperationCarModel(protocolMassModificationCarModelEO);
						finalProtocolMassModificationCarModelDiscountReferenceEO.setReferenceCarModel(e.getReferenceCarModel());
						finalProtocolMassModificationCarModelDiscountReferenceEO.setSortOrder(e.getSortOrder());
						finalProtocolMassModificationCarModelDiscountReferenceEO.setReferenceType(e.getReferenceType());
						finalProtocolMassModificationCarModelDiscountReferenceEO.setSelected(e.isSelected());
						finalProtocolMassModificationCarModelDiscountReferenceEO.setDiscount(e.getDiscount());
						finalProtocolMassModificationCarModelDiscountReferenceEO.setPriority(e.getPriority());

						protocolDAO.insertProtocolMassModificationCarModelDiscountReference(finalProtocolMassModificationCarModelDiscountReferenceEO);
						if (e.isSelected()) {
							changed = true;
						}
					}
					else {
						finalProtocolMassModificationCarModelDiscountReferenceEO = protocolMassModificationCarModelDiscountReferenceEO;
						updateValue(
								e.isSelected(),
								finalProtocolMassModificationCarModelDiscountReferenceEO.isSelected(),
								finalProtocolMassModificationCarModelDiscountReferenceEO::setSelected,
								changed);
						updateValue(
								e.getDiscount(),
								finalProtocolMassModificationCarModelDiscountReferenceEO.getDiscount(),
								finalProtocolMassModificationCarModelDiscountReferenceEO::setDiscount,
								changed);
						updateValue(
								e.getPriority(),
								finalProtocolMassModificationCarModelDiscountReferenceEO.getPriority(),
								finalProtocolMassModificationCarModelDiscountReferenceEO::setPriority,
								changed);
					}
					if (changed) {
						dataChanged.set(true);
					}
					if (finalProtocolMassModificationCarModelDiscountReferenceEO.isSelected()) {
						selectedDiscountReferenceList.add(finalProtocolMassModificationCarModelDiscountReferenceEO);
					}
				});

		protocolMassModificationCarModelDiscountReferenceMap.values().stream()
				.filter(BCcProtocolMassModificationCarModelDiscountReferenceEO::isSelected)
				.forEach(selectedDiscountReferenceList::add);

		selectedDiscountReferenceList.sort(Comparator.comparing(BCcProtocolMassModificationCarModelDiscountReferenceEO::getPriority));
		AtomicInteger priorityOrder = new AtomicInteger(1);
		selectedDiscountReferenceList.forEach(e -> e.setPriority(priorityOrder.getAndIncrement()));

		return dataChanged.get();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void rollbackProtocolMassModificationCarModelTransaction(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateTransaction(
				sessionUser,
				transactionEO,
				BCnTransactionContext.PROTOCOL_MASS_MODIFICATION_CAR_MODEL,
				null,
				aProtocolMassOperationId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST, paramName = PROTOCOL_MODIFICATION_DESCRIPTOR_ID_PARAM_NAME)
	public BCiProtocolModificationDescriptorCarModelBrowseViewOTO getProtocolModificationDescriptorCarModelBrowseView(
			BCcDataId aProtocolModificationDescriptorId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolModificationDescriptorEO protocolModificationDescriptorEO = protocolDAO.getProtocolModificationDescriptor(
				aProtocolModificationDescriptorId,
				LockMode.NONE);

		List<BCiProtocolModificationDescriptorCarModelItemOTO> itemList = protocolDAO.getProtocolModificationDescriptorCarModelItemList(
				aProtocolModificationDescriptorId,
				aDataFilter);
		Long itemCount = protocolDAO.getProtocolModificationDescriptorCarModelItemCount(aProtocolModificationDescriptorId, aDataFilter);

		BCnPermissionLevel protocolModificationDescriptorCarModelListExportPermissionLevel = protocolSecurityResolver.resolveProtocolModificationDescriptorCarModelListExportPermissionLevel(
				sessionUser,
				aProtocolModificationDescriptorId);

		BCiProtocolModificationDescriptorCarModelBrowseViewOTO browseViewOTO = protocolMassOperationTOHelper.fillProtocolModificationDescriptorCarModelBrowseViewOTO(
				new BCcgdProtocolModificationDescriptorCarModelBrowseViewOTO(),
				itemList,
				itemCount,
				protocolModificationDescriptorEO,
				protocolModificationDescriptorCarModelListExportPermissionLevel);

		return browseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST, paramName = PROTOCOL_MODIFICATION_DESCRIPTOR_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyProtocolModificationDescriptorCarModelGridConfiguration(
			BCcDataId aProtocolModificationDescriptorId,
			BCnProtocolModificationDescriptorCarModelGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST, paramName = PROTOCOL_MODIFICATION_DESCRIPTOR_ID_PARAM_NAME)
	public String getProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(
			BCcDataId aProtocolModificationDescriptorId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>)
				aProcessTask -> createProtocolModificationDescriptorCarModelBrowseExport(
						aProtocolModificationDescriptorId,
						aFilter,
						aProcessTask));

		return pId;
	}

	private BCcDataId createProtocolModificationDescriptorCarModelBrowseExport(
			BCcDataId aProtocolModificationDescriptorId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask
	) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> protocolDAO.getProtocolModificationDescriptorCarModelItemList(
						aProtocolModificationDescriptorId,
						filter));

		return exportDocId;
	}

	private BCiProtocolMassOperationStrategy resolveProtocolMassOperationStrategy(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return resolveProtocolMassOperationStrategy(aProtocolMassOperationEO.getOperationType());
	}

	private BCiProtocolMassOperationStrategy resolveProtocolMassOperationStrategy(BCnProtocolMassOperationType aOperationType) {
		BCiProtocolMassCreationStrategy strategy = resolveProtocolMassCreationStrategy(aOperationType, false);
		if (strategy != null) {
			return strategy;
		}
		BCiProtocolMassModificationStrategy protocolMassModificationStrategy = resolveProtocolMassModificationStrategy(aOperationType, false);
		if (protocolMassModificationStrategy != null) {
			return protocolMassModificationStrategy;
		}
		throw new IllegalArgumentException("Unsupported operation type [" + aOperationType + "]");
	}

	private BCiProtocolMassCreationStrategy resolveProtocolMassCreationStrategy(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return resolveProtocolMassCreationStrategy(aProtocolMassOperationEO.getOperationType(), true);
	}

	private BCiProtocolMassCreationStrategy resolveProtocolMassCreationStrategy(
			BCnProtocolMassOperationType aOperationType,
			boolean aThrowException) {
		if (BCnProtocolMassOperationType.PROTOCOL_CREATION.equals(aOperationType)) {
			return protocolMassCreationStrategy;
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER.equals(aOperationType)) {
			return protocolMassCreationForCustomerStrategy;
		}
		if (aThrowException) {
			throw new IllegalArgumentException("Unsupported operation type [" + aOperationType + "]");
		}
		return null;
	}

	private BCiProtocolMassModificationStrategy resolveProtocolMassModificationStrategy(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return resolveProtocolMassModificationStrategy(aProtocolMassOperationEO.getOperationType(), true);
	}

	private BCiProtocolMassModificationStrategy resolveProtocolMassModificationStrategy(
			BCnProtocolMassOperationType aOperationType,
			boolean aThrowException) {
		if (BCnProtocolMassOperationType.PROTOCOL_UPDATE.equals(aOperationType)) {
			return protocolUpdateStrategy;
		}
		else if (BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE.equals(aOperationType)) {
			return protocolValidityUpdateStrategy;
		}
		else if (BCnProtocolMassOperationType.ADD_LEASERS.equals(aOperationType)) {
			return addLeaserStrategy;
		}
		if (aThrowException) {
			throw new IllegalArgumentException("Unsupported operation type [" + aOperationType + "]");
		}
		return null;
	}
}