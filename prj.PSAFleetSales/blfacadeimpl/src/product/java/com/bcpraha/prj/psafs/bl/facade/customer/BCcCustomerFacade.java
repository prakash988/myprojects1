package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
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
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.common.util.BCsEmailSupportUtils;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerDocumentSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerEmailSupportMailService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerFieldSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerPersonEmailSupportMailService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerPersonFieldSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerField;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerPersonField;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCcDealerTOHelper;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdExternalCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerInfoITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerWizardDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnConsentToPersonalDataProcessingType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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

	private static final String DEALER_ID_PARAM_NAME = "aDealerId";
	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String CUSTOMER_PERSON_ID_PARAM_NAME = "aCustomerPersonId";
	private static final String CUSTOMER_DOCUMENT_ID_PARAM_NAME = "aCustomerDocumentId";

	private static final List<BCnEmailSupportType> AVAILABLE_EMAIL_SUPPORT_TYPE_LIST = List.of(
			BCnEmailSupportType.NO_CONSENT,
			BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL,
			BCnEmailSupportType.SUPPORT_VIA_EMAIL_CONFIRMED);

	private static final BCnUserRole[] CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.MANAGEMENT, BCnUserRole.BACK_OFFICE, BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER, BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnUserRole.HEAD_OF_B2B_SMALL_FLEET, BCnUserRole.B2B_SMALL_FLEET
	};

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	@Autowired
	private BCcDealerTOHelper dealerTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiCustomerContractTOResolver customerContractTOResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCustomerEmailSupportMailService customerEmailSupportMailService;

	@Autowired
	private BCiCustomerPersonEmailSupportMailService customerPersonEmailSupportMailService;

	@Autowired
	private BCiConcurrencyAdvisor concurrencyAdvisor;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomers(
			BCnCustomerRelationType[] aCustomerRelationTypes,
			String aSearchPattern,
			BCcDataId... aExcludedCustomerIds) {

		List<BCiCustomerKeyValueOTO> customerList = findCustomers(null, aCustomerRelationTypes, aSearchPattern, aExcludedCustomerIds);

		return customerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findCustomers(
			BCnMandant aMandant,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			String aSearchPattern,
			BCcDataId... aExcludedCustomerIds) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiCustomerKeyValueOTO> customerList = customerTOResolver.findCustomers(
				sessionUser,
				aMandant,
				aCustomerRelationTypes,
				aExcludedCustomerIds,
				null,
				null,
				aSearchPattern,
				false);

		return customerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_LIST)
	public BCiCustomerBrowseViewOTO getCustomerBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(sessionUser, false);

		List<BCiCustomerItemOTO> customerItemList = customerDAO.getCustomerItemList(
				sessionUser.getCurrentMandantId(),
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				aDataFilter);
		Long customerCount = customerDAO.getCustomerItemCount(
				sessionUser.getCurrentMandantId(),
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				aDataFilter);

		BCnPermissionLevel customerCreationPermissionLevel = customerSecurityResolver.resolveCustomerCreationPermissionLevel(
				sessionUser,
				null,
				false);
		BCnPermissionLevel customerIncludingCustomerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerCreationPermissionLevel(
				sessionUser,
				null,
				true);
		BCnPermissionLevel customerExportListPermissionLevel = customerSecurityResolver.resolveCustomerListExportPermissionLevel(sessionUser);

		BCiCustomerBrowseViewOTO customerBrowseViewOTO = customerTOHelper.fillCustomerBrowseViewOTO(
				new BCcgdCustomerBrowseViewOTO(),
				customerItemList,
				customerCount,
				customerCreationPermissionLevel,
				customerIncludingCustomerContractCreationPermissionLevel,
				customerExportListPermissionLevel);

		return customerBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_LIST)
	public BCiGridConfigurationOTO modifyCustomerGridConfiguration(
			BCnCustomerGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			String aSalesAreaResponsibleUserName,
			String aCustomerClassificationName,
			Boolean aOnlyDirectCustomerCare) {

		BCiSessionUser sessionUser = getSessionUser();
		modifyCustomerFilter(
				sessionUser,
				aViewType,
				aGridConfiguration.getSimpleCriteria(),
				aSalesAreaResponsibleUserName,
				aCustomerClassificationName,
				aOnlyDirectCustomerCare);
		modifyGridConfiguration(aGridConfiguration, createCustomerGridFieldNameSet(sessionUser), null, null);

		return aGridConfiguration;
	}

	private void modifyCustomerFilter(
			BCiSessionUser aSessionUser,
			BCnCustomerGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			String aSalesAreaResponsibleUserName,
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
			if (!BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole)) {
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

		if (!BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole) || isFromOverview) {

			if (!StringUtils.isEmpty(aSalesAreaResponsibleUserName)) {
				BCcFilterBinaryCondition<String> tlSalesAreaResponsibleUserName = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME,
						BCnComparisonOperator.EQUALS,
						aSalesAreaResponsibleUserName);
				logicalNode.getChildList().add(tlSalesAreaResponsibleUserName);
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

			if (isFromOverview && userRole.isDealerUserRole()) {
				BCcFilterBinaryCondition<Boolean> tlIsLocalDealer = BCsFilterUtils.createCondition(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LOCAL_DEALER,
						BCnComparisonOperator.EQUALS,
						true);
				logicalNode.getChildList().add(tlIsLocalDealer);
			}
		}
	}

	private Set<String> createCustomerGridFieldNameSet(BCiSessionUser aSessionUser) {

		BCnMandant currentMandant = aSessionUser.getCurrentMandant();
		BCnPermissionLevel customerDirectCustomerCareViewingPermissionLevel = customerSecurityResolver.resolveCustomerDirectCareViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerClassificationNameViewingPermissionLevel = customerSecurityResolver.resolveCustomerClassificationNameViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel responsibleSalesAreaB2bUserViewingPermissionLevel = customerSecurityResolver.resolveCustomerCareB2bDataViewingPermissionLevel(
				aSessionUser,
				null);

		Set<String> fields = Stream.of(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_BROKER_IDENT,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.STREET_NUMBER,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.ZIP,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NUMBER,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.DEALER_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_LOCAL_DEALER,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.KAM_SALES_AREA_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_TYPE,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RELATION_TYPE,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.VEHICLE_COUNT,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_TYPE_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_STATE,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CONTRACT_VALID_UNTIL)
				.collect(Collectors.toSet());

		if (BCnPermissionLevel.ENABLED.equals(customerDirectCustomerCareViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.IS_DIRECT_CUSTOMER_CARE);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerClassificationNameViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);
		}
		if (BCnPermissionLevel.ENABLED.equals(responsibleSalesAreaB2bUserViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		}
		if (BCnMandant.PEUGEOT.equals(currentMandant)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_DEALER_PERSON_NAME);
		}

		return fields;

	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_LIST)
	public String getCustomerBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_LIST)
	public BCcDataId getCustomerBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCustomerBrowseExport(aFilter, null);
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
								sessionUser.getCurrentMandantId(),
								customerSecurityCondition.getDealerIds(),
								customerSecurityCondition.getIsDealerBroker(),
								customerSecurityCondition.getExcludedCustomerIds(),
								customerSecurityCondition.getCustomerDealerConditions(),
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return dealerDAO.getCustomerItemCount(
								sessionUser.getCurrentMandantId(),
								customerSecurityCondition.getDealerIds(),
								customerSecurityCondition.getIsDealerBroker(),
								customerSecurityCondition.getExcludedCustomerIds(),
								customerSecurityCondition.getCustomerDealerConditions(),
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
				sessionUser.getCurrentMandantId(),
				null,
				new BCnUserRole[] {
						BCnUserRole.KEY_ACCOUNT_MANAGER
				},
				true,
				new BCnSalesAreaResponsibilityType[] {
						BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER
				},
				aSearchPattern);

		BCiKeyValueOTO<BCcDataId, String> allItem = this.customerTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				null,
				BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));

		userList.add(0, allItem);
		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_OVERVIEW)
	public BCiCustomerOverviewOTO getUserCustomerOverview(
			BCcDataId aSalesAreaResponsibleUserId,
			boolean aOnlyDirectCustomerCare,
			boolean aUseDefault) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole userRole = sessionUser.getCurrentUserRole();
		BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCnPermissionLevel customerOverviewForOtherUsersPermissionLevel = customerSecurityResolver.resolveCustomerOverviewForOtherUsersPermissionLevel(
				sessionUser);

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(sessionUser, false);

		boolean dealerUserContext = userRole.isDealerUserRole();
		boolean onlyDirectCustomerCare;
		BCcDataId salesAreaResponsibleUserId;

		if (aUseDefault) {
			if (dealerUserContext) {
				onlyDirectCustomerCare = false;
				salesAreaResponsibleUserId = null;
			}
			else {
				onlyDirectCustomerCare = true;
				if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole)) {
					salesAreaResponsibleUserId = sessionUser.getUserId();
				}
				else {
					salesAreaResponsibleUserId = null;
				}
			}
		}
		else {
			onlyDirectCustomerCare = aOnlyDirectCustomerCare;
			salesAreaResponsibleUserId = aSalesAreaResponsibleUserId;
		}

		/* Data validation */
		if (dealerUserContext && onlyDirectCustomerCare) {
			throw new IllegalArgumentException("The \"only direct customer care\" option makes sense only in the non-dealer context!");
		}
		if (dealerUserContext && (salesAreaResponsibleUserId != null)) {
			throw new IllegalArgumentException("The select \"sales area responsible user\" makes sense only in the non-dealer context!");
		}
		if (!dealerUserContext) {
			if (!BCsObjectUtils.objectsEqual(salesAreaResponsibleUserId, sessionUser.getUserId())
					&& !BCnPermissionLevel.ENABLED.equals(customerOverviewForOtherUsersPermissionLevel)) {
				throw new AccessDeniedException("The user is not allowed to see customers of another user!");
			}
		}
		BCcUserEO salesAreaResponsibleUserEO;
		if (salesAreaResponsibleUserId != null) {
			salesAreaResponsibleUserEO = systemDAO.getUser(salesAreaResponsibleUserId, LockMode.NONE);

			boolean userRoleFound = systemTOResolver.resolveUserRoleExists(
					mandantId,
					salesAreaResponsibleUserEO,
					BCnUserRole.KEY_ACCOUNT_MANAGER);

			if (!userRoleFound) {
				throw new IllegalArgumentException("The select \"sales area responsible user\" is not the key account manager!");
			}
		}
		else {
			salesAreaResponsibleUserEO = null;
		}

		/* Data loading */
		Map<BCnCustomerType, Integer> customerOverviewMap = customerDAO.getCustomerOverviewMap(
				mandantId,
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				salesAreaResponsibleUserId,
				onlyDirectCustomerCare,
				dealerUserContext);

		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleUserOTO = customerTOHelper.createUserOTO(salesAreaResponsibleUserEO);

		if (salesAreaResponsibleUserOTO == null) {
			salesAreaResponsibleUserOTO = this.customerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					null,
					BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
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
					mandantId,
					customerSecurityCondition.getDealerIds(),
					customerSecurityCondition.getIsDealerBroker(),
					salesAreaResponsibleUserId,
					BCnCustomerType.CUSTOMER);
			List<BCcCustomerClassificationEO> customerClassificationList = customerDAO.getCustomerClassificationList(
					mandantId,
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
				dealerUserContext,
				onlyDirectCustomerCare,
				salesAreaResponsibleUserOTO,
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

		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(customerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = customerTOResolver.findSalesAreaResponsibleB2bUser(customerEO);

		BCiCustomerInfoOTO customerInfoOTO = customerTOHelper.fillCustomerInfoOTO(
				new BCcgdCustomerInfoOTO(),
				customerEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO);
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

		BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(aCustomerId);

		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(customerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = customerTOResolver.findSalesAreaResponsibleB2bUser(customerEO);

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerTOResolver.getOtherMandantCustomerLinks(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel customerDeletionPermissionLevel = customerSecurityResolver.resolveCustomerDeletionPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerOtherMandantLinkingPermissionLevel = customerSecurityResolver.resolveCustomerOtherMandantLinkingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerOtherMandantUnlinkingPermissionLevel = customerSecurityResolver.resolveCustomerOtherMandantUnlinkingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel carBonusApplicationCreationPermissionLevel = carSecurityResolver.resolveCarBonusApplicationCreationPermissionLevel(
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
		BCnPermissionLevel viewCustomerAddressDataPermissionLevel = customerSecurityResolver.resolveCustomerAddressDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerCareDataPermissionLevel = customerSecurityResolver.resolveCustomerCareDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerCareB2bDataPermissionLevel = customerSecurityResolver.resolveCustomerCareB2bDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerProfileDataPermissionLevel = customerSecurityResolver.resolveCustomerProfileDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerInterestDataPermissionLevel = customerSecurityResolver.resolveCustomerInterestDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerContractDataPermissionLevel = customerSecurityResolver.resolveCustomerContractDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCarBonusApplicationListPermissionLevel = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel = carSecurityResolver.resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerDealerAccessDataPermissionLevel = customerSecurityResolver.resolveCustomerDealerAccessDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerSubsidiaryDataPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerUserManagementDataPermissionLevel = customerSecurityResolver.resolveCustomerUserManagementDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCnPermissionLevel viewCustomerMainCustomerPersonPermissionLevel = customerSecurityResolver.resolveCustomerMainCustomerPersonViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerPhonePermissionLevel = customerSecurityResolver.resolveCustomerPhoneViewingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerDetailOTO customerDetailOTO = customerTOHelper.fillCustomerDetailOTO(
				new BCcgdCustomerDetailOTO(),
				customerEO,
				mainCustomerPersonEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO,
				otherMandantCustomerLinksOTO,
				customerDeletionPermissionLevel,
				customerOtherMandantLinkingPermissionLevel,
				customerOtherMandantUnlinkingPermissionLevel,
				carBonusApplicationCreationPermissionLevel,
				viewCustomerContactListPermissionLevel,
				viewCustomerPersonListPermissionLevel,
				viewCustomerDocumentListPermissionLevel,
				viewCustomerAddressDataPermissionLevel,
				viewCustomerCareDataPermissionLevel,
				viewCustomerProfileDataPermissionLevel,
				viewCustomerInterestDataPermissionLevel,
				viewCustomerContractDataPermissionLevel,
				viewCarBonusApplicationListPermissionLevel,
				viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel,
				viewCustomerDealerAccessDataPermissionLevel,
				viewCustomerSubsidiaryDataPermissionLevel,
				viewCustomerUserManagementDataPermissionLevel,
				viewCustomerMainCustomerPersonPermissionLevel,
				viewCustomerPhonePermissionLevel,
				viewCustomerCareB2bDataPermissionLevel);

		return customerDetailOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerWizardOTO getCustomerWizard(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(aCustomerId);
		BCcCustomerContractEO customerContractEO = customerEO.getLastCustomerContract();

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				true);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				true);

		BCiCustomerAddressDataOTO customerAddressDataOTO = resolveCustomerAddressData(sessionUser, customerEO, customerFieldSecurityCondition);
		BCiCustomerCareDataOTO customerCareDataOTO = resolveCustomerCareData(sessionUser, customerEO, customerFieldSecurityCondition);
		BCiCustomerProfileDataOTO customerProfileDataOTO = resolveCustomerProfileData(sessionUser, customerEO, customerFieldSecurityCondition);

		BCiCustomerPersonDetailOTO mainCustomerPersonDetailOTO;
		if (mainCustomerPersonEO == null) {
			mainCustomerPersonDetailOTO = resolveCustomerPersonDetailForNewCustomerPerson(
					sessionUser,
					customerEO,
					customerPersonFieldSecurityCondition,
					true);
		}
		else {
			mainCustomerPersonDetailOTO = resolveCustomerPersonDetail(
					sessionUser,
					mainCustomerPersonEO,
					customerPersonFieldSecurityCondition,
					true);
		}

		BCiCustomerContractDetailOTO customerContractDetailOTO;
		BCnPermissionLevel customerContractCreationPermissionLevel;
		if (customerContractEO == null) {
			customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationPermissionLevel(
					sessionUser,
					aCustomerId);
			if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
				customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationIncludingCustomerModificationPermissionLevel(
						sessionUser,
						aCustomerId);
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
				customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetailForNewCustomerContract(
						sessionUser,
						aCustomerId,
						false,
						false);
			}
			else {
				customerContractDetailOTO = null;
				customerContractCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			customerContractDetailOTO = null;
			customerContractCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerWizardOTO customerWizardOTO = customerTOHelper.fillCustomerWizard(
				new BCcgdCustomerWizardOTO(),
				customerAddressDataOTO,
				customerCareDataOTO,
				customerProfileDataOTO,
				mainCustomerPersonDetailOTO,
				customerContractDetailOTO,
				null,
				customerContractCreationPermissionLevel);

		return customerWizardOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER, paramName = DEALER_ID_PARAM_NAME)
	public BCiCustomerWizardOTO getCustomerWizardForNewCustomer(BCiNewCustomerWizardDataITO aNewCustomerWizardDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO;
		if (aNewCustomerWizardDataITO.getDealerId() == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(aNewCustomerWizardDataITO.getDealerId(), LockMode.NONE);
		}

		boolean customerContractIncluded = aNewCustomerWizardDataITO.isCustomerContractIncluded();

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				null,
				customerContractIncluded);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerContractIncluded);

		/* External customer info */
		BCiExternalCustomerInfoOTO externalCustomerInfoOTO;
		if ((aNewCustomerWizardDataITO.getExternalSystemId() != null) && (aNewCustomerWizardDataITO.getExternalCustomerIdent() != null)) {
			externalCustomerInfoOTO = this.customerTOHelper.fillExternalCustomerInfoOTO(
					new BCcgdExternalCustomerInfoOTO(),
					aNewCustomerWizardDataITO.getExternalSystemId(),
					aNewCustomerWizardDataITO.getExternalCustomerIdent());
		}
		else {
			externalCustomerInfoOTO = null;
		}

		/* Customer address data */

		BCnPermissionLevel customerAddressDataModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewCustomerPhonePermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewCustomerFaxPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewCustomerEmailPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerTypeModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		BCnPermissionLevel customerOriginGroupModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerOriginModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCcCustomerOriginGroupEO customerOriginGroupEO;
		if (currentUserRole.isDealerUserRole()) {
			List<BCcCustomerOriginGroupEO> customerOriginGroupList = customerDAO.getCustomerOriginGroupList(
					sessionUser.getCurrentMandantId(),
					true,
					true);
			if (customerOriginGroupList.size() == 1) {
				customerOriginGroupEO = customerOriginGroupList.get(0);
			}
			else {
				customerOriginGroupEO = null;
			}
		}
		else {
			customerOriginGroupEO = null;
		}

		BCnCustomerType[] availableCustomerTypes = resolveAvailableCustomerTypes(
				BCnCustomerType.PROSPECTIVE_CUSTOMER,
				customerTypeModificationPermissionLevel);
		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();

		List<BCiFieldDescriptorOTO> customerAddressDataFieldDescriptionList = resolveCustomerAddressDataFieldDescriptionList(
				customerFieldSecurityCondition);

		BCiCustomerAddressDataOTO customerAddressDataOTO = customerTOHelper.fillCustomerAddressDataOTOForNewCustomer(
				new BCcgdCustomerAddressDataOTO(),
				aNewCustomerWizardDataITO.getCustomerName(),
				aNewCustomerWizardDataITO.getStreet(),
				aNewCustomerWizardDataITO.getStreetNumber(),
				aNewCustomerWizardDataITO.getCity(),
				aNewCustomerWizardDataITO.getZip(),
				customerOriginGroupEO,
				customerAddressDataModificationPermissionLevel,
				viewCustomerPhonePermissionLevel,
				viewCustomerFaxPermissionLevel,
				viewCustomerEmailPermissionLevel,
				customerTypeModificationPermissionLevel,
				customerOriginGroupModificationPermissionLevel,
				customerOriginModificationPermissionLevel,
				availableCustomerTypes,
				availableEmailSupportTypeList,
				customerAddressDataFieldDescriptionList);

		/* Customer care data */

		if (dealerEO != null) {
			validateCustomerDealer(sessionUser, dealerEO);
		}
		else {
			if (currentUserRole.isDealerUserRole()) {
				dealerEO = dealerDAO.getDealer(sessionUser.getCurrentDealerId(), LockMode.NONE);
			}
			else {
				List<BCcDealerEO> mandantDealerList = dealerDAO.resolveDealerList(
						sessionUser.getCurrentMandantId(),
						null,
						null,
						null,
						true,
						null,
						null,
						true,
						null);
				if (mandantDealerList.isEmpty()) {
					dealerEO = null;
				}
				else {
					dealerEO = mandantDealerList.get(0);
				}
			}
		}

		BCcDealerEO mainDealerEO = dealerEO == null ? null : dealerEO.getMainDealer();
		if (mainDealerEO == null) {
			mainDealerEO = dealerEO;
		}

		BCcUserEO salesAreaResponsibleB2bUserEO;
		if (dealerEO == null) {
			salesAreaResponsibleB2bUserEO = null;
		}
		else {
			salesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(dealerEO);
		}

		BCnCustomerCareType customerCareType;
		if (currentUserRole.isDealerUserRole()) {
			customerCareType = BCnCustomerCareType.DEALER;
		}
		else {
			customerCareType = BCnCustomerCareType.KEY_ACCOUNT_MANAGER;
		}

		BCnPermissionLevel customerCareDataModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerCareB2bDataViewingPermissionLevel = customerSecurityResolver.resolveCustomerCareB2bDataViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel mainDealerModificationPermissionLevel = customerSecurityResolver.resolveMainDealerModificationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel preferredKamSalesAreaModificationPermissionLevel = customerSecurityResolver.resolvePreferredKamSalesAreaModificationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel customerCareTypeModificationPermissionLevel = customerSecurityResolver.resolveCustomerCareTypeModificationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel customerClassificationModificationPermissionLevel = customerSecurityResolver.resolveCustomerClassificationModificationPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel kamSalesAreaGenerationReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				sessionUser);

		List<BCiFieldDescriptorOTO> customerCareDataFieldDescriptionList = resolveCustomerCareDataFieldDescriptionList(
				customerFieldSecurityCondition);

		List<BCnCustomerCareType> availableCustomerCareTypeList = resolveAvailableCustomerCareTypeList(dealerEO);

		BCiCustomerCareDataOTO customerCareDataOTO = customerTOHelper.fillCustomerCareDataOTOForNewCustomer(
				new BCcgdCustomerCareDataOTO(),
				mainDealerEO,
				dealerEO,
				null,
				salesAreaResponsibleB2bUserEO,
				customerCareType,
				customerCareDataModificationPermissionLevel,
				customerCareB2bDataViewingPermissionLevel,
				usedCarDealerTypeNameViewingPermissionLevel,
				kamSalesAreaGenerationReportPermissionLevel,
				mainDealerModificationPermissionLevel,
				preferredKamSalesAreaModificationPermissionLevel,
				customerCareTypeModificationPermissionLevel,
				customerClassificationModificationPermissionLevel,
				customerCareDataFieldDescriptionList,
				availableCustomerCareTypeList);

		/* Customer profile */

		BCcCustomerVehicleSegmentData customerVehicleSegmentData = customerTOResolver.resolveCustomerVehicleSegmentData(sessionUser, null);

		BCnPermissionLevel customerProfileDataModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCiFieldDescriptorOTO> customerProfileDataFieldDescriptionList = resolveCustomerProfileDataFieldDescriptionList(
				customerFieldSecurityCondition);
		List<BCnCustomerField> mandatoryFieldList = customerFieldSecurityCondition.getMandatoryFieldList();
		boolean vehicleSegmentMandatory = mandatoryFieldList.contains(BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT);
		boolean detailedSegmentMandatory = resolveIsDetailedCustomerVehicleSegmentMandatory(sessionUser, vehicleSegmentMandatory);

		BCiCustomerProfileDataOTO customerProfileDataOTO = customerTOHelper.fillCustomerProfileDataOTOForNewCustomer(
				new BCcgdCustomerProfileDataOTO(),
				customerVehicleSegmentData.getVehicleSegmentList(),
				customerVehicleSegmentData.getTotalVehicleCount(),
				customerVehicleSegmentData.getEstimatedVehicleCount(),
				customerProfileDataModificationPermissionLevel,
				vehicleSegmentMandatory,
				detailedSegmentMandatory,
				customerProfileDataFieldDescriptionList);

		/* Main customer person */
		BCiCustomerPersonDetailOTO mainCustomerPersonDetailOTO = resolveCustomerPersonDetailForNewCustomerPerson(
				sessionUser,
				null,
				customerPersonFieldSecurityCondition,
				true);

		/* Customer contract */
		BCiCustomerContractDetailOTO customerContractDetailOTO;
		BCnPermissionLevel customerContractCreationPermissionLevel;

		if (customerContractIncluded) {
			customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationPermissionLevel(sessionUser, null);
			if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
				throw new AccessDeniedException("The customer contract can't be created for the new customer!");
			}

			customerContractDetailOTO = customerContractTOResolver.resolveCustomerContractDetailForNewCustomerContract(
					sessionUser,
					null,
					false,
					false);
		}
		else {
			customerContractCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerContractDetailOTO = null;
		}

		BCiCustomerWizardOTO customerWizardOTO = customerTOHelper.fillCustomerWizard(
				new BCcgdCustomerWizardOTO(),
				customerAddressDataOTO,
				customerCareDataOTO,
				customerProfileDataOTO,
				mainCustomerPersonDetailOTO,
				customerContractDetailOTO,
				externalCustomerInfoOTO,
				customerContractCreationPermissionLevel);

		return customerWizardOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER, paramName = "aNewCustomerITO.customerCare.dealerId")
	public BCiCustomerCreationResultOTO createCustomer(BCiNewCustomerITO aNewCustomerITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCiNewCustomerAddressDataITO customerAddressDataITO = aNewCustomerITO.getCustomerAddress();
		BCiNewCustomerCareDataITO customerCareDataITO = aNewCustomerITO.getCustomerCare();
		BCiNewCustomerProfileDataITO customerProfileDataITO = aNewCustomerITO.getCustomerProfile();
		BCiCustomerPersonITO mainCustomerPersonITO = aNewCustomerITO.getMainCustomerPerson();
		BCiCustomerContractITO customerContractITO = aNewCustomerITO.getCustomerContract();

		/* Create new customer EO */
		BCcCustomerEO newCustomerEO = new BCcCustomerEO();
		newCustomerEO.setNewCustomer(false);
		newCustomerEO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				null,
				customerContractITO != null);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerContractITO != null);

		updateCustomerAddressData(sessionUser, newCustomerEO, customerAddressDataITO, customerFieldSecurityCondition);
		updateCustomerCareData(sessionUser, newCustomerEO, customerCareDataITO, customerFieldSecurityCondition);
		updateCustomerProfileData(sessionUser, newCustomerEO, customerProfileDataITO, customerFieldSecurityCondition);

		newCustomerEO = customerDAO.insertCustomer(newCustomerEO);
		customerCoreService.updateCustomerType(newCustomerEO.getCustomerId());
		customerCoreService.updateCustomerResponsibleUsers(newCustomerEO.getCustomerId());

		/* Update customer vehicle segments */
		updateCustomerVehicleSegments(sessionUser, newCustomerEO, customerProfileDataITO);

		/* Creates main customer person */
		createCustomerPerson(sessionUser, newCustomerEO, mainCustomerPersonITO, customerPersonFieldSecurityCondition);

		if (customerContractITO != null) {
			customerSecurityResolver.excludeCustomerContractResponsibleUsersValidation();
			try {
				BCnPermissionLevel customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationPermissionLevel(
						sessionUser,
						newCustomerEO.getCustomerId());
				if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
					throw new AccessDeniedException("The customer contract can't be created for the new customer!");
				}

				BCcCustomerContractEO newCustomerContractEO = new BCcCustomerContractEO();
				newCustomerContractEO.setCustomer(newCustomerEO);
				newCustomerContractEO.setDealer(newCustomerEO.getDealer());
				newCustomerContractEO.setFollowUpContract(null);

				customerContractTOResolver.updateCustomerContract(sessionUser, newCustomerContractEO, customerContractITO);
			}
			finally {
				customerSecurityResolver.resetCustomerContractResponsibleUsersValidation();
			}
		}

		BCiExternalCustomerInfoITO externalSystemInfoITO = aNewCustomerITO.getExternalCustomerInfo();

		/* Creates relation between internal and external customer */
		if (externalSystemInfoITO != null) {
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemInfoITO.getExternalSystemId());

			BCcExternalCustomerEO newExternalCustomerEO = new BCcExternalCustomerEO();
			newExternalCustomerEO.setExternalSystem(externalSystemEO);
			newExternalCustomerEO.setCustomer(newCustomerEO);
			newExternalCustomerEO.setExternalCustomerIdent(externalSystemInfoITO.getExternalCustomerIdent());

			customerDAO.insertExternalCustomer(newExternalCustomerEO);
		}

		/* Fill the result */

		BCnPermissionLevel copyAndLinkCustomerWithOtherMandantPermissionLevel = customerSecurityResolver.resolveCustomerOtherMandantCopyingAndLinkingPermissionLevel(
				sessionUser,
				newCustomerEO.getCustomerId());

		BCiCustomerCreationResultOTO customerCreationResultOTO = customerTOHelper.fillCustomerCreationResultOTO(
				new BCcgdCustomerCreationResultOTO(),
				newCustomerEO,
				copyAndLinkCustomerWithOtherMandantPermissionLevel);

		return customerCreationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER, paramName = "aChangedCustomerITO.customerAddress.customerId")
	public void modifyCustomer(BCiChangedCustomerITO aChangedCustomerITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiChangedCustomerAddressDataITO customerAddressDataITO = aChangedCustomerITO.getCustomerAddress();
		BCiChangedCustomerCareDataITO customerCareDataITO = aChangedCustomerITO.getCustomerCare();
		BCiChangedCustomerProfileDataITO customerProfileDataITO = aChangedCustomerITO.getCustomerProfile();

		BCiCustomerPersonITO newMainCustomerPersonITO = aChangedCustomerITO.getNewMainCustomerPerson();
		BCiChangedCustomerPersonITO changedMainCustomerPersonITO = aChangedCustomerITO.getChangedMainCustomerPerson();

		BCiCustomerContractITO customerContractITO = aChangedCustomerITO.getCustomerContract();

		/* Data validation */
		if ((newMainCustomerPersonITO != null) & (changedMainCustomerPersonITO != null)) {
			throw new IllegalArgumentException("Either \"new\" or \"changed\" customer person data are allowed!");
		}

		/* Data loading */
		BCcDataId customerId = customerAddressDataITO.getCustomerId();

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		boolean customerContractRequired = (customerContractITO != null) || (customerEO.getLastCustomerContract() != null);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerContractRequired);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerContractRequired);

		updateCustomerAddressData(sessionUser, customerEO, customerAddressDataITO, customerFieldSecurityCondition);
		updateCustomerCareData(sessionUser, customerEO, customerCareDataITO, customerFieldSecurityCondition);
		updateCustomerProfileData(sessionUser, customerEO, customerProfileDataITO, customerFieldSecurityCondition);

		customerEO.setChangeTimestamp(customerAddressDataITO.getChangeTimestamp());

		/* Update customer vehicle segments */
		updateCustomerVehicleSegments(sessionUser, customerEO, customerProfileDataITO);

		customerCoreService.updateCustomerType(customerId);
		customerCoreService.updateCustomerResponsibleUsers(customerId);

		if (newMainCustomerPersonITO != null) {
			/* Creates the main customer person */
			createCustomerPerson(sessionUser, customerEO, newMainCustomerPersonITO, customerPersonFieldSecurityCondition);
		}
		if (changedMainCustomerPersonITO != null) {
			/* Modifies the main customer person */
			BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(
					changedMainCustomerPersonITO.getCustomerPersonId(),
					LockMode.PESSIMISTIC_WRITE);

			modifyCustomerPerson(sessionUser, customerPersonEO, changedMainCustomerPersonITO, customerPersonFieldSecurityCondition);
		}

		if (customerContractITO != null) {
			customerSecurityResolver.excludeCustomerContractResponsibleUsersValidation();
			try {
				/* Creates the new customer contract */
				BCnPermissionLevel customerContractCreationPermissionLevel = customerSecurityResolver.resolveCustomerContractCreationPermissionLevel(
						sessionUser,
						customerId);
				if (!BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
					throw new AccessDeniedException("The customer contract can't be created for the customer [" + customerId + "]!");
				}

				BCcCustomerContractEO newCustomerContractEO = new BCcCustomerContractEO();
				newCustomerContractEO.setCustomer(customerEO);
				newCustomerContractEO.setDealer(customerEO.getDealer());
				newCustomerContractEO.setFollowUpContract(null);

				customerContractTOResolver.updateCustomerContract(sessionUser, newCustomerContractEO, customerContractITO);
			}
			finally {
				customerSecurityResolver.resetCustomerContractResponsibleUsersValidation();
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	public void deleteCustomer(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.PESSIMISTIC_WRITE);

		customerDAO.deleteCustomer(customerEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.LINK_CUSTOMER_WITH_OTHER_MANDANT, paramName = CUSTOMER_ID_PARAM_NAME)
	public void linkCustomerWithOtherMandant(BCcDataId aCustomerId, BCcDataId[] aLinkedCustomerIds) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCnMandant> otherMandantList = BCsCommonUtils.resolveOtherMandantList(customerEO.getMandant().getMandant());

		List<BCcCustomerEO> newLinkedCustomerList = new ArrayList<>();

		for (BCcDataId linkedCustomerId : aLinkedCustomerIds) {
			BCcCustomerEO linkedCustomerEO = customerDAO.getCustomer(linkedCustomerId, LockMode.NONE);
			BCnMandant linkedMandant = linkedCustomerEO.getMandant().getMandant();
			if (!otherMandantList.remove(linkedMandant)) {
				throw new IllegalStateException("Unsupported mandant [" + linkedMandant + "]!");
			}

			List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(linkedCustomerEO.getCustomerId());
			if (!linkedCustomerList.isEmpty()) {
				throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERHASBEENALREADYLINKED), null);
			}

			newLinkedCustomerList.add(linkedCustomerEO);
		}

		if (!otherMandantList.isEmpty()) {
			throw new IllegalArgumentException("Only customers of all mandants can be linked together. Some mandant is missing!");
		}

		linkCustomers(customerEO, newLinkedCustomerList);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.UNLINK_CUSTOMER_FROM_OTHER_MANDANT, paramName = CUSTOMER_ID_PARAM_NAME)
	public void unlinkCustomerFromOtherMandant(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcCustomerMandantGroupEO customerMandantGroupEO = customerDAO.findCustomerMandantGroup(aCustomerId);
		if (customerMandantGroupEO == null) {
			throw new BCxDataNotFoundException("The customer [" + aCustomerId + "] is not linked!");
		}

		customerDAO.deleteCustomerMandantGroup(customerMandantGroupEO);

		/* Delete of linked contacts of the given customer */

		List<BCcContactMandantGroupEO> contactMandantGroupList = contactDAO.getContactMandantGroupList(aCustomerId);
		for (BCcContactMandantGroupEO contactMandantGroupEO : contactMandantGroupList) {
			contactDAO.deleteContactMandantGroup(contactMandantGroupEO);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.LINK_CUSTOMER_WITH_OTHER_MANDANT, paramName = CUSTOMER_ID_PARAM_NAME)
	public List<BCnMandant> getAvailableOtherMandantList(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		List<BCnMandant> otherMandantList = BCsCommonUtils.resolveOtherMandantList(customerEO.getMandant().getMandant());
		return otherMandantList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.COPY_AND_LINK_CUSTOMER_WITH_OTHER_MANDANT, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerCopyingAndLinkingResultOTO copyAndLinkCustomerWithOtherMandant(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.PESSIMISTIC_WRITE);

		List<BCnMandant> otherMandantList = BCsCommonUtils.resolveOtherMandantList(customerEO.getMandant().getMandant());

		List<BCcCustomerEO> newLinkedCustomerList = new ArrayList<>();
		for (BCnMandant otherMandant : otherMandantList) {

			BCcDealerEO dealerEO = resolveMandantDealer(otherMandant);

			BCcSalesAreaEO preferredKamSalesAreaEO;
			if (customerEO.getPreferredKamSalesArea() == null) {
				preferredKamSalesAreaEO = null;
			}
			else {
				preferredKamSalesAreaEO = systemDAO.findLinkedSalesArea(customerEO.getPreferredKamSalesArea().getSalesAreaId(), otherMandant);
				if (preferredKamSalesAreaEO == null) {
					throw new IllegalStateException("The sales area [" + customerEO.getPreferredKamSalesArea().getSalesAreaName()
							+ "] hasn't been found for mandant [" + otherMandant + "]!");
				}
			}

			BCcCustomerOriginEO customerOriginEO;
			if (customerEO.getCustomerOrigin() == null) {
				customerOriginEO = null;
			}
			else {
				customerOriginEO = customerDAO.findLinkedCustomerOrigin(customerEO.getCustomerOrigin().getCustomerOriginId(), otherMandant);
			}

			BCcCustomerClassificationEO customerClassificationEO;
			if (customerEO.getCustomerClassification() == null) {
				customerClassificationEO = null;
			}
			else {
				customerClassificationEO = customerDAO.findLinkedCustomerClassification(
						customerEO.getCustomerClassification().getCustomerClassificationId(),
						otherMandant);
				if (customerClassificationEO == null) {
					throw new IllegalStateException("The customer classification ["
							+ customerEO.getCustomerClassification().getCustomerClassificationCode() + "] hasn't been found for mandant [" + otherMandant
							+ "]!");
				}
			}

			BCcFinancingProviderEO financingProviderEO;
			if (customerEO.getFinancingProvider() == null) {
				financingProviderEO = null;
			}
			else {
				financingProviderEO = systemDAO.findLinkedFinancingProvider(
						customerEO.getFinancingProvider().getFinancingProviderId(),
						otherMandant);
			}

			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			BCcCustomerEO newCustomerEO = new BCcCustomerEO();
			newCustomerEO.setNewCustomer(false);
			newCustomerEO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);

			/* Customer address data */
			newCustomerEO.setCustomerName(customerEO.getCustomerName());
			newCustomerEO.setStreet(customerEO.getStreet());
			newCustomerEO.setStreetNumber(customerEO.getStreetNumber());
			newCustomerEO.setCity(customerEO.getCity());
			newCustomerEO.setZip(customerEO.getZip());
			newCustomerEO.setPhone(customerEO.getPhone());
			newCustomerEO.setFax(customerEO.getFax());
			newCustomerEO.setEmail(customerEO.getEmail());
			newCustomerEO.setNoEmailReason(customerEO.getNoEmailReason());
			newCustomerEO.setEmailSupportType(customerEO.getEmailSupportType());
			newCustomerEO.setWww(customerEO.getWww());
			newCustomerEO.setCustomerBuyPhaseState(customerEO.getCustomerBuyPhaseState());
			newCustomerEO.setCustomerOrigin(customerOriginEO);
			newCustomerEO.setCustomerAddressChangedBy(userEO);
			newCustomerEO.setCustomerAddressChangedAt(currentDate);
			newCustomerEO.setEmailChangedBy(userEO);
			newCustomerEO.setEmailChangedAt(currentDate);

			/* Customer care data */
			newCustomerEO.setDealer(dealerEO);
			newCustomerEO.setResponsibleDealerPerson(null);
			newCustomerEO.setPreferredKamSalesArea(preferredKamSalesAreaEO);
			newCustomerEO.setCustomerCareType(customerEO.getCustomerCareType());
			newCustomerEO.setCustomerClassification(customerClassificationEO);

			/* Customer profile data */
			newCustomerEO.setCustomerBranch(null);
			newCustomerEO.setEmployeeCount(customerEO.getEmployeeCount());
			newCustomerEO.setPrivateVehicleLifetime(customerEO.getPrivateVehicleLifetime());
			newCustomerEO.setAnnualPrivateVehicleMileage(customerEO.getAnnualPrivateVehicleMileage());
			newCustomerEO.setCommercialVehicleLifetime(customerEO.getCommercialVehicleLifetime());
			newCustomerEO.setAnnualCommercialVehicleMileage(customerEO.getAnnualCommercialVehicleMileage());
			newCustomerEO.setVehicleAnnualDemand(customerEO.getVehicleAnnualDemand());
			newCustomerEO.setVehicleAnnualDemandForMandant(customerEO.getVehicleAnnualDemandForMandant());
			newCustomerEO.setFinancingType(customerEO.getFinancingType());
			newCustomerEO.setFinancingProviderName(customerEO.getFinancingProviderName());
			newCustomerEO.setFinancingProvider(financingProviderEO);
			newCustomerEO.setCustomerProfileChangedBy(userEO);
			newCustomerEO.setCustomerProfileChangedAt(currentDate);

			newCustomerEO = customerDAO.insertCustomer(newCustomerEO);
			customerCoreService.updateCustomerType(newCustomerEO.getCustomerId());
			customerCoreService.updateCustomerResponsibleUsers(newCustomerEO.getCustomerId());

			/* Customer persons */

			Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
			for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
				copyCustomerPerson(sessionUser, customerPersonEO, newCustomerEO, userEO, currentDate);
			}

			/* Send customer confirmation email */

			boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
					newCustomerEO.getEmail(),
					null,
					newCustomerEO.getEmailSupportType(),
					null);

			if (sendConfirmationEmail) {
				sendCustomerEmailSupportTypeConfirmationEmail(sessionUser, newCustomerEO);
			}

			newLinkedCustomerList.add(newCustomerEO);
		}

		/* Link all customers */

		linkCustomers(customerEO, newLinkedCustomerList);

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerTOResolver.getOtherMandantCustomerLinks(
				sessionUser,
				aCustomerId);

		BCiCustomerCopyingAndLinkingResultOTO customerCopyingAndLinkingResultOTO = customerTOHelper.fillCustomerCopyingAndLinkingResultOTO(
				new BCcgdCustomerCopyingAndLinkingResultOTO(),
				otherMandantCustomerLinksOTO);

		return customerCopyingAndLinkingResultOTO;
	}

	/**
	 * Resolves the mandant dealer for given mandant
	 *
	 * @param aMandant mandant
	 * @return the mandant dealer
	 */
	private BCcDealerEO resolveMandantDealer(BCnMandant aMandant) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcDealerEO> mandantDealerList = dealerDAO.resolveDealerList(
				mandantEO.getMandantId(),
				null,
				null,
				null,
				true,
				null,
				null,
				null,
				null);
		if (mandantDealerList.size() != 1) {
			throw new IllegalStateException("The particular mandant dealer for the mandant [" + aMandant + "] hasn't been found!");
		}
		BCcDealerEO dealerEO = mandantDealerList.get(0);
		return dealerEO;
	}

	private BCcCustomerPersonEO copyCustomerPerson(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcCustomerEO aNewCustomerEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPersonEO newCustomerPersonEO = new BCcCustomerPersonEO();
		newCustomerPersonEO.setCustomer(aNewCustomerEO);
		newCustomerPersonEO.setSalutation(aCustomerPersonEO.getSalutation());
		newCustomerPersonEO.setTitle(aCustomerPersonEO.getTitle());
		newCustomerPersonEO.setFirstName(aCustomerPersonEO.getFirstName());
		newCustomerPersonEO.setLastName(aCustomerPersonEO.getLastName());
		newCustomerPersonEO.setStreet(aCustomerPersonEO.getStreet());
		newCustomerPersonEO.setStreetNumber(aCustomerPersonEO.getStreetNumber());
		newCustomerPersonEO.setCity(aCustomerPersonEO.getCity());
		newCustomerPersonEO.setZip(aCustomerPersonEO.getZip());
		newCustomerPersonEO.setBusinessPhone(aCustomerPersonEO.getBusinessPhone());
		newCustomerPersonEO.setPrivatePhone(aCustomerPersonEO.getPrivatePhone());
		newCustomerPersonEO.setMobile(aCustomerPersonEO.getMobile());
		newCustomerPersonEO.setFax(aCustomerPersonEO.getFax());
		newCustomerPersonEO.setEmail(aCustomerPersonEO.getEmail());
		newCustomerPersonEO.setNoEmailReason(aCustomerPersonEO.getNoEmailReason());
		newCustomerPersonEO.setEmailSupportType(aCustomerPersonEO.getEmailSupportType());
		newCustomerPersonEO.setEmailChangedBy(aUserEO);
		newCustomerPersonEO.setEmailChangedAt(aCurrentDate);
		newCustomerPersonEO.setBirthday(aCustomerPersonEO.getBirthday());
		newCustomerPersonEO.setJobName(aCustomerPersonEO.getJobName());
		newCustomerPersonEO.setMain(aCustomerPersonEO.isMain());
		newCustomerPersonEO.setDriver(aCustomerPersonEO.isDriver());
		newCustomerPersonEO.setActive(aCustomerPersonEO.isActive());
		newCustomerPersonEO.setComment(aCustomerPersonEO.getComment());

		BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();

		BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO;
		if (lastConsentToPersonalDataProcessingEO == null) {
			newConsentToPersonalDataProcessingEO = null;
		}
		else {
			newConsentToPersonalDataProcessingEO = new BCcConsentToPersonalDataProcessingEO();
			newConsentToPersonalDataProcessingEO.setCustomerPerson(newCustomerPersonEO);
			newConsentToPersonalDataProcessingEO.setConsentGiven(lastConsentToPersonalDataProcessingEO.getConsentGiven());
			newConsentToPersonalDataProcessingEO.setConsentChangedBy(aUserEO);
			newConsentToPersonalDataProcessingEO.setConsentChangedAt(aCurrentDate);
			newConsentToPersonalDataProcessingEO.setPhoneNotAllowed(lastConsentToPersonalDataProcessingEO.isPhoneNotAllowed());
			newConsentToPersonalDataProcessingEO.setMobileNotAllowed(lastConsentToPersonalDataProcessingEO.isMobileNotAllowed());
			newConsentToPersonalDataProcessingEO.setEmailNotAllowed(lastConsentToPersonalDataProcessingEO.isEmailNotAllowed());
			newConsentToPersonalDataProcessingEO.setPostNotAllowed(lastConsentToPersonalDataProcessingEO.isPostNotAllowed());
			newConsentToPersonalDataProcessingEO.setUndeliverableAddress(lastConsentToPersonalDataProcessingEO.isUndeliverableAddress());
			newConsentToPersonalDataProcessingEO.setMarketResearchNotAllowed(lastConsentToPersonalDataProcessingEO.isMarketResearchNotAllowed());
			newConsentToPersonalDataProcessingEO.setIncorrectAddress(lastConsentToPersonalDataProcessingEO.isIncorrectAddress());
			newConsentToPersonalDataProcessingEO.setCustomerPersonDeceased(lastConsentToPersonalDataProcessingEO.isCustomerPersonDeceased());
		}

		newCustomerPersonEO = customerDAO.insertCustomerPerson(newCustomerPersonEO, newConsentToPersonalDataProcessingEO);

		BCnMandant mandant = aNewCustomerEO.getMandant().getMandant();

		Collection<BCcCustomerPersonInterestEO> customerPersonInterestCollection = aCustomerPersonEO.getCustomerPersonInterestCollection();
		for (BCcCustomerPersonInterestEO customerPersonInterestEO : customerPersonInterestCollection) {

			BCcCustomerInterestEO customerInterestEO = customerDAO.findLinkedCustomerInterest(
					customerPersonInterestEO.getCustomerInterestId(),
					mandant);

			if (customerInterestEO != null) {

				BCcCustomerPersonInterestEO newCustomerPersonInterestEO = new BCcCustomerPersonInterestEO();
				newCustomerPersonInterestEO.setCustomerPerson(newCustomerPersonEO);
				newCustomerPersonInterestEO.setCustomerInterest(customerInterestEO);

				customerDAO.insertCustomerPersonInterest(newCustomerPersonInterestEO);
			}
		}

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				newCustomerPersonEO.getEmail(),
				null,
				newCustomerPersonEO.getEmailSupportType(),
				null);

		if (sendConfirmationEmail) {
			sendCustomerPersonEmailSupportTypeConfirmationEmail(aSessionUser, newCustomerPersonEO);
		}

		return newCustomerPersonEO;
	}

	private void linkCustomers(BCcCustomerEO aCustomerEO, List<BCcCustomerEO> aLinkedCustomerList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnMandant customerMandant = aCustomerEO.getMandant().getMandant();

		BCcCustomerEO peugeotCustomerEO = BCnMandant.PEUGEOT.equals(customerMandant) ? aCustomerEO : null;
		BCcCustomerEO citroenCustomerEO = BCnMandant.CITROEN.equals(customerMandant) ? aCustomerEO : null;
		BCcCustomerEO dsCustomerEO = BCnMandant.DS.equals(customerMandant) ? aCustomerEO : null;

		for (BCcCustomerEO linkedCustomerEO : aLinkedCustomerList) {
			BCnMandant linkedMandant = linkedCustomerEO.getMandant().getMandant();

			if (BCnMandant.PEUGEOT.equals(linkedMandant)) {
				if (peugeotCustomerEO != null) {
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERBELONGSTOTHESAMEMANDANT), null);
				}

				peugeotCustomerEO = linkedCustomerEO;
			}
			else if (BCnMandant.CITROEN.equals(linkedMandant)) {
				if (citroenCustomerEO != null) {
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERBELONGSTOTHESAMEMANDANT), null);
				}

				citroenCustomerEO = linkedCustomerEO;
			}
			else if (BCnMandant.DS.equals(linkedMandant)) {
				if (dsCustomerEO != null) {
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERBELONGSTOTHESAMEMANDANT), null);
				}

				dsCustomerEO = linkedCustomerEO;
			}
			else {
				throw new IllegalArgumentException("Unknown mandant [" + linkedMandant + "]!");
			}

		}
		if ((peugeotCustomerEO == null) || (citroenCustomerEO == null)) {
			throw new IllegalStateException("The peugeot and citroen customers are required!");
		}

		BCcCustomerMandantGroupEO customerMandantGroupEO = new BCcCustomerMandantGroupEO();
		customerMandantGroupEO.setPeugeotCustomer(peugeotCustomerEO);
		customerMandantGroupEO.setCitroenCustomer(citroenCustomerEO);
		customerMandantGroupEO.setDsCustomer(dsCustomerEO);

		customerDAO.insertCustomerMandantGroup(customerMandantGroupEO);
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
				customerEO.getLastCustomerContract() != null);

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

		BCnPermissionLevel customerAddressDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerAddressDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnPermissionLevel viewCustomerPhonePermissionLevel = customerSecurityResolver.resolveCustomerPhoneViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel viewCustomerFaxPermissionLevel = customerSecurityResolver.resolveCustomerFaxViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel viewCustomerEmailPermissionLevel = customerSecurityResolver.resolveCustomerEmailViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnPermissionLevel customerTypeModificationPermissionLevel = customerSecurityResolver.resolveCustomerTypeModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerOriginGroupModificationPermissionLevel = customerSecurityResolver.resolveCustomerOriginGroupModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());
		BCnPermissionLevel customerOriginModificationPermissionLevel = customerSecurityResolver.resolveCustomerOriginModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCnCustomerType[] availableCustomerTypes = resolveAvailableCustomerTypes(
				aCustomerEO.getCustomerType(),
				customerTypeModificationPermissionLevel);
		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();

		List<BCiFieldDescriptorOTO> customerAddressDataFieldDescriptionList = resolveCustomerAddressDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);

		BCiCustomerAddressDataOTO customerAddressDataOTO = customerTOHelper.fillCustomerAddressDataOTO(
				new BCcgdCustomerAddressDataOTO(),
				aCustomerEO,
				systemDAO.getCreateEntityUser(aCustomerEO),
				customerAddressDataModificationPermissionLevel,
				viewCustomerPhonePermissionLevel,
				viewCustomerFaxPermissionLevel,
				viewCustomerEmailPermissionLevel,
				customerTypeModificationPermissionLevel,
				customerOriginGroupModificationPermissionLevel,
				customerOriginModificationPermissionLevel,
				availableCustomerTypes,
				availableEmailSupportTypeList,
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

			if (BCnCustomerField.CUSTOMER_NAME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_NAME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_NAME;
			}
			else if (BCnCustomerField.CUSTOMER_NATIONAL_IDENT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_NATIONAL_IDENT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_ITO.CUSTOMER_NATIONAL_IDENT;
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
					fieldNameList.add(BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_ORIGIN_GROUP);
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
	public void modifyCustomerAddressData(BCiChangedCustomerAddressDataITO aChangedCustomerAddressDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerAddressDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		updateCustomerAddressData(sessionUser, customerEO, aChangedCustomerAddressDataITO, customerFieldSecurityCondition);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerAddressDataITO.getChangeTimestamp());

		customerCoreService.updateCustomerType(customerId);
		customerCoreService.updateCustomerResponsibleUsers(customerId);
	}

	/**
	 * Updates customer address data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerAddressDataITO Source data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void updateCustomerAddressData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerAddressDataITO aCustomerAddressDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerId = aCustomerEO.getCustomerId();
		BCcMandantEO mandantEO = aCustomerEO.getMandant();
		if (mandantEO == null) {
			mandantEO = systemDAO.getMandant(aSessionUser.getCurrentMandant());
		}

		BCcCustomerOriginEO customerOriginEO;
		if (aCustomerAddressDataITO.getCustomerOriginId() == null) {
			customerOriginEO = null;
		}
		else {
			customerOriginEO = customerDAO.getCustomerOrigin(aCustomerAddressDataITO.getCustomerOriginId());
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

		BCnPermissionLevel customerTypeModificationPermissionLevel = customerId == null ? BCnPermissionLevel.ENABLED
				: customerSecurityResolver.resolveCustomerTypeModificationPermissionLevel(aSessionUser, customerId);

		String email = StringUtils.isEmpty(aCustomerAddressDataITO.getEmail()) ? null : aCustomerAddressDataITO.getEmail();

		validateCustomerAddressData(aCustomerAddressDataITO, aCustomerFieldSecurityCondition);
		validateCustomerNationalIdent(aCustomerEO, aCustomerAddressDataITO.getCustomerNationalIdent());
		validateCustomerType(aCustomerEO, aCustomerAddressDataITO.getCustomerType(), customerTypeModificationPermissionLevel);
		validateCustomerOrigin(aSessionUser, customerOriginEO, aCustomerEO.getCustomerOrigin(), mandantEO);
		validateEmail(
				email,
				aCustomerEO.getEmail(),
				aCustomerAddressDataITO.getNoEmailReason(),
				aCustomerAddressDataITO.getEmailSupportType(),
				BCnConsentToPersonalDataProcessingType.GIVEN);

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				email,
				aCustomerEO.getEmail(),
				aCustomerAddressDataITO.getEmailSupportType(),
				aCustomerEO.getEmailSupportType());

		boolean customerEmailDataChanged = !BCsObjectUtils.objectsEqual(aCustomerEO.getEmail(), email)
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getNoEmailReason(), aCustomerAddressDataITO.getNoEmailReason())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getEmailSupportType(), aCustomerAddressDataITO.getEmailSupportType());

		boolean customerAddressDataChanged = !BCsObjectUtils.objectsEqual(
				aCustomerEO.getCustomerName(),
				aCustomerAddressDataITO.getCustomerName())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerNationalIdent(), aCustomerAddressDataITO.getCustomerNationalIdent())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getStreet(), aCustomerAddressDataITO.getStreet())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getStreetNumber(), aCustomerAddressDataITO.getStreetNumber())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getCity(), aCustomerAddressDataITO.getCity())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getZip(), aCustomerAddressDataITO.getZip())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getPhone(), aCustomerAddressDataITO.getPhone())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getFax(), aCustomerAddressDataITO.getFax())
				|| customerEmailDataChanged
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getWww(), aCustomerAddressDataITO.getWww())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerOrigin(), customerOriginEO);

		/* Fill customer EO */
		aCustomerEO.setCustomerName(aCustomerAddressDataITO.getCustomerName());
		aCustomerEO.setCustomerNationalIdent(aCustomerAddressDataITO.getCustomerNationalIdent());
		aCustomerEO.setStreet(aCustomerAddressDataITO.getStreet());
		aCustomerEO.setStreetNumber(aCustomerAddressDataITO.getStreetNumber());
		aCustomerEO.setCity(aCustomerAddressDataITO.getCity());
		aCustomerEO.setZip(aCustomerAddressDataITO.getZip());
		aCustomerEO.setPhone(aCustomerAddressDataITO.getPhone());
		aCustomerEO.setFax(aCustomerAddressDataITO.getFax());
		aCustomerEO.setEmail(email);
		aCustomerEO.setNoEmailReason(aCustomerAddressDataITO.getNoEmailReason());
		aCustomerEO.setEmailSupportType(aCustomerAddressDataITO.getEmailSupportType());
		aCustomerEO.setWww(aCustomerAddressDataITO.getWww());
		aCustomerEO.setCustomerBuyPhaseState(customerBuyPhaseState);
		aCustomerEO.setCustomerOrigin(customerOriginEO);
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

		if (sendConfirmationEmail) {
			sendCustomerEmailSupportTypeConfirmationEmail(aSessionUser, aCustomerEO);
		}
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

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_ADDRESS_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public void modifyCustomerEmailSupportType(
			BCcDataId aCustomerId,
			String aEmail,
			BCnEmailSupportType aEmailSupportType,
			Long aLinkCreateTimeMillis) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.PESSIMISTIC_WRITE);
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcCustomerOptInEmailEO customerOptInEmailEO = customerEO.getCustomerOptInEmailCollection().stream().findFirst().orElse(null);

		if (customerOptInEmailEO == null) {
			throw new IllegalArgumentException("No CustomerOptInEmail entry exists for this customer! [" + customerEO.getCustomerId() + "]");
		}

		Long optInMillis = customerOptInEmailEO.getSentAt().getTime();
		if (!optInMillis.equals(aLinkCreateTimeMillis)) {
			throw new BCxInvalidDataException("The link creation time does not match the time of the CustomerOptIn entry!");
		}

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(customerEO.getMandantId());
		BCsEmailSupportUtils.validateOptInEmailTimeSpan(
				customerOptInEmailEO.getSentAt(),
				systemConfigurationEO.getOptInEmailResponseInDays(),
				true);

		validateEmailSupportType(
				aEmail,
				customerEO.getEmail(),
				customerOptInEmailEO.getEmail(),
				aEmailSupportType,
				customerEO.getEmailSupportType(),
				customerOptInEmailEO.getEmailSupportType());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		customerOptInEmailEO.setEmailSupportType(aEmailSupportType);
		customerOptInEmailEO.setResponseReceivedAt(currentDate);
		customerOptInEmailEO.setCanceledAt(null);

		customerEO.setEmailSupportType(aEmailSupportType);
		customerEO.setEmailChangedBy(userEO);
		customerEO.setEmailChangedAt(currentDate);
	}

	/**
	 * Sends email support type confirmation email for the customer after current transaction commits
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 */
	private void sendCustomerEmailSupportTypeConfirmationEmail(final BCiSessionUser aSessionUser, final BCcCustomerEO aCustomerEO) {

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {

				try {
					final BCiEmailSupportEmailDataOTO emailDataOTO = customerTOHelper.fillEmailSupportEmailDataOTO(
							new BCcgdEmailSupportEmailDataOTO(),
							aCustomerEO,
							aSessionUser,
							null);

					concurrencyAdvisor.executeAdvisedWrapped(new BCiCommonAdvisedCommand<Void>() {

						@Override
						public String getDescription() {
							return "Email sending";
						}

						@Override
						public Void execute() {
							customerEmailSupportMailService.sendEmail(() -> emailDataOTO);

							return null;
						}
					});

				}
				catch (Throwable ex) {
					getLog().error("Sending of the opt-in email has failed for the customer [" + aCustomerEO.getCustomerId() + "]!", ex);
				}
			}
		});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String getCustomerOptInEmailBody(BCcDataId aCustomerOptInEmailId) {

		final BCiSessionUser sessionUser = getSessionUser();

		final BCcCustomerOptInEmailEO customerOptInEmailEO = getDaoManager().getCustomerDAO().getCustomerOptInEmail(
				aCustomerOptInEmailId,
				LockMode.NONE);

		final BCiEmailSupportEmailDataOTO emailDataOTO = customerTOHelper.fillEmailSupportEmailDataOTO(
				new BCcgdEmailSupportEmailDataOTO(),
				customerOptInEmailEO,
				sessionUser);

		String mailBody = customerEmailSupportMailService.getMailBody(() -> emailDataOTO);

		return mailBody;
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
				customerEO.getLastCustomerContract() != null);

		BCiCustomerCareDataOTO customerCareDataOTO = resolveCustomerCareData(sessionUser, customerEO, customerFieldSecurityCondition);
		return customerCareDataOTO;
	}

	/**
	 * Resolves customer care data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return customer care data
	 */
	private BCiCustomerCareDataOTO resolveCustomerCareData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(aCustomerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = customerTOResolver.findSalesAreaResponsibleB2bUser(aCustomerEO);

		BCcDataId customerId = aCustomerEO.getCustomerId();

		BCnPermissionLevel customerCareDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerCareDataModificationPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel customerCareB2bDataViewingPermissionLevel = customerSecurityResolver.resolveCustomerCareB2bDataViewingPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
				aSessionUser,
				aCustomerEO.getDealer().getDealerId());
		BCnPermissionLevel mainDealerModificationPermissionLevel = customerSecurityResolver.resolveMainDealerModificationPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel preferredKamSalesAreaModificationPermissionLevel = customerSecurityResolver.resolvePreferredKamSalesAreaModificationPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel customerCareTypeModificationPermissionLevel = customerSecurityResolver.resolveCustomerCareTypeModificationPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel customerClassificationModificationPermissionLevel = customerSecurityResolver.resolveCustomerClassificationModificationPermissionLevel(
				aSessionUser,
				customerId);
		BCnPermissionLevel kamSalesAreaGenerationReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				aSessionUser);

		List<BCiFieldDescriptorOTO> customerCareDataFieldDescriptionList = resolveCustomerCareDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);

		List<BCnCustomerCareType> availableCustomerCareTypeList = resolveAvailableCustomerCareTypeList(aCustomerEO.getDealer());

		BCiCustomerCareDataOTO customerCareDataOTO = customerTOHelper.fillCustomerCareDataOTO(
				new BCcgdCustomerCareDataOTO(),
				aCustomerEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO,
				customerCareDataModificationPermissionLevel,
				customerCareB2bDataViewingPermissionLevel,
				usedCarDealerTypeNameViewingPermissionLevel,
				kamSalesAreaGenerationReportPermissionLevel,
				mainDealerModificationPermissionLevel,
				preferredKamSalesAreaModificationPermissionLevel,
				customerCareTypeModificationPermissionLevel,
				customerClassificationModificationPermissionLevel,
				customerCareDataFieldDescriptionList,
				availableCustomerCareTypeList);
		return customerCareDataOTO;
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

			if (BCnCustomerField.DEALER.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.DEALER
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_ITO.DEALER_ID;
			}
			else if (BCnCustomerField.RESPONSIBLE_DEALER_PERSON.equals(customerField)) {
				if (aOutputFields) {
					fieldName = BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_CARE_DATA_OTO.RESPONSIBLE_DEALER_PERSON;
				}
				else {
					continue;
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_CARE_DATA, paramName = "aChangedCustomerCareDataITO.customerId")
	public void modifyCustomerCareData(BCiChangedCustomerCareDataITO aChangedCustomerCareDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerCareDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		updateCustomerCareData(sessionUser, customerEO, aChangedCustomerCareDataITO, customerFieldSecurityCondition);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerCareDataITO.getChangeTimestamp());
	}

	/**
	 * Updates customer care data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerCareDataITO Source data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void updateCustomerCareData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerCareDataITO aCustomerCareDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerId = aCustomerEO.getCustomerId();
		BCcMandantEO mandantEO = aCustomerEO.getMandant();
		if (mandantEO == null) {
			mandantEO = systemDAO.getMandant(aSessionUser.getCurrentMandant());
		}

		BCcDealerEO dealerEO = dealerDAO.getDealer(aCustomerCareDataITO.getDealerId(), LockMode.NONE);

		BCcDealerPersonEO responsibleDealerPersonEO;
		if (aCustomerCareDataITO.getResponsibleDealerPersonId() == null) {
			responsibleDealerPersonEO = null;
		}
		else {
			responsibleDealerPersonEO = dealerDAO.getDealerPerson(aCustomerCareDataITO.getResponsibleDealerPersonId(), LockMode.NONE);
		}

		BCcSalesAreaEO preferredKamSalesAreaEO;
		if (aCustomerCareDataITO.getPreferredKamSalesAreaId() == null) {
			preferredKamSalesAreaEO = null;
		}
		else {
			preferredKamSalesAreaEO = systemDAO.getSalesArea(aCustomerCareDataITO.getPreferredKamSalesAreaId());
		}

		BCcCustomerClassificationEO customerClassificationEO;
		if (aCustomerCareDataITO.getCustomerClassificationId() == null) {
			customerClassificationEO = null;
		}
		else {
			customerClassificationEO = customerDAO.getCustomerClassification(aCustomerCareDataITO.getCustomerClassificationId());
		}

		BCnPermissionLevel preferredKamSalesAreaModificationPermissionLevel = customerId == null ? BCnPermissionLevel.ENABLED
				: customerSecurityResolver.resolvePreferredKamSalesAreaModificationPermissionLevel(aSessionUser, customerId);
		BCnPermissionLevel customerCareTypeModificationPermissionLevel = customerId == null ? BCnPermissionLevel.ENABLED
				: customerSecurityResolver.resolveCustomerCareTypeModificationPermissionLevel(aSessionUser, customerId);
		BCnPermissionLevel customerClassificationModificationPermissionLevel = customerId == null ? BCnPermissionLevel.ENABLED
				: customerSecurityResolver.resolveCustomerClassificationModificationPermissionLevel(aSessionUser, customerId);

		/* Data validation */
		validateCustomerCareData(dealerEO, aCustomerCareDataITO, aCustomerFieldSecurityCondition);
		validateDealer(dealerEO, aCustomerEO.getDealer(), mandantEO, BCnPermissionLevel.ENABLED);
		validateCustomerDealer(aSessionUser, dealerEO);
		validateCustomerContracts(aCustomerEO, dealerEO);
		validateResponsibleDealerPerson(responsibleDealerPersonEO, dealerEO);
		validatePreferredKamSalesArea(
				preferredKamSalesAreaEO,
				aCustomerEO.getPreferredKamSalesArea(),
				dealerEO,
				preferredKamSalesAreaModificationPermissionLevel);
		validateCustomerCareType(
				aCustomerCareDataITO.getCustomerCareType(),
				aCustomerEO.getCustomerCareType(),
				dealerEO,
				customerCareTypeModificationPermissionLevel);
		validateCustomerClassification(
				customerClassificationEO,
				aCustomerEO.getCustomerClassification(),
				aCustomerCareDataITO.getCustomerCareType(),
				mandantEO,
				customerClassificationModificationPermissionLevel);

		/* Fill customer EO */
		aCustomerEO.setDealer(dealerEO);
		aCustomerEO.setResponsibleDealerPerson(responsibleDealerPersonEO);
		aCustomerEO.setPreferredKamSalesArea(preferredKamSalesAreaEO);
		aCustomerEO.setCustomerCareType(aCustomerCareDataITO.getCustomerCareType());
		aCustomerEO.setCustomerClassification(customerClassificationEO);
	}

	/**
	 * Validates the customer care data
	 *
	 * @param aDealerEO Dealer EO
	 * @param aCustomerCareDataITO Customer care data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void validateCustomerCareData(
			BCcDealerEO aDealerEO,
			BCiCustomerCareDataITO aCustomerCareDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<BCnCustomerField> mandatoryFieldList = aCustomerFieldSecurityCondition.getMandatoryFieldList();
		if (mandatoryFieldList.contains(BCnCustomerField.RESPONSIBLE_DEALER_PERSON)) {
			if (aDealerEO.isMandantDealer()) {
				mandatoryFieldList.remove(BCnCustomerField.RESPONSIBLE_DEALER_PERSON);
			}
		}

		List<String> mandatoryFieldNameList = resolveCustomerCareDataFieldNameList(mandatoryFieldList, false);

		validateMandatoryFields(aCustomerCareDataITO, mandatoryFieldNameList);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerDealers(
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				aMainDealerId,
				aIncludeMainDealer,
				null,
				null,
				aOnlyMainDealer,
				aSearchPattern,
				false);

		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_PROFILE_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerProfileDataOTO getCustomerProfileData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		BCiCustomerProfileDataOTO customerProfileDataOTO = resolveCustomerProfileData(sessionUser, customerEO, customerFieldSecurityCondition);
		return customerProfileDataOTO;
	}

	/**
	 * Resolves customer profile data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 * @return customer profile data
	 */
	private BCiCustomerProfileDataOTO resolveCustomerProfileData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCnPermissionLevel customerProfileDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerProfileDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		/* Customer vehicle segment */
		BCcCustomerVehicleSegmentData customerVehicleSegmentData = customerTOResolver.resolveCustomerVehicleSegmentData(
				aSessionUser,
				aCustomerEO);

		List<BCiFieldDescriptorOTO> customerProfileDataFieldDescriptionList = resolveCustomerProfileDataFieldDescriptionList(
				aCustomerFieldSecurityCondition);
		List<BCnCustomerField> mandatoryFieldList = aCustomerFieldSecurityCondition.getMandatoryFieldList();
		boolean vehicleSegmentMandatory = mandatoryFieldList.contains(BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT);
		boolean detailedSegmentMandatory = resolveIsDetailedCustomerVehicleSegmentMandatory(aSessionUser, vehicleSegmentMandatory);

		BCiCustomerProfileDataOTO customerProfileDataOTO = customerTOHelper.fillCustomerProfileDataOTO(
				new BCcgdCustomerProfileDataOTO(),
				aCustomerEO,
				customerVehicleSegmentData.getVehicleSegmentList(),
				customerVehicleSegmentData.getTotalVehicleCount(),
				customerVehicleSegmentData.getEstimatedVehicleCount(),
				customerProfileDataModificationPermissionLevel,
				vehicleSegmentMandatory,
				detailedSegmentMandatory,
				customerProfileDataFieldDescriptionList);
		return customerProfileDataOTO;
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

			if (BCnCustomerField.CUSTOMER_BRANCH.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.CUSTOMER_BRANCH
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.CUSTOMER_BRANCH_ID;
			}
			else if (BCnCustomerField.EMPLOYEE_COUNT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.EMPLOYEE_COUNT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.EMPLOYEE_COUNT;
			}

			else if (BCnCustomerField.PRIVATE_VEHICLE_LIFETIME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.PRIVATE_VEHICLE_LIFETIME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.PRIVATE_VEHICLE_LIFETIME;
			}
			else if (BCnCustomerField.ANNUAL_PRIVATE_VEHICLE_MILEAGE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.ANNUAL_PRIVATE_VEHICLE_MILEAGE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.ANNUAL_PRIVATE_VEHICLE_MILEAGE;
			}
			else if (BCnCustomerField.COMMERCIAL_VEHICLE_LIFETIME.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.COMMERCIAL_VEHICLE_LIFETIME
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.COMMERCIAL_VEHICLE_LIFETIME;
			}
			else if (BCnCustomerField.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE;
			}
			else if (BCnCustomerField.VEHICLE_ANNUAL_DEMAND.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.VEHICLE_ANNUAL_DEMAND
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.VEHICLE_ANNUAL_DEMAND;
			}
			else if (BCnCustomerField.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_OTO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT
						: BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_PROFILE_DATA_ITO.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT;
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PROFILE_DATA, paramName = "aChangedCustomerProfileDataITO.customerId")
	public void modifyCustomerProfileData(BCiChangedCustomerProfileDataITO aChangedCustomerProfileDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerProfileDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = customerSecurityResolver.resolveCustomerFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		updateCustomerProfileData(sessionUser, customerEO, aChangedCustomerProfileDataITO, customerFieldSecurityCondition);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerProfileDataITO.getChangeTimestamp());

		/* Fill customer vehicle segment */

		updateCustomerVehicleSegments(sessionUser, customerEO, aChangedCustomerProfileDataITO);
	}

	/**
	 * Updates customer profile data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerProfileDataITO Source data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void updateCustomerProfileData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerProfileDataITO aCustomerProfileDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = aCustomerEO.getMandant();
		if (mandantEO == null) {
			mandantEO = systemDAO.getMandant(aSessionUser.getCurrentMandant());
		}

		BCcCustomerBranchEO customerBranchEO;
		if (aCustomerProfileDataITO.getCustomerBranchId() == null) {
			customerBranchEO = null;
		}
		else {
			customerBranchEO = customerDAO.getCustomerBranch(aCustomerProfileDataITO.getCustomerBranchId());
		}

		BCcFinancingTypeEO financingTypeEO;
		if (aCustomerProfileDataITO.getFinancingTypeId() == null) {
			financingTypeEO = null;
		}
		else {
			financingTypeEO = systemDAO.getFinancingType(aCustomerProfileDataITO.getFinancingTypeId());
		}

		BCcFinancingProviderEO financingProviderEO;
		if (aCustomerProfileDataITO.getFinancingProviderId() == null) {
			financingProviderEO = null;
		}
		else {
			financingProviderEO = systemDAO.getFinancingProvider(aCustomerProfileDataITO.getFinancingProviderId());
		}

		validateCustomerProfileData(aSessionUser, aCustomerProfileDataITO, aCustomerFieldSecurityCondition);
		validateCustomerBranch(customerBranchEO, mandantEO);
		validateFinancingProvider(financingProviderEO, mandantEO);

		boolean customerProfileDataChanged = !BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerBranch(), customerBranchEO)
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getEmployeeCount(), aCustomerProfileDataITO.getEmployeeCount())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getPrivateVehicleLifetime(), aCustomerProfileDataITO.getPrivateVehicleLifetime())
				|| !BCsObjectUtils.objectsEqual(
				aCustomerEO.getAnnualPrivateVehicleMileage(),
				aCustomerProfileDataITO.getAnnualPrivateVehicleMileage())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getCommercialVehicleLifetime(), aCustomerProfileDataITO.getCommercialVehicleLifetime())
				|| !BCsObjectUtils.objectsEqual(
				aCustomerEO.getAnnualCommercialVehicleMileage(),
				aCustomerProfileDataITO.getAnnualCommercialVehicleMileage())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getVehicleAnnualDemand(), aCustomerProfileDataITO.getVehicleAnnualDemand())
				|| !BCsObjectUtils.objectsEqual(
				aCustomerEO.getVehicleAnnualDemandForMandant(),
				aCustomerProfileDataITO.getVehicleAnnualDemandForMandant())
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getFinancingType(), financingTypeEO)
				|| !BCsObjectUtils.objectsEqual(aCustomerEO.getFinancingProvider(), financingProviderEO);

		/* Fill customer EO */
		aCustomerEO.setCustomerBranch(customerBranchEO);
		aCustomerEO.setEmployeeCount(aCustomerProfileDataITO.getEmployeeCount());
		aCustomerEO.setPrivateVehicleLifetime(aCustomerProfileDataITO.getPrivateVehicleLifetime());
		aCustomerEO.setAnnualPrivateVehicleMileage(aCustomerProfileDataITO.getAnnualPrivateVehicleMileage());
		aCustomerEO.setCommercialVehicleLifetime(aCustomerProfileDataITO.getCommercialVehicleLifetime());
		aCustomerEO.setAnnualCommercialVehicleMileage(aCustomerProfileDataITO.getAnnualCommercialVehicleMileage());
		aCustomerEO.setVehicleAnnualDemand(aCustomerProfileDataITO.getVehicleAnnualDemand());
		aCustomerEO.setVehicleAnnualDemandForMandant(aCustomerProfileDataITO.getVehicleAnnualDemandForMandant());
		aCustomerEO.setFinancingType(financingTypeEO);
		if (!BCsObjectUtils.objectsEqual(financingProviderEO, aCustomerEO.getFinancingProvider())) {
			aCustomerEO.setFinancingProviderName(null);
		}
		aCustomerEO.setFinancingProvider(financingProviderEO);
		if (customerProfileDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			aCustomerEO.setCustomerProfileChangedBy(userEO);
			aCustomerEO.setCustomerProfileChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
	}

	/**
	 * Updates customer vehicle segments
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerProfileDataITO Source data
	 */
	private void updateCustomerVehicleSegments(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerProfileDataITO aCustomerProfileDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = aCustomerEO.getCustomerVehicleSegmentCollection();
		Map<BCcDataId, BCcCustomerVehicleSegmentEO> customerVehicleSegmentMap = new HashMap<>(
				customerVehicleSegmentCollection.size());
		for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {
			customerVehicleSegmentMap.put(customerVehicleSegmentEO.getVehicleSegmentId(), customerVehicleSegmentEO);
		}

		boolean vehicleProfileDataChanged = false;
		boolean totalVehicleCountSet = false;
		boolean mandantVehicleCountSet = false;

		List<BCiChangedVehicleSegmentItemITO> vehicleSegmentList = aCustomerProfileDataITO.getVehicleSegmentList();
		for (BCiChangedVehicleSegmentItemITO changedVehicleSegmentItemITO : vehicleSegmentList) {
			BCcDataId vehicleSegmentId = changedVehicleSegmentItemITO.getVehicleSegmentId();

			if (changedVehicleSegmentItemITO.getTotalVehicleCount() != null) {
				totalVehicleCountSet = true;
			}
			if (changedVehicleSegmentItemITO.getMandantVehicleCount() != null) {
				mandantVehicleCountSet = true;
			}

			boolean changed = updateCustomerVehicleSegment(
					aSessionUser,
					changedVehicleSegmentItemITO,
					vehicleSegmentId,
					customerVehicleSegmentMap,
					aCustomerEO);

			vehicleProfileDataChanged = vehicleProfileDataChanged || changed;
		}

		BCiChangedVehicleSegmentValueITO estimatedVehicleCountITO = aCustomerProfileDataITO.getEstimatedVehicleCount();

		if ((estimatedVehicleCountITO.getTotalVehicleCount() != null) && (totalVehicleCountSet)) {
			throw new BCxInvalidDataException("Estimated total vehicle count has to be NULL!");
		}
		if ((estimatedVehicleCountITO.getMandantVehicleCount() != null) && (mandantVehicleCountSet)) {
			throw new BCxInvalidDataException("Estimated total vehicle count has to be NULL!");
		}

		BCcVehicleSegmentEO estimatedTotalVehicleSegmentEO = carDAO.getEstimatedTotalVehicleSegment(aSessionUser.getCurrentMandantId());

		boolean changed = updateCustomerVehicleSegment(
				aSessionUser,
				estimatedVehicleCountITO,
				estimatedTotalVehicleSegmentEO.getVehicleSegmentId(),
				customerVehicleSegmentMap,
				aCustomerEO);
		vehicleProfileDataChanged = vehicleProfileDataChanged || changed;

		for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentMap.values()) {
			customerDAO.deleteCustomerVehicleSegment(customerVehicleSegmentEO);
			vehicleProfileDataChanged = true;
		}

		if (vehicleProfileDataChanged) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			aCustomerEO.setVehicleProfileChangedBy(userEO);
			aCustomerEO.setVehicleProfileChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
	}

	/**
	 * Updates customer vehicle segment
	 *
	 * @param aSessionUser Session user
	 * @param aChangedVehicleSegmentValueITO source data
	 * @param aVehicleSegmentId Identifier of the vehicle segment
	 * @param aCustomerVehicleSegmentMap Map with the customer vehicle segments
	 * @param aCustomerEO Customer EO
	 * @return <code>true</code> if the customer vehicle segment has been changed; <code>false</code>
	 * 		otherwise
	 */
	private boolean updateCustomerVehicleSegment(
			BCiSessionUser aSessionUser,
			BCiChangedVehicleSegmentValueITO aChangedVehicleSegmentValueITO,
			BCcDataId aVehicleSegmentId,
			Map<BCcDataId, BCcCustomerVehicleSegmentEO> aCustomerVehicleSegmentMap,
			BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerVehicleSegmentEO customerVehicleSegmentEO = aCustomerVehicleSegmentMap.remove(aVehicleSegmentId);

		boolean changed = false;

		Integer totalVehicleCount = aChangedVehicleSegmentValueITO.getTotalVehicleCount();
		Integer mandantVehicleCount = aChangedVehicleSegmentValueITO.getMandantVehicleCount();

		if ((totalVehicleCount == null) && (mandantVehicleCount == null)) {
			if (customerVehicleSegmentEO != null) {
				customerDAO.deleteCustomerVehicleSegment(customerVehicleSegmentEO);
				changed = true;
			}
		}
		else {
			if (customerVehicleSegmentEO == null) {
				BCiCarDAO carDAO = daoManager.getCarDAO();

				BCcVehicleSegmentEO vehicleSegmentEO = carDAO.getVehicleSegment(aVehicleSegmentId);
				if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandantId(), vehicleSegmentEO.getMandantId())) {
					throw new BCxInvalidDataException("Invalid vehicle segment [" + vehicleSegmentEO.getVehicleSegmentName()
							+ "]. It doesn't belong to the mandant [" + aSessionUser.getCurrentMandant() + "]!");
				}

				customerVehicleSegmentEO = new BCcCustomerVehicleSegmentEO();
				customerVehicleSegmentEO.setCustomer(aCustomerEO);
				customerVehicleSegmentEO.setVehicleSegment(vehicleSegmentEO);

				customerDAO.insertCustomerVehicleSegment(customerVehicleSegmentEO);
			}

			changed = !BCsObjectUtils.objectsEqual(customerVehicleSegmentEO.getTotalVehicleCount(), totalVehicleCount)
					|| !BCsObjectUtils.objectsEqual(customerVehicleSegmentEO.getMandantVehicleCount(), mandantVehicleCount);

			customerVehicleSegmentEO.setTotalVehicleCount(totalVehicleCount);
			customerVehicleSegmentEO.setMandantVehicleCount(mandantVehicleCount);
		}

		return changed;
	}

	/**
	 * Validates the customer care data
	 *
	 * @param aSessionUser session user
	 * @param aCustomerProfileDataITO Customer care data
	 * @param aCustomerFieldSecurityCondition Customer field security condition
	 */
	private void validateCustomerProfileData(
			BCiSessionUser aSessionUser, BCiCustomerProfileDataITO aCustomerProfileDataITO,
			BCiCustomerFieldSecurityCondition aCustomerFieldSecurityCondition) {

		List<BCnCustomerField> mandatoryFieldList = aCustomerFieldSecurityCondition.getMandatoryFieldList();
		if (mandatoryFieldList.contains(BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT)) {
			boolean detailedCustomerVehicleSegmentMandatory = resolveIsDetailedCustomerVehicleSegmentMandatory(aSessionUser, true);

			BCiChangedVehicleSegmentValueITO estimatedVehicleCountITO = aCustomerProfileDataITO.getEstimatedVehicleCount();

			boolean totalVehicleCount = estimatedVehicleCountITO.getTotalVehicleCount() != null && !detailedCustomerVehicleSegmentMandatory;

			List<BCiChangedVehicleSegmentItemITO> vehicleSegmentList = aCustomerProfileDataITO.getVehicleSegmentList();
			for (BCiChangedVehicleSegmentItemITO changedVehicleSegmentItemITO : vehicleSegmentList) {
				if (changedVehicleSegmentItemITO.getTotalVehicleCount() != null) {
					totalVehicleCount = true;
					break;
				}
			}

			if (!totalVehicleCount) {
				throw new BCxInvalidDataException("The vehicle segment has to be specified!");
			}
		}

		List<String> mandatoryFieldNameList = resolveCustomerProfileDataFieldNameList(mandatoryFieldList, false);

		validateMandatoryFields(aCustomerProfileDataITO, mandatoryFieldNameList);
	}

	private boolean resolveIsDetailedCustomerVehicleSegmentMandatory(
			BCiSessionUser aSessionUser,
			boolean aIsCustomerVehicleSegmentMandatory) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		return currentUserRole.isDealerUserRole() && aIsCustomerVehicleSegmentMandatory;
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

		List<BCiCustomerInterestGroupOTO> customerInterestGroupList = resolveCustomerInterestGroupList(aCustomerEO.getMandantId(), aCustomerEO);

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
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerEO Source data
	 * @return the list of the customer interest groups
	 */
	private List<BCiCustomerInterestGroupOTO> resolveCustomerInterestGroupList(BCcDataId aMandantId, BCcCustomerEO aCustomerEO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerInterestEO> customerInterestList = customerDAO.getCustomerInterestList(
				aMandantId,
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
				aCustomerEO.getMandantId(),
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_DEALER_ACCESS_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerDealerAccessDataOTO getCustomerDealerAccessData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = resolveCustomerDealerAccessData(sessionUser, customerEO);
		return customerDealerAccessDataOTO;
	}

	/**
	 * Resolves customer dealer access data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @return customer dealer access data
	 */
	private BCiCustomerDealerAccessDataOTO resolveCustomerDealerAccessData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		List<BCiDealerInfoOTO> dealerList;

		BCnCustomerDealerAccessType customerDealerAccessType = aCustomerEO.getCustomerDealerAccessType();
		if (BCnCustomerDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(customerDealerAccessType)) {
			Collection<BCcCustomerDealerAccessEO> customerDealerAccessCollection = aCustomerEO.getCustomerDealerAccessCollection();

			dealerList = new ArrayList<>(customerDealerAccessCollection.size());
			for (BCcCustomerDealerAccessEO customerDealerAccessEO : customerDealerAccessCollection) {
				BCcDealerEO dealerEO = customerDealerAccessEO.getDealer();

				BCcUserEO salesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(dealerEO);
				BCcUserEO salesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(dealerEO);

				BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
						aSessionUser,
						dealerEO.getDealerId());

				BCiDealerInfoOTO dealerInfoOTO = dealerTOHelper.fillDealerInfoOTO(
						new BCcgdDealerInfoOTO(),
						dealerEO,
						salesAreaResponsibleKamUserEO,
						salesAreaResponsibleB2bUserEO,
						usedCarDealerTypeNameViewingPermissionLevel);
				dealerList.add(dealerInfoOTO);
			}
		}
		else {
			dealerList = Collections.emptyList();
		}

		BCnPermissionLevel customerDealerAccessDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerDealerAccessDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = customerTOHelper.fillCustomerDealerAccessDataOTO(
				new BCcgdCustomerDealerAccessDataOTO(),
				aCustomerEO,
				dealerList,
				customerDealerAccessDataModificationPermissionLevel);
		return customerDealerAccessDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_DEALER_ACCESS_DATA, paramName = "aChangedCustomerDealerAccessDataITO.customerId")
	public void modifyCustomerDealerAccessData(BCiChangedCustomerDealerAccessDataITO aChangedCustomerDealerAccessDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerDealerAccessDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		updateCustomerDealerAccessData(customerEO, aChangedCustomerDealerAccessDataITO);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerDealerAccessDataITO.getChangeTimestamp());
	}

	/**
	 * Updates customer dealer access data
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerDealerAccessDataITO Source data
	 */
	private void updateCustomerDealerAccessData(
			BCcCustomerEO aCustomerEO,
			BCiCustomerDealerAccessDataITO aCustomerDealerAccessDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		validateCustomerDealerAccessData(aCustomerDealerAccessDataITO);

		aCustomerEO.setCustomerDealerAccessType(aCustomerDealerAccessDataITO.getCustomerDealerAccessType());

		Collection<BCcCustomerDealerAccessEO> customerDealerAccessCollection = aCustomerEO.getCustomerDealerAccessCollection();
		Map<BCcDataId, BCcCustomerDealerAccessEO> customerDealerAccessMap = new HashMap<>(
				customerDealerAccessCollection.size());
		for (BCcCustomerDealerAccessEO customerDealerAccessEO : customerDealerAccessCollection) {
			customerDealerAccessMap.put(customerDealerAccessEO.getDealer().getDealerId(), customerDealerAccessEO);
		}

		for (BCcDataId dealerId : aCustomerDealerAccessDataITO.getDealerList()) {
			BCcCustomerDealerAccessEO customerDealerAccessEO = customerDealerAccessMap.remove(dealerId);
			if (customerDealerAccessEO == null) {

				BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
				if (!BCsObjectUtils.objectsEqual(dealerEO.getMandant(), aCustomerEO.getMandant())) {
					throw new BCxInvalidDataException("The dealer doesn't belong to the same mandant as the customer!");
				}

				customerDealerAccessEO = new BCcCustomerDealerAccessEO();
				customerDealerAccessEO.setCustomer(aCustomerEO);
				customerDealerAccessEO.setDealer(dealerEO);

				customerDAO.insertCustomerDealerAccess(customerDealerAccessEO);
			}
		}

		for (BCcCustomerDealerAccessEO customerDealerAccessEO : customerDealerAccessMap.values()) {
			customerDAO.deleteCustomerDealerAccess(customerDealerAccessEO);
		}
	}

	/**
	 * Validates customer dealer access data
	 *
	 * @param aCustomerDealerAccessDataITO The source data
	 */
	private void validateCustomerDealerAccessData(BCiCustomerDealerAccessDataITO aCustomerDealerAccessDataITO) {

		BCnCustomerDealerAccessType customerDealerAccessType = aCustomerDealerAccessDataITO.getCustomerDealerAccessType();
		List<BCcDataId> dealerList = aCustomerDealerAccessDataITO.getDealerList();

		if (BCnCustomerDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(customerDealerAccessType)) {
			if (dealerList.isEmpty()) {
				throw new BCxInvalidDataException("The dealer access type is [" + customerDealerAccessType + "] but the dealer list is empty!");
			}
		}
		else {
			if (!dealerList.isEmpty()) {
				throw new BCxInvalidDataException("The dealer access type is [" + customerDealerAccessType + "] but the dealer list is not empty!");
			}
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryInfoOTO getCustomerSubsidyInfo(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerSubsidiaryInfoOTO customerSubsidiaryInfoOTO = customerTOHelper.fillCustomerSubsidiaryInfoOTO(
				new BCcgdCustomerSubsidiaryInfoOTO(),
				customerEO,
				BCnPermissionLevel.ENABLED);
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

		Collection<BCcCustomerEO> slaveCustomerCollection = aCustomerEO.getSlaveCustomerCollection();
		List<BCiCustomerSubsidiaryInfoOTO> customerSubsidiaryList = new ArrayList<>(slaveCustomerCollection.size());
		boolean isAnyExcluded = false;

		for (BCcCustomerEO slaveCustomerEO : slaveCustomerCollection) {

			BCnPermissionLevel customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
					aSessionUser,
					slaveCustomerEO.getCustomerId());

			if (!BCnPermissionLevel.ENABLED.equals(customerViewingPermissionLevel)) {
				isAnyExcluded = true;
				continue;
			}

			BCiCustomerSubsidiaryInfoOTO customerSubsidiaryInfoOTO = customerTOHelper.fillCustomerSubsidiaryInfoOTO(
					new BCcgdCustomerSubsidiaryInfoOTO(),
					slaveCustomerEO,
					customerViewingPermissionLevel);
			customerSubsidiaryList.add(customerSubsidiaryInfoOTO);
		}

		BCnPermissionLevel customerSubsidiaryDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		if (BCnPermissionLevel.ENABLED.equals(customerSubsidiaryDataModificationPermissionLevel) && isAnyExcluded) {
			throw new BCxInvalidDataException("The user [" + aSessionUser.getUserId()
					+ "] is able to modify the subsidiary hierarchy of customer [" + aCustomerEO.getCustomerId()
					+ "] but some of the daughter customers are not accesible for him!");
		}

		BCigdMessageOTO messageOTO = null;
		if (customerSubsidiaryList.isEmpty() && isAnyExcluded) {
			messageOTO = new BCcgdMessageOTO();
			messageOTO.setMessageType(BCnMessageType.WARNING);
			messageOTO.setText(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_SUBSIDIARY_MSG_NOVISIBLEDAUGHTERS));
		}

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerTOHelper.fillCustomerSubsidiaryDataOTO(
				new BCcgdCustomerSubsidiaryDataOTO(),
				aCustomerEO,
				customerSubsidiaryList,
				messageOTO,
				customerSubsidiaryDataModificationPermissionLevel);
		return customerSubsidiaryDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SUBSIDIARY_DATA, paramName = "aChangedCustomerSubsidiaryDataITO.customerId")
	public void modifyCustomerSubsidiaryData(BCiChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerSubsidiaryDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		updateCustomerSubsidiaryData(customerEO, aChangedCustomerSubsidiaryDataITO);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerSubsidiaryDataITO.getChangeTimestamp());

		customerCoreService.updateCustomerType(customerId);
	}

	/**
	 * Updates customer subsidiary data
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerSubsidiaryDataITO Source data
	 */
	private void updateCustomerSubsidiaryData(
			BCcCustomerEO aCustomerEO,
			BCiCustomerSubsidiaryDataITO aCustomerSubsidiaryDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		Collection<BCcCustomerEO> slaveCustomerCollection = aCustomerEO.getSlaveCustomerCollection();
		Map<BCcDataId, BCcCustomerEO> slaveCustomerMap = new HashMap<>(slaveCustomerCollection.size());
		for (BCcCustomerEO slaveCustomerEO : slaveCustomerCollection) {
			slaveCustomerMap.put(slaveCustomerEO.getCustomerId(), slaveCustomerEO);
		}

		for (BCcDataId slaveCustomerId : aCustomerSubsidiaryDataITO.getCustomerSubsidiaryList()) {
			BCcCustomerEO slaveCustomerEO = slaveCustomerMap.remove(slaveCustomerId);
			if (slaveCustomerEO == null) {

				slaveCustomerEO = customerDAO.getCustomer(slaveCustomerId, LockMode.NONE);
				validateCustomerSubsidiary(aCustomerEO, slaveCustomerEO);

				customerDAO.insertSlaveCustomer(aCustomerEO, slaveCustomerEO);
			}
		}

		for (BCcCustomerEO slaveCustomerEO : slaveCustomerMap.values()) {
			customerCoreService.updateCustomerType(slaveCustomerEO.getCustomerId());

			customerDAO.deleteSlaveCustomer(slaveCustomerEO);
		}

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

	}

	/**
	 * Validates customer subsidiary
	 *
	 * @param aCustomerEO Customer EO
	 * @param aSlaveCustomerEO Slave customer EO
	 */
	private void validateCustomerSubsidiary(BCcCustomerEO aCustomerEO, BCcCustomerEO aSlaveCustomerEO) {

		BCnCustomerRelationType customerRelationType = aSlaveCustomerEO.getCustomerRelationType();
		if (!BCnCustomerRelationType.NONE.equals(customerRelationType)) {
			throw new BCxInvalidDataException("Invalid customer subsidiary [" + aSlaveCustomerEO.getCustomerId() + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(aSlaveCustomerEO.getMandant(), aCustomerEO.getMandant())) {
			throw new BCxInvalidDataException("The customer subsidiary [" + aSlaveCustomerEO.getCustomerId()
					+ "] doesn't belong to the same mandant as the customer [" + aCustomerEO.getCustomerId() + "]!");
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_USER_MANAGEMENT_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerUserManagementDataOTO getCustomerUserManagementData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel viewCustomerUserListPermissionLevel = customerSecurityResolver.resolveCustomerUserListViewingPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel viewCustomerUserDataPermissionLevel = customerSecurityResolver.resolveCustomerUserDataViewingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCigdCustomerUserManagementDataOTO customerUserManagementDataOTO = customerTOHelper.fillCustomerUserManagementDataOTO(
				new BCcgdCustomerUserManagementDataOTO(),
				viewCustomerUserListPermissionLevel,
				viewCustomerUserDataPermissionLevel);

		return customerUserManagementDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_USER_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerUserDataOTO getCustomerUserData(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerUserDataOTO customerUserDataOTO = resolveCustomerUserData(sessionUser, customerEO);
		return customerUserDataOTO;
	}

	/**
	 * Resolves customer user data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @return customer user data
	 */
	private BCiCustomerUserDataOTO resolveCustomerUserData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(
				aCustomerEO.getCustomerId(),
				BCnUserRole.CUSTOMER_USER,
				true);

		BCnPermissionLevel customerUserDataModificationPermissionLevel = customerSecurityResolver.resolveCustomerUserDataModificationPermissionLevel(
				aSessionUser,
				aCustomerEO.getCustomerId());

		BCiCustomerUserDataOTO customerUserDataOTO = customerTOHelper.fillCustomerUserDataOTO(
				new BCcgdCustomerUserDataOTO(),
				aCustomerEO,
				currentCustomerUserCount,
				customerUserDataModificationPermissionLevel);
		return customerUserDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_USER_DATA, paramName = "aChangedCustomerUserDataITO.customerId")
	public void modifyCustomerUserData(BCiChangedCustomerUserDataITO aChangedCustomerUserDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerId = aChangedCustomerUserDataITO.getCustomerId();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		updateCustomerUserData(customerEO, aChangedCustomerUserDataITO);

		/* Fill customer EO */
		customerEO.setChangeTimestamp(aChangedCustomerUserDataITO.getChangeTimestamp());
	}

	/**
	 * Updates customer user data
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerUserDataITO Source data
	 */
	private void updateCustomerUserData(BCcCustomerEO aCustomerEO, BCiCustomerUserDataITO aCustomerUserDataITO) {

		validateCustomerUserData(aCustomerEO, aCustomerUserDataITO);

		aCustomerEO.setMaxCustomerUsers(aCustomerUserDataITO.getMaximalCustomerUserCount());
	}

	/**
	 * Validates customer user
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerUserDataITO Source data
	 */
	private void validateCustomerUserData(BCcCustomerEO aCustomerEO, BCiCustomerUserDataITO aCustomerUserDataITO) {

		Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(
				aCustomerEO.getCustomerId(),
				BCnUserRole.CUSTOMER_USER,
				true);
		if (currentCustomerUserCount == null) {
			currentCustomerUserCount = 0;
		}

		Integer maximalCustomerUserCount = aCustomerUserDataITO.getMaximalCustomerUserCount();
		if (maximalCustomerUserCount == null) {
			maximalCustomerUserCount = 0;
		}

		if (maximalCustomerUserCount < currentCustomerUserCount) {
			throw new BCxInvalidDataException("The maximal number of customer users can't be lower than the current number of customer users!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.UPDATE_CUSTOMERS)
	public void updateCustomers(BCnMandant aMandant) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		List<BCcCustomerEO> customerList = customerDAO.resolveCustomerList(
				mandantEO.getMandantId(),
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
				null);
		for (BCcCustomerEO customerEO : customerList) {

			final BCcDataId customerId = customerEO.getCustomerId();

			getTransactionalConcurrencyMediator().execute(
					() -> customerCoreService.updateCustomerContracts(sessionUser, customerId),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer update job (update customer contracts), customerId: " + customerId);

			getTransactionalConcurrencyMediator().execute(
					() -> {
						customerCoreService.updateCustomerType(customerId);
						customerCoreService.updateCustomerResponsibleUsers(customerId);
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer update job (update customer type and responsible users), customerId: " + customerId);

			getTransactionalConcurrencyMediator().execute(
					() -> customerCoreService.normalizeCustomerData(customerId),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer update job (normalize customer data), customerId: " + customerId);

			getTransactionalConcurrencyMediator().execute(
					() -> customerCoreService.updateCustomerEmail(sessionUser, customerId, true),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer update job (update customer email, update customer persons email), customerId: " + customerId);

		}
	}

	/**
	 * Validates the dealer
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Dealer EO
	 */
	private void validateCustomerDealer(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			BCcDataId currentDealerId = aSessionUser.getCurrentDealerId();

			BCiDaoManager daoManager = getDaoManager();
			BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

			BCcDealerEO currentDealerEO = dealerDAO.getDealer(currentDealerId, LockMode.NONE);
			BCcDealerEO currentMainDealerEO = currentDealerEO.getMainDealer();
			if (currentMainDealerEO == null) {
				currentMainDealerEO = currentDealerEO;
			}

			BCcDealerEO mainDealerEO = aDealerEO.getMainDealer();
			if (mainDealerEO == null) {
				mainDealerEO = aDealerEO;
			}

			if (!BCsObjectUtils.objectsEqual(mainDealerEO, currentMainDealerEO)) {
				throw new BCxInvalidDataException("Invalid dealer [" + aDealerEO.getDealerId() + "]. It doesn't belong to the main dealer ["
						+ currentMainDealerEO.getDealerId() + "]!");
			}
		}
	}

	/**
	 * Validates responsible dealer person
	 *
	 * @param aDealerPersonEO Dealer person EO
	 * @param aDealerEO Associated customer dealer
	 */
	private void validateResponsibleDealerPerson(BCcDealerPersonEO aDealerPersonEO, BCcDealerEO aDealerEO) {
		if (aDealerPersonEO == null) {
			return;
		}
		if (!BCsObjectUtils.objectsEqual(aDealerPersonEO.getDealer(), aDealerEO)) {
			throw new BCxInvalidDataException("Invalid dealer person [" + aDealerPersonEO.getDealerPersonId()
					+ "]. It doesn't belong to the dealer [" + aDealerEO.getDealerId() + "]!");
		}
	}

	/**
	 * Validates preferred sales area
	 *
	 * @param aNewSalesAreaEO New sales area EO
	 * @param aOldSalesAreaEO Old sales area EO
	 * @param aDealerEO Dealer EO
	 * @param aPreferredKamSalesAreaPermissionLevel The permission level for modification of the
	 * 		preferred sales area
	 */
	private void validatePreferredKamSalesArea(
			BCcSalesAreaEO aNewSalesAreaEO,
			BCcSalesAreaEO aOldSalesAreaEO,
			BCcDealerEO aDealerEO,
			BCnPermissionLevel aPreferredKamSalesAreaPermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aPreferredKamSalesAreaPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewSalesAreaEO, aOldSalesAreaEO)) {
				throw new AccessDeniedException("The preferred KAM sales area can't be changed!");
			}
		}

		if (aNewSalesAreaEO == null) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aNewSalesAreaEO.getMandant(), aDealerEO.getMandant())) {
			throw new BCxInvalidDataException("Invalid preferred KAM sales area [" + aNewSalesAreaEO.getSalesAreaId()
					+ "]. It doesn't belong to the mandant [" + aDealerEO.getMandant().getMandant() + "]!");
		}

		if (!aNewSalesAreaEO.isKamSalesArea()) {
			throw new BCxInvalidDataException("Invalid preferred KAM sales area [" + aNewSalesAreaEO.getSalesAreaId()
					+ "]. It isn't KAM sales area!");
		}
	}

	/**
	 * Validates the customer origin
	 *
	 * @param aSessionUser Session user
	 * @param aNewCustomerOriginEO New customer origin
	 * @param aOldCustomerOriginEO Old customer origin
	 * @param aMandantEO Mandant
	 */
	private void validateCustomerOrigin(
			BCiSessionUser aSessionUser,
			BCcCustomerOriginEO aNewCustomerOriginEO,
			BCcCustomerOriginEO aOldCustomerOriginEO,
			BCcMandantEO aMandantEO) {
		if (aNewCustomerOriginEO == null) {
			return;
		}

		BCcCustomerOriginGroupEO customerOriginGroupEO = aNewCustomerOriginEO.getCustomerOriginGroup();
		if (!BCsObjectUtils.objectsEqual(customerOriginGroupEO.getMandant(), aMandantEO)) {
			throw new BCxInvalidDataException("Invalid customer origin [" + aNewCustomerOriginEO.getCustomerOriginName()
					+ "]. It doesn't belong to the mandant [" + aMandantEO.getMandant() + "]!");
		}

		if (BCsObjectUtils.objectsEqual(aNewCustomerOriginEO, aOldCustomerOriginEO)) {
			return;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (currentUserRole.isDealerUserRole()) {
			if (!customerOriginGroupEO.isDealerGroup()) {
				throw new BCxInvalidDataException("Invalid customer origin [" + aNewCustomerOriginEO.getCustomerOriginName()
						+ "]. It can't be selected by the dealer user!");
			}
		}
	}

	/**
	 * Validates the customer care type
	 *
	 * @param aNewCustomerCareType New customer care type
	 * @param aOldCustomerCareType Old customer care type
	 * @param aDealerEO Dealer EO
	 * @param aCustomerCareTypePermissionLevel The permission level for modification of the customer
	 * 		care type
	 */
	private void validateCustomerCareType(
			BCnCustomerCareType aNewCustomerCareType,
			BCnCustomerCareType aOldCustomerCareType,
			BCcDealerEO aDealerEO,
			BCnPermissionLevel aCustomerCareTypePermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aCustomerCareTypePermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewCustomerCareType, aOldCustomerCareType)) {
				throw new AccessDeniedException("The customer care type can't be changed!");
			}
		}

		List<BCnCustomerCareType> availableCustomerCareTypeList = resolveAvailableCustomerCareTypeList(aDealerEO);
		if (!availableCustomerCareTypeList.contains(aNewCustomerCareType)) {
			throw new BCxInvalidDataException("Invalid customer care type [" + aNewCustomerCareType + "] for the dealer ["
					+ BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()) + "]!");
		}
	}

	/**
	 * Validates the customer classification
	 *
	 * @param aNewCustomerClassificationEO New customer classification
	 * @param aOldCustomerClassificationEO Old customer classification
	 * @param aCustomerCareType Customer car type
	 * @param aMandantEO Mandant
	 * @param aCustomerClassificationPermissionLevel The permission level for modification of the
	 * 		customer classification
	 */
	private void validateCustomerClassification(
			BCcCustomerClassificationEO aNewCustomerClassificationEO,
			BCcCustomerClassificationEO aOldCustomerClassificationEO,
			BCnCustomerCareType aCustomerCareType,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aCustomerClassificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerClassificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO, aOldCustomerClassificationEO)) {
				throw new AccessDeniedException("The customer care type can't be changed!");
			}
		}

		if (aNewCustomerClassificationEO == null) {
			if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType)) {
				throw new BCxInvalidDataException("The customer classification is mandatory for the customer care type [" + aCustomerCareType
						+ "]!");
			}
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO.getCustomerCareType(), aCustomerCareType)) {
			throw new BCxInvalidDataException("Invalid customer classification [" + aNewCustomerClassificationEO.getCustomerClassificationName()
					+ "]. It doesn't belong to the customer care type [" + aCustomerCareType + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(aNewCustomerClassificationEO.getMandant(), aMandantEO)) {
			throw new BCxInvalidDataException("Invalid customer classification [" + aNewCustomerClassificationEO.getCustomerClassificationName()
					+ "]. It doesn't belong to the mandant [" + aMandantEO.getMandant() + "]!");
		}
	}

	/**
	 * Validates the customer branch
	 *
	 * @param aCustomerBranchEO Customer branch
	 * @param aMandantEO Mandant
	 */
	private void validateCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO, BCcMandantEO aMandantEO) {
		if (aCustomerBranchEO == null) {
			return;
		}

		BCcCustomerBranchGroupEO customerBranchGroupEO = aCustomerBranchEO.getCustomerBranchGroup();
		if (!BCsObjectUtils.objectsEqual(customerBranchGroupEO.getMandant(), aMandantEO)) {
			throw new BCxInvalidDataException("Invalid customer branch [" + aCustomerBranchEO.getCustomerBranchName()
					+ "]. It doesn't belong to the mandant [" + aMandantEO.getMandant() + "]!");
		}
	}

	/**
	 * Validates the financing provider
	 *
	 * @param aFinancingProviderEO Financing provider
	 * @param aMandantEO Mandant
	 */
	private void validateFinancingProvider(BCcFinancingProviderEO aFinancingProviderEO, BCcMandantEO aMandantEO) {
		if (aFinancingProviderEO == null) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aFinancingProviderEO.getMandant(), aMandantEO)) {
			throw new BCxInvalidDataException("Invalid financing provider [" + aFinancingProviderEO.getFinancingProviderName()
					+ "]. It doesn't belong to the mandant [" + aMandantEO.getMandant() + "]!");
		}
	}

	private void validateCustomerNationalIdent(BCcCustomerEO aCustomerEO, String aCustomerNationalIdent) {

		if (aCustomerNationalIdent == null) {
			return;
		}

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerEO,
				aCustomerNationalIdent,
				(aValue) -> getDaoManager().getCustomerDAO().resolveCustomerList(
						aCustomerEO.getMandantId(),
						null,
						null,
						null,
						aCustomerNationalIdent,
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
						null),
				BCsResourceManagementUtils.createDummyResourceKey(
						"$$facade.customer.duplicatedcustomernationalident|||A customer with its customer national ident %s already exists##"),
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_ADDRESS_DATA_OTO.CUSTOMER_NATIONAL_IDENT);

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
	 * Validates the email
	 *
	 * @param aNewEmail New email
	 * @param aOldEmail Old email
	 * @param aNewNoEmailReason The new reason why the email is not set
	 * @param aNewEmailSupportType New email support type
	 * @param aConsentToPersonalDataProcessingType Consent to personal data processing type
	 */
	private void validateEmail(
			String aNewEmail,
			String aOldEmail,
			BCnNoEmailReason aNewNoEmailReason,
			BCnEmailSupportType aNewEmailSupportType,
			BCnConsentToPersonalDataProcessingType aConsentToPersonalDataProcessingType) {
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
			if (BCnConsentToPersonalDataProcessingType.UNKNOWN.equals(aConsentToPersonalDataProcessingType)) {
				if (!BCnEmailSupportType.NO_CONSENT.equals(aNewEmailSupportType)) {
					throw new BCxInvalidDataException("The consent to personal data processing is UNKNOWN and the email support type can't be set ["
							+ aNewEmailSupportType + "]!");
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
	 * Validates the customer contracts when the dealer has changed
	 *
	 * @param aCustomerEO The customer EO
	 * @param aNewDealerEO the new dealer
	 */
	private void validateCustomerContracts(BCcCustomerEO aCustomerEO, BCcDealerEO aNewDealerEO) {
		BCcDealerEO oldDealerEO = aCustomerEO.getDealer();
		if (oldDealerEO == null) {
			return;
		}

		if (BCsObjectUtils.objectsEqual(oldDealerEO, aNewDealerEO)) {
			return;
		}

		BCcDealerEO oldParentDealerEO = oldDealerEO;
		if (oldDealerEO.getMainDealer() != null) {
			oldParentDealerEO = oldDealerEO.getMainDealer();
		}

		BCcDealerEO newParentDealerEO = aNewDealerEO;
		if (aNewDealerEO.getMainDealer() != null) {
			newParentDealerEO = aNewDealerEO.getMainDealer();
		}

		if (BCsObjectUtils.objectsEqual(oldParentDealerEO, newParentDealerEO)) {
			return;
		}

		Collection<BCcCustomerContractEO> customerContractCollection = aCustomerEO.getCustomerContractCollection();
		for (BCcCustomerContractEO customerContractEO : customerContractCollection) {
			BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
			BCcCustomerContractTypeEO customerContractTypeEO = lastCustomerContractHistoryEO.getContractType();

			if (customerContractTypeEO.isSameDealerNumberForCustomerSupported()) {

				if (BCsObjectUtils.objectsEqual(oldParentDealerEO.getDealerNumber(), customerContractEO.getDealerNumberForCustomer())) {
					throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_CUSTOMERDEALERCANTBECHANGED), null);
				}
			}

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
				&& (!BCsObjectUtils.objectsEqual(aNewEmail, aOldEmail) || !BCsObjectUtils.objectsEqual(aNewEmailSupportType, aOldEmailSupportType));
		return sendEmail;
	}

	/**
	 * Resolves array of available customer types
	 *
	 * @param aCustomerType Original customer type
	 * @param aCustomerTypeModificationPermissionLevel Permission level
	 * @return array of available customer types
	 */
	private BCnCustomerType[] resolveAvailableCustomerTypes(
			BCnCustomerType aCustomerType,
			BCnPermissionLevel aCustomerTypeModificationPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aCustomerTypeModificationPermissionLevel)) {
			return new BCnCustomerType[] {
					BCnCustomerType.PROSPECTIVE_CUSTOMER, BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER
			};
		}
		else {
			return new BCnCustomerType[] {
					aCustomerType
			};
		}
	}

	/**
	 * Resolves available customer care types
	 *
	 * @param aDealerEO Dealer EO
	 * @return the list of available customer care types
	 */
	private List<BCnCustomerCareType> resolveAvailableCustomerCareTypeList(BCcDealerEO aDealerEO) {

		if (aDealerEO == null) {
			return Collections.emptyList();
		}

		if (aDealerEO.isMandantDealer()) {
			return Collections.singletonList(BCnCustomerCareType.KEY_ACCOUNT_MANAGER);
		}
		else {
			return Arrays.asList(BCnCustomerCareType.DEALER, BCnCustomerCareType.KEY_ACCOUNT_MANAGER);
		}
	}

	/**
	 * Resolves the list of available email support types
	 *
	 * @return the list of available email support types
	 */
	private List<BCnEmailSupportType> resolveAvailableEmailSupportTypeList() {
		return AVAILABLE_EMAIL_SUPPORT_TYPE_LIST;
	}

	/**
	 * Resolves the list of available email support types
	 *
	 * @param aLastConsentToPersonalDataProcessingEO The last consent to personal data processing
	 * @return the list of available email support types
	 */
	private List<BCnConsentToPersonalDataProcessingType> resolveAvailableConsentToPersonalDataProcessingTypeList(
			BCcConsentToPersonalDataProcessingEO aLastConsentToPersonalDataProcessingEO) {
		List<BCnConsentToPersonalDataProcessingType> availableConsentToPersonalDataProcessingTypeList = new ArrayList<>();
		if ((aLastConsentToPersonalDataProcessingEO == null) || (aLastConsentToPersonalDataProcessingEO.getConsentGiven() == null)) {
			availableConsentToPersonalDataProcessingTypeList.add(BCnConsentToPersonalDataProcessingType.UNKNOWN);
		}
		availableConsentToPersonalDataProcessingTypeList.add(BCnConsentToPersonalDataProcessingType.GIVEN);
		availableConsentToPersonalDataProcessingTypeList.add(BCnConsentToPersonalDataProcessingType.WITHDRAWN);

		return availableConsentToPersonalDataProcessingTypeList;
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
		BCnPermissionLevel customerPersonsModificationPermissionLevel = customerSecurityResolver.resolveCustomerPersonsModificationPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerPersonBrowseViewOTO customerPersonBrowseViewOTO = customerTOHelper.fillCustomerPersonBrowseViewOTO(
				new BCcgdCustomerPersonBrowseViewOTO(),
				customerPersonItemList,
				customerPersonCount,
				customerPersonCreationPermissionLevel,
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

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_PERSON_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCcDataId getCustomerPersonBrowseExport(final BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		return createCustomerPersonBrowseExport(aCustomerId, aFilter, null);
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
				customerEO.getLastCustomerContract() != null);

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

		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(customerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = customerTOResolver.findSalesAreaResponsibleB2bUser(customerEO);

		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleKamUserOTO = systemTOHelper.createUserOTO(salesAreaResponsibleKamUserEO);
		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleB2bUserOTO = systemTOHelper.createUserOTO(salesAreaResponsibleB2bUserEO);

		BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();
		BCiConsentToPersonalDataProcessingOTO consentToPersonalDataProcessingOTO = customerTOHelper.fillConsentToPersonalDataProcessingOTO(
				new BCcgdConsentToPersonalDataProcessingOTO(),
				lastConsentToPersonalDataProcessingEO);

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = resolveCustomerPersonInterestGroupList(
				aSessionUser,
				aCustomerPersonEO);

		List<BCiUserKeyValueOTO> customerPersonResponsiblePersonList = resolveCustomerPersonResponsiblePersonList(
				aSessionUser,
				aCustomerPersonEO);

		BCcDataId customerPersonId = aCustomerPersonEO.getCustomerPersonId();

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(customerPersonId);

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

		BCnPermissionLevel customerPersonOtherPersonalDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonInterestDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonCareDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonContactConsentDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();
		List<BCnConsentToPersonalDataProcessingType> availableConsentToPersonalDataProcessingTypeList = resolveAvailableConsentToPersonalDataProcessingTypeList(
				aCustomerPersonEO.getLastConsentToPersonalDataProcessing());

		List<BCiFieldDescriptorOTO> customerPersonDataFieldDescriptionList = resolveCustomerPersonDataFieldDescriptionList(
				aCustomerPersonFieldSecurityCondition);

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerTOHelper.fillCustomerPersonDetailOTO(
				new BCcgdCustomerPersonDetailOTO(),
				aCustomerPersonEO,
				consentToPersonalDataProcessingOTO,
				customerPersonInterestGroupList,
				salesAreaResponsibleKamUserOTO,
				salesAreaResponsibleB2bUserOTO,
				customerPersonResponsiblePersonList,
				customerPersonReferenced,
				aIsWizard,
				customerPersonModificationPermissionLevel,
				customerPersonDeletionPermissionLevel,
				isActiveModificationPermissionLevel,
				isMainModificationPermissionLevel,
				customerPersonModificationPermissionLevel,
				customerPersonOtherPersonalDataViewingPermissionLevel,
				customerPersonInterestDataViewingPermissionLevel,
				customerPersonCareDataViewingPermissionLevel,
				customerPersonContactConsentDataViewingPermissionLevel,
				availableEmailSupportTypeList,
				availableConsentToPersonalDataProcessingTypeList,
				customerPersonDataFieldDescriptionList);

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
	public BCiCustomerPersonDetailOTO getCustomerPersonDetailForNewCustomerPerson(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = resolveCustomerPersonDetailForNewCustomerPerson(
				sessionUser,
				customerEO,
				customerPersonFieldSecurityCondition,
				false);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves customer person detail for the new customer person
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerPersonFieldSecurityCondition Customer person field security description
	 * @return customer person detail
	 */
	private BCiCustomerPersonDetailOTO resolveCustomerPersonDetailForNewCustomerPerson(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerPersonFieldSecurityCondition aCustomerPersonFieldSecurityCondition,
			boolean aIsWizard) {

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = resolveCustomerPersonInterestGroupList(aSessionUser, null);
		List<BCiUserKeyValueOTO> customerPersonResponsiblePersonList = resolveCustomerPersonResponsiblePersonList(aSessionUser, null);

		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleKamUserOTO;
		BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleB2bUserOTO;
		boolean isMain;
		if (aCustomerEO == null) {
			salesAreaResponsibleKamUserOTO = null;
			salesAreaResponsibleB2bUserOTO = null;
			isMain = true;
		}
		else {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(aCustomerEO.getCustomerId());

			isMain = mainCustomerPersonEO == null;

			BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(aCustomerEO);
			BCcUserEO salesAreaResponsibleB2bUserEO = customerTOResolver.findSalesAreaResponsibleB2bUser(aCustomerEO);

			salesAreaResponsibleKamUserOTO = systemTOHelper.createUserOTO(salesAreaResponsibleKamUserEO);
			salesAreaResponsibleB2bUserOTO = systemTOHelper.createUserOTO(salesAreaResponsibleB2bUserEO);
		}

		BCnPermissionLevel customerPersonModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel isActiveModificationPermissionLevel = isMain ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isMainModificationPermissionLevel = isMain ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel consentModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCnPermissionLevel customerPersonBaseDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonInterestDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonCareDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerPersonContactConsentDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCnEmailSupportType> availableEmailSupportTypeList = resolveAvailableEmailSupportTypeList();
		List<BCnConsentToPersonalDataProcessingType> availableConsentToPersonalDataProcessingTypeList = resolveAvailableConsentToPersonalDataProcessingTypeList(
				null);

		List<BCiFieldDescriptorOTO> customerPersonDataFieldDescriptionList = resolveCustomerPersonDataFieldDescriptionList(
				aCustomerPersonFieldSecurityCondition);

		BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerTOHelper.fillCustomerPersonDetailOTOForNewCustomerPerson(
				new BCcgdCustomerPersonDetailOTO(),
				aCustomerEO,
				isMain,
				aIsWizard,
				null,
				customerPersonInterestGroupList,
				salesAreaResponsibleKamUserOTO,
				salesAreaResponsibleB2bUserOTO,
				customerPersonResponsiblePersonList,
				customerPersonModificationPermissionLevel,
				customerPersonDeletionPermissionLevel,
				isActiveModificationPermissionLevel,
				isMainModificationPermissionLevel,
				consentModificationPermissionLevel,
				customerPersonBaseDataViewingPermissionLevel,
				customerPersonInterestDataViewingPermissionLevel,
				customerPersonCareDataViewingPermissionLevel,
				customerPersonContactConsentDataViewingPermissionLevel,
				availableEmailSupportTypeList,
				availableConsentToPersonalDataProcessingTypeList,
				customerPersonDataFieldDescriptionList);

		return customerPersonDetailOTO;
	}

	/**
	 * Resolves the list of the customer person interest groups
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerPersonEO Source data
	 * @return the list of the customer person interest groups
	 */
	private List<BCiCustomerPersonInterestGroupOTO> resolveCustomerPersonInterestGroupList(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerInterestEO> customerInterestList = customerDAO.getCustomerInterestList(
				aSessionUser.getCurrentMandantId(),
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
	 * @param aSessionUser the session user
	 * @param aCustomerPersonEO the customer person EO
	 * @return list of responsible persons
	 */
	private List<BCiUserKeyValueOTO> resolveCustomerPersonResponsiblePersonList(
			BCiSessionUser aSessionUser,
			BCcCustomerPersonEO aCustomerPersonEO) {

		if (aCustomerPersonEO == null) {
			return Collections.emptyList();
		}

		List<BCiUserKeyValueOTO> responsiblePersonList = new ArrayList<>();

		Collection<BCcCustomerPersonResponsiblePersonEO> customerPersonResponsiblePersonCollection = aCustomerPersonEO.getCustomerPersonResponsiblePersonCollection();
		for (BCcCustomerPersonResponsiblePersonEO customerPersonResponsiblePersonEO : customerPersonResponsiblePersonCollection) {
			BCiUserKeyValueOTO customerPersonResponsiblePersonOTO = resolveCustomerPersonResponsiblePerson(
					aSessionUser,
					customerPersonResponsiblePersonEO.getUser());
			responsiblePersonList.add(customerPersonResponsiblePersonOTO);
		}

		return responsiblePersonList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_PERSON, paramName = "aNewCustomerPersonITO.customerId")
	public BCiCustomerPersonCreationResultOTO createCustomerPerson(BCiNewCustomerPersonITO aNewCustomerPersonITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerPersonITO.getCustomerId(), LockMode.NONE);

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

		BCcDataId customerPersonId = createCustomerPerson(sessionUser, customerEO, aNewCustomerPersonITO, customerPersonFieldSecurityCondition);

		BCnPermissionLevel customerPersonOtherMandantCopyingAndLinkingPermissionLevel = customerSecurityResolver.resolveCustomerPersonOtherMandantCopyingAndLinkingPermissionLevel(
				sessionUser,
				customerPersonId);

		BCiCustomerPersonCreationResultOTO customerPersonCreationResultOTO = customerTOHelper.fillCustomerPersonCreationResultOTO(
				new BCcgdCustomerPersonCreationResultOTO(),
				customerPersonId,
				customerPersonOtherMandantCopyingAndLinkingPermissionLevel);

		return customerPersonCreationResultOTO;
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

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		Date birthday = normalizeBirthday(aSessionUser, aNewCustomerPersonITO.getBirthday());

		boolean isMain = Boolean.TRUE.equals(aNewCustomerPersonITO.getIsActive()) ? aNewCustomerPersonITO.getIsMain() : false;
		String email = StringUtils.isEmpty(aNewCustomerPersonITO.getEmail()) ? null : aNewCustomerPersonITO.getEmail();

		validateCustomerPersonData(aNewCustomerPersonITO, aCustomerPersonFieldSecurityCondition);

		validateConsentToPersonalDataProcessing(null, aNewCustomerPersonITO);

		validateCustomerPersonPhoneNumbers(
				aNewCustomerPersonITO.getBusinessPhone(),
				aNewCustomerPersonITO.getPrivatePhone(),
				aNewCustomerPersonITO.getMobile(),
				aNewCustomerPersonITO.getLastName());

		validateEmail(
				email,
				null,
				aNewCustomerPersonITO.getNoEmailReason(),
				aNewCustomerPersonITO.getEmailSupportType(),
				aNewCustomerPersonITO.getConsentToPersonalDataProcessingType());

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				email,
				null,
				aNewCustomerPersonITO.getEmailSupportType(),
				null);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		/* Fill new customer person EO */
		BCcCustomerPersonEO newCustomerPersonEO = new BCcCustomerPersonEO();
		newCustomerPersonEO.setCustomer(aCustomerEO);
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
		newCustomerPersonEO.setMain(isMain);
		newCustomerPersonEO.setDriver(aNewCustomerPersonITO.getIsDriver());
		newCustomerPersonEO.setActive(aNewCustomerPersonITO.getIsActive());
		newCustomerPersonEO.setComment(aNewCustomerPersonITO.getComment());

		BCcConsentToPersonalDataProcessingEO newConsentToPersonalDataProcessingEO = createConsentToPersonalDataProcessingEO(
				aSessionUser,
				newCustomerPersonEO,
				aNewCustomerPersonITO);

		newCustomerPersonEO = customerDAO.insertCustomerPerson(newCustomerPersonEO, newConsentToPersonalDataProcessingEO);
		updateCustomerPersonInterests(newCustomerPersonEO, aNewCustomerPersonITO.getCustomerPersonInterestList());
		updateCustomerPersonResponsiblePersons(
				aSessionUser,
				newCustomerPersonEO,
				aNewCustomerPersonITO.getCustomerPersonResponsiblePersonList());

		if (sendConfirmationEmail) {
			sendCustomerPersonEmailSupportTypeConfirmationEmail(aSessionUser, newCustomerPersonEO);
		}

		return newCustomerPersonEO.getCustomerPersonId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_PERSON, paramName = "aChangedCustomerPersonITO.customerPersonId")
	public BCiMessageOTO modifyCustomerPerson(BCiChangedCustomerPersonITO aChangedCustomerPersonITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerPersonId = aChangedCustomerPersonITO.getCustomerPersonId();
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(customerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = customerSecurityResolver.resolveCustomerPersonFieldSecurityCondition(
				sessionUser,
				customerEO.getLastCustomerContract() != null);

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

		Date birthday = normalizeBirthday(aSessionUser, aChangedCustomerPersonITO.getBirthday());

		boolean isMain = Boolean.TRUE.equals(aChangedCustomerPersonITO.getIsActive()) ? aChangedCustomerPersonITO.getIsMain() : false;
		String email = StringUtils.isEmpty(aChangedCustomerPersonITO.getEmail()) ? null : aChangedCustomerPersonITO.getEmail();

		validateCustomerPersonData(aChangedCustomerPersonITO, aCustomerPersonFieldSecurityCondition);
		validateConsentToPersonalDataProcessing(aCustomerPersonEO.getLastConsentToPersonalDataProcessing(), aChangedCustomerPersonITO);

		validateCustomerPersonPhoneNumbers(
				aChangedCustomerPersonITO.getBusinessPhone(),
				aChangedCustomerPersonITO.getPrivatePhone(),
				aChangedCustomerPersonITO.getMobile(),
				aChangedCustomerPersonITO.getLastName());

		validateEmail(
				email,
				aCustomerPersonEO.getEmail(),
				aChangedCustomerPersonITO.getNoEmailReason(),
				aChangedCustomerPersonITO.getEmailSupportType(),
				aChangedCustomerPersonITO.getConsentToPersonalDataProcessingType());

		boolean sendConfirmationEmail = resolveEmailSupportTypeConfirmationEmailSending(
				email,
				aCustomerPersonEO.getEmail(),
				aChangedCustomerPersonITO.getEmailSupportType(),
				aCustomerPersonEO.getEmailSupportType());

		boolean customerPersonEmailDataChanged = !BCsObjectUtils.objectsEqual(aCustomerPersonEO.getEmail(), email)
				|| !BCsObjectUtils.objectsEqual(aCustomerPersonEO.getNoEmailReason(), aChangedCustomerPersonITO.getNoEmailReason())
				|| !BCsObjectUtils.objectsEqual(aCustomerPersonEO.getEmailSupportType(), aChangedCustomerPersonITO.getEmailSupportType());

		/* Fill customer person EO */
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
		aCustomerPersonEO.setEmail(email);
		aCustomerPersonEO.setNoEmailReason(aChangedCustomerPersonITO.getNoEmailReason());
		aCustomerPersonEO.setEmailSupportType(aChangedCustomerPersonITO.getEmailSupportType());
		aCustomerPersonEO.setBirthday(birthday);
		aCustomerPersonEO.setJobName(aChangedCustomerPersonITO.getJobName());
		aCustomerPersonEO.setMain(isMain);
		aCustomerPersonEO.setDriver(aChangedCustomerPersonITO.getIsDriver());
		aCustomerPersonEO.setActive(aChangedCustomerPersonITO.getIsActive());
		aCustomerPersonEO.setComment(aChangedCustomerPersonITO.getComment());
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

		customerDAO.updateCustomerPerson(aCustomerPersonEO, newConsentToPersonalDataProcessingEO);
		updateCustomerPersonInterests(aCustomerPersonEO, aChangedCustomerPersonITO.getCustomerPersonInterestList());
		updateCustomerPersonResponsiblePersons(
				aSessionUser,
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

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(customerPersonEO.getCustomer().getMandantId());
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
	public BCiMessageOTO deleteCustomerPerson(BCcDataId aCustomerPersonId, boolean aOnlyDeactivate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		boolean customerPersonReferenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		if (aOnlyDeactivate) {
			customerPersonEO.setActive(false);
			customerPersonEO.setMain(false);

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
			customerPersonEO.setMain(false);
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

			customerDAO.updateCustomerPerson(customerPersonEO, newConsentToPersonalDataProcessingEO);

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
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.COPY_AND_LINK_CUSTOMER_PERSON_WITH_OTHER_MANDANT, paramName = CUSTOMER_PERSON_ID_PARAM_NAME)
	public BCiCustomerPersonCopyingAndLinkingResultOTO copyAndLinkCustomerPersonWithOtherMandant(BCcDataId aCustomerPersonId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		// Data loading
		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(customerEO.getCustomerId());

		if (linkedCustomerList.isEmpty()) {
			throw new BCxDataNotFoundException("The linked customers were not found!");
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		for (BCcCustomerEO linkedCustomerEO : linkedCustomerList) {
			copyCustomerPerson(sessionUser, customerPersonEO, linkedCustomerEO, userEO, currentDate);
		}

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerTOResolver.getOtherMandantCustomerLinks(
				sessionUser,
				customerEO.getCustomerId());

		BCiCustomerPersonCopyingAndLinkingResultOTO customerPersonCopyingAndLinkingResultOTO = customerTOHelper.fillCustomerPersonCopyingAndLinkingResultOTO(
				new BCcgdCustomerPersonCopyingAndLinkingResultOTO(),
				otherMandantCustomerLinksOTO);

		return customerPersonCopyingAndLinkingResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiUserKeyValueOTO> findCustomerPersonResponsiblePersons(
			String aSearchPattern,
			BCcDataId... aExcludedResponsiblePersonIds) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> userList = systemDAO.resolveUserList(
				sessionUser.getCurrentMandantId(),
				null,
				CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLES,
				true,
				null,
				null,
				null,
				aExcludedResponsiblePersonIds,
				aSearchPattern);

		List<BCiUserKeyValueOTO> responsiblePersonList = new ArrayList<>();

		for (BCcUserEO userEO : userList) {
			BCiUserKeyValueOTO customerPersonResponsiblePersonOTO = resolveCustomerPersonResponsiblePerson(sessionUser, userEO);
			responsiblePersonList.add(customerPersonResponsiblePersonOTO);
		}

		return responsiblePersonList;
	}

	private BCiMessageOTO resolveMainContactPersonMissingMessage(BCcCustomerEO aCustomerEO, boolean aIsDeletion) {

		BCigdMessageOTO messageOTO = null;
		String msg = null;

		boolean mainExists = false;
		Collection<BCcCustomerPersonEO> customerPersonCollection = aCustomerEO.getCustomerPersonCollection();
		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
			if (customerPersonEO.isMain()) {
				mainExists = true;
				break;
			}
		}

		// If there is no main CP, we want the user to know -> we send him a message OTO
		if (!mainExists) {

			boolean noOther = customerPersonCollection.size() < (aIsDeletion ? 1 : 2);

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

		BCnConsentToPersonalDataProcessingType consentToPersonalDataProcessingType = aCustomerPersonITO.getConsentToPersonalDataProcessingType();
		BCiConsentToPersonalDataProcessingITO consentToPersonalDataProcessingITO = aCustomerPersonITO.getConsentToPersonalDataProcessing();

		BCcConsentToPersonalDataProcessingEO lastConsentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();

		if (BCnConsentToPersonalDataProcessingType.UNKNOWN.equals(consentToPersonalDataProcessingType)
				&& (lastConsentToPersonalDataProcessingEO == null)
				&& (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsUndeliverableAddress()))
				&& (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsMarketResearchNotAllowed()))
				&& (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsIncorrectAddress()))
				&& (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsCustomerPersonDeceased()))) {

			/* It's not necessary to create "consent to personal data processing" record */

			return null;
		}

		Boolean consentGiven;
		if (BCnConsentToPersonalDataProcessingType.UNKNOWN.equals(consentToPersonalDataProcessingType)) {
			consentGiven = null;
		}
		else if (BCnConsentToPersonalDataProcessingType.GIVEN.equals(consentToPersonalDataProcessingType)) {
			consentGiven = true;
		}
		else if (BCnConsentToPersonalDataProcessingType.WITHDRAWN.equals(consentToPersonalDataProcessingType)) {
			consentGiven = false;
		}
		else {
			throw new IllegalArgumentException("Unknown consent to personal data processing type [" + consentToPersonalDataProcessingType + "]!");
		}

		if (lastConsentToPersonalDataProcessingEO != null) {
			boolean same = BCsObjectUtils.objectsEqual(lastConsentToPersonalDataProcessingEO.getConsentGiven(), consentGiven);
			same = same
					&& BCsObjectUtils.objectsEqual(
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
		newConsentToPersonalDataProcessingEO.setConsentGiven(consentGiven);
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
				customerEO.getMandantId(),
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
	 * @param aSessionUser the session user
	 * @param aUserEO the user EO
	 * @return the customer person responsible person
	 */
	private BCiUserKeyValueOTO resolveCustomerPersonResponsiblePerson(BCiSessionUser aSessionUser, BCcUserEO aUserEO) {

		BCnUserRole currentUserRole = systemTOResolver.resolveUserRole(aSessionUser.getCurrentMandantId(), aUserEO);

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
	 * @param aSessionUser the session user
	 * @param aCustomerPersonEO Customer person EO
	 * @param aCustomerPersonResponsiblePersonList List of customer person responsible persons
	 */
	private void updateCustomerPersonResponsiblePersons(
			BCiSessionUser aSessionUser,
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

			validateCustomerPersonResponsiblePerson(aSessionUser, userEO);

			BCcCustomerPersonResponsiblePersonEO newCustomerPersonResponsiblePersonEO = new BCcCustomerPersonResponsiblePersonEO();
			newCustomerPersonResponsiblePersonEO.setCustomerPerson(aCustomerPersonEO);
			newCustomerPersonResponsiblePersonEO.setUser(userEO);

			customerDAO.insertCustomerPersonResponsiblePerson(newCustomerPersonResponsiblePersonEO);
		}
	}

	/**
	 * Validates consent to personal data processing
	 *
	 * @param aLastConsentToPersonalDataProcessingEO The last consent to personal data processing
	 * @param aCustomerPersonITO customer person ITO
	 */
	private void validateConsentToPersonalDataProcessing(
			BCcConsentToPersonalDataProcessingEO aLastConsentToPersonalDataProcessingEO,
			BCiCustomerPersonITO aCustomerPersonITO) {

		BCnConsentToPersonalDataProcessingType consentToPersonalDataProcessingType = aCustomerPersonITO.getConsentToPersonalDataProcessingType();

		if (BCnConsentToPersonalDataProcessingType.UNKNOWN.equals(consentToPersonalDataProcessingType)) {
			Boolean consentGiven = aLastConsentToPersonalDataProcessingEO == null ? null
					: aLastConsentToPersonalDataProcessingEO.getConsentGiven();

			if (consentGiven != null) {
				throw new BCxInvalidDataException("The consent to the personal data processing can't be set to UNKNOWN!");
			}

			BCiConsentToPersonalDataProcessingITO consentToPersonalDataProcessingITO = aCustomerPersonITO.getConsentToPersonalDataProcessing();

			if (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsPhoneNotAllowed())) {
				throw new BCxInvalidDataException("The consent to the personal data processing is UNKNOWN. The phone communication is not allowed!");
			}
			if (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsMobileNotAllowed())) {
				throw new BCxInvalidDataException(
						"The consent to the personal data processing is UNKNOWN. The mobile communication is not allowed!");
			}
			if (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsPostNotAllowed())) {
				throw new BCxInvalidDataException("The consent to the personal data processing is UNKNOWN. The post communication is not allowed!");
			}
			if (!Boolean.TRUE.equals(consentToPersonalDataProcessingITO.getIsEmailNotAllowed())) {
				throw new BCxInvalidDataException("The consent to the personal data processing is UNKNOWN. The email communication is not allowed!");
			}
		}
		else if (BCnConsentToPersonalDataProcessingType.WITHDRAWN.equals(consentToPersonalDataProcessingType)) {
			throw new BCxInvalidDataException("The consent to the personal data processing type is not given, the record has to be invalidated!");
		}
	}

	private void validateCustomerPersonPhoneNumbers(
			String aBusinessPhone,
			String aPrivatePhone,
			String aMobilePhone,
			String aCustomerPersonIdentifier) {

		if (StringUtils.isEmpty(aBusinessPhone) && StringUtils.isEmpty(aPrivatePhone) && StringUtils.isEmpty(aMobilePhone)) {
			throw new BCxInvalidDataException("At least one phone number has to be set for this customer person [" + aCustomerPersonIdentifier
					+ "]!");
		}
	}

	/**
	 * Validates the customer person responsible person
	 *
	 * @param aSessionUser the session user
	 * @param aUserEO the user
	 */
	private void validateCustomerPersonResponsiblePerson(BCiSessionUser aSessionUser, BCcUserEO aUserEO) {

		boolean userRoleExists = systemTOResolver.resolveUserRoleExists(
				aSessionUser.getCurrentMandantId(),
				aUserEO,
				CUSTOMER_PERSON_RESPONSIBLE_PERSON_USER_ROLES);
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

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_DOCUMENT_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCcDataId getCustomerDocumentBrowseExport(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		return createCustomerDocumentBrowseExport(aCustomerId, aFilter, null);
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
	public BCcDataId createCustomerDocument(BCiNewCustomerDocumentITO aNewCustomerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCustomerDocumentITO.getDataId(), LockMode.NONE);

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
	public void deleteCustomerDocument(BCcDataId aCustomerDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerDocumentEO customerDocumentEO = customerDAO.getCustomerDocument(aCustomerDocumentId, LockMode.PESSIMISTIC_WRITE);

		customerDAO.deleteCustomerDocument(customerDocumentEO);
	}

	/* Supportive methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginGroupList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerOriginGroupEO> customerOriginGroupList = customerDAO.getCustomerOriginGroupList(
				sessionUser.getCurrentMandantId(),
				currentUserRole.isDealerUserRole() ? true : null,
				true);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerTOHelper.createLibraryItemList(customerOriginGroupList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginList(BCcDataId aCustomerOriginGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerOriginEO> customerOriginList = customerDAO.getCustomerOriginList(aCustomerOriginGroupId, true);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerTOHelper.createLibraryItemList(customerOriginList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getCustomerClassificationList(BCnCustomerCareType aCustomerCareType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerClassificationEO> customerClassificationList = customerDAO.getCustomerClassificationList(
				sessionUser.getCurrentMandantId(),
				aCustomerCareType);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = customerTOHelper.createLibraryItemList(customerClassificationList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList() {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerTOResolver.getCustomerBranchList(sessionUser, true);

		return customerBranchList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCustomerCareType> getAvailableCustomerCareTypeList(BCcDataId aDealerId) {
		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		List<BCnCustomerCareType> availableCustomerCareTypeList = resolveAvailableCustomerCareTypeList(dealerEO);
		return availableCustomerCareTypeList;
	}

}
