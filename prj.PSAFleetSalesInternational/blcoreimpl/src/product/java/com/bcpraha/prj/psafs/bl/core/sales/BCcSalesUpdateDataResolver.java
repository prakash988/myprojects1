package com.bcpraha.prj.psafs.bl.core.sales;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;

/**
 * <p>
 * Title: {@link BCcSalesUpdateDataResolver}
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
public class BCcSalesUpdateDataResolver implements BCiSalesUpdateDataResolver {

	private final BCiDaoManager daoManager;

	/**
	 * @param aDaoManager dao manager
	 */
	public BCcSalesUpdateDataResolver(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;

	}

	/**
	 * @return dao manager
	 */
	public BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected BCcPromoCodeEO findPromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aReferenceDate) {
		return daoManager.getProtocolDAO().findPromoCode(
				aMarketMandantId,
				aPromoCode,
				aReferenceDate);
	}

	@Override
	public BCcPromoCodeEO resolvePromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aReferenceDate) {
		return this.findPromoCode(aMarketMandantId, aPromoCode, aReferenceDate);

	}

	@Override
	public BCcProtocolCarModelEO resolveProtocolCarModel(BCcDataId aProtocolId, String aCarModelVersionCode, Date aReferenceDate) {
		return this.findProtocolCarModel(aProtocolId, aCarModelVersionCode, aReferenceDate);
	}

	protected BCcProtocolCarModelEO findProtocolCarModel(BCcDataId aProtocolId, String aCarModelVersionCode, Date aReferenceDate) {
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				aProtocolId,
				null,
				aReferenceDate,
				aReferenceDate,
				null,
				null,
				null,
				aCarModelVersionCode,
				null,
				false);

		if (protocolCarModelList.size() == 1) {
			return protocolCarModelList.get(0);
		}
		return null;
	}

	@Override
	public BCcDealerEO resolveDealer(BCcDataId aMarketId, BCcDataId aMandantId, String aFrrBrsNumber) {

		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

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

		if (dealerList.size() == 1) {
			return dealerList.get(0);
		}

		return null;
	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketMandantId, String aRrdiNumber, Date aRelevantDate) {
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.findCustomerByRrdi(aMarketMandantId, aRrdiNumber, aRelevantDate);
		return customerEO;
	}

	@Override
	public BCcCustomerEO resolveCustomer(BCcDataId aMarketId, String aCustomerNationalIdent) {
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		return customerDAO.findCustomerByNationalIdent(aMarketId, aCustomerNationalIdent);
	}

}
