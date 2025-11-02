package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiCarBonusApplicationPaymentOTO}</p>
 * <p>Description: Car bonus application payment OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 17. 3. 2014 21:43:54
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCarBonusApplicationPaymentOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car bonus application payment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.CAR_BONUS_APPLICATION_PAYMENT_ID_NULLABLE)
	BCcDataId getCarBonusApplicationPaymentId();

	/**
	 * @return the payment number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_NUMBER_LENGTH)
	String getPaymentNumber();
	
	/**
	 * @return the date of the payment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.PAYMENT_DATE_NULLABLE)
	Date getPaymentDate();

	/**
	 * @return amount
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCA_CAR_BONUS_APPLICATION_PAYMENT_ENTITY.AMOUNT_NULLABLE)
	BigDecimal getAmount();
	
}
