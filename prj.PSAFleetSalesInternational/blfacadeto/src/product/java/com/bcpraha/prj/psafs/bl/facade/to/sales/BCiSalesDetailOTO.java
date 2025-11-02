package com.bcpraha.prj.psafs.bl.facade.to.sales;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSalesDetailOTO}
 * </p>
 * <p>
 * Description: Sales Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.04.2022 8:32
 */
@PlTO
public interface BCiSalesDetailOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the sale
	 */
	@Nullable(BCcgTOConstraintMetadata.DSA_SALE_ENTITY.SALE_ID_NULLABLE)
	BCcDataId getSaleId();

	/**
	 * @return currency symbol
	 */
	@NotNull
	String getCurrencySymbol();

	/**
	 * Gets sales car model option list
	 *
	 * @return sales car model option list
	 */
	@NotNull
	List<BCiSaleCarModelOptionItemOTO> getSalesCarModelOptionList();

}
