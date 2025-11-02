package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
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
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the main dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getMainDealer();

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.DEALER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return the street and number of the dealer
	 */
	String getDealerStreetAndNumber();

	/**
	 * @return the zip code and city of the dealer
	 */
	String getDealerZipAndCity();

	/**
	 * @return indicates whether the dealer is active or not
	 */
	boolean isDealerActive();

	/**
	 * @return indicates whether the dealer represents the mandant (Peugeot or Citroen dealer) or not
	 */
	boolean isMandantDealer();

	/**
	 * @return Name of the used car dealer type
	 */
	String getUsedCarDealerTypeName();

	/**
	 * @return the responsible dealer person for the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.RESPONSIBLE_DEALER_PERSON_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleDealerPerson();

	/**
	 * @return the sales area associated with the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getDealerSalesArea();

	/**
	 * @return the KAM sales area
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.KAM_SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getKamSalesArea();

	/**
	 * @return the preferred KAM sales area. It is not <code>null</code> if the KAM sales area has to
	 * 		be overwritten.
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_SALES_AREA_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPreferredKamSalesArea();

	/**
	 * @return the type of the KAM sales area
	 */
	@Nullable(value = false)
	BCnSalesAreaType getKamSalesAreaType();

	/**
	 * @return Name of the responsible "KAM" user for the associated sales area
	 */
	@Nullable(value = true)
	BCcDataId getResponsibleSalesAreaKamUserId();

	/**
	 * @return Name of the responsible "KAM" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return Name of the responsible "B2B" user for the associated sales area
	 */
	@Nullable(value = true)
	BCcDataId getResponsibleSalesAreaB2bUserId();

	/**
	 * @return Name of the responsible "B2B" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleSalesAreaB2bUserName();

	/**
	 * @return the customer care type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return the customer classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerClassification();

	/* Action securities */

	/**
	 * Indicates whether "customer care data" can be modified or not
	 *
	 * @return permission level for the "customer care data" modification
	 */
	BCnPermissionLevel getCustomerCareDataModificationPermissionLevel();

	/**
	 * @return permission level for viewing customer care "B2B" data
	 */
	BCnPermissionLevel getViewCustomerCareB2bDataPermissionLevel();

	/**
	 * Indicates whether the "usedCarDealerTypeName" can be shown or not
	 *
	 * @return permission level for showing the name of the used car dealer type
	 */
	BCnPermissionLevel getViewUsedCarDealerTypeNamePermissionLevel();

	/**
	 * @return permission level for the "KAM sales area" report generation
	 */
	BCnPermissionLevel getKamSalesAreaGenerationReportPermissionLevel();

	/* Field modification securities */

	/**
	 * Indicates whether "main dealer" can be modified or not
	 *
	 * @return permission level for the "main dealer" modification
	 */
	BCnPermissionLevel getMainDealerModificationPermissionLevel();

	/**
	 * Indicates whether "preferred KAM sales area" can be modified or not
	 *
	 * @return permission level for the "preferred KAM sales area" modification
	 */
	BCnPermissionLevel getPreferredKamSalesAreaModificationPermissionLevel();

	/**
	 * Indicates whether "customer care type" can be modified or not
	 *
	 * @return permission level for the "customer care type" modification
	 */
	BCnPermissionLevel getCustomerCareTypeModificationPermissionLevel();

	/**
	 * Indicates whether "customer classification" can be modified or not
	 *
	 * @return permission level for the "customer classification" modification
	 */
	BCnPermissionLevel getCustomerClassificationModificationPermissionLevel();

	/**
	 * @return list of field descriptors
	 */
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Available data */

	/**
	 * Gets the list of available customer care type
	 *
	 * @return the list of available customer care type
	 */
	List<BCnCustomerCareType> getAvailableCustomerCareTypeList();

}
