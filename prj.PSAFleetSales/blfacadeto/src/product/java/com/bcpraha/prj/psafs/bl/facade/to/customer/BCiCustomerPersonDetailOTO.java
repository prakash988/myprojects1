package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPersonDetailOTO}
 * </p>
 * <p>
 * Description: Customer person detail OTO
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
 * @date 16.9.2013 14:53:00
 */
@PlTO
public interface BCiCustomerPersonDetailOTO extends BCiCustomerPersonInfoOTO, BCiVersionable {

	/**
	 * @return the comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PERSON_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/* Consent to personal data processing */

	/**
	 * @return the type of the consent to personal data processing
	 */
	@Nullable(value = false)
	BCnConsentToPersonalDataProcessingType getConsentToPersonalDataProcessingType();

	/**
	 * Gets information about the consent to personal data processing
	 *
	 * @return information about the consent to personal data processing
	 */
	@Valid
	@Nullable(false)
	BCiConsentToPersonalDataProcessingOTO getConsentToPersonalDataProcessing();

	/* Customer person interest */

	/**
	 * @return list of customer person list groups
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerPersonInterestGroupOTO> getCustomerPersonInterestGroupList();

	/* Customer person care */

	/**
	 * @return Name of the responsible "KAM" user for the associated sales area
	 */
	@Nullable(value = true)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleSalesAreaKamUser();

	/**
	 * @return Name of the responsible "B2B Small fleet" user for the associated sales area
	 */
	@Nullable(value = true)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleSalesAreaB2bUser();

	/**
	 * @return list of responsible persons
	 */
	@Nullable(false)
	List<BCiUserKeyValueOTO> getResponsiblePersonList();

	/**
	 * @return <code>true</code> whether the customer person is referenced; <code>false</code>
	 * 		otherwise
	 */
	@Nullable(false)
	Boolean getIsCustomerPersonReferenced();

	/* Action securities */

	/**
	 * Indicates whether "customer person" can be modified or not
	 *
	 * @return permission level for the "customer person" modification
	 */
	BCnPermissionLevel getCustomerPersonModificationPermissionLevel();

	/**
	 * Indicates whether "customer person" can be deleted or not
	 *
	 * @return permission level for the "customer person" deletion
	 */
	BCnPermissionLevel getCustomerPersonDeletionPermissionLevel();

	/**
	 * Indicates whether "is active" field can be modified or not
	 *
	 * @return permission level for the "is active" field modification
	 */
	BCnPermissionLevel getIsActiveModificationPermissionLevel();

	/**
	 * Indicates whether "is main" field can be modified or not
	 *
	 * @return permission level for the "is main" field modification
	 */
	BCnPermissionLevel getIsMainModificationPermissionLevel();

	/**
	 * Indicates whether "consent to personal data processing" field can be modified or not
	 *
	 * @return permission level for the "consent to personal data processing" field modification
	 */
	BCnPermissionLevel getConsentModificationPermissionLevel();

	/* Tab viewing securities */

	/**
	 * @return permission level for accessing customer person base data
	 */
	BCnPermissionLevel getCustomerPersonBaseDataViewingPermissionLevel();

	/**
	 * @return permission level for accessing customer person interest data
	 */
	BCnPermissionLevel getCustomerPersonInterestDataViewingPermissionLevel();

	/**
	 * @return permission level for accessing customer person care data
	 */
	BCnPermissionLevel getCustomerPersonCareDataViewingPermissionLevel();

	/**
	 * @return permission level for accessing customer person contact consent data
	 */
	BCnPermissionLevel getCustomerPersonContactConsentDataViewingPermissionLevel();


	/* Supportive flags */

	/**
	 * Indicates whether the data is for new customer person or existing one
	 *
	 * @return <code>true</code> if the data is for new customer person; <code>false</code> otherwise
	 */
	boolean isNewCustomerPerson();

	/**
	 * Indicates whether this TO is used for wizard or not
	 *
	 * @return <code>true</code> if the data is for wizard; <code>false</code> otherwise
	 */
	boolean isWizard();

	/**
	 * @return the list of available email support types
	 */
	List<BCnEmailSupportType> getAvailableEmailSupportTypeList();

	/**
	 * @return the list of available types of consent to personal data processing
	 */
	List<BCnConsentToPersonalDataProcessingType> getAvailableConsentToPersonalDataProcessingTypeList();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
