package com.bcpraha.prj.psafs.bl.facade.to.bonus.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusTripartiteSalesInclusionType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBonusCustomerRecipientDataITO}
 * </p>
 * <p>
 * Description: Changed Bonus Customer Recipient Data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:18
 */
@PlTO
public interface BCiChangedBonusCustomerRecipientDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return customer id list
	 */
	@Nullable(false)
	List<BCcDataId> getCustomerIdList();

	/**
	 * @return protocol id list
	 */
	@Nullable(false)
	List<BCcDataId> getProtocolIdList();

	/**
	 * @return bonus tripartite sales inclusion type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.TRIPARTITE_SALES_INCLUSION_TYPE_NULLABLE)
	BCnBonusTripartiteSalesInclusionType getTripartiteSalesInclusionType();
}
