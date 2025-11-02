package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestSolicitationDataOTO}
 * </p>
 * <p>
 * Description: Protocol request solicitation data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2022 10:38
 */
@PlTO
public interface BCiProtocolRequestSolicitationDataOTO extends BCiOutputDataObject {

	/**
	 * @return the list of contact persons
	 */
	@Valid
	@NotNull
	List<BCiProtocolRequestContactPersonItemOTO> getContactPersonList();

	/**
	 * @return the car pool data
	 */
	@Valid
	BCiProtocolRequestCarPoolDataOTO getCarPoolData();

	/**
	 * @return the external car pool data
	 */
	@Valid
	BCiProtocolRequestCarPoolDataOTO getExternalCarPoolData();

	/**
	 * @return document list
	 */
	@Valid
	@NotNull
	List<BCiKeyValueOTO<BCcDataId, String>> getDocumentList();

	/**
	 * @return comment
	 */
	String getComment();

}
