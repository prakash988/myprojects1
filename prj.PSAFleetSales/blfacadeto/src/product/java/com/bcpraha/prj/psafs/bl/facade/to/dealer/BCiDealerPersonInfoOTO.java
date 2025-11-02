package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiDealerPersonInfoOTO}
 * </p>
 * <p>
 * Description: Dealer person OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 14.2.2013 10:55:49
 * @version $Rev$
 */
@PlTO
public interface BCiDealerPersonInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the dealerPersonId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	BCcDataId getDealerPersonId();

	/**
	 * @return the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalutation();

	/**
	 * @return the firstName
	 */
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the lastName
	 */
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * @return the email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return the mobile
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.MOBILE_LENGTH)
	String getMobile();

	/**
	 * @return the mobile
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.JOB_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getJob();
	
	/**
	 * @return activity flag
	 */
	boolean isActive();

	/**
	 * @return SSO user ident
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.SSO_USER_ID_NULLABLE)
	String getSsoUserIdent();
}
