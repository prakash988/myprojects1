package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;

/**
 * <p>
 * Title: {@link BCiContactDetailOTO}
 * </p>
 * <p>
 * Description: Contact detail OTO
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
 * @date 2.5.2013 8:38:05
 */
@PlTO
public interface BCiContactDetailOTO extends BCiContactInfoOTO, BCiVersionable {

	/**
	 * Gets list of all possible contact participants
	 *
	 * @return list of all possible contact participants
	 */
	@Valid
	List<BCiContactParticipantOTO> getContactParticipantList();

	/**
	 * Gets list of contact protocols
	 *
	 * @return the list of contact protocols
	 */
	@Valid
	List<BCiContactProtocolItemOTO> getContactProtocolList();

	/**
	 * Gets list of contact documents
	 *
	 * @return the list of contact documents
	 */
	@Valid
	List<BCiDataDocumentItemOTO> getContactDocumentList();

	/**
	 * @return link to the customer data of the other mandant or <code>null</code> if the contact is
	 * 		connected to a dealer
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks();


	/* Action permissions */

	/**
	 * Indicates whether contact can be modified or not
	 *
	 * @return permission level for the contact modification
	 */
	BCnPermissionLevel getContactModificationPermissionLevel();

	/**
	 * Indicates whether planned contact can be closed or not
	 *
	 * @return permission level for the planned contact closing
	 */
	BCnPermissionLevel getPlannedContactClosingPermissionLevel();

	/**
	 * Indicates whether contact can be deleted or not
	 *
	 * @return permission level for the contact deletion
	 */
	BCnPermissionLevel getContactDeletionPermissionLevel();

	/**
	 * Indicates whether the contact report can be generated or not
	 *
	 * @return permission level for the contact report generation
	 */
	BCnPermissionLevel getContactReportGenerationPermissionLevel();

	/**
	 * Indicates whether "contact" can be linked to other mandant data or not
	 *
	 * @return permission level for the "contact" linking
	 */
	BCnPermissionLevel getContactOtherMandantLinkingPermissionLevel();

	/**
	 * Indicates whether the customer detail can be opened or not
	 *
	 * @return permission level for the opening customer detail
	 */
	BCnPermissionLevel getCustomerVieiwingPermissionLevel();

	/**
	 * Indicates whether a new "contact person" (dealer or customer person) can be created or not
	 *
	 * @return permission level for the "dealer or customer person" creation
	 */
	BCnPermissionLevel getCustomerOrDealerPersonCreationPermissionLevel();

	/**
	 * Indicates whether the customer or dealer persons can be modified or not
	 *
	 * @return permission level
	 */
	BCnPermissionLevel getCustomerOrDealerPersonsModificationPermissionLevel();

	/**
	 * Indicates whether a new "contact person" can be created or not
	 *
	 * @return permission level for the "contact person" creation
	 */
	BCnPermissionLevel getContactPersonCreationPermissionLevel();

	/**
	 * Indicates whether the "IsConfidential" field will be visible or not
	 *
	 * @return permission level for showing of the "IsConfidential" field
	 */
	BCnPermissionLevel getIsConfidentialShowingPermissionLevel();

	/**
	 * @return permission level for accessing contact participant list
	 */
	BCnPermissionLevel getViewContactParticipantListPermissionLevel();

	/**
	 * @return permission level for accessing contact protocol list
	 */
	BCnPermissionLevel getViewContactProtocolListPermissionLevel();

	/**
	 * @return permission level for accessing contact document list
	 */
	BCnPermissionLevel getViewContactDocumentListPermissionLevel();

}
