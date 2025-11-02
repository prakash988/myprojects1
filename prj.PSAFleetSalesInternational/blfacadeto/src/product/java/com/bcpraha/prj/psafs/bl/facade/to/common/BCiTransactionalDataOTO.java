package com.bcpraha.prj.psafs.bl.facade.to.common;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiTransactionalDataOTO}
 * </p>
 * <p>
 * Description: Transactional data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2018 13:53
 */
@PlTO
public interface BCiTransactionalDataOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject {

	/**
	 * @return identifier of the transaction
	 */
	@NotNull
	BCcDataId getTransactionId();

	/**
	 * @return context data id
	 */
	BCcDataId getContextDataId();

	/**
	 * @return is transaction valid
	 */
	boolean isTransactionValid();

	/**
	 * @return data
	 */
	@ValidTO
	T getData();

	/**
	 * @return message
	 */
	BCiMessageOTO getMessage();
}
