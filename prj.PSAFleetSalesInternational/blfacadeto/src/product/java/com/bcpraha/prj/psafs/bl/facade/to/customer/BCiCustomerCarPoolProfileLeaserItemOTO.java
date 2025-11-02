package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolProfileLeaserItemOTO}
 * </p>
 * <p>
 * Description: Customer Car Pool Profile Leaser Item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.05.2021 13:53
 */
@PlTO
public interface BCiCustomerCarPoolProfileLeaserItemOTO extends BCiOutputDataObject {

	/**
	 * @return leaser
	 */
	@NotNull
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getLeaser();

	/**
	 * @return leaser person
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getLeaserPerson();

	/**
	 * @return car count
	 */
	@NotNull
	@Min(0)
	Integer getCarCount();

	/**
	 * @return car share
	 */
	@Min(0)
	@Max(100)
	BigDecimal getCarShare();

}
