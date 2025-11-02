package com.bcpraha.prj.psafs.bl.facade.resource;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationITO;

/**
 * <p>
 * Title: {@link BCiLocalizationFacade}
 * </p>
 * <p>
 * Description: Localization facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 11:34
 */
@Validated
public interface BCiLocalizationFacade {

	/**
	 * Gets localization detail
	 *
	 * @param aResourceKeyId the resource key id
	 * @return localization detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiLocalizationDetailOTO getLocalizationDetail(@NotNull BCcDataId aResourceKeyId);

	/**
	 * @param aLocalizationITO modify localization
	 */
	void modifyLocalization(@NotNull @Valid @ValidTO BCiLocalizationITO aLocalizationITO);

}
