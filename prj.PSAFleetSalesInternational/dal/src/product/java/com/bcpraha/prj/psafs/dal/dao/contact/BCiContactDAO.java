package com.bcpraha.prj.psafs.dal.dao.contact;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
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
	 * @param aMarketId Identifier of the mandant
	 * @param aContactTargetType Contact target type
	 * @return contact category list
	 */
	List<BCcContactCategoryEO> getContactCategoryList(BCcDataId aMarketId, BCnContactTargetType aContactTargetType);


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
	 * Resolves contact protocol list
	 *
	 * @param aContactId contact ID
	 * @return resolved contact protocol list
	 */
	List<BCiContactProtocolItemOTO> getContactProtocolList(BCcDataId aContactId);

	/**
	 * Gets the position of the task in the result set
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList list of available dealers or <code>null</code>
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aContactId Identifier of the contact
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter task data filter
	 * @return position of the contact in the result set
	 */
	BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCiMarketMandantCondition aMarketMandantCondition, List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered contacts and total count of available contacts.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList list of available dealers or <code>null</code>
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter Contact data filter
	 * @return "contact" data list
	 */
	List<BCiContactItemOTO> getContactItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available contacts.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList list of available dealers or <code>null</code>
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 * @param aDataFilter Contact data filter
	 * @return count of available contacts.
	 */
	Long getContactCount(
			BCiMarketMandantCondition aMarketMandantCondition, List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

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
