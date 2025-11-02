package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionValidationResultOTO}
 * </p>
 * <p>
 * Description: Protocol base condition validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 10. 2020 22:20:20
 */
@PlTO
public interface BCiProtocolBaseConditionValidationResultOTO extends BCiOutputDataObject {

	/**
	 * Indicates that the validation was successful
	 *
	 * @return <code>true</code> if the validation passed; <code>false</code> otherwise
	 */
	boolean isSuccess();

	/**
	 * The message with the validation result if the validation was not successful
	 *
	 * @return message
	 */
	String getMessage();

	/**
	 * @return the protocol type
	 */
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * @return car model set key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCarModelSet();

	/**
	 * @return default promo code list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getDefaultPromoCodeList();

	/**
	 * @return available promo code list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList();

	/**
	 * @return usage type
	 */
	BCnProtocolBaseConditionTcoUsageType getTcoUsageType();

	/**
	 * @return protocol base condition leaser list
	 */
	List<BCiProtocolBaseConditionLeaserItemOTO> getProtocolBaseConditionLeaserList();

	/**
	 * @return tco code list
	 */
	List<BCiKeyValueOTO<String, String>> getTcoCodeList();

	/**
	 * @return ccb usage type
	 */
	BCnProtocolBaseConditionCcbUsageType getCcbUsageType();

	/**
	 * @return cash ccb code list
	 */
	List<BCiKeyValueOTO<String, String>> getCashCcbCodeList();

	/**
	 * @return leaser ccb code list
	 */
	List<BCiKeyValueOTO<String, String>> getLeaserCcbCodeList();


	/* Field permissions */

	/**
	 * @return field permission level for the "TCO" fields
	 */
	BCnPermissionLevel getTcoFieldPermissionLevel();

	/**
	 * @return field permission level for the "CCB" field
	 */
	BCnPermissionLevel getCcbFieldPermissionLevel();

}
