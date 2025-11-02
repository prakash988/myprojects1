package com.bcpraha.prj.psafs.bl.core.extsys.opv;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title: {@link BCcExternalOpvConfiguration}
 * </p>
 * <p>
 * Description: External OPV configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 20.1. 2016 14:41:31
 */
public class BCcExternalOpvConfiguration {

	// -----STATIC-----

	private static Set<String> peugeotDealerSetForRedirection = null;
	private static String peugeotRedirectUrl = null;

	private static Set<String> peugeotRedirectedDealerSet = null;

	private static Set<String> citroenDealerSetForRedirection = null;
	private static String citroenRedirectUrl = null;

	private static Set<String> citroenRedirectedDealerSet = null;

	private static Set<String> dsDealerSetForRedirection = null;
	private static String dsRedirectUrl = null;

	private static Set<String> dsRedirectedDealerSet = null;

	/**
	 * @return the set of peugeot dealers stated for redirection
	 */
	public static Set<String> getPeugeotDealerSetForRedirection() {
		return peugeotDealerSetForRedirection;
	}

	/**
	 * @return the URL for redirection (PEUGEOT)
	 */
	public static String getPeugeotRedirectUrl() {
		return peugeotRedirectUrl;
	}

	/**
	 * @return the set of redirected peugeot dealers
	 */
	public static Set<String> getPeugeotRedirectedDealerSet() {
		return peugeotRedirectedDealerSet;
	}

	/**
	 * @return the set of citroen dealers stated for redirection
	 */
	public static Set<String> getCitroenDealerSetForRedirection() {
		return citroenDealerSetForRedirection;
	}

	/**
	 * @return the URL for redirection (CITROEN)
	 */
	public static String getCitroenRedirectUrl() {
		return citroenRedirectUrl;
	}

	/**
	 * @return the set of redirected citroen dealers
	 */
	public static Set<String> getCitroenRedirectedDealerSet() {
		return citroenRedirectedDealerSet;
	}

	/**
	 * Gets dsDealerSetForRedirection
	 *
	 * @return dsDealerSetForRedirection
	 */
	public static Set<String> getDsDealerSetForRedirection() {
		return dsDealerSetForRedirection;
	}

	/**
	 * Gets dsRedirectUrl
	 *
	 * @return dsRedirectUrl
	 */
	public static String getDsRedirectUrl() {
		return dsRedirectUrl;
	}

	/**
	 * Gets dsRedirectedDealerSet
	 *
	 * @return dsRedirectedDealerSet
	 */
	public static Set<String> getDsRedirectedDealerSet() {
		return dsRedirectedDealerSet;
	}

	// -----NON STATIC-----

	/**
	 * @param aPeugeotDealersForRedirection the peugeotDealerSetForRedirection to set
	 */
	public void setPeugeotDealersForRedirection(String aPeugeotDealersForRedirection) {
		peugeotDealerSetForRedirection = createDealerSet(aPeugeotDealersForRedirection);
	}

	/**
	 * @param aPeugeotRedirectUrl the peugeotRedirectUrl to set
	 */
	public void setPeugeotRedirectUrl(String aPeugeotRedirectUrl) {
		peugeotRedirectUrl = aPeugeotRedirectUrl;
	}

	/**
	 * @param aPeugeotRedirectedDealers the peugeotRedirectedDealerSet to set
	 */
	public void setPeugeotRedirectedDealers(String aPeugeotRedirectedDealers) {
		peugeotRedirectedDealerSet = createDealerSet(aPeugeotRedirectedDealers);
	}

	/**
	 * @param aCitroenDealersForRedirection the citroenDealerSetForRedirection to set
	 */
	public void setCitroenDealersForRedirection(String aCitroenDealersForRedirection) {
		citroenDealerSetForRedirection = createDealerSet(aCitroenDealersForRedirection);
	}

	/**
	 * @param aCitroenRedirectUrl the citroenRedirectUrl to set
	 */
	public void setCitroenRedirectUrl(String aCitroenRedirectUrl) {
		citroenRedirectUrl = aCitroenRedirectUrl;
	}

	/**
	 * @param aCitroenRedirectedDealers the citroenRedirectedDealerSet to set
	 */
	public void setCitroenRedirectedDealers(String aCitroenRedirectedDealers) {
		citroenRedirectedDealerSet = createDealerSet(aCitroenRedirectedDealers);
	}

	/**
	 * @param aDsDealersForRedirection the dsDealerSetForRedirection to set
	 */
	public void setDsDealersForRedirection(String aDsDealersForRedirection) {
		dsDealerSetForRedirection = createDealerSet(aDsDealersForRedirection);
	}

	/**
	 * @param aDsRedirectUrl the dsRedirectUrl to set
	 */
	public void setDsRedirectUrl(String aDsRedirectUrl) {
		dsRedirectUrl = aDsRedirectUrl;
	}

	/**
	 * @param aDsRedirectedDealers the dsRedirectedDealerSet to set
	 */
	public void setDsRedirectedDealers(String aDsRedirectedDealers) {
		dsRedirectedDealerSet = createDealerSet(aDsRedirectedDealers);
	}


	/**
	 * Creates the set of dealer numbers
	 *
	 * @param aDealerNumbers the dealer numbers separated by comma
	 * @return the set of dealer numbers
	 */
	private static Set<String> createDealerSet(String aDealerNumbers) {
		Set<String> dealerSet = new HashSet<>();

		if (aDealerNumbers != null) {
			String[] dealerNumbers = StringUtils.split(aDealerNumbers, ",");
			for (String dealerNumber : dealerNumbers) {
				dealerSet.add(dealerNumber.trim());
			}
		}

		return dealerSet;
	}

}
