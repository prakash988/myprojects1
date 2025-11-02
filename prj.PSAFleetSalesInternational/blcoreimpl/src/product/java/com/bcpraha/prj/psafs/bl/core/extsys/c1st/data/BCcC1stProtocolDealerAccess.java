package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcC1stProtocolDealerAccess}
 * </p>
 * <p>
 * Description: c1st protocol dealer access
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:59
 */
public class BCcC1stProtocolDealerAccess implements BCiC1stProtocolDealerAccess{

	private String protocolCode;
	private String dealerNumber;
	private Date validSince;
	private Date validUntil;

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocol code
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	@Override
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealer number
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
