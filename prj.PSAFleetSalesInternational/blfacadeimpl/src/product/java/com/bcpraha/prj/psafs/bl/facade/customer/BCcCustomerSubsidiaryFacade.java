package com.bcpraha.prj.psafs.bl.facade.customer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.ByteArrayInputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.NotImplementedException;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSubsidiaryGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCcCustomerSubsidiaryTOHelper;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCiCustomerSubsidiaryImportParser;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCiCustomerSubsidiaryImportReportService;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryImportErrorTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportErrorTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiNewCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCnCustomerSubsidiaryImportErrorType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryFacade}
 * </p>
 * <p>
 * Description: customer subsidiary facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/6/2022 1:40 PM
 */
@Service
public class BCcCustomerSubsidiaryFacade extends BCcCommonFacade implements BCiCustomerSubsidiaryFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String CUSTOMER_RELATION_ID_PARAM_NAME = "aCustomerRelationId";
	private static final BCnCustomerRelationKind CUSTOMER_RELATION_KIND = BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY;
	private static final Date DEFAULT_VALID_UNTIL;

	static {
		try {
			DEFAULT_VALID_UNTIL = BCsDateTimeUtils.parseDateStringInDefaultFormat("2099-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}
	}

	@Autowired
	private BCcCustomerSubsidiaryTOHelper customerSubsidiaryTOHelper;

	@Autowired
	private BCiCustomerSubsidiaryImportParser customerSubsidiaryImportParser;

	@Autowired
	private BCiCustomerSubsidiaryImportReportService customerSubsidiaryImportReportService;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_SUBSIDIARY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryBrowseViewOTO getCustomerSubsidiaryBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		List<BCiCustomerSubsidiaryItemOTO> customerSubsidiaryItemList = customerDAO.getCustomerSubsidiaryItemList(
				aCustomerId,
				customerSecurityCondition.getMarketCondition(),
				customerSecurityCondition.getCustomerCareType(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				aDataFilter);
		Long customerSubsidiaryItemCount = customerDAO.getCustomerSubsidiaryItemCount(
				aCustomerId,
				customerSecurityCondition.getMarketCondition(),
				customerSecurityCondition.getCustomerCareType(),
				customerSecurityCondition.getCustomerProtocolCondition(),
				aDataFilter);

		BCnPermissionLevel customerSubsidiaryCreationPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryCreationPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerSubsidiaryListExportPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryListExportPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerSubsidiaryDataImportTemplateGenerationPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel customerSubsidiaryDataImportingPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDataImportingPermissionLevel(
				sessionUser,
				aCustomerId);

		BCiCustomerSubsidiaryBrowseViewOTO customerSubsidiaryBrowseViewOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryBrowseViewOTO(
				new BCcgdCustomerSubsidiaryBrowseViewOTO(),
				customerSubsidiaryItemList,
				customerSubsidiaryItemCount,
				customerSubsidiaryCreationPermissionLevel,
				customerSubsidiaryListExportPermissionLevel,
				customerSubsidiaryDataImportTemplateGenerationPermissionLevel,
				customerSubsidiaryDataImportingPermissionLevel);

		return customerSubsidiaryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_SUBSIDIARY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerSubsidiaryGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerSubsidiaryGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> excludedFieldNameSet = createCustomerSubsidiaryGridExcludedFieldNameSet(sessionUser);
		Set<String> hiddenFieldNameSet = createCustomerSubsidiaryGridHiddenFieldNameSet();
		modifyGridConfiguration(aGridConfiguration, null, excludedFieldNameSet, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createCustomerSubsidiaryGridExcludedFieldNameSet(
			BCiSessionUser aSessionUser) {

		BCnPermissionLevel customerRrdiNumberFieldPermissionLevel = customerSecurityResolver.resolveCustomerRrdiNumberFieldPermissionLevel(
				aSessionUser,
				null);

		Set<String> fields = new HashSet<>();

		if (BCnPermissionLevel.HIDDEN.equals(customerRrdiNumberFieldPermissionLevel)) {
			fields.add(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_RRDI_NUMBERS);
		}

		return fields;
	}

	private Set<String> createCustomerSubsidiaryGridHiddenFieldNameSet() {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_RRDI_NUMBERS)
				.collect(Collectors.toSet());

		return fields;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_SUBSIDIARY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerSubsidiaryBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerSubsidiaryBrowseExport(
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
	private BCcDataId createCustomerSubsidiaryBrowseExport(
			BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> customerDAO.getCustomerSubsidiaryItemList(
						aCustomerId,
						customerSecurityCondition.getMarketCondition(),
						customerSecurityCondition.getCustomerCareType(),
						customerSecurityCondition.getCustomerProtocolCondition(),
						aFilter1));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_SUBSIDIARY, paramName = CUSTOMER_RELATION_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryDetailOTO getCustomerSubsidiaryDetail(BCcDataId aCustomerRelationId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerRelationEO customerRelationEO = customerDAO.getCustomerRelation(aCustomerRelationId, LockMode.NONE);
		BCcDataId customerRelationId = customerRelationEO.getCustomerRelationId();

		BCiCustomerSubsidiaryKeyValueOTO subsidiaryOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryKeyValueOTO(
				new BCcgdCustomerSubsidiaryKeyValueOTO(),
				customerRelationEO.getSlaveCustomer(),
				customerRelationEO.getMasterCustomer(),
				customerRelationEO.getSlaveCustomer());

		BCnPermissionLevel customerSubsidiaryModificationPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryModificationPermissionLevel(
				sessionUser,
				customerRelationId);
		BCnPermissionLevel customerSubsidiaryDeletionPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryDeletionPermissionLevel(
				sessionUser,
				customerRelationId);
		BCnPermissionLevel validUntilFieldPermissionLevel = resolveCustomerSubsidiaryValidUntilFieldPermissionLevel(
				customerRelationEO,
				customerSubsidiaryModificationPermissionLevel);

		BCiCustomerSubsidiaryDetailOTO customerSubsidiaryDetailOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryDetailOTO(
				new BCcgdCustomerSubsidiaryDetailOTO(),
				customerRelationEO,
				subsidiaryOTO,
				validUntilFieldPermissionLevel,
				customerSubsidiaryModificationPermissionLevel,
				customerSubsidiaryDeletionPermissionLevel);
		return customerSubsidiaryDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_SUBSIDIARY, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerSubsidiaryDetailOTO getCustomerSubsidiaryDetailForNew(BCcDataId aCustomerId) {

		BCnPermissionLevel customerSubsidiaryModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerSubsidiaryDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewValidUntilPermissionLevel = BCnPermissionLevel.ENABLED;

		Date validSince = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		Date validUntil = normalizeValidUntil(DEFAULT_VALID_UNTIL);
		BCiCustomerSubsidiaryDetailOTO customerSubsidiaryDetailOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryDetailForNewOTO(
				new BCcgdCustomerSubsidiaryDetailOTO(),
				aCustomerId,
				validSince,
				validUntil,
				viewValidUntilPermissionLevel,
				customerSubsidiaryModificationPermissionLevel,
				customerSubsidiaryDeletionPermissionLevel);
		return customerSubsidiaryDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_SUBSIDIARY, paramName = "aNewCustomerSubsidiaryITO.customerId")
	@EntityLock(entityClass = BCcCustomerEO.class, idParamName = "aNewCustomerSubsidiaryITO.customerId")
	public BCiCustomerSubsidiaryCreationResultOTO createCustomerSubsidiary(BCiNewCustomerSubsidiaryITO aNewCustomerSubsidiaryITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId masterCustomerId = aNewCustomerSubsidiaryITO.getCustomerId();
		BCcDataId slaveCustomerId = aNewCustomerSubsidiaryITO.getSubsidiaryId();

		BCcCustomerEO masterCustomerEO = customerDAO.getCustomer(masterCustomerId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO slaveCustomerEO = customerDAO.getCustomer(slaveCustomerId, LockMode.PESSIMISTIC_WRITE);

		if (aNewCustomerSubsidiaryITO.getReuseCustomerPaymentTerm() == null) {
			boolean isPossibleToReuseMasterCustomerPaymentTerm = customerCoreService.resolveIsPossibleToReuseMasterCustomerPaymentTerm(
					masterCustomerId,
					slaveCustomerId);
			if (isPossibleToReuseMasterCustomerPaymentTerm) {
				BCiCustomerSubsidiaryCreationResultOTO customerSubsidiaryCreationResultOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryCreationResultOTO(
						new BCcgdCustomerSubsidiaryCreationResultOTO(),
						null,
						true);
				return customerSubsidiaryCreationResultOTO;
			}
		}

		BCcCustomerRelationEO newCustomerRelationEO = new BCcCustomerRelationEO();
		newCustomerRelationEO.setMasterCustomer(masterCustomerEO);
		newCustomerRelationEO.setSlaveCustomer(slaveCustomerEO);
		newCustomerRelationEO.setCustomerRelationKind(CUSTOMER_RELATION_KIND);
		BCcCustomerRelationEO customerRelationEO = updateCustomerSubsidiaryData(
				sessionUser,
				newCustomerRelationEO,
				aNewCustomerSubsidiaryITO);

		if (Boolean.TRUE.equals(aNewCustomerSubsidiaryITO.getReuseCustomerPaymentTerm())) {
			customerCoreService.createCustomerPaymentTermForSubsidiary(
					sessionUser,
					createModificationContext(sessionUser),
					customerRelationEO.getCustomerRelationId());
		}

		BCiCustomerSubsidiaryCreationResultOTO customerSubsidiaryCreationResultOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryCreationResultOTO(
				new BCcgdCustomerSubsidiaryCreationResultOTO(),
				customerRelationEO,
				false);
		return customerSubsidiaryCreationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_SUBSIDIARY, paramName = "aChangedCustomerSubsidiaryITO.customerRelationId")
	@EntityLock(entityClass = BCcCustomerRelationEO.class, idParamName = "aChangedCustomerSubsidiaryITO.customerRelationId")
	public void modifyCustomerSubsidiary(BCiChangedCustomerSubsidiaryITO aChangedCustomerSubsidiaryITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		/* Data loading */
		BCcDataId customerRelationId = aChangedCustomerSubsidiaryITO.getCustomerRelationId();
		BCcCustomerRelationEO customerRelationEO = customerDAO.getCustomerRelation(customerRelationId, LockMode.PESSIMISTIC_WRITE);

		/* Fill customer EO */
		customerRelationEO.setChangeTimestamp(aChangedCustomerSubsidiaryITO.getChangeTimestamp());

		updateCustomerSubsidiaryData(sessionUser, customerRelationEO, aChangedCustomerSubsidiaryITO);
	}

	private BCcCustomerRelationEO updateCustomerSubsidiaryData(
			BCiSessionUser aSessionUser,
			BCcCustomerRelationEO aCustomerRelationEO,
			BCiCustomerSubsidiaryITO aCustomerSubsidiaryITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Date validSince = normalizeValidSince(aCustomerSubsidiaryITO.getValidSince());
		Date validUntil = normalizeValidUntil(aCustomerSubsidiaryITO.getValidUntil());

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		boolean customerRelationChanged = false;
		if (!BCsObjectUtils.objectsEqual(validSince, aCustomerRelationEO.getValidSince())
				|| !BCsObjectUtils.objectsEqual(validUntil, aCustomerRelationEO.getValidUntil())) {

			customerRelationChanged = true;

			validateCustomerSubsidiaryRelationPeriod(
					aCustomerRelationEO,
					validSince,
					validUntil);

			aCustomerRelationEO.setValidSince(validSince);
			validateAndUpdateValue(
					validUntil,
					aCustomerRelationEO.getValidUntil(),
					true,
					() -> resolveCustomerSubsidiaryValidUntilFieldPermissionLevel(aCustomerRelationEO, BCnPermissionLevel.ENABLED),
					BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_UNTIL,
					aCustomerRelationEO::setValidUntil,
					true);

			if (!BCsObjectUtils.objectsEqual(
					aCustomerRelationEO.getMasterCustomer().getCustomerCareType(),
					aCustomerRelationEO.getSlaveCustomer().getCustomerCareType())) {
				modifyCustomerSubsidiaryCareType(aSessionUser, aCustomerRelationEO.getMasterCustomer(), aCustomerRelationEO.getSlaveCustomer());
				customerDAO.flush();
			}
			else {
				copyCustomerAreaAssignment(aCustomerRelationEO.getMasterCustomer(), aCustomerRelationEO.getSlaveCustomer());
			}

			terminateSubsidiaryProtocols(aSessionUser, aCustomerRelationEO.getSlaveCustomer(), validSince, validUntil);
		}

		BCcCustomerRelationEO customerRelationEO = aCustomerRelationEO;
		if (aCustomerRelationEO.getCustomerRelationId() == null) {
			customerRelationEO = customerDAO.insertCustomerRelation(aCustomerRelationEO);
		}

		if (customerRelationChanged) {
			customerDAO.flush();

			protocolCoreService.updateCustomerProtocols(modificationContext, customerRelationEO.getMasterCustomer().getCustomerId(), false);
			customerCoreService.updateCustomerRelations(customerRelationEO.getMasterCustomer().getCustomerId());
			customerCoreService.updateCustomerType(customerRelationEO.getMasterCustomer().getCustomerId(), true, true);
		}

		return customerRelationEO;
	}

	private void modifyCustomerSubsidiaryCareType(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO) {
		customerTOResolver.updateCustomerCareType(
				aSlaveCustomerEO,
				aMasterCustomerEO.getCustomerCareType(),
				BCsDateTimeUtils.createCurrentDate(),
				aMasterCustomerEO.getCustomerOrigin(),
				aMasterCustomerEO.getCustomerBusinessType(),
				aCustomerEO -> copyCustomerAreaAssignment(aMasterCustomerEO, aSlaveCustomerEO),
				(aProtocolEO, aValidUntil) -> protocolTOResolver.terminateProtocol(aSessionUser, aProtocolEO, aValidUntil));
	}

	private BCnPermissionLevel resolveCustomerSubsidiaryValidUntilFieldPermissionLevel(
			BCcCustomerRelationEO aCustomerRelationEO,
			BCnPermissionLevel aCustomerSubsidiaryModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCustomerSubsidiaryModificationPermissionLevel)) {
			return aCustomerSubsidiaryModificationPermissionLevel;
		}

		if (aCustomerRelationEO == null || aCustomerRelationEO.getValidUntil() == null) {
			return BCnPermissionLevel.ENABLED;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		return currentDate.before(aCustomerRelationEO.getValidUntil()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	private void validateCustomerSubsidiaryRelationPeriod(
			BCcCustomerRelationEO aCustomerRelationEO,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO masterCustomerEO = aCustomerRelationEO.getMasterCustomer();
		BCcCustomerEO slaveCustomerEO = aCustomerRelationEO.getSlaveCustomer();

		validateDate(aValidSince, null, aValidUntil, BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_DETAIL_OTO.VALID_SINCE);
		validateDate(aValidUntil, aValidSince, null, BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_DETAIL_OTO.VALID_UNTIL);
		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerRelationEO,
				slaveCustomerEO.getCustomerCode(),
				aS -> customerDAO.getCustomerRelationList(
						slaveCustomerEO.getCustomerId(),
						null,
						null,
						null,
						aValidSince,
						aValidUntil,
						BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY),
				BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGSUBSIDIARIES,
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE);

		BCsFacadeValidationUtils.validateDuplicity(
				new BCcCustomerRelationEO(),
				slaveCustomerEO.getCustomerCode(),
				aS -> customerDAO.getCustomerRelationList(
						null,
						null,
						null,
						masterCustomerEO.getCustomerId(),
						aValidSince,
						aValidUntil,
						BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY),
				BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGSUBSIDIARIES,
				BCcgFacadeTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE);

		boolean isCustomerCareTypeValid = validateCustomerCareType(masterCustomerEO, slaveCustomerEO, aValidSince);
		if (!isCustomerCareTypeValid) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_FACADE_INVALIDCUSTOMERCARETYPE),
					BCnMessageType.WARNING);
		}

		boolean areProtocolsValid = validateProtocolOverlapping(masterCustomerEO, slaveCustomerEO, aValidSince, aValidUntil);
		if (!areProtocolsValid) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_OVERLAPPINGPROTOCOLS),
					BCnMessageType.WARNING);
		}

	}

	private boolean validateCustomerCareType(
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO,
			Date aValidSince) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (!currentDate.after(aValidSince)
				&& !BCsObjectUtils.objectsEqual(aMasterCustomerEO.getCustomerCareType(), aSlaveCustomerEO.getCustomerCareType())) {
			return false;
		}
		return true;
	}

	private boolean validateProtocolOverlapping(
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO,
			Date aValidSince,
			Date aValidUntil) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (!aValidSince.after(currentDate)) {
			boolean isValid = protocolCoreService.validateProtocolOverlapping(
					aMasterCustomerEO.getCustomerId(),
					aSlaveCustomerEO.getCustomerId(),
					aValidSince,
					aValidUntil);

			return isValid;
		}
		return true;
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
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_SUBSIDIARY, paramName = CUSTOMER_RELATION_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerRelationEO.class, idParamName = CUSTOMER_RELATION_ID_PARAM_NAME)
	public void deleteCustomerSubsidiary(BCcDataId aCustomerRelationId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerRelationEO customerRelationEO = customerDAO.getCustomerRelation(aCustomerRelationId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO masterCustomerEO = customerRelationEO.getMasterCustomer();
		BCcCustomerEO slaveCustomerEO = customerRelationEO.getSlaveCustomer();

		customerDAO.deleteCustomerRelation(customerRelationEO);
		customerDAO.flush();

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		protocolCoreService.updateCustomerProtocols(modificationContext, masterCustomerEO.getCustomerId(), false);
		customerCoreService.updateCustomerRelations(masterCustomerEO.getCustomerId());
		customerCoreService.updateCustomerType(masterCustomerEO.getCustomerId(), true, true);

		customerDAO.flush();

		protocolCoreService.updateCustomerProtocols(modificationContext, slaveCustomerEO.getCustomerId(), false);
		customerCoreService.updateCustomerRelations(slaveCustomerEO.getCustomerId());
		customerCoreService.updateCustomerType(slaveCustomerEO.getCustomerId(), true, true);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.GENERATE_CUSTOMER_SUBSIDIARY_DATA_IMPORT_TEMPLATE, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerSubsidiaryDataImportTemplateAsyncProcess(BCcDataId aCustomerId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> generateCustomerSubsidiaryImportReport(
				aCustomerId,
				false,
				null,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.IMPORT_CUSTOMER_SUBSIDIARY_DATA, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getImportCustomerSubsidiaryDataAsyncProcess(BCcDataId aCustomerId, BCcDataId aDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		String pId = getAsyncProcessExecutor().createAsyncProcessTask(aProcessTask -> {
			BCiCustomerSubsidiaryImportResultOTO customerSubsidiaryImportResultOTO = importCustomerSubsidiaryData(
					sessionUser,
					aCustomerId,
					aDocumentId,
					aProcessTask);
			aProcessTask.setData(customerSubsidiaryImportResultOTO);
		});
		return pId;
	}

	private BCiCustomerSubsidiaryImportResultOTO importCustomerSubsidiaryData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aDocumentId,
			BCcProcessTask<?> aProcessTask) {

		Set<BCcDataId> originalMasterCustomerIdSet = new HashSet<>();

		BCiCustomerSubsidiaryImportDataITO customerSubsidiaryDataITO = getTransactionalConcurrencyMediator().execute(() -> resolveCustomerSubsidiaryImportData(
						aDocumentId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Parse customer subsidiary data");
		BCigdCustomerSubsidiaryImportResultOTO customerSubsidiaryImportResultOTO = executeCustomerSubsidiaryDataImport(
				aSessionUser,
				aCustomerId,
				customerSubsidiaryDataITO,
				originalMasterCustomerIdSet,
				aProcessTask);

		if (!customerSubsidiaryImportResultOTO.isSuccess()) {
			BCcDataId documentId = getTransactionalConcurrencyMediator().execute(
					() -> generateCustomerSubsidiaryImportReport(
							aCustomerId,
							true,
							customerSubsidiaryDataITO.getCustomerSubsidiaryList(),
							null),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Invalid subsidiary import data generation!");
			customerSubsidiaryImportResultOTO.setDocumentId(documentId);
		}
		getTransactionalConcurrencyMediator().execute(
				() -> {
					BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

					protocolCoreService.updateCustomerProtocols(modificationContext, aCustomerId, false);
					customerCoreService.updateCustomerRelations(aCustomerId);
					customerCoreService.updateCustomerType(aCustomerId, true, true);

					/* Update of the protocols for possible terminated relations */
					originalMasterCustomerIdSet.remove(aCustomerId);
					originalMasterCustomerIdSet.forEach(e -> protocolCoreService.updateCustomerProtocols(modificationContext, e, false));
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Invalid subsidiary import data generation!");

		return customerSubsidiaryImportResultOTO;
	}

	private BCiCustomerSubsidiaryImportDataITO resolveCustomerSubsidiaryImportData(BCcDataId aDocumentId) {

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();
		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		byte[] resourceData = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
		ByteArrayInputStream is = new ByteArrayInputStream(resourceData);
		BCiCustomerSubsidiaryImportDataITO customerSubsidiaryImportDataITO = customerSubsidiaryImportParser.parse(is);
		return customerSubsidiaryImportDataITO;
	}

	private BCcDataId generateCustomerSubsidiaryImportReport(
			BCcDataId aCustomerId,
			boolean aErrorSupported,
			List<BCiCustomerSubsidiaryImportItemTO> aCustomerSubsidiaryImportItemList,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiCustomerSubsidiaryImportReportDataOTO subsidiaryImportReportDataOTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportReportDataOTO(
				new BCcgdCustomerSubsidiaryImportReportDataOTO(),
				customerEO,
				aErrorSupported,
				aCustomerSubsidiaryImportItemList);

		BCcDataId documentId = getDataReportExecutor().generateReport(
				customerSubsidiaryImportReportService,
				aProcessTask,
				() -> subsidiaryImportReportDataOTO);

		return documentId;
	}

	private BCigdCustomerSubsidiaryImportResultOTO executeCustomerSubsidiaryDataImport(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCiCustomerSubsidiaryImportDataITO aCustomerSubsidiaryImportDataITO,
			Set<BCcDataId> aOriginalMasterCustomerIdSet,
			BCcProcessTask<?> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCigdCustomerSubsidiaryImportResultOTO customerSubsidiaryImportResultOTO = getTransactionalConcurrencyMediator().execute(() -> {
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aCustomerSubsidiaryImportDataITO.getCustomerNationalIdent());
			if (customerNationalIdent == null || !BCsObjectUtils.objectsEqual(customerEO.getCustomerNationalIdent(), customerNationalIdent)) {
				return customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportResultOTO(
						new BCcgdCustomerSubsidiaryImportResultOTO(),
						false,
						null,
						List.of(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERSUBSIDIARY_FACADE_INVALIDIMPORTDATAHEADER)));
			}
			return null;
		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "");
		if (customerSubsidiaryImportResultOTO != null) {
			return customerSubsidiaryImportResultOTO;
		}

		Map<String, BCcDataId> slaveCustomerIdMap = new HashMap<>();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);
		Set<BCnCustomerSubsidiaryImportErrorType> errorTypeSet = new HashSet<>();

		AtomicInteger dataCounter = new AtomicInteger(0);
		BCcProgressHolder progressHolder = aProcessTask == null
				? null
				: new BCcProgressHolder(aProcessTask, aCustomerSubsidiaryImportDataITO.getCustomerSubsidiaryList().size());

		Set<BCiCustomerSubsidiaryImportItemTO> repeatCustomerSubsidiaryImportSet = importCustomerSubsidiaryImportCollection(
				aSessionUser,
				modificationContext,
				aCustomerId,
				slaveCustomerIdMap,
				dataCounter,
				errorTypeSet,
				aCustomerSubsidiaryImportDataITO.getCustomerSubsidiaryList(),
				aOriginalMasterCustomerIdSet,
				progressHolder);
		int previouslyProcessedRecord = aCustomerSubsidiaryImportDataITO.getCustomerSubsidiaryList().size();
		while (!repeatCustomerSubsidiaryImportSet.isEmpty() && previouslyProcessedRecord > repeatCustomerSubsidiaryImportSet.size()) {
			previouslyProcessedRecord = repeatCustomerSubsidiaryImportSet.size();
			repeatCustomerSubsidiaryImportSet = importCustomerSubsidiaryImportCollection(
					aSessionUser,
					modificationContext,
					aCustomerId,
					slaveCustomerIdMap,
					dataCounter,
					errorTypeSet,
					repeatCustomerSubsidiaryImportSet,
					aOriginalMasterCustomerIdSet,
					null);
		}

		if (repeatCustomerSubsidiaryImportSet.isEmpty()) {
			errorTypeSet.remove(BCnCustomerSubsidiaryImportErrorType.CUSTOMER_SUBSIDIARY_HAS_OWN_SUBSIDIARIES);
		}

		if (errorTypeSet.isEmpty()) {
			if (dataCounter.get() > 0) {
				return customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportResultOTO(
						new BCcgdCustomerSubsidiaryImportResultOTO(),
						true,
						null,
						Collections.emptyList());
			}
			errorTypeSet.add(BCnCustomerSubsidiaryImportErrorType.NO_DATA);
		}

		List<String> messageList = errorTypeSet.stream()
				.sorted()
				.map(e -> BCsLocalizator.getText(e.getLongLocalizationKey()))
				.collect(Collectors.toList());

		return customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportResultOTO(
				new BCcgdCustomerSubsidiaryImportResultOTO(),
				false,
				null,
				messageList);
	}

	private Set<BCiCustomerSubsidiaryImportItemTO> importCustomerSubsidiaryImportCollection(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcDataId aCustomerId,
			Map<String, BCcDataId> aRelatedCustomerMap,
			AtomicInteger aChangedDataCounter,
			Set<BCnCustomerSubsidiaryImportErrorType> aErrorTypeSet,
			Collection<BCiCustomerSubsidiaryImportItemTO> aCustomerSubsidiaryImportCollection,
			Set<BCcDataId> aOriginalMasterCustomerIdSet,
			BCcProgressHolder aProgressHolder) {

		Set<BCiCustomerSubsidiaryImportItemTO> customerSubsidiaryImportItemSet = new HashSet<>();
		BCsConcurrencyUtils.executeInBatch(aCustomerSubsidiaryImportCollection, aBuffer -> {
					for (BCiCustomerSubsidiaryImportItemTO customerSubsidiaryImportItemTO : aBuffer) {
						BCcCustomerSubsidiaryImportRecordResult customerSubsidiaryImportRecordResult = importCustomerSubsidiaryRecord(
								aSessionUser,
								aModificationContext,
								aCustomerId,
								customerSubsidiaryImportItemTO,
								aRelatedCustomerMap,
								aOriginalMasterCustomerIdSet);

						if (aProgressHolder != null) {
							aProgressHolder.update();
						}
						if (customerSubsidiaryImportRecordResult.isDataChanged()) {
							aChangedDataCounter.incrementAndGet();
						}

						BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryImportRecordResult.getCustomerSubsidiaryImportErrorTO();
						if (customerSubsidiaryImportErrorTO != null) {
							aErrorTypeSet.addAll(customerSubsidiaryImportErrorTO.getErrorTypeList());
						}
						((BCigdCustomerSubsidiaryImportItemTO) customerSubsidiaryImportItemTO).setCustomerSubsidiaryImportError(
								customerSubsidiaryImportErrorTO);

						if (customerSubsidiaryImportRecordResult.isRepeatImport()) {
							customerSubsidiaryImportItemSet.add(customerSubsidiaryImportItemTO);
						}
					}

				},
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

		return customerSubsidiaryImportItemSet;
	}

	private BCcCustomerSubsidiaryImportRecordResult importCustomerSubsidiaryRecord(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aDataModificationContext,
			BCcDataId aMasterCustomerId,
			BCiCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO,
			Map<String, BCcDataId> aRelatedCustomerIdMap,
			Set<BCcDataId> aOriginalMasterCustomerIdSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getCustomerNationalIdent())) {
			BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
					new BCcgdCustomerSubsidiaryImportErrorTO(),
					List.of(BCnCustomerSubsidiaryImportErrorType.MANDATORY_DATA_MISSING),
					List.of(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_NATIONAL_IDENT));
			return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
		}

		BCcCustomerEO masterCustomerEO = customerDAO.getCustomer(aMasterCustomerId, LockMode.NONE);

		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aCustomerSubsidiaryImportItemTO.getCustomerNationalIdent());
		if (aCustomerSubsidiaryImportItemTO.getCustomerNationalIdent().contains(" ")
				|| BCsObjectUtils.objectsEqual(masterCustomerEO.getCustomerNationalIdent(), customerNationalIdent)) {
			BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
					new BCcgdCustomerSubsidiaryImportErrorTO(),
					List.of(BCnCustomerSubsidiaryImportErrorType.INVALID_DATA),
					List.of(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_NATIONAL_IDENT));
			return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
		}

		BCcDataId customerId = aRelatedCustomerIdMap.get(customerNationalIdent);
		if (customerId != null) {
			BCcCustomerEO slaveCustomerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
			boolean dataChanged = updateCustomerData(aSessionUser, slaveCustomerEO, aCustomerSubsidiaryImportItemTO);
			return new BCcCustomerSubsidiaryImportRecordResult(null, dataChanged, false);
		}
		List<String> invalidFieldList = new ArrayList<>();
		BCcDateRange dateRange = resolveCustomerSubsidiaryDateRange(
				aDataModificationContext,
				aCustomerSubsidiaryImportItemTO,
				invalidFieldList);
		if (!invalidFieldList.isEmpty()) {
			BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
					new BCcgdCustomerSubsidiaryImportErrorTO(),
					List.of(BCnCustomerSubsidiaryImportErrorType.INVALID_DATA),
					invalidFieldList);
			return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
		}

		List<BCcCustomerRelationEO> masterCustomerRelationList = customerDAO.getCustomerRelationList(
				null,
				null,
				null,
				masterCustomerEO.getCustomerId(),
				dateRange.getStartDate(),
				dateRange.getEndDate(),
				CUSTOMER_RELATION_KIND);
		if (!masterCustomerRelationList.isEmpty()) {
			BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
					new BCcgdCustomerSubsidiaryImportErrorTO(),
					List.of(BCnCustomerSubsidiaryImportErrorType.PARENT_CUSTOMER_IS_SUBSIDIARY),
					List.of(
							BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_SINCE,
							BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_UNTIL));
			return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
		}

		BCcCustomerEO slaveCustomerEO = customerDAO.findCustomerByNationalIdent(masterCustomerEO.getMarketId(), customerNationalIdent);
		if (slaveCustomerEO == null) {
			List<String> missingMandatoryFieldList = validateCustomerMandatoryFields(aCustomerSubsidiaryImportItemTO);
			if (!missingMandatoryFieldList.isEmpty()) {
				BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
						new BCcgdCustomerSubsidiaryImportErrorTO(),
						List.of(BCnCustomerSubsidiaryImportErrorType.MANDATORY_DATA_MISSING),
						missingMandatoryFieldList);
				return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
			}
			slaveCustomerEO = createSlaveCustomer(
					aDataModificationContext,
					masterCustomerEO,
					customerNationalIdent,
					aCustomerSubsidiaryImportItemTO);
		}
		else {
			List<BCcCustomerRelationEO> originalMasterCustomerRelationList = customerDAO.getCustomerRelationList(
					null,
					slaveCustomerEO.getCustomerId(),
					null,
					null,
					dateRange.getStartDate(),
					dateRange.getEndDate(),
					CUSTOMER_RELATION_KIND);

			if (!originalMasterCustomerRelationList.isEmpty()) {
				BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
						new BCcgdCustomerSubsidiaryImportErrorTO(),
						List.of(BCnCustomerSubsidiaryImportErrorType.CUSTOMER_SUBSIDIARY_HAS_OWN_SUBSIDIARIES),
						Collections.emptyList());
				return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, true);
			}

			boolean isCustomerCareTypeValid = validateCustomerCareType(masterCustomerEO, slaveCustomerEO, dateRange.getStartDate());
			if (!isCustomerCareTypeValid) {
				BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
						new BCcgdCustomerSubsidiaryImportErrorTO(),
						List.of(BCnCustomerSubsidiaryImportErrorType.CUSTOMER_CARE_TYPE_CONFLICT),
						Collections.emptyList());
				return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
			}

			boolean areProtocolsValid = validateProtocolOverlapping(
					masterCustomerEO,
					slaveCustomerEO,
					dateRange.getStartDate(),
					dateRange.getEndDate());
			if (!areProtocolsValid) {
				BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO = customerSubsidiaryTOHelper.fillCustomerSubsidiaryImportErrorTO(
						new BCcgdCustomerSubsidiaryImportErrorTO(),
						List.of(BCnCustomerSubsidiaryImportErrorType.PROMO_CODE_OVERLAPPING),
						Collections.emptyList());
				return new BCcCustomerSubsidiaryImportRecordResult(customerSubsidiaryImportErrorTO, false, false);
			}

			updateCustomerData(aSessionUser, slaveCustomerEO, aCustomerSubsidiaryImportItemTO);

			List<BCcCustomerRelationEO> originalSlaveCustomerRelationList = customerDAO.getCustomerRelationList(
					null,
					null,
					null,
					slaveCustomerEO.getCustomerId(),
					dateRange.getStartDate(),
					dateRange.getEndDate(),
					CUSTOMER_RELATION_KIND);

			BCcCustomerRelationEO customerRelationEO = null;
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			for (BCcCustomerRelationEO originalCustomerRelationEO : originalSlaveCustomerRelationList) {
				if (BCsObjectUtils.objectsEqual(originalCustomerRelationEO.getMasterCustomer(), masterCustomerEO) && customerRelationEO == null) {
					BCcDateRange originalDateRange = BCcDateRange.of(
							originalCustomerRelationEO.getValidSince(),
							originalCustomerRelationEO.getValidUntil());
					if (!dateRange.getEndDate().before(currentDate) && BCsCommonUtils.resolveIsInDateRange(originalDateRange, currentDate)) {
						customerRelationEO = originalCustomerRelationEO;
						continue;
					}
				}

				aOriginalMasterCustomerIdSet.add(originalCustomerRelationEO.getMasterCustomer().getCustomerId());

				Date validUntil = normalizeValidUntil(dateRange.getStartDate(), -1);
				if (originalCustomerRelationEO.getValidSince().before(validUntil)) {
					originalCustomerRelationEO.setValidUntil(validUntil);
				}
				else {
					customerDAO.deleteCustomerRelation(originalCustomerRelationEO);
				}
			}

			if (!BCsObjectUtils.objectsEqual(masterCustomerEO.getCustomerCareType(), slaveCustomerEO.getCustomerCareType())) {
				modifyCustomerSubsidiaryCareType(aSessionUser, masterCustomerEO, slaveCustomerEO);
				customerDAO.flush();
			}
			else {
				copyCustomerAreaAssignment(masterCustomerEO, slaveCustomerEO);
			}

			terminateSubsidiaryProtocols(aSessionUser, slaveCustomerEO, dateRange.getStartDate(), dateRange.getEndDate());

			if (customerRelationEO != null) {
				boolean validityChanged = updateValue(
						dateRange.getEndDate(),
						customerRelationEO.getValidUntil(),
						customerRelationEO::setValidUntil,
						false);

				aRelatedCustomerIdMap.put(slaveCustomerEO.getCustomerNationalIdent(), slaveCustomerEO.getCustomerId());
				BCcCustomerSubsidiaryImportRecordResult customerSubsidiaryImportRecordResult = new BCcCustomerSubsidiaryImportRecordResult(
						null,
						validityChanged,
						false);
				return customerSubsidiaryImportRecordResult;
			}

		}

		BCcCustomerRelationEO customerRelationEO = new BCcCustomerRelationEO();
		customerRelationEO.setMasterCustomer(masterCustomerEO);
		customerRelationEO.setSlaveCustomer(slaveCustomerEO);
		customerRelationEO.setValidSince(dateRange.getStartDate());
		customerRelationEO.setValidUntil(dateRange.getEndDate());
		customerRelationEO.setCustomerRelationKind(CUSTOMER_RELATION_KIND);

		customerDAO.insertCustomerRelation(customerRelationEO);

		boolean isRecommendedToCreateCustomerPaymentTermForSubsidiary = customerCoreService.resolveIsPossibleToReuseMasterCustomerPaymentTerm(
				masterCustomerEO.getCustomerId(),
				slaveCustomerEO.getCustomerId());
		if (isRecommendedToCreateCustomerPaymentTermForSubsidiary) {
			customerCoreService.createCustomerPaymentTermForSubsidiary(
					aSessionUser,
					aDataModificationContext,
					customerRelationEO.getCustomerRelationId());
		}

		aRelatedCustomerIdMap.put(slaveCustomerEO.getCustomerNationalIdent(), slaveCustomerEO.getCustomerId());

		BCcCustomerSubsidiaryImportRecordResult customerSubsidiaryImportRecordResult = new BCcCustomerSubsidiaryImportRecordResult(
				null,
				true,
				false);
		return customerSubsidiaryImportRecordResult;
	}

	private BCcDateRange resolveCustomerSubsidiaryDateRange(
			BCcDataModificationContext aDataModificationContext,
			BCiCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO,
			List<String> aInvalidFieldList) {

		Date validSince;
		Date validUntil;
		Set<String> invalidFieldSet = new HashSet<>();
		if (aCustomerSubsidiaryImportItemTO.getValidSince() != null) {
			validSince = normalizeValidSince(aCustomerSubsidiaryImportItemTO.getValidSince(), 0);
		}
		else {
			if (aCustomerSubsidiaryImportItemTO.getValidSinceValue() != null) {
				invalidFieldSet.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_SINCE);
			}
			validSince = normalizeValidSince(aDataModificationContext.getModificationDate(), 1);
		}

		if (aCustomerSubsidiaryImportItemTO.getValidUntil() != null) {
			validUntil = normalizeValidUntil(aCustomerSubsidiaryImportItemTO.getValidUntil(), 0);
		}
		else {
			if (aCustomerSubsidiaryImportItemTO.getValidUntilValue() != null) {
				invalidFieldSet.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_UNTIL);
			}
			validUntil = normalizeValidUntil(DEFAULT_VALID_UNTIL);
		}

		if (!validSince.before(validUntil)) {
			invalidFieldSet.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_SINCE);
			invalidFieldSet.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.VALID_UNTIL);
		}
		aInvalidFieldList.addAll(invalidFieldSet);
		return BCcDateRange.of(validSince, validUntil);
	}

	private List<String> validateCustomerMandatoryFields(BCiCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO) {
		List<String> missingMandatoryFieldList = new ArrayList<>();
		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getCustomerLegalName())) {
			missingMandatoryFieldList.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CUSTOMER_LEGAL_NAME);
		}
		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getStreet())) {
			missingMandatoryFieldList.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.STREET);
		}
		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getZip())) {
			missingMandatoryFieldList.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.ZIP);
		}
		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getCity())) {
			missingMandatoryFieldList.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.CITY);
		}
		if (StringUtils.isEmpty(aCustomerSubsidiaryImportItemTO.getPhone())) {
			missingMandatoryFieldList.add(BCcgFacadeTOMetadata.CUSTOMER_SUBSIDIARY_CUSTOMER_SUBSIDIARY_IMPORT_ITEM_TO.PHONE);
		}
		return missingMandatoryFieldList;
	}

	private boolean updateCustomerData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO) {

		boolean vatIdentChanged = false;
		if (aCustomerEO.getCustomerVatIdent() == null && aCustomerSubsidiaryImportItemTO.getCustomerVatIdent() != null) {
			aCustomerEO.setCustomerVatIdent(aCustomerSubsidiaryImportItemTO.getCustomerVatIdent());
			vatIdentChanged = true;
		}
		boolean dataChanged = vatIdentChanged;
		if (aCustomerEO.getCustomerLegalName() == null && aCustomerSubsidiaryImportItemTO.getCustomerLegalName() != null) {
			aCustomerEO.setCustomerLegalName(aCustomerSubsidiaryImportItemTO.getCustomerLegalName());
			dataChanged = true;
		}
		if (aCustomerEO.getCustomerCommercialName() == null && aCustomerSubsidiaryImportItemTO.getCustomerLegalName() != null) {
			aCustomerEO.setCustomerCommercialName(aCustomerSubsidiaryImportItemTO.getCustomerLegalName());
			dataChanged = true;
		}
		if (aCustomerEO.getStreet() == null && aCustomerSubsidiaryImportItemTO.getStreet() != null) {
			aCustomerEO.setStreet(aCustomerSubsidiaryImportItemTO.getStreet());
			dataChanged = true;
		}
		if (aCustomerEO.getStreetNumber() == null && aCustomerSubsidiaryImportItemTO.getStreetNumber() != null) {
			aCustomerEO.setStreetNumber(aCustomerSubsidiaryImportItemTO.getStreetNumber());
			dataChanged = true;
		}
		if (aCustomerEO.getZip() == null && aCustomerSubsidiaryImportItemTO.getZip() != null) {
			aCustomerEO.setZip(aCustomerSubsidiaryImportItemTO.getZip());
			dataChanged = true;
		}
		if (aCustomerEO.getCity() == null && aCustomerSubsidiaryImportItemTO.getCity() != null) {
			aCustomerEO.setCity(aCustomerSubsidiaryImportItemTO.getCity());
			dataChanged = true;
		}
		if (aCustomerEO.getCustomerAddress1() == null && aCustomerSubsidiaryImportItemTO.getCustomerAddress1() != null) {
			aCustomerEO.setCustomerAddress1(aCustomerSubsidiaryImportItemTO.getCustomerAddress1());
			dataChanged = true;
		}
		if (aCustomerEO.getPhone() == null && aCustomerSubsidiaryImportItemTO.getPhone() != null) {
			aCustomerEO.setPhone(aCustomerSubsidiaryImportItemTO.getPhone());
			dataChanged = true;
		}
		if (aCustomerEO.getWww() == null && aCustomerSubsidiaryImportItemTO.getWww() != null) {
			aCustomerEO.setWww(aCustomerSubsidiaryImportItemTO.getWww());
			dataChanged = true;
		}

		if (vatIdentChanged) {
			customerCoreService.updateCustomerPaymentTerm(aSessionUser, aCustomerEO.getCustomerId());
		}

		return dataChanged;
	}

	private BCcCustomerEO createSlaveCustomer(
			BCcDataModificationContext aDataModificationContext,
			BCcCustomerEO aMasterCustomerEO,
			String aCustomerNationalIdent,
			BCiCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcMarketEO marketEO = aMasterCustomerEO.getMarket();
		String customerCode = getBusinessCodeGeneratorProvider().generateCustomerCode(marketEO.getMarketId());
		BCcCustomerTrafficLightEO customerTrafficLightEO = customerDAO.findCustomerTrafficLight(
				marketEO.isInternationalMarket(),
				BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_TRAFFIC_LIGHT_CODE);
		BCcCustomerCategoryEO customerCategoryEO = customerDAO.findCustomerCategory(
				BCsCommonDaoConsts.DEFAULT_SUBSIDIARY_CUSTOMER_CATEGORY_CODE);

		BCcCustomerEO slaveCustomerEO = new BCcCustomerEO();
		slaveCustomerEO.setMarket(marketEO);
		slaveCustomerEO.setCustomerNationalIdent(aCustomerNationalIdent);
		slaveCustomerEO.setCustomerVatIdent(aCustomerSubsidiaryImportItemTO.getCustomerVatIdent());
		slaveCustomerEO.setCustomerCode(customerCode);
		slaveCustomerEO.setCustomerType(aMasterCustomerEO.getCustomerType());
		slaveCustomerEO.setCustomerRelationType(BCnCustomerRelationType.NONE);
		slaveCustomerEO.setCustomerBuyPhaseState(aMasterCustomerEO.getCustomerBuyPhaseState());
		slaveCustomerEO.setCustomerCareType(aMasterCustomerEO.getCustomerCareType());
		slaveCustomerEO.setCustomerLegalName(aCustomerSubsidiaryImportItemTO.getCustomerLegalName());
		slaveCustomerEO.setCustomerCommercialName(aCustomerSubsidiaryImportItemTO.getCustomerLegalName());
		slaveCustomerEO.setStreet(aCustomerSubsidiaryImportItemTO.getStreet());
		slaveCustomerEO.setStreetNumber(aCustomerSubsidiaryImportItemTO.getStreetNumber());
		slaveCustomerEO.setCustomerAddress1(aCustomerSubsidiaryImportItemTO.getCustomerAddress1());
		slaveCustomerEO.setZip(aCustomerSubsidiaryImportItemTO.getZip());
		slaveCustomerEO.setCity(aCustomerSubsidiaryImportItemTO.getCity());
		slaveCustomerEO.setCountry(aMasterCustomerEO.getCountry());
		slaveCustomerEO.setPhone(aCustomerSubsidiaryImportItemTO.getPhone());
		slaveCustomerEO.setWww(aCustomerSubsidiaryImportItemTO.getWww());
		slaveCustomerEO.setCustomerBusinessType(aMasterCustomerEO.getCustomerBusinessType());
		slaveCustomerEO.setCustomerTrafficLight(customerTrafficLightEO);
		slaveCustomerEO.setCustomerCategory(customerCategoryEO);

		customerDAO.insertCustomer(slaveCustomerEO);

		/* Owners */
		copyCustomerAreaAssignment(aMasterCustomerEO, slaveCustomerEO);

		String contactPersonLastName = aCustomerSubsidiaryImportItemTO.getContactPersonLastName();
		String contactPersonEmail = aCustomerSubsidiaryImportItemTO.getContactPersonEmail();

		BCcCustomerPersonEO customerPersonEO = new BCcCustomerPersonEO();
		customerPersonEO.setCustomer(slaveCustomerEO);
		customerPersonEO.setActive(true);
		customerPersonEO.setFirstName(aCustomerSubsidiaryImportItemTO.getContactPersonFirstName());
		customerPersonEO.setLastName(StringUtils.isNotEmpty(contactPersonLastName)
				? contactPersonLastName
				: "UNKNOWN");
		customerPersonEO.setEmail(contactPersonEmail);
		customerPersonEO.setBusinessPhone(aCustomerSubsidiaryImportItemTO.getContactPersonPhone());
		customerPersonEO.setNoEmailReason(StringUtils.isEmpty(contactPersonEmail) ? BCnNoEmailReason.NO_EMAIL_WAS_GIVEN : null);
		customerPersonEO.setEmailSupportType(StringUtils.isNotEmpty(contactPersonEmail) ? BCnEmailSupportType.NO_CONSENT : null);

		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = customerTOResolver.createDefaultConsentToPersonalDataProcessing(
				customerPersonEO,
				aDataModificationContext.getModificationUser(),
				aDataModificationContext.getModificationDate());
		customerDAO.insertCustomerPerson(customerPersonEO, consentToPersonalDataProcessingEO, true);

		return slaveCustomerEO;
	}

	private void copyCustomerAreaAssignment(BCcCustomerEO aMasterCustomerEO, BCcCustomerEO aSlaveCustomerEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		aSlaveCustomerEO.setKamDistrict(aMasterCustomerEO.getKamDistrict());
		aSlaveCustomerEO.setPreferredKamDistrict(aMasterCustomerEO.getPreferredKamDistrict());

		Map<BCcMarketMandantEO, BCcCustomerSalesAreaEO> customerSalesAreaMap = aSlaveCustomerEO.getCustomerSalesAreaCollection().stream()
				.collect(Collectors.toMap(BCcCustomerSalesAreaEO::getMarketMandant, e -> e));
		for (BCcCustomerSalesAreaEO sourceCustomerSalesAreaEO : aMasterCustomerEO.getCustomerSalesAreaCollection()) {

			BCcCustomerSalesAreaEO customerSalesAreaEO = customerSalesAreaMap.get(sourceCustomerSalesAreaEO.getMarketMandant());
			if (customerSalesAreaEO == null) {
				customerSalesAreaEO = new BCcCustomerSalesAreaEO();
				customerSalesAreaEO.setCustomer(aSlaveCustomerEO);
				customerSalesAreaEO.setMarketMandant(sourceCustomerSalesAreaEO.getMarketMandant());
			}

			customerSalesAreaEO.setSalesArea(sourceCustomerSalesAreaEO.getSalesArea());
			customerSalesAreaEO.setPreferredSalesArea(sourceCustomerSalesAreaEO.getPreferredSalesArea());

			if (customerSalesAreaEO.getCustomerSalesAreaId() == null) {
				customerDAO.insertCustomerSalesArea(customerSalesAreaEO);
			}

		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.IMPORT_CUSTOMER_SUBSIDIARY_GLOBAL_DATA)
	public String getImportCustomerSubsidiaryGlobalDataAsyncProcess(BCcDataId aDocumentId) {
		throw new NotImplementedException("Not yet implemented!");
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	/* HPTASK simon.kohout 09.02.2022 9:47 use it in test */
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

	private static final class BCcCustomerSubsidiaryImportRecordResult {

		private final BCiCustomerSubsidiaryImportErrorTO customerSubsidiaryImportErrorTO;
		private final boolean dataChanged;
		private final boolean repeatImport;

		private BCcCustomerSubsidiaryImportRecordResult(
				BCiCustomerSubsidiaryImportErrorTO aCustomerSubsidiaryImportErrorTO,
				boolean aDataChanged, boolean aRepeatImport) {
			customerSubsidiaryImportErrorTO = aCustomerSubsidiaryImportErrorTO;
			dataChanged = aDataChanged;
			repeatImport = aRepeatImport;
		}

		public BCiCustomerSubsidiaryImportErrorTO getCustomerSubsidiaryImportErrorTO() {
			return customerSubsidiaryImportErrorTO;
		}

		public boolean isDataChanged() {
			return dataChanged;
		}

		public boolean isRepeatImport() {
			return repeatImport;
		}
	}
}