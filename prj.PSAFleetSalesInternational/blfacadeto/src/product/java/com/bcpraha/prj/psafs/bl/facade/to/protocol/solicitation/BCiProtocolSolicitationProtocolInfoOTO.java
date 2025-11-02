package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationProtocolInfoOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation protocol info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:34
 */
@PlTO
public interface BCiProtocolSolicitationProtocolInfoOTO extends BCiOutputDataObject {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return promo codes
	 */
	String getPromoCodes();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

}
