package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2023;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiAbstractVfwPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwAnfrageComboRequestITO;

/**
 * <p>
 * Title: {@link BCiVfwPlaner2023Facade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 06.01.2022 11:32
 */
@Validated
public interface BCiVfwPlaner2023Facade extends BCiAbstractVfwPlanerFacade {

	/**
	 * @param aRequest request for Kulanz list for combobox in VFW exception defining
	 * @return list of {@link BCiCommonLongAndStringOTO} for Kulanz combobox
	 */
	@NotNull
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getAnfrageList4Ausnahmegenehmigung(@Valid 	@ValidTO BCiVfwAnfrageComboRequestITO aRequest);

	/**
	 * @param aIdAnfrage request for ModelSet list for combobox in VFW exception defining
	 * @return list of {@link BCiCommonLongAndStringOTO} for Kulanz combobox
	 */
	@NotNull
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getModelSetListForAnfrage(Long aIdAnfrage);
}
