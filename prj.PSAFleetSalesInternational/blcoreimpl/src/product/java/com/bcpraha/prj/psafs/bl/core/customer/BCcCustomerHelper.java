package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcCustomerHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2021 11:59
 */
@Component
public class BCcCustomerHelper extends BCcCommonHelper {

	/**
	 * Normalizes the customer national identification
	 *
	 * @param aCustomerNationalIdent identification
	 * @return the normalized values
	 */
	public String normalizeCustomerNationalIdent(String aCustomerNationalIdent) {
		if (StringUtils.isEmpty(aCustomerNationalIdent)) {
			return null;
		}

		return aCustomerNationalIdent.replace(" ", "").toUpperCase();
	}

	/**
	 * Finds or create customer leaser
	 *
	 * @param aCustomerEO customer EO
	 * @param aLeaserCustomerEO leaser customer EO
	 * @param aMarketMandantEO market mandant EO
	 * @param aDefaultValidSince default valid since
	 * @param aDefaultValidUntil default valid until
	 * @return found or created customer leaser
	 */
	public BCcCustomerLeaserEO findOrCreateCustomerLeaser(
			BCcCustomerEO aCustomerEO,
			BCcCustomerEO aLeaserCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			Date aDefaultValidSince,
			Date aDefaultValidUntil) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerLeaserEO customerLeaserEO = customerDAO.findCustomerLeaser(
				aCustomerEO.getCustomerId(),
				aLeaserCustomerEO.getCustomerId(),
				aMarketMandantEO.getMarketMandantId());
		if (customerLeaserEO != null) {
			return customerLeaserEO;
		}

		customerLeaserEO = new BCcCustomerLeaserEO();
		customerLeaserEO.setCustomer(aCustomerEO);
		customerLeaserEO.setLeaserCustomer(aLeaserCustomerEO);
		customerLeaserEO.setMarketMandant(aMarketMandantEO);
		customerLeaserEO.setValidSince(aDefaultValidSince);
		customerLeaserEO.setValidUntil(aDefaultValidUntil);
		customerLeaserEO.setDeleted(false);

		customerDAO.insertCustomerLeaser(customerLeaserEO);

		return customerLeaserEO;
	}

	/**
	 * Updates customer leaser data
	 *
	 * @param aCustomerLeaserEO customer leaser
	 */
	public void recalculateCustomerLeaserData(BCcCustomerLeaserEO aCustomerLeaserEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date minValidSince = protocolDAO.getMinimalProtocolLeaserValidSince(aCustomerLeaserEO.getCustomerLeaserId());
		Date maxValidUntil = protocolDAO.getMaximalProtocolLeaserValidUntil(aCustomerLeaserEO.getCustomerLeaserId());

		aCustomerLeaserEO.setValidSince(minValidSince);
		aCustomerLeaserEO.setValidUntil(maxValidUntil);
	}

}
