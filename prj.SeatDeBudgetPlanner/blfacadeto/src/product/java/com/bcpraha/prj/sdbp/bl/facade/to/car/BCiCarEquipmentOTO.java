package com.bcpraha.prj.sdbp.bl.facade.to.car;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarEquipmentOTO}
 * </p>
 * <p>
 * Description: The car equipment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 29. 10. 2014 17:19:53
 */
@PlTO(idProperty = "prCode")
public interface BCiCarEquipmentOTO extends BCiOutputDataObject {

	/**
	 * @return the car equipment code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_LENGTH)
	String getPrCode();

	/**
	 * @return the car equipment code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_LENGTH)
	String getName();

}
