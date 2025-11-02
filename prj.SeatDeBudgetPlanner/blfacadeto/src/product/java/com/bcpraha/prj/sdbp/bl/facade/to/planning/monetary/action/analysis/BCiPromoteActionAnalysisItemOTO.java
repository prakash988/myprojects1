package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisItemOTO}
 * </p>
 * <p>
 * Description: Promote action analysis item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.03.2023 22:44
 */
@PlTO(idProperty = "itemId")
public interface BCiPromoteActionAnalysisItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the item
	 */
	BCcDataId getItemId();

	/**
	 * @return the name of the item
	 */
	String getItemName();

	/**
	 * @return the code of the item
	 */
	String getItemCode();

	/***
	 * @return the isSelected flag
	 */
	Boolean getIsSelected();

	/* Units */

	/**
	 * @return number of planned units
	 */
	@NotNull
	Integer getPlannedUnits();

	/**
	 * @return number of forecast units
	 */
	@NotNull
	Integer getForecastUnits();

	/**
	 * @return number of actual units
	 */
	Integer getActualUnits();

	/**
	 * @return number of delta units
	 */
	@NotNull
	Integer getDeltaUnits();

	/* UPE */

	/**
	 * @return the planned upe
	 */
	BigDecimal getPlannedUpe();

	/**
	 * @return the forecast upe
	 */
	BigDecimal getForecastUpe();

	/**
	 * @return the delta upe
	 */
	BigDecimal getDeltaUpe();

	/* Amount per unit */

	/**
	 * @return the planned amount per unit
	 */
	@NotNull
	BigDecimal getPlannedAmountPerUnit();

	/**
	 * @return the forecast amount per unit
	 */
	BigDecimal getForecastAmountPerUnit();

	/**
	 * @return the actual amount per unit
	 */
	@NotNull
	BigDecimal getActualAmountPerUnit();

	/**
	 * @return the delta amount per unit
	 */
	@NotNull
	BigDecimal getDeltaAmountPerUnit();

	/* (Total) Amount */

	/**
	 * @return the planned amount
	 */
	@NotNull
	BigDecimal getPlannedAmount();

	/**
	 * @return the forecast amount
	 */
	@NotNull
	BigDecimal getForecastAmount();

	/**
	 * @return the actual amount
	 */
	BigDecimal getActualAmount();

	/**
	 * @return the delta amount
	 */
	@NotNull
	BigDecimal getDeltaAmount();

}
