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

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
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
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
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
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentTOResolver;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentTOResolver.BCiUpdateDataDocumentCommand;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactProtocolItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCnContactParticipantType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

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
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiDocumentTOResolver documentTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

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
				contactSecurityCondition.getMarketMandantCondition(),
				contactSecurityCondition.getDealerIdList(),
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
					contactSecurityCondition.getMarketMandantCondition(),
					contactSecurityCondition.getDealerIdList(),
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
				contactSecurityCondition.getMarketMandantCondition(),
				contactSecurityCondition.getDealerIdList(),
				aDealerId,
				aCustomerId,
				contactSecurityCondition.getIsConfidential(),
				aDataFilter);
		Long contactCount = contactDAO.getContactCount(
				contactSecurityCondition.getMarketMandantCondition(),
				contactSecurityCondition.getDealerIdList(),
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

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MANDANT);

		modifyGridConfiguration(aGridConfiguration, null, excludedFieldSet, hiddenFieldNameSet);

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

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) filter -> {
					BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(
							sessionUser,
							false);
					return contactDAO.getContactItemList(
							contactSecurityCondition.getMarketMandantCondition(),
							contactSecurityCondition.getDealerIdList(),
							aDealerId,
							aCustomerId,
							contactSecurityCondition.getIsConfidential(),
							filter);
				});

		return exportDocId;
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

		String ownerInfo = null;
		BCnPermissionLevel customerOrDealerPersonCreationPermissionLevel;
		BCnPermissionLevel customerOrDealerPersonsModificationPermissionLevel;

		if (BCnContactTargetType.DEALER.equals(contactTargetType)) {
			BCcDealerEO dealerEO = contactEO.getDealer();
			if (dealerEO.getFinalSalesArea() != null) {
				BCcUserEO userEO = dealerTOResolver.findResponsibleZoneManagerUser(dealerEO);
				if (userEO == null) {
					ownerInfo = dealerEO.getFinalSalesArea().getSalesAreaName();
				}
				else {
					ownerInfo = dealerEO.getFinalSalesArea().getSalesAreaName() + ", " + BCsCommonUtils.resolveDisplayName(
							userEO.getFirstName(),
							userEO.getLastName());
				}
			}

			customerOrDealerPersonCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
			customerOrDealerPersonsModificationPermissionLevel = dealerSecurityResolver.resolveDealerPersonsModificationPermissionLevel(
					sessionUser,
					contactEO.getDealerId());
		}
		else if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
			ownerInfo = customerTOResolver.resolveOwnerInfo(contactEO.getCustomer(), true, false);

			customerOrDealerPersonCreationPermissionLevel = customerSecurityResolver.resolveCustomerPersonCreationPermissionLevel(
					sessionUser,
					contactEO.getCustomerId());
			customerOrDealerPersonsModificationPermissionLevel = customerSecurityResolver.resolveCustomerPersonsModificationPermissionLevel(
					sessionUser,
					contactEO.getCustomerId());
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
		BCnPermissionLevel marketFieldPermissionLevel = contactSecurityResolver.resolveContactMarketFieldPermissionLevel(
				sessionUser,
				aContactId);
		BCnPermissionLevel mandantFieldPermissionLevel = contactSecurityResolver.resolveContactMandantFieldPermissionLevel(
				sessionUser,
				aContactId);

		BCiContactDetailOTO contactDetailOTO = contactTOHelper.fillContactDetailOTO(
				new BCcgdContactDetailOTO(),
				contactEO,
				systemDAO.getChangeEntityUser(contactEO),
				ownerInfo,
				contactParticipantList,
				contactProtocolList,
				contactDocumentList,
				contactModificationPermissionLevel,
				plannedContactClosingPermissionLevel,
				contactDeletionPermissionLevel,
				customerViewingPermissionLevel,
				customerOrDealerPersonCreationPermissionLevel,
				customerOrDealerPersonsModificationPermissionLevel,
				contactPersonCreationPermissionLevel,
				isConfidentialShowingPermissionLevel,
				contactParticipantListViewingPermissionLevel,
				contactProtocolListViewingPermissionLevel,
				contactDocumentListViewingPermissionLevel,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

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
				null,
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
				aSearchPattern, true);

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

		if (dealerId == null && customerId == null) {
			throw new IllegalArgumentException("Both customer/dealer ids are null!");
		}

		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(sessionUser, true);

		/* Data loading */
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcUserEO responsibleUserEO = systemDAO.getUser(aNewContactITO.getResponsibleUserId(), LockMode.NONE);
		BCcContactCategoryEO contactCategoryEO = contactDAO.getContactCategory(aNewContactITO.getContactCategoryId());

		BCcMarketEO marketEO = null;
		BCcMandantEO mandantEO = null;

		BCcDealerEO dealerEO;
		if (dealerId == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
			validateMarketMandant(contactSecurityCondition.getMarketMandantCondition(), dealerEO.getMarketMandant());

			marketEO = dealerEO.getMarket();
			mandantEO = dealerEO.getMandant();
		}

		BCcCustomerEO customerEO;
		if (customerId == null) {
			customerEO = null;
		}
		else {
			customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
			validateMarket(contactSecurityCondition.getMarketMandantCondition(), customerEO.getMarket());

			marketEO = customerEO.getMarket();
			mandantEO = null;
		}

		boolean confidential = !BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup());
		if (confidential) {
			BCnUserRole responsibleUserRole = systemTOResolver.resolveUserRole(
					marketEO.getMarketId(),
					mandantEO != null ? mandantEO.getMandantId() : null,
					responsibleUserEO);

			if ((responsibleUserRole != null) && BCnUserRoleGroup.DEALER.equals(responsibleUserRole.getUserRoleGroup())) {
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
		validateContactResponsibleUser(marketEO, mandantEO, responsibleUserEO, confidential);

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
	@EntityLock(entityClass = BCcContactEO.class, idParamName = "aChangedContactITO.contactId")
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
		validateContactResponsibleUser(
				contactEO.getMarket(),
				dealerEO != null ? dealerEO.getMandant() : null,
				responsibleUserEO,
				aChangedContactITO.getIsConfidential());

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

		BCiContactModificationResultOTO contactModificationResultOTO = contactTOHelper.fillContactModificationResultOTO(
				new BCcgdContactModificationResultOTO(),
				newContactParticipantIdList,
				newContactProtocolIdList,
				newContactDocumentIdList);

		return contactModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CONTACT_SECURITY_ACTION.DELETE_CONTACT, paramName = CONTACT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcContactEO.class, idParamName = CONTACT_ID_PARAM_NAME)
	public void deleteContact(BCcDataId aContactId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.PESSIMISTIC_WRITE);

		contactDAO.deleteContact(contactEO);
		contactDAO.flush();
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
	@EntityLock(entityClass = BCcContactPersonEO.class, idParamName = "aChangedContactPersonITO.contactPersonId")
	public void modifyContactPerson(BCiChangedContactPersonITO aChangedContactPersonITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId contactPersonId = aChangedContactPersonITO.getContactPersonId();
		BCcContactPersonEO contactPersonEO = contactDAO.getContactPerson(contactPersonId, LockMode.PESSIMISTIC_WRITE);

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
			if (BCsObjectUtils.objectsEqual(aDealerEO.getMarket(), aContactCategoryEO.getMarket())) {
				return;
			}
		}

		if (aContactCategoryEO.isCustomerCategory() && (aCustomerEO != null)) {
			if (BCsObjectUtils.objectsEqual(aCustomerEO.getMarket(), aContactCategoryEO.getMarket())) {
				return;
			}
		}

		throw new BCxInvalidDataException("Invalid contact category [" + aContactCategoryEO.getContactCategoryName() + "]!");
	}

	/**
	 * Validates contact responsible user
	 *
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aResponsibleUserEO Responsible user
	 * @param aIsContactConfidential Indicates whether the contact is confidential or not
	 */
	private void validateContactResponsibleUser(
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcUserEO aResponsibleUserEO,
			boolean aIsContactConfidential) {

		if (aResponsibleUserEO == null) {
			throw new BCxInvalidDataException("Responsible user can't be empty for the contact!");
		}

		if (aIsContactConfidential) {
			boolean isDealerUser = isDealerUser(aResponsibleUserEO, aMarketEO, aMandantEO);
			if (isDealerUser) {
				String message = BCsLocalizator.getText(
						BCrgPSAFSBundle.CONTACT_FACADE_USERCANTBERESPONSIBLEFORCONTACT,
						BCsCommonUtils.resolveDisplayName(aResponsibleUserEO.getFirstName(), aResponsibleUserEO.getLastName()));
				throw BCsExceptionFactory.localizableException(message, null, BCnMessageType.WARNING);
			}
		}

	}

	private boolean isDealerUser(BCcUserEO aUserEO, BCcMarketEO aMarketEO, BCcMandantEO aMandantEO) {
		if (aMandantEO == null) {
			return false;
		}

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (BCsObjectUtils.objectsEqual(aMarketEO, userRoleEO.getMarket())
					&& userRoleEO.getMandant() != null
					&& BCsObjectUtils.objectsEqual(userRoleEO.getMandant(), aMandantEO)) {
				if (BCnUserRoleGroup.DEALER.equals(userRoleEO.getUserRoleDefinition().getUserRole().getUserRoleGroup())) {
					return true;
				}
			}
		}

		return false;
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
	public List<BCiKeyValueOTO<BCcDataId, String>> getContactCategoryList(
			BCnContactTargetType aContactTargetType,
			BCcDataId aDealerId,
			BCcDataId aCustomerId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcDataId marketId;
		if (aDealerId == null && aCustomerId == null) {
			marketId = sessionUser.getCurrentMarketId();
		}
		else {
			if (aCustomerId != null) {
				BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
				marketId = customerEO.getMarketId();
			}
			else {
				BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
				marketId = dealerEO.getMarketId();
			}
		}

		List<BCcContactCategoryEO> contactOriginList = contactDAO.getContactCategoryList(marketId, aContactTargetType);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = contactTOHelper.createLibraryItemList(contactOriginList);

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findResponsibleUsers(BCcDataId aDealerId, BCcDataId aCustomerId, String aSearchPattern) {

		if (aDealerId == null && aCustomerId == null) {
			throw new IllegalArgumentException("Both dealer/customer ids are null!");
		}

		BCcDataId marketId = null;
		BCcDataId mandantId = null;

		if (aDealerId != null) {
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Customer must be null!");
			}

			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
			BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
			marketId = dealerEO.getMarketId();
			mandantId = dealerEO.getMandantId();
		}

		if (aCustomerId != null) {

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			marketId = customerEO.getMarketId();
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				marketId,
				mandantId,
				null,
				null, null,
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
		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				contactSecurityCondition.getMarketMandantCondition(),
				true);

		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiContactSecurityCondition contactSecurityCondition = contactSecurityResolver.resolveContactSecurityCondition(
				getSessionUser(),
				false);

		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				contactSecurityCondition.getMarketMandantCondition(),
				null);

		return availableMandantList;
	}
}