package com.bcpraha.prj.psafs.bl.core.sales;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;

/**
 * <p>
 * Title: {@link BCcTestSalesUpdateDataResolver}
 * </p>
 * <p>
 * Description: Test sales update data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2022 3:10
 */
public class BCcTestSalesUpdateDataResolver implements BCiSalesUpdateDataResolver {

	private final BCcSalesUpdateDataResolver normalSalesUpdateDataResolver;
	private final BCcSalesUpdateDataResolver cachedSalesUpdateDataResolver;

	/**
	 * @param aDaoManager dao manager
	 */
	public BCcTestSalesUpdateDataResolver(BCiDaoManager aDaoManager) {
		normalSalesUpdateDataResolver = new BCcSalesUpdateDataResolver(aDaoManager);
		cachedSalesUpdateDataResolver = new BCcCachedSalesUpdateDataResolver(aDaoManager);
	}

	@Override
	public BCcPromoCodeEO resolvePromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aReferenceDate) {
		BCcPromoCodeEO promoCodeEO = normalSalesUpdateDataResolver.resolvePromoCode(aMarketMandantId, aPromoCode, aReferenceDate);
		BCcPromoCodeEO promoCode2EO = cachedSalesUpdateDataResolver.resolvePromoCode(aMarketMandantId, aPromoCode, aReferenceDate);

		if (!BCsObjectUtils.objectsEqual(promoCodeEO, promoCode2EO)) {
			throw new IllegalStateException("Inconsistant cache!");
		}

		return promoCodeEO;
	}

	@Override
	public BCcProtocolCarModelEO resolveProtocolCarModel(BCcDataId aProtocolId, String aCarModelVersionCode, Date aReferenceDate) {
		BCcProtocolCarModelEO protocolCarModelEO = normalSalesUpdateDataResolver.resolveProtocolCarModel(
				aProtocolId,
				aCarModelVersionCode,
				aReferenceDate);
		BCcProtocolCarModelEO protocolCarModel2EO = cachedSalesUpdateDataResolver.resolveProtocolCarModel(
				aProtocolId,
				aCarModelVersionCode,
				aReferenceDate);

		if (!BCsObjectUtils.objectsEqual(protocolCarModelEO, protocolCarModel2EO)) {
			throw new IllegalStateException("Inconsistant cache!");
		}
		return protocolCarModelEO;
	}

	@Override
	public BCcDealerEO resolveDealer(BCcDataId aMarketId, BCcDataId aMandantId, String aFrrBrsNumber) {
		BCcDealerEO dealerEO = normalSalesUpdateDataResolver.resolveDealer(aMarketId, aMandantId, aFrrBrsNumber);
		BCcDealerEO dealer2EO = cachedSalesUpdateDataResolver.resolveDealer(aMarketId, aMandantId, aFrrBrsNumber);

		if (!BCsObjectUtils.objectsEqual(dealerEO, dealer2EO)) {
			throw new IllegalStateException("Inconsistant cache!");
		}
		return dealerEO;
	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketMandantId, String aRrdiNumber, Date aRelevantDate) {
		BCcCustomerEO customerEO = normalSalesUpdateDataResolver.resolveCustomer(aMarketMandantId, aRrdiNumber, aRelevantDate);
		BCcCustomerEO customer2EO = cachedSalesUpdateDataResolver.resolveCustomer(aMarketMandantId, aRrdiNumber, aRelevantDate);

		if (!BCsObjectUtils.objectsEqual(customerEO, customer2EO)) {
			throw new IllegalStateException("Inconsistant cache!");
		}
		return customerEO;
	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketId, String aCustomerNationalIdent) {
		BCcCustomerEO customerEO = normalSalesUpdateDataResolver.resolveCustomer(aMarketId, aCustomerNationalIdent);
		BCcCustomerEO customer2EO = cachedSalesUpdateDataResolver.resolveCustomer(aMarketId, aCustomerNationalIdent);

		if (!BCsObjectUtils.objectsEqual(customerEO, customer2EO)) {
			throw new IllegalStateException("Inconsistant cache!");
		}
		return customerEO;
	}
}
