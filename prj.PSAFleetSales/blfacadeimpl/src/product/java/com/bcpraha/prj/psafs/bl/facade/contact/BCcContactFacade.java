package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.contact.report.BCcContactReportDataResolver;
import com.bcpraha.prj.psafs.bl.facade.contact.report.BCiContactFrequencyPerCustomerReportService;
import com.bcpraha.prj.psafs.bl.facade.contact.report.BCiContactFrequencyReportService;
import com.bcpraha.prj.psafs.bl.facade.contact.report.BCiContactReportService;
import com.bcpraha.prj.psafs.bl.facade.contact.report.BCiCustomerContactReportService;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentTOResolver.BCiUpdateDataDocumentCommand;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactProtocolItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCnContactParticipantType;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcContactFacade}
 * </p>
 * <p>
 * Description: Contact facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 28.4.2013 21:16:32
 */
@Service
public class BCcContactFacade extends BCcCommonFacade implements BCiContactFacade {

	private static final String CONTACT_ID_PARAM_NAME = "aContactId";
	private static final String CONTACT_PERSON_ID_PARAM_NAME = "aContactPersonId";

	@Autowired
	private BCcContactTOHelper contactTOHelper;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiContactTOResolver contactTOResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiContactReportService contactReportService;

	@Autowired
	private BCiCustomerContactReportService customerContactReportService;

	@Autowired
	private BCiContactFrequencyReportService contactFrequencyReportService;

	@Autowired
	private BCiContactFrequencyPerCustomerReportService contactFrequencyPerCustomerReportService;

	@Autowired
	private BCcContactReportDataResolver contactReportDataResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCnPermissionLevel contactListViewingPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view contacts!");
		}

		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(sessionUser, false);

		BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = daoManager.getContactDAO().getContactPositionByFilter(
				sessionUser.getCurrentMandantId(),
				contactSecurityCondition.getDealerIds(),
				contactSecurityCondition.getIsDealerBroker(),
				contactSecurityCondition.getExcludedCustomerIds(),
				contactSecurityCondition.getCustomerDealerConditions(),
				aDealerId,
				aCustomerId,
				aContactId,
				contactSecurityCondition.getIsConfidential(),
				aDataFilter);

		return recordPositionByFilterOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiContactBrowseViewOTO getContactBrowseView(
			BCcDataId aContactId,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCnPermissionLevel contactListViewingPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view contacts!");
		}

		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(sessionUser, false);

		Integer page = null;

		if (aContactId != null) {
			BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = daoManager.getContactDAO().getContactPositionByFilter(
					sessionUser.getCurrentMandantId(),
					contactSecurityCondition.getDealerIds(),
					contactSecurityCondition.getIsDealerBroker(),
					contactSecurityCondition.getExcludedCustomerIds(),
					contactSecurityCondition.getCustomerDealerConditions(),
					aDealerId,
					aCustomerId,
					aContactId,
					contactSecurityCondition.getIsConfidential(),
					aDataFilter);

			if (recordPositionByFilterOTO.getIsRecordFound()) {
				@SuppressWarnings(value = "rawtypes")
				BCigdDataFilterITO dataFilterITO = (BCigdDataFilterITO) aDataFilter;

				dataFilterITO.setStartIndex((recordPositionByFilterOTO.getPage() - 1) * aDataFilter.getRecordCount());
				page = recordPositionByFilterOTO.getPage();
			}
		}

		List<BCiContactItemOTO> contactList = contactDAO.getContactItemList(
				sessionUser.getCurrentMandantId(),
				contactSecurityCondition.getDealerIds(),
				contactSecurityCondition.getIsDealerBroker(),
				contactSecurityCondition.getExcludedCustomerIds(),
				contactSecurityCondition.getCustomerDealerConditions(),
				aDealerId,
				aCustomerId,
				contactSecurityCondition.getIsConfidential(),
				aDataFilter);
		Long contactCount = contactDAO.getContactCount(
				sessionUser.getCurrentMandantId(),
				contactSecurityCondition.getDealerIds(),
				contactSecurityCondition.getIsDealerBroker(),
				contactSecurityCondition.getExcludedCustomerIds(),
				contactSecurityCondition.getCustomerDealerConditions(),
				aDealerId,
				aCustomerId,
				contactSecurityCondition.getIsConfidential(),
				aDataFilter);

		BCnPermissionLevel contactCreationPermissionLevel = contactSecurityResolver.resolveContactCreationPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		BCnPermissionLevel contactListExportPermissionLevel = contactSecurityResolver.resolveContactListExportPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		BCnPermissionLevel contactsModificationPermissionLevel = contactSecurityResolver.resolveContactsModificationPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);

		BCiContactBrowseViewOTO contactBrowseViewOTO = contactTOHelper.fillContactBrowseViewOTO(
				new BCcgdContactBrowseViewOTO(),
				contactList,
				contactCount,
				page,
				contactCreationPermissionLevel,
				contactsModificationPermissionLevel,
				contactListExportPermissionLevel);

		return contactBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyContactGridConfiguration(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCnContactGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration,
			String aResponsibleUserName) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel contactListViewingPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to view contacts!");
		}

		modifyContactFilter(aViewType, aGridConfiguration.getSimpleCriteria(), aResponsibleUserName);
		modifyContactFields(sessionUser, aViewType, aGridConfiguration);

		return aGridConfiguration;
	}

	private BCiAbstractFilterNode modifyContactFilter(
			BCnContactGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			String aResponsibleUserName) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		boolean addContactByUserField = true;
		boolean addStateCondition = false;

		switch (aViewType) {

		case CUSTOMER_CONTACT:
		case DEALER_CONTACT:
			addContactByUserField = false;
			break;
		case ALL:
			addStateCondition = true;
			break;
		case GREEN:
			BCcFilterBinaryCondition<BCnContactTrafficLight> tlGreenCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnContactTrafficLight.GREEN);
			logicalNode.getChildList().add(tlGreenCondition);
			break;
		case YELLOW:
			BCcFilterBinaryCondition<BCnContactTrafficLight> tlYellowCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnContactTrafficLight.YELLOW);
			logicalNode.getChildList().add(tlYellowCondition);
			break;
		case RED:
			BCcFilterBinaryCondition<BCnContactTrafficLight> tlRedCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnContactTrafficLight.RED);
			logicalNode.getChildList().add(tlRedCondition);
			break;
		default:
			break;
		}

		if (addContactByUserField) {
			BCcFilterBinaryCondition<String> responsibleCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.RESPONSIBLE_USER_NAME,
					BCnComparisonOperator.STARTS_WITH,
					StringUtils.isEmpty(aResponsibleUserName) ? getSessionUser().getUserDisplayName() : aResponsibleUserName);
			logicalNode.getChildList().add(responsibleCondition);
		}

		if (addStateCondition) {
			BCcFilterBinaryCondition<BCnContactTrafficLight> contactStateCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnContactTrafficLight.PLANNED);
			logicalNode.getChildList().add(contactStateCondition);
		}

		return aGridFilter;
	}

	private void modifyContactFields(
			BCiSessionUser aSessionUser,
			BCnContactGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCnPermissionLevel isConfidentialShowingPermissionLevel = contactSecurityResolver.resolveIsConfidentialShowingPermissionLevel(
				aSessionUser,
				null);

		Set<String> excludedFieldSet = new HashSet<>();
		if (!BCnPermissionLevel.ENABLED.equals(isConfidentialShowingPermissionLevel)) {
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.IS_CONFIDENTIAL);
		}

		if (BCnContactGridViewType.DEALER_CONTACT.equals(aViewType) || BCnContactGridViewType.CUSTOMER_CONTACT.equals(aViewType)) {
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TYPE);
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NUMBER);
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_ZIP);
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_CITY);
			excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME);

			if (BCnContactGridViewType.DEALER_CONTACT.equals(aViewType)) {
				excludedFieldSet.add(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_BY_USER_NAME);
			}
		}
		modifyGridConfiguration(aGridConfiguration, null, excludedFieldSet, null);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getContactBrowseExportAsyncProcess(
			final BCcDataId aDealerId,
			final BCcDataId aCustomerId,
			final BCiExportDataFilterITO<?> aFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel contactListViewingPermissionLevel = contactSecurityResolver.resolveContactListExportPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to export contacts!");
		}

		String pId = this.getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createContactBrowseExport(
				aDealerId,
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId getContactBrowseExport(BCcDataId aDealerId, BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel contactListViewingPermissionLevel = contactSecurityResolver.resolveContactListExportPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactListViewingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to export contacts!");
		}

		return createContactBrowseExport(aDealerId, aCustomerId, aFilter, null);
	}

	/**
	 * @param aDealerId Identifier of the dealer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createContactBrowseExport(
			final BCcDataId aDealerId,
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiContactDAO contactDAO = getDaoManager().getContactDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> {
					BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(
							sessionUser,
							false);
					return contactDAO.getContactItemList(
							mandantId,
							contactSecurityCondition.getDealerIds(),
							contactSecurityCondition.getIsDealerBroker(),
							contactSecurityCondition.getExcludedCustomerIds(),
							contactSecurityCondition.getCustomerDealerConditions(),
							aDealerId,
							aCustomerId,
							contactSecurityCondition.getIsConfidential(),
							filter);
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.VIEW_CONTACT_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findContactOverviewUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRole userRole = sessionUser.getCurrentUserRole();

		BCcDataId[] dealerIds;
		BCnUserRole[] userRoles;
		if (userRole.isDealerUserRole()) {
			dealerIds = sessionUser.getCurrentMainAndSubsidiaryDealerIds();
			userRoles = new BCnUserRole[] {
					BCnUserRole.SALES_MANAGER, BCnUserRole.SALESMAN
			};
		}
		else {
			dealerIds = null;
			userRoles = new BCnUserRole[] {
					BCnUserRole.SUPERVISOR, BCnUserRole.MANAGEMENT, BCnUserRole.BACK_OFFICE, BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
					BCnUserRole.KEY_ACCOUNT_MANAGER
			};
			if (BCnMandant.PEUGEOT.equals(sessionUser.getCurrentMandant())) {
				userRoles = ArrayUtils.addAll(
						userRoles,
						BCnUserRole.B2B_SMALL_FLEET, BCnUserRole.B2B_SMALL_FLEET);
			}
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				sessionUser.getCurrentMandantId(),
				dealerIds,
				userRoles,
				true,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.VIEW_CONTACT_OVERVIEW)
	public BCiContactOverviewOTO getUserContactOverview(BCcDataId aResponsibleUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcDataId responsibleUserId = aResponsibleUserId == null ? sessionUser.getUserId() : aResponsibleUserId;

		BCnPermissionLevel contactOverviewForOtherUsersPermissionLevel = contactSecurityResolver.resolveContactOverviewForOtherUsersPermissionLevel(
				sessionUser);
		if (!BCsObjectUtils.objectsEqual(responsibleUserId, sessionUser.getUserId())
				&& !BCnPermissionLevel.ENABLED.equals(contactOverviewForOtherUsersPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to see contacts of another user!");
		}

		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(sessionUser, false);

		Map<BCnContactTrafficLight, Integer> contactOverviewMap = contactDAO.getContactOverviewMap(
				sessionUser.getCurrentMandantId(),
				contactSecurityCondition.getDealerIds(),
				contactSecurityCondition.getIsDealerBroker(),
				contactSecurityCondition.getExcludedCustomerIds(),
				contactSecurityCondition.getCustomerDealerConditions(),
				responsibleUserId,
				contactSecurityCondition.getIsConfidential());

		int totalContactCount = 0;

		Integer contactCount = contactOverviewMap.get(BCnContactTrafficLight.GREEN);
		totalContactCount = totalContactCount + (contactCount == null ? 0 : contactCount);
		BCiContactOverviewItemOTO greenContactOverviewItemOTO = contactTOHelper.fillContactOverviewItemOTO(
				new BCcgdContactOverviewItemOTO(),
				BCnContactTrafficLight.GREEN,
				contactCount,
				BCnContactGridViewType.GREEN);

		contactCount = contactOverviewMap.get(BCnContactTrafficLight.YELLOW);
		totalContactCount = totalContactCount + (contactCount == null ? 0 : contactCount);
		BCiContactOverviewItemOTO yellowContactOverviewItemOTO = contactTOHelper.fillContactOverviewItemOTO(
				new BCcgdContactOverviewItemOTO(),
				BCnContactTrafficLight.YELLOW,
				contactCount,
				BCnContactGridViewType.YELLOW);

		contactCount = contactOverviewMap.get(BCnContactTrafficLight.RED);
		totalContactCount = totalContactCount + (contactCount == null ? 0 : contactCount);
		BCiContactOverviewItemOTO redContactOverviewItemOTO = contactTOHelper.fillContactOverviewItemOTO(
				new BCcgdContactOverviewItemOTO(),
				BCnContactTrafficLight.RED,
				contactCount,
				BCnContactGridViewType.RED);

		BCiContactOverviewItemOTO totalContactOverviewItemOTO = contactTOHelper.fillContactOverviewItemOTO(
				new BCcgdContactOverviewItemOTO(),
				null,
				totalContactCount,
				BCnContactGridViewType.ALL);

		BCigdContactOverviewOTO contactOverviewOTO = contactTOHelper.fillContactOverviewOTO(
				new BCcgdContactOverviewOTO(),
				totalContactOverviewItemOTO,
				greenContactOverviewItemOTO,
				yellowContactOverviewItemOTO,
				redContactOverviewItemOTO,
				contactOverviewForOtherUsersPermissionLevel);

		return contactOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.VIEW_CONTACT, paramName = CONTACT_ID_PARAM_NAME)
	public BCiContactDetailOTO getContactDetail(BCcDataId aContactId, boolean aResolveOtherMandantCustomerLink) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.NONE);
		BCnContactTargetType contactTargetType = contactEO.getContactTargetType();

		BCcUserEO salesAreaResponsibleKamUserEO;
		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO;

		BCnPermissionLevel customerOrDealerPersonCreationPermissionLevel;
		BCnPermissionLevel customerOrDealerPersonsModificationPermissionLevel;

		if (BCnContactTargetType.DEALER.equals(contactTargetType)) {
			salesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(contactEO.getDealer());
			customerOrDealerPersonCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerOrDealerPersonsModificationPermissionLevel = dealerSecurityResolver.resolveDealerPersonsModificationPermissionLevel(
					sessionUser,
					contactEO.getDealerId());

			otherMandantCustomerLinksOTO = null;
		}
		else if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
			salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(contactEO.getCustomer());
			customerOrDealerPersonCreationPermissionLevel = customerSecurityResolver.resolveCustomerPersonCreationPermissionLevel(
					sessionUser,
					contactEO.getCustomerId());
			customerOrDealerPersonsModificationPermissionLevel = customerSecurityResolver.resolveCustomerPersonsModificationPermissionLevel(
					sessionUser,
					contactEO.getCustomerId());

			if (aResolveOtherMandantCustomerLink) {
				otherMandantCustomerLinksOTO = customerTOResolver.getOtherMandantCustomerLinks(sessionUser, contactEO.getCustomerId());
			}
			else {
				otherMandantCustomerLinksOTO = null;
			}
		}
		else {
			throw new IllegalArgumentException("Unknown contact target type [" + contactTargetType + "]!");
		}

		List<BCiContactParticipantOTO> contactParticipantList = resolveContactParticipantList(contactEO);
		List<BCiContactProtocolItemOTO> contactProtocolList = resolveContactProtocolList(contactEO);
		List<BCiDataDocumentItemOTO> contactDocumentList = resolveContactDocumentList(contactEO);

		BCnPermissionLevel contactModificationPermissionLevel = contactSecurityResolver.resolveContactModificationPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel plannedContactClosingPermissionLevel = contactSecurityResolver.resolvePlannedContactClosingPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel contactDeletionPermissionLevel = contactSecurityResolver.resolveContactDeletionPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel contactReportGenerationPermissionLevel = contactSecurityResolver.resolveContactReportGenerationPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel contactOtherMandantLinkingPermissionLevel = contactSecurityResolver.resolveContactOtherMandantLinkingPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel contactPersonCreationPermissionLevel = contactSecurityResolver.resolveContactPersonCreationPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel isConfidentialShowingPermissionLevel = contactSecurityResolver.resolveIsConfidentialShowingPermissionLevel(
				sessionUser,
				aContactId);

		BCnPermissionLevel contactParticipantListViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel contactProtocolListViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel contactDocumentListViewingPermissionLevel = BCnPermissionLevel.ENABLED;

		BCnPermissionLevel customerViewingPermissionLevel;
		if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
			customerViewingPermissionLevel = customerSecurityResolver.resolveCustomerViewingPermissionLevel(
					sessionUser,
					contactEO.getCustomerId());
		}
		else {
			customerViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		if (!BCnPermissionLevel.ENABLED.equals(customerOrDealerPersonsModificationPermissionLevel)) {
			customerOrDealerPersonsModificationPermissionLevel = contactSecurityResolver.resolveContactPersonsModificationPermissionLevel(
					sessionUser,
					aContactId);
		}

		BCiContactDetailOTO contactDetailOTO = contactTOHelper.fillContactDetailOTO(
				new BCcgdContactDetailOTO(),
				contactEO,
				systemDAO.getChangeEntityUser(contactEO),
				salesAreaResponsibleKamUserEO,
				contactParticipantList,
				contactProtocolList,
				contactDocumentList,
				otherMandantCustomerLinksOTO,
				contactModificationPermissionLevel,
				plannedContactClosingPermissionLevel,
				contactDeletionPermissionLevel,
				contactReportGenerationPermissionLevel,
				contactOtherMandantLinkingPermissionLevel,
				customerViewingPermissionLevel,
				customerOrDealerPersonCreationPermissionLevel,
				customerOrDealerPersonsModificationPermissionLevel,
				contactPersonCreationPermissionLevel,
				isConfidentialShowingPermissionLevel,
				contactParticipantListViewingPermissionLevel,
				contactProtocolListViewingPermissionLevel,
				contactDocumentListViewingPermissionLevel);

		return contactDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiNewContactForModificationOTO getNewContactForModification(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCnContactState aContactState,
			Date aContactStartDate,
			Date aContactEndDate) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnPermissionLevel contactCreationPermissionLevel = contactSecurityResolver.resolveContactCreationPermissionLevel(
				sessionUser,
				aDealerId,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new contact!");
		}

		/* Data loading */
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcDealerEO dealerEO;
		if (aDealerId == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}

		BCcCustomerEO customerEO;
		if (aCustomerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		}

		validateContactTargetType(dealerEO, customerEO, true);

		BCnContactType contactType = BCnContactType.PERSONALLY;
		BCnContactState contactState;
		Date contactStartDate;
		Date contactEndDate;

		BCnPermissionLevel contactStateModificationPermissionLevel;

		if (aContactState == null) {
			contactState = null;
			contactStateModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			contactState = aContactState;
			contactStateModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}

		if (aContactStartDate != null) {
			if (contactState == null) {
				Date today = BCsDateTimeUtils.resolveEndOfDay(
						BCsDateTimeUtils.createCurrentDate(),
						sessionUser.getCurrentTimeZone(),
						sessionUser.getCurrentLocale());
				if (aContactStartDate.after(today)) {
					contactState = BCnContactState.PLANNED;
				}
				else {
					contactState = BCnContactState.CLOSED;
				}
			}
			contactStartDate = aContactStartDate;
			contactEndDate = aContactEndDate;

			validateContactDates(sessionUser, contactStartDate, contactEndDate, contactState);
		}
		else {
			if (contactState == null) {
				contactState = BCnContactState.CLOSED;
			}
			contactStartDate = null;
			contactEndDate = null;
		}

		BCiNewContactForModificationOTO newContactForModificationOTO = contactTOHelper.fillNewContactForModificationOTO(
				new BCcgdNewContactForModificationOTO(),
				dealerEO,
				customerEO,
				currentUserEO,
				contactType,
				contactState,
				contactStartDate,
				contactEndDate,
				contactStateModificationPermissionLevel);

		return newContactForModificationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiNewContactForModificationOTO getNewPlannedContactForModification(BCcDataId aContactId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.NONE);
		if (!BCnContactState.CLOSED.equals(contactEO.getContactState())) {
			throw new IllegalArgumentException("The required status of the contact [" + aContactId + "] is [CLOSED]!");
		}

		BCnPermissionLevel contactCreationPermissionLevel = contactSecurityResolver.resolveContactCreationPermissionLevel(
				sessionUser,
				contactEO.getDealerId(),
				contactEO.getCustomerId());
		if (!BCnPermissionLevel.ENABLED.equals(contactCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new contact!");
		}

		BCiNewContactForModificationOTO newContactForModificationOTO = contactTOHelper.fillNewContactForModificationOTO(
				new BCcgdNewContactForModificationOTO(),
				contactEO);

		return newContactForModificationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findContactDealers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				true);
		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerKeyValueOTO> findContactCustomers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiCustomerKeyValueOTO> customerList = customerTOResolver.findCustomers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				null,
				null,
				null,
				null,
				aSearchPattern,
				true);

		return customerList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createContact(BCiNewContactITO aNewContactITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRole userRole = sessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcDataId dealerId = aNewContactITO.getDealerId();
		BCcDataId customerId = aNewContactITO.getCustomerId();

		BCnPermissionLevel contactCreationPermissionLevel = contactSecurityResolver.resolveContactCreationPermissionLevel(
				sessionUser,
				dealerId,
				customerId);
		if (!BCnPermissionLevel.ENABLED.equals(contactCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create a new contact!");
		}

		/* Data loading */
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcUserEO responsibleUserEO = systemDAO.getUser(aNewContactITO.getResponsibleUserId(), LockMode.NONE);
		BCcContactCategoryEO contactCategoryEO = contactDAO.getContactCategory(aNewContactITO.getContactCategoryId());

		BCcDealerEO dealerEO;
		if (dealerId == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
		}

		BCcCustomerEO customerEO;
		if (customerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
		}

		boolean confidential = !userRole.isDealerUserRole();
		if (confidential) {
			BCnUserRole responsibleUserRole = systemTOResolver.resolveUserRole(sessionUser.getCurrentMandantId(), responsibleUserEO);

			if ((responsibleUserRole != null) && responsibleUserRole.isDealerUserRole()) {
				confidential = false;
			}
		}

		validateContactTargetType(dealerEO, customerEO, false);
		validateContactDates(
				sessionUser,
				aNewContactITO.getContactStartDate(),
				aNewContactITO.getContactEndDate(),
				aNewContactITO.getContactState());
		validateContactCategory(contactCategoryEO, dealerEO, customerEO);
		validateContactResponsibleUser(sessionUser, responsibleUserEO, confidential);

		/* New contact */
		BCcContactEO newContactEO = new BCcContactEO();
		newContactEO.setDealer(dealerEO);
		newContactEO.setCustomer(customerEO);
		newContactEO.setContactType(aNewContactITO.getContactType());
		newContactEO.setContactState(aNewContactITO.getContactState());
		newContactEO.setContactCategory(contactCategoryEO);
		newContactEO.setContactStartDate(aNewContactITO.getContactStartDate());
		newContactEO.setContactEndDate(aNewContactITO.getContactEndDate());
		newContactEO.setResponsibleUser(responsibleUserEO);
		newContactEO.setContactCreatedBy(currentUserEO);
		newContactEO.setContactCreatedAt(BCsDateTimeUtils.createCurrentDate());
		newContactEO.setConfidential(confidential);

		newContactEO = contactDAO.insertContact(newContactEO);

		return newContactEO.getContactId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.MODIFY_CONTACT, paramName = "aChangedContactITO.contactId")
	public BCiContactModificationResultOTO modifyContact(BCiChangedContactITO aChangedContactITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId contactId = aChangedContactITO.getContactId();

		/* Data loading */
		BCcContactEO contactEO = contactDAO.getContact(contactId, LockMode.PESSIMISTIC_WRITE);

		BCcContactCategoryEO contactCategoryEO = contactDAO.getContactCategory(aChangedContactITO.getContactCategoryId());
		BCcUserEO responsibleUserEO = systemDAO.getUser(aChangedContactITO.getResponsibleUserId(), LockMode.NONE);

		BCcDealerEO dealerEO = contactEO.getDealer();
		BCcCustomerEO customerEO = contactEO.getCustomer();

		BCnPermissionLevel isConfidentialShowingPermissionLevel = contactSecurityResolver.resolveIsConfidentialShowingPermissionLevel(
				sessionUser,
				contactId);

		validateContactTargetType(dealerEO, customerEO, false);
		validateContactDates(
				sessionUser,
				aChangedContactITO.getContactStartDate(),
				aChangedContactITO.getContactEndDate(),
				aChangedContactITO.getContactState());
		validateContactCategory(contactCategoryEO, dealerEO, customerEO);
		validateIsConfidential(aChangedContactITO.getIsConfidential(), isConfidentialShowingPermissionLevel);
		validateContactResponsibleUser(sessionUser, responsibleUserEO, aChangedContactITO.getIsConfidential());

		/* Update of the contact */
		contactEO.setForceDirty(true);
		contactEO.setContactType(aChangedContactITO.getContactType());
		contactEO.setContactState(aChangedContactITO.getContactState());
		contactEO.setContactCategory(contactCategoryEO);
		contactEO.setContactStartDate(aChangedContactITO.getContactStartDate());
		contactEO.setContactEndDate(aChangedContactITO.getContactEndDate());
		contactEO.setResponsibleUser(responsibleUserEO);
		contactEO.setConfidential(aChangedContactITO.getIsConfidential());
		contactEO.setChangeTimestamp(aChangedContactITO.getChangeTimestamp());

		contactDAO.updateContact(contactEO);

		List<BCiContactParticipantITO> contactParticipantList = aChangedContactITO.getContactParticipantList();
		List<BCcDataId> newContactParticipantIdList = updateContactParticipants(contactEO, contactParticipantList);

		List<BCiContactProtocolItemITO> contactProtocolList = aChangedContactITO.getContactProtocolList();
		List<BCcDataId> newContactProtocolIdList = updateContactProtocols(contactEO, contactProtocolList);

		List<BCiDataDocumentItemITO> contactDocumentList = aChangedContactITO.getContactDocumentList();
		List<BCcDataId> newContactDocumentIdList = updateContactDocuments(contactEO, contactDocumentList);

		BCnPermissionLevel copyAndLinkContactDataWithOtherMandantPermissionLevel;
		if (newContactParticipantIdList.isEmpty() && newContactProtocolIdList.isEmpty() && newContactDocumentIdList.isEmpty()) {
			copyAndLinkContactDataWithOtherMandantPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			copyAndLinkContactDataWithOtherMandantPermissionLevel = contactSecurityResolver.resolveContactDataOtherMandantCopyingAndLinkingPermissionLevel(
					sessionUser,
					contactId);
		}

		BCiContactModificationResultOTO contactModificationResultOTO = contactTOHelper.fillContactModificationResultOTO(
				new BCcgdContactModificationResultOTO(),
				newContactParticipantIdList,
				newContactProtocolIdList,
				newContactDocumentIdList,
				copyAndLinkContactDataWithOtherMandantPermissionLevel);

		return contactModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.DELETE_CONTACT, paramName = CONTACT_ID_PARAM_NAME)
	public void deleteContact(BCcDataId aContactId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.PESSIMISTIC_WRITE);

		contactDAO.deleteContact(contactEO);
		contactDAO.flush();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.LINK_CONTACT_WITH_OTHER_MANDANT, paramName = CONTACT_ID_PARAM_NAME)
	public BCiContactCopyingAndLinkingResultOTO copyAndLinkContactWithOtherMandant(BCcDataId aContactId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = contactEO.getCustomer();

		if (customerEO == null) {
			throw new IllegalStateException("The contact [" + aContactId + "] is not connected with any customer!");
		}

		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(customerEO.getCustomerId());
		if (linkedCustomerList.isEmpty()) {
			throw new BCxDataNotFoundException("No linked customer has been found for the customer [" + customerEO.getCustomerId() + "]!");
		}

		BCcContactCategoryEO contactCategoryEO = contactEO.getContactCategory();

		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCnMandant currentMandant = customerEO.getMandant().getMandant();

		BCcContactEO peugeotContactEO = BCnMandant.PEUGEOT.equals(currentMandant) ? contactEO : null;
		BCcContactEO citroenContactEO = BCnMandant.CITROEN.equals(currentMandant) ? contactEO : null;
		BCcContactEO dsContactEO = BCnMandant.DS.equals(currentMandant) ? contactEO : null;

		for (BCcCustomerEO linkedCustomerEO : linkedCustomerList) {

			BCnMandant linkedMandant = linkedCustomerEO.getMandant().getMandant();

			BCcContactCategoryEO linkedContactCategoryEO = contactDAO.findLinkedContactCategory(
					contactCategoryEO.getContactCategoryId(),
					linkedMandant);
			if (linkedContactCategoryEO == null) {
				throw new BCxDataNotFoundException("No contact category for the other mandant has been found for the contact category ["
						+ contactCategoryEO.getContactCategoryName() + "]!");
			}

			/* New contact */
			BCcContactEO newContactEO = new BCcContactEO();
			newContactEO.setDealer(null);
			newContactEO.setCustomer(linkedCustomerEO);
			newContactEO.setContactType(contactEO.getContactType());
			newContactEO.setContactState(contactEO.getContactState());
			newContactEO.setContactCategory(linkedContactCategoryEO);
			newContactEO.setContactStartDate(contactEO.getContactStartDate());
			newContactEO.setContactEndDate(contactEO.getContactEndDate());
			newContactEO.setResponsibleUser(contactEO.getResponsibleUser());
			newContactEO.setContactCreatedBy(currentUserEO);
			newContactEO.setContactCreatedAt(BCsDateTimeUtils.createCurrentDate());
			newContactEO.setConfidential(contactEO.isConfidential());

			newContactEO = contactDAO.insertContact(newContactEO);

			/* Copy contact persons */
			Collection<BCcContactParticipantEO> contactParticipantCollection = contactEO.getContactParticipantCollection();
			for (BCcContactParticipantEO contactParticipantEO : contactParticipantCollection) {
				copyContactParticipant(contactParticipantEO, newContactEO);
			}

			/* Copy contact protocols */
			Collection<BCcContactProtocolEO> contactProtocolCollection = contactEO.getContactProtocolCollection();
			for (BCcContactProtocolEO contactProtocolEO : contactProtocolCollection) {
				copyContactProtocol(contactProtocolEO, newContactEO, null);
			}

			/* Copy contact documents */
			Collection<BCcContactDocumentEO> contactDocumentCollection = contactEO.getContactDocumentCollection();
			for (BCcContactDocumentEO contactDocumentEO : contactDocumentCollection) {
				copyContactDocument(contactDocumentEO, newContactEO, null);
			}

			if (BCnMandant.PEUGEOT.equals(linkedMandant)) {
				peugeotContactEO = newContactEO;
			}
			else if (BCnMandant.CITROEN.equals(linkedMandant)) {
				citroenContactEO = newContactEO;
			}
			else if (BCnMandant.DS.equals(linkedMandant)) {
				dsContactEO = newContactEO;
			}
			else {
				throw new IllegalArgumentException("Unknown mandant [" + linkedMandant + "]!");
			}
		}

		/* Link all contacts */

		if ((peugeotContactEO == null) || (citroenContactEO == null)) {
			throw new IllegalStateException("The peugeot and citroen contacts are required!");
		}

		BCcContactMandantGroupEO contactMandantGroupEO = new BCcContactMandantGroupEO();
		contactMandantGroupEO.setPeugeotContact(peugeotContactEO);
		contactMandantGroupEO.setCitroenContact(citroenContactEO);
		contactMandantGroupEO.setDsContact(dsContactEO);

		contactDAO.insertContactMandantGroup(contactMandantGroupEO);

		BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> otherMandantContactLinksOTO = contactTOResolver.getOtherMandantContactLinks(
				sessionUser,
				aContactId);

		BCiContactCopyingAndLinkingResultOTO contactCopyingAndLinkingResultOTO = contactTOHelper.fillContactCopyingAndLinkingResultOTO(
				new BCcgdContactCopyingAndLinkingResultOTO(),
				otherMandantContactLinksOTO);

		return contactCopyingAndLinkingResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.COPY_AND_LINK_CONTACT_DATA_WITH_OTHER_MANDANT, paramName = CONTACT_ID_PARAM_NAME)
	public BCiContactDataCopyingAndLinkingResultOTO copyAndLinkContactDataWithOtherMandant(
			BCcDataId aContactId,
			List<BCcDataId> aContactParticipantList,
			List<BCcDataId> aContactProtocolList,
			List<BCcDataId> aContactDocumentList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.PESSIMISTIC_WRITE);
		List<BCcContactEO> linkedContactList = contactDAO.getLinkedContactList(aContactId);

		if (linkedContactList.isEmpty()) {
			throw new BCxDataNotFoundException("The linked contacts were not found!");
		}

		for (BCcContactEO linkedContactEO : linkedContactList) {

			for (BCcDataId contactParticipantId : aContactParticipantList) {
				BCcContactParticipantEO contactParticipantEO = contactDAO.getContactParticipant(contactParticipantId, LockMode.PESSIMISTIC_WRITE);

				validateContactDependentEntity(contactParticipantEO.getContact(), contactEO);
				copyContactParticipant(contactParticipantEO, linkedContactEO);
			}

			if (!aContactProtocolList.isEmpty()) {
				int lastSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(linkedContactEO.getContactProtocolCollection());
				for (BCcDataId contactProtocolId : aContactProtocolList) {
					BCcContactProtocolEO contactProtocolEO = contactDAO.getContactProtocol(contactProtocolId, LockMode.PESSIMISTIC_WRITE);

					validateContactDependentEntity(contactProtocolEO.getContact(), contactEO);
					copyContactProtocol(contactProtocolEO, linkedContactEO, ++lastSortOrder);
				}
			}

			if (!aContactDocumentList.isEmpty()) {
				int lastSortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(linkedContactEO.getContactDocumentCollection());
				for (BCcDataId contactDocumentId : aContactDocumentList) {
					BCcContactDocumentEO contactDocumentEO = contactDAO.getContactDocument(contactDocumentId, LockMode.PESSIMISTIC_WRITE);

					validateContactDependentEntity(contactDocumentEO.getContact(), contactEO);
					copyContactDocument(contactDocumentEO, linkedContactEO, ++lastSortOrder);
				}
			}
		}

		BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> otherMandantContactLinksOTO = contactTOResolver.getOtherMandantContactLinks(
				sessionUser,
				aContactId);

		BCiContactDataCopyingAndLinkingResultOTO contactDataCopyingAndLinkingResultOTO = contactTOHelper.fillContactDataCopyingAndLinkingResultOTO(
				new BCcgdContactDataCopyingAndLinkingResultOTO(),
				otherMandantContactLinksOTO);

		return contactDataCopyingAndLinkingResultOTO;
	}

	private void validateContactDependentEntity(BCcContactEO aContactEO, BCcContactEO aExpectedContactEO) {
		if (!BCsObjectUtils.objectsEqual(aContactEO, aExpectedContactEO, false)) {
			throw new BCxInvalidDataException("Invalid contact");
		}
	}

	private void copyContactParticipant(BCcContactParticipantEO aContactParticipantEO, BCcContactEO aContactEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPersonEO customerPersonEO = aContactParticipantEO.getCustomerPerson();
		BCcContactPersonEO contactPersonEO = aContactParticipantEO.getContactPerson();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		BCcCustomerPersonEO linkedCustomerPersonEO;
		if (customerPersonEO != null) {
			linkedCustomerPersonEO = customerDAO.findCustomerPerson(
					customerEO.getCustomerId(),
					customerPersonEO.getFirstName(),
					customerPersonEO.getLastName());
		}
		else {
			linkedCustomerPersonEO = null;
		}

		if ((linkedCustomerPersonEO != null) || (contactPersonEO != null)) {
			BCcContactParticipantEO newContactParticipantEO = new BCcContactParticipantEO();
			newContactParticipantEO.setContact(aContactEO);
			newContactParticipantEO.setCustomerPerson(linkedCustomerPersonEO);
			newContactParticipantEO.setDealerPerson(null);
			newContactParticipantEO.setContactPerson(contactPersonEO);

			contactDAO.insertContactParticipant(newContactParticipantEO);
		}
	}

	private void copyContactProtocol(BCcContactProtocolEO aContactProtocolEO, BCcContactEO aContactEO, Integer aSortOrder) {
		BCiContactDAO contactDAO = getDaoManager().getContactDAO();

		BCcContactProtocolEO newContactProtocolEO = new BCcContactProtocolEO();
		newContactProtocolEO.setContact(aContactEO);
		newContactProtocolEO.setKeyword(aContactProtocolEO.getKeyword());
		newContactProtocolEO.setDescription(aContactProtocolEO.getDescription());
		newContactProtocolEO.setDecision(aContactProtocolEO.getDecision());
		newContactProtocolEO.setResponsibility(aContactProtocolEO.getResponsibility());
		newContactProtocolEO.setDeadline(aContactProtocolEO.getDeadline());
		newContactProtocolEO.setSortOrder(aSortOrder == null ? aContactProtocolEO.getSortOrder() : aSortOrder);

		contactDAO.insertContactProtocol(newContactProtocolEO);
	}

	private void copyContactDocument(BCcContactDocumentEO aContactDocumentEO, BCcContactEO aContactEO, Integer aSortOrder) {

		BCiContactDAO contactDAO = getDaoManager().getContactDAO();

		BCcContactDocumentEO newContactDocumentEO = new BCcContactDocumentEO();
		newContactDocumentEO.setContact(aContactEO);
		newContactDocumentEO.setKeyword(aContactDocumentEO.getKeyword());
		newContactDocumentEO.setDescription(aContactDocumentEO.getDescription());
		newContactDocumentEO.setDocument(aContactDocumentEO.getDocument());
		newContactDocumentEO.setSortOrder(aSortOrder == null ? aContactDocumentEO.getSortOrder() : aSortOrder);

		contactDAO.insertContactDocument(newContactDocumentEO);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_REPORT, paramName = CONTACT_ID_PARAM_NAME)
	public String getContactReportAsyncProcess(final BCcDataId aContactId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createContactReport(
				aContactId,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_REPORT, paramName = CONTACT_ID_PARAM_NAME)
	public BCcDataId getContactReport(BCcDataId aContactId) {
		return createContactReport(aContactId, null);
	}

	/**
	 * Create contact reports
	 *
	 * @param aContactId Identifier of the contact
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createContactReport(final BCcDataId aContactId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				contactReportService,
				aProcessTask,
				() -> contactReportDataResolver.getContactReportData(getSessionUser(), aContactId));

		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findContactReportUsers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> userList = contactTOResolver.findContactReportUsers(sessionUser, aSearchPattern);

		return userList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CUSTOMER_CONTACT_LIST_REPORT)
	public BCcDataId getCustomerContactListReport(BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO) {
		return createCustomerContactListReport(getSessionUser(), aCustomerContactReportFilterITO, null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CUSTOMER_CONTACT_LIST_REPORT)
	public String getCustomerContactListReportAsyncProcess(final BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerContactListReport(
				getSessionUser(),
				aCustomerContactReportFilterITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerContactListReport(
			final BCiSessionUser aSessionUser,
			final BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				customerContactReportService,
				aProcessTask,
				() -> contactTOResolver.resolveCustomerContactListReportData(aSessionUser, aCustomerContactReportFilterITO));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_FREQUENCY_REPORT)
	public BCcDataId getContactFrequencyReport(BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO) {
		return createContactFrequencyReport(getSessionUser(), aContactFrequencyReportFilterITO, null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_FREQUENCY_REPORT)
	public String getContactFrequencyReportAsyncProcess(final BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createContactFrequencyReport(
				getSessionUser(),
				aContactFrequencyReportFilterITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createContactFrequencyReport(
			final BCiSessionUser aSessionUser,
			final BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				contactFrequencyReportService,
				aProcessTask,
				() -> contactTOResolver.resolveContactFrequencyReportData(aSessionUser, aContactFrequencyReportFilterITO));

		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT)
	public BCcDataId getContactFrequencyPerCustomerReport(
			BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO) {
		return createContactFrequencyPerCustomerReport(getSessionUser(), aContactFrequencyPerCustomerReportFilterITO, null);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT)
	public String getContactFrequencyPerCustomerReportAsyncProcess(
			final BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createContactFrequencyPerCustomerReport(
				getSessionUser(),
				aContactFrequencyPerCustomerReportFilterITO,
				aProcessTask));
		return pId;
	}

	private BCcDataId createContactFrequencyPerCustomerReport(
			final BCiSessionUser aSessionUser,
			final BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				contactFrequencyPerCustomerReportService,
				aProcessTask,
				() -> contactTOResolver.resolveContactFrequencyPerCustomerReportData(
						aSessionUser,
						aContactFrequencyPerCustomerReportFilterITO));

		return docId;
	}

	/* Contact person */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.VIEW_CONTACT_PERSON, paramName = CONTACT_PERSON_ID_PARAM_NAME)
	public BCiContactPersonDetailOTO getContactPersonDetail(BCcDataId aContactPersonId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactPersonEO contactPersonEO = contactDAO.getContactPerson(aContactPersonId, LockMode.NONE);

		BCnPermissionLevel contactPersonModificationPermissionLevel = contactSecurityResolver.resolveContactPersonModificationPermissionLevel(
				sessionUser,
				aContactPersonId);

		BCigdContactPersonDetailOTO contactPersonDetailOTO = contactTOHelper.fillContactPersonDetailOTO(
				new BCcgdContactPersonDetailOTO(),
				contactPersonEO,
				contactPersonModificationPermissionLevel);

		return contactPersonDetailOTO;
	}

	/* Contact person */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.CREATE_CONTACT_PERSON, paramName = CONTACT_ID_PARAM_NAME)
	public BCiContactPersonDetailOTO getContactPersonDetailForNewContactPerson(BCcDataId aContactId) {
		return this.contactTOHelper.fillContactPersonDetailOTOForNewContactPerson(new BCcgdContactPersonDetailOTO());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.CREATE_CONTACT_PERSON, paramName = "aNewContactPersonITO.contactId")
	public BCcDataId createContactPerson(BCiNewContactPersonITO aNewContactPersonITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalutationEO salutationEO;
		BCcDataId salutationId = aNewContactPersonITO.getSalutationId();
		if (salutationId == null) {
			salutationEO = null;
		}
		else {
			salutationEO = systemDAO.getSalutation(salutationId);
		}

		BCcContactPersonEO newContactPersonEO = new BCcContactPersonEO();

		newContactPersonEO.setSalutation(salutationEO);
		newContactPersonEO.setFirstName(aNewContactPersonITO.getFirstName());
		newContactPersonEO.setLastName(aNewContactPersonITO.getLastName());
		newContactPersonEO.setEmail(aNewContactPersonITO.getEmail());
		newContactPersonEO.setPhone(aNewContactPersonITO.getPhone());

		newContactPersonEO = contactDAO.insertContactPerson(newContactPersonEO);
		return newContactPersonEO.getContactPersonId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.MODIFY_CONTACT_PERSON, paramName = "aChangedContactPersonITO.contactPersonId")
	public void modifyContactPerson(BCiChangedContactPersonITO aChangedContactPersonITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId contactPersonId = aChangedContactPersonITO.getContactPersonId();
		BCcContactPersonEO contactPersonEO = contactDAO.getContactPerson(contactPersonId, LockMode.NONE);

		BCcSalutationEO salutationEO;
		BCcDataId salutationId = aChangedContactPersonITO.getSalutationId();
		if (salutationId == null) {
			salutationEO = null;
		}
		else {
			salutationEO = systemDAO.getSalutation(salutationId);
		}

		contactPersonEO.setSalutation(salutationEO);
		contactPersonEO.setFirstName(aChangedContactPersonITO.getFirstName());
		contactPersonEO.setLastName(aChangedContactPersonITO.getLastName());
		contactPersonEO.setEmail(aChangedContactPersonITO.getEmail());
		contactPersonEO.setPhone(aChangedContactPersonITO.getPhone());
		contactPersonEO.setChangeTimestamp(aChangedContactPersonITO.getChangeTimestamp());
	}

	/**
	 * Resolves the list of the contact participants
	 *
	 * @param aContactEO Contact data
	 * @return the list of the contact participants
	 */
	private List<BCiContactParticipantOTO> resolveContactParticipantList(BCcContactEO aContactEO) {

		BCcDealerEO dealerEO = aContactEO.getDealer();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		Collection<BCcContactParticipantEO> contactParticipantCollection = aContactEO.getContactParticipantCollection();

		List<BCcContactPersonEO> contactPersonList = new ArrayList<>(contactParticipantCollection.size());
		Set<BCcDealerPersonEO> dealerPersonSet = new HashSet<>(contactParticipantCollection.size());
		Set<BCcCustomerPersonEO> customerPersonSet = new HashSet<>(contactParticipantCollection.size());

		for (BCcContactParticipantEO contactParticipantEO : contactParticipantCollection) {
			if (contactParticipantEO.getDealerPerson() != null) {
				dealerPersonSet.add(contactParticipantEO.getDealerPerson());
			}
			if (contactParticipantEO.getCustomerPerson() != null) {
				customerPersonSet.add(contactParticipantEO.getCustomerPerson());
			}
			if (contactParticipantEO.getContactPerson() != null) {
				contactPersonList.add(contactParticipantEO.getContactPerson());
			}
		}

		List<BCiContactParticipantOTO> contactParticipationList = new ArrayList<>(contactParticipantCollection.size());

		if (dealerEO != null) {
			Collection<BCcDealerPersonEO> dealerPersonCollection = dealerEO.getDealerPersonCollection();

			for (BCcDealerPersonEO dealerPersonEO : dealerPersonCollection) {
				boolean participating = dealerPersonSet.contains(dealerPersonEO);

				if (participating || dealerPersonEO.isActive()) {
					BCiContactParticipantOTO contactParticipantOTO = contactTOHelper.fillContactParticipantOTO(
							new BCcgdContactParticipantOTO(),
							dealerPersonEO,
							participating);
					contactParticipationList.add(contactParticipantOTO);
				}
			}
		}

		if (customerEO != null) {
			Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();

			for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
				boolean participating = customerPersonSet.contains(customerPersonEO);

				if (participating || customerPersonEO.isActive()) {
					BCiContactParticipantOTO contactParticipantOTO = contactTOHelper.fillContactParticipantOTO(
							new BCcgdContactParticipantOTO(),
							customerPersonEO,
							participating);
					contactParticipationList.add(contactParticipantOTO);
				}
			}
		}

		for (BCcContactPersonEO contactPersonEO : contactPersonList) {
			BCiContactParticipantOTO contactParticipantOTO = contactTOHelper.fillContactParticipantOTO(
					new BCcgdContactParticipantOTO(),
					contactPersonEO);
			contactParticipationList.add(contactParticipantOTO);
		}

		return contactParticipationList;
	}

	/**
	 * Resolves the list of contact protocols
	 *
	 * @param aContactEO Contact data
	 * @return the list of contact protocols
	 */
	private List<BCiContactProtocolItemOTO> resolveContactProtocolList(BCcContactEO aContactEO) {

		Collection<BCcContactProtocolEO> contactProtocolCollection = aContactEO.getContactProtocolCollection();

		List<BCiContactProtocolItemOTO> contactProtocolList = new ArrayList<>(contactProtocolCollection.size());
		for (BCcContactProtocolEO contactProtocolEO : contactProtocolCollection) {
			BCiContactProtocolItemOTO contactProtocolItemOTO = contactTOHelper.fillContactProtocolItemOTO(
					new BCcgdContactProtocolItemOTO(),
					contactProtocolEO);
			contactProtocolList.add(contactProtocolItemOTO);
		}

		return contactProtocolList;
	}

	/**
	 * Resolves the list of contact documents
	 *
	 * @param aContactEO Contact data
	 * @return the list of contact documents
	 */
	private List<BCiDataDocumentItemOTO> resolveContactDocumentList(BCcContactEO aContactEO) {

		Collection<BCcContactDocumentEO> contactDocumentCollection = aContactEO.getContactDocumentCollection();

		List<BCiDataDocumentItemOTO> contactDocumentList = contactTOHelper.createDataDocumentItemList(contactDocumentCollection);

		return contactDocumentList;
	}

	/**
	 * Updates contact participants
	 *
	 * @param aContactEO Contact EO
	 * @param aContactParticipantList List of contact participants
	 */
	private List<BCcDataId> updateContactParticipants(BCcContactEO aContactEO, List<BCiContactParticipantITO> aContactParticipantList) {
		if (aContactParticipantList == null) {
			return Collections.emptyList();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcDealerEO dealerEO = aContactEO.getDealer();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		Map<BCcDataId, BCnContactParticipantType> contactParticipantMap = new HashMap<>();
		for (BCiContactParticipantITO contactParticipantITO : aContactParticipantList) {
			contactParticipantMap.put(contactParticipantITO.getContactPersonId(), contactParticipantITO.getContactParticipantType());
		}

		Collection<BCcContactParticipantEO> contactParticipantCollection = aContactEO.getContactParticipantCollection();

		List<BCcContactParticipantEO> contactParticipantList = new ArrayList<>(contactParticipantCollection);
		for (BCcContactParticipantEO contactParticipantEO : contactParticipantList) {
			BCcDataId dealerPersonId = contactParticipantEO.getDealerPersonId();
			BCcDataId customerPersonId = contactParticipantEO.getCustomerPersonId();
			BCcDataId contactPersonId = contactParticipantEO.getContactPersonId();

			BCcDataId contactParticipantId = dealerPersonId != null ? dealerPersonId : customerPersonId != null ? customerPersonId
					: contactPersonId;

			if (contactParticipantMap.remove(contactParticipantId) == null) {
				BCcContactPersonEO contactPersonEO = contactParticipantEO.getContactPerson();

				contactDAO.deleteContactParticipant(contactParticipantEO);
				if (contactPersonEO != null) {
					boolean contactPersonReferenced = contactDAO.resolveIsContactPersonReferenced(contactPersonId);
					if (!contactPersonReferenced) {
						contactDAO.deleteContactPerson(contactPersonEO);
					}
				}
			}
		}

		List<BCcDataId> newContactParticipantList = new ArrayList<>();

		for (Entry<BCcDataId, BCnContactParticipantType> contactParticipant : contactParticipantMap.entrySet()) {
			BCcDataId contactParticipantId = contactParticipant.getKey();
			BCnContactParticipantType contactParticipantType = contactParticipant.getValue();

			BCcDealerPersonEO dealerPersonEO;
			BCcCustomerPersonEO customerPersonEO;
			BCcContactPersonEO contactPersonEO;

			if (BCnContactParticipantType.DEALER_PERSON.equals(contactParticipantType)) {
				dealerPersonEO = dealerDAO.getDealerPerson(contactParticipantId, LockMode.NONE);
				customerPersonEO = null;
				contactPersonEO = null;

				if (!BCsObjectUtils.objectsEqual(dealerEO, dealerPersonEO.getDealer())) {
					throw new BCxInvalidDataException("Invalid dealer context for the dealer person [" + contactParticipantId + "]!");
				}
			}
			else if (BCnContactParticipantType.CUSTOMER_PERSON.equals(contactParticipantType)) {
				dealerPersonEO = null;
				customerPersonEO = customerDAO.getCustomerPerson(contactParticipantId, LockMode.NONE);
				contactPersonEO = null;

				if (!BCsObjectUtils.objectsEqual(customerEO, customerPersonEO.getCustomer())) {
					throw new BCxInvalidDataException("Invalid customer context for the customer person [" + contactParticipantId + "]!");
				}
			}
			else if (BCnContactParticipantType.CONTACT_PERSON.equals(contactParticipantType)) {
				dealerPersonEO = null;
				customerPersonEO = null;
				contactPersonEO = contactDAO.getContactPerson(contactParticipantId, LockMode.NONE);
			}
			else {
				throw new IllegalArgumentException("Unknown contact participant type [" + contactParticipantType + "]!");
			}

			BCcContactParticipantEO newContactParticipantEO = new BCcContactParticipantEO();
			newContactParticipantEO.setContact(aContactEO);
			newContactParticipantEO.setDealerPerson(dealerPersonEO);
			newContactParticipantEO.setCustomerPerson(customerPersonEO);
			newContactParticipantEO.setContactPerson(contactPersonEO);

			newContactParticipantEO = contactDAO.insertContactParticipant(newContactParticipantEO);
			newContactParticipantList.add(newContactParticipantEO.getContactParticipantId());
		}
		return newContactParticipantList;

	}

	/**
	 * Updates the contact protocol
	 *
	 * @param aContactEO Contact EO
	 * @param aContactProtocolList List containing the contact protocols
	 */
	private List<BCcDataId> updateContactProtocols(BCcContactEO aContactEO, List<BCiContactProtocolItemITO> aContactProtocolList) {
		if (aContactProtocolList == null) {
			return Collections.emptyList();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		Collection<BCcContactProtocolEO> contactProtocolCollection = aContactEO.getContactProtocolCollection();
		int lastSortOrder = 0;
		Map<BCcDataId, BCcContactProtocolEO> contactProtocolMap = new HashMap<>();
		for (BCcContactProtocolEO contactProtocolEO : contactProtocolCollection) {
			contactProtocolMap.put(contactProtocolEO.getContactProtocolId(), contactProtocolEO);
			Integer sortOrder = contactProtocolEO.getSortOrder();
			if (sortOrder > lastSortOrder) {
				lastSortOrder = sortOrder;
			}
		}
		contactProtocolCollection.clear();

		List<BCcDataId> newContactProtocolsList = new ArrayList<>();

		/* Insert or update contact protocols */
		for (BCiContactProtocolItemITO contactProtocolItemITO : aContactProtocolList) {
			BCcDataId contactProtocolId = contactProtocolItemITO.getContactProtocolId();
			lastSortOrder++;

			BCcContactProtocolEO contactProtocolEO;
			if (contactProtocolId == null) {
				contactProtocolEO = new BCcContactProtocolEO();
				contactProtocolEO.setContact(aContactEO);
			}
			else {
				contactProtocolEO = contactProtocolMap.remove(contactProtocolId);
				if (contactProtocolEO == null) {
					throw new BCxDataNotFoundException("The contact protocol [" + contactProtocolId + "] was not found!");
				}
			}
			contactProtocolEO.setKeyword(contactProtocolItemITO.getKeyword());
			contactProtocolEO.setDescription(contactProtocolItemITO.getDescription());
			contactProtocolEO.setDecision(contactProtocolItemITO.getDecision());
			contactProtocolEO.setResponsibility(contactProtocolItemITO.getResponsibility());
			contactProtocolEO.setDeadline(contactProtocolItemITO.getDeadline());
			contactProtocolEO.setSortOrder(lastSortOrder);

			if (contactProtocolId == null) {
				contactProtocolEO = contactDAO.insertContactProtocol(contactProtocolEO);
				newContactProtocolsList.add(contactProtocolEO.getContactProtocolId());
			}
			else {
				contactProtocolCollection.add(contactProtocolEO);
			}
		}

		/* Delete unused contact protocols */
		for (BCcContactProtocolEO contactProtocolEO : contactProtocolMap.values()) {
			contactDAO.deleteContactProtocol(contactProtocolEO);
		}

		return newContactProtocolsList;
	}

	/**
	 * Updates the contact document
	 *
	 * @param aContactEO Contact EO
	 * @param aContactDocumentList List containing the contact documents
	 */
	private List<BCcDataId> updateContactDocuments(BCcContactEO aContactEO, List<BCiDataDocumentItemITO> aContactDocumentList) {

		BCiDaoManager daoManager = getDaoManager();
		final BCiContactDAO contactDAO = daoManager.getContactDAO();
		final List<BCcDataId> newDocumentList = new ArrayList<>();

		documentTOResolver.updateDataDocuments(
				aContactEO,
				aContactDocumentList,
				new BCiUpdateDataDocumentCommand<BCcContactEO, BCcContactDocumentEO>() {

					@Override
					public Collection<BCcContactDocumentEO> getDataDocumentCollection(BCcContactEO aDataEO) {
						return aDataEO.getContactDocumentCollection();
					}

					@Override
					public BCcContactDocumentEO createDataDocumentEO(BCcContactEO aDataEO) {
						BCcContactDocumentEO contactDocumentEO = new BCcContactDocumentEO();
						contactDocumentEO.setContact(aDataEO);

						return contactDocumentEO;
					}

					@Override
					public void fillDataDocumentEO(
							BCcContactDocumentEO aDataDocumentEO,
							BCcDocumentEO aDocumentEO,
							BCiDataDocumentItemITO aDataDocumentItemITO,
							Integer aSortOrder) {

						aDataDocumentEO.setKeyword(aDataDocumentItemITO.getKeyword());
						aDataDocumentEO.setDescription(aDataDocumentItemITO.getDescription());
						aDataDocumentEO.setDocument(aDocumentEO);
						aDataDocumentEO.setSortOrder(aSortOrder);
					}

					@Override
					public BCcContactDocumentEO insertDataDocumentEO(BCcContactDocumentEO aDataDocumentEO) {
						BCcContactDocumentEO newDocumentEO = contactDAO.insertContactDocument(aDataDocumentEO);
						newDocumentList.add(newDocumentEO.getDataDocumentId());

						return newDocumentEO;
					}

					@Override
					public void deleteDataDocumentEO(BCcContactDocumentEO aDataDocumentEO) {
						contactDAO.deleteContactDocument(aDataDocumentEO);
					}

				}, false);

		return newDocumentList;
	}

	/**
	 * Validates contact target type
	 *
	 * @param aDealerEO Dealer EO
	 * @param aCustomerEO Customer EO
	 * @param aNoTargetAllowed Indicates whether both dealer and customer can be <code>null</code>
	 */
	private void validateContactTargetType(BCcDealerEO aDealerEO, BCcCustomerEO aCustomerEO, boolean aNoTargetAllowed) {
		if ((aDealerEO != null) && (aCustomerEO == null)) {
			return;
		}
		if ((aDealerEO == null) && (aCustomerEO != null)) {
			return;
		}
		if ((aDealerEO == null) && aNoTargetAllowed) {
			return;
		}
		throw new BCxInvalidDataException("Invalid contact target type! The contact has to be connected to a dealer or to a customer!");
	}

	/**
	 * Validates contact dates
	 *
	 * @param aSessionUser Session user
	 * @param aContactStartDate Contact start date
	 * @param aContactEndDate Contact end date
	 * @param aContactState Contact state
	 */
	private void validateContactDates(
			BCiSessionUser aSessionUser,
			Date aContactStartDate,
			Date aContactEndDate,
			BCnContactState aContactState) {
		if (aContactStartDate == null) {
			throw new BCxInvalidDataException("The contact start date is missing!");
		}

		Date startDate = BCsDateTimeUtils.resolveStartOfDay(
				aContactStartDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		if (aContactEndDate != null) {
			Date endDate = BCsDateTimeUtils.resolveStartOfDay(
					aContactEndDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			if (!startDate.equals(endDate)) {
				throw new BCxInvalidDataException("The contact start date and the contact end date have to be defined for the same day!");
			}
		}

		if (BCnContactState.CLOSED.equals(aContactState)) {
			Date currentDate = BCsDateTimeUtils.resolveEndOfDay(
					BCsDateTimeUtils.createCurrentDate(),
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			if (startDate.after(currentDate)) {
				throw new BCxInvalidDataException("The closed contact can not start in the future [" + aContactStartDate + "]!");
			}
		}
	}

	/**
	 * Validates contact category
	 *
	 * @param aContactCategoryEO Contact category
	 * @param aDealerEO Dealer EO
	 * @param aCustomerEO Customer EO
	 */
	private void validateContactCategory(BCcContactCategoryEO aContactCategoryEO, BCcDealerEO aDealerEO, BCcCustomerEO aCustomerEO) {
		if (aContactCategoryEO.isDealerCategory() && (aDealerEO != null)) {
			if (BCsObjectUtils.objectsEqual(aDealerEO.getMandant(), aContactCategoryEO.getMandant())) {
				return;
			}
		}

		if (aContactCategoryEO.isCustomerCategory() && (aCustomerEO != null)) {
			if (BCsObjectUtils.objectsEqual(aCustomerEO.getMandant(), aContactCategoryEO.getMandant())) {
				return;
			}
		}

		throw new BCxInvalidDataException("Invalid contact category [" + aContactCategoryEO.getContactCategoryName() + "]!");
	}

	/**
	 * Validates contact responsible user
	 *
	 * @param aSessionUser Session user
	 * @param aResponsibleUserEO Responsible user
	 * @param aIsContactConfidential Indicates whether the contact is confidential or not
	 */
	private void validateContactResponsibleUser(BCiSessionUser aSessionUser, BCcUserEO aResponsibleUserEO, boolean aIsContactConfidential) {
		if (aResponsibleUserEO == null) {
			throw new BCxInvalidDataException("Responsible user can't be empty for the contact!");
		}

		boolean validContactResponsibleUser = contactSecurityResolver.resolveIsValidContactResponsibleUser(
				aSessionUser,
				aResponsibleUserEO.getUserId(),
				aIsContactConfidential);
		if (!validContactResponsibleUser) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.CONTACT_FACADE_USERCANTBERESPONSIBLEFORCONTACT,
					BCsCommonUtils.resolveDisplayName(aResponsibleUserEO.getFirstName(), aResponsibleUserEO.getLastName()));
			throw BCsExceptionFactory.localizableException(message, null, BCnMessageType.WARNING);
		}
	}

	/**
	 * Validates "is confidential" flag
	 *
	 * @param aNewIsConfidential The "is confidential" flag
	 * @param aIsConfidentialShowingPermissionLevel the permission level
	 */
	private void validateIsConfidential(Boolean aNewIsConfidential, BCnPermissionLevel aIsConfidentialShowingPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aIsConfidentialShowingPermissionLevel)) {
			return;
		}

		if (Boolean.TRUE.equals(aNewIsConfidential)) {
			throw new BCxInvalidDataException("The confidential flag can't be set to [TRUE]!");
		}
	}

	/* Supportive methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getContactCategoryList(BCnContactTargetType aContactTargetType) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		List<BCcContactCategoryEO> contactOriginList = contactDAO.getContactCategoryList(sessionUser.getCurrentMandantId(), aContactTargetType);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = contactTOHelper.createLibraryItemList(contactOriginList);

		return keyValueList;
	}

}