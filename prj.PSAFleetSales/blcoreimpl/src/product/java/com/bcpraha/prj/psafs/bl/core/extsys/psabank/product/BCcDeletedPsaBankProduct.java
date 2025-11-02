package com.bcpraha.prj.psafs.bl.core.extsys.psabank.product;

/**
 * <p>
 * Title: {@link BCcDeletedPsaBankProduct}
 * </p>
 * <p>
 * Description: "deleted" PSA bank product data container implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/28/2020 4:09 PM
 */
public class BCcDeletedPsaBankProduct extends BCcAbstractPsaBankProduct implements BCiPsaBankProduct {

	@Override
	public boolean isDeleted() {
		return true;
	}
}
