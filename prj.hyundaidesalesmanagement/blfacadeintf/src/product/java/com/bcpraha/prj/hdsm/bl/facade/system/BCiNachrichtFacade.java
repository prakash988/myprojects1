package com.bcpraha.prj.hdsm.bl.facade.system;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;

/**
 * <p>
 * Title: {@link BCiNachrichtFacade}
 * </p>
 * <p>
 * Description: BCiNachrichtFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:24 AM
 */
@Validated
public interface BCiNachrichtFacade {

	/**
	 * @return get message home nachricht
	 */
	@Transactional(readOnly = true)
	String getHomeNachricht();

	/**
	 * @return get nachricht
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiNachrichtOTO getNachricht();

	/**
	 * @param aNachrichtITO save nachricht
	 */
	@Transactional
	void saveNachricht(@NotNull @Valid @ValidTO BCiNachrichtITO aNachrichtITO);
}
