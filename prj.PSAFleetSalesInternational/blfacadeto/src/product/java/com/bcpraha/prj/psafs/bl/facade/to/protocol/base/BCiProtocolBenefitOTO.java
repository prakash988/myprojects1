package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBenefitOTO}
 * </p>
 * <p>
 * Description: Protocol benefit OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.05.2021 19:14
 */
@PlTO(idProperty = "benefitId")
public interface BCiProtocolBenefitOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of selected benefit (NULL, if {@link #getBenefitName()} is filled)
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE)
	BCcDataId getBenefitId();

	/**
	 * @return the name of entered benefit (NULL, if {@link #getBenefitId()} is filled)
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	String getBenefitName();

	/**
	 * @return the benefit description
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BENEFIT_ENTITY.DESCRIPTION_NULLABLE)
	String getDescription();

}
