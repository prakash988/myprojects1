package com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer;

/**
 * <p>
 * Title: {@link BCcArcadDealerStreet}
 * </p>
 * <p>
 * Description: Dealer street composite implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 6. 12. 2013 12:59:08
 * @version $Rev$
 *
 */
public class BCcArcadDealerStreet implements BCiArcadDealerStreet {

	private final String streetName;
	private final String streetNumber;
	
	/**
	 * Constructs {@link BCcArcadDealerStreet}
	 * @param aStreetName street name string
	 * @param aStreetNumber street number string
	 */
	public BCcArcadDealerStreet(String aStreetName, String aStreetNumber) {
		this.streetName = aStreetName;
		this.streetNumber = aStreetNumber;
	}
	
	@Override
	public String getStreetName() {
		return streetName;
	}

	@Override
	public String getStreetNumber() {
		return streetNumber;
	}
	
	@Override
	public String toString() {
		return "streetName = \"" + this.streetName + "\", streetNumber = \"" + this.streetNumber + "\"";
	}
}
