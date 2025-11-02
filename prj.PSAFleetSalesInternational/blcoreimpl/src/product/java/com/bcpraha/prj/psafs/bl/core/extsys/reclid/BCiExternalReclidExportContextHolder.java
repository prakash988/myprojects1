package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantExportContextHolder;

/**
 * <p>
 * Title: {@link BCiExternalReclidExportContextHolder}
 * </p>
 * <p>
 * Description: External reclid export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 9:33
 */
public interface BCiExternalReclidExportContextHolder extends BCiExternalMarketMandantExportContextHolder {

	/**
	 * @param aMandant the mandant
	 * @param aDataContextCode
	 * @return the mandant subsidiary code
	 */
	String resolveMandantSubsidiaryCode(BCnMandant aMandant, String aDataContextCode);

	/**
	 * @return export file name pattern
	 */
	String getExportFileNamePattern();

	/**
	 * Marks the customer as "exported". Returns true if the customer was already marked as exported.
	 *
	 * @param aCustomerCode the customer code
	 * @param aCustomerRrdiNumber the customer RRDI number
	 * @return true, if the customer was already exported
	 */
	boolean markCustomerAsExported(String aCustomerCode, String aCustomerRrdiNumber);

}
