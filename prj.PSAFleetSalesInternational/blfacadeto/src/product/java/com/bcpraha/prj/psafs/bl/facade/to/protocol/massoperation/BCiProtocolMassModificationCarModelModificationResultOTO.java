package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol Mass Operation Car Model Rule Modification Result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 23.05.2024 16:29
 */
@PlTO
public interface BCiProtocolMassModificationCarModelModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return protocol mass modification car model item
	 */
	@Valid
	@NotNull
	BCiProtocolMassModificationCarModelItemOTO getCurrentItem();

}
