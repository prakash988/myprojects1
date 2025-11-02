package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;


/**
 * <p>
 * Title: {@link BCiDealerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Dealer facade test parameter (wraps dealer test parameter and dealer person test parameter)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 28. 11. 2013 9:50:36
 * @version $Rev$
 *
 */
public interface BCiDealerFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return dealer test parameter
	 */
	BCiDealerTestParameter getDealerTestParameter();
	
	/**
	 * @return dealer person test parameter
	 */
	BCiDealerPersonTestParameter getDealerPersonTestParameter();
}
