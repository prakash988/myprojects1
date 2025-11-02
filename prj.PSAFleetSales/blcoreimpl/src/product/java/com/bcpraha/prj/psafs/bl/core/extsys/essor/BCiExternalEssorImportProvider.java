package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.payment.BCiEssorPayment;

/**
 * <p>
 * Title: {@link BCiExternalEssorImportProvider}
 * </p>
 * <p>
 * Description: External ESSOR import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 12. 12. 2013 10:43:42
 * @version $Rev$
 */
public interface BCiExternalEssorImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * @param aMandant the mandant
	 * @param aEssorPaymentList essor car bonus application payment data
	 * @param aViolationCollector The violation collector
	 * @return <code>true</code> if the data has been imported successfully; otherwise
	 *         <code>false</code>
	 */
	boolean importData(BCnMandant aMandant, List<BCiEssorPayment> aEssorPaymentList, StringBuilder aViolationCollector);
}
