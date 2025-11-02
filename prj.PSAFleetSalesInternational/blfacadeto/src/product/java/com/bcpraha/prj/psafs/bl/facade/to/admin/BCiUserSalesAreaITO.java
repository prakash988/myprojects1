package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiUserSalesAreaITO}
 * </p>
 * <p>
 * Description: User sale area ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.08.2020 11:59
 */
@PlTO
public interface BCiUserSalesAreaITO extends BCiInputDataObject {

	/**
	 * @return the mandant id
	 */
	@Nullable(value = true)
	BCcDataId getMandantId();

	/**
	 * @return is lkam
	 */
	@Nullable(value = true)
	boolean isLkam();

	/**
	 * @return user sales area id list
	 */
	@NotNull
	List<BCcDataId> getSalesAreaIdList();

}
