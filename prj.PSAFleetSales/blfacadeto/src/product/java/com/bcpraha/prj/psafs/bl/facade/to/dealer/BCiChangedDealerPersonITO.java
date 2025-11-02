package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedDealerPersonITO}
 * </p>
 * <p>
 * Description: Changed dealer person ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Zakutny
 * @date 8.2.2013 9:11:31
 * @version $Rev$
 */
@PlTO
public interface BCiChangedDealerPersonITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets dealer person identifier
	 * 
	 * @return dealer person identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.DEALER_PERSON_ID_NULLABLE)
	BCcDataId getDealerPersonId();

	/**
	 * @return the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	BCcDataId getSalutationId();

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
	 * @return the identifier of the job
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_PERSON_ENTITY.JOB_ID_NULLABLE)
	BCcDataId getJobId();
}
