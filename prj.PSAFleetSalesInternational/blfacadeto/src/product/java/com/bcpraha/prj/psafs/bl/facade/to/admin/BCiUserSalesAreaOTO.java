package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiUserSalesAreaOTO}
 * </p>
 * <p>
 * Description: User sales area OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.08.2020 11:40
 */
@PlTO
public interface BCiUserSalesAreaOTO extends BCiOutputDataObject {

	/**
	 * @return the mandant id
	 */
	@Nullable(value = true)
	BCcDataId getMandantId();

	/**
	 * @return the mandant might be null
	 */
	@Nullable(value = true)
	BCnMandant getMandant();

	/**
	 * @return is lkam
	 */
	boolean isLkam();

	/**
	 * @return user sales area id list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getSalesAreaList();

}
