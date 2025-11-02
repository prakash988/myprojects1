package com.bcpraha.prj.psafs.bl.core.sales;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.core.common.BCcDatedCache;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;

/**
 * <p>
 * Title: {@link BCcCachedSalesUpdateDataResolver}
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
 * @date 19.11.2022 3:10
 */
public class BCcCachedSalesUpdateDataResolver extends BCcSalesUpdateDataResolver implements BCiSalesUpdateDataResolver {

	private final BCcPromoCodeCache promoCodeCache;
	private final BCcProtocolCarModelCache protocolCarModelCache;
	private final BCcCustomerRrdiNumberCache customerRrdiNumberCache;
	private final Map<BCcDealerFbrsCacheKey, BCcDealerEO> dealerFbrsCache = new HashMap<>();
	private final Map<BCcCustomerCacheKey, BCcCustomerEO> customerCache = new HashMap<>();

	/**
	 * @param aDaoManager dao manager
	 */
	public BCcCachedSalesUpdateDataResolver(BCiDaoManager aDaoManager) {
		super(aDaoManager);
		promoCodeCache = new BCcPromoCodeCache(
				(aKey, aDate) -> findPromoCode(aKey.getMarketMandantId(), aKey.getPromoCode(), aDate),
				aPromoCodeCacheKey -> getDaoManager().getProtocolDAO().getPromoCodeList(
						aPromoCodeCacheKey.getMarketMandantId(),
						aPromoCodeCacheKey.getPromoCode(),
						null,
						null,
						null));

		protocolCarModelCache = new BCcProtocolCarModelCache(
				(aKey, aDate) -> this.findProtocolCarModel(
						aKey.getProtocolId(),
						aKey.getCarModelVersionCode(),
						aDate),
				aKey -> {

					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
							aKey.getProtocolId(),
							null,
							null,
							null,
							null,
							null,
							null,
							aKey.getCarModelVersionCode(),
							null,
							false);
					return protocolCarModelList;
				});

		customerRrdiNumberCache = new BCcCustomerRrdiNumberCache(
				(aBCcCustomerRrdiNumberCacheKey, aDate) -> {
					List<BCcCustomerRrdiNumberEO> customerRrdiNumberList = getDaoManager().getCustomerDAO().getCustomerRrdiNumberList(
							aBCcCustomerRrdiNumberCacheKey.getMarketMandantId(),
							aBCcCustomerRrdiNumberCacheKey.getRrdiNumber(),
							aDate);

					if (customerRrdiNumberList.size() == 1) {
						return customerRrdiNumberList.get(0);
					}
					return null;
				},
				aCustomerRrdiNumberCacheKey -> getDaoManager().getCustomerDAO().getCustomerRrdiNumberList(
						aCustomerRrdiNumberCacheKey.getMarketMandantId(),
						aCustomerRrdiNumberCacheKey.getRrdiNumber(), null));
	}

	@Override
	public BCcPromoCodeEO resolvePromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aReferenceDate) {
		BCcPromoCodeEO promoCodeEO = this.promoCodeCache.get(new BCcPromoCodeCacheKey(aMarketMandantId, aPromoCode), aReferenceDate);
		return promoCodeEO;
	}

	@Override
	public BCcProtocolCarModelEO resolveProtocolCarModel(BCcDataId aProtocolId, String aCarModelVersionCode, Date aReferenceDate) {
		BCcProtocolCarModelEO protocolCarModelEO = this.protocolCarModelCache.get(
				new BCcProtocolCarModelKey(aProtocolId, aCarModelVersionCode),
				aReferenceDate);
		return protocolCarModelEO;
	}

	@Override
	public BCcDealerEO resolveDealer(BCcDataId aMarketId, BCcDataId aMandantId, String aFrrBrsNumber) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCcDealerFbrsCacheKey key = new BCcDealerFbrsCacheKey(aMarketId, aMandantId, aFrrBrsNumber);
		if (dealerFbrsCache.containsKey(key)) {
			return dealerFbrsCache.get(key);
		}

		List<BCcDealerEO> dealerList = dealerDAO.getDealerList(
				null,
				aMarketId,
				aMandantId,
				null,
				null,
				null,
				aFrrBrsNumber,
				null,
				null,
				null,
				null,
				null);

		BCcDealerEO dealerEO = dealerList.size() == 1 ? dealerList.get(0) : null;
		dealerFbrsCache.put(key, dealerEO);
		return dealerEO;

	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketMandantId, String aRrdiNumber, Date aRelevantDate) {
		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerRrdiNumberCache.get(
				new BCcCustomerRrdiNumberCacheKey(
						aMarketMandantId,
						aRrdiNumber),
				aRelevantDate);
		return customerRrdiNumberEO != null ? customerRrdiNumberEO.getCustomer() : null;
	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketId, String aCustomerNationalIdent) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCacheKey customerCacheKey = new BCcCustomerCacheKey(aMarketId, aCustomerNationalIdent);
		if (customerCache.containsKey(customerCacheKey)) {
			return customerCache.get(customerCacheKey);
		}

		BCcCustomerEO customerEO = customerDAO.findCustomerByNationalIdent(aMarketId, aCustomerNationalIdent);
		customerCache.put(customerCacheKey, customerEO);

		return customerEO;
	}

	private static final class BCcPromoCodeCache extends BCcDatedCache<BCcPromoCodeCacheKey, BCcPromoCodeEO> {
		private BCcPromoCodeCache(
				BCiDataFetchCommand<BCcPromoCodeCacheKey, BCcPromoCodeEO> aFetchCommand,
				BCiDataBatchFetchCommand<BCcPromoCodeCacheKey, BCcPromoCodeEO> aBatchFetchCommand) {
			super(
					aFetchCommand,
					aBatchFetchCommand,
					aBCcPromoCodeEO -> BCcDateRange.of(aBCcPromoCodeEO.getValidSince(), aBCcPromoCodeEO.getValidUntil())
			);
		}
	}

	private static final class BCcProtocolCarModelCache extends BCcDatedCache<BCcProtocolCarModelKey, BCcProtocolCarModelEO> {
		private BCcProtocolCarModelCache(
				BCiDataFetchCommand<BCcProtocolCarModelKey, BCcProtocolCarModelEO> aFetchCommand,
				BCiDataBatchFetchCommand<BCcProtocolCarModelKey, BCcProtocolCarModelEO> aBatchFetchCommand) {
			super(
					aFetchCommand,
					aBatchFetchCommand,
					aProtocolCarModelEO -> BCcDateRange.of(aProtocolCarModelEO.getValidSince(), aProtocolCarModelEO.getValidUntil())
			);
		}
	}

	private static final class BCcCustomerRrdiNumberCache extends BCcDatedCache<BCcCustomerRrdiNumberCacheKey, BCcCustomerRrdiNumberEO> {

		private BCcCustomerRrdiNumberCache(
				BCiDataFetchCommand<BCcCustomerRrdiNumberCacheKey, BCcCustomerRrdiNumberEO> aFetchCommand,
				BCiDataBatchFetchCommand<BCcCustomerRrdiNumberCacheKey, BCcCustomerRrdiNumberEO> aBatchFetchCommand) {
			super(
					aFetchCommand,
					aBatchFetchCommand,
					aCustomerRrdiNumberEO -> BCcDateRange.of(aCustomerRrdiNumberEO.getCreatedAt(), aCustomerRrdiNumberEO.getDeactivatedAt())
			);
		}
	}

	private static final class BCcProtocolCarModelKey {
		private final BCcDataId protocolId;
		private final String carModelVersionCode;

		private BCcProtocolCarModelKey(BCcDataId aProtocolId, String aCarModelVersionCode) {
			protocolId = aProtocolId;
			carModelVersionCode = aCarModelVersionCode;
		}

		public BCcDataId getProtocolId() {
			return protocolId;
		}

		public String getCarModelVersionCode() {
			return carModelVersionCode;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcProtocolCarModelKey that = (BCcProtocolCarModelKey) aO;
			return new EqualsBuilder().append(protocolId, that.protocolId).append(
					carModelVersionCode,
					that.carModelVersionCode).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(protocolId).append(carModelVersionCode).toHashCode();
		}
	}

	private static final class BCcPromoCodeCacheKey {
		private final BCcDataId marketMandantId;
		private final String promoCode;

		private BCcPromoCodeCacheKey(BCcDataId aMarketMandantId, String aPromoCode) {
			marketMandantId = aMarketMandantId;
			promoCode = aPromoCode;
		}

		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		public String getPromoCode() {
			return promoCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}

			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}

			BCcPromoCodeCacheKey that = (BCcPromoCodeCacheKey) aOther;
			return new EqualsBuilder().append(marketMandantId, that.marketMandantId).append(
					promoCode,
					that.promoCode).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).append(promoCode).toHashCode();
		}
	}

	private static final class BCcCustomerRrdiNumberCacheKey {

		private final BCcDataId marketMandantId;
		private final String rrdiNumber;

		private BCcCustomerRrdiNumberCacheKey(BCcDataId aMarketMandantId, String aRrdiNumber) {
			marketMandantId = aMarketMandantId;
			rrdiNumber = aRrdiNumber;
		}

		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		public String getRrdiNumber() {
			return rrdiNumber;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcCustomerRrdiNumberCacheKey that = (BCcCustomerRrdiNumberCacheKey) aO;

			return new EqualsBuilder().append(marketMandantId, that.marketMandantId).append(
					rrdiNumber,
					that.rrdiNumber).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketMandantId).append(rrdiNumber).toHashCode();
		}
	}

	private static final class BCcCustomerCacheKey {

		private final BCcDataId marketId;
		private final String nationalIdent;

		private BCcCustomerCacheKey(BCcDataId aMarketId, String aNationalIdent) {
			marketId = aMarketId;
			nationalIdent = aNationalIdent;
		}

		public BCcDataId getMarketId() {
			return marketId;
		}

		public String getNationalIdent() {
			return nationalIdent;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcCustomerCacheKey that = (BCcCustomerCacheKey) aO;

			return new EqualsBuilder().append(marketId, that.marketId).append(
					nationalIdent,
					that.nationalIdent).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketId).append(nationalIdent).toHashCode();
		}
	}

	private static final class BCcDealerFbrsCacheKey {

		private final BCcDataId marketId;
		private final BCcDataId mandantId;
		private final String frrBrsNumber;

		private BCcDealerFbrsCacheKey(BCcDataId aMarketId, BCcDataId aMandantId, String aFrrBrsNumber) {
			marketId = aMarketId;
			mandantId = aMandantId;
			frrBrsNumber = aFrrBrsNumber;
		}

		public BCcDataId getMarketId() {
			return marketId;
		}

		public BCcDataId getMandantId() {
			return mandantId;
		}

		public String getFrrBrsNumber() {
			return frrBrsNumber;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}

			BCcDealerFbrsCacheKey that = (BCcDealerFbrsCacheKey) aO;

			return new EqualsBuilder().append(marketId, that.marketId).append(mandantId, that.mandantId).append(
					frrBrsNumber,
					that.frrBrsNumber).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketId).append(mandantId).append(frrBrsNumber).toHashCode();
		}
	}
}
