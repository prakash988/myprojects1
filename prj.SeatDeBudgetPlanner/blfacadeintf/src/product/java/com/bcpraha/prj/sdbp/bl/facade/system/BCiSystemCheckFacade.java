package com.bcpraha.prj.sdbp.bl.facade.system;

import java.util.List;
import java.util.Set;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCiSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckType;

/**
 * <p>
 * Title: {@link BCiSystemCheckFacade}
 * </p>
 * <p>
 * Description: System check facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 17.7.2022 21:51:18
 */
@Validated
public interface BCiSystemCheckFacade {

	/**
	 * Gets the list of the system check items
	 *
	 * @param aPreferredSystemCheckTypeSet system check type set, if null all types are resolved
	 * @return the list of the system check items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiSystemCheckItemOTO> getSystemCheckItemList(Set<BCnSystemCheckType> aPreferredSystemCheckTypeSet);

}
