package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcDealerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Dealer facade test parameter implementation (wraps dealer test parameter and dealer
 * person test parameter)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 9:54:47
 * @version $Rev$
 */
public class BCcDealerFacadeTestParameter extends BCcCommonTestParameter implements BCiDealerFacadeTestParameter {

	private final BCiDealerTestParameter dealerTestParameter;
	private final BCiDealerPersonTestParameter dealerPersonTestParameter;

	/**
	 * Constructs {@link BCcDealerFacadeTestParameter}
	 * 
	 * @param aUserTestParameter user test parameter
	 * @param aDealerTestParameter dealer test parameter
	 * @param aDealerPersonTestParameter dealer person test parameter
	 */
	public BCcDealerFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiDealerTestParameter aDealerTestParameter,
			BCiDealerPersonTestParameter aDealerPersonTestParameter) {

		super(aUserTestParameter);
		this.dealerTestParameter = aDealerTestParameter;
		this.dealerPersonTestParameter = aDealerPersonTestParameter;
	}

	@Override
	public BCiDealerTestParameter getDealerTestParameter() {
		return this.dealerTestParameter;
	}

	@Override
	public BCiDealerPersonTestParameter getDealerPersonTestParameter() {
		return this.dealerPersonTestParameter;
	}

}
