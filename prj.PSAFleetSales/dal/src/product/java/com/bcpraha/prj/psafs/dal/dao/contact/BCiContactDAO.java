package com.bcpraha.prj.psafs.dal.dao.contact;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyPerCustomerReportQuarterDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyReportMonthDataOTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;

/**
 * <p>
 * Title: {@link BCiContactDAO}
 * </p>
 * <p>
 * Description: Contact DAO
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
 * @date 10.2.2013 14:43:21
 */
public interface BCiContactDAO extends BCiCommonDAO {

	/* Library data */

	/**
	 * Gets contact category
	 *
	 * @param aContactCategoryId Identifier of the contact category
	 * @return contact category
	 */
	BCcContactCategoryEO getContactCategory(BCcDataId aContactCategoryId);

	/**
	 * Gets contact category list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aContactTargetType Contact target type
	 * @return contact category list
	 */
	List<BCcContactCategoryEO> getContactCategoryList(BCcDataId aMandantId, BCnContactTargetType aContactTargetType);

	/**
	 * Finds the contact category of the other mandant
	 *
	 * @param aContactCategoryId Identifier of the contact category
	 * @param aMandant the mandant
	 * @return found linked contact category of the other mandant or <code>null</code>
	 */
	BCcContactCategoryEO findLinkedContactCategory(BCcDataId aContactCategoryId, BCnMandant aMandant);

	/* Contact */

	/**
	 * Gets contact
	 *
	 * @param aContactId Identifier of the contact
	 * @param aLockMode Lock mode
	 * @return contact
	 */
	BCcContactEO getContact(BCcDataId aContactId, LockMode aLockMode);

	/**
	 * Inserts new contact
	 *
	 * @param aContactEO Contact EO
	 * @return reloaded contact
	 */
	BCcContactEO insertContact(BCcContactEO aContactEO);

	/**
	 * Updates existing contact
	 *
	 * @param aContactEO Contact EO
	 */
	void updateContact(BCcContactEO aContactEO);

	/**
	 * Deletes existing contact
	 *
	 * @param aContactEO Contact EO
	 */
	void deleteContact(BCcContactEO aContactEO);

	/**
	 * Gets the list of contacts of the other mandants
	 *
	 * @param aContactId Identifier of the contact
	 * @return the list of linked contacts or empty list
	 */
	List<BCcContactEO> getLinkedContactList(BCcDataId aContactId);

	/**
	 * Gets contact participant
	 *
	 * @param aContactParticipantId Identifier of the contact participant
	 * @param aLockMode Lock mode
	 * @return contact person
	 */
	BCcContactParticipantEO getContactParticipant(BCcDataId aContactParticipantId, LockMode aLockMode);

	/**
	 * Inserts new contact participant
	 *
	 * @param aContactParticipantEO Contact participant EO
	 * @return reloaded contact participant
	 */
	BCcContactParticipantEO insertContactParticipant(BCcContactParticipantEO aContactParticipantEO);

	/**
	 * Deletes existing contact participant
	 *
	 * @param aContactParticipantEO Contact participant EO
	 */
	void deleteContactParticipant(BCcContactParticipantEO aContactParticipantEO);

	/**
	 * Gets contact protocol
	 *
	 * @param aContactProtocolId Identifier of the contact protocol
	 * @param aLockMode Lock mode
	 * @return contact person
	 */
	BCcContactProtocolEO getContactProtocol(BCcDataId aContactProtocolId, LockMode aLockMode);

	/**
	 * Inserts new contact protocol
	 *
	 * @param aContactProtocolEO Contact protocol EO
	 * @return reloaded contact protocol
	 */
	BCcContactProtocolEO insertContactProtocol(BCcContactProtocolEO aContactProtocolEO);

	/**
	 * Deletes existing contact protocol
	 *
	 * @param aContactProtocolEO Contact protocol EO
	 */
	void deleteContactProtocol(BCcContactProtocolEO aContactProtocolEO);

	/**
	 * Gets contact document
	 *
	 * @param aContactDocumentId Identifier of the contact document
	 * @param aLockMode Lock mode
	 * @return contact person
	 */
	BCcContactDocumentEO getContactDocument(BCcDataId aContactDocumentId, LockMode aLockMode);

	/**
	 * Inserts new contact document
	 *
	 * @param aContactDocumentEO Contact document EO
	 * @return reloaded contact document
	 */
	BCcContactDocumentEO insertContactDocument(BCcContactDocumentEO aContactDocumentEO);

	/**
	 * Deletes existing contact document
	 *
	 * @param aContactDocumentEO Contact document EO
	 */
	void deleteContactDocument(BCcContactDocumentEO aContactDocumentEO);

	/**
	 * Gets list of contacts
	 *
	 * @param aMandantId mandant ID [mandatory]
	 * @param aContactState contact state; <code>null</code> to ignore the condition
	 * @param aResponsibleUserIds responsible user IDs; <code>null</code> to ignore the condition
	 * @param aContactTargetType contact target type; <code>null</code> to ignore the condition
	 * @param aContactTypes contact types to be allowed; <code>null</code> to ignore the condition
	 * @param aCustomerClassificationId customer classification ID - only valid when
	 * 		<code>aContactTargetType == BCnContactTargetType.CUSTOMER</code>; <code>null</code> to
	 * 		ignore the condition
	 * @param aIsDirectCustomerCare whether the associated customer has direct care - only valid when
	 * 		<code>aContactTargetType == BCnContactTargetType.CUSTOMER</code>; <code>null</code> to
	 * 		ignore the condition
	 * @param aContactStartDateFrom date from; <code>null</code> to ignore the condition
	 * @param aContactEndDateTo date to; <code>null</code> to ignore the condition
	 * @return list of contacts
	 */
	List<BCcContactEO> getContactList(
			BCcDataId aMandantId,
			BCnContactState aContactState,
			BCcDataId[] aResponsibleUserIds,
			BCnContactTargetType aContactTargetType,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo);

	/**
	 * Resolves contact protocol list
	 *
	 * @param aContactId contact ID
	 * @return resolved contact protocol list
	 */
	List<BCiContactProtocolItemOTO> getContactProtocolList(BCcDataId aContactId);

	/**
	 * Gets the position of the task in the result set
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of available dealers or <code>null</code>
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aContactId Identifier of the contact
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter task data filter
	 * @return position of the contact in the result set
	 */
	BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered contacts and total count of available contacts.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of available dealers or <code>null</code>
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers or <code>null</code>
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter Contact data filter
	 * @return "contact" data list
	 */
	List<BCiContactItemOTO> getContactItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available contacts.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of available dealers or <code>null</code>
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers or <code>null</code>
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter Contact data filter
	 * @return count of available contacts.
	 */
	Long getContactCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets map containing number of contacts for each traffic light
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of available dealers or <code>null</code>
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers or <code>null</code>
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aResponsibleUserId name of the responsible user
	 * @param aIsConfidential Filter for the "is confidential" field
	 * @return map containing number of contacts for each traffic light
	 */
	Map<BCnContactTrafficLight, Integer> getContactOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aResponsibleUserId,
			Boolean aIsConfidential);

	/**
	 * Returns a list containing data adequate to used filters.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aResponsibleUserIds Array of user identifiers (the users who are responsible for the
	 * 		contact)
	 * @param aContactTargetType Contact target type
	 * @param aContactTypes List of contact types
	 * @param aCustomerClassificationId The identifier of the customer classification
	 * @param aIsDirectCustomerCare Indicates whether the connected customer has the "direct" customer
	 * 		care
	 * @param aContactStartDateFrom The date from
	 * @param aContactEndDateTo The date to
	 * @return the list of selected items
	 */
	List<BCiContactFrequencyReportMonthDataOTO> getContactFrequencyReportDataList(
			BCcDataId aMandantId,
			BCcDataId[] aResponsibleUserIds,
			BCnContactTargetType aContactTargetType,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo);

	/**
	 * Returns a list containing data adequate to used filters.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aResponsibleUserIds Array of user identifiers (the users who are responsible for the
	 * 		contact)
	 * @param aContactTypes List of contact types
	 * @param aCustomerClassificationId The identifier of the customer classification
	 * @param aIsDirectCustomerCare Indicates whether the connected customer has the "direct" customer
	 * 		care
	 * @param aContactStartDateFrom date from
	 * @param aContactEndDateTo date to
	 * @return the list of selected items
	 */
	List<BCiContactFrequencyPerCustomerReportQuarterDataOTO> getContactFrequencyPerCustomerReportDataList(
			BCcDataId aMandantId,
			BCcDataId[] aResponsibleUserIds,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo);

	/**
	 * Resolves list of contact mandant groups for all contacts of given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return list of contact mandant groups
	 */
	List<BCcContactMandantGroupEO> getContactMandantGroupList(BCcDataId aCustomerId);

	/**
	 * Finds the contact mandant group
	 *
	 * @param aContactId Identifier of the contact
	 * @return found contact mandant group or <code>null</code>
	 */
	BCcContactMandantGroupEO findContactMandantGroup(BCcDataId aContactId);

	/**
	 * Inserts contact mandant group
	 *
	 * @param aContactMandantGroupEO Contact mandant group
	 * @return reloaded contact mandant group
	 */
	BCcContactMandantGroupEO insertContactMandantGroup(BCcContactMandantGroupEO aContactMandantGroupEO);

	/**
	 * Deletes the contact mandant group
	 *
	 * @param aContactMandantGroupEO Contact mandant group
	 */
	void deleteContactMandantGroup(BCcContactMandantGroupEO aContactMandantGroupEO);

	/* Contact person */

	/**
	 * Gets contact person
	 *
	 * @param aContactPersonId Identifier of the contact person
	 * @param aLockMode Lock mode
	 * @return contact person
	 */
	BCcContactPersonEO getContactPerson(BCcDataId aContactPersonId, LockMode aLockMode);

	/**
	 * Inserts contact person
	 *
	 * @param aContactPersonEO Contact person
	 * @return reloaded contact person
	 */
	BCcContactPersonEO insertContactPerson(BCcContactPersonEO aContactPersonEO);

	/**
	 * Deletes the contact person
	 *
	 * @param aContactPersonEO Contact person EO
	 */
	void deleteContactPerson(BCcContactPersonEO aContactPersonEO);

	/**
	 * Resolves whether the contact person is referenced or not
	 *
	 * @param aContactPersonId Identifier of the contact person
	 * @return <code>true</code> if the contact person is referenced or not
	 */
	boolean resolveIsContactPersonReferenced(BCcDataId aContactPersonId);
}
