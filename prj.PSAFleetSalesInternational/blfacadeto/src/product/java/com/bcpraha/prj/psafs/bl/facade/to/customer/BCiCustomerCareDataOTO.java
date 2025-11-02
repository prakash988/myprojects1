package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCareDataOTO}
 * </p>
 * <p>
 * Description: Customer care data OTO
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
public interface BCiCustomerCareDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return customer id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the information about the branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerBranch();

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
	 * @return customer care
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

	/**
	 * @return is international customer
	 */
	boolean isInternationalCustomer();

	/**
	 * @return customer business classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerBusinessClassification();

	/**
	 * @return customer category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerCategory();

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
	 * @return customer traffic light
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_ID_NULLABLE)
	BCiCustomerTrafficLightOTO getCustomerTrafficLight();

	/**
	 * @return customer traffic light comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TRAFFIC_LIGHT_COMMENT_NULLABLE)
	String getCustomerTrafficLightComment();

	/**
	 * @return customer area assigment
	 */
	@Valid
	@NotNull
	BCiCustomerAreaAssigmentOTO getCustomerAreaAssigment();

	/**
	 * @return the list of customer identifications in the external system - IFDB
	 */
	@NotNull
	@Valid
	List<BCiExternalCustomerIdentificationOTO> getExternalIfdbCustomerIdentificationList();

	/* Field permissions */

	/* HPTASK simon.kohout 29.08.2022 16:57 missing field permissions? e.g. CustomerBusinessClassification/CustomerCategory */

	/**
	 * Gets public company field permission level.
	 *
	 * @return the public company field permission level
	 */
	BCnPermissionLevel getPublicCompanyFieldPermissionLevel();

	/**
	 * Gets customer branch field permission level.
	 *
	 * @return the customer branch field permission level
	 */
	BCnPermissionLevel getCustomerBranchFieldPermissionLevel();

	/**
	 * Gets customer activity code field permission level.
	 *
	 * @return the customer activity code field permission level
	 */
	BCnPermissionLevel getCustomerActivityCodeFieldPermissionLevel();

	/**
	 * Gets customer business classification field permission level
	 *
	 * @return customer business classification field permission level
	 */
	BCnPermissionLevel getCustomerBusinessClassificationFieldPermissionLevel();

	/**
	 * Gets customer category field permission level
	 *
	 * @return customer category field permission level
	 */
	BCnPermissionLevel getCustomerCategoryFieldPermissionLevel();

	/**
	 * Gets customer branch experience field permission level.
	 *
	 * @return the customer branch experience field permission level
	 */
	BCnPermissionLevel getCustomerBranchExperienceFieldPermissionLevel();

	/**
	 * Gets customer branch experience comment field permission level.
	 *
	 * @return the customer branch experience comment field permission level
	 */
	BCnPermissionLevel getCustomerBranchExperienceCommentFieldPermissionLevel();

	/**
	 * Gets customer traffic light field permission level.
	 *
	 * @return the customer traffic light field permission level
	 */
	BCnPermissionLevel getCustomerTrafficLightFieldPermissionLevel();

	/**
	 * Gets customer traffic light comment field permission level.
	 *
	 * @return the customer traffic light comment field permission level
	 */
	BCnPermissionLevel getCustomerTrafficLightCommentFieldPermissionLevel();

	/**
	 * Gets external ifdb customer identification field permission level.
	 *
	 * @return the external ifdb customer identification field permission level
	 */
	BCnPermissionLevel getExternalIfdbCustomerIdentificationFieldPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "customer care data" can be modified or not
	 *
	 * @return permission level for the "customer care data" modification
	 */
	BCnPermissionLevel getCustomerCareDataModificationPermissionLevel();

	/**
	 * @return list of field descriptors
	 */
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
