package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniResponseCustomerDataTO}
 * </p>
 * <p>
 * Description: Customer Data TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.12.2022 11:51
 */
public interface BCiOmniResponseCustomerDataTO extends BCiCommonOmniCustomerDataTO, BCiInputDataObject, BCiOutputDataObject {

	/**
	 * Gets customer legal name
	 *
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets vat ident
	 *
	 * @return vat ident
	 */
	String getCustomerVatIdent();

	/**
	 * Gets lead time type code
	 *
	 * @return lead time type code
	 */
	String getLeadTimeTypeCode();

	/**
	 * Gets lead time type localizations
	 *
	 * @return lead time type localizations
	 */
	List<BCiOmniLeadTimeTypeLocalizationTO> getLeadTimeTypeLocalizationList();

	/**
	 * Gets lead time code
	 *
	 * @return lead time code
	 */
	String getLeadTimeCode();

	/**
	 * Gets lead time
	 *
	 * @return lead time
	 */
	Integer getLeadTimeInDays();

}
