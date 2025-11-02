package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:29
 */
public interface BCiProtocolSolicitationTestParameter {

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return dealer id
	 */
	BCcDataId getDealerId();

	/**
	 * @return protocol type id
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return scoring group id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * @return promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return protocol solicitation id
	 */
	BCcDataId getProtocolSolicitationId();

	/**
	 * @return protocol base condition car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return protocol solicitation car model count
	 */
	Integer getProtocolSolicitationCarModelCount();

	/**
	 * @return car segment id
	 */
	BCcDataId getCarSegmentId();

	/**
	 * @return brand ident
	 */
	String getBrandIdent();

	/**
	 * @return expected exceptions
	 */
	BCiProtocolSolicitationExpectedExceptions getExpectedExceptions();

}
