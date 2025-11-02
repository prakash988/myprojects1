package com.bcpraha.prj.psafs.bl.core.sales;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;

/**
 * <p>
 * Title: {@link BCiSalesUpdateDataResolver}
 * </p>
 * <p>
 * Description: Sales update data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.11.2022 13:04
 */
public interface BCiSalesUpdateDataResolver {

	/**
	 * Gets promo code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aPromoCode promo code
	 * @param aReferenceDate reference date
	 * @return promo code
	 */
	BCcPromoCodeEO resolvePromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aReferenceDate);

	/**
	 * Gets protocol car model
	 *
	 * @param aProtocolId protocol id
	 * @param aCarModelVersionCode lcdv code
	 * @param aReferenceDate reference date
	 * @return protocol car model
	 */
	BCcProtocolCarModelEO resolveProtocolCarModel(BCcDataId aProtocolId, String aCarModelVersionCode, Date aReferenceDate);

	/**
	 * Resolves dealer
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aFrrBrsNumber frr brs number
	 * @return dealer
	 */
	BCcDealerEO resolveDealer(BCcDataId aMarketId, BCcDataId aMandantId, String aFrrBrsNumber);

	/**
	 * Resolves customer
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRrdiNumber rrdi number
	 * @param aRelevantDate relevant date
	 * @return customer
	 */
	BCcCustomerEO resolveCustomer(BCcDataId aMarketMandantId, String aRrdiNumber, Date aRelevantDate);

	/**
	 * @param aMarketId market id
	 * @param aCustomerNationalIdent customer nationa ident
	 * @return customer
	 */
	BCcCustomerEO resolveCustomer(BCcDataId aMarketId, String aCustomerNationalIdent);
}
