package com.bcpraha.prj.psafs.bl.common.to.protocol.authorization;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationInconsistencyItemOTO}
 * </p>
 * <p>
 * Description: protocol authorization inconsistency item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/3/2021 11:09 AM
 */
@BlTO
@PlTO(idProperty = "protocolAuthorizationInconsistencyIdent")
public interface BCiProtocolAuthorizationInconsistencyItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol authorization inconsistency ident
	 */
	String getProtocolAuthorizationInconsistencyIdent();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return protocol authorization id
	 */
	BCcDataId getProtocolAuthorizationId();

	/**
	 * @return protocol authorization level
	 */
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * @return value by protocol base condition
	 */
	BigDecimal getDiscountByProtocolBaseCondition();

	/**
	 * @return protocol base condition name
	 */
	String getProtocolBaseConditionName();

	/**
	 * @return protocol authorization restriction id
	 */
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return discount by protocol authorization
	 */
	BigDecimal getDiscountByProtocolAuthorization();
}
