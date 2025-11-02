package com.bcpraha.prj.psafs.bl.facade.customer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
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
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerRrdiNumberRelationGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.util.BCsEmailSupportUtils;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerDocumentSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerFieldSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerPersonEmailSupportMailService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerPersonFieldSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerField;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerPersonField;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.bonus.BCiBonusTOResolver;
import com.bcpraha.prj.psafs.bl.facade.car.BCcCarTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.report.BCiCustomerReportGenerator;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCcCustomerSubsidiaryTOHelper;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.report.BCiProtocolCarModelVersionReportService;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolProfileOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDvlaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerProtocolStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerScoringItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerScoringLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdExternalCustomerIdentificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAreaAssigmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProtocolStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryGlobalImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerIdentificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerIdentificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerRrdiNumberRelationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerReportDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeConversionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDvlaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerFacade}
 * </p>
 * <p>
 * Description: Customer facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:26:28
 */
@Service
public class BCcCustomerFacade extends BCcCommonFacade implements BCiCustomerFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String CUSTOMER_PERSON_ID_PARAM_NAME = "aCustomerPersonId";
	private static final String CUSTOMER_DOCUMENT_ID_PARAM_NAME = "aCustomerDocumentId";
	private static final String CUSTOMER_RRDI_NUMBER_ID_PARAM_NAME = "aCustomerRrdiNumberId";
	private static final String TOTAL_CAR_BRAND_CODE = "total";
	private static final String OTHER_CAR_BRAND_CODE = "other";
	private static final String SLAVE_CUSTOMERS_CARE_MODIFICATION_MESSAGE_CODE = "SCMMC";
	private static final int SLAVE_CUSTOMERS_CARE_DATA_UPDATE_BUFFER_SIZE = 10;
	private static final String CUSTOMER_LEASER_FLAG_MODIFICATION_MESSAGE_CODE = "CLMC";
	private static final int CUSTOMER_LEASER_UPDATE_BUFFER_SIZE = 20;

	private static final List<BCnEmailSupportType> AVAILABLE_EMAIL_SUPPORT_TYPE_LIST = List.of(
			BCnEmailSupportType.NO_CONSENT,
			BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL,
			BCnEmailSupportType.SUPPORT_VIA_EMAIL_CONFIRMED);

	private static final List<BCnUserRole> CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLE_LIST = List.of(
			BCnUserRole.NATIONAL_BACK_OFFICE, BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER, BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER, BCnUserRole.NATIONAL_ZONE_MANAGER);

	private static final Set<BCnSalesAreaType> CUSTOMER_SALES_AREA_TYPE_SET = Set.of(
			BCnSalesAreaType.ZONE_MANAGER,
			BCnSalesAreaType.F2M);

	private static final int RRDI_NUMBER_SELECTION_LIST_SIZE = 100;
	private static final List<String> ALLOWED_ARCAD_ACTOR_TYPES_FOR_RELATION_LIST = List.of(
			"AD", "DIR", "FL", "LCD", "LLD", "OV", "RAC", "RNT", "BI", "IB", "INT", "FC");

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	@Autowired
	private BCcCustomerSubsidiaryTOHelper customerSubsidiaryTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiBonusSecurityResolver bonusSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiBonusTOResolver bonusTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiExternalSystemTOResolver externalSystemTOResolver;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Autowired
	private BCiCustomerPersonEmailSupportMailService customerPersonEmailSupportMailService;

	@Autowired
	private BCiCustomerReportGenerator customerReportGenerator;

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Autowired
	private BCcCustomerSubsidiaryGlobalImportParser customerSubsidiaryGlobalImportParser;

	@Autowired
	private BCiProtocolCarModelVersionReportService protocolCarModelVersionReportService;

	@Autowired
	private BCcCustomerUpdater customerUpdater;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomers(
			BCnCustomerRelationType[] aCustomerRelationTypes,
			String aSearchPattern,
			BCcDataId... aExcludedCustomerIds) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiCustomerKeyValueOTO> customerList = customerTOResolver.findCustomers(
				sessionUser,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCustomerRelationTypes,
				aExcludedCustomerIds,
				aSearchPattern, false);

		return customerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_LIST)
	public BCiCustomerBrowseViewOTO getCustomerBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		List<BCiCustomerItemOTO> customerItemList = customerDAO.getCustomerItemList(
				customerSecurityCondition.getMarketCondition(),
				customerSecurityCondition.getCustomerCareType(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				aDataFilter);
		Long customerCount = -1L;

		BCnPermissionLevel customerCreationPermissionLevel = customerSecurityResolver.resolveCustomerCreationPermissionLevel(sessionUser);
		BCnPermissionLevel customerExportListPermissionLevel = customerSecurityResolver.resolveCustomerListExportPermissionLevel(sessionUser);

		BCiCustomerBrowseViewOTO customerBrowseViewOTO = customerTOHelper.fillCustomerBrowseViewOTO(
				new BCcgdCustomerBrowseViewOTO(),
				customerItemList,
				customerCount,
				customerCreationPermissionLevel,
				customerExportListPermissionLevel);

		return customerBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_LIST)
	public Long getCustomerBrowseTotalCount(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		Long itemCount = customerDAO.getCustomerItemCount(
				customerSecurityCondition.getMarketCondition(),
				customerSecurityCondition.getCustomerCareType(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				aDataFilter);

		return itemCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_LIST)
	public BCiGridConfigurationOTO modifyCustomerGridConfiguration(
			BCnCustomerGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			String aResponsibleKamUserName,
			String aCustomerClassificationName,
			Boolean aOnlyDirectCustomerCare) {

		BCiSessionUser sessionUser = getSessionUser();
		modifyCustomerFilter(
				sessionUser,
				aViewType,
				aGridConfiguration.getSimpleCriteria(),
				aResponsibleKamUserName,
				aCustomerClassificationName,
				aOnlyDirectCustomerCare);
		modifyGridConfiguration(
				aGridConfiguration,
				createCustomerGridFieldNameSet(sessionUser),
				null,
				createCustomerGridHiddenFieldNameSet(sessionUser));

		return aGridConfiguration;
	}

	private void modifyCustomerFilter(
			BCiSessionUser aSessionUser,
			BCnCustomerGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			String aResponsibleKamUserName,
			String aCustomerClassificationName,
			Boolean aOnlyDirectCustomerCare) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		boolean isFromOverview = false;
		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		BCcFilterBinaryCondition<BCnCustomerType> tlCustomers;

		switch (aViewType) {
		case CUSTOMERS:
			tlCustomers = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
					BCnComparisonOperator.EQUALS,
					BCnCustomerType.CUSTOMER);
			logicalNode.getChildList().add(tlCustomers);
			isFromOverview = true;
			break;
		case DEFAULT:
			if (!BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(userRole)) {
				tlCustomers = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
						BCnComparisonOperator.EQUALS,
						BCnCustomerType.CUSTOMER);
				logicalNode.getChildList().add(tlCustomers);
			}
			break;
		case FORMER_CUSTOMERS:
			BCcFilterBinaryCondition<BCnCustomerType> tlFormerCustomers = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
					BCnComparisonOperator.EQUALS,
					BCnCustomerType.FORMER_CUSTOMER);
			logicalNode.getChildList().add(tlFormerCustomers);
			isFromOverview = true;
			break;
		case PROSPECTIVE_CUSTOMERS:
			BCcFilterBinaryCondition<BCnCustomerType> tlProspectiveCustomers = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
					BCnComparisonOperator.EQUALS,
					BCnCustomerType.PROSPECTIVE_CUSTOMER);
			logicalNode.getChildList().add(tlProspectiveCustomers);
			isFromOverview = true;
			break;
		default:
			break;
		}

		if (!BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(userRole) || isFromOverview) {

			if (!StringUtils.isEmpty(aResponsibleKamUserName)) {
				BCcFilterBinaryCondition<String> tlResponsibleKamUserName = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_KAM_USER_NAME,
						BCnComparisonOperator.EQUALS,
						aResponsibleKamUserName);
				logicalNode.getChildList().add(tlResponsibleKamUserName);
			}

			if (!StringUtils.isEmpty(aCustomerClassificationName)) {
				BCcFilterBinaryCondition<String> tlCustomerClassificationName = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME,
						BCnComparisonOperator.EQUALS,
						aCustomerClassificationName);
				logicalNode.getChildList().add(tlCustomerClassificationName);
			}

			if (Boolean.TRUE.equals(aOnlyDirectCustomerCare)) {
				BCcFilterBinaryCondition<Boolean> tlOnlyDirectCustomerCare = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE,
						BCnComparisonOperator.EQUALS,
						true);
				logicalNode.getChildList().add(tlOnlyDirectCustomerCare);
			}
		}
	}

	private Set<String> createCustomerGridFieldNameSet(BCiSessionUser aSessionUser) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel customerDirectCustomerCareViewingPermissionLevel = customerSecurityResolver.resolveCustomerDirectCareViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerClassificationNameViewingPermissionLevel = customerSecurityResolver.resolveCustomerClassificationNameViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerRrdiNumberFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerProfileFieldsViewingPermissionLevel = customerSecurityResolver.resolveCustomerProfileFieldsViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerProtocolStatisticsFieldsViewingPermissionLevel = customerSecurityResolver.resolveCustomerProtocolStatisticsFieldsViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerCarCountFieldViewingPermissionLevel = customerSecurityResolver.resolveCustomerCarCountFieldViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerPaymentTermFieldsViewingPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermFieldsViewingPermissionLevel(
				aSessionUser);

		Set<String> fields = Stream.of(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MARKET_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CODE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_VAT_IDENT,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_LEGAL_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DUNS_NUMBER,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CARE_TYPE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_KAM_USER_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_DISTRICT_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LEASER,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_ID,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_LEGAL_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_BY_USER_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_BY_USER_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CHANGED_AT)
				.collect(Collectors.toSet());

		if (BCnPermissionLevel.ENABLED.equals(customerDirectCustomerCareViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerClassificationNameViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerRrdiNumberFieldPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RRDI_NUMBERS);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_RRDI_NUMBERS);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerProfileFieldsViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.TOTAL_ANNUAL_DEMAND);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_ANNUAL_DEMAND);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_ANNUAL_DEMAND);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_ANNUAL_DEMAND);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_ANNUAL_DEMAND);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerCarCountFieldViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CAR_COUNT);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerPaymentTermFieldsViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME);
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS);
		}

		if (BCnPermissionLevel.ENABLED.equals(customerProtocolStatisticsFieldsViewingPermissionLevel)) {
			BCcDataId currentMarketId = aSessionUser.getCurrentMarketId();

			List<BCcMandantEO> mandantEOList = systemDAO.getMandantList(currentMarketId);
			Set<BCnMandant> mandantSet = mandantEOList.stream().map(BCcMandantEO::getMandant).collect(Collectors.toSet());
			if (mandantSet.contains(BCnMandant.PEUGEOT)) {
				fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.PEUGEOT_PROTOCOL_REMAINING_DAYS);
			}
			if (mandantSet.contains(BCnMandant.CITROEN)) {
				fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITROEN_PROTOCOL_REMAINING_DAYS);
			}
			if (mandantSet.contains(BCnMandant.DS)) {
				fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DS_PROTOCOL_REMAINING_DAYS);
			}
			if (mandantSet.contains(BCnMandant.OPEL)) {
				fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.OPEL_PROTOCOL_REMAINING_DAYS);
			}
			if (mandantSet.contains(BCnMandant.VAUXHALL)) {
				fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VAUXHALL_PROTOCOL_REMAINING_DAYS);
			}
		}

		return fields;
	}

	private Set<String> createCustomerGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				new HashSet<>(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MARKET_NAME,
				null);

		hiddenFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RRDI_NUMBERS);
		hiddenFieldNameSet.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.MASTER_CUSTOMER_RRDI_NUMBERS);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_LIST)
	public String getCustomerBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerDAO dealerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return dealerDAO.getCustomerItemList(
								customerSecurityCondition.getMarketCondition(),
								customerSecurityCondition.getCustomerCareType(),
								customerSecurityCondition.getCustomerProtocolCondition(),
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return dealerDAO.getCustomerItemCount(
								customerSecurityCondition.getMarketCondition(),
								customerSecurityCondition.getCustomerCareType(),
								customerSecurityCondition.getCustomerProtocolCondition(),
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerOverviewUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMarketId(),
				null,
				null,
				null,
				List.of(BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER),
				true,
				true,
				null,
				null,
				aSearchPattern);

		userList.add(0, customerTOHelper.createAllItemKeyValueOTO());
		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_OVERVIEW)
	public BCiCustomerOverviewOTO getUserCustomerOverview(
			BCcDataId aResponsibleKamUserId,
			boolean aOnlyDirectCustomerCare,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole userRole = sessionUser.getCurrentUserRole();
		BCcDataId marketId = sessionUser.getCurrentMarketId();

		BCnPermissionLevel customerOverviewForOtherUsersPermissionLevel = customerSecurityResolver.resolveCustomerOverviewForOtherUsersPermissionLevel(
				sessionUser);
		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		boolean dealerUserContext = BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup());
		boolean onlyDirectCustomerCare;
		BCcDataId responsibleKamUserId;

		if (aUseDefault) {
			if (dealerUserContext) {
				onlyDirectCustomerCare = false;
				responsibleKamUserId = null;
			}
			else {
				onlyDirectCustomerCare = true;
				if (BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(userRole)) {
					responsibleKamUserId = sessionUser.getUserId();
				}
				else {
					responsibleKamUserId = null;
				}
			}
		}
		else {
			onlyDirectCustomerCare = aOnlyDirectCustomerCare;
			responsibleKamUserId = aResponsibleKamUserId;
		}

		/* Data validation */
		if (dealerUserContext && onlyDirectCustomerCare) {
			throw new IllegalArgumentException("The \"only direct customer care\" option makes sense only in the non-dealer context!");
		}
		if (dealerUserContext && (responsibleKamUserId != null)) {
			throw new IllegalArgumentException("The select \"responsible kam user\" makes sense only in the non-dealer context!");
		}
		if (!dealerUserContext) {
			if (!BCsObjectUtils.objectsEqual(responsibleKamUserId, sessionUser.getUserId())
					&& !BCnPermissionLevel.ENABLED.equals(customerOverviewForOtherUsersPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to see customers of another user!");
			}
		}

		BCcUserEO kamDistrictResponsibleUserEO;
		if (responsibleKamUserId != null) {
			kamDistrictResponsibleUserEO = systemDAO.getUser(responsibleKamUserId, LockMode.NONE);

			boolean userRoleFound = systemTOResolver.resolveUserRoleExists(
					sessionUser.getCurrentMarketId(),
					kamDistrictResponsibleUserEO,
					List.of(BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER));

			if (!userRoleFound) {
				throw new IllegalArgumentException("The select \"sales area responsible user\" is not the key account manager!");
			}
		}
		else {
			kamDistrictResponsibleUserEO = null;
		}

		/* Data loading */
		Map<BCnCustomerType, Integer> customerOverviewMap = customerDAO.getCustomerOverviewMap(
				customerSecurityCondition.getMarketCondition(),
				customerSecurityCondition.getCustomerCareType(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				responsibleKamUserId,
				onlyDirectCustomerCare);

		BCiKeyValueOTO<BCcDataId, String> responsibleKamUserOTO = customerTOHelper.createUserOTO(kamDistrictResponsibleUserEO);

		if (responsibleKamUserOTO == null) {
			responsibleKamUserOTO = this.customerTOHelper.createAllItemKeyValueOTO();
		}

		BCnPermissionLevel customerOverviewItemViewingPermissionLevel;

		if (!onlyDirectCustomerCare) {
			customerOverviewItemViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			customerOverviewItemViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerOverviewItemOTO customerOverviewItemOTO = customerTOHelper.fillCustomerOverviewItemOTO(
				new BCcgdCustomerOverviewItemOTO(),
				customerOverviewMap.get(BCnCustomerType.CUSTOMER),
				BCnCustomerGridViewType.CUSTOMERS,
				customerOverviewItemViewingPermissionLevel);
		BCiCustomerOverviewItemOTO prospectiveCustomerOverviewItemOTO = customerTOHelper.fillCustomerOverviewItemOTO(
				new BCcgdCustomerOverviewItemOTO(),
				customerOverviewMap.get(BCnCustomerType.PROSPECTIVE_CUSTOMER),
				BCnCustomerGridViewType.PROSPECTIVE_CUSTOMERS,
				BCnPermissionLevel.ENABLED);
		BCiCustomerOverviewItemOTO formerCustomerOverviewItemOTO = customerTOHelper.fillCustomerOverviewItemOTO(
				new BCcgdCustomerOverviewItemOTO(),
				customerOverviewMap.get(BCnCustomerType.FORMER_CUSTOMER),
				BCnCustomerGridViewType.FORMER_CUSTOMERS,
				BCnPermissionLevel.ENABLED);

		List<BCiCustomerClassificationOverviewItemOTO> customerClassificationOverviewList;
		if (!dealerUserContext && onlyDirectCustomerCare) {

			Map<BCcDataId, Integer> customerClassificationOverviewMap = customerDAO.getCustomerClassificationOverviewMap(
					customerSecurityCondition.getMarketCondition(),
					responsibleKamUserId,
					BCnCustomerType.CUSTOMER);
			List<BCcCustomerClassificationEO> customerClassificationList = customerDAO.getCustomerClassificationList(
					marketId,
					BCnCustomerCareType.KEY_ACCOUNT_MANAGER);

			customerClassificationOverviewList = new ArrayList<>(customerClassificationList.size());
			for (BCcCustomerClassificationEO customerClassificationEO : customerClassificationList) {

				BCiCustomerClassificationOverviewItemOTO customerClassificationOverviewItemOTO = customerTOHelper.fillCustomerClassificationOverviewItemOTO(
						new BCcgdCustomerClassificationOverviewItemOTO(),
						customerClassificationEO.getCustomerClassificationId(),
						customerClassificationEO.getCustomerClassificationName(),
						customerClassificationOverviewMap.get(customerClassificationEO.getCustomerClassificationId()),
						BCnCustomerGridViewType.CUSTOMERS,
						BCnPermissionLevel.ENABLED);
				customerClassificationOverviewList.add(customerClassificationOverviewItemOTO);
			}
		}
		else {
			customerClassificationOverviewList = Collections.emptyList();
		}

		/* Fills customer overview */
		BCiCustomerOverviewOTO customerOverviewOTO = customerTOHelper.fillCustomerOverviewOTO(
				new BCcgdCustomerOverviewOTO(),
				onlyDirectCustomerCare,
				responsibleKamUserOTO,
				customerOverviewItemOTO,
				prospectiveCustomerOverviewItemOTO,
				formerCustomerOverviewItemOTO,
				customerClassificationOverviewList,
				customerOverviewForOtherUsersPermissionLevel);
		return customerOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerInfoOTO getCustomerInfo(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCnPermissionLevel marketFieldPermissionLevel = customerSecurityResolver.resolveCustomerMarketFieldPermissionLevel(
				getSessionUser(),
				aCustomerId);

		BCiCustomerInfoOTO customerInfoOTO = customerTOHelper.fillCustomerInfoOTO(
				new BCcgdCustomerInfoOTO(),
				customerEO,
				marketFieldPermissionLevel);
		return customerInfoOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerDetailOTO getCustomerDetail(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		String mainCustomerPersonName = customerTOResolver.resolveMainCustomerPersonName(customerEO.getCustomerId());
		String ownerInfo = customerTOResolver.resolveOwnerInfo(customerEO, true, true);
		String ownerAreaInfo = customerTOResolver.resolveOwnerAreaInfo(customerEO);

		BCnPermissionLevel customerDeletionPermissionLevel = customerSecurityResolver.resolveCustomerDeletionPermissionLevel(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel viewCustomerReportPermissionLevel = customerSecurityResolver.resolveCustomerReportViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerContactListPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				null,
				aCustomerId);
		BCnPermissionLevel viewCustomerPersonListPermissionLevel = customerSecurityResolver.resolveCustomerPersonListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerDocumentListPermissionLevel = customerSecurityResolver.resolveCustomerDocumentListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerRrdiNumberRelationPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberRelationListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerProtocolListPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerProtocolRequestListPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				aCustomerId,
				null);
		BCnPermissionLevel viewCustomerBonusListPermissionLevel = bonusSecurityResolver.resolveBonusListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerBonusPaymentListPermissionLevel = bonusSecurityResolver.resolveBonusPaymentListViewingPermissionLevel(
				sessionUser,
				aCustomerId,
				null,
				null);
		BCnPermissionLevel viewCustomerAddressDataPermissionLevel = customerSecurityResolver.resolveCustomerAddressDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerCareDataPermissionLevel = customerSecurityResolver.resolveCustomerCareDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerProfileDataPermissionLevel = customerSecurityResolver.resolveCustomerProfileDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerInterestDataPermissionLevel = customerSecurityResolver.resolveCustomerInterestDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerSubsidiaryDataPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerSubsidiaryListPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerPaymentTermListPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermListViewingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel viewCustomerMainCustomerPersonPermissionLevel = customerSecurityResolver.resolveCustomerMainCustomerPersonViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerPhonePermissionLevel = customerSecurityResolver.resolveCustomerPhoneViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerProtocolStatisticsPermissionLevel = customerSecurityResolver.resolveCustomerProtocolStatisticsViewingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel viewMasterCustomerPermissionLevel;
		if (customerEO.getMasterCustomer() != null) {
			viewMasterCustomerPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
					sessionUser,
					customerEO.getMasterCustomer().getCustomerId());
		}
		else {
			viewMasterCustomerPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel marketFieldPermissionLevel = customerSecurityResolver.resolveCustomerMarketFieldPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerProtocolStatisticsOTO customerProtocolStatisticsOTO = resolveCustomerProtocolStatisticsOTO(
				customerEO,
				viewCustomerProtocolStatisticsPermissionLevel);

		BCiExternalSystemDataExportStatisticsOTO externalSystemDataExportStatisticsOTO =
				externalSystemTOResolver.resolveExternalSystemDataExportStatistics(sessionUser, customerEO);

		BCiCustomerDetailOTO customerDetailOTO = customerTOHelper.fillCustomerDetailOTO(
				new BCcgdCustomerDetailOTO(),
				customerEO,
				mainCustomerPersonName,
				ownerInfo,
				ownerAreaInfo,
				customerProtocolStatisticsOTO,
				externalSystemDataExportStatisticsOTO,
				customerDeletionPermissionLevel,
				viewCustomerReportPermissionLevel,
				viewCustomerContactListPermissionLevel,
				viewCustomerPersonListPermissionLevel,
				viewCustomerDocumentListPermissionLevel,
				viewCustomerRrdiNumberRelationPermissionLevel,
				viewCustomerProtocolListPermissionLevel,
				viewCustomerProtocolRequestListPermissionLevel,
				viewCustomerBonusListPermissionLevel,
				viewCustomerBonusPaymentListPermissionLevel,
				viewCustomerAddressDataPermissionLevel,
				viewCustomerCareDataPermissionLevel,
				viewCustomerProfileDataPermissionLevel,
				viewCustomerInterestDataPermissionLevel,
				viewCustomerSubsidiaryDataPermissionLevel,
				viewCustomerSubsidiaryListPermissionLevel,
				viewCustomerPaymentTermListPermissionLevel,
				viewCustomerMainCustomerPersonPermissionLevel,
				viewCustomerPhonePermissionLevel,
				viewMasterCustomerPermissionLevel,
				viewCustomerProtocolStatisticsPermissionLevel,
				marketFieldPermissionLevel);

		return customerDetailOTO;
	}

	private BCiCustomerProtocolStatisticsOTO resolveCustomerProtocolStatisticsOTO(
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aViewCustomerProtocolStatisticsPermissionLevel) {

		if (BCnPermissionLevel.HIDDEN.equals(aViewCustomerProtocolStatisticsPermissionLevel)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		Collection<BCcMarketMandantEO> marketMandantCollection = marketEO.getMarketMandantCollection();

		Map<BCcMarketMandantEO, BCcCustomerProtocolStatisticsEO> customerProtocolStatisticsMap = aCustomerEO.getCustomerProtocolStatisticsCollection().stream()
				.collect(Collectors.toMap(
						BCcCustomerProtocolStatisticsEO::getMarketMandant,
						aCustomerProtocolStatisticsEO -> aCustomerProtocolStatisticsEO));

		List<BCiCustomerProtocolInfoOTO> customerProtocolInfoList = marketMandantCollection
				.stream()
				.filter(e -> {
					BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(e.getMarketMandantId());
					return systemConfigurationEO.isProtocolManagementSupported();
				})
				.map(aMarketMandantEO -> customerTOHelper.fillCustomerProtocolInfo(
						new BCcgdCustomerProtocolInfoOTO(),
						aMarketMandantEO,
						customerProtocolStatisticsMap.get(aMarketMandantEO)))
				.sorted(Comparator.comparing(
								BCiCustomerProtocolInfoOTO::getLastProtocolRemainingDays,
								Comparator.nullsLast(Comparator.naturalOrder()))
						.thenComparing(BCiCustomerProtocolInfoOTO::getMandant))
				.collect(Collectors.toList());

		return customerTOHelper.fillCustomerProtocolStatistics(new BCcgdCustomerProtocolStatisticsOTO(), customerProtocolInfoList);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER)
	public BCiCustomerWizardOTO getCustomerWizardForNewCustomer() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCcCountryEO defaultCountryEO = marketEO.getMarketCountryCollection().stream()
				.map(BCcMarketCountryEO::getCountry)
				.findFirst()
				.orElse(null);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				false);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				false);

		/* Customer address data */

		BCnPermissionLevel customerAddressDataModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCnPermissionLevel customerNationalIdentModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerVatIdentModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerLegalNameModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerCommercialNameModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel dunsNumberModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerTypeModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		BCnPermissionLevel customerBusinessTypeModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isLeaserModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerLeaserModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel tcoFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel ccbFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerOriginModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel streetModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel streetNumberModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel cityModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel zipModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel provinceModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel countryModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerAddress1ModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerAddress2ModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel phoneModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel faxModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel emailModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel wwwModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel languageFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerDvlaListFieldPermissionLevel = customerSecurityResolver.resolveCustomerDvlaListFieldPermissionLevel(
				sessionUser,
				null);

		BCnCustomerType[] availableCustomerTypes = resolveAvailableCustomerTypes(
				true,
				BCnCustomerType.PROSPECTIVE_CUSTOMER,
				customerTypeModificationPermissionLevel);
		List<BCnCustomerMarketDependentCareType> customerCareTypeList = resolveAvailableCustomerMarketCareTypeList(
				sessionUser,
				marketEO);
		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();

		List<BCiFieldDescriptorOTO> customerAddressDataFieldDescriptionList = resolveCustomerAddressDataFieldDescriptionList(
				customerFieldSecurityCondition);

		BCnCustomerMarketDependentCareType defaultCustomerCareType = customerCareTypeList.stream().findFirst().orElse(null);

		BCiCustomerAddressDataOTO customerAddressDataOTO = customerTOHelper.fillCustomerAddressDataOTOForNewCustomer(
				new BCcgdCustomerAddressDataOTO(),
				marketEO,
				defaultCountryEO,
				defaultCustomerCareType,
				customerAddressDataModificationPermissionLevel,
				customerNationalIdentModificationPermissionLevel,
				customerVatIdentModificationPermissionLevel,
				customerLegalNameModificationPermissionLevel,
				customerCommercialNameModificationPermissionLevel,
				dunsNumberModificationPermissionLevel,
				customerTypeModificationPermissionLevel,
				customerCareTypeList.size() > 1 ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED,
				customerBusinessTypeModificationPermissionLevel,
				isLeaserModificationPermissionLevel,
				customerLeaserModificationPermissionLevel,
				tcoFieldPermissionLevel,
				ccbFieldPermissionLevel,
				customerOriginModificationPermissionLevel,
				streetModificationPermissionLevel,
				streetNumberModificationPermissionLevel,
				cityModificationPermissionLevel,
				zipModificationPermissionLevel,
				provinceModificationPermissionLevel,
				countryModificationPermissionLevel,
				customerAddress1ModificationPermissionLevel,
				customerAddress2ModificationPermissionLevel,
				phoneModificationPermissionLevel,
				faxModificationPermissionLevel,
				emailModificationPermissionLevel,
				wwwModificationPermissionLevel,
				languageFieldPermissionLevel,
				customerDvlaListFieldPermissionLevel,
				availableCustomerTypes,
				customerCareTypeList,
				availableEmailSupportTypeList,
				customerAddressDataFieldDescriptionList);

		/* Customer care data */

		BCiCustomerCareDataOTO customerCareDataOTO = resolveCustomerCareDataForNewCustomer(
				sessionUser,
				defaultCustomerCareType,
				null,
				marketEO,
				customerFieldSecurityCondition);

		/* Main customer person */
		BCiCustomerPersonDetailOTO mainCustomerPersonDetailOTO = resolveCustomerPersonDetailForNewCustomerPerson(
				sessionUser,
				null,
				customerPersonFieldSecurityCondition,
				true,
				false);

		BCiCustomerWizardOTO customerWizardOTO = customerTOHelper.fillCustomerWizard(
				new BCcgdCustomerWizardOTO(),
				customerAddressDataOTO,
				customerCareDataOTO,
				mainCustomerPersonDetailOTO);

		return customerWizardOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER)
	public BCiCustomerCreationResultOTO createCustomer(BCiNewCustomerITO aNewCustomerITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiNewCustomerAddressDataITO customerAddressDataITO = aNewCustomerITO.getCustomerAddress();
		BCiNewCustomerCareDataITO customerCareDataITO = aNewCustomerITO.getCustomerCare();
		BCiCustomerPersonITO mainCustomerPersonITO = aNewCustomerITO.getMainCustomerPerson();

		/* Create new customer EO */
		BCcCustomerEO newCustomerEO = prepareNewCustomer(sessionUser);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				false);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				false);

		BCnCustomerCareType customerCareType =
				customerAddressDataITO.getCustomerCareType() != null ? customerAddressDataITO.getCustomerCareType().getCustomerCareType() : null;
		validateCustomerCareType(sessionUser, newCustomerEO, customerAddressDataITO.getCustomerCareType(), BCnPermissionLevel.ENABLED, true);
		newCustomerEO.setCustomerCareType(customerCareType);
		updateCustomerAddressData(sessionUser, newCustomerEO, customerAddressDataITO, customerFieldSecurityCondition);

		newCustomerEO = customerDAO.insertCustomer(newCustomerEO);

		updateCustomerCareData(sessionUser, newCustomerEO, customerCareDataITO, customerFieldSecurityCondition, true);

		customerCoreService.updateCustomerType(newCustomerEO.getCustomerId(), false, false);
		customerCoreService.updateCustomerResponsibleUsers(newCustomerEO.getCustomerId());

		validateCustomerOwners(newCustomerEO);

		/* Creates main customer person */
		createCustomerPerson(sessionUser, newCustomerEO, mainCustomerPersonITO, customerPersonFieldSecurityCondition);

		/* Notify external system */
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
				newCustomerEO.getCustomerId());

		/* Fill the result */
		BCiCustomerCreationResultOTO customerCreationResultOTO = customerTOHelper.fillCustomerCreationResultOTO(
				new BCcgdCustomerCreationResultOTO(),
				newCustomerEO);

		return customerCreationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_SIMPLIFIED_CUSTOMER)
	public BCiSimplifiedCustomerCreationDataOTO getSimplifiedCustomerCreationDataForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCcCountryEO defaultCountryEO = marketEO.getMarketCountryCollection().stream()
				.map(BCcMarketCountryEO::getCountry)
				.findFirst()
				.orElse(null);

		BCiSimplifiedCustomerCreationDataOTO simplifiedCustomerCreationDataOTO = customerTOHelper.fillSimplifiedCustomerCreationDataOTO(
				new BCcgdSimplifiedCustomerCreationDataOTO(),
				defaultCountryEO);

		return simplifiedCustomerCreationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_SIMPLIFIED_CUSTOMER)
	public BCiCustomerCreationResultOTO createSimplifiedCustomer(BCiNewSimplifiedCustomerITO aNewSimplifiedCustomerITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = prepareNewCustomer(sessionUser);

		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aNewSimplifiedCustomerITO.getCustomerNationalIdent());
		validateCustomerNationalIdent(customerEO, customerNationalIdent);

		BCcCountryEO countryEO;
		if (aNewSimplifiedCustomerITO.getCountryId() == null) {
			countryEO = null;
		}
		else {
			countryEO = systemDAO.getCountry(aNewSimplifiedCustomerITO.getCountryId());
		}

		/* Fill customer EO */
		customerEO.setCustomerNationalIdent(customerNationalIdent);
		customerEO.setCustomerLegalName(aNewSimplifiedCustomerITO.getCustomerLegalName());
		customerEO.setStreet(aNewSimplifiedCustomerITO.getStreet());
		customerEO.setStreetNumber(aNewSimplifiedCustomerITO.getStreetNumber());
		customerEO.setCity(aNewSimplifiedCustomerITO.getCity());
		customerEO.setZip(aNewSimplifiedCustomerITO.getZip());
		customerEO.setCountry(countryEO);
		customerEO.setCustomerAddress1(aNewSimplifiedCustomerITO.getCustomerAddress1());
		customerEO.setCustomerAddress2(aNewSimplifiedCustomerITO.getCustomerAddress2());
		customerEO.setPhone(aNewSimplifiedCustomerITO.getPhone());
		customerEO.setCustomerBuyPhaseState(BCnCustomerBuyPhaseState.WARM);

		customerEO.setCustomerCareType(BCnCustomerCareType.KEY_ACCOUNT_MANAGER);
		BCcKamDistrictEO kamDistrictEO = aNewSimplifiedCustomerITO.getPreferredKamDistrictId() != null
				? systemDAO.getKamDistrict(aNewSimplifiedCustomerITO.getPreferredKamDistrictId(), LockMode.NONE)
				: null;
		validatePreferredKamDistrict(
				kamDistrictEO,
				customerEO.getPreferredKamDistrict(),
				customerEO,
				BCnPermissionLevel.ENABLED);
		customerEO.setPreferredKamDistrict(kamDistrictEO);

		customerDAO.insertCustomer(customerEO);

		customerCoreService.updateCustomerType(customerEO.getCustomerId(), false, false);
		customerCoreService.updateCustomerResponsibleUsers(customerEO.getCustomerId());

		/* Notify external system */
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
				customerEO.getCustomerId());

		/* Fill the result */
		BCiCustomerCreationResultOTO customerCreationResultOTO = customerTOHelper.fillCustomerCreationResultOTO(
				new BCcgdCustomerCreationResultOTO(),
				customerEO);

		return customerCreationResultOTO;
	}

	private BCcCustomerEO prepareNewCustomer(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		String customerCode = getBusinessCodeGeneratorProvider().generateCustomerCode(marketEO.getMarketId());

		/* Create new customer EO */
		BCcCustomerEO newCustomerEO = new BCcCustomerEO();
		newCustomerEO.setMarket(marketEO);
		newCustomerEO.setCustomerCode(customerCode);
		newCustomerEO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		newCustomerEO.setCustomerRelationType(BCnCustomerRelationType.NONE);
		newCustomerEO.setLeaser(false);
		newCustomerEO.setLeaserType(null);
		newCustomerEO.setTcoCode(null);
		newCustomerEO.setCcbCode(null);

		return newCustomerEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = CUSTOMER_ID_PARAM_NAME)
	public void deleteCustomer(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.PESSIMISTIC_WRITE);

		List<BCcProtocolEO> protocolList = new ArrayList<>(customerEO.getProtocolCollection());
		for (BCcProtocolEO protocolEO : protocolList) {
			protocolCoreService.deleteProtocolPendingTransactions(protocolEO.getProtocolId());
			protocolDAO.deleteProtocol(protocolEO);
		}

		customerDAO.deleteCustomer(customerEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.SCHEDULE_EXTERNAL_SYSTEM_CUSTOMER_DATA_EXPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public void scheduleExternalSystemCustomerDataExport(BCcDataId aCustomerId) {
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
				aCustomerId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_ADDRESS_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerAddressDataOTO getCustomerAddressData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCiCustomerAddressDataOTO customerAddressDataOTO = resolveCustomerAddressData(sessionUser, customerEO, customerFieldSecurityCondition);
		return customerAddressDataOTO;
	}

	/**
	 * Resolves customer address data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return customer address data
	 */
	private BCiCustomerAddressDataOTO resolveCustomerAddressData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();

		BCnPermissionLevel customerAddressDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerAddressDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnPermissionLevel customerNationalIdentFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerNationalIdentFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerVatIdentFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerVatIdentFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerLegalNameFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerLegalNameFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerCommercialNameFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerCommercialNameFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel dunsNumberFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressDunsNumberFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerTypeFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerCareTypeFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareTypeModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerBusinessTypeFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCustomerBusinessTypeFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel isLeaserFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressIsLeaserFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel tcoFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressTcoFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel ccbFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCcbFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerLeaserFieldPermissionLevel = resolveCustomerLeaserFieldPermissionLevel(
				customerBusinessTypeEO,
				isLeaserFieldPermissionLevel);
		BCnPermissionLevel customerOriginFieldPermissionLevel = customerSecurityResolver.resolveCustomerOriginModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel streetFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressStreetFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel streetNumberFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressStreetNumberFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel cityFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCityFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel zipFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressZipFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel provinceFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressProvinceFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel countryFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressCountryFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerAddress1FieldPermissionLevel = customerSecurityResolver.resolveCustomerAddress1FieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerAddress2FieldPermissionLevel = customerSecurityResolver.resolveCustomerAddress2FieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel phoneFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressPhoneFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel faxFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressFaxFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel emailFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressEmailFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel wwwFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressWwwFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel languageFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressLanguageFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerDvlaListFieldPermissionLevel = customerSecurityResolver.resolveCustomerDvlaListFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCiCustomerBusinessTypeOTO customerBusinessTypeOTO =
				customerBusinessTypeEO == null ? null : customerTOHelper.fillCustomerBusinessTypeOTO(
						new BCcgdCustomerBusinessTypeOTO(),
						customerBusinessTypeEO,
						customerLeaserFieldPermissionLevel);

		BCnCustomerType[] availableCustomerTypes = resolveAvailableCustomerTypes(
				aCustomerEO.getCustomerId() == null,
				aCustomerEO.getCustomerType(),
				customerTypeFieldPermissionLevel);
		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();
		List<BCnCustomerMarketDependentCareType> availableCustomerCareTypeList = resolveAvailableCustomerMarketCareTypeList(
				aSessionUser,
				aCustomerEO.getMarket());
		List<BCiFieldDescriptorOTO> customerAddressDataFieldDescriptionList = resolveCustomerAddressDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);
		List<BCiCustomerDvlaOTO> customerDvlaList = aCustomerEO.getCustomerDvlaCollection().stream()
				.map(e -> customerTOHelper.fillCustomerDvlaOTO(new BCcgdCustomerDvlaOTO(), e))
				.collect(Collectors.toList());

		BCiCustomerAddressDataOTO customerAddressDataOTO = customerTOHelper.fillCustomerAddressDataOTO(
				new BCcgdCustomerAddressDataOTO(),
				aCustomerEO,
				systemDAO.getCreateEntityUser(aCustomerEO),
				customerBusinessTypeOTO,
				customerDvlaList,
				customerAddressDataModificationPermissionLevel,
				customerVatIdentFieldPermissionLevel,
				customerNationalIdentFieldPermissionLevel,
				customerLegalNameFieldPermissionLevel,
				customerCommercialNameFieldPermissionLevel,
				dunsNumberFieldPermissionLevel,
				customerTypeFieldPermissionLevel,
				customerCareTypeFieldPermissionLevel,
				customerBusinessTypeFieldPermissionLevel,
				isLeaserFieldPermissionLevel,
				customerLeaserFieldPermissionLevel,
				tcoFieldPermissionLevel,
				ccbFieldPermissionLevel,
				customerOriginFieldPermissionLevel,
				streetFieldPermissionLevel,
				streetNumberFieldPermissionLevel,
				cityFieldPermissionLevel,
				zipFieldPermissionLevel,
				provinceFieldPermissionLevel,
				countryFieldPermissionLevel,
				customerAddress1FieldPermissionLevel,
				customerAddress2FieldPermissionLevel,
				phoneFieldPermissionLevel,
				faxFieldPermissionLevel,
				emailFieldPermissionLevel,
				wwwFieldPermissionLevel,
				languageFieldPermissionLevel,
				customerDvlaListFieldPermissionLevel,
				availableCustomerTypes,
				availableEmailSupportTypeList,
				availableCustomerCareTypeList,
				customerAddressDataFieldDescriptionList);
		return customerAddressDataOTO;
	}

	/**
	 * Resolves the list of field descriptors for customer address data
	 *
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return the list of field descriptors for customer address data
	 */
	private List<BCiFieldDescriptorOTO> resolveCustomerAddressDataFieldDescriptionList(
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerAddressDataFieldNameList(
				aCustomerFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCustomerAddressDataFieldNameList(
				aCustomerFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCustomerAddressDataFieldNameList(
				aCustomerFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	/**
	 * Resolves list of customer address data field names
	 *
	 * @param aCustomerFieldList The list of customer fields
	 * @param aOutputFields Indicates whether there are generated field names for output or input
	 * @return list of customer address data field names
	 */
	private List<String> resolveCustomerAddressDataFieldNameList(List<BCnCustomerField> aCustomerFieldList, boolean aOutputFields) {
		List<String> fieldNameList = new ArrayList<>();

		for (BCnCustomerField customerField : aCustomerFieldList) {
			String fieldName;

			if (BCnCustomerField.CUSTOMER_NATIONAL_IDENT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_NATIONAL_IDENT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_NATIONAL_IDENT;
			}
			else if (BCnCustomerField.CUSTOMER_LEGAL_NAME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_LEGAL_NAME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_LEGAL_NAME;
			}
			else if (BCnCustomerField.CUSTOMER_COMMERCIAL_NAME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_COMMERCIAL_NAME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_COMMERCIAL_NAME;
			}
			else if (BCnCustomerField.CUSTOMER_BUSINESS_TYPE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_BUSINESS_TYPE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_BUSINESS_TYPE_ID;
			}
			else if (BCnCustomerField.STREET.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.STREET
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.STREET;
			}
			else if (BCnCustomerField.STREET_NUMBER.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.STREET_NUMBER
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.STREET_NUMBER;
			}
			else if (BCnCustomerField.CITY.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CITY
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CITY;
			}
			else if (BCnCustomerField.ZIP.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.ZIP
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.ZIP;
			}
			else if (BCnCustomerField.COUNTRY.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.COUNTRY
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.COUNTRY_ID;
			}
			else if (BCnCustomerField.PHONE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.PHONE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.PHONE;

			}
			else if (BCnCustomerField.EMAIL.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.EMAIL
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.EMAIL;

			}
			else if (BCnCustomerField.WWW.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.WWW
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.WWW;

			}
			else if (BCnCustomerField.CUSTOMER_ORIGIN.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_ORIGIN
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_ORIGIN_ID;
				if (aOutputFields) {
					fieldNameList.add(BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_ORIGIN);
				}

			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_ADDRESS_DATA, paramName = "aChangedCustomerAddressDataITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aChangedCustomerAddressDataITO.customerId")
	public BCiProcessAwareModificationResultOTO modifyCustomerAddressData(
			BCiChangedCustomerAddressDataITO aChangedCustomerAddressDataITO,
			List<String> aConfirmedMessageCodeList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aChangedCustomerAddressDataITO.getCustomerId(), LockMode.PESSIMISTIC_WRITE);

		boolean updateLeaserFlagDependentData;
		if (!BCsObjectUtils.objectsEqual(customerEO.isLeaser(), aChangedCustomerAddressDataITO.isLeaser())) {

			if (!resolveIsMessageConfirmed(aConfirmedMessageCodeList, CUSTOMER_LEASER_FLAG_MODIFICATION_MESSAGE_CODE)) {
				String msg = customerEO.isLeaser()
						? BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_LEASERTOCUSTOMERWARNING)
						: BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERTOLEASERWARNING);

				BCigdSkippableMessageOTO skippableMessageOTO = customerTOHelper.fillSkippableMessageOTO(
						new BCcgdSkippableMessageOTO(),
						BCnMessageType.WARNING,
						msg,
						true,
						CUSTOMER_LEASER_FLAG_MODIFICATION_MESSAGE_CODE);

				BCiProcessAwareModificationResultOTO modificationResultOTO = customerTOHelper.fillProcessAwareModificationResultOTO(
						new BCcgdProcessAwareModificationResultOTO(),
						false,
						null,
						List.of(skippableMessageOTO),
						null,
						null,
						false);
				return modificationResultOTO;
			}
			updateLeaserFlagDependentData = true;
		}
		else {
			updateLeaserFlagDependentData = false;
		}

		boolean runSyncProcess = true;
		String processId = null;
		if (updateLeaserFlagDependentData) {
			BCcDataId customerId;
			BCcDataId leaserCustomerId;
			if (customerEO.isLeaser()) {
				customerId = customerEO.getCustomerId();
				leaserCustomerId = null;
			}
			else {
				customerId = null;
				leaserCustomerId = customerEO.getCustomerId();
			}

			Date relevantDate = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

			long carPoolAndProtocolLeaserCount = Long.sum(
					customerDAO.getCustomerCarPoolProfileLeaserCount(
							customerId,
							leaserCustomerId),
					protocolDAO.getProtocolLeaserCount(
							customerId,
							leaserCustomerId,
							null,
							null,
							relevantDate,
							null,
							false));

			long count;
			if (!customerEO.isLeaser()) {
				count = Long.sum(carPoolAndProtocolLeaserCount, protocolDAO.getProtocolBaseConditionLeaserCount(customerEO.getCustomerId()));
			}
			else {
				count = carPoolAndProtocolLeaserCount;
			}

			if (count > CUSTOMER_LEASER_UPDATE_BUFFER_SIZE) {
				processId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask ->
						updateCustomerAddressData(
								sessionUser,
								aChangedCustomerAddressDataITO,
								updateLeaserFlagDependentData,
								count,
								aProcessTask));
				runSyncProcess = false;
			}
		}

		if (runSyncProcess) {
			updateCustomerAddressData(sessionUser, aChangedCustomerAddressDataITO, updateLeaserFlagDependentData, null, null);
		}

		BCigdProcessAwareModificationResultOTO modificationResultOTO = customerTOHelper.fillProcessAwareModificationResultOTO(
				new BCcgdProcessAwareModificationResultOTO(),
				true,
				null,
				null,
				processId,
				processId != null ? BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERADDRESSUPDATEPROCESS) : null,
				false);

		return modificationResultOTO;
	}

	private void updateCustomerAddressData(
			BCiSessionUser aSessionUser,
			BCiChangedCustomerAddressDataITO aChangedCustomerAddressDataITO,
			boolean aUpdateLeaserFlagDependentData,
			Long aCount,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerAddressDataITO.getCustomerId();

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				aSessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean addressDataChanged = updateCustomerAddressData(
				aSessionUser,
				customerEO,
				aChangedCustomerAddressDataITO,
				customerFieldSecurityCondition);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerAddressDataITO.getChangeTimestamp());

		if (addressDataChanged) {
			customerCoreService.updateCustomerType(customerId, false, true);
			customerCoreService.updateCustomerResponsibleUsers(customerId);
			customerCoreService.updateCustomerPaymentTerm(aSessionUser, customerId);

			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
					customerId);
		}

		if (aUpdateLeaserFlagDependentData) {
			updateIsLeaserFlagDependentData(modificationContext, customerId, aCount, aProcessTask);
		}
	}

	/**
	 * Updates customer address data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerAddressDataITO Source data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return data changed
	 */
	private boolean updateCustomerAddressData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerAddressDataITO aCustomerAddressDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerId = aCustomerEO.getCustomerId();
		BCcMarketEO marketEO = aCustomerEO.getMarket();
		if (marketEO == null) {
			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		}

		BCcCustomerOriginEO customerOriginEO;
		if (aCustomerAddressDataITO.getCustomerOriginId() == null) {
			customerOriginEO = null;
		}
		else {
			customerOriginEO = customerDAO.getCustomerOrigin(aCustomerAddressDataITO.getCustomerOriginId(), LockMode.NONE);
		}
		BCcCustomerBusinessTypeEO customerBusinessTypeEO;
		if (aCustomerAddressDataITO.getCustomerBusinessTypeId() == null) {
			customerBusinessTypeEO = null;
		}
		else {
			customerBusinessTypeEO = customerDAO.getCustomerBusinessType(aCustomerAddressDataITO.getCustomerBusinessTypeId());
		}

		BCnCustomerBuyPhaseState customerBuyPhaseState;
		if (customerId == null) {
			customerBuyPhaseState = BCnCustomerBuyPhaseState.WARM;
		}
		else {
			customerBuyPhaseState = aCustomerEO.getCustomerBuyPhaseState();
		}

		BCnCustomerType customerType = aCustomerAddressDataITO.getCustomerType();
		if (BCnCustomerType.PROSPECTIVE_CUSTOMER.equals(customerType)) {
			customerBuyPhaseState = BCnCustomerBuyPhaseState.WARM;
		}
		else if (BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER.equals(customerType)) {
			customerBuyPhaseState = BCnCustomerBuyPhaseState.FREE;
		}

		BCcCountryEO countryEO;
		if (aCustomerAddressDataITO.getCountryId() == null) {
			countryEO = null;
		}
		else {
			countryEO = systemDAO.getCountry(aCustomerAddressDataITO.getCountryId());
		}

		BCcLanguageEO preferredLanguageEO;
		if (aCustomerAddressDataITO.getLanguageId() == null) {
			preferredLanguageEO = null;
		}
		else {
			preferredLanguageEO = systemDAO.getLanguage(aCustomerAddressDataITO.getLanguageId());

			BCcLanguageEO marketLanguageEO = aCustomerEO.getMarket().getPreferredLanguage();
			if (BCsObjectUtils.objectsEqual(preferredLanguageEO, marketLanguageEO)) {
				preferredLanguageEO = null;
			}
		}

		BCnPermissionLevel customerTypeFieldPermissionLevel = customerId == null ? BCnPermissionLevel.ENABLED
				: customerSecurityResolver.resolveCustomerAddressCustomerTypeFieldPermissionLevel(aSessionUser, customerId);

		String email = StringUtils.isEmpty(aCustomerAddressDataITO.getEmail()) ? null : aCustomerAddressDataITO.getEmail();
		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aCustomerAddressDataITO.getCustomerNationalIdent());

		validateCustomerAddressData(aCustomerAddressDataITO, aCustomerFieldSecurityCondition);
		validateCustomerNationalIdent(aCustomerEO, customerNationalIdent);
		validateCustomerVatIdent(aCustomerEO, aCustomerAddressDataITO.getCustomerVatIdent());
		validateDunsNumber(aCustomerEO, aCustomerAddressDataITO.getDunsNumber());
		validateCustomerType(aCustomerEO, aCustomerAddressDataITO.getCustomerType(), customerTypeFieldPermissionLevel);
		customerTOResolver.validateCustomerOrigin(customerOriginEO, marketEO, aCustomerEO.getCustomerCareType());
		customerTOResolver.validateCustomerBusinessType(customerBusinessTypeEO, marketEO, aCustomerEO.getCustomerCareType());
		customerTOResolver.validateCustomerLeaser(
				customerBusinessTypeEO,
				aCustomerAddressDataITO.isLeaser(),
				aCustomerAddressDataITO.getLeaserType(),
				aCustomerAddressDataITO.getTcoCode());

		/* Fill customer EO */
		boolean customerEmailDataChanged = validateAndUpdateValue(
				email,
				aCustomerEO.getEmail(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.EMAIL_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressEmailFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.EMAIL,
				aCustomerEO::setEmail,
				false);
		boolean customerAddressDataChanged = validateAndUpdateValue(
				customerNationalIdent,
				aCustomerEO.getCustomerNationalIdent(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCustomerNationalIdentFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_NATIONAL_IDENT,
				aCustomerEO::setCustomerNationalIdent,
				customerEmailDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCustomerVatIdent(),
				aCustomerEO.getCustomerVatIdent(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCustomerVatIdentFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_VAT_IDENT,
				aCustomerEO::setCustomerVatIdent,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCustomerLegalName(),
				aCustomerEO.getCustomerLegalName(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCustomerLegalNameFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_LEGAL_NAME,
				aCustomerEO::setCustomerLegalName,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCustomerCommercialName(),
				aCustomerEO.getCustomerCommercialName(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_COMMERCIAL_NAME_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCustomerCommercialNameFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_COMMERCIAL_NAME,
				aCustomerEO::setCustomerCommercialName,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getDunsNumber(),
				aCustomerEO.getDunsNumber(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.DUNS_NUMBER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressDunsNumberFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.DUNS_NUMBER,
				aCustomerEO::setDunsNumber,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getTcoCode(),
				aCustomerEO.getTcoCode(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.TCO_CODE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressTcoFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.TCO_CODE,
				aCustomerEO::setTcoCode,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCcbCode(),
				aCustomerEO.getCcbCode(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CCB_CODE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCcbFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CCB_CODE,
				aCustomerEO::setCcbCode,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getStreet(),
				aCustomerEO.getStreet(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressStreetFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.STREET,
				aCustomerEO::setStreet,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getStreetNumber(),
				aCustomerEO.getStreetNumber(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressStreetNumberFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.STREET_NUMBER,
				aCustomerEO::setStreetNumber,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCity(),
				aCustomerEO.getCity(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCityFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CITY,
				aCustomerEO::setCity,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getZip(),
				aCustomerEO.getZip(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressZipFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.ZIP,
				aCustomerEO::setZip,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getProvince(),
				aCustomerEO.getProvince(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.PROVINCE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressProvinceFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.PROVINCE,
				aCustomerEO::setProvince,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				countryEO,
				aCustomerEO.getCountry(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.COUNTRY_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCountryFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.COUNTRY,
				aCustomerEO::setCountry,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCustomerAddress1(),
				aCustomerEO.getCustomerAddress1(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_1_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddress1FieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_ADDRESS1,
				aCustomerEO::setCustomerAddress1,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getCustomerAddress2(),
				aCustomerEO.getCustomerAddress2(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ADDRESS_2_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddress2FieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_ADDRESS2,
				aCustomerEO::setCustomerAddress2,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getPhone(),
				aCustomerEO.getPhone(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressPhoneFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.PHONE,
				aCustomerEO::setPhone,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getFax(),
				aCustomerEO.getFax(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.FAX_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressFaxFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.FAX,
				aCustomerEO::setFax,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.getWww(),
				aCustomerEO.getWww(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressWwwFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.WWW,
				aCustomerEO::setWww,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				preferredLanguageEO,
				aCustomerEO.getPreferredLanguage(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressLanguageFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.LANGUAGE,
				aCustomerEO::setPreferredLanguage,
				customerAddressDataChanged);
		customerAddressDataChanged = updateValue(
				customerBuyPhaseState,
				aCustomerEO.getCustomerBuyPhaseState(),
				aCustomerEO::setCustomerBuyPhaseState,
				customerAddressDataChanged);
		customerAddressDataChanged = updateValue(
				customerOriginEO,
				aCustomerEO.getCustomerOrigin(),
				aCustomerEO::setCustomerOrigin,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				customerBusinessTypeEO,
				aCustomerEO.getCustomerBusinessType(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressCustomerBusinessTypeFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_BUSINESS_TYPE,
				aCustomerEO::setCustomerBusinessType,
				customerAddressDataChanged);
		customerAddressDataChanged = validateAndUpdateValue(
				aCustomerAddressDataITO.isLeaser(),
				aCustomerEO.isLeaser(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_LEASER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerAddressIsLeaserFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.LEASER,
				aCustomerEO::setLeaser,
				customerAddressDataChanged);
		customerAddressDataChanged = updateValue(
				aCustomerAddressDataITO.getLeaserType(),
				aCustomerEO.getLeaserType(),
				aCustomerEO::setLeaserType,
				customerAddressDataChanged);
		boolean customerDvlaListChanged = updateCustomerDvlaList(
				aCustomerEO,
				aCustomerAddressDataITO.getCustomerDvlaList());
		BCsFacadeValidationUtils.validateFieldModificationPermissionLevel(
				customerDvlaListChanged,
				() -> customerSecurityResolver.resolveCustomerDvlaListFieldPermissionLevel(
						aSessionUser,
						customerId),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_DVLA_LIST);
		customerAddressDataChanged = customerAddressDataChanged || customerDvlaListChanged;

		if (customerAddressDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aCustomerEO.setCustomerAddressChangedBy(userEO);
			aCustomerEO.setCustomerAddressChangedAt(currentDate);

			if (customerEmailDataChanged) {
				aCustomerEO.setEmailChangedBy(userEO);
				aCustomerEO.setEmailChangedAt(currentDate);
			}
		}

		return customerAddressDataChanged;
	}

	/**
	 * Validates the customer address data
	 *
	 * @param aCustomerAddressDataITO Customer address data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void validateCustomerAddressData(
			BCiCustomerAddressDataITO aCustomerAddressDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerAddressDataFieldNameList(
				aCustomerFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aCustomerAddressDataITO, mandatoryFieldNameList);
	}

	private void validateCustomerNationalIdent(BCcCustomerEO aCustomerEO, String aCustomerNationalIdent) {

		if (aCustomerNationalIdent == null) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerEO,
				aCustomerNationalIdent,
				(aValue) -> customerDAO.getCustomerList(aCustomerEO.getMarketId(), aCustomerNationalIdent, null, null, null),
				BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERNATIONALIDENTALREADYEXISTS,
				aCustomerNationalIdent);

	}

	private void validateCustomerVatIdent(BCcCustomerEO aCustomerEO, String aCustomerVatIdent) {

		if (aCustomerVatIdent == null) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerEO,
				aCustomerVatIdent,
				(aValue) -> customerDAO.getCustomerList(aCustomerEO.getMarketId(), null, aCustomerVatIdent, null, null),
				BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERVATIDENTALREADYEXISTS,
				aCustomerVatIdent);
	}

	private void validateDunsNumber(BCcCustomerEO aCustomerEO, String aDunsNumber) {

		if (aDunsNumber == null) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerEO,
				aDunsNumber,
				(aValue) -> customerDAO.getCustomerList(null, null, null, aDunsNumber, null),
				BCrgPSAFSBundle.CUSTOMER_FACADE_DUNSNUMBERALREADYEXISTS,
				aDunsNumber);

	}

	private BCnPermissionLevel resolveCustomerLeaserFieldPermissionLevel(
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			BCnPermissionLevel aFieldPermission) {

		if (!BCnPermissionLevel.ENABLED.equals(aFieldPermission)) {
			return aFieldPermission;
		}

		if (aCustomerBusinessTypeEO == null) {
			return BCnPermissionLevel.ENABLED;
		}

		if (aCustomerBusinessTypeEO.isLeaser()) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	private void updateIsLeaserFlagDependentData(
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerId,
			Long aCount,
			BCcProcessTask<Void> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.PESSIMISTIC_WRITE);

		Date relevantDate = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		BCcDataId customerId;
		BCcDataId leaserCustomerId;
		if (customerEO.isLeaser()) {
			customerId = customerEO.getCustomerId();
			leaserCustomerId = null;
		}
		else {
			customerId = null;
			leaserCustomerId = customerEO.getCustomerId();
		}

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			progressHolder = new BCcProgressHolder(aProcessTask, aCount);
		}
		else {
			progressHolder = null;
		}

		List<BCcCustomerCarPoolProfileLeaserEO> customerCarPoolProfileLeaserList = customerDAO.getCustomerCarPoolProfileLeaserList(
				customerId,
				leaserCustomerId);
		List<BCcProtocolLeaserEO> protocolLeaserList = protocolDAO.getProtocolLeaserList(
				customerId,
				leaserCustomerId,
				null,
				null,
				relevantDate,
				null,
				false);

		for (BCcCustomerCarPoolProfileLeaserEO customerCarPoolProfileLeaserEO : customerCarPoolProfileLeaserList) {
			customerDAO.deleteCustomerCarPoolProfileLeaser(customerCarPoolProfileLeaserEO);
			if (progressHolder != null) {
				progressHolder.update();
			}
		}

		for (BCcProtocolLeaserEO protocolLeaserEO : protocolLeaserList) {
			protocolTOResolver.terminateProtocolLeaser(aModificationContext, protocolLeaserEO, relevantDate);
			if (progressHolder != null) {
				progressHolder.update();
			}
		}

		if (!customerEO.isLeaser()) {
			List<BCcProtocolBaseConditionLeaserEO> protocolBaseConditionLeaserList = protocolDAO.getProtocolBaseConditionLeaserList(customerEO.getCustomerId());
			for (BCcProtocolBaseConditionLeaserEO protocolBaseConditionLeaserEO : protocolBaseConditionLeaserList) {
				protocolDAO.deleteProtocolBaseConditionLeaser(protocolBaseConditionLeaserEO);
				if (progressHolder != null) {
					progressHolder.update();
				}
			}
		}
	}

	private boolean updateCustomerDvlaList(
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerDvlaITO> aCustomerDvlaList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		// the DVLA code is always unique for a given customer
		Map<String, BCcCustomerDvlaEO> customerDvlaCodeMap = aCustomerEO.getCustomerDvlaCollection().stream()
				.collect(Collectors.toMap(BCcCustomerDvlaEO::getDvlaCode, e -> e));

		Set<String> usedDvlaCodeSet = new HashSet<>();
		boolean customerDvlaListChanged = false;

		for (BCiCustomerDvlaITO customerDvlaITO : aCustomerDvlaList) {

			BCcCustomerDvlaEO customerDvlaEO = customerDvlaCodeMap.remove(customerDvlaITO.getDvlaCode());
			validateCustomerDvla(aCustomerEO, customerDvlaITO, customerDvlaEO, usedDvlaCodeSet);
			usedDvlaCodeSet.add(customerDvlaITO.getDvlaCode());

			if (customerDvlaEO == null) {
				BCcCustomerDvlaEO newCustomerDvlaEO = new BCcCustomerDvlaEO();
				newCustomerDvlaEO.setDvlaCode(customerDvlaITO.getDvlaCode());
				newCustomerDvlaEO.setCustomer(aCustomerEO);

				customerDAO.insertCustomerDvla(newCustomerDvlaEO);
				customerDvlaListChanged = true;
			}
		}

		for (BCcCustomerDvlaEO customerDvlaEO : customerDvlaCodeMap.values()) {
			customerDAO.deleteCustomerDvla(customerDvlaEO);
			customerDvlaListChanged = true;
		}

		return customerDvlaListChanged;
	}

	private void validateCustomerDvla(
			BCcCustomerEO aCustomerEO,
			BCiCustomerDvlaITO aCustomerDvlaITO,
			BCcCustomerDvlaEO aCustomerDvlaEO,
			Set<String> aUsedDvlaCodeSet) {

		BCcDataId customerDvlaId = aCustomerDvlaITO.getCustomerDvlaId();
		if (customerDvlaId != null) {
			if (aCustomerDvlaEO != null) {
				if (!BCsObjectUtils.objectsEqual(aCustomerDvlaEO.getCustomer(), aCustomerEO)) {
					throw new IllegalArgumentException(
							"The customerDvlaId [" + customerDvlaId + "] corresponds to a different customer ["
									+ aCustomerDvlaEO.getCustomer().getCustomerId() + "]!");
				}
			}
			else {
				BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
				BCcCustomerDvlaEO customerDvlaEOForId = customerDAO.getCustomerDvla(customerDvlaId, LockMode.NONE);
				if (!customerDvlaEOForId.getCustomer().equals(aCustomerEO)) {
					throw new IllegalArgumentException(
							"The customerDvlaId [" + customerDvlaId + "] corresponds to a different customer ["
									+ customerDvlaEOForId.getCustomer().getCustomerId() + "]!");
				}
			}
		}

		String dvlaCode = aCustomerDvlaITO.getDvlaCode();
		if (StringUtils.isEmpty(dvlaCode)) {
			throw new IllegalArgumentException("The DVLA code can't be empty!");
		}

		if (aUsedDvlaCodeSet.contains(dvlaCode)) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMER_FACADE_DUPLICATEDVLACODE,
					dvlaCode);
			throw localizableException(message, BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER)
	public BCiCustomerCareDataOTO getCustomerCareDataForNewCustomer(BCnCustomerMarketDependentCareType aCustomerCareType, String aZip) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				false);

		List<BCnCustomerMarketDependentCareType> customerMarketDependentCareTypeList = resolveAvailableCustomerMarketCareTypeList(
				sessionUser,
				marketEO);

		boolean invalidCustomerCareType = customerMarketDependentCareTypeList.stream().noneMatch(e -> e.equals(aCustomerCareType));
		if (invalidCustomerCareType) {
			throw new IllegalArgumentException("The care type is not valid [" + aCustomerCareType + "]");
		}

		BCiCustomerCareDataOTO customerCareDataOTO = resolveCustomerCareDataForNewCustomer(
				sessionUser,
				aCustomerCareType,
				aZip,
				marketEO,
				customerFieldSecurityCondition);

		return customerCareDataOTO;
	}

	private BCiCustomerCareDataOTO resolveCustomerCareDataForNewCustomer(
			BCiSessionUser aSessionUser,
			BCnCustomerMarketDependentCareType aCustomerMarketDependentCareType,
			String aZip,
			BCcMarketEO aMarketEO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCnCustomerCareType customerCareType =
				aCustomerMarketDependentCareType != null ? aCustomerMarketDependentCareType.getCustomerCareType() : null;

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = resolveDefaultCustomerAreaAssigmentData(
				aSessionUser,
				customerCareType,
				aZip,
				aMarketEO);

		List<BCiFieldDescriptorOTO> customerCareDataFieldDescriptionList = resolveCustomerCareDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);

		BCnPermissionLevel publicCompanyFieldPermissionLevel = customerSecurityResolver.resolveCustomerCarePublicCompanyFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerBranchFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerActivityCodeFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerActivityCodeFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerBusinessClassificationFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBusinessClassificationFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerCategoryFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerCategoryFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerBranchExperienceFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerBranchExperienceCommentFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceCommentFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerTrafficLightFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerTrafficLightFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel customerTrafficLightCommentFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerTrafficLightCommentFieldPermissionLevel(
				aSessionUser,
				null);
		BCnPermissionLevel externalIfdbCustomerIdentificationFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareExternalIfdbCustomerIdentificationFieldPermissionLevel(
				aSessionUser,
				null);

		BCiCustomerCareDataOTO customerCareDataOTO = customerTOHelper.fillCustomerCareDataOTOForNewCustomer(
				new BCcgdCustomerCareDataOTO(),
				aMarketEO,
				aCustomerMarketDependentCareType,
				customerAreaAssigmentOTO,
				publicCompanyFieldPermissionLevel,
				customerBranchFieldPermissionLevel,
				customerActivityCodeFieldPermissionLevel,
				customerBusinessClassificationFieldPermissionLevel,
				customerCategoryFieldPermissionLevel,
				customerBranchExperienceFieldPermissionLevel,
				customerBranchExperienceCommentFieldPermissionLevel,
				customerTrafficLightFieldPermissionLevel,
				customerTrafficLightCommentFieldPermissionLevel,
				externalIfdbCustomerIdentificationFieldPermissionLevel,
				BCnPermissionLevel.ENABLED,
				customerCareDataFieldDescriptionList);

		return customerCareDataOTO;
	}

	private BCiCustomerAreaAssigmentOTO resolveDefaultCustomerAreaAssigmentData(
			BCiSessionUser aSessionUser,
			BCnCustomerCareType aCustomerCareType,
			String aZip,
			BCcMarketEO aMarketEO) {

		BCiKamDistrictAssigmentOTO kamDistrictAssigmentOTO = null;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType) && StringUtils.isNotEmpty(aZip)) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcKamDistrictEO kamDistrictEO = systemDAO.findKamDistrict(aMarketEO.getMarketId(), aZip);
			if (kamDistrictEO != null) {
				kamDistrictAssigmentOTO = systemTOResolver.getKamDistrictAssigment(kamDistrictEO, true);
			}
		}

		BCnPermissionLevel customerCareKamDistrictFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareKamDistrictFieldsPermissionLevel(
				aSessionUser,
				null,
				aCustomerCareType);
		BCnPermissionLevel customerCareSalesAreaFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareSalesAreaFieldsPermissionLevel(
				aSessionUser,
				null,
				aCustomerCareType);

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = customerTOHelper.fillCustomerAreaAssigmentOTOForNewCustomer(
				new BCcgdCustomerAreaAssigmentOTO(),
				kamDistrictAssigmentOTO,
				customerCareKamDistrictFieldsPermissionLevel,
				customerCareSalesAreaFieldsPermissionLevel,
				resolveIsPreferredKamDistrictMandatory(aCustomerCareType, aMarketEO)
						? BCnPermissionLevel.HIDDEN
						: customerCareKamDistrictFieldsPermissionLevel,
				customerCareKamDistrictFieldsPermissionLevel,
				BCnPermissionLevel.HIDDEN);

		return customerAreaAssigmentOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_CARE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerCareDataOTO getCustomerCareData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());
		BCiCustomerCareDataOTO customerCareDataOTO = resolveCustomerCareData(sessionUser, customerEO, customerFieldSecurityCondition);
		return customerCareDataOTO;
	}

	/**
	 * Resolves customer care data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerFieldSecurityCondition field condition
	 * @return customer care data
	 */
	private BCiCustomerCareDataOTO resolveCustomerCareData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = resolveCustomerAreaAssigment(aSessionUser, aCustomerEO);
		List<BCiExternalCustomerIdentificationOTO> externalIfdbCustomerIdentificationList = resolveExternalIfdbCustomerIdentificationList(
				aCustomerEO);

		BCnPermissionLevel publicCompanyFieldPermissionLevel = customerSecurityResolver.resolveCustomerCarePublicCompanyFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerBranchFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerActivityCodeFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerActivityCodeFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerBusinessClassificationFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBusinessClassificationFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerCategoryFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerCategoryFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerBranchExperienceFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerBranchExperienceCommentFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceCommentFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerTrafficLightFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerTrafficLightFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerTrafficLightCommentFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareCustomerTrafficLightCommentFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel externalIfdbCustomerIdentificationFieldPermissionLevel = customerSecurityResolver.resolveCustomerCareExternalIfdbCustomerIdentificationFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnPermissionLevel customerCareDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerCareDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		List<BCiFieldDescriptorOTO> customerCareDataFieldDescriptionList = resolveCustomerCareDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);

		BCiCustomerCareDataOTO customerCareDataOTO = customerTOHelper.fillCustomerCareDataOTO(
				new BCcgdCustomerCareDataOTO(),
				aCustomerEO,
				customerAreaAssigmentOTO,
				externalIfdbCustomerIdentificationList,
				publicCompanyFieldPermissionLevel,
				customerBranchFieldPermissionLevel,
				customerActivityCodeFieldPermissionLevel,
				customerBusinessClassificationFieldPermissionLevel,
				customerCategoryFieldPermissionLevel,
				customerBranchExperienceFieldPermissionLevel,
				customerBranchExperienceCommentFieldPermissionLevel,
				customerTrafficLightFieldPermissionLevel,
				customerTrafficLightCommentFieldPermissionLevel,
				externalIfdbCustomerIdentificationFieldPermissionLevel,
				customerCareDataModificationPermissionLevel,
				customerCareDataFieldDescriptionList);
		return customerCareDataOTO;
	}

	private BCiCustomerAreaAssigmentOTO resolveCustomerAreaAssigment(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		BCcKamDistrictEO kamDistrictEO = aCustomerEO.getKamDistrict();
		BCcKamDistrictEO preferredKamDistrictEO = aCustomerEO.getPreferredKamDistrict();

		BCiKamDistrictAssigmentOTO kamDistrictOTO =
				kamDistrictEO != null ? systemTOResolver.getKamDistrictAssigment(kamDistrictEO, true) : null;
		BCiKamDistrictAssigmentOTO preferredKamDistrictOTO =
				preferredKamDistrictEO != null ? systemTOResolver.getKamDistrictAssigment(preferredKamDistrictEO, true) : null;

		List<BCiCustomerSalesAreaItemOTO> customerSalesAreaList = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.sorted(Comparator.comparing(e -> e.getMarketMandant().getMandant().getMandant()))
				.map(customerSalesAreaEO -> resolveCustomerSalesAreaItem(aSessionUser, customerSalesAreaEO))
				.collect(Collectors.toList());

		BCnPermissionLevel customerCareKamDistrictFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareKamDistrictFieldsPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId(),
				null);
		BCnPermissionLevel customerCareSalesAreaFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareSalesAreaFieldsPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId(),
				null);
		BCnPermissionLevel kamDistrictGenerationReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				aSessionUser);

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = customerTOHelper.fillCustomerAreaAssigmentOTO(
				new BCcgdCustomerAreaAssigmentOTO(),
				aCustomerEO,
				kamDistrictOTO,
				preferredKamDistrictOTO,
				customerSalesAreaList,
				customerCareKamDistrictFieldsPermissionLevel,
				customerCareSalesAreaFieldsPermissionLevel,
				resolveIsPreferredKamDistrictMandatory(aCustomerEO.getCustomerCareType(), aCustomerEO.getMarket())
						? BCnPermissionLevel.HIDDEN
						: customerCareKamDistrictFieldsPermissionLevel,
				customerCareKamDistrictFieldsPermissionLevel,
				kamDistrictGenerationReportPermissionLevel);

		return customerAreaAssigmentOTO;
	}

	private BCiCustomerSalesAreaItemOTO resolveCustomerSalesAreaItem(
			BCiSessionUser aSessionUser,
			BCcCustomerSalesAreaEO aCustomerSalesAreaEO) {

		BCiCustomerSalesAreaAssigmentOTO salesAreaAssigmentOTO = resolveCustomerSalesAreaAssigment(
				aCustomerSalesAreaEO,
				aCustomerSalesAreaEO.getSalesArea());
		BCiCustomerSalesAreaAssigmentOTO preferredSalesAreaAssigmentOTO = resolveCustomerSalesAreaAssigment(
				aCustomerSalesAreaEO,
				aCustomerSalesAreaEO.getPreferredSalesArea());

		BCnPermissionLevel customerSalesAreaModificationPermissionLevel = customerSecurityResolver.resolveCustomerSalesAreaModificationPermissionLevel(
				aSessionUser,
				aCustomerSalesAreaEO.getCustomerSalesAreaId());
		BCnPermissionLevel customerSalesAreaDeletionPermissionLevel = customerSecurityResolver.resolveCustomerSalesAreaDeletionPermissionLevel(
				aSessionUser,
				aCustomerSalesAreaEO.getCustomerSalesAreaId());

		return customerTOHelper.fillCustomerSalesAreaItemOTO(
				new BCcgdCustomerSalesAreaItemOTO(),
				aCustomerSalesAreaEO,
				salesAreaAssigmentOTO,
				preferredSalesAreaAssigmentOTO,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.DISABLED,
				resolveIsPreferredSalesAreaMandatory(aCustomerSalesAreaEO) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				customerSalesAreaModificationPermissionLevel,
				customerSalesAreaDeletionPermissionLevel);
	}

	private BCiCustomerSalesAreaAssigmentOTO resolveCustomerSalesAreaAssigment(
			BCcCustomerSalesAreaEO aCustomerSalesAreaEO,
			BCcSalesAreaEO aSalesAreaEO) {

		if (aSalesAreaEO == null) {
			return null;
		}

		BCiCustomerSalesAreaAssigmentOTO customerSalesAreaAssigmentOTO = customerTOHelper.fillCustomerSalesAreaAssigmentOTO(
				new BCcgdCustomerSalesAreaAssigmentOTO(),
				aCustomerSalesAreaEO,
				aSalesAreaEO);

		return customerSalesAreaAssigmentOTO;
	}

	private List<BCiExternalCustomerIdentificationOTO> resolveExternalIfdbCustomerIdentificationList(BCcCustomerEO aCustomerEO) {

		Collection<BCcExternalCustomerEO> externalCustomerCollection = aCustomerEO.getExternalCustomerCollection();
		Map<BCcMarketMandantEO, String> externalCustomerIdentMap = externalCustomerCollection.stream()
				.filter(e -> e.getMarketMandant() != null)
				.filter(e -> e.getExternalDataIdent() != null)
				.filter(e -> BCnExternalSystemType.IFDB.getItemCode().equals(e.getExternalSystem().getExternalSystemCode()))
				.collect(Collectors.toMap(BCcExternalCustomerEO::getMarketMandant, BCcExternalCustomerEO::getExternalDataIdent));

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		List<BCcMarketMandantEO> marketMandantList = resolveExternalIfdbCustomerIdentificationMarketMandantList(marketEO);

		List<BCiExternalCustomerIdentificationOTO> externalCustomerIdentificationList = marketMandantList.stream().map(marketMandantEO -> customerTOHelper.fillExternalCustomerIdentificationOTO(
						new BCcgdExternalCustomerIdentificationOTO(),
						marketMandantEO.getMandant().getMandant(),
						externalCustomerIdentMap.get(marketMandantEO)))
				.collect(Collectors.toList());

		return externalCustomerIdentificationList;
	}

	private List<BCcMarketMandantEO> resolveExternalIfdbCustomerIdentificationMarketMandantList(BCcMarketEO aMarketEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcMarketMandantEO> marketMandantList = aMarketEO.getMarketMandantCollection().stream()
				.filter(e -> {
					BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(e.getMarketMandantId());
					return systemConfigurationEO.isProtocolManagementSupported();
				})
				.filter(aMarketMandantEO -> {
					BCnMandant mandant = aMarketMandantEO.getMandant().getMandant();
					/* HPTASK marketa.jarkovska 25.04.2023 13:28 add filter mandant PSA type */
					return true;
				})
				.sorted(Comparator.comparing(e -> e.getMandant().getMandant()))
				.collect(Collectors.toList());
		return marketMandantList;
	}

	/**
	 * Resolves the list of field descriptors for customer care data
	 *
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return the list of field descriptors for customer care data
	 */
	private List<BCiFieldDescriptorOTO> resolveCustomerCareDataFieldDescriptionList(
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerCareDataFieldNameList(
				aCustomerFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCustomerCareDataFieldNameList(
				aCustomerFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCustomerCareDataFieldNameList(aCustomerFieldSecurityCondition.getOptionalFieldList(), true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	/**
	 * Resolves list of customer care data field names
	 *
	 * @param aCustomerFieldList The list of customer fields
	 * @param aOutputFields Indicates whether there are generated field names for output or input
	 * @return list of customer care data field names
	 */
	private List<String> resolveCustomerCareDataFieldNameList(List<BCnCustomerField> aCustomerFieldList, boolean aOutputFields) {
		List<String> fieldNameList = new ArrayList<>();

		for (BCnCustomerField customerField : aCustomerFieldList) {
			String fieldName;

			if (BCnCustomerField.CUSTOMER_BRANCH.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_BRANCH
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_ITO.CUSTOMER_BRANCH_ID;
			}
			else if (BCnCustomerField.CUSTOMER_CATEGORY.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_CATEGORY
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_ITO.CUSTOMER_CATEGORY_ID;
			}
			else if (BCnCustomerField.CUSTOMER_TRAFFIC_LIGHT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_TRAFFIC_LIGHT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_ITO.CUSTOMER_TRAFFIC_LIGHT_ID;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CARE_DATA, paramName = "aChangedCustomerCareDataITO.customerId")
	public BCiProcessAwareModificationResultOTO modifyCustomerCareData(
			BCiChangedCustomerCareDataITO aChangedCustomerCareDataITO,
			List<String> aConfirmedMessageCodeList) {

		BCiSessionUser sessionUser = getSessionUser();

		Pair<BCiProcessAwareModificationResultOTO, BCcChangedCustomerAreaAssigmentData> result = getTransactionalConcurrencyMediator().execute(
				() -> modifyCustomerCareData(
						sessionUser,
						aChangedCustomerCareDataITO,
						aConfirmedMessageCodeList),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Customer care data modification");

		BCiProcessAwareModificationResultOTO modificationResultOTO = result.getLeft();
		if (modificationResultOTO != null) {
			return modificationResultOTO;
		}

		BCcChangedCustomerAreaAssigmentData changedData = result.getRight();
		BCcDataId customerId = aChangedCustomerCareDataITO.getCustomerId();

		String processId = null;
		if (changedData != null) {
			processId = getAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> updateSlaveCustomersCareData(
					customerId,
					changedData.isPreferredKamDistrictChanged(),
					changedData.getPreferredKamDistrictId(),
					changedData.isPreferredSalesAreaListChanged(),
					changedData.getUpdatedPreferredSalesAreaIdMap(),
					changedData.getDeletedPreferredSalesAreaIdList(),
					aProcessTask));
		}

		modificationResultOTO = customerTOHelper.fillProcessAwareModificationResultOTO(
				new BCcgdProcessAwareModificationResultOTO(),
				true,
				null,
				null,
				processId,
				processId != null ? BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_SLAVECUSTOMERCAREDATAUPDATEPROCESS) : null,
				processId != null);

		return modificationResultOTO;
	}

	private Pair<BCiProcessAwareModificationResultOTO, BCcChangedCustomerAreaAssigmentData> modifyCustomerCareData(
			BCiSessionUser aSessionUser,
			BCiChangedCustomerCareDataITO aChangedCustomerCareDataITO,
			List<String> aConfirmedMessageCodeList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerCareDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCcChangedCustomerAreaAssigmentData changedData = resolveChangedCustomerAreaAssignmentData(
				customerEO,
				aChangedCustomerCareDataITO.getCustomerAreaAssigment());

		boolean customerSlaveDataUpdateNecessary =
				BCnCustomerRelationType.MASTER.equals(customerEO.getCustomerRelationType()) && changedData.isCustomerAreaAssigmentChanged();
		if (BCnCustomerRelationType.MASTER.equals(customerEO.getCustomerRelationType())
				&& changedData.isCustomerAreaAssigmentChanged()) {

			List<Pair<String, String>> confirmationMessageList = new ArrayList<>();

			if (!resolveIsMessageConfirmed(aConfirmedMessageCodeList, SLAVE_CUSTOMERS_CARE_MODIFICATION_MESSAGE_CODE)) {
				confirmationMessageList.add(Pair.of(
						SLAVE_CUSTOMERS_CARE_MODIFICATION_MESSAGE_CODE,
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMER_FACADE_SLAVECUSTOMERMODIFICATION)));
			}

			if (!confirmationMessageList.isEmpty()) {
				List<BCiSkippableMessageOTO> skippableMessageList = confirmationMessageList.stream()
						.map(e -> customerTOHelper.fillSkippableMessageOTO(
								new BCcgdSkippableMessageOTO(),
								BCnMessageType.WARNING,
								e.getValue(),
								true,
								e.getKey()))
						.collect(Collectors.toList());

				return Pair.of(customerTOHelper.fillProcessAwareModificationResultOTO(
						new BCcgdProcessAwareModificationResultOTO(),
						false,
						null,
						skippableMessageList,
						null,
						null,
						false), null);
			}
		}

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				aSessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerCareDataITO.getChangeTimestamp());
		boolean dataChanged = updateCustomerCareData(
				aSessionUser,
				customerEO,
				aChangedCustomerCareDataITO,
				customerFieldSecurityCondition,
				false);

		if (dataChanged) {
			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, customerId);
		}

		if (customerSlaveDataUpdateNecessary) {
			Long slaveCustomerCount = customerDAO.getSlaveCustomerCount(customerId);

			if (slaveCustomerCount.intValue() < SLAVE_CUSTOMERS_CARE_DATA_UPDATE_BUFFER_SIZE) {
				updateSlaveCustomersCareData(
						customerId,
						changedData.isPreferredKamDistrictChanged(),
						changedData.getPreferredKamDistrictId(),
						changedData.isPreferredSalesAreaListChanged(),
						changedData.getUpdatedPreferredSalesAreaIdMap(),
						changedData.getDeletedPreferredSalesAreaIdList(),
						null);
				return Pair.of(null, null);
			}
			else {
				return Pair.of(null, changedData);
			}
		}
		else {
			return Pair.of(null, null);
		}
	}

	private BCcChangedCustomerAreaAssigmentData resolveChangedCustomerAreaAssignmentData(
			BCcCustomerEO aCustomerEO,
			BCiCustomerAreaAssigmentITO aCustomerAreaAssigmentITO) {

		BCcDataId newPreferredKamDistrictId = aCustomerAreaAssigmentITO.getPreferredKamDistrictId();
		BCcDataId oldPreferredKamDistrictId =
				aCustomerEO.getPreferredKamDistrict() == null ? null : aCustomerEO.getPreferredKamDistrict().getKamDistrictId();

		boolean isPreferredKamDistrictChanged = !BCsObjectUtils.objectsEqual(newPreferredKamDistrictId, oldPreferredKamDistrictId);

		Map<BCcDataId, BCcCustomerSalesAreaEO> customerSalesAreaMap = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.collect(Collectors.toMap(BCiMarketMandantDependentEO::getMarketMandantId, aCustomerSalesAreaEO -> aCustomerSalesAreaEO));

		Map<BCcDataId, BCcDataId> updatedPreferredSalesAreaIdMap = new HashMap<>();
		boolean isPreferredSalesAreaListChanged = false;
		for (BCiCustomerSalesAreaItemITO customerSalesAreaItemITO : aCustomerAreaAssigmentITO.getCustomerSalesAreaList()) {

			BCcCustomerSalesAreaEO customerSalesAreaEO = customerSalesAreaMap.remove(customerSalesAreaItemITO.getMarketMandantId());
			BCcDataId preferredSalesAreaId = customerSalesAreaEO == null ? null :
					customerSalesAreaEO.getPreferredSalesArea() == null ? null : customerSalesAreaEO.getPreferredSalesArea().getSalesAreaId();

			if (customerSalesAreaEO == null
					|| !BCsObjectUtils.objectsEqual(preferredSalesAreaId, customerSalesAreaItemITO.getPreferredSalesAreaId())) {
				updatedPreferredSalesAreaIdMap.put(
						customerSalesAreaItemITO.getMarketMandantId(),
						customerSalesAreaItemITO.getPreferredSalesAreaId());
				isPreferredSalesAreaListChanged = true;
			}
		}

		List<BCcDataId> deletedPreferredSalesAreaIdList = customerSalesAreaMap.values().stream()
				.map(BCiMarketMandantDependentEO::getMarketMandantId)
				.collect(Collectors.toList());

		if (!deletedPreferredSalesAreaIdList.isEmpty()) {
			isPreferredSalesAreaListChanged = true;
		}

		return new BCcChangedCustomerAreaAssigmentData(
				isPreferredKamDistrictChanged,
				newPreferredKamDistrictId,
				isPreferredSalesAreaListChanged,
				updatedPreferredSalesAreaIdMap,
				deletedPreferredSalesAreaIdList);
	}

	private void updateSlaveCustomersCareData(
			BCcDataId aCustomerId,
			boolean aIsPreferredKamDistrictChanged,
			BCcDataId aPreferredKamDistrictId,
			boolean aIsPreferredSalesAreaListChanged,
			Map<BCcDataId, BCcDataId> aUpdatedPreferredSalesAreaIdMap,
			List<BCcDataId> aDeletedPreferredSalesAreaIdList,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			Long count = getTransactionalConcurrencyMediator().execute(
					() -> customerDAO.getSlaveCustomerCount(aCustomerId),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Count data");
			progressHolder = new BCcProgressHolder(aProcessTask, (count / SLAVE_CUSTOMERS_CARE_DATA_UPDATE_BUFFER_SIZE) + 1);
		}
		else {
			progressHolder = null;
		}

		BCsConcurrencyUtils.executeInSkipablePagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) ->
						customerDAO.getCustomerIdList(
								null,
								null,
								null,
								null,
								null,
								null,
								aCustomerId,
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
								null,
								null,
								null,
								null,
								null,
								aLastId,
								aRecordCount),
				aList -> aList.forEach(aSlaveCustomerId -> {
					updateSlaveCustomerCareData(
							aCustomerId,
							aSlaveCustomerId,
							aIsPreferredKamDistrictChanged,
							aPreferredKamDistrictId,
							aIsPreferredSalesAreaListChanged,
							aUpdatedPreferredSalesAreaIdMap,
							aDeletedPreferredSalesAreaIdList);

					if (progressHolder != null) {
						progressHolder.update();
					}
				}),
				1000,
				SLAVE_CUSTOMERS_CARE_DATA_UPDATE_BUFFER_SIZE,
				getTransactionalOptimisticConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}

	private void updateSlaveCustomerCareData(
			BCcDataId aMasterCustomerId,
			BCcDataId aSlaveCustomerId,
			boolean aIsPreferredKamDistrictChanged,
			BCcDataId aPreferredKamDistrictId,
			boolean aIsPreferredSalesAreaListChanged,
			Map<BCcDataId, BCcDataId> aUpdatedPreferredSalesAreaIdMap,
			List<BCcDataId> aDeletedPreferredSalesAreaIdList) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO masterCustomerEO = customerDAO.getCustomer(aMasterCustomerId, LockMode.NONE);
		BCcCustomerEO slaveCustomerEO = customerDAO.getCustomer(aSlaveCustomerId, LockMode.PESSIMISTIC_WRITE);

		if (!BCsObjectUtils.objectsEqual(masterCustomerEO.getCustomerCareType(), slaveCustomerEO.getCustomerCareType())) {
			return;
		}

		boolean dataChanged = false;
		if (aIsPreferredKamDistrictChanged) {
			BCcDataId masterPreferredKamDistrictId =
					masterCustomerEO.getPreferredKamDistrict() == null ? null : masterCustomerEO.getPreferredKamDistrict().getKamDistrictId();
			if (BCsObjectUtils.objectsEqual(aPreferredKamDistrictId, masterPreferredKamDistrictId)) {

				validatePreferredKamDistrict(
						masterCustomerEO.getPreferredKamDistrict(),
						slaveCustomerEO.getPreferredKamDistrict(),
						slaveCustomerEO,
						BCnPermissionLevel.ENABLED);

				dataChanged = updateValue(masterCustomerEO.getPreferredKamDistrict(), slaveCustomerEO.getPreferredKamDistrict(),
						slaveCustomerEO::setPreferredKamDistrict, dataChanged);
			}
		}

		Map<BCcDataId, BCcCustomerSalesAreaEO> masterCustomerSalesAreaMap =
				masterCustomerEO.getCustomerSalesAreaCollection().stream()
						.collect(Collectors.toMap(BCcCustomerSalesAreaEO::getMarketMandantId, e -> e));
		Map<BCcDataId, BCcCustomerSalesAreaEO> slaveCustomerSalesAreaMap =
				slaveCustomerEO.getCustomerSalesAreaCollection().stream()
						.collect(Collectors.toMap(BCcCustomerSalesAreaEO::getMarketMandantId, e -> e));

		if (aIsPreferredSalesAreaListChanged) {
			BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
					getSessionUser(),
					true);

			for (Map.Entry<BCcDataId, BCcDataId> entry : aUpdatedPreferredSalesAreaIdMap.entrySet()) {
				BCcDataId marketMandantId = entry.getKey();
				BCcDataId preferredSalesAreaId = entry.getValue();
				BCcCustomerSalesAreaEO masterCustomerSalesAreaEO = masterCustomerSalesAreaMap.remove(marketMandantId);
				if (masterCustomerSalesAreaEO == null) {
					continue;
				}

				BCcDataId masterSalesAreaId =
						masterCustomerSalesAreaEO.getPreferredSalesArea() == null
								? null
								: masterCustomerSalesAreaEO.getPreferredSalesArea().getSalesAreaId();
				if (!BCsObjectUtils.objectsEqual(masterSalesAreaId, preferredSalesAreaId)) {
					continue;
				}

				BCcCustomerSalesAreaEO slaveCustomerSalesAreaEO = slaveCustomerSalesAreaMap.remove(marketMandantId);
				if (slaveCustomerSalesAreaEO == null) {
					slaveCustomerSalesAreaEO = new BCcCustomerSalesAreaEO();
					slaveCustomerSalesAreaEO.setCustomer(slaveCustomerEO);
					slaveCustomerSalesAreaEO.setMarketMandant(masterCustomerSalesAreaEO.getMarketMandant());
				}

				validatePreferredSalesArea(
						customerSecurityCondition,
						masterCustomerSalesAreaEO.getPreferredSalesArea(),
						slaveCustomerEO,
						masterCustomerSalesAreaEO.getMarketMandant());

				dataChanged = updateValue(
						masterCustomerSalesAreaEO.getPreferredSalesArea(),
						slaveCustomerSalesAreaEO.getPreferredSalesArea(),
						slaveCustomerSalesAreaEO::setPreferredSalesArea,
						dataChanged);

				if (slaveCustomerSalesAreaEO.getCustomerSalesAreaId() == null) {
					customerDAO.insertCustomerSalesArea(slaveCustomerSalesAreaEO);
				}
			}
		}

		for (BCcDataId marketMandantId : aDeletedPreferredSalesAreaIdList) {
			BCcCustomerSalesAreaEO masterCustomerSalesAreaEO = masterCustomerSalesAreaMap.get(marketMandantId);
			if (masterCustomerSalesAreaEO != null) {
				continue;
			}
			BCcCustomerSalesAreaEO slaveCustomerSalesAreaEO = slaveCustomerSalesAreaMap.get(marketMandantId);
			if (slaveCustomerSalesAreaEO != null) {
				customerDAO.deleteCustomerSalesArea(slaveCustomerSalesAreaEO);
				dataChanged = true;
			}
		}

		if (dataChanged) {
			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, slaveCustomerEO.getCustomerId());
		}

	}

	/**
	 * Updates customer care data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerCareDataITO Source data
	 * @param aCustomerFieldSecurityCondition field condition
	 * @param aIsNewCustomer is new customer
	 * @return is data changed
	 */
	private boolean updateCustomerCareData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerCareDataITO aCustomerCareDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition,
			boolean aIsNewCustomer) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		if (marketEO == null) {
			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		}

		BCcCustomerBranchEO customerBranchEO;
		if (aCustomerCareDataITO.getCustomerBranchId() == null) {
			customerBranchEO = null;
		}
		else {
			customerBranchEO = customerDAO.getCustomerBranch(aCustomerCareDataITO.getCustomerBranchId(), LockMode.NONE);
		}

		BCcCustomerBusinessClassificationEO customerBusinessClassificationEO;
		if (aCustomerCareDataITO.getCustomerBusinessClassificationId() == null) {
			customerBusinessClassificationEO = null;
		}
		else {
			customerBusinessClassificationEO = customerDAO.getCustomerBusinessClassification(aCustomerCareDataITO.getCustomerBusinessClassificationId());
		}

		BCcCustomerCategoryEO customerCategoryEO;
		if (aCustomerCareDataITO.getCustomerCategoryId() == null) {
			customerCategoryEO = null;
		}
		else {
			customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCareDataITO.getCustomerCategoryId());
		}

		BCcCustomerTrafficLightEO customerTrafficLightEO;
		if (aCustomerCareDataITO.getCustomerTrafficLightId() == null) {
			customerTrafficLightEO = null;
		}
		else {
			customerTrafficLightEO = customerDAO.getCustomerTrafficLight(aCustomerCareDataITO.getCustomerTrafficLightId());
		}

		validateCustomerCareData(aCustomerCareDataITO, aCustomerFieldSecurityCondition);
		validateCustomerBranch(customerBranchEO, marketEO);
		validateCustomerBusinessClassification(customerBusinessClassificationEO, marketEO);
		validateCustomerTrafficLight(customerTrafficLightEO, marketEO);

		BCnPermissionLevel customerCareKamDistrictFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareKamDistrictFieldsPermissionLevel(
				aSessionUser,
				aIsNewCustomer ? null : aCustomerEO.getCustomerId(),
				aCustomerEO.getCustomerCareType());
		BCnPermissionLevel customerCareSalesAreaFieldsPermissionLevel = customerSecurityResolver.resolveCustomerCareSalesAreaFieldsPermissionLevel(
				aSessionUser,
				aIsNewCustomer ? null : aCustomerEO.getCustomerId(),
				aCustomerEO.getCustomerCareType());

		boolean changed = updateCustomerAreaAssigment(
				aSessionUser,
				aCustomerCareDataITO.getCustomerAreaAssigment(),
				aCustomerEO,
				marketEO,
				customerCareKamDistrictFieldsPermissionLevel,
				customerCareSalesAreaFieldsPermissionLevel,
				aCustomerSalesAreaEO -> customerSecurityResolver.resolveCustomerSalesAreaDeletionPermissionLevel(
						aSessionUser,
						aCustomerSalesAreaEO.getCustomerSalesAreaId()));
		changed = validateAndUpdateValue(
				customerBranchEO,
				aCustomerEO.getCustomerBranch(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerBranchFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_BRANCH,
				aCustomerEO::setCustomerBranch,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCareDataITO.getCustomerActivityCode(),
				aCustomerEO.getCustomerActivityCode(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerActivityCodeFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_ACTIVITY_CODE,
				aCustomerEO::setCustomerActivityCode,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCareDataITO.isPublicCompany(),
				aCustomerEO.isPublicCompany(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PUBLIC_COMPANY_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCarePublicCompanyFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.PUBLIC_COMPANY,
				aCustomerEO::setPublicCompany,
				changed);
		changed = validateAndUpdateValue(
				customerBusinessClassificationEO,
				aCustomerEO.getCustomerBusinessClassification(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerBusinessClassificationFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_BUSINESS_CLASSIFICATION,
				aCustomerEO::setCustomerBusinessClassification,
				changed);
		changed = validateAndUpdateValue(
				customerCategoryEO,
				aCustomerEO.getCustomerCategory(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerCategoryFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_CATEGORY,
				aCustomerEO::setCustomerCategory,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCareDataITO.getCustomerBranchExperience(),
				aCustomerEO.getCustomerBranchExperience(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_BRANCH_EXPERIENCE,
				aCustomerEO::setCustomerBranchExperience,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCareDataITO.getCustomerBranchExperienceComment(),
				aCustomerEO.getCustomerBranchExperienceComment(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_COMMENT_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerBranchExperienceCommentFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_BRANCH_EXPERIENCE_COMMENT,
				aCustomerEO::setCustomerBranchExperienceComment,
				changed);
		changed = validateAndUpdateValue(
				customerTrafficLightEO,
				aCustomerEO.getCustomerTrafficLight(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerTrafficLightFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_TRAFFIC_LIGHT,
				aCustomerEO::setCustomerTrafficLight,
				changed);
		changed = validateAndUpdateValue(
				aCustomerCareDataITO.getCustomerTrafficLightComment(),
				aCustomerEO.getCustomerTrafficLightComment(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerCareCustomerTrafficLightCommentFieldPermissionLevel(
						aSessionUser,
						aIsNewCustomer ? null : aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.CUSTOMER_TRAFFIC_LIGHT_COMMENT,
				aCustomerEO::setCustomerTrafficLightComment,
				changed);
		changed = updateExternalIfdbCustomerIdentificationList(aSessionUser, aCustomerEO, aCustomerCareDataITO, aIsNewCustomer, changed);

		return changed;
	}

	private boolean updateExternalIfdbCustomerIdentificationList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerCareDataITO aCustomerCareDataITO,
			boolean aIsNewCustomer,
			boolean aChanged) {

		List<BCiExternalCustomerIdentificationITO> externalIfdbCustomerIdentificationList = aCustomerCareDataITO.getExternalIfdbCustomerIdentificationList();

		if (aIsNewCustomer) {
			if (!externalIfdbCustomerIdentificationList.isEmpty()) {
				throw new IllegalArgumentException("The external IFDB customer identification list has to be empty for the new customer!");
			}
			return aChanged;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCnPermissionLevel permissionLevel = customerSecurityResolver.resolveCustomerCareExternalIfdbCustomerIdentificationFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		List<BCcMarketMandantEO> marketMandantList = resolveExternalIfdbCustomerIdentificationMarketMandantList(marketEO);

		BCcExternalSystemEO ifdbExternalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.IFDB.getItemCode());

		Collection<BCcExternalCustomerEO> externalCustomerCollection = aCustomerEO.getExternalCustomerCollection();
		Map<BCcMarketMandantEO, BCcExternalCustomerEO> externalCustomerIdentMap = externalCustomerCollection.stream()
				.filter(e -> e.getMarketMandant() != null)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystem(), ifdbExternalSystemEO))
				.collect(Collectors.toMap(BCcExternalCustomerEO::getMarketMandant, aExternalCustomerEO -> aExternalCustomerEO));

		Map<BCnMandant, BCiExternalCustomerIdentificationITO> externalIfdbCustomerIdentificationMap = externalIfdbCustomerIdentificationList.stream()
				.collect(Collectors.toMap(
						BCiExternalCustomerIdentificationITO::getMandant,
						aExternalCustomerIdentificationITO -> aExternalCustomerIdentificationITO));

		boolean changed = aChanged;
		for (BCcMarketMandantEO marketMandantEO : marketMandantList) {
			BCnMandant mandant = marketMandantEO.getMandant().getMandant();

			BCcExternalCustomerEO externalCustomerEO = externalCustomerIdentMap.get(marketMandantEO);
			BCiExternalCustomerIdentificationITO externalCustomerIdentificationITO = externalIfdbCustomerIdentificationMap.remove(mandant);

			if (externalCustomerIdentificationITO != null) {
				String originalExternalCustomerIdent = externalCustomerEO == null ? null : externalCustomerEO.getExternalDataIdent();

				validateValue(
						originalExternalCustomerIdent,
						externalCustomerIdentificationITO.getExternalCustomerIdent(),
						false,
						permissionLevel,
						BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.EXTERNAL_IFDB_CUSTOMER_IDENTIFICATION_LIST);

				if (externalCustomerEO == null) {
					if (StringUtils.isEmpty(externalCustomerIdentificationITO.getExternalCustomerIdent())) {
						continue;
					}

					BCcExternalCustomerEO newExternalCustomerEO = new BCcExternalCustomerEO();
					newExternalCustomerEO.setCustomer(aCustomerEO);
					newExternalCustomerEO.setExternalSystem(ifdbExternalSystemEO);
					newExternalCustomerEO.setMarketMandant(marketMandantEO);
					newExternalCustomerEO.setExternalDataIdent(externalCustomerIdentificationITO.getExternalCustomerIdent());
					newExternalCustomerEO.setExternalDataChangedAt(null);
					newExternalCustomerEO.setExportRequired(false);
					newExternalCustomerEO.setLastExternalExportLog(null);

					customerDAO.insertExternalCustomer(newExternalCustomerEO);

					changed = true;
				}
				else {
					changed = updateValue(
							externalCustomerIdentificationITO.getExternalCustomerIdent(),
							externalCustomerEO.getExternalDataIdent(),
							externalCustomerEO::setExternalDataIdent,
							changed);
				}
			}
			else {
				throw new IllegalArgumentException("The external IFDB customer identification for mandant [" + mandant + "] is not set!");
			}
		}

		if (!externalIfdbCustomerIdentificationMap.isEmpty()) {
			for (BCnMandant mandant : externalIfdbCustomerIdentificationMap.keySet()) {
				throw new IllegalArgumentException(
						"The external IFDB customer identification for mandant [" + mandant + "] is not supported!");
			}
		}
		return changed;
	}

	private boolean updateCustomerAreaAssigment(
			BCiSessionUser aSessionUser,
			BCiCustomerAreaAssigmentITO aCustomerAreaAssigmentITO,
			BCcCustomerEO aCustomerEO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aCustomerCareKamDistrictFieldsPermissionLevel,
			BCnPermissionLevel aCustomerCareSalesAreaFieldsPermissionLevel,
			Function<BCcCustomerSalesAreaEO, BCnPermissionLevel> aCustomerSalesAreaDeletionPermissionResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcKamDistrictEO preferredKamDistrictEO;
		if (aCustomerAreaAssigmentITO.getPreferredKamDistrictId() == null) {
			preferredKamDistrictEO = null;
		}
		else {
			preferredKamDistrictEO = systemDAO.getKamDistrict(aCustomerAreaAssigmentITO.getPreferredKamDistrictId(), LockMode.NONE);
		}
		BCcCustomerClassificationEO customerClassificationEO;
		if (aCustomerAreaAssigmentITO.getCustomerClassificationId() == null) {
			customerClassificationEO = null;
		}
		else {
			customerClassificationEO = customerDAO.getCustomerClassification(aCustomerAreaAssigmentITO.getCustomerClassificationId());
		}

		validatePreferredKamDistrict(
				preferredKamDistrictEO,
				aCustomerEO.getPreferredKamDistrict(),
				aCustomerEO,
				aCustomerCareKamDistrictFieldsPermissionLevel);
		validateCustomerClassification(
				customerClassificationEO,
				aCustomerEO.getCustomerClassification(),
				aCustomerEO.getCustomerCareType(),
				aMarketEO,
				aCustomerCareKamDistrictFieldsPermissionLevel);

		boolean changed = updateCustomerSalesAreas(
				aSessionUser,
				aCustomerEO,
				aCustomerAreaAssigmentITO.getCustomerSalesAreaList(),
				aCustomerCareSalesAreaFieldsPermissionLevel,
				aCustomerSalesAreaDeletionPermissionResolver);
		changed = updateValue(preferredKamDistrictEO, aCustomerEO.getPreferredKamDistrict(), aCustomerEO::setPreferredKamDistrict, changed);
		changed = updateValue(
				customerClassificationEO,
				aCustomerEO.getCustomerClassification(),
				aCustomerEO::setCustomerClassification,
				changed);

		return changed;
	}

	/**
	 * Validates the customer care data
	 *
	 * @param aCustomerCareDataITO Customer care data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void validateCustomerCareData(
			BCiCustomerCareDataITO aCustomerCareDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<BCnCustomerField> mandatoryFieldList = aCustomerFieldSecurityCondition.getMandatoryFieldList();
		List<String> mandatoryFieldNameList = resolveCustomerCareDataFieldNameList(mandatoryFieldList, false);

		validateMandatoryFields(aCustomerCareDataITO, mandatoryFieldNameList);
	}

	private void validateCustomerOwners(BCcCustomerEO aCustomerEO) {

		List<String> invalidContextList = new ArrayList<>();
		boolean isCustomerOwnerValid = customerCoreService.validateCustomerOwner(aCustomerEO.getCustomerId(), invalidContextList);
		if (!isCustomerOwnerValid) {
			if (invalidContextList.isEmpty()) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTONERWITHOUTOWNER1),
						null,
						BCnMessageType.WARNING);
			}
			else {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTONERWITHOUTCONTEXTOWNER,
								StringUtils.join(invalidContextList, ",")),
						null,
						BCnMessageType.WARNING);
			}
		}
	}

	/**
	 * Validates the customer branch
	 *
	 * @param aCustomerBranchEO Customer branch
	 * @param aMarketEO market
	 */
	private void validateCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO, BCcMarketEO aMarketEO) {
		if (aCustomerBranchEO == null) {
			return;
		}

		BCcCustomerBranchGroupEO customerBranchGroupEO = aCustomerBranchEO.getCustomerBranchGroup();
		if (!BCsObjectUtils.objectsEqual(customerBranchGroupEO.getMarket(), aMarketEO)) {
			throw new BCxInvalidDataException("Invalid customer branch [" + aCustomerBranchEO.getCustomerBranchName()
					+ "]. It doesn't belong to the market [" + aMarketEO.getMarketName() + "]!");
		}
	}

	private void validateCustomerBusinessClassification(
			BCcCustomerBusinessClassificationEO aCustomerBusinessClassificationEO,
			BCcMarketEO aMarketEO) {
		if (aCustomerBusinessClassificationEO == null) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aCustomerBusinessClassificationEO.getMarket(), aMarketEO)) {
			throw new BCxInvalidDataException(
					"Invalid customer business classification [" + aCustomerBusinessClassificationEO.getCustomerBusinessClassificationName()
							+ "]. It doesn't belong to the market [" + aMarketEO.getMarketName() + "]!");
		}
	}

	private void validateCustomerTrafficLight(BCcCustomerTrafficLightEO aCustomerTrafficLightEO, BCcMarketEO aMarketEO) {

		if (aCustomerTrafficLightEO == null) {
			return;
		}

		if (aCustomerTrafficLightEO.isInternational() != aMarketEO.isInternationalMarket()) {
			throw new BCxInvalidDataException(
					"Invalid customer traffic light [" + aCustomerTrafficLightEO.getCustomerTrafficLightName()
							+ "], it must be " + (aMarketEO.isInternationalMarket() ? "international" : "national") + "!");
		}
	}

	private boolean updateCustomerSalesAreas(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerSalesAreaItemITO> aCustomerSalesAreaList,
			BCnPermissionLevel aCustomerCareSalesAreaFieldsPermissionLevel,
			Function<BCcCustomerSalesAreaEO, BCnPermissionLevel> aCustomerSalesAreaDeletionPermissionResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (BCnCustomerCareType.DEALER.equals(aCustomerEO.getCustomerCareType())) {
			if (aCustomerSalesAreaList.isEmpty()) {
				throw new IllegalArgumentException("Customer must have at least one sales area!");
			}
		}
		else {
			if (!aCustomerSalesAreaList.isEmpty()) {
				throw new IllegalArgumentException("Customer can not have any sales area!");
			}
		}

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				true);
		BCiGeneralMarketMandantSecurityCondition customerSalesAreaSecurityCondition = customerSecurityResolver.resolveCustomerSalesAreaSecurityCondition(
				aSessionUser,
				true);

		Map<BCcDataId, BCcCustomerSalesAreaEO> customerSalesAreaMap = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.collect(Collectors.toMap(BCiMarketMandantDependentEO::getMarketMandantId, aCustomerSalesAreaEO -> aCustomerSalesAreaEO));

		boolean changed = false;
		for (BCiCustomerSalesAreaItemITO customerSalesAreaItemITO : aCustomerSalesAreaList) {

			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerSalesAreaItemITO.getMarketMandantId());
			BCcCustomerSalesAreaEO customerSalesAreaEO = customerSalesAreaMap.remove(customerSalesAreaItemITO.getMarketMandantId());

			BCcDataId salesAreaId = customerSalesAreaItemITO.getPreferredSalesAreaId();
			BCcSalesAreaEO salesAreaEO = salesAreaId != null ? systemDAO.getSalesArea(salesAreaId, LockMode.NONE) : null;

			validatePreferredSalesArea(customerSecurityCondition, salesAreaEO, aCustomerEO, marketMandantEO);

			if (customerSalesAreaEO == null) {
				validateMarketMandant(customerSalesAreaSecurityCondition.getMarketMandantCondition(), marketMandantEO);

				customerSalesAreaEO = new BCcCustomerSalesAreaEO();
				customerSalesAreaEO.setMarketMandant(marketMandantEO);
				customerSalesAreaEO.setCustomer(aCustomerEO);
				customerSalesAreaEO.setPreferredSalesArea(salesAreaEO);

				customerDAO.insertCustomerSalesArea(customerSalesAreaEO);
				changed = true;
			}
			else {
				BCcDataId customerSalesAreaId = customerSalesAreaEO.getCustomerSalesAreaId();
				changed = validateAndUpdateValue(
						salesAreaEO,
						customerSalesAreaEO.getPreferredSalesArea(),
						resolveIsPreferredSalesAreaMandatory(customerSalesAreaEO),
						() -> customerSecurityResolver.resolveCustomerSalesAreaModificationPermissionLevel(
								aSessionUser,
								customerSalesAreaId),
						"Preferred sales area",
						customerSalesAreaEO::setPreferredSalesArea,
						changed);
			}

			if (customerSalesAreaEO.getFinalSalesArea() == null) {
				throw new IllegalArgumentException("Final sales area can not be null!");
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerCareSalesAreaFieldsPermissionLevel) && changed) {
			throw new IllegalStateException("Sales areas can not be changed!");
		}

		for (BCcCustomerSalesAreaEO customerSalesAreaEO : customerSalesAreaMap.values()) {
			BCnPermissionLevel permissionLevel = aCustomerSalesAreaDeletionPermissionResolver.apply(customerSalesAreaEO);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new IllegalArgumentException("User can not delete customer sales area!");
			}

			customerDAO.deleteCustomerSalesArea(customerSalesAreaEO);
			changed = true;
		}

		return changed;
	}

	private void validatePreferredSalesArea(
			BCiCustomerSecurityCondition aCustomerSecurityCondition,
			BCcSalesAreaEO aSalesAreaEO,
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO) {

		if (aSalesAreaEO == null) {
			return;
		}

		BCsFacadeValidationUtils.validateSalesAreaType(
				aSalesAreaEO,
				resolveSupportedSalesAreaTypeList(aCustomerSecurityCondition.getSalesAreaTypeList(), CUSTOMER_SALES_AREA_TYPE_SET));
		BCsFacadeValidationUtils.validateMarketContext(aCustomerEO.getMarket(), aSalesAreaEO);
		BCsFacadeValidationUtils.validateMarketMandantContext(aMarketMandantEO, aSalesAreaEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CARE_TYPE, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerCareTypeModificationDataOTO getCustomerCareTypeModificationData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCnCustomerCareType customerCareType = resolveModifiedCustomerCareType(customerEO);

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = resolveDefaultCustomerAreaAssigmentData(
				sessionUser,
				customerCareType,
				customerEO.getZip(),
				customerEO.getMarket());

		BCcCustomerBusinessTypeEO targetCustomerBusinessTypeEO = null;
		if (customerEO.getCustomerBusinessType() != null) {
			BCcCustomerBusinessTypeConversionEO customerBusinessTypeConversionEO = customerDAO.findCustomerBusinessTypeConversion(
					customerEO.getCustomerBusinessType().getCustomerBusinessTypeId(),
					customerEO.getCustomerCareType(),
					customerCareType);

			if (customerBusinessTypeConversionEO != null) {
				targetCustomerBusinessTypeEO = customerBusinessTypeConversionEO.getTargetCustomerBusinessType();
			}
		}

		Date minimalValidSince = customerTOResolver.resolveMinimalProtocolValidUntilForCustomerCareTypeModification();
		String msg;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_KAMTODEALERWARNING);
		}
		else {
			msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_DEALERTOKAMWARNING);
		}

		List<BCiFieldDescriptorOTO> fieldDescriptionList = resolveCustomerCareTypeModificationDataFieldDescriptionList(customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty()));

		BCiCustomerCareTypeModificationDataOTO customerCareTypeModificationDataOTO = customerTOHelper.fillCustomerCareTypeModificationDataOTO(
				new BCcgdCustomerCareTypeModificationDataOTO(),
				customerEO,
				customerCareType,
				targetCustomerBusinessTypeEO,
				minimalValidSince,
				minimalValidSince,
				customerAreaAssigmentOTO,
				msg,
				fieldDescriptionList);

		return customerCareTypeModificationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CARE_TYPE, paramName = "aCustomerCareTypeModificationDataITO.customerId")
	public void modifyCustomerCareType(BCiCustomerCareTypeModificationDataITO aCustomerCareTypeModificationDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerCareTypeModificationDataITO.getCustomerId(), LockMode.NONE);
		customerEO.setChangeTimestamp(aCustomerCareTypeModificationDataITO.getChangeTimestamp());

		/* Data loading */

		BCcCustomerBusinessTypeEO customerBusinessTypeEO;
		if (aCustomerCareTypeModificationDataITO.getCustomerBusinessTypeId() == null) {
			customerBusinessTypeEO = null;
		}
		else {
			customerBusinessTypeEO = customerDAO.getCustomerBusinessType(aCustomerCareTypeModificationDataITO.getCustomerBusinessTypeId());
		}

		BCcCustomerOriginEO customerOriginEO;
		if (aCustomerCareTypeModificationDataITO.getCustomerOriginId() == null) {
			customerOriginEO = null;
		}
		else {
			customerOriginEO = customerDAO.getCustomerOrigin(aCustomerCareTypeModificationDataITO.getCustomerOriginId(), LockMode.NONE);
		}

		BCnCustomerCareType customerCareType = aCustomerCareTypeModificationDataITO.getCustomerCareType().getCustomerCareType();
		/* Data validations */

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		List<String> mandatoryFieldNameList = resolveCustomerCareTypeModificationDataFieldNameList(
				customerFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aCustomerCareTypeModificationDataITO, mandatoryFieldNameList);

		if (!BCsObjectUtils.objectsEqual(customerCareType, resolveModifiedCustomerCareType(customerEO))) {
			throw new IllegalArgumentException("Unexpected care type [" + customerCareType + "]");
		}

		Date validUntil = normalizeValidUntil(aCustomerCareTypeModificationDataITO.getProtocolValidUntil());
		customerTOResolver.updateCustomerCareType(
				customerEO,
				customerCareType,
				validUntil,
				customerOriginEO,
				customerBusinessTypeEO,
				aCustomerEO -> updateCustomerAreaAssigment(
						sessionUser,
						aCustomerCareTypeModificationDataITO.getCustomerAreaAssigment(),
						aCustomerEO,
						aCustomerEO.getMarket(),
						BCnPermissionLevel.ENABLED,
						BCnPermissionLevel.ENABLED,
						aCustomerSalesAreaEO -> BCnPermissionLevel.ENABLED),
				(aProtocolEO, aValidUntil) -> protocolTOResolver.terminateProtocol(sessionUser, aProtocolEO, aValidUntil));

	}

	private BCnCustomerCareType resolveModifiedCustomerCareType(BCcCustomerEO aCustomerEO) {
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			return BCnCustomerCareType.DEALER;
		}
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			return BCnCustomerCareType.KEY_ACCOUNT_MANAGER;
		}

		throw new IllegalStateException("Unsupported care type! [" + customerCareType + "]!");
	}

	/**
	 * Resolves the list of field descriptors for customer address data
	 *
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return the list of field descriptors for customer address data
	 */
	private List<BCiFieldDescriptorOTO> resolveCustomerCareTypeModificationDataFieldDescriptionList(
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerCareTypeModificationDataFieldNameList(
				aCustomerFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCustomerCareTypeModificationDataFieldNameList(
				aCustomerFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCustomerCareTypeModificationDataFieldNameList(
				aCustomerFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	/**
	 * Resolves list of customer address data field names
	 *
	 * @param aCustomerFieldList The list of customer fields
	 * @param aOutputFields Indicates whether there are generated field names for output or input
	 * @return list of customer address data field names
	 */
	private List<String> resolveCustomerCareTypeModificationDataFieldNameList(
			List<BCnCustomerField> aCustomerFieldList,
			boolean aOutputFields) {
		List<String> fieldNameList = new ArrayList<>();

		for (BCnCustomerField customerField : aCustomerFieldList) {
			String fieldName;

			if (BCnCustomerField.CUSTOMER_BUSINESS_TYPE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_TYPE_MODIFICATION_DATA_OTO.CUSTOMER_BUSINESS_TYPE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_TYPE_MODIFICATION_DATA_ITO.CUSTOMER_BUSINESS_TYPE_ID;
			}
			else if (BCnCustomerField.CUSTOMER_ORIGIN.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_TYPE_MODIFICATION_DATA_OTO.CUSTOMER_ORIGIN
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_TYPE_MODIFICATION_DATA_ITO.CUSTOMER_ORIGIN_ID;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PROFILE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerProfileDataOTO getCustomerProfileData(BCcDataId aCustomerId, Integer aYear) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCiCustomerProfileDataOTO customerProfileDataOTO = resolveCustomerProfileData(
				sessionUser,
				customerEO,
				aYear,
				customerFieldSecurityCondition);
		return customerProfileDataOTO;
	}

	/**
	 * Resolves customer profile data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aYear year
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return customer profile data
	 */
	private BCiCustomerProfileDataOTO resolveCustomerProfileData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			Integer aYear,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel customerProfileDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerProfileDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		List<BCiFieldDescriptorOTO> customerProfileDataFieldDescriptionList = resolveCustomerProfileDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);

		BCiCustomerCarPoolProfileOTO customerCarPoolProfileOTO = resolveCustomerCarPoolProfileData(
				aCustomerEO,
				aYear,
				customerProfileDataModificationPermissionLevel);
		BCiCustomerScoringInfoOTO customerScoringInfoOTO = resolveCustomerScoringInfoData(aSessionUser, aCustomerEO);

		BCnPermissionLevel employeeCountFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileEmployeeCountFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel isPsaSupplierFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileIsPsaSupplierFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel nationalTurnoverFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileNationalTurnoverFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel supplierTurnoverFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileSupplierTurnoverFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel firstContactDateFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileFirstContactDateFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel currencyFieldPermissionLevel = customerSecurityResolver.resolveCustomerProfileCurrencyFieldPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerScoringInfoPermissionLevel = customerSecurityResolver.resolveCustomerScoringInfoViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnPermissionLevel customerProfileSectionPermissionLevel = resolveCustomerProfileSectionPermissionLevel(
				employeeCountFieldPermissionLevel,
				isPsaSupplierFieldPermissionLevel,
				nationalTurnoverFieldPermissionLevel,
				supplierTurnoverFieldPermissionLevel,
				firstContactDateFieldPermissionLevel,
				currencyFieldPermissionLevel);

		BCiCustomerProfileDataOTO customerProfileDataOTO = customerTOHelper.fillCustomerProfileDataOTO(
				new BCcgdCustomerProfileDataOTO(),
				aCustomerEO,
				systemDAO.getCreateEntityUser(aCustomerEO),
				customerCarPoolProfileOTO,
				customerScoringInfoOTO,
				customerProfileDataModificationPermissionLevel,
				employeeCountFieldPermissionLevel,
				isPsaSupplierFieldPermissionLevel,
				nationalTurnoverFieldPermissionLevel,
				supplierTurnoverFieldPermissionLevel,
				firstContactDateFieldPermissionLevel,
				currencyFieldPermissionLevel,
				customerProfileSectionPermissionLevel,
				customerScoringInfoPermissionLevel,
				customerProfileDataFieldDescriptionList);
		return customerProfileDataOTO;
	}

	private BCnPermissionLevel resolveCustomerProfileSectionPermissionLevel(
			BCnPermissionLevel aEmployeeCountFieldPermissionLevel,
			BCnPermissionLevel aIsPsaSupplierFieldPermissionLevel,
			BCnPermissionLevel aNationalTurnoverFieldPermissionLevel,
			BCnPermissionLevel aSupplierTurnoverFieldPermissionLevel,
			BCnPermissionLevel aFirstContactDateFieldPermissionLevel,
			BCnPermissionLevel aCurrencyFieldPermissionLevel) {

		List<BCnPermissionLevel> fieldPermissionLevelList = List.of(
				aEmployeeCountFieldPermissionLevel,
				aIsPsaSupplierFieldPermissionLevel,
				aNationalTurnoverFieldPermissionLevel,
				aSupplierTurnoverFieldPermissionLevel,
				aFirstContactDateFieldPermissionLevel,
				aCurrencyFieldPermissionLevel);

		if (fieldPermissionLevelList.stream().allMatch(BCnPermissionLevel.HIDDEN::equals)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves the list of field descriptors for customer profile data
	 *
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return the list of field descriptors for customer profile data
	 */
	private List<BCiFieldDescriptorOTO> resolveCustomerProfileDataFieldDescriptionList(
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerProfileDataFieldNameList(
				aCustomerFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCustomerProfileDataFieldNameList(
				aCustomerFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCustomerProfileDataFieldNameList(
				aCustomerFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	/**
	 * Resolves list of customer profile data field names
	 *
	 * @param aCustomerFieldList The list of customer fields
	 * @param aOutputFields Indicates whether there are generated field names for output or input
	 * @return list of customer profile data field names
	 */
	private List<String> resolveCustomerProfileDataFieldNameList(List<BCnCustomerField> aCustomerFieldList, boolean aOutputFields) {
		List<String> fieldNameList = new ArrayList<>();

		for (BCnCustomerField customerField : aCustomerFieldList) {
			String fieldName;

			if (BCnCustomerField.EMPLOYEE_COUNT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.EMPLOYEE_COUNT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.EMPLOYEE_COUNT;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	private BCiCustomerCarPoolProfileOTO resolveCustomerCarPoolProfileData(
			BCcCustomerEO aCustomerEO,
			Integer aYear,
			BCnPermissionLevel aCustomerProfileDataModificationPermissionLevel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<Integer> yearList = carDAO.getCarSegmentConfigurationYearList();

		Integer year;
		if (aYear != null) {
			if (!yearList.contains(aYear)) {
				throw new IllegalArgumentException("Invalid year [" + aYear + "]");
			}
			year = aYear;
		}
		else {
			year = resolveDefaultYearList(yearList);
			if (year == null) {
				throw new IllegalStateException("There is no available segment configuration!");
			}
		}

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = aCustomerEO.getCustomerCarPoolProfileCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getYear(), year))
				.findAny()
				.orElse(null);

		Map<Pair<BCcDataId, String>, BCcCustomerCarPoolEO> customerCarPoolMap;
		if (customerCarPoolProfileEO == null) {
			customerCarPoolMap = new HashMap<>();
		}
		else {
			customerCarPoolMap = customerCarPoolProfileEO.getCustomerCarPoolCollection().stream().collect(
					Collectors.toMap(e -> resolveCustomerCarPoolKey(
							e.getCarSegment(),
							e.getCarBrand(),
							e.isTotal(),
							e.isOtherCarBrands()), e -> e));
		}

		List<BCcCarBrandEO> carBrandList = carDAO.getSortedCarBrandList(aCustomerEO.getMarketId(), year);
		List<BCiCustomerCarPoolDescriptionOTO> customerCarPoolDescriptionList = carBrandList.stream().filter(Objects::nonNull)
				.map(e -> customerTOHelper.fillCustomerCarPoolDescriptionOTO(
						new BCcgdCustomerCarPoolDescriptionOTO(),
						resolveCustomerCarPoolCode(e, false, false),
						e.getCarBrandName()))
				.collect(Collectors.toList());

		customerCarPoolDescriptionList.add(
				0,
				customerTOHelper.fillCustomerCarPoolDescriptionOTO(
						new BCcgdCustomerCarPoolDescriptionOTO(),
						resolveCustomerCarPoolCode(null, true, false),
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_PROFILE_TOTALSEGMENTVALUE)));
		customerCarPoolDescriptionList.add(
				customerTOHelper.fillCustomerCarPoolDescriptionOTO(
						new BCcgdCustomerCarPoolDescriptionOTO(),
						resolveCustomerCarPoolCode(null, false, true),
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_PROFILE_OTHERBRANDSSEGMENTVALUE)));

		Map<String, Integer> estimatedCarCount = null;
		Map<String, Integer> totalCarCount = new HashMap<>();

		List<BCiCustomerCarPoolSegmentItemOTO> customerCarPoolSegmentList = new ArrayList<>();
		List<BCcCarSegmentEO> carSegmentList = carDAO.getSortedCarSegmentList(year, false, null);
		for (BCcCarSegmentEO carSegmentEO : carSegmentList) {
			if (!carSegmentEO.isEstimatedTotal()) {
				Map<String, Integer> carCountMap = resolveCustomerCarPoolCount(
						carSegmentEO,
						customerCarPoolMap,
						customerCarPoolDescriptionList,
						(aIdent, aCount) -> {
							Integer totalCount = totalCarCount.getOrDefault(aIdent, 0);
							totalCarCount.put(aIdent, BCsCommonUtils.sumIntegers(totalCount, aCount));
						});

				BCcCarSegmentDescriptionEO carSegmentDescriptionEO = carSegmentEO.getCarSegmentDescriptionCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getMarket(), aCustomerEO.getMarket()))
						.findAny()
						.orElse(null);

				BCiCustomerCarPoolSegmentItemOTO customerCarPoolSegmentItemOTO = customerTOHelper.fillCustomerCarPoolSegmentItemOTO(
						new BCcgdCustomerCarPoolSegmentItemOTO(),
						aCustomerCarPoolSegmentItemOTO -> carTOHelper.fillCarPoolSegmentItemOTO(
								aCustomerCarPoolSegmentItemOTO,
								carSegmentEO,
								carSegmentDescriptionEO),
						carCountMap);
				customerCarPoolSegmentList.add(customerCarPoolSegmentItemOTO);
			}
			else {
				if (estimatedCarCount != null) {
					throw new IllegalStateException("Duplicated estimated count!");
				}
				estimatedCarCount = resolveCustomerCarPoolCount(
						carSegmentEO,
						customerCarPoolMap,
						customerCarPoolDescriptionList,
						(aIdent, aCount) -> {
						});
			}
		}

		if (estimatedCarCount == null) {
			if (carSegmentList.isEmpty()) {
				estimatedCarCount = Collections.emptyMap();
			}
			else {
				throw new IllegalStateException("No estimated car segment is defined!");
			}
		}

		Collection<BCcCustomerCarPoolProfileLeaserEO> customerCarPoolProfileLeaserCollection =
				customerCarPoolProfileEO == null ? Collections.emptyList() : customerCarPoolProfileEO.getCustomerCarPoolProfileLeaserCollection();

		int totalLeaserCarCount = customerCarPoolProfileLeaserCollection.stream()
				.mapToInt(BCcCustomerCarPoolProfileLeaserEO::getCarCount)
				.sum();

		List<BCiCustomerCarPoolProfileLeaserItemOTO> customerCarPoolProfileLeaserList = new ArrayList<>();
		for (BCcCustomerCarPoolProfileLeaserEO customerCarPoolProfileLeaserEO : customerCarPoolProfileLeaserCollection) {
			BCiCustomerCarPoolProfileLeaserItemOTO customerCarPoolProfileLeaserItemOTO = customerTOHelper.fillCustomerCarPoolProfileLeaserItemOTO(
					new BCcgdCustomerCarPoolProfileLeaserItemOTO(),
					customerCarPoolProfileLeaserEO,
					totalLeaserCarCount);

			customerCarPoolProfileLeaserList.add(customerCarPoolProfileLeaserItemOTO);
		}

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				List.of(BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CAR_POOL_PROFILE_OTO.YEAR),
				Collections.emptyList(),
				Collections.emptyList());

		boolean customerCarPoolProfileLeasersSupported = resolveAreCustomerCarPoolProfileLeasersSupported(aCustomerEO);

		BCiCustomerCarPoolProfileOTO customerCarPoolProfileOTO = customerTOHelper.fillCustomerCarPoolProfileOTO(
				new BCcgdCustomerCarPoolProfileOTO(),
				customerCarPoolProfileEO,
				customerCarPoolDescriptionList,
				customerCarPoolSegmentList,
				totalLeaserCarCount,
				customerCarPoolProfileLeaserList,
				totalCarCount,
				estimatedCarCount,
				year,
				yearList,
				fieldDescriptorList,
				false,
				customerCarPoolProfileLeasersSupported ? aCustomerProfileDataModificationPermissionLevel : BCnPermissionLevel.HIDDEN,
				aCustomerProfileDataModificationPermissionLevel);

		return customerCarPoolProfileOTO;
	}

	private BCiCustomerScoringInfoOTO resolveCustomerScoringInfoData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcMarketEO marketEO = aCustomerEO.getMarket();

		BCcProtocolRequestSolicitationEO scoringReferenceProtocolRequestSolicitationEO = aCustomerEO.getScoringReferenceProtocolRequestSolicitation();

		Map<BCnScoringKpiType, Pair<Integer, BigDecimal>> scoringKpiTypeMap;
		if (scoringReferenceProtocolRequestSolicitationEO != null) {
			Collection<BCcProtocolRequestSolicitationScoringKpiValueEO> protocolRequestSolicitationScoringKpiValueCollection = scoringReferenceProtocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection();

			scoringKpiTypeMap = protocolRequestSolicitationScoringKpiValueCollection.stream()
					.collect(Collectors.toMap(
							protocolSolicitationScoringKpiValue -> protocolSolicitationScoringKpiValue.getScoringKpiValue().getScoringKpiVersion().getScoringKpi().getScoringKpiType(),
							protocolSolicitationScoringKpiValue -> Pair.of(
									protocolSolicitationScoringKpiValue.getVolume(),
									protocolSolicitationScoringKpiValue.getScoringKpiValue().getPoints())));
		}
		else {
			scoringKpiTypeMap = new HashMap<>();
		}

		Integer totalVolume = scoringKpiTypeMap.values().stream().map(Pair::getLeft).reduce(0, Integer::sum);
		BigDecimal totalPoints = scoringKpiTypeMap.values().stream()
				.map(Pair::getRight)
				.reduce(BigDecimal.ZERO, BCsCommonUtils::sumBigDecimals);

		BCiCustomerScoringItemOTO totalCustomerScoringItem = customerTOHelper.fillCustomerScoringItemOTO(
				new BCcgdCustomerScoringItemOTO(),
				BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_TOTALCUSTOMERSCORINGITEM),
				totalVolume,
				totalPoints);

		List<BCiCustomerScoringItemOTO> customerScoringItemList = Arrays.stream(BCnScoringKpiType.values())
				.map(scoringKpiType -> {
					Pair<Integer, BigDecimal> pair = scoringKpiTypeMap.get(scoringKpiType);
					Integer volume = 0;
					BigDecimal points = BigDecimal.ZERO;
					if (pair != null) {
						volume = pair.getLeft();
						points = pair.getRight();
					}
					return customerTOHelper.fillCustomerScoringItemOTO(
							new BCcgdCustomerScoringItemOTO(),
							BCsCommonUtils.concatenateValues(
									" "
									, BCsLocalizator.getText(scoringKpiType.getLocalizationKey()),
									BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERSCORINGITEMLABEL)),
							volume,
							points);
				}).collect(Collectors.toList());

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				aSessionUser,
				aCustomerEO.getCustomerId(),
				null,
				false);
		BCiMarketMandantCondition marketMandantCondition = protocolSecurityCondition.getMarketMandantCondition();

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				marketEO.getMarketId(),
				null,
				null,
				null,
				true);

		List<BCcMarketMandantEO> marketMandantList = systemConfigurationList.stream()
				.map(BCcSystemConfigurationEO::getMarketMandant)
				.collect(Collectors.toList());

		List<BCcDataId> marketMandantIdList = marketMandantList.stream()
				.map(BCcMarketMandantEO::getMarketMandantId)
				.collect(Collectors.toList());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				null,
				null,
				marketMandantIdList,
				true,
				BCcDateRange.of(null, currentDate),
				BCcDateRange.of(currentDate, null),
				null,
				BCnScoringGroupState.getReleasedStateSet());

		Map<BCcDataId, Integer> scoringLevelMap = scoringGroupList.stream()
				.map(scoringGroupEO -> Pair.of(
						scoringGroupEO.getMarketMandantId(),
						scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
								.filter(scoringGroupProtocolType -> scoringGroupProtocolType.getPointsFrom().compareTo(totalPoints) <= 0
										&& scoringGroupProtocolType.getPointsTo().compareTo(totalPoints) >= 0)
								.map(BCcScoringGroupProtocolTypeEO::getScoringLevel)
								.findAny()
								.orElse(0)))
				.collect(Collectors.toMap(Pair::getLeft, Pair::getRight));

		List<BCiCustomerScoringLevelOTO> customerScoringLevelList = marketMandantList.stream()
				.sorted(Comparator.comparing(e -> e.getMandant().getMandant()))
				.map(marketMandantEO -> {
					Integer scoringLevel = scoringLevelMap.get(marketMandantEO.getMarketMandantId());
					return customerTOHelper.fillCustomerScoringLevelOTO(
							new BCcgdCustomerScoringLevelOTO(),
							marketMandantEO.getMandant().getMandant(),
							scoringLevel == null ? 0 : scoringLevel);
				})
				.collect(Collectors.toList());

		BCiCustomerScoringInfoOTO customerScoringInfoOTO = customerTOHelper.fillCustomerScoringInfoOTO(
				new BCcgdCustomerScoringInfoOTO(),
				totalCustomerScoringItem,
				customerScoringItemList,
				scoringReferenceProtocolRequestSolicitationEO,
				customerScoringLevelList,
				scoringReferenceProtocolRequestSolicitationEO == null
						? BCnPermissionLevel.HIDDEN
						: protocolSecurityResolver.resolveProtocolRequestDataViewingPermissionLevel(
								aSessionUser,
								scoringReferenceProtocolRequestSolicitationEO.getProtocolRequestId()));

		return customerScoringInfoOTO;
	}

	private Map<String, Integer> resolveCustomerCarPoolCount(
			BCcCarSegmentEO aCarSegmentEO,
			Map<Pair<BCcDataId, String>, BCcCustomerCarPoolEO> aCustomerCarPoolMap,
			List<BCiCustomerCarPoolDescriptionOTO> aCustomerCarPoolDescriptionList,
			BiConsumer<String, Integer> aCarCountConsumer) {

		Map<String, Integer> carCountMap = new HashMap<>();
		for (BCiCustomerCarPoolDescriptionOTO customerCarPoolDescriptionOTO : aCustomerCarPoolDescriptionList) {
			String ident = customerCarPoolDescriptionOTO.getIdent();

			Pair<BCcDataId, String> carPoolSegmentKey = Pair.of(aCarSegmentEO.getCarSegmentId(), ident);
			BCcCustomerCarPoolEO customerCarPoolEO = aCustomerCarPoolMap.get(carPoolSegmentKey);

			Integer carCount = customerCarPoolEO != null ? customerCarPoolEO.getCarCount() : null;
			carCountMap.put(ident, carCount);

			aCarCountConsumer.accept(ident, carCount);
		}
		return carCountMap;
	}

	private Pair<BCcDataId, String> resolveCustomerCarPoolKey(
			BCcCarSegmentEO aCarSegmentEO,
			BCcCarBrandEO aCarBrandEO,
			boolean aIsTotal,
			boolean aIsOtherBrands) {
		String customerCarPoolCode = resolveCustomerCarPoolCode(aCarBrandEO, aIsTotal, aIsOtherBrands);
		return Pair.of(aCarSegmentEO.getCarSegmentId(), customerCarPoolCode);
	}

	private String resolveCustomerCarPoolCode(BCcCarBrandEO aCarBrandEO, boolean aIsTotal, boolean aIsOtherBrands) {
		if (aCarBrandEO != null) {
			if (aIsTotal || aIsOtherBrands) {
				throw new IllegalArgumentException("Invalid customer pool code");
			}

			return aCarBrandEO.getCarBrandCode();
		}
		if (aIsTotal == aIsOtherBrands) {
			throw new IllegalArgumentException("Invalid customer pool code");
		}

		if (aIsTotal) {
			return TOTAL_CAR_BRAND_CODE;
		}
		return OTHER_CAR_BRAND_CODE;
	}

	private BCcCarBrand resolveCarBrand(String aCarBrandCode, Map<String, BCcCarBrandEO> aCarBrandMap) {
		BCcCarBrandEO carBrandEO = null;
		boolean isTotal = false;
		boolean isOtherBrands = false;
		if (aCarBrandCode.equals(TOTAL_CAR_BRAND_CODE)) {
			isTotal = true;
		}
		else if (aCarBrandCode.equals(OTHER_CAR_BRAND_CODE)) {
			isOtherBrands = true;
		}
		else {
			carBrandEO = aCarBrandMap.get(aCarBrandCode);
		}

		return new BCcCarBrand(carBrandEO, isTotal, isOtherBrands);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PROFILE_DATA, paramName = "aChangedCustomerProfileDataITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aChangedCustomerProfileDataITO.customerId")
	public void modifyCustomerProfileData(BCiChangedCustomerProfileDataITO aChangedCustomerProfileDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerProfileDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		boolean customerProfileDataChanged = updateCustomerProfileData(
				sessionUser,
				customerEO,
				aChangedCustomerProfileDataITO,
				customerFieldSecurityCondition);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerProfileDataITO.getChangeTimestamp());

		/* Fill customer car pool profile */
		boolean customerCarPoolProfileChanged = updateCustomerCarPoolProfile(
				aChangedCustomerProfileDataITO.getCustomerCarPoolProfile(),
				customerEO);

		if (customerProfileDataChanged || customerCarPoolProfileChanged) {
			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, customerId);
		}
	}

	private boolean updateCustomerCarPoolProfile(BCiCustomerCarPoolProfileITO aCustomerCarPoolProfileITO, BCcCustomerEO aCustomerEO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcDataId marketId = aCustomerEO.getMarket().getMarketId();

		Integer year = aCustomerCarPoolProfileITO.getYear();

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = aCustomerEO.getCustomerCarPoolProfileCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getYear(), year))
				.findAny()
				.orElse(null);

		if (customerCarPoolProfileEO == null) {
			List<Integer> yearList = carDAO.getCarSegmentConfigurationYearList();
			if (!yearList.contains(year)) {
				throw new IllegalStateException("Given year: " + year + " is not valid!");
			}

			customerCarPoolProfileEO = new BCcCustomerCarPoolProfileEO();
			customerCarPoolProfileEO.setCustomer(aCustomerEO);
			customerCarPoolProfileEO.setYear(year);
		}

		BCcFinancingTypeEO financingTypeEO = null;
		if (aCustomerCarPoolProfileITO.getFinancingTypeId() != null) {
			financingTypeEO = systemDAO.getFinancingType(aCustomerCarPoolProfileITO.getFinancingTypeId());
		}

		boolean customerCarPoolProfileChanged = customerCarPoolProfileEO.getCustomerCarPoolProfileId() == null;
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getPassengerCarLifetime(),
				customerCarPoolProfileEO.getPassengerCarLifetime(),
				customerCarPoolProfileEO::setPassengerCarLifetime,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getAnnualPassengerCarMileage(),
				customerCarPoolProfileEO.getAnnualPassengerCarMileage(),
				customerCarPoolProfileEO::setAnnualPassengerCarMileage,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getCommercialCarLifetime(),
				customerCarPoolProfileEO.getCommercialCarLifetime(),
				customerCarPoolProfileEO::setCommercialCarLifetime,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getAnnualCommercialCarMileage(),
				customerCarPoolProfileEO.getAnnualCommercialCarMileage(),
				customerCarPoolProfileEO::setAnnualCommercialCarMileage,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getTotalAnnualDemand(),
				customerCarPoolProfileEO.getTotalAnnualDemand(),
				customerCarPoolProfileEO::setTotalAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getPeugeotAnnualDemand(),
				customerCarPoolProfileEO.getPeugeotAnnualDemand(),
				customerCarPoolProfileEO::setPeugeotAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getCitroenAnnualDemand(),
				customerCarPoolProfileEO.getCitroenAnnualDemand(),
				customerCarPoolProfileEO::setCitroenAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getDsAnnualDemand(),
				customerCarPoolProfileEO.getDsAnnualDemand(),
				customerCarPoolProfileEO::setDsAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getOpelAnnualDemand(),
				customerCarPoolProfileEO.getOpelAnnualDemand(),
				customerCarPoolProfileEO::setOpelAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getElectricThermicShare(),
				customerCarPoolProfileEO.getElectricThermicShare(),
				customerCarPoolProfileEO::setElectricThermicShare,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				financingTypeEO,
				customerCarPoolProfileEO.getFinancingType(),
				customerCarPoolProfileEO::setFinancingType,
				customerCarPoolProfileChanged);

		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserPassengerCarLifetime(),
				customerCarPoolProfileEO.getLeaserPassengerCarLifetime(),
				customerCarPoolProfileEO::setLeaserPassengerCarLifetime,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserAnnualPassengerCarMileage(),
				customerCarPoolProfileEO.getLeaserAnnualPassengerCarMileage(),
				customerCarPoolProfileEO::setLeaserAnnualPassengerCarMileage,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserCommercialCarLifetime(),
				customerCarPoolProfileEO.getLeaserCommercialCarLifetime(),
				customerCarPoolProfileEO::setLeaserCommercialCarLifetime,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserAnnualCommercialCarMileage(),
				customerCarPoolProfileEO.getLeaserAnnualCommercialCarMileage(),
				customerCarPoolProfileEO::setLeaserAnnualCommercialCarMileage,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserTotalAnnualDemand(),
				customerCarPoolProfileEO.getLeaserTotalAnnualDemand(),
				customerCarPoolProfileEO::setLeaserTotalAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserPeugeotAnnualDemand(),
				customerCarPoolProfileEO.getLeaserPeugeotAnnualDemand(),
				customerCarPoolProfileEO::setLeaserPeugeotAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserCitroenAnnualDemand(),
				customerCarPoolProfileEO.getLeaserCitroenAnnualDemand(),
				customerCarPoolProfileEO::setLeaserCitroenAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserDsAnnualDemand(),
				customerCarPoolProfileEO.getLeaserDsAnnualDemand(),
				customerCarPoolProfileEO::setLeaserDsAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserOpelAnnualDemand(),
				customerCarPoolProfileEO.getLeaserOpelAnnualDemand(),
				customerCarPoolProfileEO::setLeaserOpelAnnualDemand,
				customerCarPoolProfileChanged);
		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getLeaserElectricThermicShare(),
				customerCarPoolProfileEO.getLeaserElectricThermicShare(),
				customerCarPoolProfileEO::setLeaserElectricThermicShare,
				customerCarPoolProfileChanged);

		customerCarPoolProfileChanged = updateValue(
				aCustomerCarPoolProfileITO.getConverters(),
				customerCarPoolProfileEO.getConverters(),
				customerCarPoolProfileEO::setConverters,
				customerCarPoolProfileChanged);

		if (customerCarPoolProfileChanged) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			customerCarPoolProfileEO.setChangedBy(userEO);
			customerCarPoolProfileEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
			customerCarPoolProfileEO.setForceDirty(true);
		}

		if (customerCarPoolProfileEO.getCustomerCarPoolProfileId() == null) {
			customerCarPoolProfileEO = customerDAO.insertCustomerCarPoolProfile(customerCarPoolProfileEO);
		}

		//---------------------------------------------------------------------------------------------------

		boolean customerCarPoolListChanged = false;

		Map<BCcDataId, Map<String, BCcCustomerCarPoolEO>> customerCarPoolMap = customerCarPoolProfileEO.getCustomerCarPoolCollection().stream()
				.filter(e -> !e.getCarSegment().isEstimatedTotal())
				.collect(Collectors.groupingBy(
						e -> e.getCarSegment().getCarSegmentId(),
						Collectors.toMap(e -> resolveCustomerCarPoolCode(e.getCarBrand(), e.isTotal(), e.isOtherCarBrands()), e -> e)));

		List<BCcCarBrandEO> carBrandList = carDAO.getSortedCarBrandList(marketId, year);
		Map<String, BCcCarBrandEO> carBrandMap = carBrandList.stream().collect(Collectors.toMap(BCcCarBrandEO::getCarBrandCode, e -> e));

		HashSet<String> carBrandCodeSet = new HashSet<>();

		AtomicInteger exactTotal = new AtomicInteger(0);
		AtomicBoolean exactTotalWasSet = new AtomicBoolean(false);

		for (BCiCustomerCarPoolSegmentItemITO customerCarPoolSegmentItemITO : aCustomerCarPoolProfileITO.getCustomerCarPoolSegmentList()) {
			Map<String, BCcCustomerCarPoolEO> carBrandCodeCustomerCarPoolMap = customerCarPoolMap.get(customerCarPoolSegmentItemITO.getCarSegmentId());
			if (carBrandCodeCustomerCarPoolMap == null) {
				carBrandCodeCustomerCarPoolMap = Collections.emptyMap();
			}

			BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(customerCarPoolSegmentItemITO.getCarSegmentId(), LockMode.NONE);
			validateCarSegment(carSegmentEO, year);

			Map<String, Integer> carCountMap = customerCarPoolSegmentItemITO.getCarCountMap();

			customerCarPoolListChanged = updateCustomerCarPoolSegment(
					carSegmentEO,
					customerCarPoolProfileEO,
					marketId,
					year,
					exactTotal,
					exactTotalWasSet,
					carBrandCodeSet,
					carCountMap,
					carBrandCodeCustomerCarPoolMap,
					carBrandMap) || customerCarPoolListChanged;
		}

		Map<String, BCcCustomerCarPoolEO> estimatedCustomerCarPoolMap = customerCarPoolProfileEO.getCustomerCarPoolCollection().stream()
				.filter(e -> e.getCarSegment().isEstimatedTotal())
				.collect(Collectors.toMap(e -> resolveCustomerCarPoolCode(e.getCarBrand(), e.isTotal(), e.isOtherCarBrands()), e -> e));

		BCcCarSegmentConfigurationEO estimatedCarSegmentConfigurationEO = carDAO.findEstimatedCarSegmentConfiguration(year, null);
		if (estimatedCarSegmentConfigurationEO == null) {
			throw new IllegalStateException("Estimated car segment configuration for year [" + year + "] does not exist!");
		}

		Map<String, Integer> estimatedCarCountMap = aCustomerCarPoolProfileITO.getEstimatedCarCountMap();

		customerCarPoolListChanged = updateCustomerCarPoolSegment(
				estimatedCarSegmentConfigurationEO.getCarSegment(),
				customerCarPoolProfileEO,
				marketId,
				year,
				exactTotal,
				exactTotalWasSet,
				carBrandCodeSet,
				estimatedCarCountMap,
				estimatedCustomerCarPoolMap,
				carBrandMap) || customerCarPoolListChanged;

		boolean customerCarPoolProfileLeaserListChanged = updateCustomerCarPoolProfileLeasers(
				aCustomerCarPoolProfileITO,
				customerCarPoolProfileEO);

		if (customerCarPoolListChanged || customerCarPoolProfileLeaserListChanged) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			customerCarPoolProfileEO.setChangedBy(userEO);
			customerCarPoolProfileEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
			customerCarPoolProfileEO.setForceDirty(true);

			if (customerCarPoolListChanged) {
				customerCoreService.updateCustomerCarPoolProfileData(aCustomerEO.getCustomerId(), year);
			}
		}

		return customerCarPoolListChanged || customerCarPoolProfileChanged || customerCarPoolProfileLeaserListChanged;
	}

	private void validateCarSegment(BCcCarSegmentEO aCarSegmentEO, Integer aYear) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = carDAO.findCarSegmentConfiguration(aCarSegmentEO.getCarSegmentId(), aYear);

		if (carSegmentConfigurationEO == null) {
			throw new IllegalStateException(
					"Car segment with code: [" + aCarSegmentEO.getCarSegmentCode() + "] is not valid for year " + aYear + "!");
		}
	}

	private boolean updateCustomerCarPoolSegment(
			BCcCarSegmentEO aCarSegmentEO,
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO,
			BCcDataId aMarketId,
			Integer aYear,
			AtomicInteger aExactTotal,
			AtomicBoolean aExactTotalWasSet,
			Set<String> aCarBrandCodeSet,
			Map<String, Integer> aCarCountMap,
			Map<String, BCcCustomerCarPoolEO> aCustomerCarPoolMap,
			Map<String, BCcCarBrandEO> aCarBrandMap) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		boolean estimatedTotalSegment = aCarSegmentEO.isEstimatedTotal();

		boolean changed = false;

		Integer carBrandSum = null;
		Integer total = null;

		for (Map.Entry<String, Integer> entry : aCarCountMap.entrySet()) {
			String carBrandCode = entry.getKey();
			Integer carCount = entry.getValue();

			BCcCustomerCarPoolEO customerCarPoolEO = aCustomerCarPoolMap.remove(carBrandCode);
			if (customerCarPoolEO == null) {
				BCcCarBrand carBrand = resolveCarBrand(carBrandCode, aCarBrandMap);
				BCcCarBrandEO carBrandEO = carBrand.getCarBrand();
				boolean isTotal = carBrand.isTotal();
				boolean isOtherBrands = carBrand.isOtherBrands();
				if (!isTotal && !isOtherBrands && carBrandEO == null) {
					throw new IllegalStateException(
							"The car brand with code [" + carBrandCode + "] does not exist for market [" + aMarketId + "] and year [" + aYear + "]!");
				}
				customerCarPoolEO = createCustomerCarPool(aCustomerCarPoolProfileEO, carBrandEO, isTotal, isOtherBrands, aCarSegmentEO);
			}

			if (!customerCarPoolEO.isTotal()) {
				carBrandSum = BCsCommonUtils.sumIntegers(carBrandSum, carCount);
			}
			else {
				total = carCount;
				if (!estimatedTotalSegment && total != null) {
					aExactTotal.set(aExactTotal.get() + total);
					aExactTotalWasSet.set(true);
				}
			}
			if (!Objects.equals(carCount, customerCarPoolEO.getCarCount())) {
				changed = true;
			}

			if (carCount != null) {
				if (!estimatedTotalSegment) {
					aCarBrandCodeSet.add(carBrandCode);
				}
				else if (aCarBrandCodeSet.contains(carBrandCode) && carBrandCode != null && !carBrandCode.equals(TOTAL_CAR_BRAND_CODE)) {
					throw new IllegalArgumentException("Estimated car count for car brand [" + carBrandCode + "] has to be NULL!");
				}
			}

			customerCarPoolEO.setCarCount(carCount);
		}

		if (estimatedTotalSegment) {
			if (carBrandSum != null && !Objects.equals(carBrandSum + aExactTotal.get(), total)) {
				throw new IllegalStateException(
						"Total car brand of total estimated segment is not sum of all car brands of this segment and all total brands of other segments!");
			}

			if (carBrandSum == null && total != null && aExactTotalWasSet.get()) {
				throw new IllegalStateException("Total car brand of total estimated segment has to be NULL!");
			}
		}
		else {
			if (carBrandSum != null && !Objects.equals(carBrandSum, total)) {
				throw new IllegalArgumentException(
						"Total for the segment with code [" + aCarSegmentEO.getCarSegmentCode()
								+ "] is not sum of all car brands of this segment!");
			}
		}

		if (!aCustomerCarPoolMap.isEmpty()) {
			changed = true;
			for (BCcCustomerCarPoolEO customerCarPoolEO : aCustomerCarPoolMap.values()) {
				customerDAO.deleteCustomerCarPool(customerCarPoolEO);
			}
		}

		return changed;
	}

	private BCcCustomerCarPoolEO createCustomerCarPool(
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO,
			BCcCarBrandEO aCarBrandEO,
			boolean aIsTotal,
			boolean aOtherCarBrands,
			BCcCarSegmentEO aCarSegmentEO) {

		BCcCustomerCarPoolEO customerCarPoolEO = new BCcCustomerCarPoolEO();
		customerCarPoolEO.setCustomerCarPoolProfile(aCustomerCarPoolProfileEO);
		customerCarPoolEO.setCarBrand(aCarBrandEO);
		customerCarPoolEO.setTotal(aIsTotal);
		customerCarPoolEO.setOtherCarBrands(aOtherCarBrands);
		customerCarPoolEO.setCarSegment(aCarSegmentEO);

		customerCarPoolEO = getDaoManager().getCustomerDAO().insertCustomerCarPool(customerCarPoolEO);

		return customerCarPoolEO;
	}

	private boolean updateCustomerCarPoolProfileLeasers(
			BCiCustomerCarPoolProfileITO aCustomerCarPoolProfileITO,
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		boolean customerCarPoolProfileLeasersSupported = resolveAreCustomerCarPoolProfileLeasersSupported(aCustomerCarPoolProfileEO.getCustomer());
		boolean changed = false;

		Map<BCcCustomerEO, BCcCustomerCarPoolProfileLeaserEO> customerCarPoolProfileLeaserMap = aCustomerCarPoolProfileEO.getCustomerCarPoolProfileLeaserCollection().stream()
				.collect(Collectors.toMap(
						BCcCustomerCarPoolProfileLeaserEO::getCustomer,
						Function.identity()));
		for (BCiCustomerCarPoolProfileLeaserItemITO customerCarPoolProfileLeaserItemITO : aCustomerCarPoolProfileITO.getCustomerCarPoolProfileLeaserList()) {

			BCcCustomerEO leaserEO = customerDAO.getCustomer(customerCarPoolProfileLeaserItemITO.getLeaserId(), LockMode.NONE);

			BCcDataId leaserPersonId = customerCarPoolProfileLeaserItemITO.getLeaserPersonId();
			BCcCustomerPersonEO leaserPersonEO = leaserPersonId != null ? customerDAO.getCustomerPerson(leaserPersonId, LockMode.NONE) : null;

			if (leaserPersonEO != null && !BCsObjectUtils.objectsEqual(leaserEO, leaserPersonEO.getCustomer())) {
				throw new IllegalArgumentException(
						"The leaser person [" + leaserPersonEO.getCustomerPersonId() + "] has to be of the same customer as the leaser");
			}

			BCsFacadeValidationUtils.validateMarketContext(aCustomerCarPoolProfileEO.getCustomer().getMarket(), leaserEO);

			BCcCustomerCarPoolProfileLeaserEO customerCarPoolProfileLeaserEO = customerCarPoolProfileLeaserMap.remove(leaserEO);
			if (customerCarPoolProfileLeaserEO == null) {
				if (!leaserEO.isLeaser()) {
					throw new IllegalArgumentException("The customer [" + leaserEO.getCustomerId() + "] is not leaser");
				}

				customerCarPoolProfileLeaserEO = new BCcCustomerCarPoolProfileLeaserEO();

				customerCarPoolProfileLeaserEO.setCustomer(leaserEO);
				customerCarPoolProfileLeaserEO.setCustomerCarPoolProfile(aCustomerCarPoolProfileEO);
				changed = true;
			}

			changed = updateValue(
					customerCarPoolProfileLeaserItemITO.getCarCount(),
					customerCarPoolProfileLeaserEO.getCarCount(),
					customerCarPoolProfileLeaserEO::setCarCount,
					changed);

			changed = updateValue(
					leaserPersonEO,
					customerCarPoolProfileLeaserEO.getCustomerPerson(),
					customerCarPoolProfileLeaserEO::setCustomerPerson,
					changed);

			if (customerCarPoolProfileLeaserEO.getCustomerCarPoolProfileLeaserId() == null) {
				customerDAO.insertCustomerCarPoolProfileLeaser(customerCarPoolProfileLeaserEO);
			}
		}

		if (!customerCarPoolProfileLeasersSupported && changed) {
			throw new IllegalArgumentException("Customer leasers are not supported!");
		}

		if (!customerCarPoolProfileLeaserMap.isEmpty()) {
			customerCarPoolProfileLeaserMap.forEach((aCustomerEO, aCustomerCarPoolProfileLeaserEO) -> customerDAO.deleteCustomerCarPoolProfileLeaser(
					aCustomerCarPoolProfileLeaserEO));

			changed = true;
		}

		return changed;
	}

	private boolean resolveAreCustomerCarPoolProfileLeasersSupported(BCcCustomerEO aCustomerEO) {
		return !aCustomerEO.isLeaser();
	}

	/**
	 * Updates customer profile data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerProfileDataITO Source data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return info about profile data change
	 */
	private boolean updateCustomerProfileData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerProfileDataITO aCustomerProfileDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCurrencyEO preferredCurrencyEO;
		if (aCustomerProfileDataITO.getCurrencyId() == null) {
			preferredCurrencyEO = null;
		}
		else {
			preferredCurrencyEO = systemDAO.getCurrency(aCustomerProfileDataITO.getCurrencyId());

			BCcCurrencyEO marketCurrencyEO = aCustomerEO.getMarket().getCurrency();
			if (BCsObjectUtils.objectsEqual(preferredCurrencyEO, marketCurrencyEO)) {
				preferredCurrencyEO = null;
			}
		}

		validateCustomerProfileData(aCustomerProfileDataITO, aCustomerFieldSecurityCondition);

		/* Fill customer EO */

		boolean customerProfileDataChanged = validateAndUpdateValue(
				aCustomerProfileDataITO.getEmployeeCount(),
				aCustomerEO.getEmployeeCount(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileEmployeeCountFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.EMPLOYEE_COUNT,
				aCustomerEO::setEmployeeCount,
				false);
		customerProfileDataChanged = validateAndUpdateValue(
				aCustomerProfileDataITO.isPsaSupplier(),
				aCustomerEO.isPsaSupplier(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.IS_PSA_SUPPLIER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileIsPsaSupplierFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.PSA_SUPPLIER,
				aCustomerEO::setPsaSupplier,
				customerProfileDataChanged);
		customerProfileDataChanged = validateAndUpdateValue(
				aCustomerProfileDataITO.getNationalTurnover(),
				aCustomerEO.getNationalTurnover(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.NATIONAL_TURNOVER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileNationalTurnoverFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.NATIONAL_TURNOVER,
				aCustomerEO::setNationalTurnover,
				customerProfileDataChanged);
		customerProfileDataChanged = validateAndUpdateValue(
				aCustomerProfileDataITO.getSupplierTurnover(),
				aCustomerEO.getSupplierTurnover(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.SUPPLIER_TURNOVER_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileSupplierTurnoverFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.SUPPLIER_TURNOVER,
				aCustomerEO::setSupplierTurnover,
				customerProfileDataChanged);
		customerProfileDataChanged = validateAndUpdateValue(
				aCustomerProfileDataITO.getFirstContactDate(),
				aCustomerEO.getFirstContactDate(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.FIRST_CONTACT_DATE_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileFirstContactDateFieldPermissionLevel(
						aSessionUser,
						aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.FIRST_CONTACT_DATE,
				aCustomerEO::setFirstContactDate,
				customerProfileDataChanged);
		customerProfileDataChanged = validateAndUpdateValue(
				preferredCurrencyEO,
				aCustomerEO.getPreferredCurrency(),
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_CURRENCY_ID_NULLABLE,
				() -> customerSecurityResolver.resolveCustomerProfileCurrencyFieldPermissionLevel(aSessionUser, aCustomerEO.getCustomerId()),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.CURRENCY,
				aCustomerEO::setPreferredCurrency,
				customerProfileDataChanged);

		if (customerProfileDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			aCustomerEO.setCustomerProfileChangedBy(userEO);
			aCustomerEO.setCustomerProfileChangedAt(BCsDateTimeUtils.createCurrentDate());
		}

		return customerProfileDataChanged;
	}

	/**
	 * Validates the customer care data
	 *
	 * @param aCustomerProfileDataITO Customer care data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void validateCustomerProfileData(
			BCiCustomerProfileDataITO aCustomerProfileDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<BCnCustomerField> mandatoryFieldList = aCustomerFieldSecurityCondition.getMandatoryFieldList();
		List<String> mandatoryFieldNameList = resolveCustomerProfileDataFieldNameList(mandatoryFieldList, false);

		validateMandatoryFields(aCustomerProfileDataITO, mandatoryFieldNameList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PROFILE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerCarPoolProfileLeaserItemOTO getCustomerCarPoolProfileItemForNewLeaser(
			BCcDataId aCustomerId,
			BCcDataId aLeaserId,
			BCcDataId aLeaserPersonId,
			Integer aCarCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO leaserEO = customerDAO.getCustomer(aLeaserId, LockMode.NONE);
		BCcCustomerPersonEO leaserPersonEO = aLeaserPersonId != null ? customerDAO.getCustomerPerson(aLeaserPersonId, LockMode.NONE) : null;

		BCiCustomerCarPoolProfileLeaserItemOTO customerCarPoolProfileLeaserItemOTO = customerTOHelper.fillCustomerCarPoolProfileLeaserItemOTOForNew(
				new BCcgdCustomerCarPoolProfileLeaserItemOTO(),
				leaserEO,
				leaserPersonEO,
				aCarCount);

		return customerCarPoolProfileLeaserItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PROFILE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiCustomerKeyValueOTO> findLeasers(
			BCcDataId aCustomerId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcDataId[] excludedCustomerIds;
		if (aExcludedCustomerIdList == null || aExcludedCustomerIdList.isEmpty()) {
			excludedCustomerIds = null;
		}
		else {
			excludedCustomerIds = aExcludedCustomerIdList.toArray(BCcDataId[]::new);
		}

		List<BCiCustomerKeyValueOTO> leaserList = customerTOResolver.findCustomers(
				sessionUser,
				customerEO.getMarketId(),
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				null,
				excludedCustomerIds,
				aSearchPattern, false);

		return leaserList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PROFILE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> findLeaserPersons(
			BCcDataId aCustomerId,
			BCcDataId aLeaserId,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerPersonEO> customerPersonEOList = customerDAO.resolveCustomerPersonList(
				null,
				aLeaserId,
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
				null,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonOTOList = new ArrayList<>(customerPersonEOList.size());
		for (BCcCustomerPersonEO customerPersonEO : customerPersonEOList) {

			BCiKeyValueOTO<BCcDataId, String> customerPersonOTO = customerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerPersonEO.getCustomerPersonId(),
					BCsCommonUtils.resolveDisplayName(customerPersonEO.getFirstName(), customerPersonEO.getLastName()));
			customerPersonOTOList.add(customerPersonOTO);
		}

		return customerPersonOTOList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.COPY_CUSTOMER_PROFILES_FOR_NEW_YEAR)
	public void copyCustomerProfilesForNewYear() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				currentDate,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		Integer lastYear = currentYear - 1;

		/* HPTASK simon.kohout 08.02.2021 11:26 the create part might be omitted - it depends on how the configuration management will be implemented (alternatively we can terminate the job if the estimated configuration does not exist)   */
		boolean validConfigurationExist = getTransactionalConcurrencyMediator().execute(
				() -> carDAO.findEstimatedCarSegmentConfiguration(currentYear, null) != null,
				BCiTransactionalConcurrencyMediator.BCnCommandType.TRANSACTIONAL_COMMAND,
				"Resolve estimated car segment configuration for year: " + currentYear);

		if (!validConfigurationExist) {
			throw new IllegalStateException(
					"There is no valid car segment configuration for this year! The car segment configuration does not exist for the estimated segment!");
		}

		List<BCcDataId> customerCarPoolProfileIdList = customerDAO.getCustomerCarPoolProfileIdList(lastYear);

		executeInBatch(customerCarPoolProfileIdList, aBuffer -> {

			BCcCarSegmentEO estimatedCarSegmentEO = carDAO.findEstimatedCarSegment(null);

			Map<BCcCarSegmentEO, BCcCarSegmentConfigurationEO> carSegmentConfigurationMap = new HashMap<>();
			Map<BCcCarBrandEO, BCcCarBrandConfigurationEO> carBrandConfigurationMap = new HashMap<>();

			for (BCcDataId customerCarPoolProfileId : aBuffer) {
				copyCustomerProfilesForNewYear(
						sessionUser,
						customerCarPoolProfileId,
						estimatedCarSegmentEO,
						carSegmentConfigurationMap,
						carBrandConfigurationMap);
			}
		}, 10);
	}

	private void copyCustomerProfilesForNewYear(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCarPoolProfileId,
			BCcCarSegmentEO aEstimatedSegmentEO,
			Map<BCcCarSegmentEO, BCcCarSegmentConfigurationEO> aCarSegmentConfigurationMap,
			Map<BCcCarBrandEO, BCcCarBrandConfigurationEO> aCarBrandConfigurationMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				currentDate,
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = customerDAO.getCustomerCarPoolProfile(aCustomerCarPoolProfileId, LockMode.NONE);
		BCcCustomerCarPoolProfileEO newCustomerCarPoolProfile = customerDAO.findCustomerCarPoolProfile(
				customerCarPoolProfileEO.getCustomer().getCustomerId(),
				currentYear);

		if (newCustomerCarPoolProfile != null) {
			return;
		}

		BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		BCcCustomerCarPoolProfileEO newCustomerCarPoolProfileEO = copyCustomerCarPoolProfileEO(
				customerCarPoolProfileEO,
				currentYear,
				currentUserEO,
				currentDate);

		BCcDataId marketId = customerCarPoolProfileEO.getCustomer().getMarketId();

		Map<BCcCarBrandEO, Integer> estimatedSegmentMap = new HashMap<>();
		Map<BCcCarSegmentEO, Integer> otherBrandMap = new HashMap<>();
		Map<BCcCarSegmentEO, Integer> totalBrandMap = new HashMap<>();

		Integer totalEstimatedValue = null;

		for (BCcCustomerCarPoolEO customerCarPoolEO : customerCarPoolProfileEO.getCustomerCarPoolCollection()) {

			BCcCarSegmentEO carSegmentEO = customerCarPoolEO.getCarSegment();
			BCcCarSegmentConfigurationEO carSegmentConfigurationEO = aCarSegmentConfigurationMap.get(carSegmentEO);
			if (!aCarSegmentConfigurationMap.containsKey(carSegmentEO)) {
				carSegmentConfigurationEO = carDAO.findCarSegmentConfiguration(
						carSegmentEO.getCarSegmentId(),
						currentYear);
				aCarSegmentConfigurationMap.put(carSegmentEO, carSegmentConfigurationEO);
			}

			if (carSegmentConfigurationEO == null) {
				continue;
			}

			if (customerCarPoolEO.isTotal()) {
				if (carSegmentEO.isEstimatedTotal()) {
					totalEstimatedValue = customerCarPoolEO.getCarCount();
					continue;
				}
				totalBrandMap.put(carSegmentEO, customerCarPoolEO.getCarCount());
				continue;
			}

			if (customerCarPoolEO.isOtherCarBrands()) {
				Integer value = otherBrandMap.get(carSegmentEO);
				otherBrandMap.put(carSegmentEO, value == null ? customerCarPoolEO.getCarCount() : value + customerCarPoolEO.getCarCount());
				continue;
			}

			BCcCarBrandEO carBrandEO = customerCarPoolEO.getCarBrand();
			BCcCarBrandConfigurationEO carBrandConfigurationEO = aCarBrandConfigurationMap.get(carBrandEO);
			if (!aCarBrandConfigurationMap.containsKey(carBrandEO)) {
				carBrandConfigurationEO = carDAO.findCarBrandConfiguration(
						carBrandEO.getCarBrandId(),
						marketId,
						currentYear);

				aCarBrandConfigurationMap.put(carBrandEO, carBrandConfigurationEO);
			}

			if (carBrandConfigurationEO == null) {
				Integer value = otherBrandMap.get(carSegmentEO);
				otherBrandMap.put(carSegmentEO, value == null ? customerCarPoolEO.getCarCount() : value + customerCarPoolEO.getCarCount());
				continue;
			}

			if (carSegmentEO.isEstimatedTotal()) {
				estimatedSegmentMap.put(carBrandEO, customerCarPoolEO.getCarCount());
			}

			copyCustomerCarPoolEO(customerCarPoolEO, newCustomerCarPoolProfileEO);
		}

		Integer otherEstimatedValue = otherBrandMap.remove(aEstimatedSegmentEO);
		if (otherEstimatedValue == null) {
			otherBrandMap.forEach((key, value) ->
					createCustomerCarPoolEO(newCustomerCarPoolProfileEO, null, false, true, key, value));
		}
		else {
			AtomicInteger otherEstimatedAtomicInteger = new AtomicInteger(otherEstimatedValue);
			otherBrandMap.forEach((key, value) -> {
				Integer totalValue = totalBrandMap.get(key);
				totalBrandMap.put(key, totalValue - value);
				otherEstimatedAtomicInteger.set(otherEstimatedAtomicInteger.get() + value);
			});
			otherEstimatedValue = otherEstimatedAtomicInteger.intValue();

			createCustomerCarPoolEO(newCustomerCarPoolProfileEO, null, false, true, aEstimatedSegmentEO, otherEstimatedValue);
		}

		boolean estimatedIsEmpty = Stream.concat(estimatedSegmentMap.values().stream(), Stream.of(otherEstimatedValue))
				.allMatch(Objects::isNull);

		if (estimatedIsEmpty) {
			if (totalEstimatedValue != null) {
				createCustomerCarPoolEO(newCustomerCarPoolProfileEO, null, true, false, aEstimatedSegmentEO, totalEstimatedValue);
			}
		}
		else {
			Integer total = Stream.concat(estimatedSegmentMap.values().stream(), totalBrandMap.values().stream())
					.reduce(otherEstimatedValue == null ? 0 : otherEstimatedValue, Integer::sum);
			totalBrandMap.forEach((key, value) ->
					createCustomerCarPoolEO(newCustomerCarPoolProfileEO, null, true, false, key, value));
			createCustomerCarPoolEO(newCustomerCarPoolProfileEO, null, true, false, aEstimatedSegmentEO, total);
		}
	}

	private BCcCustomerCarPoolProfileEO copyCustomerCarPoolProfileEO(
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO,
			Integer aYear,
			BCcUserEO aChangedBy,
			Date aChangedAt) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCarPoolProfileEO newCustomerCarPoolProfileEO = new BCcCustomerCarPoolProfileEO();
		newCustomerCarPoolProfileEO.setCustomer(aCustomerCarPoolProfileEO.getCustomer());
		newCustomerCarPoolProfileEO.setYear(aYear);
		newCustomerCarPoolProfileEO.setPassengerCarLifetime(aCustomerCarPoolProfileEO.getPassengerCarLifetime());
		newCustomerCarPoolProfileEO.setAnnualPassengerCarMileage(aCustomerCarPoolProfileEO.getAnnualPassengerCarMileage());
		newCustomerCarPoolProfileEO.setCommercialCarLifetime(aCustomerCarPoolProfileEO.getCommercialCarLifetime());
		newCustomerCarPoolProfileEO.setAnnualCommercialCarMileage(aCustomerCarPoolProfileEO.getAnnualCommercialCarMileage());
		newCustomerCarPoolProfileEO.setTotalAnnualDemand(aCustomerCarPoolProfileEO.getTotalAnnualDemand());
		newCustomerCarPoolProfileEO.setPeugeotAnnualDemand(aCustomerCarPoolProfileEO.getPeugeotAnnualDemand());
		newCustomerCarPoolProfileEO.setCitroenAnnualDemand(aCustomerCarPoolProfileEO.getCitroenAnnualDemand());
		newCustomerCarPoolProfileEO.setDsAnnualDemand(aCustomerCarPoolProfileEO.getDsAnnualDemand());
		newCustomerCarPoolProfileEO.setOpelAnnualDemand(aCustomerCarPoolProfileEO.getOpelAnnualDemand());
		newCustomerCarPoolProfileEO.setFinancingType(aCustomerCarPoolProfileEO.getFinancingType());
		newCustomerCarPoolProfileEO.setLeaserPassengerCarLifetime(aCustomerCarPoolProfileEO.getLeaserPassengerCarLifetime());
		newCustomerCarPoolProfileEO.setLeaserAnnualPassengerCarMileage(aCustomerCarPoolProfileEO.getLeaserAnnualPassengerCarMileage());
		newCustomerCarPoolProfileEO.setLeaserCommercialCarLifetime(aCustomerCarPoolProfileEO.getLeaserCommercialCarLifetime());
		newCustomerCarPoolProfileEO.setLeaserAnnualCommercialCarMileage(aCustomerCarPoolProfileEO.getLeaserAnnualCommercialCarMileage());
		newCustomerCarPoolProfileEO.setLeaserTotalAnnualDemand(aCustomerCarPoolProfileEO.getLeaserTotalAnnualDemand());
		newCustomerCarPoolProfileEO.setLeaserPeugeotAnnualDemand(aCustomerCarPoolProfileEO.getLeaserPeugeotAnnualDemand());
		newCustomerCarPoolProfileEO.setLeaserCitroenAnnualDemand(aCustomerCarPoolProfileEO.getLeaserCitroenAnnualDemand());
		newCustomerCarPoolProfileEO.setLeaserDsAnnualDemand(aCustomerCarPoolProfileEO.getLeaserDsAnnualDemand());
		newCustomerCarPoolProfileEO.setLeaserOpelAnnualDemand(aCustomerCarPoolProfileEO.getLeaserOpelAnnualDemand());
		newCustomerCarPoolProfileEO.setConverters(aCustomerCarPoolProfileEO.getConverters());
		newCustomerCarPoolProfileEO.setChangedBy(aChangedBy);
		newCustomerCarPoolProfileEO.setChangedAt(aChangedAt);

		return customerDAO.insertCustomerCarPoolProfile(newCustomerCarPoolProfileEO);
	}

	private BCcCustomerCarPoolEO copyCustomerCarPoolEO(
			BCcCustomerCarPoolEO aCustomerCarPoolEO,
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCarPoolEO newCustomerCarPoolEO = new BCcCustomerCarPoolEO();
		newCustomerCarPoolEO.setCustomerCarPoolProfile(aCustomerCarPoolProfileEO);
		newCustomerCarPoolEO.setCarBrand(aCustomerCarPoolEO.getCarBrand());
		newCustomerCarPoolEO.setTotal(aCustomerCarPoolEO.isTotal());
		newCustomerCarPoolEO.setOtherCarBrands(aCustomerCarPoolEO.isOtherCarBrands());
		newCustomerCarPoolEO.setCarSegment(aCustomerCarPoolEO.getCarSegment());
		newCustomerCarPoolEO.setCarCount(aCustomerCarPoolEO.getCarCount());

		return customerDAO.insertCustomerCarPool(newCustomerCarPoolEO);
	}

	private BCcCustomerCarPoolEO createCustomerCarPoolEO(
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO,
			BCcCarBrandEO aCarBrandEO,
			boolean aIsTotal,
			boolean aIsOtherCarBrands,
			BCcCarSegmentEO aCarSegment,
			Integer aCarCount) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerCarPoolEO newCustomerCarPoolEO = new BCcCustomerCarPoolEO();
		newCustomerCarPoolEO.setCustomerCarPoolProfile(aCustomerCarPoolProfileEO);
		newCustomerCarPoolEO.setCarBrand(aCarBrandEO);
		newCustomerCarPoolEO.setTotal(aIsTotal);
		newCustomerCarPoolEO.setOtherCarBrands(aIsOtherCarBrands);
		newCustomerCarPoolEO.setCarSegment(aCarSegment);
		newCustomerCarPoolEO.setCarCount(aCarCount);

		return customerDAO.insertCustomerCarPool(newCustomerCarPoolEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_INTEREST_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerInterestDataOTO getCustomerInterestData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerInterestDataOTO customerInterestDataOTO = resolveCustomerInterestData(sessionUser, customerEO);
		return customerInterestDataOTO;
	}

	/**
	 * Resolves customer dealer access data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @return customer dealer access data
	 */
	private BCiCustomerInterestDataOTO resolveCustomerInterestData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		List<BCiCustomerInterestGroupOTO> customerInterestGroupList = resolveCustomerInterestGroupList(
				aCustomerEO.getMarketId(),
				aCustomerEO);

		BCnPermissionLevel customerInterestDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerInterestDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCiCustomerInterestDataOTO customerInterestDataOTO = customerTOHelper.fillCustomerInterestDataOTO(
				new BCcgdCustomerInterestDataOTO(),
				aCustomerEO,
				customerInterestGroupList,
				customerInterestDataModificationPermissionLevel);
		return customerInterestDataOTO;
	}

	/**
	 * Resolves the list of the customer interest groups
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerEO Source data
	 * @return the list of the customer interest groups
	 */
	private List<BCiCustomerInterestGroupOTO> resolveCustomerInterestGroupList(BCcDataId aMarketId, BCcCustomerEO aCustomerEO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerInterestEO> customerInterestList = customerDAO.getCustomerInterestList(
				aMarketId,
				BCnCustomerInterestType.CUSTOMER,
				null);

		Collection<BCcCustomerCustomerInterestEO> customerCustomerInterestCollection;
		if (aCustomerEO == null) {
			customerCustomerInterestCollection = Collections.emptyList();
		}
		else {
			customerCustomerInterestCollection = aCustomerEO.getCustomerCustomerInterestCollection();
		}
		Set<BCcCustomerInterestEO> usedCustomerInterestSet = new HashSet<>();
		for (BCcCustomerCustomerInterestEO customerCustomerInterestEO : customerCustomerInterestCollection) {
			usedCustomerInterestSet.add(customerCustomerInterestEO.getCustomerInterest());
		}

		BCcCustomerInterestGroupEO lastCustomerInterestGroupEO = null;
		List<BCiCustomerInterestOTO> lastCustomerInterestList = new ArrayList<>();

		List<BCiCustomerInterestGroupOTO> customerInterestGroupList = new ArrayList<>();
		for (BCcCustomerInterestEO customerInterestEO : customerInterestList) {
			BCcCustomerInterestGroupEO customerInterestGroupEO = customerInterestEO.getCustomerInterestGroup();
			if (!BCsObjectUtils.objectsEqual(lastCustomerInterestGroupEO, customerInterestGroupEO)) {
				if ((lastCustomerInterestGroupEO != null) && (!lastCustomerInterestList.isEmpty())) {
					BCiCustomerInterestGroupOTO customerPersonInterestGroupOTO = customerTOHelper.fillCustomerInterestGroupOTO(
							new BCcgdCustomerInterestGroupOTO(),
							lastCustomerInterestGroupEO,
							lastCustomerInterestList);
					customerInterestGroupList.add(customerPersonInterestGroupOTO);
				}
				lastCustomerInterestGroupEO = customerInterestGroupEO;
				lastCustomerInterestList = new ArrayList<>();
			}

			boolean selected = usedCustomerInterestSet.contains(customerInterestEO);

			if (selected || customerInterestEO.isActive()) {
				BCiCustomerInterestOTO customerInterestOTO = customerTOHelper.fillCustomerInterestOTO(
						new BCcgdCustomerInterestOTO(),
						customerInterestEO,
						selected);
				lastCustomerInterestList.add(customerInterestOTO);
			}
		}

		if ((lastCustomerInterestGroupEO != null) && (!lastCustomerInterestList.isEmpty())) {
			BCiCustomerInterestGroupOTO customerInterestGroupOTO = customerTOHelper.fillCustomerInterestGroupOTO(
					new BCcgdCustomerInterestGroupOTO(),
					lastCustomerInterestGroupEO,
					lastCustomerInterestList);
			customerInterestGroupList.add(customerInterestGroupOTO);
		}

		return customerInterestGroupList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_INTEREST_DATA, paramName = "aChangedCustomerInterestDataITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aChangedCustomerInterestDataITO.customerId")
	public void modifyCustomerInterestData(BCiChangedCustomerInterestDataITO aChangedCustomerInterestDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerInterestDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		updateCustomerInterestData(customerEO, aChangedCustomerInterestDataITO);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerInterestDataITO.getChangeTimestamp());
	}

	/**
	 * Updates customer interest data
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerInterestDataITO Source data
	 */
	private void updateCustomerInterestData(
			BCcCustomerEO aCustomerEO,
			BCiCustomerInterestDataITO aCustomerInterestDataITO) {

		updateCustomerInterests(aCustomerEO, aCustomerInterestDataITO.getCustomerInterestList());
	}

	/**
	 * Updates customer interests
	 *
	 * @param aCustomerEO Customer person EO
	 * @param aCustomerInterestList List of customer interests
	 */
	private void updateCustomerInterests(BCcCustomerEO aCustomerEO, List<BCcDataId> aCustomerInterestList) {
		if (aCustomerInterestList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Set<BCcDataId> customerInterestIdSet = new HashSet<>(aCustomerInterestList);

		Collection<BCcCustomerCustomerInterestEO> customerCustomerInterestCollection = aCustomerEO.getCustomerCustomerInterestCollection();

		List<BCcCustomerCustomerInterestEO> customerCustomerInterestList = new ArrayList<>(
				customerCustomerInterestCollection);
		for (BCcCustomerCustomerInterestEO customerCustomerInterestEO : customerCustomerInterestList) {
			BCcDataId customerInterestId = customerCustomerInterestEO.getCustomerInterestId();
			if (!customerInterestIdSet.remove(customerInterestId)) {
				customerDAO.deleteCustomerCustomerInterest(customerCustomerInterestEO);
			}
		}

		List<BCcCustomerInterestEO> availableCustomerInterestList = customerDAO.getCustomerInterestList(
				aCustomerEO.getMarketId(),
				BCnCustomerInterestType.CUSTOMER,
				null);

		for (BCcDataId customerInterestId : customerInterestIdSet) {
			BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(customerInterestId, LockMode.NONE);

			if (!availableCustomerInterestList.contains(customerInterestEO)) {
				throw new BCxInvalidDataException("Invalid customer interest [" + customerInterestId + "]!");
			}

			BCcCustomerCustomerInterestEO newCustomerCustomerInterestEO = new BCcCustomerCustomerInterestEO();
			newCustomerCustomerInterestEO.setCustomer(aCustomerEO);
			newCustomerCustomerInterestEO.setCustomerInterest(customerInterestEO);

			customerDAO.insertCustomerCustomerInterest(newCustomerCustomerInterestEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_SUBSIDIARY_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryDataOTO getCustomerSubsidiaryData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = resolveCustomerSubsidiaryData(sessionUser, customerEO);
		return customerSubsidiaryDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SUBSIDIARY_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryItemOTO getCustomerSubsidiaryItem(
			BCcDataId aCustomerRelationId,
			BCcDataId aCustomerId,
			BCcDataId aSubsidiaryId,
			Date aValidSince,
			Date aValidUntil) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerRelationEO customerRelationEO;
		BCcCustomerEO masterCustomerEO;
		BCcCustomerEO slaveCustomerEO;
		if (aCustomerRelationId != null) {
			customerRelationEO = customerDAO.getCustomerRelation(aCustomerRelationId, LockMode.NONE);
			masterCustomerEO = customerRelationEO.getMasterCustomer();
			slaveCustomerEO = customerRelationEO.getSlaveCustomer();
		}
		else {
			customerRelationEO = null;
			masterCustomerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			slaveCustomerEO = customerDAO.getCustomer(aSubsidiaryId, LockMode.NONE);
		}

		validateCustomerSubsidiaryRelationPeriod(masterCustomerEO, slaveCustomerEO, aValidSince, aValidUntil);

		BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
				sessionUser,
				slaveCustomerEO.getCustomerId());
		BCnPermissionLevel customerModificationPermissionLevel = customerSecurityResolver.resolveCustomerModificationPermissionLevel(
				sessionUser,
				slaveCustomerEO.getCustomerId());

		BCnPermissionLevel customerSubsidiaryValidUntilPermissionLevel = resolveCustomerSubsidiaryValidUntilPermissionLevel(
				customerRelationEO,
				customerModificationPermissionLevel);
		BCnPermissionLevel customerSubsidiaryRemovalPermissionLevel = resolveCustomerSubsidiaryRemovalPermissionLevel(
				customerRelationEO,
				customerModificationPermissionLevel);

		BCnDataLifecycleState state = resolveCustomerSubsidiaryState(
				aValidSince,
				aValidUntil);

		BCiCustomerSubsidiaryItemOTO customerSubsidiaryInfoOTO = customerTOHelper.fillCustomerSubsidiaryItemOTO(
				new BCcgdCustomerSubsidiaryItemOTO(),
				customerRelationEO,
				slaveCustomerEO,
				aValidSince,
				aValidUntil,
				state,
				customerSubsidiaryValidUntilPermissionLevel,
				customerSubsidiaryRemovalPermissionLevel,
				customerViewingPermissionLevel,
				customerModificationPermissionLevel);
		return customerSubsidiaryInfoOTO;
	}

	/**
	 * Resolves customer subsidiary data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @return customer subsidiary data
	 */
	private BCiCustomerSubsidiaryDataOTO resolveCustomerSubsidiaryData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				aCustomerEO.getCustomerId(),
				null,
				null,
				null,
				null,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		List<BCiCustomerSubsidiaryItemOTO> customerSubsidiaryList = customerRelationList.stream().map(customerRelationEO -> {
			BCcCustomerEO slaveCustomerEO = customerRelationEO.getSlaveCustomer();

			BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
					aSessionUser,
					slaveCustomerEO.getCustomerId());
			BCnPermissionLevel customerModificationPermissionLevel = customerSecurityResolver.resolveCustomerModificationPermissionLevel(
					aSessionUser,
					slaveCustomerEO.getCustomerId());

			BCnPermissionLevel customerSubsidiaryValidUntilPermissionLevel = resolveCustomerSubsidiaryValidUntilPermissionLevel(
					customerRelationEO,
					customerModificationPermissionLevel);
			BCnPermissionLevel customerSubsidiaryRemovalPermissionLevel = resolveCustomerSubsidiaryRemovalPermissionLevel(
					customerRelationEO,
					customerModificationPermissionLevel);

			BCnDataLifecycleState state = resolveCustomerSubsidiaryState(
					customerRelationEO.getValidSince(),
					customerRelationEO.getValidUntil());

			return customerTOHelper.fillCustomerSubsidiaryItemOTO(
					new BCcgdCustomerSubsidiaryItemOTO(),
					customerRelationEO,
					state,
					customerSubsidiaryValidUntilPermissionLevel,
					customerSubsidiaryRemovalPermissionLevel,
					customerViewingPermissionLevel,
					customerModificationPermissionLevel);

		}).collect(Collectors.toList());

		BCnPermissionLevel customerSubsidiaryDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerTOHelper.fillCustomerSubsidiaryDataOTO(
				new BCcgdCustomerSubsidiaryDataOTO(),
				aCustomerEO,
				customerSubsidiaryList,
				customerSubsidiaryDataModificationPermissionLevel);
		return customerSubsidiaryDataOTO;
	}

	private BCnPermissionLevel resolveCustomerSubsidiaryRemovalPermissionLevel(
			BCcCustomerRelationEO aCustomerRelationEO,
			BCnPermissionLevel aCustomerModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerModificationPermissionLevel)) {
			return aCustomerModificationPermissionLevel;
		}

		if (aCustomerRelationEO == null) {
			return BCnPermissionLevel.ENABLED;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		return currentDate.before(aCustomerRelationEO.getValidSince()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;

	}

	private BCnPermissionLevel resolveCustomerSubsidiaryValidUntilPermissionLevel(
			BCcCustomerRelationEO aCustomerRelationEO,
			BCnPermissionLevel aCustomerModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerModificationPermissionLevel)) {
			return aCustomerModificationPermissionLevel;
		}

		if (aCustomerRelationEO == null || aCustomerRelationEO.getValidUntil() == null) {
			return BCnPermissionLevel.ENABLED;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		return currentDate.before(aCustomerRelationEO.getValidUntil()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	private BCnDataLifecycleState resolveCustomerSubsidiaryState(Date aValidSince, Date aValidUntil) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.before(aValidSince)) {
			return BCnDataLifecycleState.CREATED;
		}

		return currentDate.after(aValidUntil) ? BCnDataLifecycleState.INACTIVE : BCnDataLifecycleState.ACTIVE;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SUBSIDIARY_DATA, paramName = "aChangedCustomerSubsidiaryDataITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aChangedCustomerSubsidiaryDataITO.customerId")
	public void modifyCustomerSubsidiaryData(BCiChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerSubsidiaryDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		boolean relationsChanged = updateCustomerSubsidiaryData(sessionUser, customerEO, aChangedCustomerSubsidiaryDataITO);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerSubsidiaryDataITO.getChangeTimestamp());

		if (relationsChanged) {
			customerDAO.flush();

			protocolCoreService.updateCustomerProtocols(modificationContext, customerId, false);
			customerCoreService.updateCustomerRelations(customerId);
			customerCoreService.updateCustomerType(customerId, true, true);
		}
	}

	/**
	 * Updates customer subsidiary data
	 *
	 * @param aSessionUser session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerSubsidiaryDataITO Source data
	 */
	private boolean updateCustomerSubsidiaryData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerSubsidiaryDataITO aCustomerSubsidiaryDataITO) {

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		boolean dataChanged = updateCustomerSubsidiaryList(aSessionUser, aCustomerEO, aCustomerSubsidiaryDataITO.getCustomerSubsidiaryList());

		BCcDocumentEO externalSlaveCustomerDocumentEO = aCustomerEO.getExternalSlaveCustomerDocument();
		BCcDataId externalCustomerSubsidiaryDocumentId = aCustomerSubsidiaryDataITO.getExternalCustomerSubsidiaryDocumentId();

		if (externalCustomerSubsidiaryDocumentId == null) {
			if (externalSlaveCustomerDocumentEO != null) {
				resourceDAO.deleteDocument(externalSlaveCustomerDocumentEO);
			}

			aCustomerEO.setExternalSlaveCustomerDocument(null);
		}
		else {
			BCcDocumentEO newExternalSlaveCustomerDocumentEO = resourceDAO.getDocument(externalCustomerSubsidiaryDocumentId);
			if (!BCsObjectUtils.objectsEqual(newExternalSlaveCustomerDocumentEO, externalSlaveCustomerDocumentEO)) {

				aCustomerEO.setExternalSlaveCustomerDocument(newExternalSlaveCustomerDocumentEO);

				if (externalSlaveCustomerDocumentEO != null) {
					resourceDAO.deleteDocument(externalSlaveCustomerDocumentEO);
				}
			}
		}

		return dataChanged;
	}

	private boolean updateCustomerSubsidiaryList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			List<? extends BCiCustomerSubsidiaryItemITO> aCustomerSubsidiaryList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
				null,
				aCustomerEO.getCustomerId(),
				null,
				null,
				null,
				null,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		Map<BCcDataId, BCcCustomerRelationEO> customerRelationMap = customerRelationList.stream()
				.collect(Collectors.toMap(BCcCustomerRelationEO::getCustomerRelationId, e -> e));

		Set<BCcDataId> processedCustomerRelationIdSet = new HashSet<>();

		boolean dataChanged = false;
		Map<BCcCustomerEO, List<BCcCustomerRelationEO>> slaveCustomerRelationMap = new HashMap<>();
		for (BCiCustomerSubsidiaryItemITO customerSubsidiaryItemITO : aCustomerSubsidiaryList) {

			boolean customerRelationChanged = false;

			BCcDataId customerRelationId = customerSubsidiaryItemITO.getCustomerRelationId();
			BCcCustomerEO slaveCustomerEO = customerDAO.getCustomer(customerSubsidiaryItemITO.getCustomerId(), LockMode.NONE);

			BCcCustomerRelationEO customerRelationEO;
			if (customerRelationId != null) {
				if (!processedCustomerRelationIdSet.add(customerRelationId)) {
					throw new IllegalArgumentException("The relation [" + customerRelationId + "] is duplicated in the list!");
				}

				customerRelationEO = customerRelationMap.remove(customerRelationId);
				if (customerRelationEO == null) {
					throw new IllegalArgumentException("Invalid customer relation! [" + customerRelationId + "]");
				}

				if (!BCsObjectUtils.objectsEqual(customerRelationEO.getSlaveCustomer(), slaveCustomerEO)) {
					throw new IllegalArgumentException(
							"Invalid slave customer [" + customerRelationEO.getSlaveCustomer().getCustomerId() + "] expected : ["
									+ slaveCustomerEO.getCustomerId() + "]!");
				}
			}
			else {
				customerRelationChanged = true;

				customerRelationEO = new BCcCustomerRelationEO();
				customerRelationEO.setMasterCustomer(aCustomerEO);
				customerRelationEO.setSlaveCustomer(slaveCustomerEO);
				customerRelationEO.setCustomerRelationKind(BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);
			}

			List<BCcCustomerRelationEO> slaveCustomerRelationList = slaveCustomerRelationMap.computeIfAbsent(
					slaveCustomerEO,
					e -> new ArrayList<>());
			slaveCustomerRelationList.add(customerRelationEO);

			validateCustomerSubsidiary(aCustomerEO, slaveCustomerEO);

			Date validSince = normalizeValidSince(customerSubsidiaryItemITO.getValidSince());
			Date validUntil = normalizeValidUntil(customerSubsidiaryItemITO.getValidUntil());

			if (!BCsObjectUtils.objectsEqual(validSince, customerRelationEO.getValidSince())
					|| !BCsObjectUtils.objectsEqual(validUntil, customerRelationEO.getValidUntil())) {

				customerRelationChanged = true;

				validateCustomerSubsidiaryRelationPeriod(aCustomerEO, slaveCustomerEO, validSince, validUntil);

				customerRelationEO.setValidSince(validSince);
				validateAndUpdateValue(
						validUntil,
						customerRelationEO.getValidUntil(),
						true,
						() -> resolveCustomerSubsidiaryValidUntilPermissionLevel(customerRelationEO, BCnPermissionLevel.ENABLED),
						BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_UNTIL,
						customerRelationEO::setValidUntil,
						true);

				terminateSubsidiaryProtocols(aSessionUser, slaveCustomerEO, validSince, validUntil);
			}

			if (customerRelationChanged) {
				BCnPermissionLevel modificationPermissionLevel = customerSecurityResolver.resolveCustomerModificationPermissionLevel(
						aSessionUser,
						slaveCustomerEO.getCustomerId());
				if (!BCnPermissionLevel.ENABLED.equals(modificationPermissionLevel)) {
					throw new BCxInvalidDataException("User can not modify customer data!");
				}
			}

			if (customerRelationEO.getCustomerRelationId() == null) {
				customerDAO.insertCustomerRelation(customerRelationEO);
			}
			dataChanged = dataChanged || customerRelationChanged;
		}

		validateSlaveCustomerPeriods(slaveCustomerRelationMap);

		for (BCcCustomerRelationEO customerRelationEO : customerRelationMap.values()) {
			BCnPermissionLevel subsidiaryRemovalPermissionLevel = resolveCustomerSubsidiaryRemovalPermissionLevel(
					customerRelationEO,
					customerSecurityResolver.resolveCustomerModificationPermissionLevel(
							aSessionUser,
							customerRelationEO.getSlaveCustomer().getCustomerId()));

			if (!BCnPermissionLevel.ENABLED.equals(subsidiaryRemovalPermissionLevel)) {
				throw new BCxInvalidDataException("User can not delete the subsidy releation");
			}

			customerDAO.deleteCustomerRelation(customerRelationEO);
			dataChanged = true;
		}

		return dataChanged;
	}

	/**
	 * Validates customer subsidiary
	 *
	 * @param aCustomerEO Customer EO
	 * @param aSlaveCustomerEO Slave customer EO
	 */
	private void validateCustomerSubsidiary(BCcCustomerEO aCustomerEO, BCcCustomerEO aSlaveCustomerEO) {

		if (!BCsObjectUtils.objectsEqual(aSlaveCustomerEO.getMarket(), aCustomerEO.getMarket())) {
			throw new BCxInvalidDataException("The customer subsidiary [" + aSlaveCustomerEO.getCustomerId()
					+ "] doesn't belong to the same market as the customer [" + aCustomerEO.getCustomerId() + "]!");
		}
	}

	private void validateSlaveCustomerPeriods(Map<BCcCustomerEO, List<BCcCustomerRelationEO>> aCustomerRelationMap) {

		for (List<BCcCustomerRelationEO> customerRelationList : aCustomerRelationMap.values()) {
			if (customerRelationList.size() <= 1) {
				continue;
			}

			customerRelationList.sort(Comparator.comparing(BCcCustomerRelationEO::getValidSince));
			Date lastValidUntil = customerRelationList.get(0).getValidSince();
			for (BCcCustomerRelationEO customerRelationEO : customerRelationList) {
				if (customerRelationEO.getValidSince().compareTo(lastValidUntil) < 0) {
					throw localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGSUBSIDIARIES),
							BCnMessageType.WARNING);
				}
			}
		}
	}

	private void validateCustomerSubsidiaryRelationPeriod(
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		validateDate(aValidSince, null, aValidUntil, BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE);
		validateDate(aValidUntil, aValidSince, null, BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_UNTIL);

		BCsFacadeValidationUtils.validateDuplicity(
				aMasterCustomerEO,
				aSlaveCustomerEO.getCustomerCode(),
				aS -> customerDAO.getCustomerRelationList(
								aSlaveCustomerEO.getCustomerId(),
								null,
								null,
								null,
								aValidSince,
								aValidUntil,
								BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY).stream()
						.map(BCcCustomerRelationEO::getMasterCustomer)
						.distinct()
						.collect(Collectors.toList()),
				BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGSUBSIDIARIES,
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE);

		BCsFacadeValidationUtils.validateDuplicity(
				new BCcCustomerRelationEO(),
				aSlaveCustomerEO.getCustomerCode(),
				aS -> customerDAO.getCustomerRelationList(
						null,
						null,
						null,
						aMasterCustomerEO.getCustomerId(),
						aValidSince,
						aValidUntil,
						BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY),
				BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGSUBSIDIARIES,
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (!aValidSince.after(currentDate)) {
			boolean isValid = protocolCoreService.validateProtocolOverlapping(
					aMasterCustomerEO.getCustomerId(),
					aSlaveCustomerEO.getCustomerId(),
					aValidSince,
					aValidUntil);

			if (!isValid) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGPROTOCOLS),
						BCnMessageType.WARNING);
			}
		}
	}

	private void terminateSubsidiaryProtocols(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil) {

		Date validSince;
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aValidSince.before(currentDate)) {
			validSince = normalizeValidSince(currentDate, 1);
		}
		else {
			validSince = normalizeValidSince(aValidSince);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				null,
				null,
				aCustomerEO.getCustomerId(),
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aValidUntil),
				BCcDateRange.of(validSince, null),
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
				null,
				BCnProtocolState.getOpenStates());

		for (BCcProtocolEO protocolEO : protocolList) {
			protocolTOResolver.terminateProtocol(aSessionUser, protocolEO, normalizeValidUntil(validSince, -1));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.IMPORT_CUSTOMER_SUBSIDIARY_GLOBAL_DATA)
	public String getImportCustomerSubsidiaryGlobalDataAsyncProcess(BCcDataId aDocumentId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> importGlobalCustomerSubsidiaryData(getSessionUser(), aDocumentId));
		return pId;
	}

	private void importGlobalCustomerSubsidiaryData(BCiSessionUser aSessionUser, BCcDataId aDocumentId) {
		Collection<BCiCustomerSubsidiaryGlobalImportDataITO> customerSubsidiaryImportDatCollection = customerSubsidiaryGlobalImportParser.parse(
				aSessionUser,
				aSessionUser.getCurrentMarketId(),
				aDocumentId);

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		for (BCiCustomerSubsidiaryGlobalImportDataITO globalCustomerSubsidiaryGlobalImportDataITO : customerSubsidiaryImportDatCollection) {
			BCcCustomerEO customerEO = customerDAO.getCustomer(globalCustomerSubsidiaryGlobalImportDataITO.getMasterCustomerId(), LockMode.NONE);

			try {
				boolean dataChanged = updateCustomerSubsidiaryList(
						aSessionUser,
						customerEO,
						globalCustomerSubsidiaryGlobalImportDataITO.getSlaveCustomerList());
				if (dataChanged) {
					customerDAO.flush();

					protocolCoreService.updateCustomerProtocols(modificationContext, customerEO.getCustomerId(), false);
					customerCoreService.updateCustomerRelations(customerEO.getCustomerId());
					customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);
				}
			}
			catch (Throwable aException) {
				throw new IllegalStateException(
						"Import failed! Customer id [" + customerEO.getCustomerCode() + "/" + customerEO.getCustomerId() + "]", aException);
			}
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.UPDATE_CUSTOMERS)
	public void updateCustomers() {

		LocalDate currentDate = LocalDate.now();
		DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
		boolean updateAllCustomers = DayOfWeek.SATURDAY.equals(dayOfWeek);

		customerUpdater.updateCustomers(getSessionUser(), updateAllCustomers);
	}

	/* Customer report */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerReportDetailOTO getCustomerReportDetail(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				sessionUser,
				aCustomerId,
				null,
				false);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		Date validSince;
		Date validUntil;
		BCcCustomerEO leaserCustomerEO;
		List<BCiProtocolReportInfoItemOTO> protocolReportInfoList;
		List<BCcCustomerReportDocumentEO> customerReportDocumentList;
		BCnPermissionLevel customerLeaserFieldPermissionLevel;
		BCnPermissionLevel customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel;
		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {
			if (aLeaserCustomerId != null) {
				throw new IllegalArgumentException("Leaser customer id must be null");
			}
			leaserCustomerEO = null;

			calendar.set(Calendar.DATE, 1);
			calendar.set(Calendar.MONTH, Calendar.JANUARY);

			validSince = BCsDateTimeUtils.getStartOfMonth(calendar);
			calendar.set(Calendar.MONTH, Calendar.DECEMBER);
			validUntil = BCsDateTimeUtils.getEndOfMonth(calendar);

			protocolReportInfoList = protocolTOResolver.resolveProtocolReportInfoList(
					sessionUser,
					customerEO,
					aCustomerReportType,
					null,
					null,
					validSince,
					validUntil,
					aProtocolId -> false);
			customerReportDocumentList = customerDAO.getCustomerReportDocumentList(
					protocolSecurityCondition.getMarketMandantCondition(),
					customerEO.getCustomerId(),
					aCustomerReportType,
					null,
					protocolSecurityCondition.getIsConfidential(),
					protocolSecurityCondition.getDealerIdList(),
					protocolSecurityCondition.getProtocolStateList(),
					protocolSecurityCondition.getProtocolFinancingTypeList(),
					protocolSecurityCondition.getProtocolLeaserTypeCollection());
			customerLeaserFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType)) {
			calendar.setTime(BCsDateTimeUtils.createCurrentDate());
			validSince = BCsDateTimeUtils.getStartOfDay(calendar);

			calendar.set(Calendar.MONTH, Calendar.DECEMBER);
			validUntil = BCsDateTimeUtils.getEndOfMonth(calendar);

			if (aLeaserCustomerId != null) {
				leaserCustomerEO = customerDAO.getCustomer(aLeaserCustomerId, LockMode.NONE);
				customerLeaserFieldPermissionLevel = BCnPermissionLevel.ENABLED;

			}
			else {
				leaserCustomerEO = customerEO.isLeaser() ? customerEO : null;
				customerLeaserFieldPermissionLevel = customerEO.isLeaser() ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
			}

			if (leaserCustomerEO != null) {
				protocolReportInfoList = protocolTOResolver.resolveProtocolReportInfoList(
						sessionUser,
						customerEO,
						aCustomerReportType,
						leaserCustomerEO,
						null,
						validSince,
						validUntil,
						aProtocolId -> false);
				customerReportDocumentList = customerDAO.getCustomerReportDocumentList(
						protocolSecurityCondition.getMarketMandantCondition(),
						customerEO.getCustomerId(),
						aCustomerReportType,
						leaserCustomerEO.getCustomerId(),
						protocolSecurityCondition.getIsConfidential(),
						protocolSecurityCondition.getDealerIdList(),
						protocolSecurityCondition.getProtocolStateList(),
						protocolSecurityCondition.getProtocolFinancingTypeList(),
						protocolSecurityCondition.getProtocolLeaserTypeCollection());
			}
			else {
				protocolReportInfoList = Collections.emptyList();
				customerReportDocumentList = Collections.emptyList();
			}

			customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel(
					sessionUser,
					customerEO.getCustomerId());
		}
		else {
			throw new IllegalArgumentException("Unsupported report type [" + aCustomerReportType + "]!");
		}

		List<BCiBonusReportInfoItemOTO> bonusReportInfoList = bonusTOResolver.resolveBonusReportInfoList(
				sessionUser,
				customerEO,
				validSince,
				validUntil,
				aDataId -> false);

		List<BCiCustomerReportDocumentItemOTO> customerReportDocumentItemList = customerReportDocumentList.stream()
				.map(aCustomerReportDocumentEO -> customerTOHelper.fillCustomerReportDocumentItemOTO(
						new BCcgdCustomerReportDocumentItemOTO(),
						aCustomerReportDocumentEO
				))
				.collect(Collectors.toList());

		List<BCnCustomerReportPart> availableCustomerReportPartList = resolveAvailableCustomerReportPartList(
				sessionUser,
				customerEO.getCustomerId(),
				aCustomerReportType);
		BCnPermissionLevel customerReportGenerationPermissionLevel = customerSecurityResolver.resolveCustomerReportViewingPermissionLevel(
				sessionUser,
				customerEO.getCustomerId());

		boolean includeCustomerSubsidiaries = availableCustomerReportPartList.contains(BCnCustomerReportPart.CUSTOMER_BASE);

		List<BCnCustomerReportPart> defaultCustomerReportPartList = availableCustomerReportPartList.stream()
				.filter(BCnCustomerReportPart::isDefault).collect(Collectors.toList());
		BCcLanguageEO languageEO = resolveDefaultCustomerReportLanguage(
				sessionUser,
				customerEO,
				null,
				aCustomerReportType,
				defaultCustomerReportPartList);
		List<BCiKeyValueOTO<BCcDataId, String>> availableLanguageList = resolveSupportedCustomerReportLanguageList(
				customerEO.getCustomerId(),
				aCustomerReportType,
				defaultCustomerReportPartList);

		BCiCustomerReportDetailOTO customerReportDetailOTO = customerTOHelper.fillCustomerReportDetailOTO(
				new BCcgdCustomerReportDetailOTO(),
				customerEO,
				aCustomerReportType,
				leaserCustomerEO,
				availableCustomerReportPartList,
				defaultCustomerReportPartList,
				includeCustomerSubsidiaries,
				protocolReportInfoList,
				bonusReportInfoList,
				validSince,
				validUntil,
				languageEO,
				availableLanguageList,
				customerReportDocumentItemList,
				customerLeaserFieldPermissionLevel,
				customerReportGenerationPermissionLevel,
				customerLeaserProtocolCarModelVersionReportGenerationPermissionLevel);

		return customerReportDetailOTO;
	}

	private BCcLanguageEO resolveDefaultCustomerReportLanguage(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcDataId aPreferredLangaugeId,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcLanguageEO preferredLanguageEO = aPreferredLangaugeId != null ? systemDAO.getLanguage(aPreferredLangaugeId) : null;
		if (aCustomerReportPartList == null || aCustomerReportPartList.isEmpty()) {
			return preferredLanguageEO != null ? preferredLanguageEO : aCustomerEO.getEffectiveLanguage();
		}

		List<BCcLanguageEO> supportedLanguageList = customerReportGenerator.getSupportedLanguages(
				aCustomerEO.getMarket(),
				aCustomerReportType,
				aCustomerReportPartList);

		if (preferredLanguageEO != null && supportedLanguageList.contains(preferredLanguageEO)) {
			return preferredLanguageEO;
		}

		BCcLanguageEO customerEffectiveLanguage = aCustomerEO.getEffectiveLanguage();
		if (supportedLanguageList.contains(customerEffectiveLanguage)) {
			return customerEffectiveLanguage;
		}
		BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		BCcLanguageEO sessionUserPreferredLanguage = currentUserEO.getPreferredLanguage();
		if (sessionUserPreferredLanguage != null && supportedLanguageList.contains(sessionUserPreferredLanguage)) {
			return sessionUserPreferredLanguage;
		}
		else if (!supportedLanguageList.isEmpty()) {
			return supportedLanguageList.get(0);
		}
		else {
			return null;
		}
	}

	private List<BCnCustomerReportPart> resolveAvailableCustomerReportPartList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType) {

		List<BCnCustomerReportPart> customerReportPartList = new ArrayList<>();

		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {
			customerReportPartList.add(BCnCustomerReportPart.CUSTOMER_BASE);
		}

		BCnPermissionLevel protocolListViewingPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
				aSessionUser,
				aCustomerId);
		if (BCnPermissionLevel.ENABLED.equals(protocolListViewingPermissionLevel)) {
			customerReportPartList.add(BCnCustomerReportPart.PROTOCOL);
		}

		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {
			BCnPermissionLevel bonusListViewingPermissionLevel = bonusSecurityResolver.resolveBonusListViewingPermissionLevel(
					aSessionUser,
					aCustomerId);
			if (BCnPermissionLevel.ENABLED.equals(bonusListViewingPermissionLevel)) {
				customerReportPartList.add(BCnCustomerReportPart.BONUS);
			}
		}

		if (BCnCustomerReportType.CUSTOMER.equals(aCustomerReportType)) {

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			if (BCnCustomerRelationType.MASTER.equals(customerEO.getCustomerRelationType())) {
				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				List<BCcCustomerRelationEO> slaveRelationList = customerDAO.getCustomerRelationList(
						null,
						aCustomerId,
						null,
						null,
						currentDate,
						currentDate,
						null);
				if (!slaveRelationList.isEmpty()) {
					customerReportPartList.add(BCnCustomerReportPart.CUSTOMER_SUBSIDIARY);
				}
			}
		}
		else {
			if (BCnPermissionLevel.ENABLED.equals(protocolListViewingPermissionLevel)) {
				customerReportPartList.add(BCnCustomerReportPart.CUSTOMER_SUBSIDIARY);
			}
		}

		return customerReportPartList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiCustomerKeyValueOTO> getAvailableCustomerReportLeaserList(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCiCustomerKeyValueOTO> leaserList = customerTOResolver.findCustomers(
				sessionUser,
				customerEO.getMarketId(),
				null,
				null,
				null,
				null,
				Set.of(customerEO.getCustomerId()),
				null,
				null,
				null,
				null,
				null,
				false);

		return leaserList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerReportValidationResultOTO validateCustomerReport(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList,
			BCcDataId aLanguageId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		List<BCiKeyValueOTO<BCcDataId, String>> languageList = resolveSupportedCustomerReportLanguageList(
				aCustomerId,
				aCustomerReportType,
				aCustomerReportPartList);

		BCcLanguageEO languageEO = resolveDefaultCustomerReportLanguage(
				getSessionUser(),
				customerEO,
				aLanguageId,
				aCustomerReportType,
				aCustomerReportPartList);

		BCiCustomerReportValidationResultOTO customerReportValidationResultOTO = customerTOHelper.fillCustomerReportValidationResultOTO(
				new BCcgdCustomerReportValidationResultOTO(),
				languageEO,
				languageList);

		return customerReportValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerReportLanguageList(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = resolveSupportedCustomerReportLanguageList(
				aCustomerId,
				aCustomerReportType,
				aCustomerReportPartList);

		return keyValueList;
	}

	private List<BCiKeyValueOTO<BCcDataId, String>> resolveSupportedCustomerReportLanguageList(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcLanguageEO> supportedLanguageList;
		if (aCustomerReportPartList == null || aCustomerReportPartList.isEmpty()) {
			supportedLanguageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);
		}
		else {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			supportedLanguageList = customerReportGenerator.getSupportedLanguages(
					customerEO.getMarket(),
					aCustomerReportType,
					aCustomerReportPartList);
		}

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = supportedLanguageList.stream().
				map(e -> customerTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getLanguageId(),
						e.getLanguageName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeReportList(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			String aSearchPattern) {

		BCiProtocolSecurityCondition protocolSecurityCondition = protocolSecurityResolver.resolveProtocolSecurityCondition(
				getSessionUser(),
				null,
				null,
				false);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolTypeEO> protocolTypeList = protocolDAO.getProtocolTypeList(
				protocolSecurityCondition.getMarketMandantCondition(),
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = protocolTypeList.stream().map(e -> {
			BCcMarketMandantEO marketMandant = e.getMarketMandant();
			String mandantCode = BCsCommonUtils.coalesce(marketMandant.getExternalMandantCode(), marketMandant.getMandant().getMandantCode());

			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = customerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					e.getProtocolTypeId(),
					BCsCommonUtils.concatenateValues(":", mandantCode, e.getProtocolTypeName()));
			return keyValueOTO;
		}).collect(Collectors.toList());
		keyValueList.add(customerTOHelper.createAllItemKeyValueOTO());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiProtocolReportInfoItemOTO> getAvailableProtocolReportInfoList(
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			BCcDataId aProtocolTypeId,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSelectedProtocolIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcCustomerEO leaserCustomerEO = aLeaserCustomerId != null ? customerDAO.getCustomer(aLeaserCustomerId, LockMode.NONE) : null;

		/* HPTASK simon.kohout 28.05.2021 17:49 can it be null? */
		Date validSince = aValidSince != null ? normalizeValidSince(aValidSince) : null;
		Date validUntil = aValidUntil != null ? normalizeValidUntil(aValidUntil) : null;

		List<BCiProtocolReportInfoItemOTO> protocolReportInfoList;
		if (BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportType) && leaserCustomerEO == null) {
			protocolReportInfoList = Collections.emptyList();
		}
		else {
			protocolReportInfoList = protocolTOResolver.resolveProtocolReportInfoList(
					sessionUser,
					customerEO,
					aCustomerReportType,
					leaserCustomerEO,
					aProtocolTypeId,
					validSince,
					validUntil,
					aProtocolId -> aSelectedProtocolIdList != null && aSelectedProtocolIdList.contains(aProtocolId));
		}

		return protocolReportInfoList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_REPORT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiBonusReportInfoItemOTO> getAvailableBonusReportInfoList(
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSelectedBonusIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		/* HPTASK simon.kohout 28.05.2021 17:49 can it be null? */
		Date validSince = aValidSince != null ? normalizeValidSince(aValidSince) : null;
		Date validUntil = aValidUntil != null ? normalizeValidUntil(aValidUntil) : null;

		List<BCiBonusReportInfoItemOTO> bonusReportInfoList = bonusTOResolver.resolveBonusReportInfoList(
				sessionUser,
				customerEO,
				validSince,
				validUntil,
				aBonusId -> aSelectedBonusIdList != null && aSelectedBonusIdList.contains(aBonusId));

		return bonusReportInfoList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_REPORT, paramName = "aCustomerReportITO.customerId")
	public String getCustomerReportAsyncProcess(BCiCustomerReportITO aCustomerReportITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateCustomerReport(sessionUser, aCustomerReportITO);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerReport(
				sessionUser,
				aCustomerReportITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerReport(
			BCiSessionUser aSessionUser,
			BCiCustomerReportITO aCustomerReportITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcCustomerEO customerEO =
				aCustomerReportITO.getCustomerId() != null ? customerDAO.getCustomer(aCustomerReportITO.getCustomerId(), LockMode.NONE) : null;
		BCcCustomerEO leaserCustomerEO = aCustomerReportITO.getCustomerLeaserId() != null
				? customerDAO.getCustomer(aCustomerReportITO.getCustomerLeaserId(), LockMode.NONE)
				: null;
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Date protocolValidSince =
				aCustomerReportITO.getProtocolValidSince() != null ? normalizeValidSince(aCustomerReportITO.getProtocolValidSince()) : null;
		Date protocolValidUntil =
				aCustomerReportITO.getProtocolValidUntil() != null ? normalizeValidUntil(aCustomerReportITO.getProtocolValidUntil()) : null;

		List<BCcProtocolEO> protocolList = aCustomerReportITO.getProtocolList().stream()
				.map(e -> protocolDAO.getProtocol(e, LockMode.NONE))
				.collect(Collectors.toList());

		Date bonusValidSince =
				aCustomerReportITO.getBonusValidSince() != null ? normalizeValidSince(aCustomerReportITO.getBonusValidSince()) : null;
		Date bonusValidUntil =
				aCustomerReportITO.getBonusValidUntil() != null ? normalizeValidUntil(aCustomerReportITO.getBonusValidUntil()) : null;

		List<BCcBonusEO> bonusList = aCustomerReportITO.getBonusList().stream()
				.map(e -> bonusDAO.getBonus(e, LockMode.NONE))
				.collect(Collectors.toList());

		BCcLanguageEO languageEO = systemDAO.getLanguage(aCustomerReportITO.getLanguageId());

		BCcDataId documentId = customerReportGenerator.generateCustomerReport(
				aSessionUser,
				aProcessTask,
				customerEO,
				aCustomerReportITO.getCustomerReportType(),
				leaserCustomerEO,
				protocolValidSince,
				protocolValidUntil,
				aCustomerReportITO.isProtocolValidityPeriodFilterUsedForCarModels(),
				protocolList,
				bonusValidSince,
				bonusValidUntil,
				languageEO,
				bonusList,
				aCustomerReportITO.getCustomerReportPartList());

		BCcDocumentEO documentEO = resourceDAO.getDocument(documentId);
		documentEO.setTemporal(false);

		BCcCustomerReportDocumentEO customerReportDocumentEO = new BCcCustomerReportDocumentEO();
		customerReportDocumentEO.setCustomer(customerEO);
		customerReportDocumentEO.setDocument(documentEO);
		customerReportDocumentEO.setCustomerReportType(aCustomerReportITO.getCustomerReportType());
		customerReportDocumentEO.setLeaserCustomer(leaserCustomerEO);
		customerReportDocumentEO.setComment(aCustomerReportITO.getComment());
		customerReportDocumentEO.setCreatedBy(userEO);
		customerReportDocumentEO.setCreatedAt(currentDate);

		customerDAO.insertCustomerReportDocument(customerReportDocumentEO);

		for (BCnCustomerReportPart customerReportPart : aCustomerReportITO.getCustomerReportPartList()) {
			if (BCnCustomerReportPart.PROTOCOL.equals(customerReportPart) && !protocolList.isEmpty()) {
				for (BCcProtocolEO protocolEO : protocolList) {
					insertCustomerReportDocumentItem(customerReportDocumentEO, customerReportPart, protocolEO, null);
				}
			}
			else if (BCnCustomerReportPart.BONUS.equals(customerReportPart) && !bonusList.isEmpty()) {
				for (BCcBonusEO bonusEO : bonusList) {
					insertCustomerReportDocumentItem(customerReportDocumentEO, customerReportPart, null, bonusEO);
				}
			}
			else {
				insertCustomerReportDocumentItem(customerReportDocumentEO, customerReportPart, null, null);
			}
		}

		return documentId;
	}

	private void insertCustomerReportDocumentItem(
			BCcCustomerReportDocumentEO aCustomerReportDocumentEO,
			BCnCustomerReportPart aCustomerReportPart,
			BCcProtocolEO aProtocolEO,
			BCcBonusEO aBonusEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerReportDocumentItemEO customerReportDocumentItemEO = new BCcCustomerReportDocumentItemEO();
		customerReportDocumentItemEO.setCustomerReportDocument(aCustomerReportDocumentEO);
		customerReportDocumentItemEO.setCustomerReportPart(aCustomerReportPart);
		customerReportDocumentItemEO.setProtocol(aProtocolEO);
		customerReportDocumentItemEO.setBonus(aBonusEO);

		customerDAO.insertCustomerReportDocumentItem(customerReportDocumentItemEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_LEASER_PROTOCOL_CAR_MODEL_VERSION_REPORT, paramName = "aCustomerReportITO.customerId")
	public String getCustomerLeaserProtocolCarModelVersionReportAsyncProcess(BCiCustomerReportITO aCustomerReportITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateCustomerLeaserProtocolCarModelVersionReport(sessionUser, aCustomerReportITO);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerLeaserProtocolCarModelVersionReport(
				aCustomerReportITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerLeaserProtocolCarModelVersionReport(
			BCiCustomerReportITO aCustomerReportITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO leaserCustomerEO = aCustomerReportITO.getCustomerLeaserId() != null
				? customerDAO.getCustomer(aCustomerReportITO.getCustomerLeaserId(), LockMode.NONE)
				: null;

		Date protocolValidSince =
				aCustomerReportITO.getProtocolValidSince() != null ? normalizeValidSince(aCustomerReportITO.getProtocolValidSince()) : null;
		Date protocolValidUntil =
				aCustomerReportITO.getProtocolValidUntil() != null ? normalizeValidUntil(aCustomerReportITO.getProtocolValidUntil()) : null;

		BCcDataId documentId = getDataReportExecutor().generateReport(
				protocolCarModelVersionReportService,
				aProcessTask,
				/* HPTASK simon.kohout 14.07.2023 10:41 getIsProtocolValidPeriodFilterUsedForCarModels ??? */
				() -> protocolTOResolver.resolveProtocolCarModelVersionReportData(
						aCustomerReportITO.getProtocolList(),
						leaserCustomerEO,
						protocolValidSince,
						protocolValidUntil));

		return documentId;
	}

	private void validateCustomerLeaserProtocolCarModelVersionReport(BCiSessionUser aSessionUser, BCiCustomerReportITO aCustomerReportITO) {

		if (!BCnCustomerReportType.CUSTOMER_LEASER.equals(aCustomerReportITO.getCustomerReportType())) {
			throw new IllegalArgumentException("Report must be CUSTOMER_LEASER type!");
		}

		if (!aCustomerReportITO.getCustomerReportPartList().contains(BCnCustomerReportPart.PROTOCOL)) {
			throw new IllegalArgumentException("Protocol part must be selected!");
		}

		if (aCustomerReportITO.getCustomerReportPartList().contains(BCnCustomerReportPart.BONUS)) {
			throw new IllegalArgumentException("Bonus part can not be selected!");
		}

		validateCustomerReport(aSessionUser, aCustomerReportITO);
	}

	private void validateCustomerReport(
			BCiSessionUser aSessionUser,
			BCiCustomerReportITO aCustomerReportITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId customerId = aCustomerReportITO.getCustomerId();
		BCcDataId leaserCustomerId = aCustomerReportITO.getCustomerLeaserId();
		BCnCustomerReportType customerReportType = aCustomerReportITO.getCustomerReportType();

		List<BCnCustomerReportPart> availableCustomerReportPartList = resolveAvailableCustomerReportPartList(
				aSessionUser,
				customerId,
				customerReportType);

		if (BCnCustomerReportType.CUSTOMER_LEASER.equals(customerReportType)) {
			if (leaserCustomerId == null) {
				throw new IllegalArgumentException("Customer leaser can not be null!");
			}

			if (BCsObjectUtils.objectsEqual(customerId, leaserCustomerId)) {
				BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
				if (!customerEO.isLeaser()) {
					throw new IllegalArgumentException(
							"Invalid leaser! [" + customerId + "]");
				}
			}
			else {
				List<BCcCustomerLeaserEO> customerLeaserList = customerDAO.getCustomerLeaserList(
						customerId,
						leaserCustomerId);

				if (customerLeaserList.isEmpty()) {
					throw new IllegalArgumentException(
							"Invalid customer/leaser! [" + customerId + "/" + leaserCustomerId
									+ "]");
				}
			}
		}
		else if (leaserCustomerId != null) {
			throw new IllegalArgumentException("Customer leaser must be null");
		}
		List<BCnCustomerReportPart> customerReportPartList = aCustomerReportITO.getCustomerReportPartList();
		if (customerReportPartList.isEmpty()) {
			throw new IllegalArgumentException("Part list cant be empty");
		}

		List<BCnCustomerReportPart> invalidReportPartList = customerReportPartList.stream()
				.filter(e -> !availableCustomerReportPartList.contains(e)).collect(Collectors.toList());
		if (!invalidReportPartList.isEmpty()) {
			throw new IllegalArgumentException(
					"Invalid report parts :"
							+ invalidReportPartList.stream().map(BCnCustomerReportPart::getItemCode).collect(Collectors.joining()));
		}

		if (aCustomerReportITO.getProtocolList().isEmpty() && customerReportPartList.contains(BCnCustomerReportPart.PROTOCOL)) {
			throw new IllegalArgumentException("Protocols must be defined pro protocol report part");
		}
		else if (!aCustomerReportITO.getProtocolList().isEmpty() && !customerReportPartList.contains(BCnCustomerReportPart.PROTOCOL)) {
			throw new IllegalArgumentException("Protocols can not be defined without protocol part!");
		}

		if (aCustomerReportITO.getBonusList().isEmpty() && customerReportPartList.contains(BCnCustomerReportPart.BONUS)) {
			throw new IllegalArgumentException("Bonuses must be defined pro bonus report part");
		}
		else if (!aCustomerReportITO.getBonusList().isEmpty() && !customerReportPartList.contains(BCnCustomerReportPart.BONUS)) {
			throw new IllegalArgumentException("Bonuses can not be defined without bonus part!");
		}

		for (BCcDataId protocolId : aCustomerReportITO.getProtocolList()) {
			BCcProtocolEO protocolEO = protocolDAO.getProtocol(protocolId, LockMode.NONE);

			BCnPermissionLevel protocolViewingPermissionLevel = protocolSecurityResolver.resolveProtocolViewingPermissionLevel(
					aSessionUser,
					protocolEO.getProtocolId());
			if (!BCnPermissionLevel.ENABLED.equals(protocolViewingPermissionLevel)) {
				throw new IllegalArgumentException("User can not see the [" + protocolId + "]!");
			}
		}

		BCcDataId languageId = aCustomerReportITO.getLanguageId();
		BCcLanguageEO languageEO = systemDAO.getLanguage(languageId);

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		List<BCcLanguageEO> supportedLanguageList = customerReportGenerator.getSupportedLanguages(
				customerEO.getMarket(),
				customerReportType,
				customerReportPartList);
		if (!supportedLanguageList.contains(languageEO)) {
			throw new IllegalArgumentException(
					"Language [" + languageEO.getLanguageCode() + "] is not supported for "
							+ "given market [" + customerEO.getMarket().getMarketCode() + "] "
							+ "given report type [" + aCustomerReportITO.getCustomerReportType() + "] "
							+ "and given report parts ["
							+ aCustomerReportITO.getCustomerReportPartList().stream().map(BCnCustomerReportPart::getItemCode).collect(Collectors.joining())
							+ "]!");
		}
	}

	private void validatePreferredKamDistrict(
			BCcKamDistrictEO aNewKamDistrictEO,
			BCcKamDistrictEO aOldKamDistrictEO,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aPreferredKamDistrictPermissionLevel) {

		validateValue(
				aNewKamDistrictEO,
				aOldKamDistrictEO,
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_DISTRICT_ID_NULLABLE
						|| resolveIsPreferredKamDistrictMandatory(aCustomerEO.getCustomerCareType(), aCustomerEO.getMarket()),
				aPreferredKamDistrictPermissionLevel,
				"Preffered kam district");

		if (aNewKamDistrictEO == null) {
			return;
		}
		else if (!BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerEO.getCustomerCareType())) {
			throw new IllegalArgumentException("Preferred kam district must be null!");
		}

		if (!BCsObjectUtils.objectsEqual(aNewKamDistrictEO.getMarket(), aCustomerEO.getMarket())) {
			throw new BCxInvalidDataException("Invalid preferred KAM district [" + aNewKamDistrictEO.getKamDistrictId()
					+ "]. It doesn't belong to the market [" + aCustomerEO.getMarket().getMarketId() + "]!");
		}

	}

	private boolean resolveIsPreferredKamDistrictMandatory(
			BCnCustomerCareType aCustomerCareType,
			BCcMarketEO aMarketEO) {

		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType) && aMarketEO.isInternationalMarket()) {
			return true;
		}
		return false;
	}

	private boolean resolveIsPreferredSalesAreaMandatory(BCcCustomerSalesAreaEO aCustomerSalesAreaEO) {
		BCcCustomerEO customerEO = aCustomerSalesAreaEO.getCustomer();
		if (BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType()) && aCustomerSalesAreaEO.getSalesArea() == null) {
			return true;
		}

		return false;
	}

	/**
	 * Validates the customer classification
	 *
	 * @param aNewCustomerClassificationEO New customer classification
	 * @param aOldCustomerClassificationEO Old customer classification
	 * @param aCustomerCareType Customer car type
	 * @param aMarketEO Market
	 * @param aCustomerClassificationPermissionLevel The permission level for modification of the
	 * 		customer classification
	 */
	private void validateCustomerClassification(
			BCcCustomerClassificationEO aNewCustomerClassificationEO,
			BCcCustomerClassificationEO aOldCustomerClassificationEO,
			BCnCustomerCareType aCustomerCareType,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aCustomerClassificationPermissionLevel) {

		validateValue(
				aNewCustomerClassificationEO,
				aOldCustomerClassificationEO,
				!BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE,
				aCustomerClassificationPermissionLevel,
				"Customer classification");

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerClassificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO, aOldCustomerClassificationEO)) {
				throw new AccessDeniedException("The customer care type can't be changed!");
			}
		}

		if (aNewCustomerClassificationEO == null) {
			return;
		}
		else if (!BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType)) {
			throw new IllegalArgumentException("Classification must be null!");
		}

		if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO.getCustomerCareType(), aCustomerCareType)) {
			throw new BCxInvalidDataException("Invalid customer classification [" + aNewCustomerClassificationEO.getCustomerClassificationName()
					+ "]. It doesn't belong to the customer care type [" + aCustomerCareType + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO.getMarket(), aMarketEO)) {
			throw new BCxInvalidDataException("Invalid customer classification [" + aNewCustomerClassificationEO.getCustomerClassificationName()
					+ "]. It doesn't belong to the market [" + aMarketEO.getMarketName() + "]!");
		}
	}

	/**
	 * Validates the customer type
	 *
	 * @param aCustomerEO Customer EO
	 * @param aNewCustomerType New customer type
	 * @param aCustomerTypeModificationPermissionLevel Permission level
	 */
	private void validateCustomerType(
			BCcCustomerEO aCustomerEO,
			BCnCustomerType aNewCustomerType,
			BCnPermissionLevel aCustomerTypeModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerTypeModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerType(), aNewCustomerType)) {
				throw new BCxInvalidDataException("The user can't change the customer type to [" + aNewCustomerType + "]!");
			}
		}

		if (BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerType(), aNewCustomerType)) {
			return;
		}

		BCnCustomerType[] availableCustomerTypes = resolveAvailableCustomerTypes(
				aCustomerEO.getCustomerId() == null,
				aCustomerEO.getCustomerType(),
				aCustomerTypeModificationPermissionLevel);
		for (BCnCustomerType customerType : availableCustomerTypes) {
			if (BCsObjectUtils.objectsEqual(customerType, aNewCustomerType)) {
				return;
			}
		}

		throw new BCxInvalidDataException("Customer type can't be changed to [" + aNewCustomerType + "]!");
	}

	/**
	 * Validates the customer type
	 *
	 * @param aCustomerEO Customer EO
	 * @param aNewCustomerType New customer type
	 * @param aCustomerCareTypeModificationPermissionLevel Permission level
	 * @param aIsNewCustomer is new customer
	 */
	private void validateCustomerCareType(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnCustomerMarketDependentCareType aNewCustomerType,
			BCnPermissionLevel aCustomerCareTypeModificationPermissionLevel, boolean aIsNewCustomer) {

		BCnCustomerCareType newCustomerCareType = aNewCustomerType != null ? aNewCustomerType.getCustomerCareType() : null;

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerCareTypeModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerCareType(), newCustomerCareType)) {
				throw new BCxInvalidDataException("The user can't change the customer care type to [" + aNewCustomerType + "]!");
			}
		}

		if (BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerCareType(), newCustomerCareType)) {
			return;
		}

		if (!aIsNewCustomer) {
			throw new IllegalStateException(
					"The customer type can be change only for new customer! The change for existing customer is not supported!");
		}

		List<BCnCustomerMarketDependentCareType> customerCareTypes = resolveAvailableCustomerMarketCareTypeList(
				aSessionUser,
				aCustomerEO.getMarket());

		for (BCnCustomerMarketDependentCareType customerCareType : customerCareTypes) {
			if (BCsObjectUtils.objectsEqual(customerCareType, aNewCustomerType)) {
				return;
			}
		}

		throw new BCxInvalidDataException("Customer care type can't be changed to [" + aNewCustomerType + "]!");
	}

	/**
	 * Validates the email
	 *
	 * @param aNewEmail New email
	 * @param aOldEmail Old email
	 * @param aNewNoEmailReason The new reason why the email is not set
	 * @param aNewEmailSupportType New email support type
	 */
	private void validateEmail(
			String aNewEmail,
			String aOldEmail,
			BCnNoEmailReason aNewNoEmailReason,
			BCnEmailSupportType aNewEmailSupportType) {
		if (aNewEmail == null) {
			if (aNewNoEmailReason == null) {
				throw new BCxInvalidDataException("The email is empty but the reason for it is not defined!");
			}
			if (aNewEmailSupportType != null) {
				throw new BCxInvalidDataException("The email is empty but the type of the email support is defined!");
			}
		}
		else {
			if (aNewNoEmailReason != null) {
				throw new BCxInvalidDataException("The email is not empty but the reason why the email is empty is defined!");
			}
			if (aNewEmailSupportType == null) {
				throw new BCxInvalidDataException("The email is not empty but the type of the email support is not defined!");
			}
			if (!BCsObjectUtils.objectsEqual(aNewEmail, aOldEmail)) {
				if (BCnEmailSupportType.SUPPORT_VIA_EMAIL_CONFIRMED.equals(aNewEmailSupportType)) {
					throw new BCxInvalidDataException("The email has been changed and the email support type can't be set ["
							+ BCnEmailSupportType.SUPPORT_VIA_EMAIL_CONFIRMED + "]!");
				}
			}
		}
	}

	/**
	 * Validates the email support type
	 *
	 * @param aConfirmedEmail Confirmed email
	 * @param aOriginalEmail Original email
	 * @param aOptInEmail OptIn email
	 * @param aNewEmailSupportType New email support type
	 * @param aOldEmailSupportType Old email support type
	 * @param aOptInEmailSupportType OptIn email support type
	 */
	private void validateEmailSupportType(
			String aConfirmedEmail,
			String aOriginalEmail,
			String aOptInEmail,
			BCnEmailSupportType aNewEmailSupportType,
			BCnEmailSupportType aOldEmailSupportType,
			BCnEmailSupportType aOptInEmailSupportType) {

		if (!BCsObjectUtils.objectsEqual(aConfirmedEmail, aOriginalEmail) || !BCsObjectUtils.objectsEqual(aConfirmedEmail, aOptInEmail)
				|| !BCsObjectUtils.objectsEqual(aOptInEmail, aOriginalEmail)) {
			throw new BCxInvalidDataException("The email support type for the email [" + aConfirmedEmail
					+ "] can't changed because the email has been changed [" + aOriginalEmail + "]!");
		}

		if (!BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(aOldEmailSupportType)) {
			throw new BCxInvalidDataException("The email support type can't changed to [" + aNewEmailSupportType
					+ "] because the current type is not [" + BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL + " ]!");
		}

		if (!BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(aOptInEmailSupportType)) {
			throw new BCxInvalidDataException("The email support type can't changed to [" + aNewEmailSupportType
					+ "] because the current type of the opt-in is not [" + BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL + " ]!");
		}

		if (BCsObjectUtils.objectsEqual(aOldEmailSupportType, aNewEmailSupportType)) {
			throw new BCxInvalidDataException("The email support type has been already changed to [" + aNewEmailSupportType + "]!");
		}
	}

	/**
	 * Resolves whether the confirmation email should be sent or not
	 *
	 * @param aNewEmail New email
	 * @param aOldEmail Old email
	 * @param aNewEmailSupportType New email support type
	 * @param aOldEmailSupportType Old email support type
	 * @return <code>true</code> if the condition for email sending has been fulfilled, otherwise,
	 * 		<code>false</code>
	 */
	private boolean resolveEmailSupportTypeConfirmationEmailSending(
			String aNewEmail,
			String aOldEmail,
			BCnEmailSupportType aNewEmailSupportType,
			BCnEmailSupportType aOldEmailSupportType) {

		boolean sendEmail = (aNewEmail != null) && (BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(aNewEmailSupportType))
				&& (!BCsObjectUtils.objectsEqual(aNewEmail, aOldEmail) || !BCsObjectUtils.objectsEqual(
				aNewEmailSupportType,
				aOldEmailSupportType));
		return sendEmail;
	}

	/**
	 * Resolves array of available customer types
	 *
	 * @param aIsNewCustomer Indicates the new customer
	 * @param aCustomerType Original customer type
	 * @param aCustomerTypeModificationPermissionLevel Permission level
	 * @return array of available customer types
	 */
	private BCnCustomerType[] resolveAvailableCustomerTypes(
			boolean aIsNewCustomer,
			BCnCustomerType aCustomerType,
			BCnPermissionLevel aCustomerTypeModificationPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aCustomerTypeModificationPermissionLevel)) {
			if (aIsNewCustomer) {
				return new BCnCustomerType[] {
						BCnCustomerType.PROSPECTIVE_CUSTOMER
				};
			}
			else {
				return new BCnCustomerType[] {
						BCnCustomerType.PROSPECTIVE_CUSTOMER, BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER
				};
			}
		}
		else {
			return new BCnCustomerType[] {
					aCustomerType
			};
		}
	}

	private List<BCnCustomerMarketDependentCareType> resolveAvailableCustomerMarketCareTypeList(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO) {

		BCnUserRoleGroup userRoleGroup = aSessionUser.getCurrentUserRoleGroup();
		List<BCnCustomerMarketDependentCareType> careTypeList = new ArrayList<>();
		if (aMarketEO.isInternationalMarket()) {
			careTypeList.add(BCnCustomerMarketDependentCareType.INTERNATIONAL_KAM);
		}
		else {
			if (BCnUserRoleGroup.ADMIN.equals(userRoleGroup)) {
				careTypeList.add(BCnCustomerMarketDependentCareType.DEALER);
				careTypeList.add(BCnCustomerMarketDependentCareType.NATIONAL_KAM);
			}
			else if (BCnUserRoleGroup.NATIONAL.equals(userRoleGroup)) {
				BCnUserRole userRole = aSessionUser.getCurrentUserRole();
				if (BCnUserRole.NATIONAL_ZONE_MANAGER.equals(userRole) || BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(userRole)
						|| BCnUserRole.NATIONAL_F2M_LEASER.equals(userRole)) {
					careTypeList.add(BCnCustomerMarketDependentCareType.DEALER);
				}
				else {
					careTypeList.add(BCnCustomerMarketDependentCareType.NATIONAL_KAM);
				}
			}
		}
		return careTypeList;
	}

	/**
	 * Resolves the list of available email support types
	 *
	 * @return the list of available email support types
	 */
	private List<BCnEmailSupportType> resolveAvailableEmailSupportTypeList() {
		return AVAILABLE_EMAIL_SUPPORT_TYPE_LIST;
	}


	/* Customer person */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERSON_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerPersonBrowseViewOTO getCustomerPersonBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCiCustomerPersonItemOTO> customerPersonItemList = customerDAO.getCustomerPersonItemList(
				aCustomerId,
				aDataFilter);
		Long customerPersonCount = customerDAO.getCustomerPersonItemCount(aCustomerId, aDataFilter);

		BCnPermissionLevel customerPersonCreationPermissionLevel = customerSecurityResolver.resolveCustomerPersonCreationPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerPersonListExportPermissionLevel = customerSecurityResolver.resolveCustomerPersonListExportPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerPersonsViewingPermissionLevel = customerSecurityResolver.resolveCustomerPersonsViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerPersonsModificationPermissionLevel = customerSecurityResolver.resolveCustomerPersonsModificationPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerPersonBrowseViewOTO customerPersonBrowseViewOTO = customerTOHelper.fillCustomerPersonBrowseViewOTO(
				new BCcgdCustomerPersonBrowseViewOTO(),
				customerPersonItemList,
				customerPersonCount,
				customerPersonCreationPermissionLevel,
				customerPersonsViewingPermissionLevel,
				customerPersonsModificationPermissionLevel,
				customerPersonListExportPermissionLevel);
		return customerPersonBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERSON_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerPersonGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerPersonGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_PERSON_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerPersonBrowseExportAsyncProcess(final BCcDataId aCustomerId, final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerPersonBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerPersonBrowseExport(
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerDAO.getCustomerPersonItemList(aCustomerId, aFilter1));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERSON, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public BCiCustomerPersonDetailOTO getCustomerPersonDetail(BCcDataId aCustomerPersonId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.NONE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = resolveCustomerPersonDetail(
				sessionUser,
				customerPersonEO,
				customerPersonFieldSecurityCondition,
				false);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves customer person detail
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonEO Customer person EO
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security condition
	 * @return customer person detail
	 */
	private BCiCustomerPersonDetailOTO resolveCustomerPersonDetail(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition,
			boolean aIsWizard) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();

		String ownerInfo = customerTOResolver.resolveOwnerInfo(customerEO, true, true);

		BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();
		BCiConsentToPersonalDataProcessingOTO consentToPersonalDataProcessingOTO = customerTOHelper.fillConsentToPersonalDataProcessingOTO(
				new BCcgdConsentToPersonalDataProcessingOTO(),
				lastConsentToPersonalDataProcessingEO);

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = resolveCustomerPersonInterestGroupList(
				customerEO.getMarket(),
				aCustomerPersonEO);

		List<BCiUserKeyValueOTO> customerPersonResponsiblePersonList = resolveCustomerPersonResponsiblePersonList(
				customerEO.getMarket(),
				aCustomerPersonEO);

		BCcDataId customerPersonId = aCustomerPersonEO.getCustomerPersonId();

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(customerPersonId);

		BCnPermissionLevel customerPersonCreationPermissionLevel = customerSecurityResolver.resolveCustomerPersonCreationPermissionLevel(
				aSessionUser,
				customerEO.getCustomerId());
		BCnPermissionLevel customerPersonModificationPermissionLevel = customerSecurityResolver.resolveCustomerPersonModificationPermissionLevel(
				aSessionUser,
				customerPersonId);
		BCnPermissionLevel customerPersonDeletionPermissionLevel = customerSecurityResolver.resolveCustomerPersonDeletionPermissionLevel(
				aSessionUser,
				customerPersonId);
		BCnPermissionLevel isActiveModificationPermissionLevel = customerSecurityResolver.resolveIsActiveCustomerPersonModificationPermissionLevel(
				aSessionUser,
				customerPersonId);
		BCnPermissionLevel isMainModificationPermissionLevel = customerSecurityResolver.resolveIsMainCustomerPersonModificationPermissionLevel(
				aSessionUser,
				customerPersonId);
		BCnPermissionLevel secretaryCustomerPersonModificationPermissionLevel = customerSecurityResolver.resolveSecretaryCustomerPersonModificationPermissionLevel(
				aSessionUser,
				customerPersonId);

		BCnPermissionLevel customerPersonOtherPersonalDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonInterestDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerPersonCareDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonContactConsentDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();

		List<BCiFieldDescriptorOTO> customerPersonDataFieldDescriptionList = resolveCustomerPersonDataFieldDescriptionList(
				aCustomerPersonFieldSecurityCondition);

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerTOHelper.fillCustomerPersonDetailOTO(
				new BCcgdCustomerPersonDetailOTO(),
				aCustomerPersonEO,
				consentToPersonalDataProcessingOTO,
				customerPersonInterestGroupList,
				ownerInfo,
				customerPersonResponsiblePersonList,
				customerPersonReferenced,
				aIsWizard,
				customerPersonCreationPermissionLevel,
				customerPersonModificationPermissionLevel,
				customerPersonDeletionPermissionLevel,
				isActiveModificationPermissionLevel,
				isMainModificationPermissionLevel,
				secretaryCustomerPersonModificationPermissionLevel,
				customerPersonModificationPermissionLevel,
				customerPersonOtherPersonalDataViewingPermissionLevel,
				customerPersonInterestDataViewingPermissionLevel,
				customerPersonCareDataViewingPermissionLevel,
				customerPersonContactConsentDataViewingPermissionLevel,
				availableEmailSupportTypeList, customerPersonDataFieldDescriptionList);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves the list of field descriptors for customer person data
	 *
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security condition
	 * @return the list of field descriptors for customer person data
	 */
	private List<BCiFieldDescriptorOTO> resolveCustomerPersonDataFieldDescriptionList(
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerPersonDataFieldNameList(
				aCustomerPersonFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCustomerPersonDataFieldNameList(
				aCustomerPersonFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCustomerPersonDataFieldNameList(
				aCustomerPersonFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = customerTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	/**
	 * Resolves list of customer person data field names
	 *
	 * @param aCustomerPersonFieldList The list of customer person fields
	 * @param aOutputFields Indicates whether there are generated field names for output or input
	 * @return list of customer person data field names
	 */
	private List<String> resolveCustomerPersonDataFieldNameList(
			List<BCnCustomerPersonField> aCustomerPersonFieldList,
			boolean aOutputFields) {
		List<String> fieldNameList = new ArrayList<>();

		for (BCnCustomerPersonField customerField : aCustomerPersonFieldList) {
			String fieldName;

			if (BCnCustomerPersonField.SALUTATION.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.SALUTATION
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.SALUTATION_ID;
			}
			else if (BCnCustomerPersonField.FIRST_NAME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.FIRST_NAME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.FIRST_NAME;
			}
			else if (BCnCustomerPersonField.LAST_NAME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.LAST_NAME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.LAST_NAME;
			}
			else if (BCnCustomerPersonField.STREET.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.STREET
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.STREET;
			}
			else if (BCnCustomerPersonField.STREET_NUMBER.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.STREET_NUMBER
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.STREET_NUMBER;
			}
			else if (BCnCustomerPersonField.CITY.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.CITY
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.CITY;
			}
			else if (BCnCustomerPersonField.ZIP.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.ZIP
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.ZIP;
			}
			else if (BCnCustomerPersonField.BUSINESS_PHONE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.BUSINESS_PHONE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.BUSINESS_PHONE;
			}
			else if (BCnCustomerPersonField.EMAIL.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_INFO_OTO.EMAIL
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITO.EMAIL;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PERSON, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public boolean getIsCustomerPersonReferenced(BCcDataId aCustomerPersonId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		return customerPersonReferenced;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_PERSON, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerPersonDetailOTO getCustomerPersonDetailForNewCustomerPerson(BCcDataId aCustomerId, boolean aIsCustomerPersonSecretary) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = resolveCustomerPersonDetailForNewCustomerPerson(
				sessionUser,
				customerEO,
				customerPersonFieldSecurityCondition,
				false,
				aIsCustomerPersonSecretary);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves customer person detail for the new customer person
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security description
	 * @param aIsSecretary is secretary
	 * @return customer person detail
	 */
	private BCiCustomerPersonDetailOTO resolveCustomerPersonDetailForNewCustomerPerson(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition,
			boolean aIsWizard,
			boolean aIsSecretary) {

		BCcMarketEO marketEO;
		String ownerInfo;
		boolean isMain;
		if (aCustomerEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
			ownerInfo = null;
			isMain = true;
		}
		else {
			marketEO = aCustomerEO.getMarket();
			BCcCustomerPersonEO mainCustomerPersonEO = aCustomerEO.getMainCustomerPerson();
			isMain = mainCustomerPersonEO == null;

			ownerInfo = customerTOResolver.resolveOwnerInfo(aCustomerEO, false, true);
		}

		BCiConsentToPersonalDataProcessingOTO consentToPersonalDataProcessingOTO = customerTOHelper.fillConsentToPersonalDataProcessingOTO(
				new BCcgdConsentToPersonalDataProcessingOTO(),
				null);

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = resolveCustomerPersonInterestGroupList(marketEO, null);
		List<BCiUserKeyValueOTO> customerPersonResponsiblePersonList = resolveCustomerPersonResponsiblePersonList(marketEO, null);

		BCnPermissionLevel customerPersonCreationPermissionLevel =
				aIsWizard || aIsSecretary ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel isActiveModificationPermissionLevel = isMain ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isMainModificationPermissionLevel = isMain ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel secretaryCustomerPersonModificationPermissionLevel = aIsWizard || aIsSecretary
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;
		BCnPermissionLevel consentModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCnPermissionLevel customerPersonBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonInterestDataViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerPersonCareDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonContactConsentDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();

		List<BCiFieldDescriptorOTO> customerPersonDataFieldDescriptionList = resolveCustomerPersonDataFieldDescriptionList(
				aCustomerPersonFieldSecurityCondition);

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerTOHelper.fillCustomerPersonDetailOTOForNewCustomerPerson(
				new BCcgdCustomerPersonDetailOTO(),
				aCustomerEO,
				isMain,
				aIsWizard,
				consentToPersonalDataProcessingOTO,
				customerPersonInterestGroupList,
				ownerInfo,
				customerPersonResponsiblePersonList,
				customerPersonCreationPermissionLevel,
				customerPersonModificationPermissionLevel,
				customerPersonDeletionPermissionLevel,
				isActiveModificationPermissionLevel,
				isMainModificationPermissionLevel,
				secretaryCustomerPersonModificationPermissionLevel,
				consentModificationPermissionLevel,
				customerPersonBaseDataViewingPermissionLevel,
				customerPersonInterestDataViewingPermissionLevel,
				customerPersonCareDataViewingPermissionLevel,
				customerPersonContactConsentDataViewingPermissionLevel,
				availableEmailSupportTypeList,
				customerPersonDataFieldDescriptionList);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves the list of the customer person interest groups
	 *
	 * @param aMarketEO market
	 * @param aCustomerPersonEO Source data
	 * @return the list of the customer person interest groups
	 */
	private List<BCiCustomerPersonInterestGroupOTO> resolveCustomerPersonInterestGroupList(
			BCcMarketEO aMarketEO,
			BCcCustomerPersonEO aCustomerPersonEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerInterestEO> customerInterestList = customerDAO.getCustomerInterestList(
				aMarketEO.getMarketId(),
				BCnCustomerInterestType.CUSTOMER_PERSON,
				null);

		Collection<BCcCustomerPersonInterestEO> customerPersonInterestCollection;
		if (aCustomerPersonEO == null) {
			customerPersonInterestCollection = Collections.emptyList();
		}
		else {
			customerPersonInterestCollection = aCustomerPersonEO.getCustomerPersonInterestCollection();
		}
		Set<BCcCustomerInterestEO> usedCustomerInterestSet = new HashSet<>();
		for (BCcCustomerPersonInterestEO customerPersonInterestEO : customerPersonInterestCollection) {
			usedCustomerInterestSet.add(customerPersonInterestEO.getCustomerInterest());
		}

		BCcCustomerInterestGroupEO lastCustomerInterestGroupEO = null;
		List<BCiCustomerPersonInterestOTO> lastCustomerPersonInterestList = new ArrayList<>();

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = new ArrayList<>();
		for (BCcCustomerInterestEO customerInterestEO : customerInterestList) {
			BCcCustomerInterestGroupEO customerInterestGroupEO = customerInterestEO.getCustomerInterestGroup();
			if (!BCsObjectUtils.objectsEqual(lastCustomerInterestGroupEO, customerInterestGroupEO)) {
				if ((lastCustomerInterestGroupEO != null) && (!lastCustomerPersonInterestList.isEmpty())) {
					BCiCustomerPersonInterestGroupOTO customerPersonInterestGroupOTO = customerTOHelper.fillCustomerPersonInterestGroupOTO(
							new BCcgdCustomerPersonInterestGroupOTO(),
							lastCustomerInterestGroupEO,
							lastCustomerPersonInterestList);
					customerPersonInterestGroupList.add(customerPersonInterestGroupOTO);
				}
				lastCustomerInterestGroupEO = customerInterestGroupEO;
				lastCustomerPersonInterestList = new ArrayList<>();
			}

			boolean selected = usedCustomerInterestSet.contains(customerInterestEO);

			if (selected || customerInterestEO.isActive()) {
				BCiCustomerPersonInterestOTO customerPersonInterestOTO = customerTOHelper.fillCustomerPersonInterestOTO(
						new BCcgdCustomerPersonInterestOTO(),
						customerInterestEO,
						selected);
				lastCustomerPersonInterestList.add(customerPersonInterestOTO);
			}
		}

		if ((lastCustomerInterestGroupEO != null) && (!lastCustomerPersonInterestList.isEmpty())) {
			BCiCustomerPersonInterestGroupOTO customerPersonInterestGroupOTO = customerTOHelper.fillCustomerPersonInterestGroupOTO(
					new BCcgdCustomerPersonInterestGroupOTO(),
					lastCustomerInterestGroupEO,
					lastCustomerPersonInterestList);
			customerPersonInterestGroupList.add(customerPersonInterestGroupOTO);
		}

		return customerPersonInterestGroupList;
	}

	/**
	 * Resolves list of responsible persons for given customer person
	 *
	 * @param aMarketEO market
	 * @param aCustomerPersonEO the customer person EO
	 * @return list of responsible persons
	 */
	private List<BCiUserKeyValueOTO> resolveCustomerPersonResponsiblePersonList(
			BCcMarketEO aMarketEO,
			BCcCustomerPersonEO aCustomerPersonEO) {

		if (aCustomerPersonEO == null) {
			return Collections.emptyList();
		}

		List<BCiUserKeyValueOTO> responsiblePersonList = new ArrayList<>();

		Collection<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonCollection = aCustomerPersonEO.getCustomerPersonResponsiblePersonCollection();
		for (BCcCustomerPersonResponsiblePersonEO customerPersonResponsiblePersonEO : customerPersonResponsiblePersonCollection) {
			BCiUserKeyValueOTO customerPersonResponsiblePersonOTO = resolveCustomerPersonResponsiblePerson(
					aMarketEO,
					customerPersonResponsiblePersonEO.getUser());
			responsiblePersonList.add(customerPersonResponsiblePersonOTO);
		}

		return responsiblePersonList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_PERSON, paramName = "aNewCustomerPersonITO.customerId")
	public BCcDataId createCustomerPerson(BCiNewCustomerPersonITO aNewCustomerPersonITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerPersonITO.getCustomerId(), LockMode.PESSIMISTIC_WRITE);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		BCcDataId customerPersonId = createCustomerPerson(
				sessionUser,
				customerEO,
				aNewCustomerPersonITO,
				customerPersonFieldSecurityCondition);

		return customerPersonId;
	}

	/**
	 * Creates customer person
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aNewCustomerPersonITO Source data
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security condition
	 * @return Identifier of the new customer person
	 */
	private BCcDataId createCustomerPerson(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerPersonITO aNewCustomerPersonITO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCcSalutationEO salutationEO;
		BCcDataId salutationId = aNewCustomerPersonITO.getSalutationId();
		if (salutationId == null) {
			salutationEO = null;
		}
		else {
			salutationEO = systemDAO.getSalutation(salutationId);
		}

		BCcCustomerPersonEO secretaryCustomerPersonEO = aNewCustomerPersonITO.getSecretaryCustomerPersonId() != null
				? customerDAO.getCustomerPerson(aNewCustomerPersonITO.getSecretaryCustomerPersonId(), LockMode.NONE)
				: null;

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		Date birthday = normalizeBirthday(aSessionUser, aNewCustomerPersonITO.getBirthday());

		boolean isMain = Boolean.TRUE.equals(aNewCustomerPersonITO.getIsActive()) ? aNewCustomerPersonITO.getIsMain() : false;
		String email = StringUtils.isEmpty(aNewCustomerPersonITO.getEmail()) ? null : aNewCustomerPersonITO.getEmail();

		BCcCustomerPersonEO newCustomerPersonEO = new BCcCustomerPersonEO();
		newCustomerPersonEO.setCustomer(aCustomerEO);

		validateCustomerPersonData(aNewCustomerPersonITO, aCustomerPersonFieldSecurityCondition);

		validateEmail(
				email,
				null,
				aNewCustomerPersonITO.getNoEmailReason(),
				aNewCustomerPersonITO.getEmailSupportType());
		validateSecretaryCustomerPerson(newCustomerPersonEO, secretaryCustomerPersonEO, BCnPermissionLevel.ENABLED);

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				email,
				null,
				aNewCustomerPersonITO.getEmailSupportType(),
				null);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		/* Fill new customer person EO */

		newCustomerPersonEO.setSalutation(salutationEO);
		newCustomerPersonEO.setTitle(aNewCustomerPersonITO.getTitle());
		newCustomerPersonEO.setFirstName(aNewCustomerPersonITO.getFirstName());
		newCustomerPersonEO.setLastName(aNewCustomerPersonITO.getLastName());
		newCustomerPersonEO.setStreet(aNewCustomerPersonITO.getStreet());
		newCustomerPersonEO.setStreetNumber(aNewCustomerPersonITO.getStreetNumber());
		newCustomerPersonEO.setCity(aNewCustomerPersonITO.getCity());
		newCustomerPersonEO.setZip(aNewCustomerPersonITO.getZip());
		newCustomerPersonEO.setBusinessPhone(aNewCustomerPersonITO.getBusinessPhone());
		newCustomerPersonEO.setPrivatePhone(aNewCustomerPersonITO.getPrivatePhone());
		newCustomerPersonEO.setMobile(aNewCustomerPersonITO.getMobile());
		newCustomerPersonEO.setFax(aNewCustomerPersonITO.getFax());
		newCustomerPersonEO.setEmail(email);
		newCustomerPersonEO.setNoEmailReason(aNewCustomerPersonITO.getNoEmailReason());
		newCustomerPersonEO.setEmailSupportType(aNewCustomerPersonITO.getEmailSupportType());
		newCustomerPersonEO.setEmailChangedBy(userEO);
		newCustomerPersonEO.setEmailChangedAt(currentDate);
		newCustomerPersonEO.setBirthday(birthday);
		newCustomerPersonEO.setJobName(aNewCustomerPersonITO.getJobName());
		newCustomerPersonEO.setDriver(aNewCustomerPersonITO.getIsDriver());
		newCustomerPersonEO.setActive(aNewCustomerPersonITO.getIsActive());
		newCustomerPersonEO.setComment(aNewCustomerPersonITO.getComment());
		newCustomerPersonEO.setSecretaryCustomerPerson(secretaryCustomerPersonEO);

		BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO = createConsentToPersonalDataProcessingEO(
				aSessionUser,
				newCustomerPersonEO,
				aNewCustomerPersonITO);

		newCustomerPersonEO = customerDAO.insertCustomerPerson(newCustomerPersonEO, newConsentToPersonalDataProcessingEO, isMain);
		updateCustomerPersonInterests(newCustomerPersonEO, aNewCustomerPersonITO.getCustomerPersonInterestList());
		updateCustomerPersonResponsiblePersons(
				newCustomerPersonEO,
				aNewCustomerPersonITO.getCustomerPersonResponsiblePersonList());

		if (sendConfirmationEmail) {
			sendCustomerPersonEmailSupportTypeConfirmationEmail(aSessionUser, newCustomerPersonEO);
		}

		return newCustomerPersonEO.getCustomerPersonId();
	}

	private void validateSecretaryCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcCustomerPersonEO aSecretaryCustomerPersonEO,
			BCnPermissionLevel aSecretaryCustomerPersonModificationPermissionLevel) {

		validateValue(
				aSecretaryCustomerPersonEO,
				aCustomerPersonEO.getSecretaryCustomerPerson(),
				!BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.SECRETARY_CUSTOMER_PERSON_ID_NULLABLE,
				aSecretaryCustomerPersonModificationPermissionLevel,
				"secretary customer person");

		if (aSecretaryCustomerPersonEO == null) {
			return;
		}

		if (BCsObjectUtils.objectsEqual(aCustomerPersonEO, aSecretaryCustomerPersonEO)) {
			throw new IllegalArgumentException("Customer person can not be its own secretary!");
		}

		if (aSecretaryCustomerPersonEO.getSecretaryCustomerPerson() != null) {
			throw new IllegalArgumentException("Secretary can not have secretary!");
		}

		if (!BCsObjectUtils.objectsEqual(aCustomerPersonEO.getCustomer(), aSecretaryCustomerPersonEO.getCustomer())) {
			throw new IllegalArgumentException("Both persons must belong to the same customer!");
		}

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PERSON, paramName = "aChangedCustomerPersonITO.customerPersonId")
	@EntityLock(entityClass = BCcCustomerPersonEO.class, idParamName = "aChangedCustomerPersonITO.customerPersonId")
	public BCiMessageOTO modifyCustomerPerson(BCiChangedCustomerPersonITO aChangedCustomerPersonITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerPersonId = aChangedCustomerPersonITO.getCustomerPersonId();
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(customerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				!customerEO.getCustomerProtocolStatisticsCollection().isEmpty());

		modifyCustomerPerson(sessionUser, customerPersonEO, aChangedCustomerPersonITO, customerPersonFieldSecurityCondition);

		BCiMessageOTO messageOTO = resolveMainContactPersonMissingMessage(customerEO, false);
		return messageOTO;
	}

	/**
	 * Modifies the customer person
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonEO The customer person EO
	 * @param aChangedCustomerPersonITO Changed data
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security condition
	 */
	private void modifyCustomerPerson(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiChangedCustomerPersonITO aChangedCustomerPersonITO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalutationEO salutationEO;
		BCcDataId salutationId = aChangedCustomerPersonITO.getSalutationId();
		if (salutationId == null) {
			salutationEO = null;
		}
		else {
			salutationEO = systemDAO.getSalutation(salutationId);

		}

		BCcCustomerPersonEO secretaryCustomerPersonEO = aChangedCustomerPersonITO.getSecretaryCustomerPersonId() != null
				? customerDAO.getCustomerPerson(aChangedCustomerPersonITO.getSecretaryCustomerPersonId(), LockMode.NONE)
				: null;

		Date birthday = normalizeBirthday(aSessionUser, aChangedCustomerPersonITO.getBirthday());

		boolean isMain = Boolean.TRUE.equals(aChangedCustomerPersonITO.getIsActive()) ? aChangedCustomerPersonITO.getIsMain() : false;
		String email = StringUtils.isEmpty(aChangedCustomerPersonITO.getEmail()) ? null : aChangedCustomerPersonITO.getEmail();

		validateCustomerPersonData(aChangedCustomerPersonITO, aCustomerPersonFieldSecurityCondition);

		validateEmail(
				email,
				aCustomerPersonEO.getEmail(),
				aChangedCustomerPersonITO.getNoEmailReason(),
				aChangedCustomerPersonITO.getEmailSupportType());

		BCnPermissionLevel secretaryCustomerPersonModificationPermissionLevel = customerSecurityResolver.resolveSecretaryCustomerPersonModificationPermissionLevel(
				aSessionUser,
				aCustomerPersonEO.getCustomerPersonId());
		validateSecretaryCustomerPerson(aCustomerPersonEO, secretaryCustomerPersonEO, secretaryCustomerPersonModificationPermissionLevel);

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				email,
				aCustomerPersonEO.getEmail(),
				aChangedCustomerPersonITO.getEmailSupportType(),
				aCustomerPersonEO.getEmailSupportType());


		/* Fill customer person EO */
		boolean customerPersonEmailDataChanged = updateValue(email, aCustomerPersonEO.getEmail(), aCustomerPersonEO::setEmail, false);
		customerPersonEmailDataChanged = updateValue(
				aChangedCustomerPersonITO.getNoEmailReason(),
				aCustomerPersonEO.getNoEmailReason(),
				aCustomerPersonEO::setNoEmailReason,
				customerPersonEmailDataChanged);
		customerPersonEmailDataChanged = updateValue(
				aChangedCustomerPersonITO.getEmailSupportType(),
				aCustomerPersonEO.getEmailSupportType(),
				aCustomerPersonEO::setEmailSupportType,
				customerPersonEmailDataChanged);

		aCustomerPersonEO.setSalutation(salutationEO);
		aCustomerPersonEO.setTitle(aChangedCustomerPersonITO.getTitle());
		aCustomerPersonEO.setFirstName(aChangedCustomerPersonITO.getFirstName());
		aCustomerPersonEO.setLastName(aChangedCustomerPersonITO.getLastName());
		aCustomerPersonEO.setStreet(aChangedCustomerPersonITO.getStreet());
		aCustomerPersonEO.setStreetNumber(aChangedCustomerPersonITO.getStreetNumber());
		aCustomerPersonEO.setCity(aChangedCustomerPersonITO.getCity());
		aCustomerPersonEO.setZip(aChangedCustomerPersonITO.getZip());
		aCustomerPersonEO.setBusinessPhone(aChangedCustomerPersonITO.getBusinessPhone());
		aCustomerPersonEO.setPrivatePhone(aChangedCustomerPersonITO.getPrivatePhone());
		aCustomerPersonEO.setMobile(aChangedCustomerPersonITO.getMobile());
		aCustomerPersonEO.setFax(aChangedCustomerPersonITO.getFax());
		aCustomerPersonEO.setBirthday(birthday);
		aCustomerPersonEO.setJobName(aChangedCustomerPersonITO.getJobName());
		aCustomerPersonEO.setDriver(aChangedCustomerPersonITO.getIsDriver());
		aCustomerPersonEO.setActive(aChangedCustomerPersonITO.getIsActive());
		aCustomerPersonEO.setComment(aChangedCustomerPersonITO.getComment());
		aCustomerPersonEO.setSecretaryCustomerPerson(secretaryCustomerPersonEO);
		aCustomerPersonEO.setChangeTimestamp(aChangedCustomerPersonITO.getChangeTimestamp());

		if (customerPersonEmailDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aCustomerPersonEO.setEmailChangedBy(userEO);
			aCustomerPersonEO.setEmailChangedAt(currentDate);
		}

		BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO = createConsentToPersonalDataProcessingEO(
				aSessionUser,
				aCustomerPersonEO,
				aChangedCustomerPersonITO);

		customerDAO.updateCustomerPerson(aCustomerPersonEO, newConsentToPersonalDataProcessingEO, isMain);
		updateCustomerPersonInterests(aCustomerPersonEO, aChangedCustomerPersonITO.getCustomerPersonInterestList());
		updateCustomerPersonResponsiblePersons(
				aCustomerPersonEO,
				aChangedCustomerPersonITO.getCustomerPersonResponsiblePersonList());

		if (sendConfirmationEmail) {
			sendCustomerPersonEmailSupportTypeConfirmationEmail(aSessionUser, aCustomerPersonEO);
		}
	}

	/**
	 * Validates the customer person data
	 *
	 * @param aCustomerPersonITO Customer person data
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security condition
	 */
	private void validateCustomerPersonData(
			BCiCustomerPersonITO aCustomerPersonITO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCustomerPersonDataFieldNameList(
				aCustomerPersonFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aCustomerPersonITO, mandatoryFieldNameList);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PERSON, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPersonEO.class, idParamName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public void modifyCustomerPersonEmailSupportType(
			BCcDataId aCustomerPersonId,
			String aEmail,
			BCnEmailSupportType aEmailSupportType,
			Long aLinkCreateTimeMillis) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.PESSIMISTIC_WRITE);

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcCustomerPersonOptInEmailEO customerPersonOptInEmailEO = customerPersonEO.getCustomerPersonOptInEmailCollection().stream()
				.findFirst()
				.orElse(null);

		if (customerPersonOptInEmailEO == null) {
			throw new IllegalArgumentException("No CustomerPersonOptInEmail entry exists for this customer person! ["
					+ customerPersonEO.getCustomerPersonId() + "]");
		}

		Long optInMillis = customerPersonOptInEmailEO.getSentAt().getTime();
		if (!optInMillis.equals(aLinkCreateTimeMillis)) {
			throw new BCxInvalidDataException("The link creation time does not match the time of the CustomerOptIn entry!");
		}

		/* HPTASK simon.kohout 19.08.2020 15:01 I guess there would be nice to have configuration for the whole market */
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(
				customerPersonEO.getCustomer().getMarketId(),
				sessionUser.getCurrentMandantId());
		BCsEmailSupportUtils.validateOptInEmailTimeSpan(
				customerPersonOptInEmailEO.getSentAt(),
				systemConfigurationEO.getOptInEmailResponseInDays(),
				true);

		validateEmailSupportType(
				aEmail,
				customerPersonEO.getEmail(),
				customerPersonOptInEmailEO.getEmail(),
				aEmailSupportType,
				customerPersonEO.getEmailSupportType(),
				customerPersonOptInEmailEO.getEmailSupportType());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		customerPersonOptInEmailEO.setEmailSupportType(aEmailSupportType);
		customerPersonOptInEmailEO.setResponseReceivedAt(currentDate);
		customerPersonOptInEmailEO.setCanceledAt(null);

		customerPersonEO.setEmailSupportType(aEmailSupportType);
		customerPersonEO.setEmailChangedBy(userEO);
		customerPersonEO.setEmailChangedAt(currentDate);
	}

	/**
	 * Sends email support type confirmation email for the customer person after current transaction
	 * commits
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonEO Customer person EO
	 */
	private void sendCustomerPersonEmailSupportTypeConfirmationEmail(
			final BCiSessionUser aSessionUser,
			final BCcCustomerPersonEO aCustomerPersonEO) {

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {

				try {
					final BCiEmailSupportEmailDataOTO emailDataOTO = customerTOHelper.fillEmailSupportEmailDataOTO(
							new BCcgdEmailSupportEmailDataOTO(),
							aCustomerPersonEO,
							aSessionUser,
							null);

					concurrencyAdvisor.executeAdvisedWrapped(new BCiCommonAdvisedCommand<Void>() {

						@Override
						public String getDescription() {
							return "Email sending";
						}

						@Override
						public Void execute() {
							customerPersonEmailSupportMailService.sendEmail(() -> emailDataOTO);

							return null;
						}
					});

				}
				catch (Throwable ex) {
					getLog().error(
							"Sending of the opt-in email has failed for the customer person [" + aCustomerPersonEO.getCustomerPersonId() + "]!",
							ex);
				}

			}
		});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String getCustomerPersonOptInEmailBody(BCcDataId aCustomerPersonOptInEmailId) {

		final BCiSessionUser sessionUser = getSessionUser();

		final BCcCustomerPersonOptInEmailEO customerPersonOptInEmailEO = getDaoManager().getCustomerDAO().getCustomerPersonOptInEmail(
				aCustomerPersonOptInEmailId,
				LockMode.NONE);

		final BCiEmailSupportEmailDataOTO emailDataOTO = customerTOHelper.fillEmailSupportEmailDataOTO(
				new BCcgdEmailSupportEmailDataOTO(),
				customerPersonOptInEmailEO,
				sessionUser);

		String mailBody = customerPersonEmailSupportMailService.getMailBody(() -> emailDataOTO);

		return mailBody;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_PERSON, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPersonEO.class, idParamName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public BCiMessageOTO deleteCustomerPerson(BCcDataId aCustomerPersonId, boolean aOnlyDeactivate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		if (aOnlyDeactivate) {
			customerPersonEO.setActive(false);

			customerDAO.updateCustomerPerson(customerPersonEO, null, false);

			/* HPTASK roman.kunovsky 24.09.2018 12:31 Add the message - the customer person has been deactivated */
		}
		else {
			if (customerPersonReferenced) {
				throw new IllegalStateException("The customer person [" + aCustomerPersonId
						+ "] can't be deleted. There are references to the customer person!");
			}
			customerDAO.deleteCustomerPerson(customerPersonEO);
		}

		BCiMessageOTO messageOTO = resolveMainContactPersonMissingMessage(customerEO, !aOnlyDeactivate);
		return messageOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PERSON, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerPersonEO.class, idParamName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public BCiCustomerPersonInvalidationOTO invalidateCustomerPerson(BCcDataId aCustomerPersonId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		boolean isDeleted;

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		if (customerPersonReferenced) {

			boolean customerPersonEmailDataChanged = (customerPersonEO.getEmail() != null)
					|| (BCnNoEmailReason.NO_EMAIL_EXISTS.equals(customerPersonEO.getNoEmailReason()))
					|| (customerPersonEO.getEmailSupportType() != null);

			customerPersonEO.setSalutation(null);
			customerPersonEO.setTitle(null);
			customerPersonEO.setFirstName("Unbekannt");
			customerPersonEO.setLastName("Unbekannt");
			customerPersonEO.setStreet(null);
			customerPersonEO.setStreetNumber(null);
			customerPersonEO.setCity(null);
			customerPersonEO.setZip(null);
			customerPersonEO.setBusinessPhone(null);
			customerPersonEO.setPrivatePhone(null);
			customerPersonEO.setMobile(null);
			customerPersonEO.setFax(null);
			customerPersonEO.setEmail(null);
			customerPersonEO.setNoEmailReason(BCnNoEmailReason.NO_EMAIL_EXISTS);
			customerPersonEO.setEmailSupportType(null);
			customerPersonEO.setBirthday(null);
			customerPersonEO.setJobName(null);
			customerPersonEO.setDriver(false);
			customerPersonEO.setActive(false);
			customerPersonEO.setComment(null);

			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (customerPersonEmailDataChanged) {
				customerPersonEO.setEmailChangedBy(userEO);
				customerPersonEO.setEmailChangedAt(currentDate);
			}

			BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO = new BCcConsentToPersonalDataProcessingEO();
			newConsentToPersonalDataProcessingEO.setCustomerPerson(customerPersonEO);
			newConsentToPersonalDataProcessingEO.setConsentGiven(false);
			newConsentToPersonalDataProcessingEO.setConsentChangedBy(userEO);
			newConsentToPersonalDataProcessingEO.setConsentChangedAt(currentDate);
			newConsentToPersonalDataProcessingEO.setPhoneNotAllowed(false);
			newConsentToPersonalDataProcessingEO.setMobileNotAllowed(false);
			newConsentToPersonalDataProcessingEO.setEmailNotAllowed(false);
			newConsentToPersonalDataProcessingEO.setPostNotAllowed(false);
			newConsentToPersonalDataProcessingEO.setUndeliverableAddress(false);
			newConsentToPersonalDataProcessingEO.setMarketResearchNotAllowed(false);
			newConsentToPersonalDataProcessingEO.setIncorrectAddress(false);
			newConsentToPersonalDataProcessingEO.setCustomerPersonDeceased(false);

			customerDAO.updateCustomerPerson(customerPersonEO, newConsentToPersonalDataProcessingEO, false);

			isDeleted = false;
		}
		else {
			customerDAO.deleteCustomerPerson(customerPersonEO);
			isDeleted = true;
		}

		BCiMessageOTO messageOTO = resolveMainContactPersonMissingMessage(customerEO, isDeleted);

		BCiCustomerPersonInvalidationOTO customerPersonInvalidationOTO = customerTOHelper.fillCustomerPersonInvalidationOTO(
				new BCcgdCustomerPersonInvalidationOTO(),
				isDeleted,
				messageOTO);

		return customerPersonInvalidationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiUserKeyValueOTO> findCustomerPersonResponsiblePersons(
			BCcDataId aCustomerId,
			String aSearchPattern,
			BCcDataId... aExcludedResponsiblePersonIds) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);

		List<BCcUserEO> userList = systemDAO.getUserList(
				marketEO.getMarketId(),
				null,
				null,
				null,
				CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLE_LIST,
				true,
				null,
				null,
				null,
				null,
				null,
				aExcludedResponsiblePersonIds,
				aSearchPattern);

		List<BCiUserKeyValueOTO> responsiblePersonList = new ArrayList<>();

		for (BCcUserEO userEO : userList) {
			BCiUserKeyValueOTO customerPersonResponsiblePersonOTO = resolveCustomerPersonResponsiblePerson(marketEO, userEO);
			responsiblePersonList.add(customerPersonResponsiblePersonOTO);
		}

		return responsiblePersonList;
	}

	private BCiMessageOTO resolveMainContactPersonMissingMessage(BCcCustomerEO aCustomerEO, boolean aIsDeletion) {

		BCigdMessageOTO messageOTO = null;
		String msg = null;

		// If there is no main CP, we want the user to know -> we send him a message OTO
		if (aCustomerEO.getMainCustomerPerson() == null) {

			boolean noOther = aCustomerEO.getCustomerPersonCollection().size() < (aIsDeletion ? 1 : 2);

			if (aIsDeletion) {
				if (noOther) {
					msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_PERSON_MSG_MAINPERSONDELETIONNONELEFT);
				}
				else {
					msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_PERSON_MSG_MAINPERSONDELETION);
				}
			}
			else {
				if (noOther) {
					msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_PERSON_MSG_MAINPERSONDEACTIVATIONNONELEFT);
				}
				else {
					msg = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_PERSON_MSG_MAINPERSONDEACTIVATION);
				}
			}
		}

		if (StringUtils.isNotEmpty(msg)) {
			messageOTO = customerTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, msg);
		}

		return messageOTO;
	}

	/**
	 * Normalizes birthday date
	 *
	 * @param aSessionUser Session user
	 * @param aBirthday Birthday
	 * @return Normalized birthday date
	 */
	private Date normalizeBirthday(BCiSessionUser aSessionUser, Date aBirthday) {
		if (aBirthday == null) {
			return null;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(aBirthday);
		BCsDateTimeUtils.clearCalendarTimeFields(calendar);

		return calendar.getTime();
	}

	/**
	 * Creates new consent to personal data processing EO
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonEO Related customer person EO
	 * @return new consent to personal data processing EO
	 */
	private BCcConsentToPersonalDataProcessingEO createConsentToPersonalDataProcessingEO(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiCustomerPersonITO aCustomerPersonITO) {

		BCiConsentToPersonalDataProcessingITO consentToPersonalDataProcessingITO = aCustomerPersonITO.getConsentToPersonalDataProcessing();
		BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();

		if (lastConsentToPersonalDataProcessingEO != null) {
			boolean same = Boolean.TRUE.equals(lastConsentToPersonalDataProcessingEO.getConsentGiven());
			same = same && BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isPhoneNotAllowed(),
					consentToPersonalDataProcessingITO.getIsPhoneNotAllowed());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isMobileNotAllowed(),
					consentToPersonalDataProcessingITO.getIsMobileNotAllowed());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isEmailNotAllowed(),
					consentToPersonalDataProcessingITO.getIsEmailNotAllowed());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isPostNotAllowed(),
					consentToPersonalDataProcessingITO.getIsPostNotAllowed());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isUndeliverableAddress(),
					consentToPersonalDataProcessingITO.getIsUndeliverableAddress());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isMarketResearchNotAllowed(),
					consentToPersonalDataProcessingITO.getIsMarketResearchNotAllowed());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isIncorrectAddress(),
					consentToPersonalDataProcessingITO.getIsIncorrectAddress());
			same = same
					&& BCsObjectUtils.objectsEqual(
					lastConsentToPersonalDataProcessingEO.isCustomerPersonDeceased(),
					consentToPersonalDataProcessingITO.getIsCustomerPersonDeceased());

			if (same) {
				return null;
			}
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO = new BCcConsentToPersonalDataProcessingEO();
		newConsentToPersonalDataProcessingEO.setCustomerPerson(aCustomerPersonEO);
		newConsentToPersonalDataProcessingEO.setConsentGiven(true);
		newConsentToPersonalDataProcessingEO.setConsentChangedBy(userEO);
		newConsentToPersonalDataProcessingEO.setConsentChangedAt(BCsDateTimeUtils.createCurrentDate());
		newConsentToPersonalDataProcessingEO.setPhoneNotAllowed(consentToPersonalDataProcessingITO.getIsPhoneNotAllowed());
		newConsentToPersonalDataProcessingEO.setMobileNotAllowed(consentToPersonalDataProcessingITO.getIsMobileNotAllowed());
		newConsentToPersonalDataProcessingEO.setEmailNotAllowed(consentToPersonalDataProcessingITO.getIsEmailNotAllowed());
		newConsentToPersonalDataProcessingEO.setPostNotAllowed(consentToPersonalDataProcessingITO.getIsPostNotAllowed());
		newConsentToPersonalDataProcessingEO.setUndeliverableAddress(consentToPersonalDataProcessingITO.getIsUndeliverableAddress());
		newConsentToPersonalDataProcessingEO.setMarketResearchNotAllowed(consentToPersonalDataProcessingITO.getIsMarketResearchNotAllowed());
		newConsentToPersonalDataProcessingEO.setIncorrectAddress(consentToPersonalDataProcessingITO.getIsIncorrectAddress());
		newConsentToPersonalDataProcessingEO.setCustomerPersonDeceased(consentToPersonalDataProcessingITO.getIsCustomerPersonDeceased());

		return newConsentToPersonalDataProcessingEO;
	}

	/**
	 * Updates customer person interests
	 *
	 * @param aCustomerPersonEO Customer person EO
	 * @param aCustomerPersonInterestList List of customer person interests
	 */
	private void updateCustomerPersonInterests(BCcCustomerPersonEO aCustomerPersonEO, List<BCcDataId> aCustomerPersonInterestList) {
		if (aCustomerPersonInterestList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Set<BCcDataId> customerInterestIdSet = new HashSet<>(aCustomerPersonInterestList);

		Collection<BCcCustomerPersonInterestEO> customerPersonInterestCollection = aCustomerPersonEO.getCustomerPersonInterestCollection();

		List<BCcCustomerPersonInterestEO> customerPersonInterestList = new ArrayList<>(
				customerPersonInterestCollection);
		for (BCcCustomerPersonInterestEO customerPersonInterestEO : customerPersonInterestList) {
			BCcDataId customerInterestId = customerPersonInterestEO.getCustomerInterestId();
			if (!customerInterestIdSet.remove(customerInterestId)) {
				customerDAO.deleteCustomerPersonInterest(customerPersonInterestEO);
			}
		}

		BCcCustomerEO customerEO = aCustomerPersonEO.getCustomer();
		List<BCcCustomerInterestEO> availableCustomerInterestList = customerDAO.getCustomerInterestList(
				customerEO.getMarketId(),
				BCnCustomerInterestType.CUSTOMER_PERSON,
				null);

		for (BCcDataId customerInterestId : customerInterestIdSet) {
			BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(customerInterestId, LockMode.NONE);

			if (!availableCustomerInterestList.contains(customerInterestEO)) {
				throw new BCxInvalidDataException("Invalid customer interest [" + customerInterestId + "]!");
			}

			BCcCustomerPersonInterestEO newCustomerPersonInterestEO = new BCcCustomerPersonInterestEO();
			newCustomerPersonInterestEO.setCustomerPerson(aCustomerPersonEO);
			newCustomerPersonInterestEO.setCustomerInterest(customerInterestEO);

			customerDAO.insertCustomerPersonInterest(newCustomerPersonInterestEO);
		}
	}

	/**
	 * Resolves customer person responsible person
	 *
	 * @param aMarketEO the session user
	 * @param aUserEO the user EO
	 * @return the customer person responsible person
	 */
	private BCiUserKeyValueOTO resolveCustomerPersonResponsiblePerson(BCcMarketEO aMarketEO, BCcUserEO aUserEO) {

		BCnUserRole currentUserRole = systemTOResolver.resolveUserRole(
				aMarketEO.getMarketId(),
				null,
				aUserEO);

		BCiUserKeyValueOTO customerPersonResponsiblePersonOTO = systemTOHelper.fillUserKeyValueOTO(
				new BCcgdUserKeyValueOTO(),
				aUserEO,
				currentUserRole,
				true);
		return customerPersonResponsiblePersonOTO;
	}

	/**
	 * Updates customer person responsible persons
	 *
	 * @param aCustomerPersonEO Customer person EO
	 * @param aCustomerPersonResponsiblePersonList List of customer person responsible persons
	 */
	private void updateCustomerPersonResponsiblePersons(
			BCcCustomerPersonEO aCustomerPersonEO,
			List<BCcDataId> aCustomerPersonResponsiblePersonList) {
		if (aCustomerPersonResponsiblePersonList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Set<BCcDataId> responsiblePersonIdSet = new HashSet<>(aCustomerPersonResponsiblePersonList);

		Collection<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonCollection = aCustomerPersonEO.getCustomerPersonResponsiblePersonCollection();

		List<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonList = new ArrayList<>(
				customerPersonResponsiblePersonCollection);
		for (BCcCustomerPersonResponsiblePersonEO customerPersonResponsiblePersonEO : customerPersonResponsiblePersonList) {
			BCcDataId responsiblePersonId = customerPersonResponsiblePersonEO.getUserId();
			if (!responsiblePersonIdSet.remove(responsiblePersonId)) {
				customerDAO.deleteCustomerPersonResponsiblePerson(customerPersonResponsiblePersonEO);
			}
		}

		for (BCcDataId responsiblePersonId : responsiblePersonIdSet) {
			BCcUserEO userEO = systemDAO.getUser(responsiblePersonId, LockMode.NONE);

			validateCustomerPersonResponsiblePerson(aCustomerPersonEO.getCustomer(), userEO);

			BCcCustomerPersonResponsiblePersonEO newCustomerPersonResponsiblePersonEO = new BCcCustomerPersonResponsiblePersonEO();
			newCustomerPersonResponsiblePersonEO.setCustomerPerson(aCustomerPersonEO);
			newCustomerPersonResponsiblePersonEO.setUser(userEO);

			customerDAO.insertCustomerPersonResponsiblePerson(newCustomerPersonResponsiblePersonEO);
		}
	}

	/**
	 * Validates the customer person responsible person
	 *
	 * @param aCustomerEO the session user
	 * @param aUserEO the user
	 */
	private void validateCustomerPersonResponsiblePerson(BCcCustomerEO aCustomerEO, BCcUserEO aUserEO) {

		boolean userRoleExists = systemTOResolver.resolveUserRoleExists(
				aCustomerEO.getMarketId(),
				aUserEO,
				CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLE_LIST);
		if (!userRoleExists) {
			throw new BCxInvalidDataException("The user [" + aUserEO.getUserId() + "] can't be selected because of unsupported user role!");
		}
	}

	/* Customer document */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_DOCUMENT_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerDocumentBrowseViewOTO getCustomerDocumentBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerDocumentSecurityCondition customerDocumentSecurityCondition = customerSecurityResolver.resolveCustomerDocumentSecurityCondition(
				sessionUser,
				false);

		List<BCiCustomerDocumentItemOTO> customerDocumentItemList = customerDAO.getCustomerDocumentItemList(
				aCustomerId,
				customerDocumentSecurityCondition.getIsInternal(),
				aDataFilter);
		Long customerDocumentItemCount = customerDAO.getCustomerDocumentItemCount(
				aCustomerId,
				customerDocumentSecurityCondition.getIsInternal(),
				aDataFilter);

		BCnPermissionLevel customerDocumentCreationPermissionLevel = customerSecurityResolver.resolveCustomerDocumentCreationPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerDocumentListExportPermissionLevel = customerSecurityResolver.resolveCustomerDocumentListExportPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerDocumentBrowseViewOTO customerDocumentBrowseViewOTO = customerTOHelper.fillCustomerDocumentBrowseViewOTO(
				new BCcgdCustomerDocumentBrowseViewOTO(),
				customerDocumentItemList,
				customerDocumentItemCount,
				customerDocumentCreationPermissionLevel,
				customerDocumentListExportPermissionLevel
		);
		return customerDocumentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_DOCUMENT_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerDocumentGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerDocumentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCnPermissionLevel customerDocumentInternalityColumnDisplayPermissionLevel = customerSecurityResolver.resolveCustomerDocumentInternalityColumnDisplayPermissionLevel(
				getSessionUser(),
				aCustomerId);

		if (!BCnPermissionLevel.ENABLED.equals(customerDocumentInternalityColumnDisplayPermissionLevel)) {
			Set<String> excludedFieldNameSet = Stream.of(BCcgTOMetadata.CUSTOMER_CUSTOMER_DOCUMENT_ITEM_OTO.IS_INTERNAL).collect(Collectors.toSet());
			modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, null);
		}

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_DOCUMENT_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerDocumentBrowseExportAsyncProcess(final BCcDataId aCustomerId, final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerDocumentBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerDocumentBrowseExport(
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> {

					BCiCustomerDocumentSecurityCondition customerDocumentSecurityCondition = customerSecurityResolver.resolveCustomerDocumentSecurityCondition(
							sessionUser,
							false);

					return customerDAO.getCustomerDocumentItemList(
							aCustomerId,
							customerDocumentSecurityCondition.getIsInternal(),
							aFilter1);
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_DOCUMENT, paramName = CUSTOMER_DOCUMENT_ID_PARAM_NAME)
	public BCiCustomerDocumentDetailOTO getCustomerDocumentDetail(BCcDataId aCustomerDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerDocumentEO customerDocumentEO = customerDAO.getCustomerDocument(aCustomerDocumentId, LockMode.NONE);

		BCnPermissionLevel customerDocumentModificationPermissionLevel = customerSecurityResolver.resolveCustomerDocumentModificationPermissionLevel(
				sessionUser,
				aCustomerDocumentId);
		BCnPermissionLevel customerDocumentDeletionPermissionLevel = customerSecurityResolver.resolveCustomerDocumentDeletionPermissionLevel(
				sessionUser,
				aCustomerDocumentId);
		BCnPermissionLevel customerDocumentInternalityModificationPermissionLevel = customerSecurityResolver.resolveCustomerDocumentInternalityModificationPermissionLevel(
				sessionUser,
				aCustomerDocumentId);

		BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = customerTOHelper.fillCustomerDocumentDetailOTO(
				new BCcgdCustomerDocumentDetailOTO(),
				customerDocumentEO,
				customerDocumentModificationPermissionLevel,
				customerDocumentDeletionPermissionLevel,
				customerDocumentInternalityModificationPermissionLevel);
		return customerDocumentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_DOCUMENT, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerDocumentDetailOTO getCustomerDocumentDetailForNewCustomerDocument(BCcDataId aCustomerId) {

		BCnPermissionLevel customerDocumentModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerDocumentDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerDocumentInternalityModificationPermissionLevel = customerSecurityResolver.resolveCustomerDocumentInternalityModificationPermissionLevel(
				getSessionUser(),
				null);

		BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = customerTOHelper.fillCustomerDocumentDetailOTOForNewCustomerDocument(
				new BCcgdCustomerDocumentDetailOTO(),
				customerDocumentModificationPermissionLevel,
				customerDocumentDeletionPermissionLevel,
				customerDocumentInternalityModificationPermissionLevel);
		return customerDocumentDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_DOCUMENT, paramName = "aNewCustomerDocumentITO.dataId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aNewCustomerDocumentITO.dataId")
	public BCcDataId createCustomerDocument(BCiNewCustomerDocumentITO aNewCustomerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerDocumentITO.getDataId(), LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO;
		if (aNewCustomerDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aNewCustomerDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		Collection<BCcCustomerDocumentEO> customerDocumentCollection = customerEO.getCustomerDocumentCollection();
		int lastSortOrder = 0;
		for (BCcCustomerDocumentEO customerDocumentEO : customerDocumentCollection) {
			if (lastSortOrder < customerDocumentEO.getSortOrder()) {
				lastSortOrder = customerDocumentEO.getSortOrder();
			}
		}

		BCcCustomerDocumentEO newCustomerDocumentEO = new BCcCustomerDocumentEO();
		newCustomerDocumentEO.setCustomer(customerEO);
		newCustomerDocumentEO.setKeyword(aNewCustomerDocumentITO.getKeyword());
		newCustomerDocumentEO.setDescription(aNewCustomerDocumentITO.getDescription());
		newCustomerDocumentEO.setDocument(documentEO);
		newCustomerDocumentEO.setInternal(aNewCustomerDocumentITO.getIsInternal());
		newCustomerDocumentEO.setSortOrder(lastSortOrder + 1);

		newCustomerDocumentEO = customerDAO.insertCustomerDocument(newCustomerDocumentEO);
		return newCustomerDocumentEO.getCustomerDocumentId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_DOCUMENT, paramName = "aChangedCustomerDocumentITO.dataDocumentId")
	@EntityLock(entityClass = BCcCustomerDocumentEO.class, idParamName = "aChangedCustomerDocumentITO.dataDocumentId")
	public void modifyCustomerDocument(BCiChangedCustomerDocumentITO aChangedCustomerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcCustomerDocumentEO customerDocumentEO = customerDAO.getCustomerDocument(
				aChangedCustomerDocumentITO.getDataDocumentId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO;
		if (aChangedCustomerDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aChangedCustomerDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		customerDocumentEO.setKeyword(aChangedCustomerDocumentITO.getKeyword());
		customerDocumentEO.setDescription(aChangedCustomerDocumentITO.getDescription());
		customerDocumentEO.setDocument(documentEO);
		customerDocumentEO.setInternal(aChangedCustomerDocumentITO.getIsInternal());
		customerDocumentEO.setChangeTimestamp(aChangedCustomerDocumentITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_DOCUMENT, paramName = CUSTOMER_DOCUMENT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerDocumentEO.class, idParamName = CUSTOMER_DOCUMENT_ID_PARAM_NAME)
	public void deleteCustomerDocument(BCcDataId aCustomerDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerDocumentEO customerDocumentEO = customerDAO.getCustomerDocument(aCustomerDocumentId, LockMode.PESSIMISTIC_WRITE);

		customerDAO.deleteCustomerDocument(customerDocumentEO);
	}

	/* Customer RRDI number relation */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_RRDI_NUMBER_RELATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerRrdiNumberRelationBrowseViewOTO getCustomerRrdiNumberRelationBrowseView(
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiGeneralMarketMandantSecurityCondition customerRrdiNumberRelationSecurityCondition =
				customerSecurityResolver.resolveCustomerRrdiNumberRelationSecurityCondition(sessionUser, false);

		BCiMarketMandantCondition marketMandantCondition = customerRrdiNumberRelationSecurityCondition.getMarketMandantCondition();

		List<BCiCustomerRrdiNumberRelationItemOTO> customerRrdiNumberRelationItemList = customerDAO.getCustomerRrdiNumberRelationItemList(
				marketMandantCondition, aCustomerId, aDataFilter);
		Long customerRrdiNumberRelationCount = customerDAO.getCustomerRrdiNumberRelationItemCount(
				marketMandantCondition, aCustomerId, aDataFilter);

		BCnPermissionLevel customerRrdiNumberRelationCreationPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberRelationCreationPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerRrdiNumberRelationListExportPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberRelationListExportPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerRrdiNumberRelationBrowseViewOTO customerRrdiNumberRelationBrowseViewOTO = customerTOHelper.fillCustomerRrdiNumberRelationBrowseViewOTO(
				new BCcgdCustomerRrdiNumberRelationBrowseViewOTO(),
				customerRrdiNumberRelationItemList,
				customerRrdiNumberRelationCount,
				customerRrdiNumberRelationCreationPermissionLevel,
				customerRrdiNumberRelationListExportPermissionLevel);

		return customerRrdiNumberRelationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_RRDI_NUMBER_RELATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerRrdiNumberRelationGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerRrdiNumberRelationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		Set<String> hiddenFieldNameSet = createCustomerRrdiNumberRelationGridHiddenFieldNameSet();
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);
		return aGridConfigurationOTO;
	}

	private Set<String> createCustomerRrdiNumberRelationGridHiddenFieldNameSet() {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COMPANY_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_SINCE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_VALID_UNTIL,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.NEW_CARS_ACTIVITIES_TERMINATED_AT,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LOCATION,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_CODE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.COUNTRY_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.PROVINCE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.LANGUAGE_CODE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.CONTACT_PERSON_NAME,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.FAX,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.SIREN_CODE,
						BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.TAX_CODE)
				.collect(Collectors.toSet());

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_RRDI_NUMBER_RELATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerRrdiNumberRelationBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerRrdiNumberRelationBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));

		return pId;
	}

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerRrdiNumberRelationBrowseExport(
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition customerRrdiNumberRelationSecurityCondition =
				customerSecurityResolver.resolveCustomerRrdiNumberRelationSecurityCondition(sessionUser, false);

		BCiMarketMandantCondition marketMandantCondition = customerRrdiNumberRelationSecurityCondition.getMarketMandantCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getCustomerDAO().getCustomerRrdiNumberRelationItemList(
						marketMandantCondition,
						aCustomerId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_RRDI_NUMBER_RELATION, paramName = CUSTOMER_RRDI_NUMBER_ID_PARAM_NAME)
	public BCiCustomerRrdiNumberRelationDetailOTO getCustomerRrdiNumberRelationDetail(BCcDataId aCustomerRrdiNumberId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.NONE);
		BCcMarketMandantEO masterMarketMandantEO = resolveMasterRrdiNumberMarketMandant(customerRrdiNumberEO.getMarketMandant());

		BCcArcadActorEO arcadActorEO;
		if (masterMarketMandantEO != null) {
			arcadActorEO = arcadDAO.findArcadActor(
					masterMarketMandantEO.getMarketMandantId(),
					customerRrdiNumberEO.getRrdiNumber());
		}
		else {
			arcadActorEO = arcadDAO.findArcadActor(
					customerRrdiNumberEO.getMarketMandantId(),
					customerRrdiNumberEO.getRrdiNumber());
		}

		boolean isRrdiNumberShared = resolveIsRrdiNumberShared(customerRrdiNumberEO.getMarketMandant(), null, null, true);

		BCnPermissionLevel marketFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberMarketFieldPermissionLevel(
				sessionUser,
				aCustomerRrdiNumberId);
		BCnPermissionLevel mandantFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberMandantFieldPermissionLevel(
				sessionUser,
				aCustomerRrdiNumberId);

		BCnPermissionLevel customerRrdiNumberDeactivationPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberRelationDeactivationPermissionLevel(
				sessionUser,
				customerRrdiNumberEO.getCustomerRrdiNumberId());

		BCnPermissionLevel viewSharedCustomerRrdiNumberWarningPermissionLevel = resolveSharedCustomerRrdiNumberWarningViewingPermissionLevel(
				customerRrdiNumberEO.getMarketMandant(),
				customerRrdiNumberDeactivationPermissionLevel);

		BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetailOTO = customerTOHelper.fillCustomerRrdiNumberRelationDetailOTO(
				new BCcgdCustomerRrdiNumberRelationDetailOTO(),
				customerRrdiNumberEO,
				arcadActorEO,
				isRrdiNumberShared,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				BCnPermissionLevel.HIDDEN,
				viewSharedCustomerRrdiNumberWarningPermissionLevel,
				customerRrdiNumberDeactivationPermissionLevel);

		return customerRrdiNumberRelationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_RRDI_NUMBER_RELATION, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerRrdiNumberRelationDetailOTO getCustomerRrdiNumberRelationDetailForNewRelation(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			String aRrdiNumber) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcMandantEO mandantEO;
		BCcArcadActorEO arcadActorEO;
		BCcDataId linkedCustomerId;
		String message;
		BCnPermissionLevel viewLinkedCustomerPermissionLevel;

		if (aMandantId != null && aRrdiNumber != null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(customerEO.getMarketId(), aMandantId);
			validateCustomerRrdiNumberMarketMandant(sessionUser, customerEO, marketMandantEO, false);

			mandantEO = marketMandantEO.getMandant();
			arcadActorEO = arcadDAO.findArcadActor(marketMandantEO.getMarketMandantId(), aRrdiNumber);

			message = validateCustomerRrdiNumber(marketMandantEO, aRrdiNumber, false);
			BCcCustomerRrdiNumberEO existingCustomerRrdiNumberEO = customerDAO.findActiveCustomerRrdiNumber(
					marketMandantEO.getMarketMandantId(),
					aRrdiNumber);

			if (existingCustomerRrdiNumberEO != null) {
				if (BCsObjectUtils.objectsEqual(customerEO, existingCustomerRrdiNumberEO.getCustomer())) {
					throw new IllegalStateException("The existing RRDI number relation is connected to the same customer!");
				}

				linkedCustomerId = existingCustomerRrdiNumberEO.getCustomer().getCustomerId();
				viewLinkedCustomerPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
						sessionUser,
						linkedCustomerId);
			}
			else {
				linkedCustomerId = null;
				viewLinkedCustomerPermissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			if (aRrdiNumber != null) {
				throw new IllegalArgumentException("The RRDI number is specified but without mandant!");
			}

			mandantEO = null;
			arcadActorEO = null;
			linkedCustomerId = null;
			message = null;
			viewLinkedCustomerPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		boolean isRrdiNumberShared = resolveIsRrdiNumberShared(null, customerEO.getMarket(), mandantEO, true);

		BCnPermissionLevel marketFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mandantFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetailOTO = customerTOHelper.fillCustomerRrdiNumberRelationDetailOTOForNewRelation(
				new BCcgdCustomerRrdiNumberRelationDetailOTO(),
				customerEO,
				mandantEO,
				arcadActorEO,
				aRrdiNumber,
				linkedCustomerId,
				message,
				isRrdiNumberShared,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				viewLinkedCustomerPermissionLevel,
				BCnPermissionLevel.HIDDEN,
				BCnPermissionLevel.HIDDEN);

		return customerRrdiNumberRelationDetailOTO;
	}

	private BCnPermissionLevel resolveSharedCustomerRrdiNumberWarningViewingPermissionLevel(
			BCcMarketMandantEO aMarketMandantEO,
			BCnPermissionLevel aCustomerRrdiNumberDeactivationPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aCustomerRrdiNumberDeactivationPermissionLevel)) {
			boolean isSlaveSharedRrdiNumberExists = resolveIsRrdiNumberShared(aMarketMandantEO, null, null, false);
			return isSlaveSharedRrdiNumberExists ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}
	}

	private boolean resolveIsRrdiNumberShared(
			BCcMarketMandantEO aMarketMandantEO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			boolean aMasterMandant) {

		BCcMarketMandantEO marketMandantEO;
		if (aMarketMandantEO != null) {
			marketMandantEO = aMarketMandantEO;
		}
		else {
			if (aMarketEO == null || aMandantEO == null) {
				return false;
			}
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			marketMandantEO = systemDAO.getMarketMandant(aMarketEO.getMarketId(), aMandantEO.getMandantId());
		}

		if (aMasterMandant) {
			BCcMarketMandantEO masterMarketMandantEO = resolveMasterRrdiNumberMarketMandant(marketMandantEO);
			return masterMarketMandantEO != null;
		}
		else {
			BCcMarketMandantEO slaveMarketMandantEO = resolveSlaveRrdiNumberMarketMandant(marketMandantEO);
			return slaveMarketMandantEO != null;
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_RRDI_NUMBER_RELATION, paramName = "aNewCustomerRrdiNumberRelationITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aNewCustomerRrdiNumberRelationITO.customerId")
	public BCcDataId createCustomerRrdiNumberRelation(BCiNewCustomerRrdiNumberRelationITO aNewCustomerRrdiNumberRelationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerRrdiNumberRelationITO.getCustomerId(), LockMode.PESSIMISTIC_WRITE);
		BCcDataId marketId = customerEO.getMarketId();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, aNewCustomerRrdiNumberRelationITO.getMandantId());

		validateCustomerRrdiNumber(marketMandantEO, aNewCustomerRrdiNumberRelationITO.getRrdiNumber(), true);

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = createCustomerRrdiNumber(
				sessionUser,
				marketMandantEO,
				false,
				customerEO,
				aNewCustomerRrdiNumberRelationITO.getRrdiNumber(),
				userEO,
				currentDate);

		BCcMarketMandantEO slaveMarketMandantEO = resolveSlaveRrdiNumberMarketMandant(marketMandantEO);
		if (slaveMarketMandantEO != null) {
			createCustomerRrdiNumber(
					sessionUser,
					slaveMarketMandantEO,
					true,
					customerEO,
					aNewCustomerRrdiNumberRelationITO.getRrdiNumber(),
					userEO,
					currentDate);
		}

		return customerRrdiNumberEO.getCustomerRrdiNumberId();
	}

	private BCcCustomerRrdiNumberEO createCustomerRrdiNumber(
			BCiSessionUser aSessionUser,
			BCcMarketMandantEO aMarketMandantEO,
			boolean aIsRrdiNumberSlave,
			BCcCustomerEO aCustomerEO,
			String aRrdiNumber,
			BCcUserEO aUserEO,
			Date aDate) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		validateCustomerRrdiNumberMarketMandant(aSessionUser, aCustomerEO, aMarketMandantEO, aIsRrdiNumberSlave);

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = new BCcCustomerRrdiNumberEO();
		customerRrdiNumberEO.setCustomer(aCustomerEO);
		customerRrdiNumberEO.setMarketMandant(aMarketMandantEO);
		customerRrdiNumberEO.setRrdiNumber(aRrdiNumber);
		customerRrdiNumberEO.setActive(true);
		customerRrdiNumberEO.setCreatedBy(aUserEO);
		customerRrdiNumberEO.setCreatedAt(aDate);

		customerRrdiNumberEO = customerDAO.insertCustomerRrdiNumber(customerRrdiNumberEO);
		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE,
				customerRrdiNumberEO.getCustomerRrdiNumberId());

		return customerRrdiNumberEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DEACTIVATE_CUSTOMER_RRDI_NUMBER_RELATION, paramName = CUSTOMER_RRDI_NUMBER_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerRrdiNumberEO.class, idParamName = CUSTOMER_RRDI_NUMBER_ID_PARAM_NAME)
	public void deactivateCustomerRrdiNumberRelation(BCcDataId aCustomerRrdiNumberId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.PESSIMISTIC_WRITE);
		customerCoreService.deactivateCustomerRrdiNumberRelation(sessionUser, customerRrdiNumberEO.getCustomerRrdiNumberId());
		customerRrdiNumberEO.setChangeTimestamp(aChangeTimestamp);
	}

	private BCcMarketMandantEO resolveMasterRrdiNumberMarketMandant(BCcMarketMandantEO aMarketMandantEO) {

		BCcDataId marketMandantId = customerCoreService.resolveCustomerRrdiNumberMasterMarketMandant(aMarketMandantEO.getMarketMandantId());
		if (marketMandantId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);

		return marketMandantEO;
	}

	private BCcMarketMandantEO resolveSlaveRrdiNumberMarketMandant(BCcMarketMandantEO aMarketMandantEO) {
		BCcDataId marketMandantId = customerCoreService.resolveCustomerRrdiNumberSlaveMarketMandant(aMarketMandantEO.getMarketMandantId());
		if (marketMandantId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);

		return marketMandantEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_RRDI_NUMBER_RELATION, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCiCustomerRrdiNumberKeyValueOTO> findRrdiNumbers(BCcDataId aCustomerId, BCcDataId aMandantId, String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcDataId marketId = customerEO.getMarketId();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketId, aMandantId);

		validateCustomerRrdiNumberMarketMandant(sessionUser, customerEO, marketMandantEO, false);

		Map<BCcArcadActorEO, Boolean> arcadActorMap = arcadDAO.getArcadActorCustomerRelationActivityMap(
				marketMandantEO.getMarketMandantId(),
				ALLOWED_ARCAD_ACTOR_TYPES_FOR_RELATION_LIST,
				BCsDateTimeUtils.createCurrentDate(),
				null,
				aSearchPattern,
				RRDI_NUMBER_SELECTION_LIST_SIZE);

		List<BCiCustomerRrdiNumberKeyValueOTO> ret = new ArrayList<>();
		for (Map.Entry<BCcArcadActorEO, Boolean> entry : arcadActorMap.entrySet()) {
			BCcArcadActorEO arcadActorEO = entry.getKey();
			Boolean active = entry.getValue();

			List<String> itemList = new ArrayList<>();
			if (StringUtils.isNotEmpty(arcadActorEO.getRrdiNumber())) {
				itemList.add(arcadActorEO.getRrdiNumber());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getNomCommercial())) {
				itemList.add(arcadActorEO.getNomCommercial());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getCodePostalPrinc())) {
				itemList.add(arcadActorEO.getCodePostalPrinc());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getVillePrinc())) {
				itemList.add(arcadActorEO.getVillePrinc());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getMotDirecteur())) {
				itemList.add(arcadActorEO.getMotDirecteur());
			}
			if (StringUtils.isNotEmpty(arcadActorEO.getCodeFiscal())) {
				itemList.add(arcadActorEO.getCodeFiscal());
			}
			String text = String.join(" ", itemList);

			BCiCustomerRrdiNumberKeyValueOTO customerRrdiNumberKeyValueOTO = customerTOHelper.fillCustomerRrdiNumberKeyValueOTO(
					new BCcgdCustomerRrdiNumberKeyValueOTO(),
					arcadActorEO.getRrdiNumber(),
					text,
					active);

			ret.add(customerRrdiNumberKeyValueOTO);
		}

		return ret;
	}

	private void validateCustomerRrdiNumberMarketMandant(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			boolean aIsRrdiNumberSlave) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiGeneralMarketMandantSecurityCondition customerRrdiNumberRelationSecurityCondition =
				customerSecurityResolver.resolveCustomerRrdiNumberRelationSecurityCondition(aSessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = customerRrdiNumberRelationSecurityCondition.getMarketMandantCondition();

		validateMarketMandant(marketMandantCondition, aMarketMandantEO);

		BCcMarketMandantEO masterMarketMandantEO = resolveMasterRrdiNumberMarketMandant(aMarketMandantEO);
		if (aIsRrdiNumberSlave) {
			if (masterMarketMandantEO == null) {
				throw new IllegalArgumentException("There is no master market mandant !");
			}
		}
		else if (masterMarketMandantEO != null) {
			throw new IllegalArgumentException("Market mandant is a slave!");
		}

		//check that the mandant-customer does not have an active relation with any rrdi
		BCcCustomerRrdiNumberEO activeCustomerRrdiNumberEO = customerDAO.findActiveCustomerRrdiNumber(
				aCustomerEO.getCustomerId(),
				aMarketMandantEO.getMarketMandantId());
		if (activeCustomerRrdiNumberEO != null) {

			BCnMandant mandant = aMarketMandantEO.getMandant().getMandant();
			String mandantText = BCsLocalizator.getText(mandant.getLocalizationKey());

			throw new BCxLocalizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERRRDIRELATIONALREADYEXISTS,
							aCustomerEO.getCustomerLegalName(),
							mandantText));
		}
	}

	private String validateCustomerRrdiNumber(
			BCcMarketMandantEO aMarketMandantEO,
			String aRrdiNumber,
			boolean aThrowException) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		//check that the arcad actor is of an allowed type
		BCcArcadActorEO arcadActorEO = arcadDAO.findArcadActor(aMarketMandantEO.getMarketMandantId(), aRrdiNumber);
		if (!ALLOWED_ARCAD_ACTOR_TYPES_FOR_RELATION_LIST.contains(arcadActorEO.getRefTypeActeur())) {
			throw new IllegalStateException("The Arcad Actor [" + aRrdiNumber + "] is not of an allowed type!");
		}

		// check that the rrdi number is not used in any active relation
		BCcCustomerRrdiNumberEO activeCustomerRrdiNumberEO = customerDAO.findActiveCustomerRrdiNumber(
				aMarketMandantEO.getMarketMandantId(),
				aRrdiNumber);
		if (activeCustomerRrdiNumberEO != null) {
			BCcCustomerEO linkedCustomerEO = activeCustomerRrdiNumberEO.getCustomer();

			String text = BCsLocalizator.getText(
					BCrgPSAFSBundle.CUSTOMER_FACADE_RRDINUMBERRELATIONALREADYEXITFORDIFFERENTCU,
					aRrdiNumber,
					linkedCustomerEO.getCustomerLegalName());
			if (aThrowException) {
				throw new BCxLocalizableException(text);
			}
			else {
				return text;
			}
		}

		return null;
	}

	/* Supportive methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginList(
			BCcDataId aCustomerId,
			BCnCustomerMarketDependentCareType aCustomerCareType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);

		List<BCcCustomerOriginEO> customerOriginList = customerDAO.getCustomerOriginList(
				marketEO.getMarketId(),
				null,
				aCustomerCareType.getCustomerCareType(),
				true,
				null,
				null,
				null);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerTOHelper.createLibraryItemList(customerOriginList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerClassificationList(
			BCcDataId aCustomerId,
			BCnCustomerMarketDependentCareType aCustomerCareType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);

		List<BCcCustomerClassificationEO> customerClassificationList = customerDAO.getCustomerClassificationList(
				marketEO.getMarketId(),
				aCustomerCareType.getCustomerCareType());
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerTOHelper.createLibraryItemList(customerClassificationList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCcDataId aCustomerId) {

		BCcMarketEO marketEO = resolveMarket(getSessionUser(), aCustomerId, true);

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerTOResolver.getCustomerBranchList(
				marketEO.getMarketId(),
				true);

		return customerBranchList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiLanguageKeyValueOTO> getAvailableLanguageList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcLanguageEO> languageList = systemDAO.getLanguageList(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET);

		List<BCiLanguageKeyValueOTO> languageKeyValueList = languageList.stream()
				.map(e -> systemTOHelper.fillLanguageKeyValueOTO(
						new BCcgdLanguageKeyValueOTO(),
						e))
				.collect(Collectors.toList());
		return languageKeyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKamDistrictAssigmentOTO> getAvailableKamDistrictAssigmentList(BCcDataId aCustomerId, String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, null);

		List<BCiKamDistrictAssigmentOTO> kamDistrictAssigmentList = systemTOResolver.getKamDistrictAssigmentList(
				marketEO.getMarketId(),
				true,
				aSearchPattern);
		return kamDistrictAssigmentList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerSalesAreaAssigmentOTO> getAvailableCustomerSalesAreaAssigmentList(
			BCcDataId aMarketMandantId,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				true);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		validateMarket(customerSecurityCondition.getMarketCondition(), marketMandantEO.getMarket());

		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				null,
				aMarketMandantId,
				null,
				null,
				resolveSupportedSalesAreaTypeList(customerSecurityCondition.getSalesAreaTypeList(), CUSTOMER_SALES_AREA_TYPE_SET),
				null,
				false,
				false,
				null,
				null,
				aSearchPattern,
				null);

		List<BCiCustomerSalesAreaAssigmentOTO> customerSalesAreaList = salesAreaList.stream()
				.sorted(Comparator.comparing(BCcSalesAreaEO::getSalesAreaType)
						.thenComparing(BCcSalesAreaEO::getSalesAreaName))
				.map(e -> customerTOHelper.fillCustomerSalesAreaAssigmentOTOForNew(new BCcgdCustomerSalesAreaAssigmentOTO(), e))
				.collect(Collectors.toList());

		return customerSalesAreaList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerSalesAreaMandantOTO> getAvailableCustomerSalesAreaMandantList(
			BCcDataId aCustomerId,
			List<BCcDataId> aExcludedMarketMandantIdList,
			boolean aGenerateDefaultSalesArea) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);
		BCiGeneralMarketMandantSecurityCondition customerSalesAreaSecurityCondition = customerSecurityResolver.resolveCustomerSalesAreaSecurityCondition(
				sessionUser,
				false);

		validateMarket(customerSalesAreaSecurityCondition.getMarketMandantCondition(), marketEO);

		List<BCcMarketMandantEO> marketMandantList = systemDAO.getMarketMandantList(
				customerSalesAreaSecurityCondition.getMarketMandantCondition(),
				aExcludedMarketMandantIdList);

		Map<BCcDataId, BCcCustomerSalesAreaEO> customerSalesAreaMap;
		if (aCustomerId == null) {
			customerSalesAreaMap = Collections.emptyMap();
		}
		else {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			customerSalesAreaMap = customerEO.getCustomerSalesAreaCollection().stream().collect(Collectors.toMap(
					BCiMarketMandantDependentEO::getMarketMandantId,
					e -> e));
		}

		Map<BCcDataId, BCcSalesAreaEO> defaultSalesAreaMap;
		if (!aGenerateDefaultSalesArea) {
			defaultSalesAreaMap = Collections.emptyMap();
		}
		else {
			List<BCcSalesAreaEO> defaultSalesAreaList = systemDAO.getSalesAreaList(
					null,
					marketMandantList.stream().map(BCcMarketMandantEO::getMarketMandantId).collect(Collectors.toList()),
					null,
					null,
					BCnSalesAreaType.ZONE_MANAGER,
					null,
					null,
					null,
					true);

			marketMandantList = defaultSalesAreaList.stream().map(BCcSalesAreaEO::getMarketMandant).distinct().collect(Collectors.toList());
			defaultSalesAreaMap = defaultSalesAreaList.stream()
					.collect(Collectors.toMap(BCcSalesAreaEO::getMarketMandantId, Function.identity(), (existingKey, newSameKey) -> {
						throw new IllegalStateException("Multiple default sales areas defined for a single market mandant with id = " + existingKey);
					}));
		}

		List<BCiCustomerSalesAreaMandantOTO> customerSalesAreaItemList = marketMandantList.stream()
				.sorted(Comparator.comparing(e -> e.getMandant().getMandant()))
				.map(aMarketMandantEO -> {
					BCcCustomerSalesAreaEO customerSalesAreaEO = customerSalesAreaMap.get(aMarketMandantEO.getMarketMandantId());
					BCiCustomerSalesAreaItemOTO customerSalesAreaItemOTO;
					if (customerSalesAreaEO != null) {
						customerSalesAreaItemOTO = resolveCustomerSalesAreaItem(sessionUser, customerSalesAreaEO);
					}
					else {
						BCcSalesAreaEO defaultSalesAreaEO = defaultSalesAreaMap.get(aMarketMandantEO.getMarketMandantId());

						BCiCustomerSalesAreaAssigmentOTO customerSalesAreaAssigmentOTO;
						if (defaultSalesAreaEO != null) {
							customerSalesAreaAssigmentOTO = customerTOHelper.fillCustomerSalesAreaAssigmentOTOForNew(
									new BCcgdCustomerSalesAreaAssigmentOTO(),
									defaultSalesAreaEO);
						}
						else {
							customerSalesAreaAssigmentOTO = null;
						}

						customerSalesAreaItemOTO = customerTOHelper.fillCustomerSalesAreaItemOTOForNew(
								new BCcgdCustomerSalesAreaItemOTO(),
								aMarketMandantEO,
								customerSalesAreaAssigmentOTO,
								BCnPermissionLevel.HIDDEN,
								BCnPermissionLevel.ENABLED,
								BCnPermissionLevel.HIDDEN,
								BCnPermissionLevel.ENABLED,
								BCnPermissionLevel.ENABLED,
								BCnPermissionLevel.ENABLED);
					}
					return customerTOHelper.fillCustomerSalesAreaMandantOTO(
							new BCcgdCustomerSalesAreaMandantOTO(),
							aMarketMandantEO,
							customerSalesAreaItemOTO);
				})
				.collect(Collectors.toList());

		return customerSalesAreaItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerSubsidiaryKeyValueOTO> getAvailableSubsidiaryList(
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				true);

		List<BCcCustomerEO> customerList = customerDAO.getCustomerList(
				customerSecurityCondition.getMarketCondition(),
				customerEO.getMarketId(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				new BCcDataId[] { aCustomerId },
				customerSecurityCondition.getCustomerCareType(),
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
				aSearchPattern,
				50);

		List<BCcDataId> customerIdList = customerList.stream().map(BCcCustomerEO::getCustomerId).collect(Collectors.toList());
		Map<BCcDataId, List<BCcCustomerEO>> masterCustomerMap = customerDAO.getMasterCustomerMap(
				customerIdList,
				aValidSince,
				aValidUntil,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);
		Map<BCcDataId, List<BCcCustomerEO>> slaveCustomerMap = customerDAO.getSlaveCustomerMap(
				customerIdList,
				aValidSince,
				aValidUntil,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		List<BCiCustomerSubsidiaryKeyValueOTO> list = customerList.stream().map(e -> {

			List<BCcCustomerEO> masterCustomerList = masterCustomerMap.get(e.getCustomerId());
			List<BCcCustomerEO> slaveCustomerList = slaveCustomerMap.get(e.getCustomerId());

			if (masterCustomerList != null && !masterCustomerList.isEmpty()) {
				return customerSubsidiaryTOHelper.fillCustomerSubsidiaryKeyValueOTO(
						new BCcgdCustomerSubsidiaryKeyValueOTO(),
						e,
						masterCustomerList.get(0),
						null);
			}

			if (slaveCustomerList != null && !slaveCustomerList.isEmpty()) {
				return customerSubsidiaryTOHelper.fillCustomerSubsidiaryKeyValueOTO(
						new BCcgdCustomerSubsidiaryKeyValueOTO(),
						e,
						null,
						slaveCustomerList.get(0));
			}

			return customerSubsidiaryTOHelper.fillCustomerSubsidiaryKeyValueOTO(new BCcgdCustomerSubsidiaryKeyValueOTO(), e, null, null);

		}).collect(Collectors.toList());
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCountryList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcCountryEO> countryList = systemDAO.getCountryList();

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = countryList.stream()
				.map(aCountryEO -> customerTOHelper.createLibraryItemOTO(aCountryEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCurrencyKeyValueOTO> getAvailableCurrencyList() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcCurrencyEO> currencyList = systemDAO.getCurrencyList();

		List<BCiCurrencyKeyValueOTO> keyValueList = currencyList.stream()
				.map(aCurrencyEO -> customerTOHelper.fillCurrencyKeyValueOTO(
						new BCcgdCurrencyKeyValueOTO(),
						aCurrencyEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerBusinessTypeOTO> getAvailableCustomerBusinessTypeList(
			BCcDataId aCustomerId,
			BCnCustomerMarketDependentCareType aCustomerCareType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);
		boolean isInternational = marketEO.isInternationalMarket();

		List<BCcCustomerBusinessTypeEO> customerBusinessTypeList = customerDAO.getCustomerBusinessTypeList(
				isInternational,
				aCustomerCareType.getCustomerCareType());
		BCnPermissionLevel isLeaserFieldPermissionLevel = customerSecurityResolver.resolveCustomerAddressIsLeaserFieldPermissionLevel(
				sessionUser,
				aCustomerId);

		List<BCiCustomerBusinessTypeOTO> keyValueList = customerBusinessTypeList.stream()
				.map(e -> customerTOHelper.fillCustomerBusinessTypeOTO(
						new BCcgdCustomerBusinessTypeOTO(),
						e,
						resolveCustomerLeaserFieldPermissionLevel(e, isLeaserFieldPermissionLevel)))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerBusinessClassificationList(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);
		BCcDataId marketId = marketEO.getMarketId();

		List<BCcCustomerBusinessClassificationEO> customerBusinessClassificationList = customerDAO.getCustomerBusinessClassificationList(
				marketId);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerBusinessClassificationList.stream()
				.map(aCustomerBusinessClassificationEO -> customerTOHelper.createLibraryItemOTO(aCustomerBusinessClassificationEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryList() {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerCategoryEO> customerCustomerCategoryList = customerDAO.getCustomerCategoryList();

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerCustomerCategoryList.stream()
				.map(aCustomerCategoryEO -> customerTOHelper.createLibraryItemOTO(aCustomerCategoryEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerTrafficLightOTO> getAvailableCustomerTrafficLightList(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, aCustomerId, true);
		boolean isInternational = marketEO.isInternationalMarket();

		List<BCcCustomerTrafficLightEO> customerCustomerTrafficLightList = customerDAO.getCustomerTrafficLightList(isInternational);

		List<BCiCustomerTrafficLightOTO> keyValueList = customerCustomerTrafficLightList.stream()
				.map(aCustomerTrafficLightEO -> customerTOHelper.fillCustomerTrafficLightOTO(
						new BCcgdCustomerTrafficLightOTO(),
						aCustomerTrafficLightEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerPersonSecretaryList(
			BCcDataId aCustomerId,
			BCcDataId aExcludedCustomerPersonId,
			String aSearchPattern) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerPersonEO> customerPersonList = customerDAO.resolveCustomerPersonList(
				null,
				aCustomerId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				true,
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> list = customerPersonList.stream()
				.filter(e -> aExcludedCustomerPersonId == null || !BCsObjectUtils.objectsEqual(
						e.getCustomerPersonId(),
						aExcludedCustomerPersonId))
				.map(e -> customerTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerPersonId(),
						BCsCommonUtils.resolveDisplayName(e.getFirstName(), e.getLastName())))
				.collect(Collectors.toList());

		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMandantListForNewCustomerRrdiNumberRelation(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcMarketEO marketEO = customerEO.getMarket();

		BCiGeneralMarketMandantSecurityCondition customerRrdiNumberRelationSecurityCondition =
				customerSecurityResolver.resolveCustomerRrdiNumberRelationSecurityCondition(sessionUser, true);

		BCiMarketMandantCondition marketMandantCondition = customerRrdiNumberRelationSecurityCondition.getMarketMandantCondition();

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = marketMandantCondition.getMarketMandantIdMap();
		Set<BCcDataId> mandantIdSet = marketMandantIdMap == null ? null : marketMandantIdMap.get(marketEO.getMarketId());

		Set<BCcMandantEO> mandantSet = marketEO.getMarketMandantCollection().stream()
				.map(BCcMarketMandantEO::getMandant)
				.filter(aMandantEO -> {
					if (marketEO.isDsRrdiSharedWithCitroen() && BCnMandant.DS.equals(aMandantEO.getMandant())) {
						return false;
					}

					if (mandantIdSet == null) {
						return true;
					}
					return mandantIdSet.contains(aMandantEO.getMandantId());
				})
				.collect(Collectors.toSet());

		customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.forEach(customerRrdiNumber -> mandantSet.remove(customerRrdiNumber.getMandant()));

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = mandantSet.stream()
				.sorted(Comparator.comparing(BCcMandantEO::getMandant))
				.map(aMandantEO -> customerTOHelper.fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), aMandantEO))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantListForCustomerRrdiNumberRelation() {
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = customerSecurityResolver.resolveCustomerRrdiNumberRelationSecurityCondition(
				getSessionUser(),
				false);
		List<BCnMandant> mandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterKamDistrictNameList() {
		BCiGeneralMarketSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				getSessionUser(),
				false);
		List<BCiKeyValueOTO<String, String>> availableKamDistrictNameList = systemTOResolver.getAvailableKamDistrictNameList(
				customerSecurityCondition.getMarketCondition());
		return availableKamDistrictNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				customerSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterCustomerBusinessTypeNameList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcMarketEO marketEO = resolveMarket(sessionUser, null, true);
		boolean isInternational = marketEO.isInternationalMarket();

		List<BCcCustomerBusinessTypeEO> customerBusinessTypeList = customerDAO.getCustomerBusinessTypeList(
				isInternational ? null : false,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = customerBusinessTypeList.stream().
				map(e -> customerTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getCustomerBusinessTypeName(),
						e.getCustomerBusinessTypeName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList() {

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeList = systemTOResolver.getAvailablePaymentTermLeadTimeTypeList(
				customerSecurityCondition.getMarketCondition());
		return paymentTermLeadTimeTypeList;
	}

	private BCcMarketEO resolveMarket(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Boolean aIsProtocolManagementSupported) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketEO marketEO;
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			marketEO = customerEO.getMarket();
		}
		else {
			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		}

		BCiGeneralMarketSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				aIsProtocolManagementSupported,
				false);

		validateMarket(customerSecurityCondition.getMarketCondition(), marketEO);

		return marketEO;
	}

	private static class BCcCarBrand {

		private final BCcCarBrandEO carBrandEO;
		private final boolean isTotal;
		private final boolean isOtherBrands;

		BCcCarBrand(BCcCarBrandEO aCarBrandEO, boolean aIsTotal, boolean aIsOtherBrands) {
			carBrandEO = aCarBrandEO;
			isTotal = aIsTotal;
			isOtherBrands = aIsOtherBrands;
		}

		public BCcCarBrandEO getCarBrand() {
			return carBrandEO;
		}

		public boolean isTotal() {
			return isTotal;
		}

		public boolean isOtherBrands() {
			return isOtherBrands;
		}
	}

	private static class BCcChangedCustomerAreaAssigmentData {

		private final boolean isPreferredKamDistrictChanged;

		private final BCcDataId preferredKamDistrictId;

		private final boolean isPreferredSalesAreaListChanged;

		private final Map<BCcDataId, BCcDataId> updatedPreferredSalesAreaIdMap;

		private final List<BCcDataId> deletedPreferredSalesAreaIdList;

		public BCcChangedCustomerAreaAssigmentData(
				boolean aIsPreferredKamDistrictChanged,
				BCcDataId aPreferredKamDistrictId,
				boolean aIsPreferredSalesAreaListChanged,
				Map<BCcDataId, BCcDataId> aUpdatedPreferredSalesAreaIdMap,
				List<BCcDataId> aDeletedPreferredSalesAreaIdList) {
			isPreferredKamDistrictChanged = aIsPreferredKamDistrictChanged;
			preferredKamDistrictId = aPreferredKamDistrictId;
			isPreferredSalesAreaListChanged = aIsPreferredSalesAreaListChanged;
			updatedPreferredSalesAreaIdMap = aUpdatedPreferredSalesAreaIdMap;
			deletedPreferredSalesAreaIdList = aDeletedPreferredSalesAreaIdList;
		}

		/**
		 * @return the preferredKamDistrictChanged
		 */
		public boolean isPreferredKamDistrictChanged() {
			return isPreferredKamDistrictChanged;
		}

		/**
		 * @return the preferredKamDistrictId
		 */
		public BCcDataId getPreferredKamDistrictId() {
			return preferredKamDistrictId;
		}

		/**
		 * @return the preferredSalesAreaListChanged
		 */
		public boolean isPreferredSalesAreaListChanged() {
			return isPreferredSalesAreaListChanged;
		}

		/**
		 * @return the updatedPreferredSalesAreaIdMap
		 */
		public Map<BCcDataId, BCcDataId> getUpdatedPreferredSalesAreaIdMap() {
			return updatedPreferredSalesAreaIdMap;
		}

		/**
		 * @return the deletedPreferredSalesAreaIdList
		 */
		public List<BCcDataId> getDeletedPreferredSalesAreaIdList() {
			return deletedPreferredSalesAreaIdList;
		}

		public boolean isCustomerAreaAssigmentChanged() {
			return isPreferredKamDistrictChanged() || isPreferredSalesAreaListChanged();
		}
	}

}