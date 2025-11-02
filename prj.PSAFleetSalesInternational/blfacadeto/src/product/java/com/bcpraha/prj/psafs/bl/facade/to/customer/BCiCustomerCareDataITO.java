package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCareDataITO}
 * </p>
 * <p>
 * Description: Customer care data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@PlTO
@BlTO
public interface BCiCustomerCareDataITO extends BCiInputDataObject {

	/**
	 * @return the information about the branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCcDataId getCustomerBranchId();

	/**
	 * @return customer activity code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ACTIVITY_CODE_NULLABLE)
	String getCustomerActivityCode();

	/**
	 * @return is public company
	 */
	boolean isPublicCompany();

	/**
	 * @return customer business classification id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE)
	BCcDataId getCustomerBusinessClassificationId();

	/**
	 * @return customer category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getCustomerCategoryId();

	/**
	 * @return customer branch experience
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_LENGTH)
	String getCustomerBranchExperience();

	/**
	 * @return customer branch experience comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_EXPERIENCE_COMMENT_NULLABLE)
	String getCustomerBranchExperienceComment();

	/**
	 * @return customer traffic light id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE)
	BCcDataId getCustomerTrafficLightId();

	/**
	 * @return customer traffic light comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE)
	String getCustomerTrafficLightComment();

	/**
	 * @return customer sales area list
	 */
	@Valid
	@NotNull
	BCiCustomerAreaAssigmentITO getCustomerAreaAssigment();

	/**
	 * @return the list of customer identifications in the external system - IFDB
	 */
	@ValidTO
	@NotNull
	List<BCiExternalCustomerIdentificationITO> getExternalIfdbCustomerIdentificationList();

}
